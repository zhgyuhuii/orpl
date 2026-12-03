package com.groma.studio.codegen.plan;

import com.groma.studio.codegen.plan.PlanModel.NodeSlot;
import com.groma.studio.codegen.plan.PlanModel.ParamSlot;
import com.groma.studio.codegen.plan.PlanModel.ProcInfo;
import com.groma.studio.codegen.plan.PlanModel.TypeInfo;
import com.palantir.javapoet.AnnotationSpec;
import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.CodeBlock;
import com.palantir.javapoet.FieldSpec;
import com.palantir.javapoet.JavaFile;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.ParameterSpec;
import com.palantir.javapoet.TypeName;
import com.palantir.javapoet.TypeSpec;

import javax.lang.model.element.Modifier;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * S2 领域与独立过程 Service 生成器（1201-3 收割，CLEAN_SERVICE_EXPORT 画像专用）：
 * <ol>
 *   <li>每个带过程的对象类型生成 I{Type}Service + {Type}ServiceImpl；独立过程生成
 *       IIndependentProcessService + Impl；</li>
 *   <li>瞬时业务过程直接在方法体内输出结构化 CFG 逻辑，跨服务调用通过构造器注入目标
 *       Service 接口直接调用（@Lazy 免疫双向循环引用，零 @Qualifier 硬编码守住 NP-R08）；</li>
 *   <li>真正跨步进的耗时过程委托给 engine 层 *ProcessTask 并挂入 ctx.launch(task)，动静分离。</li>
 * </ol>
 */
public final class CleanDomainServiceEmitter {

    private static final ClassName SERVICE = ClassName.get("org.springframework.stereotype", "Service");
    private static final ClassName LAZY = ClassName.get("org.springframework.context.annotation", "Lazy");

    private final PlanModel model;
    private final CfgMethodBodyEmitter cfgEmitter;

    public CleanDomainServiceEmitter(PlanModel model, CfgMethodBodyEmitter cfgEmitter) {
        this.model = model;
        this.cfgEmitter = cfgEmitter;
    }

    public ClassName independentServiceCn() {
        return ClassName.get(model.basePkg + ".service", "IIndependentProcessService");
    }

    public ClassName independentServiceImplCn() {
        return ClassName.get(model.basePkg + ".service.impl", "IndependentProcessServiceImpl");
    }

    /** 生成所有过程的输出 OutBO 以及全部领域 Service / 独立过程 Service */
    public List<JavaFile> emitAllServicesAndOutBos() {
        List<JavaFile> files = new ArrayList<>();
        for (ProcInfo proc : model.procList) {
            JavaFile outBo = cfgEmitter.emitOutBoIfNeeded(proc);
            if (outBo != null) {
                files.add(outBo);
            }
        }
        for (TypeInfo type : model.types.values()) {
            List<ProcInfo> owned = model.procList.stream()
                    .filter(p -> p.owner() == type && !"INDEPENDENT".equals(p.ownerKind()))
                    .toList();
            if (!owned.isEmpty()) {
                files.addAll(emitServicePair(type.typeId(), type.zhName(), type.entity(),
                        type.service(), type.serviceImpl(), owned));
            }
        }
        List<ProcInfo> independents = model.procList.stream()
                .filter(p -> p.owner() == null && "INDEPENDENT".equals(p.ownerKind()))
                .toList();
        if (!independents.isEmpty()) {
            files.addAll(emitServicePair("INDEPENDENT", "独立过程", null,
                    independentServiceCn(), independentServiceImplCn(), independents));
        }
        return files;
    }

