package com.groma.studio.codegen.plan;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParseResult;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.ast.body.VariableDeclarator;
import com.github.javaparser.ast.expr.CastExpr;
import com.github.javaparser.ast.expr.Expression;
import com.github.javaparser.ast.expr.FieldAccessExpr;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.expr.ObjectCreationExpr;
import com.github.javaparser.ast.expr.NameExpr;
import com.github.javaparser.ast.expr.ThisExpr;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.groma.studio.codegen.ProcessCodeAstTranslator;
import com.groma.studio.codegen.plan.PlanModel.LocalSlot;
import com.groma.studio.codegen.plan.PlanModel.MemberInfo;
import com.groma.studio.codegen.plan.PlanModel.ParamSlot;
import com.groma.studio.codegen.plan.PlanModel.ProcInfo;
import com.groma.studio.codegen.plan.PlanModel.TypeInfo;
import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.CodeBlock;
import com.palantir.javapoet.ParameterizedTypeName;
import com.palantir.javapoet.TypeName;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 叶过程（画布过程代码框里的手写代码）的编译：
 * 中文成员 / 参数引用经 {@link ProcessCodeAstTranslator} 无损重写为英文 Getter / Setter 调用；
 * 混入的 Python 等异构脚本被剥离为受控资源文件；引用了类型上不存在的方法时，生成的过程以明确原因失败，
 * 保证整个模型模块始终可以编译。
 */
final class LeafBodyEmitter {

    private LeafBodyEmitter() {
    }

    static final class Outcome {
        final CodeBlock.Builder body = CodeBlock.builder();
        final List<String[]> scripts = new ArrayList<>();
    }

