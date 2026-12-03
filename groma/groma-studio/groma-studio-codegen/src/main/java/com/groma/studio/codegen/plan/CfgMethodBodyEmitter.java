package com.groma.studio.codegen.plan;

import com.groma.studio.codegen.ProcessCodeAstTranslator;
import com.groma.studio.codegen.plan.OperandRenderer.Value;
import com.groma.studio.codegen.plan.PlanModel.LocalSlot;
import com.groma.studio.codegen.plan.PlanModel.MemberInfo;
import com.groma.studio.codegen.plan.PlanModel.NodeSlot;
import com.groma.studio.codegen.plan.PlanModel.ParamSlot;
import com.groma.studio.codegen.plan.PlanModel.ProcInfo;
import com.groma.studio.codegen.plan.PlanModel.TypeInfo;
import com.groma.studio.ir.CompilePlanIR;
import com.groma.studio.ir.CompilePlanIR.ArgBindingIR;
import com.groma.studio.ir.CompilePlanIR.NextIR;
import com.groma.studio.ir.CompilePlanIR.NodeIR;
import com.github.javaparser.JavaParser;
import com.github.javaparser.ParseResult;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.expr.AssignExpr;
import com.github.javaparser.ast.expr.CastExpr;
import com.github.javaparser.ast.expr.Expression;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.expr.NameExpr;
import com.github.javaparser.ast.expr.ObjectCreationExpr;
import com.github.javaparser.ast.body.VariableDeclarator;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.ast.stmt.Statement;
import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.CodeBlock;
import com.palantir.javapoet.FieldSpec;
import com.palantir.javapoet.JavaFile;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.TypeName;
import com.palantir.javapoet.TypeSpec;

import javax.lang.model.element.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * S4 结构化控制流（CFG）函数体生成器（1201-3 收割，CLEAN_SERVICE_EXPORT 画像专用）：
 * <ol>
 *   <li>瞬时算子与子过程编排直接还原为 ServiceImpl 方法内的顺序语句、if-else 分支与原生 while 循环
 *       （单头回边经 DFS 自然环识别，带 10000 次配额保护且满足 JLS §14.21 可达性）；</li>
 *   <li>100% 复用 ToolSemantics 全部 50+ 内置工具语义（ToolOutputSink 落点注入）、
 *       ProcessTaskEmitter.judgeCode 与 emitPostActions；</li>
 *   <li>CALL 节点直接调用注入的领域 Service 方法（this.xxxService.yyy(...)），不再绕行 new *ProcessTask；</li>
 *   <li>叶过程手写 Java/Python 经 javaparser 栈帧适配（局部量赋值重写 / 成员 Setter 带 ctx 调用），
 *       交叉多入口环兜底为方法内紧凑分发。</li>
 * </ol>
 */
public final class CfgMethodBodyEmitter {

    private static final String LOCAL_ASSIGN_MARKER = "__gromaSetLocal_";
    private static final String MEMBER_CTX_MARKER = "__gromaSetMemberCtx_";

    private final PlanModel model;
    private final ProcessCodeAstTranslator codeTranslator;

    public CfgMethodBodyEmitter(PlanModel model, ProcessCodeAstTranslator codeTranslator) {
        this.model = model;
        this.codeTranslator = codeTranslator;
    }

    /** 判定过程是否可内联为纯同步结构化 Service 方法（本身及传递子过程均不跨步进挂起、无延迟边与维持条件） */
    public boolean canInlineAsMethod(ProcInfo proc) {
        return canInlineRecursive(proc, new HashSet<>());
    }