    private List<JavaFile> emitServicePair(
            String selfKey,
            String ownerLabelZh,
            ClassName selfEntityCn,
            ClassName ifaceCn,
            ClassName implCn,
            List<ProcInfo> procs) {
        TypeSpec.Builder ib = TypeSpec.interfaceBuilder(ifaceCn)
                .addModifiers(Modifier.PUBLIC)
                .addJavadoc("$L 业务过程服务接口\n", ownerLabelZh);
        TypeSpec.Builder cb = TypeSpec.classBuilder(implCn)
                .addModifiers(Modifier.PUBLIC)
                .addSuperinterface(ifaceCn)
                .addAnnotation(SERVICE)
                .addJavadoc("$L 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留\n", ownerLabelZh);
        // 扫描本服务内所有可内联过程调用到的外部宿主 Service，自动生成构造器注入（加 @Lazy 防双向环）
        Map<String, ClassName> requiredDeps = collectServiceDependencies(selfKey, procs);
        Map<String, String> fieldLookup = new LinkedHashMap<>();
        fieldLookup.put(selfKey, "this");
        if (!requiredDeps.isEmpty()) {
            MethodSpec.Builder ctor = MethodSpec.constructorBuilder().addModifiers(Modifier.PUBLIC);
            for (Map.Entry<String, ClassName> dep : requiredDeps.entrySet()) {
                String rawName = dep.getValue().simpleName().startsWith("I") && dep.getValue().simpleName().length() > 1
                        ? dep.getValue().simpleName().substring(1) : dep.getValue().simpleName();
                String fieldName = Character.toLowerCase(rawName.charAt(0)) + rawName.substring(1);
                fieldLookup.put(dep.getKey(), "this." + fieldName);
                cb.addField(FieldSpec.builder(dep.getValue(), fieldName, Modifier.PRIVATE, Modifier.FINAL).build());
                ctor.addParameter(ParameterSpec.builder(dep.getValue(), fieldName)
                        .addAnnotation(LAZY)
                        .build());
                ctor.addStatement("this.$L = $L", fieldName, fieldName);
            }
            cb.addMethod(ctor.build());
        }
        // 逐个过程生成接口声明与实现方法
        for (ProcInfo proc : procs) {
            TypeName retType = cfgEmitter.serviceReturnType(proc);
            MethodSpec.Builder sig = MethodSpec.methodBuilder(proc.methodName())
                    .addModifiers(Modifier.PUBLIC, Modifier.ABSTRACT)
                    .returns(retType)
                    .addJavadoc("过程「$L」\n", proc.zhName())
                    .addParameter(PlanModel.WORLD_CTX, "ctx");
            MethodSpec.Builder impl = MethodSpec.methodBuilder(proc.methodName())
                    .addAnnotation(Override.class)
                    .addModifiers(Modifier.PUBLIC)
                    .returns(retType)
                    .addParameter(PlanModel.WORLD_CTX, "ctx");
            if (selfEntityCn != null) {
                sig.addParameter(selfEntityCn, "self");
                impl.addParameter(selfEntityCn, "self");
            }
            for (ParamSlot p : proc.params()) {
                sig.addParameter(p.type(), p.field());
                impl.addParameter(p.type(), p.field());
            }
            if (cfgEmitter.canInlineAsMethod(proc)) {
                impl.addCode(cfgEmitter.emitMethodBody(proc, fieldLookup));
            } else {
                // 含真实耗时步进或跨拍维持条件的仿真过程：委托 engine 层 ProcessTask 执行
                CodeBlock.Builder taskCtor = CodeBlock.builder().add("new $T(ctx", proc.taskCn());
                if (selfEntityCn != null) {
                    taskCtor.add(", self");
                }
                for (ParamSlot p : proc.params()) {
                    taskCtor.add(", $N", p.field());
                }
                taskCtor.add(")");
                impl.addCode(ServiceLayerEmitter.userCodeRegion(proc));
                if (proc.timeConsuming()) {
                    impl.addStatement("$T task = $L", PlanModel.PROCESS_TASK, taskCtor.build());
                    impl.addStatement("ctx.launch(task)");
                    impl.addStatement("return task");
                } else {
                    impl.addStatement("return $L.startTopLevel()", taskCtor.build());
                }
            }
            ib.addMethod(sig.build());
            cb.addMethod(impl.build());
        }
        return List.of(
                JavaFile.builder(ifaceCn.packageName(), ib.build()).indent("    ").build(),
                JavaFile.builder(implCn.packageName(), cb.build()).indent("    ").build()
        );
    }

    private Map<String, ClassName> collectServiceDependencies(String selfKey, List<ProcInfo> procs) {
        Map<String, ClassName> deps = new LinkedHashMap<>();
        for (ProcInfo proc : procs) {
            if (!cfgEmitter.canInlineAsMethod(proc)) {
                continue;
            }
            for (NodeSlot slot : proc.nodes()) {
                if (!slot.isCall()) {
                    continue;
                }
                ProcInfo callee = model.calleeOf(slot);
                if (callee == null) {
                    continue;
                }
                String depKey = callee.owner() == null ? "INDEPENDENT" : callee.owner().typeId();
                if (depKey.equals(selfKey)) {
                    continue;
                }
                ClassName depIface = callee.owner() == null ? independentServiceCn() : callee.owner().service();
                deps.putIfAbsent(depKey, depIface);
            }
        }
        return deps;
    }
}