    static Outcome emit(PlanModel model, ProcInfo proc, ProcessCodeAstTranslator translator) {
        String raw = proc.def().javaCode();
        Outcome outcome = new Outcome();
        if (raw == null || raw.isBlank()) {
            // 无代码框叶过程：GENERAL 平台组件 agent服务 的会话算子接防腐层网关（1202-7 挂账收割）——
            // 生成体委托宿主装配的 AgentSessionGateway（进程级默认/会话覆盖），未装配按 fail 分支降级
            emitAgentServiceGatewayBody(model, proc, outcome);
            return outcome;
        }
        // 中文参数 / 成员名 -> 英文访问表达式
        Map<String, ProcessCodeAstTranslator.VarBinding> bindings = new HashMap<>();
        for (ParamSlot param : proc.params()) {
            bindings.put(param.zhName(), new ProcessCodeAstTranslator.VarBinding(
                    param.zhName(), "this." + param.field(), "this." + param.setter()));
        }
        for (LocalSlot local : proc.locals()) {
            // 读表达式带调用括号：裸中文成员/局部量读取改写后必须是方法调用（模型 2 实证链式读取缺括号）
            bindings.put(local.zhName(), new ProcessCodeAstTranslator.VarBinding(
                    local.zhName(), "frame.get" + local.cap() + "()", "frame.set" + local.cap()));
        }
        if (proc.owner() != null) {
            for (MemberInfo member : proc.owner().allMembers()) {
                bindings.put(member.zhName(), new ProcessCodeAstTranslator.VarBinding(
                        member.zhName(), "self." + member.getter() + "()", "self." + member.setterCtx()));
            }
        }
        ProcessCodeAstTranslator.TranslationResult translated;
        try {
            translated = translator.translate(proc.def().entityId(), proc.methodName(), raw, bindings);
        } catch (RuntimeException ex) {
            model.diagnostic("过程 " + proc.zhName() + " 的手写代码无法解析，已降级为运行期失败分支: " + ex.getMessage());
            return failed(outcome, "手写代码无法解析: " + oneLine(ex.getMessage()));
        }
        if (translated.extractedPythonScriptName() != null) {
            outcome.scripts.add(new String[] {translated.extractedPythonScriptName(), translated.extractedPythonContent()});
            outcome.body.addStatement("// 画布过程代码框内的异构脚本已剥离为受控资源文件 scripts/$L", translated.extractedPythonScriptName());
            // Python 双向数据桥（修复"只调空壳、丢弃入参与返回值"断层）：
            // IN/IN_OUT 标量形参打包为 inputs → invokeExternalScriptWithIo 受控执行 → 按中文形参名回写 OUT/IN_OUT
            outcome.body.addStatement("$T scriptInput = new $T<>()",
                    java.util.Map.class, java.util.LinkedHashMap.class);
            for (ParamSlot param : proc.params()) {
                if (param.reads() && !param.isRef()) {
                    outcome.body.addStatement("scriptInput.put($S, this.$L)", param.zhName(), param.field());
                }
            }
            outcome.body.addStatement("$T scriptOutput = world().invokeExternalScriptWithIo($S, $S, scriptInput)",
                    java.util.Map.class, translated.extractedPythonScriptName(), proc.def().entityId());
            int writeSeq = 0;
            for (ParamSlot param : proc.params()) {
                if (!param.writes() || param.isRef()) {
                    continue;
                }
                String var = "scriptValue" + (writeSeq++);
                outcome.body.addStatement("$T $L = scriptOutput.get($S)", Object.class, var, param.zhName());
                if (param.type() == TypeName.BOOLEAN) {
                    outcome.body.addStatement("this.$L($T.TRUE.equals($L))", param.setter(), Boolean.class, var);
                } else if (PlanModel.STRING_TYPE.equals(param.type())) {
                    outcome.body.beginControlFlow("if ($L != null)", var);
                    outcome.body.addStatement("this.$L($T.valueOf($L))", param.setter(), String.class, var);
                    outcome.body.endControlFlow();
                } else {
                    // 数值形参：脚本 JSON 输出统一转 double 回写
                    outcome.body.beginControlFlow("if ($L instanceof $T num$L)", var, Number.class, var);
                    outcome.body.addStatement("this.$L(num$L.doubleValue())", param.setter(), var);
                    outcome.body.endControlFlow();
                }
            }
            return outcome;
        }
        String code = translated.javaMethodBody().toString();
        String unsupported;
        try {
            // 一次解析，先补齐动态赋值转换再校验（校验看到的是最终形态）
            BlockStmt parsedBlock = parseTranslatedBody(code);
            if (parsedBlock == null) {
                unsupported = "不是合法的 Java 语句";
            } else {
                coerceStringSetterArgs(model, proc, parsedBlock);
                unsupported = unsupportedMemberAccess(model, proc, parsedBlock);
                if (unsupported == null) {
                    code = joinStatements(parsedBlock);
                }
            }
        } catch (RuntimeException ex) {
            // 画布代码框内容转译后仍不是可解析的 Java（如全角标点/残余 Python 语句，模型 2 实证）：
            // 按既有语义降级为运行期失败分支并保留原始代码注释，不让整条流水线崩掉
            unsupported = "静态校验无法解析（" + String.valueOf(ex.getMessage()).lines().findFirst().orElse("") + "）";
        }
        if (unsupported != null) {
            model.diagnostic("过程 " + proc.zhName() + " 的手写代码" + unsupported + "，已降级为运行期失败分支");
            outcome.body.addStatement("// 原始手写代码: $S", oneLine(raw));
            outcome.body.addStatement("fail($S)", "手写代码" + unsupported);
            return outcome;
        }
        outcome.body.add("// 以下代码由画布过程代码框转译（中文引用已无损重写为英文访问）\n");
        outcome.body.add(code.endsWith("\n") ? code.replace("$", "$$") : code.replace("$", "$$") + "\n");
        return outcome;
    }

    // ------------------------------------------------------------------ agent服务 防腐层网关接线（1202-7 收割）