    private boolean canInlineRecursive(ProcInfo proc, Set<String> visiting) {
        if (proc == null) {
            return false;
        }
        if (!visiting.add(proc.defKey())) {
            return true; // 自调用环由循环配额保护，允许内联
        }
        if (proc.timeConsuming() || proc.slowPcs().length > 0) {
            return false;
        }
        if (proc.def().maintainConditions() != null && !proc.def().maintainConditions().isEmpty()) {
            return false;
        }
        for (NodeSlot slot : proc.nodes()) {
            NodeIR n = slot.node();
            if (n.calleeTimeConsuming() || n.slow()) {
                return false;
            }
            for (NextIR next : n.nexts()) {
                if (next.delayTicks() > 0L || "psf".equals(next.eventCode()) || "paa".equals(next.eventCode())) {
                    return false;
                }
            }
            if (slot.isCall()) {
                ProcInfo callee = model.calleeOf(slot);
                if (callee != null && !canInlineRecursive(callee, new HashSet<>(visiting))) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<ParamSlot> writableOutputs(ProcInfo proc) {
        return proc.params().stream().filter(ParamSlot::writes).toList();
    }

    public ClassName outBoCn(ProcInfo proc) {
        String stem = proc.taskSimple().replace("ProcessTask", "");
        return ClassName.get(model.basePkg + ".model.bo", stem + "OutBO");
    }

    /** Service 方法返回类型：有写输出返回强类型 OutBO；无写输出且瞬时返回 boolean；耗时返回 GromaProcessTask */
    public TypeName serviceReturnType(ProcInfo proc) {
        if (!canInlineAsMethod(proc)) {
            return proc.timeConsuming() ? PlanModel.PROCESS_TASK : TypeName.BOOLEAN;
        }
        return writableOutputs(proc).isEmpty() ? TypeName.BOOLEAN : outBoCn(proc);
    }

    /** 为含 OUT / IN_OUT 形参的内联过程生成强类型输出载体 OutBO */
    public JavaFile emitOutBoIfNeeded(ProcInfo proc) {
        if (!canInlineAsMethod(proc)) {
            return null;
        }
        List<ParamSlot> outs = writableOutputs(proc);
        if (outs.isEmpty()) {
            return null;
        }
        ClassName cn = outBoCn(proc);
        // 状态字段避开业务 OUT 形参名（真实语料实证：文件存在判断的 OUT 参数经阿里规约去 is 后恰为 succeeded）
        Set<String> taken = new HashSet<>();
        outs.forEach(o -> taken.add(o.field()));
        String statusField = "succeeded";
        int seq = 0;
        while (taken.contains(statusField)) {
            statusField = "succeeded" + (++seq);
        }
        TypeSpec.Builder tb = TypeSpec.classBuilder(cn)
                .addModifiers(Modifier.PUBLIC, Modifier.FINAL)
                .addJavadoc("过程「$L」同步执行输出聚合结果 BO\n", proc.zhName())
                .addAnnotation(ProcessTaskEmitter.meta(proc.def().entityId() + "#outBo", proc.zhName() + "输出BO", "OUT_BO"));
        tb.addField(FieldSpec.builder(TypeName.BOOLEAN, statusField, Modifier.PRIVATE, Modifier.FINAL).build());
        MethodSpec.Builder ctor = MethodSpec.constructorBuilder()
                .addModifiers(Modifier.PUBLIC)
                .addParameter(TypeName.BOOLEAN, statusField)
                .addStatement("this.$L = $L", statusField, statusField);
        tb.addMethod(MethodSpec.methodBuilder("isSucceeded")
                .addModifiers(Modifier.PUBLIC).returns(TypeName.BOOLEAN)
                .addStatement("return this.$L", statusField).build());
        for (ParamSlot out : outs) {
            tb.addField(FieldSpec.builder(out.type(), out.field(), Modifier.PRIVATE, Modifier.FINAL)
                    .addJavadoc("$L：$L\n", ProcessTaskEmitter.directionZh(out.direction()), out.zhName())
                    .build());
            ctor.addParameter(out.type(), out.field());
            ctor.addStatement("this.$L = $L", out.field(), out.field());
            tb.addMethod(MethodSpec.methodBuilder(out.getter())
                    .addModifiers(Modifier.PUBLIC).returns(out.type())
                    .addStatement("return this.$L", out.field()).build());
        }
        tb.addMethod(ctor.build());
        return JavaFile.builder(cn.packageName(), tb.build()).indent("    ").build();
    }

    /** 函数栈内局部变量作用域渲染器（彻底脱离 RuntimeBO 帧） */
    final class MethodLocalScope extends OperandRenderer {
        private final Map<String, NodeSlot> cellIndex = new HashMap<>();

        MethodLocalScope(ProcInfo proc) {
            super(CfgMethodBodyEmitter.this.model, proc);
            for (NodeSlot s : proc.nodes()) {
                cellIndex.put(s.node().cellId(), s);
            }
        }

        @Override
        protected CodeBlock ctxRef() {
            return CodeBlock.of("ctx");
        }

        @Override
        protected CodeBlock selfRef(TypeName selfType) {
            return proc != null && proc.owner() != null ? CodeBlock.of("self") : CodeBlock.of("null");
        }

        @Override
        protected CodeBlock readParam(ParamSlot slot) {
            return CodeBlock.of("$L", slot.field());
        }

        @Override
        protected CodeBlock readLocal(LocalSlot slot) {
            return CodeBlock.of("$L", slot.field());
        }

        @Override
        protected CodeBlock writeLocal(LocalSlot slot, CodeBlock value) {
            return CodeBlock.of("$L = $L;\n", slot.field(), value);
        }

        @Override
        protected CodeBlock assignLocal(LocalSlot slot, CodeBlock value) {
            return CodeBlock.of("$L = $L", slot.field(), value);
        }

        @Override
        protected CodeBlock assignParam(ParamSlot slot, CodeBlock value) {
            return CodeBlock.of("$L = $L", slot.field(), value);
        }

        @Override
        protected CodeBlock namedInstanceRef(String instanceId) {
            // 防御括号（1202-6 P01/P03 收割）：后续链式 Getter 必须调在强转类型上——
            // "($T) namedInstance(id).getter()" 中 getter 先于 cast 在 BaseSimEntity 上解析而编译失败
            // 防御括号 + $T 引用（1202-6 P01/P03 收割）：javapoet 自动补 BaseSimEntity import，
            // 后续链式 Getter 调在强转类型上（cast 不带括号会在 BaseSimEntity 上解析子类 getter 而编译失败）
            return CodeBlock.of("(($T) ctx.namedInstance($S))", PlanModel.BASE_ENTITY, instanceId);
        }

        @Override
        protected CodeBlock namedCollectionRef(String instanceId) {
            return CodeBlock.of("ctx.namedCollection($S)", instanceId);
        }

        @Override
        public Value render(CompilePlanIR.OperandIR operand) {
            if (operand instanceof CompilePlanIR.NodeOutputIR out) {
                NodeSlot producer = cellIndex.get(out.cellId());
                if (producer != null && !producer.isCall() && producer.storeOutput()) {
                    return new Value(CodeBlock.of("__out$L", producer.pc()),
                            producer.outType().box(), PlanModel.kindOf(out.javaType()), out.javaType());
                }
                if (producer != null && producer.isCall() && producer.storeChild()) {
                    ProcInfo callee = model.calleeOf(producer);
                    ParamSlot p = callee == null ? null : callee.param(out.argName());
                    if (p != null) {
                        return new Value(CodeBlock.of("__res$L.$L()", producer.pc(), p.getter()),
                                p.type(), p.kind(), p.placeholder());
                    }
                }
            }
            return super.render(operand);
        }
    }

    /**
     * 生成 ServiceImpl 方法体完整结构化 Java 代码。
     *
     * @param serviceFieldLookup 被调宿主类型 ID（独立过程为 "INDEPENDENT"）-> 当前 ServiceImpl 内注入的字段名（本类自调为 "this"）
     */
    public CodeBlock emitMethodBody(ProcInfo proc, Map<String, String> serviceFieldLookup) {
        MethodLocalScope scope = new MethodLocalScope(proc);
        List<ParamSlot> outs = writableOutputs(proc);
        CodeBlock.Builder cb = CodeBlock.builder();
        // 1. 二次开发保护区（严格匹配 UserCodeRegionMerger 正则 // @GromaUserCode-START ["id"]）
        cb.add(ServiceLayerEmitter.userCodeRegion(proc));
        // 2. 非空输入参数校验
        for (ParamSlot param : proc.params()) {
            if (param.nonnull() && param.reads() && !PlanModel.KIND_BASE.equals(param.kind())) {
                cb.beginControlFlow("if ($L == null)", param.field());
                cb.addStatement("return $L", returnExpr(proc, outs, false));
                cb.endControlFlow();
            }
        }
        // 3. 声明局部临时变量（画布 TEMPLATE-MEMBER 直接落在方法栈帧）
        for (LocalSlot local : proc.locals()) {
            cb.addStatement("$T $L = $L", local.type(), local.field(), local.initLiteral());
        }
        // 4. 叶过程（手写公式或脚本过程）：适配为 Service 栈帧局部变量与 ctx 脚本调用
        if (proc.nodes().isEmpty()) {
            emitServiceLeafBody(cb, proc, outs);
            return cb.build();
        }
        // 5. 声明被下游消费的节点输出局部变量
        for (NodeSlot slot : proc.nodes()) {
            if (!slot.isCall() && slot.storeOutput()) {
                cb.addStatement("$T __out$L = null", slot.outType().box(), slot.pc());
            } else if (slot.isCall() && slot.storeChild()) {
                ProcInfo callee = model.calleeOf(slot);
                if (callee != null && !writableOutputs(callee).isEmpty()) {
                    cb.addStatement("$T __res$L = null", outBoCn(callee), slot.pc());
                }
            }
        }
        // 6. 识别回边（Back-Edges）：结构化 DAG 还原为顺序 + if + while；交叉多入口环兜底紧凑分发
        Map<Integer, Set<Integer>> backEdgesByHeader = detectBackEdges(proc);
        if (isStructuredGraph(proc, backEdgesByHeader)) {
            for (int entryPc : proc.entries()) {
                emitStructuredRegion(cb, proc, scope, serviceFieldLookup, outs,
                        entryPc, backEdgesByHeader, new LinkedHashSet<>(), -1);
            }
        } else {
            emitFallbackLoop(cb, proc, scope, serviceFieldLookup, outs);
        }
        cb.addStatement("return $L", returnExpr(proc, outs, true));
        return cb.build();
    }

    /**
     * 将画布叶过程手写 Java 公式或内嵌 Python 脚本直接转译为 Service 方法体语句
     * （不依赖 ProcessTask 的 frame / world() / fail() 栈帧形态）
     */
    private void emitServiceLeafBody(CodeBlock.Builder cb, ProcInfo proc, List<ParamSlot> outs) {
        String raw = proc.def().javaCode();
        if (raw == null || raw.isBlank()) {
            cb.addStatement("return $L", returnExpr(proc, outs, true));
            return;
        }
        Map<String, ProcessCodeAstTranslator.VarBinding> bindings = new HashMap<>();
        Map<String, TypeName> localTypes = new HashMap<>();
        for (ParamSlot param : proc.params()) {
            bindings.put(param.zhName(), new ProcessCodeAstTranslator.VarBinding(
                    param.zhName(), param.field(), LOCAL_ASSIGN_MARKER + param.field()));
            localTypes.put(param.field(), param.type());
        }
        for (LocalSlot local : proc.locals()) {
            bindings.put(local.zhName(), new ProcessCodeAstTranslator.VarBinding(
                    local.zhName(), local.field(), LOCAL_ASSIGN_MARKER + local.field()));
            localTypes.put(local.field(), local.type());
        }
        if (proc.owner() != null) {
            for (MemberInfo member : proc.owner().allMembers()) {
                bindings.put(member.zhName(), new ProcessCodeAstTranslator.VarBinding(
                        member.zhName(), "self." + member.getter() + "()", MEMBER_CTX_MARKER + member.setterCtx()));
            }
        }
        ProcessCodeAstTranslator.TranslationResult translated;
        try {
            translated = codeTranslator.translate(proc.def().entityId(), proc.methodName(), raw, bindings);
        } catch (RuntimeException ex) {
            cb.addStatement("ctx.recordPublicProblem($S)", "手写代码无法解析: " + oneLine(ex.getMessage()));
            cb.addStatement("return $L", returnExpr(proc, outs, false));
            return;
        }
        // Python 外部脚本桥接：直接调用 ctx.invokeExternalScriptWithIo 并回写方法形参局部变量
        if (translated.extractedPythonScriptName() != null) {
            cb.addStatement("$T<String, Object> __scriptIn = new $T<>()", Map.class, LinkedHashMap.class);
            for (ParamSlot param : proc.params()) {
                if (param.reads() && !param.isRef()) {
                    cb.addStatement("__scriptIn.put($S, $L)", param.zhName(), param.field());
                }
            }
            cb.addStatement("$T<String, Object> __scriptOut = ctx.invokeExternalScriptWithIo($S, $S, __scriptIn)",
                    Map.class, translated.extractedPythonScriptName(), proc.def().entityId());
            int seq = 0;
            for (ParamSlot param : proc.params()) {
                if (!param.writes() || param.isRef()) {
                    continue;
                }
                String v = "__pyVal" + (seq++);
                cb.addStatement("Object $L = __scriptOut == null ? null : __scriptOut.get($S)", v, param.zhName());
                if (param.type() == TypeName.BOOLEAN) {
                    cb.addStatement("$L = $T.TRUE.equals($L)", param.field(), Boolean.class, v);
                } else if (PlanModel.STRING_TYPE.equals(param.type())) {
                    cb.addStatement("if ($L != null) $L = String.valueOf($L)", v, param.field(), v);
                } else if (param.type() == TypeName.LONG) {
                    cb.addStatement("if ($L instanceof Number __n$L) $L = __n$L.longValue()", v, seq, param.field(), seq);
                } else if (param.type() == TypeName.DOUBLE) {
                    cb.addStatement("if ($L instanceof Number __n$L) $L = __n$L.doubleValue()", v, seq, param.field(), seq);
                }
            }
            cb.addStatement("return $L", returnExpr(proc, outs, true));
            return;
        }
        // 重写标记调用为原生局部变量赋值 (field = rhs) 与带 ctx 的实体 Setter 调用 (self.setXxx(rhs, ctx))
        JavaParser parser = new JavaParser(new ParserConfiguration().setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_21));
        ParseResult<BlockStmt> parsed = parser.parseBlock("{\n" + translated.javaMethodBody() + "\n}");
        if (!parsed.isSuccessful() || parsed.getResult().isEmpty()) {
            cb.addStatement("ctx.recordPublicProblem($S)", "手写代码不是合法 Java 语句: " + proc.zhName());
            cb.addStatement("return $L", returnExpr(proc, outs, false));
            return;
        }
        BlockStmt block = parsed.getResult().get();
        List<MethodCallExpr> calls = new ArrayList<>(block.findAll(MethodCallExpr.class));
        for (int i = calls.size() - 1; i >= 0; i--) {
            MethodCallExpr call = calls.get(i);
            String mName = call.getNameAsString();
            if (call.getScope().isEmpty() && mName.startsWith(LOCAL_ASSIGN_MARKER) && call.getArguments().size() == 1) {
                String varName = mName.substring(LOCAL_ASSIGN_MARKER.length());
                Expression arg = call.getArgument(0);
                if (PlanModel.STRING_TYPE.equals(localTypes.get(varName)) && !arg.isStringLiteralExpr()) {
                    arg = StaticJavaParser.parseExpression("String.valueOf(" + arg + ")");
                }
                call.replace(new AssignExpr(new NameExpr(varName), arg, AssignExpr.Operator.ASSIGN));
            } else if (call.getScope().isEmpty() && mName.startsWith(MEMBER_CTX_MARKER) && call.getArguments().size() == 1) {
                String setterName = mName.substring(MEMBER_CTX_MARKER.length());
                Expression arg = call.getArgument(0);
                call.replace(StaticJavaParser.parseExpression("self." + setterName + "(" + arg + ", ctx)"));
            }
        }
        // 显式类型可解析守卫（与 SIM 轨 LeafBodyEmitter 同款解析面，1201-12 收割对齐）：
        // 画布代码框可能引用源平台环境自带的外部库类型（fastjson 的 JSONArray/JSON 等），
        // 生成模块类路径上没有——放行会产出编译不过的模块。未命中解析面的手写代码
        // 整段降级为运行期失败分支，原始代码保留在注释里供建模侧改写。
        String badType = null;
        for (VariableDeclarator decl : block.findAll(VariableDeclarator.class)) {
            if (decl.getType().isVarType()) {
                continue;
            }
            badType = LeafBodyEmitter.unresolvableType(model, decl.getType().asString());
            if (badType != null) {
                break;
            }
        }
        if (badType == null) {
            for (CastExpr cast : block.findAll(CastExpr.class)) {
                badType = LeafBodyEmitter.unresolvableType(model, cast.getType().asString());
                if (badType != null) {
                    break;
                }
            }
        }
        if (badType == null) {
            for (ObjectCreationExpr creation : block.findAll(ObjectCreationExpr.class)) {
                badType = LeafBodyEmitter.unresolvableType(model, creation.getType().asString());
                if (badType != null) {
                    break;
                }
            }
        }
        if (badType != null) {
            cb.addStatement("// 原始手写代码: $S", oneLine(translated.javaMethodBody().toString()));
            cb.addStatement("ctx.recordPublicProblem($S)",
                    "手写代码引用了生成模块类路径上不存在的类型 " + badType);
            cb.addStatement("return $L", returnExpr(proc, outs, false));
            return;
        }
        for (Statement stmt : block.getStatements()) {
            cb.add("$L\n", stmt.toString().replace("$", "$$"));
        }
        cb.addStatement("return $L", returnExpr(proc, outs, true));
    }

    private static String oneLine(String message) {
        return message == null ? "" : message.replaceAll("\\s+", " ");
    }

    /** 递归发射结构化语句块：顺序链平铺、条件边转 if、自然回边转原生 while 循环 */
    private void emitStructuredRegion(
            CodeBlock.Builder cb,
            ProcInfo proc,
            MethodLocalScope scope,
            Map<String, String> serviceFieldLookup,
            List<ParamSlot> parentOuts,
            int currentPc,
            Map<Integer, Set<Integer>> backEdgesByHeader,
            Set<Integer> activeLoopHeaders,
            int stopAtHeaderPc) {
        NodeSlot slot = proc.node(currentPc);
        if (slot == null) {
            return;
        }
        // 若当前节点是自然循环头且尚未进入该循环体，开启原生 while 循环
        // （非常量条件 while (__loopGuard++ < 10000)：100% 满足 JLS §14.21 循环后语句可达性）
        if (backEdgesByHeader.containsKey(currentPc) && !activeLoopHeaders.contains(currentPc)) {
            Set<Integer> nextActive = new LinkedHashSet<>(activeLoopHeaders);
            nextActive.add(currentPc);
            cb.addStatement("int __loopGuard$L = 0", currentPc);
            cb.beginControlFlow("while (__loopGuard$L++ < 10000)", currentPc);
            emitNodeAction(cb, proc, slot, scope, serviceFieldLookup, parentOuts, true);
            emitStructuredSuccessors(cb, proc, slot, scope, serviceFieldLookup, parentOuts,
                    backEdgesByHeader, nextActive, currentPc, true);
            cb.endControlFlow();
            cb.beginControlFlow("if (__loopGuard$L > 10000)", currentPc);
            cb.addStatement("ctx.recordPublicProblem($S)", "零时间循环超过安全配额: " + proc.zhName());
            cb.addStatement("return $L", returnExpr(proc, parentOuts, false));
            cb.endControlFlow();
            return;
        }
        emitNodeAction(cb, proc, slot, scope, serviceFieldLookup, parentOuts, activeLoopHeaders.contains(stopAtHeaderPc));
        emitStructuredSuccessors(cb, proc, slot, scope, serviceFieldLookup, parentOuts,
                backEdgesByHeader, activeLoopHeaders, stopAtHeaderPc, false);
    }

    private void emitStructuredSuccessors(
            CodeBlock.Builder cb,
            ProcInfo proc,
            NodeSlot slot,
            MethodLocalScope scope,
            Map<String, String> serviceFieldLookup,
            List<ParamSlot> parentOuts,
            Map<Integer, Set<Integer>> backEdgesByHeader,
            Set<Integer> activeLoopHeaders,
            int currentLoopHeader,
            boolean atLoopHeaderTop) {
        List<NextIR> nexts = slot.node().nexts();
        if (nexts.isEmpty() || slot.node().lastEnd()) {
            if (currentLoopHeader >= 0) {
                cb.addStatement("break");
            }
            return;
        }
        boolean hasContinueBackEdge = false;
        boolean terminatedUnconditionally = false;
        for (NextIR next : nexts) {
            boolean isBackEdgeToCurrentHeader = (next.targetPc() == currentLoopHeader);
            CodeBlock cond = next.conditional()
                    ? ProcessTaskEmitter.judgeCode(model, next, resolveEdgeSourceValue(proc, slot, next.conditionSource()))
                    : CodeBlock.of("true");
            boolean unconditional = "true".equals(cond.toString());
            if (isBackEdgeToCurrentHeader) {
                hasContinueBackEdge = true;
                if (unconditional) {
                    cb.addStatement("continue");
                    terminatedUnconditionally = true;
                    break; // 截断后续不可达语句，防止 continue 后跟 break 触发 ECJ 报错
                }
                cb.beginControlFlow("if ($L)", cond);
                cb.addStatement("continue");
                cb.endControlFlow();
            } else if (unconditional) {
                emitStructuredRegion(cb, proc, scope, serviceFieldLookup, parentOuts,
                        next.targetPc(), backEdgesByHeader, activeLoopHeaders, currentLoopHeader);
            } else {
                cb.beginControlFlow("if ($L)", cond);
                emitStructuredRegion(cb, proc, scope, serviceFieldLookup, parentOuts,
                        next.targetPc(), backEdgesByHeader, activeLoopHeaders, currentLoopHeader);
                cb.endControlFlow();
            }
        }
        // 回边带条件未命中时自动退出 while（如集合遍历下标越界时 break）
        if (!terminatedUnconditionally && currentLoopHeader >= 0
                && (hasContinueBackEdge || (atLoopHeaderTop && nexts.stream().allMatch(NextIR::conditional)))) {
            cb.addStatement("break");
        }
    }

    /** 发射单个节点的业务语句（TOOL 走 ToolSemantics 全部 50+ 工具；CALL 直接调注入的领域 Service 方法） */
    private void emitNodeAction(
            CodeBlock.Builder cb,
            ProcInfo proc,
            NodeSlot slot,
            MethodLocalScope scope,
            Map<String, String> serviceFieldLookup,
            List<ParamSlot> parentOuts,
            boolean insideLoop) {
        NodeIR node = slot.node();
        if (!slot.isCall()) {
            // 独立词法块隔离 ToolSemantics 内部临时变量 v0/v1/r，杜绝同方法多工具节点重名
            cb.beginControlFlow("");
            CodeBlock toolBody = ToolSemantics.emit(model, proc, slot, scope, new ToolSemantics.ToolOutputSink() {
                @Override
                public void onUnsupported(CodeBlock.Builder b, String toolKey) {
                    b.addStatement("ctx.recordPublicProblem($T.unsupported($S))", PlanModel.BUILTIN_TOOLS, toolKey);
                    b.addStatement("return $L", returnExpr(proc, parentOuts, false));
                }

                @Override
                public void onResult(CodeBlock.Builder b, NodeSlot s, OperandRenderer ops, Value computed) {
                    if (s.storeOutput()) {
                        b.addStatement("__out$L = $L", s.pc(),
                                ops.coerce(computed, s.outType().box(), PlanModel.KIND_BASE));
                    }
                    for (ArgBindingIR write : s.node().writes()) {
                        b.addStatement("$L", ops.assign(write.operand(), computed));
                    }
                }
            });
            cb.add(toolBody);
            ProcessTaskEmitter.emitPostActions(model, proc, scope, node.postActions(), cb);
            cb.endControlFlow();
            return;
        }
        // S2 核心闭环：子过程调用直接编译为 Service 接口方法调用
        ProcInfo callee = model.calleeOf(slot);
        if (callee == null) {
            return;
        }
        String lookupKey = callee.owner() == null ? "INDEPENDENT" : callee.owner().typeId();
        String svcRef = serviceFieldLookup.getOrDefault(lookupKey, "this");
        CodeBlock.Builder callExpr = CodeBlock.builder().add("$L.$L(ctx", svcRef, callee.methodName());
        if (callee.owner() != null) {
            callExpr.add(", $L", resolveCallHost(proc, callee, slot, scope));
        }
        for (ParamSlot cp : callee.params()) {
            ArgBindingIR binding = findBinding(node.inputs(), cp.zhName());
            if (cp.reads() && binding != null) {
                callExpr.add(", $L", scope.coerce(scope.render(binding.operand()), cp.type(), cp.kind()));
            } else {
                callExpr.add(", $L", cp.defaultLiteral());
            }
        }
        callExpr.add(")");
        List<ParamSlot> calleeOuts = writableOutputs(callee);
        if (calleeOuts.isEmpty()) {
            cb.beginControlFlow("if (!$L)", callExpr.build());
            cb.addStatement(insideLoop ? "break" : "return " + returnExpr(proc, parentOuts, false));
            cb.endControlFlow();
        } else {
            String localRes = slot.storeChild() ? "__res" + slot.pc() : "__tmpRes" + slot.pc();
            if (slot.storeChild()) {
                cb.addStatement("$L = $L", localRes, callExpr.build());
            } else {
                cb.addStatement("$T $L = $L", outBoCn(callee), localRes, callExpr.build());
            }
            cb.beginControlFlow("if (!$L.isSucceeded())", localRes);
            cb.addStatement(insideLoop ? "break" : "return " + returnExpr(proc, parentOuts, false));
            cb.endControlFlow();
            // 将子过程 OutBO 输出字段解构回写至画布锚点绑定的局部量或实体属性
            for (ArgBindingIR write : node.writes()) {
                ParamSlot outParam = callee.param(write.argName());
                if (outParam != null) {
                    Value outVal = new Value(CodeBlock.of("$L.$L()", localRes, outParam.getter()),
                            outParam.type(), outParam.kind(), outParam.placeholder());
                    cb.addStatement("$L", scope.assign(write.operand(), outVal));
                }
            }
        }
        ProcessTaskEmitter.emitPostActions(model, proc, scope, node.postActions(), cb);
    }

    private Value resolveEdgeSourceValue(ProcInfo proc, NodeSlot slot, String argName) {
        if (!slot.isCall()) {
            return new Value(CodeBlock.of("__out$L", slot.pc()), slot.outType().box(),
                    PlanModel.kindOf(slot.node().resultJavaType()), slot.node().resultJavaType());
        }
        ProcInfo callee = model.calleeOf(slot);
        ParamSlot param = callee == null ? null : callee.param(argName);
        if (param == null) {
            return new Value(CodeBlock.of("null"), PlanModel.OBJECT_TYPE, PlanModel.KIND_REF);
        }
        return new Value(CodeBlock.of("__res$L.$L()", slot.pc(), param.getter()),
                param.type(), param.kind(), param.placeholder());
    }

    private CodeBlock resolveCallHost(ProcInfo proc, ProcInfo callee, NodeSlot slot, MethodLocalScope scope) {
        if (slot.node().host() != null) {
            return scope.coerce(scope.render(slot.node().host()), callee.owner().entity(), PlanModel.KIND_REF);
        }
        if (proc.owner() != null && proc.owner().typeId().equals(callee.owner().typeId())) {
            return CodeBlock.of("self");
        }
        // 跨对象无锚点调用：按实例标识即席孵化宿主
        return CodeBlock.of("($T) ctx.spawn(new $T(ctx.nextInstanceId($S)))",
                callee.owner().entity(), callee.owner().entity(), "host");
    }

    private Map<Integer, Set<Integer>> detectBackEdges(ProcInfo proc) {
        Map<Integer, Set<Integer>> backEdges = new LinkedHashMap<>();
        Set<Integer> visited = new HashSet<>();
        Set<Integer> onStack = new HashSet<>();
        for (int entry : proc.entries()) {
            dfsBackEdges(proc, entry, visited, onStack, backEdges);
        }
        return backEdges;
    }

    private void dfsBackEdges(ProcInfo proc, int pc, Set<Integer> visited, Set<Integer> onStack,
                              Map<Integer, Set<Integer>> backEdges) {
        visited.add(pc);
        onStack.add(pc);
        NodeSlot slot = proc.node(pc);
        if (slot != null) {
            for (NextIR next : slot.node().nexts()) {
                int dst = next.targetPc();
                if (onStack.contains(dst)) {
                    backEdges.computeIfAbsent(dst, k -> new LinkedHashSet<>()).add(pc);
                } else if (!visited.contains(dst)) {
                    dfsBackEdges(proc, dst, visited, onStack, backEdges);
                }
            }
        }
        onStack.remove(pc);
    }

    /** 结构化判定：循环头不超过 2、图不过大、前向汇入度不超过 2（防重复展开膨胀）；否则走紧凑分发兜底 */
    private boolean isStructuredGraph(ProcInfo proc, Map<Integer, Set<Integer>> backEdgesByHeader) {
        if (backEdgesByHeader.size() > 2 || proc.nodes().size() > 32) {
            return false;
        }
        Map<Integer, Integer> forwardInDegree = new HashMap<>();
        for (NodeSlot slot : proc.nodes()) {
            for (NextIR next : slot.node().nexts()) {
                Set<Integer> tails = backEdgesByHeader.getOrDefault(next.targetPc(), Set.of());
                if (!tails.contains(slot.pc())) {
                    forwardInDegree.merge(next.targetPc(), 1, Integer::sum);
                }
            }
        }
        return forwardInDegree.values().stream().allMatch(deg -> deg <= 2);
    }

    /** 极端交叉多入口环兜底：保证任意画布连线 100% 可编译运行 */
    private void emitFallbackLoop(CodeBlock.Builder cb, ProcInfo proc, MethodLocalScope scope,
                                  Map<String, String> serviceFieldLookup, List<ParamSlot> outs) {
        cb.addStatement("java.util.ArrayDeque<Integer> __q = new java.util.ArrayDeque<>($L)", proc.nodes().size() + 2);
        for (int entry : proc.entries()) {
            cb.addStatement("__q.addLast($L)", entry);
        }
        cb.addStatement("int __guard = 0");
        cb.beginControlFlow("while (!__q.isEmpty())");
        cb.beginControlFlow("if (++__guard > 10000)");
        cb.addStatement("ctx.recordPublicProblem($S)", "零时间循环超过安全配额: " + proc.zhName());
        cb.addStatement("return $L", returnExpr(proc, outs, false));
        cb.endControlFlow();
        cb.beginControlFlow("switch (__q.removeFirst())");
        for (NodeSlot slot : proc.nodes()) {
            cb.beginControlFlow("case $L ->", slot.pc());
            emitNodeAction(cb, proc, slot, scope, serviceFieldLookup, outs, true);
            for (NextIR next : slot.node().nexts()) {
                if (!next.conditional()) {
                    cb.addStatement("__q.addLast($L)", next.targetPc());
                } else {
                    CodeBlock cond = ProcessTaskEmitter.judgeCode(model, next,
                            resolveEdgeSourceValue(proc, slot, next.conditionSource()));
                    cb.beginControlFlow("if ($L)", cond);
                    cb.addStatement("__q.addLast($L)", next.targetPc());
                    cb.endControlFlow();
                }
            }
            cb.endControlFlow();
        }
        // ECJ 严格语法：switch rule 后不允许尾随分号，不能用 addStatement（它会补 ";")
        cb.add("default -> {}\n");
        cb.endControlFlow();
        cb.endControlFlow();
    }

    private CodeBlock returnExpr(ProcInfo proc, List<ParamSlot> outs, boolean ok) {
        if (outs.isEmpty()) {
            return CodeBlock.of("$L", ok);
        }
        CodeBlock.Builder cb = CodeBlock.builder().add("new $T($L", outBoCn(proc), ok);
        for (ParamSlot out : outs) {
            cb.add(", $L", ok ? out.field() : out.defaultLiteral());
        }
        cb.add(")");
        return cb.build();
    }

    private static ArgBindingIR findBinding(List<ArgBindingIR> bindings, String argName) {
        for (ArgBindingIR b : bindings) {
            if (b.argName().equals(argName)) {
                return b;
            }
        }
        return null;
    }
}