    private static final ClassName AGENT_GATEWAY = ClassName.get("com.groma.base.engine", "AgentSessionGateway");
    private static final ClassName SESSION_ACK = AGENT_GATEWAY.nestedClass("SessionAck");
    private static final ClassName SENT_REPLY = AGENT_GATEWAY.nestedClass("SentReply");
    /** GENERAL 平台组件（防腐层承接对象）的画布组件名——znchyy/data 双语料实证 */
    private static final String AGENT_SERVICE_ZH = "agent服务";

    /**
     * agent服务 四个会话算子的防腐层任务体（端口契约见 znchyy-a 实证）：
     * 创建会话（agent名称/工作路径 → sessionId/状态/时间戳）、结束会话（会话id）、
     * 获取会话详情（会话id → 工作路径/上次活跃时间/agent名称/创建时间）、
     * 发送消息（会话id/请求文字 → 请求id/批次号/数据类型/内容，同步收集至 done 帧；
     * 流式逐帧重入仍是挂账——frameSpy 传 null，逐帧语义待真实异步画布语料）。
     * 其余算子（列出/中止/权限等）保持 @GromaUserCode 保护区原样。
     */
    private static void emitAgentServiceGatewayBody(PlanModel model, ProcInfo proc, Outcome outcome) {
        if (proc.owner() == null || !AGENT_SERVICE_ZH.equals(proc.owner().zhName())) {
            return;
        }
        String op = proc.def().zhName();
        switch (op) {
            case "创建会话" -> {
                ParamSlot agentName = paramByZh(proc, "agent名称");
                ParamSlot workPath = paramByZh(proc, "工作路径");
                if (agentName == null || workPath == null) {
                    model.diagnostic("agent服务.创建会话 缺少 端口实参（agent名称/工作路径），防腐层接线降级为空体");
                    return;
                }
                gatewayGuard(outcome);
                outcome.body.addStatement("$T ack = gw.createSession(this.$L, this.$L)",
                        SESSION_ACK, agentName.field(), workPath.field());
                writeStringOut(outcome, proc, "sessionId", "ack.sessionId()");
                writeStringOut(outcome, proc, "状态", "ack.status()");
                writeStringOut(outcome, proc, "时间戳", "ack.createdAt()");
            }
            case "结束会话" -> {
                ParamSlot sessionId = paramByZh(proc, "会话id");
                if (sessionId == null) {
                    model.diagnostic("agent服务.结束会话 缺少 会话id 形参，防腐层接线降级为空体");
                    return;
                }
                gatewayGuard(outcome);
                outcome.body.addStatement("gw.closeSession(this.$L)", sessionId.field());
            }
            case "获取会话详情" -> {
                ParamSlot sessionId = paramByZh(proc, "会话id");
                if (sessionId == null) {
                    model.diagnostic("agent服务.获取会话详情 缺少 会话id 形参，防腐层接线降级为空体");
                    return;
                }
                gatewayGuard(outcome);
                outcome.body.addStatement("$T<String, Object> detail = gw.sessionDetail(this.$L)",
                        Map.class, sessionId.field());
                for (String zh : List.of("工作路径", "上次活跃时间", "agent名称", "创建时间")) {
                    ParamSlot out = paramByZh(proc, zh);
                    if (out == null) {
                        continue;
                    }
                    outcome.body.addStatement("this.$L($T.valueOf(detail.getOrDefault($S, \"\")))",
                            out.setter(), String.class, zh);
                }
            }
            case "发送消息" -> {
                ParamSlot sessionId = paramByZh(proc, "会话id");
                ParamSlot content = paramByZh(proc, "请求文字");
                if (sessionId == null || content == null) {
                    model.diagnostic("agent服务.发送消息 缺少 会话id/请求文字 形参，防腐层接线降级为空体");
                    return;
                }
                gatewayGuard(outcome);
                outcome.body.addStatement("$T reply = gw.sendMessageCollecting(this.$L, this.$L, null)",
                        SENT_REPLY, sessionId.field(), content.field());
                writeStringOut(outcome, proc, "请求id", "reply.messageId()");
                writeLongOut(outcome, proc, "批次号", "reply.batchNo()");
                writeStringOut(outcome, proc, "数据类型", "reply.dataType()");
                writeStringOut(outcome, proc, "内容", "reply.content()");
            }
            default -> {
                // 列出活跃会话 / 列出可用agent / 中止当前消息 / 响应权限请求 / 健康检查：
                // 保持用户代码保护区原样（防腐层网关可经 world().agentSessionGateway() 取用）
            }
        }
    }

    /** 网关取用与未装配降级守卫（fail 分支 + return，任务体语义） */
    private static void gatewayGuard(Outcome outcome) {
        outcome.body.addStatement("$T gw = world().agentSessionGateway()", AGENT_GATEWAY);
        outcome.body.beginControlFlow("if (gw == null)");
        outcome.body.addStatement("fail($S)", "智能体会话网关未装配（宿主须 setDefaultAgentSessionGateway），agent服务算子降级失败");
        outcome.body.addStatement("return");
        outcome.body.endControlFlow();
    }

    private static ParamSlot paramByZh(ProcInfo proc, String zhName) {
        for (ParamSlot param : proc.params()) {
            if (param.zhName().equals(zhName)) {
                return param;
            }
        }
        return null;
    }

    /** OUT 字符串形参回写（形参缺位或非 String 形态时静默跳过，防腐层不绑架画布契约） */
    private static void writeStringOut(Outcome outcome, ProcInfo proc, String zhName, String expr) {
        ParamSlot out = paramByZh(proc, zhName);
        if (out == null || !PlanModel.STRING_TYPE.equals(out.type())) {
            return;
        }
        outcome.body.addStatement("this.$L($L)", out.setter(), expr);
    }

    private static void writeLongOut(Outcome outcome, ProcInfo proc, String zhName, String expr) {
        ParamSlot out = paramByZh(proc, zhName);
        if (out == null || out.type() != TypeName.LONG) {
            return;
        }
        outcome.body.addStatement("this.$L($L)", out.setter(), expr);
    }

    private static BlockStmt parseTranslatedBody(String code) {
        JavaParser parser = new JavaParser(new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_21));
        ParseResult<BlockStmt> parsed = parser.parseBlock("{\n" + code + "\n}");
        if (!parsed.isSuccessful() || parsed.getResult().isEmpty()) {
            return null;
        }
        return parsed.getResult().get();
    }

    private static String joinStatements(BlockStmt block) {
        StringBuilder sb = new StringBuilder();
        for (com.github.javaparser.ast.stmt.Statement stmt : block.getStatements()) {
            sb.append(stmt.toString()).append('\n');
        }
        return sb.toString();
    }

    // ------------------------------------------------------------------ 动态赋值转换

    /**
     * 存量平台画布 {@code setValue} 语义是动态赋值（数值/布尔写到 String 槽位按文本转换，讯汇V1
     * 语料实证：{@code 数量.setValue(num)} → {@code this.setCount(num)} 编译不过）。转译成定类型
     * setter 后必须补齐转换：String 槽位收到非 String 实参时包 {@code String.valueOf}。
     */
    private static void coerceStringSetterArgs(PlanModel model, ProcInfo proc, BlockStmt block) {
        for (MethodCallExpr call : block.findAll(MethodCallExpr.class)) {
            if (call.getArguments().size() != 1) {
                continue;
            }
            TypeName slotType = stringSetterSlotType(model, proc, call);
            if (slotType == null || isStringExpression(model, proc, call.getArgument(0), block)) {
                continue;
            }
            call.setArgument(0, com.github.javaparser.StaticJavaParser.parseExpression(
                    "String.valueOf(" + call.getArgument(0) + ")"));
        }
    }

    /** 单实参调用是否为 String 槽位的 setter；是则返回槽位类型（等值 String），否则 null */
    private static TypeName stringSetterSlotType(PlanModel model, ProcInfo proc, MethodCallExpr call) {
        Expression scope = call.getScope().orElse(null);
        String setter = call.getNameAsString();
        TypeName slot = null;
        if (scope instanceof ThisExpr) {
            for (ParamSlot param : proc.params()) {
                if (param.setter().equals(setter)) {
                    slot = param.type();
                }
            }
        } else if (scope instanceof NameExpr name) {
            if ("frame".equals(name.getNameAsString())) {
                // 局部量槽位 setter 形如 frame.setCap(...)（emit() 绑定同源）
                for (LocalSlot local : proc.locals()) {
                    if (("set" + local.cap()).equals(setter)) {
                        slot = local.type();
                    }
                }
            } else if ("self".equals(name.getNameAsString()) && proc.owner() != null) {
                for (MemberInfo member : proc.owner().allMembers()) {
                    if (member.setterCtx().equals(setter)
                            || (member.setterPlain() != null && member.setterPlain().equals(setter))) {
                        slot = member.type();
                    }
                }
            }
        }
        return slot != null && PlanModel.STRING_TYPE.equals(slot) ? slot : null;
    }

    /** 实参表达式求值后是否已是 String（避免对字符串拼接再包一层 String.valueOf） */
    private static boolean isStringExpression(PlanModel model, ProcInfo proc, Expression expr, BlockStmt block) {
        if (expr instanceof com.github.javaparser.ast.expr.StringLiteralExpr) {
            return true;
        }
        if (expr instanceof CastExpr cast) {
            return "String".equals(cast.getType().asString());
        }
        if (expr instanceof com.github.javaparser.ast.expr.BinaryExpr binary) {
            return binary.getOperator() == com.github.javaparser.ast.expr.BinaryExpr.Operator.PLUS
                    && (isStringExpression(model, proc, binary.getLeft(), block)
                        || isStringExpression(model, proc, binary.getRight(), block));
        }
        if (expr instanceof NameExpr name) {
            // 代码框内声明的局部变量：按声明类型判断
            for (VariableDeclarator decl : block.findAll(VariableDeclarator.class)) {
                if (decl.getNameAsString().equals(name.getNameAsString())) {
                    return "String".equals(decl.getType().asString());
                }
            }
            return false;
        }
        if (expr instanceof FieldAccessExpr field) {
            return receiverType(model, proc, field.getScope()) != null
                    && getterType(model, proc, field.getNameAsString()) != null;
        }
        if (expr instanceof MethodCallExpr call && call.getArguments().isEmpty()) {
            return getterType(model, proc, call.getNameAsString()) != null
                    && call.getScope().map(s -> receiverType(model, proc, s) != null).orElse(false);
        }
        return false;
    }

    /** 已知接收者类型上的 getter 返回的成员类型；未知返回 null */
    private static TypeName getterType(PlanModel model, ProcInfo proc, String getter) {
        for (ParamSlot param : proc.params()) {
            if (param.field().equals(getter)) {
                return param.type();
            }
        }
        return null;
    }

    private static Outcome failed(Outcome outcome, String reason) {
        outcome.body.addStatement("fail($S)", reason);
        return outcome;
    }

    private static String oneLine(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("\n", " ").replace("\r", " ");
    }

    // ------------------------------------------------------------------ 静态校验

    /**
     * 检查转译后的代码是否调用了接收者类型上不存在的方法；返回问题描述，全部可解析时返回 null
     */
    private static String unsupportedMemberAccess(PlanModel model, ProcInfo proc, BlockStmt block) {
        List<MethodCallExpr> calls = new ArrayList<>(block.findAll(MethodCallExpr.class));
        for (int i = calls.size() - 1; i >= 0; i--) {
            MethodCallExpr call = calls.get(i);
            if (call.getScope().isEmpty()) {
                continue;
            }
            TypeName receiver = receiverType(model, proc, call.getScope().get());
            if (receiver == null) {
                continue;
            }
            if (!hasMethod(model, receiver, call.getNameAsString(), call.getArguments().size())) {
                return "引用了类型 " + receiver + " 上不存在的方法 " + call.getNameAsString() + "()";
            }
        }
        // 显式类型名可解析校验（2026-11-30 讯汇V1 语料实证）：画布代码框可能引用外部库类型
        // （fastjson 的 JSONArray / JSON——源平台代码框环境自带，生成模块类路径上没有），
        // 放行会产出编译不过的模块，违反本类“整个模型模块始终可以编译”的不变量。
        // 未命中解析面（JDK 常用类型 / 生成包 / 类路径可达）的手写代码整段降级为运行期失败分支，
        // 原始代码保留在注释里供建模侧改写。
        for (VariableDeclarator decl : block.findAll(VariableDeclarator.class)) {
            if (decl.getType().isVarType()) {
                continue;
            }
            String bad = unresolvableType(model, decl.getType().asString());
            if (bad != null) {
                return "引用了生成模块类路径上不存在的类型 " + bad;
            }
        }
        for (CastExpr cast : block.findAll(CastExpr.class)) {
            String bad = unresolvableType(model, cast.getType().asString());
            if (bad != null) {
                return "引用了生成模块类路径上不存在的类型 " + bad;
            }
        }
        for (ObjectCreationExpr creation : block.findAll(ObjectCreationExpr.class)) {
            String bad = unresolvableType(model, creation.getType().asString());
            if (bad != null) {
                return "引用了生成模块类路径上不存在的类型 " + bad;
            }
        }
        return null;
    }

    /**
     * 显式出现的类型名是否可解析；不可解析时返回类型名。解析面：
     * 基本类型、{@code RESOLVABLE_SIMPLE_TYPES} 常用 JDK 简名（代码框无 import，裸名只可能是这些）、
     * 生成包前缀（帧 BO / 只读视图 / 过程任务等本模块类）、其余全限定名按生成器类路径实际加载验证。
     * 简名裸类型（含中文类型声明——转译器本就不改写类型名）一律按不可解析处理。
     */
    static String unresolvableType(PlanModel model, String typeText) {
        String name = typeText.trim();
        int generic = name.indexOf('<');
        if (generic >= 0) {
            name = name.substring(0, generic).trim();
        }
        while (name.endsWith("[]")) {
            name = name.substring(0, name.length() - 2).trim();
        }
        if (name.isEmpty() || PRIMITIVE_TYPES.contains(name) || RESOLVABLE_SIMPLE_TYPES.contains(name)) {
            return null;
        }
        if (name.startsWith(model.basePkg + ".")) {
            return null;
        }
        if (name.contains(".")) {
            try {
                Class.forName(name, false, LeafBodyEmitter.class.getClassLoader());
                return null;
            } catch (ClassNotFoundException | LinkageError ex) {
                return name;
            }
        }
        return name;
    }

    /** 基本类型（变量声明与转换里按裸名出现） */
    static final java.util.Set<String> PRIMITIVE_TYPES = java.util.Set.of(
            "byte", "short", "int", "long", "char", "float", "double", "boolean");

    /**
     * 代码框裸名可解析的常用 JDK 类型白名单（无 import 环境，裸名只可能是 java.lang / java.util /
     * java.math / java.time 里建模侧会书写的那些）
     */
    static final java.util.Set<String> RESOLVABLE_SIMPLE_TYPES = java.util.Set.of(
            "String", "Object", "Integer", "Long", "Double", "Float", "Boolean", "Character", "Byte", "Short",
            "Number", "Math", "StringBuilder", "StringBuffer", "Comparable", "Iterable", "Class", "Enum",
            "Exception", "RuntimeException", "Void", "Thread", "System", "Record",
            "Map", "HashMap", "LinkedHashMap", "TreeMap", "List", "ArrayList", "Set", "HashSet",
            "LinkedHashSet", "TreeSet", "Collection", "Iterator", "Optional", "Date", "UUID",
            "Arrays", "Objects", "Collections", "Stack", "Queue", "Deque", "ArrayDeque",
            "BigDecimal", "BigInteger",
            "LocalDate", "LocalDateTime", "LocalTime", "Duration", "Instant");

    /** 推导接收者表达式的静态类型（仅识别转译器会生成的几种形态） */
    private static TypeName receiverType(PlanModel model, ProcInfo proc,
                                         com.github.javaparser.ast.expr.Expression scope) {
        if (scope instanceof ThisExpr) {
            return proc.taskCn();
        }
        if (scope instanceof NameExpr name) {
            if ("self".equals(name.getNameAsString()) && proc.owner() != null) {
                return proc.owner().entity();
            }
            return null;
        }
        if (scope instanceof com.github.javaparser.ast.expr.FieldAccessExpr field) {
            if (field.getScope() instanceof ThisExpr) {
                for (ParamSlot param : proc.params()) {
                    if (param.field().equals(field.getNameAsString())) {
                        return param.type();
                    }
                }
            }
            if (field.getScope() instanceof NameExpr name && "frame".equals(name.getNameAsString())) {
                for (LocalSlot local : proc.locals()) {
                    if (local.field().equals(field.getNameAsString())) {
                        return local.type();
                    }
                }
            }
            return null;
        }
        if (scope instanceof MethodCallExpr call) {
            // 形如 frame.getX() / self.getX() / this.p.getX() / <表达式>.getX()
            TypeName parent = receiverType(model, proc, call.getScope().get());
            if (parent == null || call.getArguments().size() != 0) {
                return null;
            }
            TypeInfo info = model.typeOf(parent);
            if (info == null || !call.getNameAsString().startsWith("get")) {
                return null;
            }
            for (MemberInfo member : info.allMembers()) {
                if (member.getter().equals(call.getNameAsString())) {
                    return member.type();
                }
            }
        }
        return null;
    }

    private static boolean hasMethod(PlanModel model, TypeName receiver, String method, int argCount) {
        if (receiver instanceof ParameterizedTypeName) {
            String text = receiver.toString();
            Class<?> erased = text.startsWith("java.util.Map") ? Map.class
                    : text.startsWith("java.util.Set") ? java.util.Set.class : List.class;
            return hasMethod(model, ClassName.get(erased), method, argCount);
        }
        if (!(receiver instanceof ClassName cn)) {
            return true;
        }
        TypeInfo info = model.typeOf(receiver);
        if (info != null) {
            for (MemberInfo member : info.allMembers()) {
                if (member.getter().equals(method) && argCount == 0) {
                    return true;
                }
                if (member.setterCtx().equals(method) && (argCount == 1 || argCount == 2)) {
                    return true;
                }
                if (member.setterPlain() != null && member.setterPlain().equals(method) && argCount == 1) {
                    return true;
                }
            }
            // 基类实例方法之外，实体/只读视图类自身没有其他成员方法可调（块 24 收割口径）
            return hasMethod(model, PlanModel.BASE_ENTITY, method, argCount);
        }
        if (model.enumOf(receiver) != null) {
            return argCount == 0 && ("getZhLabel".equals(method) || "name".equals(method) || "ordinal".equals(method));
        }
        // 生成模型自身的类（运行帧 BO / 只读视图 / 服务 / 过程任务等）不在生成器类路径上，
        // Class.forName 必然失败——按生成包前缀放行，杜绝“误杀合法手写代码”整段降级（块 24 收割）
        if (cn.canonicalName().startsWith(model.basePkg)) {
            return true;
        }
        try {
            Class<?> clazz = Class.forName(cn.canonicalName(), false,
                    LeafBodyEmitter.class.getClassLoader());
            for (java.lang.reflect.Method m : clazz.getMethods()) {
                if (m.getName().equals(method) && m.getParameterCount() == argCount) {
                    return true;
                }
            }
            // 基本类型的包装类上对应着原生运算，方法名匹配不到也按不支持处理
            return false;
        } catch (ClassNotFoundException ex) {
            return true;
        }
    }
}
