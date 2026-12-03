package com.groma.studio.codegen.plan;

import com.groma.studio.codegen.plan.PlanModel.ParamSlot;
import com.groma.studio.codegen.plan.PlanModel.ProcInfo;
import com.groma.studio.codegen.plan.PlanModel.SceneInfo;
import com.groma.studio.codegen.plan.PlanModel.SceneMember;
import com.groma.studio.codegen.plan.PlanModel.TypeInfo;
import com.groma.studio.ir.CompilePlanIR.ManualStartIR;
import com.groma.studio.ir.GromaTypes;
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
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * S1b 场景 Controller + SceneService + 强类型出入参生成器（1201-3 收割，CLEAN_SERVICE_EXPORT 画像专用）：
 * <ol>
 *   <li>{Scene}Controller：纯协议接入与 REST 路由，暴露场景内各过程的输入 ReqDTO 与输出 RespVO，
 *       业务全部委派 I{Scene}SceneService，同时保留 /sessions 起停与快照端点兼容 2D/3D 态势面板；</li>
 *   <li>I{Scene}SceneService + Impl：管理会话上下文生命周期，编排调用领域 I{Type}Service 方法并完成
 *       Entity -> VO 转换（精准对齐 ModelConvertUtil.to{Code}VO / List stream map）；</li>
 *   <li>增强：SceneService 类名与领域 Service 去重防覆盖；跨对象同名方法按宿主编码消歧；
 *       KIND_REF 实体入参对外暴露为 String 实例标识并在服务层经 ctx.findInstance / spawn 自动绑定。</li>
 * </ol>
 */
public final class CleanSceneLayerEmitter {

    private static final ClassName SERVICE = ClassName.get("org.springframework.stereotype", "Service");
    private static final ClassName REST_CONTROLLER = ClassName.get("org.springframework.web.bind.annotation", "RestController");
    private static final ClassName REQUEST_MAPPING = ClassName.get("org.springframework.web.bind.annotation", "RequestMapping");
    private static final ClassName GET_MAPPING = ClassName.get("org.springframework.web.bind.annotation", "GetMapping");
    private static final ClassName POST_MAPPING = ClassName.get("org.springframework.web.bind.annotation", "PostMapping");
    private static final ClassName DELETE_MAPPING = ClassName.get("org.springframework.web.bind.annotation", "DeleteMapping");
    private static final ClassName REQUEST_BODY = ClassName.get("org.springframework.web.bind.annotation", "RequestBody");
    private static final ClassName REQUEST_PARAM = ClassName.get("org.springframework.web.bind.annotation", "RequestParam");
    private static final ClassName PATH_VARIABLE = ClassName.get("org.springframework.web.bind.annotation", "PathVariable");
    private static final ClassName SCHEMA_REQ_MODE = ClassName.get("io.swagger.v3.oas.annotations.media", "Schema", "RequiredMode");
    private static final ClassName TRIGGER_TABLE = ClassName.get("com.groma.base.engine", "GromaTriggerTable");
    private static final ClassName BASE_ENTITY = ClassName.get("com.groma.base.engine", "BaseSimEntity");
    private static final Set<String> RESERVED_CTRL_METHODS = Set.of(
            "startSession", "listSessions", "stepSession", "getSnapshot", "setSpeed", "pause", "resume", "stopSession"
    );

    /** 场景对外动作规约：过程 + 消歧后的动作方法名 + 宿主路径 + 强类型出入参契约 */
    public record SceneActionSpec(
            ProcInfo proc,
            String actionMethodName,
            List<String> hostPath,
            ClassName reqDtoCn,
            ClassName respVoCn,
            List<ParamSlot> ins,
            List<ParamSlot> outs
    ) {}

    private final PlanModel model;
    private final CfgMethodBodyEmitter cfgEmitter;
    private final CleanDomainServiceEmitter domainServiceEmitter;

    public CleanSceneLayerEmitter(PlanModel model, CfgMethodBodyEmitter cfgEmitter,
                                  CleanDomainServiceEmitter domainServiceEmitter) {
        this.model = model;
        this.cfgEmitter = cfgEmitter;
        this.domainServiceEmitter = domainServiceEmitter;
    }

    public ClassName sceneServiceIfaceCn(SceneInfo scene) {
        String stem = sceneServiceStem(scene);
        return ClassName.get(model.basePkg + ".service", "I" + stem + "Service");
    }

    public ClassName sceneServiceImplCn(SceneInfo scene) {
        String stem = sceneServiceStem(scene);
        return ClassName.get(model.basePkg + ".service.impl", stem + "ServiceImpl");
    }

    /** SceneService 类名守卫：与领域 Service 类名冲突时追加 Orchestrator 后缀 */
    private String sceneServiceStem(SceneInfo scene) {
        String candidate = scene.controllerSimple().replace("Controller", "");
        Set<String> domainSvcNames = new HashSet<>();
        for (TypeInfo t : model.types.values()) {
            domainSvcNames.add(t.service().simpleName());
        }
        if (domainSvcNames.contains("I" + candidate + "Service")) {
            return candidate + "Orchestrator";
        }
        return candidate;
    }

    /**
     * 收集归属当前场景的全部业务过程（场景自有过程 + 场景设计视图手动启动过程），
     * 并对与保留端点 / 相互冲突的动作名按宿主编码消歧。
     */
    public List<SceneActionSpec> resolveSceneActions(SceneInfo scene) {
        Map<String, ProcInfo> procMap = new LinkedHashMap<>();
        Map<String, List<String>> hostPaths = new LinkedHashMap<>();
        for (ProcInfo proc : model.procList) {
            if (proc.owner() != null && proc.owner().typeId().equals(scene.type().typeId())) {
                procMap.put(proc.defKey(), proc);
                hostPaths.put(proc.defKey(), List.of());
            }
        }
        for (ManualStartIR manual : model.manualStarts) {
            if (scene.type().typeId().equals(manual.typeId())) {
                ProcInfo target = model.procs.get(manual.targetDefKey());
                if (target != null && !procMap.containsKey(target.defKey())) {
                    procMap.put(target.defKey(), target);
                    hostPaths.put(target.defKey(), manual.hostPath() == null ? List.of() : manual.hostPath());
                }
            }
        }
        Set<String> usedNames = new HashSet<>(RESERVED_CTRL_METHODS);
        String sceneDtoPrefix = scene.controllerSimple().replace("SceneController", "").replace("Controller", "");
        List<SceneActionSpec> actions = new ArrayList<>();
        for (Map.Entry<String, ProcInfo> entry : procMap.entrySet()) {
            ProcInfo proc = entry.getValue();
            String baseName = proc.methodName();
            String candidate = baseName;
            if (!usedNames.add(candidate)) {
                String ownerPrefix = proc.owner() == null ? "indep"
                        : Character.toLowerCase(proc.owner().code().charAt(0)) + proc.owner().code().substring(1);
                candidate = ownerPrefix + PlanModel.cap(baseName);
                int seq = 2;
                while (!usedNames.add(candidate)) {
                    candidate = ownerPrefix + PlanModel.cap(baseName) + (seq++);
                }
            }
            ClassName reqCn = ClassName.get(model.basePkg + ".model.dto",
                    sceneDtoPrefix + PlanModel.cap(candidate) + "ReqDTO");
            ClassName respCn = ClassName.get(model.basePkg + ".model.vo",
                    sceneDtoPrefix + PlanModel.cap(candidate) + "RespVO");
            List<ParamSlot> ins = proc.params().stream().filter(ParamSlot::reads).toList();
            List<ParamSlot> outs = proc.params().stream().filter(ParamSlot::writes).toList();
            actions.add(new SceneActionSpec(proc, candidate, hostPaths.get(entry.getKey()), reqCn, respCn, ins, outs));
        }
        return List.copyOf(actions);
    }

    /** 一次性生成场景层的全部 ReqDTO、RespVO、I*SceneService、*SceneServiceImpl 与 *SceneController */
    public List<JavaFile> emitSceneAll(SceneInfo scene) {
        List<JavaFile> files = new ArrayList<>();
        List<SceneActionSpec> actions = resolveSceneActions(scene);
        for (SceneActionSpec act : actions) {
            if (!act.ins().isEmpty()) {
                files.add(emitReqDto(scene, act));
            }
            files.add(emitRespVo(scene, act));
        }
        files.addAll(emitSceneServicePair(scene, actions));
        files.add(emitCleanController(scene, actions));
        return files;
    }

    private List<JavaFile> emitSceneServicePair(SceneInfo scene, List<SceneActionSpec> actions) {
        ClassName ifaceCn = sceneServiceIfaceCn(scene);
        ClassName implCn = sceneServiceImplCn(scene);
        ClassName convertUtil = ClassName.get(model.basePkg + ".utils", "ModelConvertUtil");
        TypeSpec.Builder ib = TypeSpec.interfaceBuilder(ifaceCn)
                .addModifiers(Modifier.PUBLIC)
                .addJavadoc("场景「$L」业务编排服务接口\n", scene.zhName());
        TypeSpec.Builder cb = TypeSpec.classBuilder(implCn)
                .addModifiers(Modifier.PUBLIC)
                .addSuperinterface(ifaceCn)
                .addAnnotation(SERVICE)
                .addJavadoc("场景「$L」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO\n", scene.zhName())
                .addField(PlanModel.MODULE_RUNTIME, "moduleRuntime", Modifier.PRIVATE, Modifier.FINAL)
                .addField(PlanModel.SESSION_MANAGER, "sessionManager", Modifier.PRIVATE, Modifier.FINAL);
        // 统计并构造器注入场景动作所归属的各领域 Service
        Map<String, ClassName> domainServices = new LinkedHashMap<>();
        for (SceneActionSpec act : actions) {
            ProcInfo p = act.proc();
            String key = p.owner() == null ? "INDEPENDENT" : p.owner().typeId();
            ClassName svcCn = p.owner() == null ? domainServiceEmitter.independentServiceCn() : p.owner().service();
            domainServices.putIfAbsent(key, svcCn);
        }
        MethodSpec.Builder ctor = MethodSpec.constructorBuilder()
                .addModifiers(Modifier.PUBLIC)
                .addParameter(PlanModel.MODULE_RUNTIME, "moduleRuntime")
                .addParameter(PlanModel.SESSION_MANAGER, "sessionManager")
                .addStatement("this.moduleRuntime = moduleRuntime")
                .addStatement("this.sessionManager = sessionManager");
        Map<String, String> svcFields = new LinkedHashMap<>();
        for (Map.Entry<String, ClassName> entry : domainServices.entrySet()) {
            String simple = entry.getValue().simpleName();
            String stem = simple.startsWith("I") && simple.length() > 1 ? simple.substring(1) : simple;
            String fieldName = Character.toLowerCase(stem.charAt(0)) + stem.substring(1);
            svcFields.put(entry.getKey(), fieldName);
            cb.addField(FieldSpec.builder(entry.getValue(), fieldName, Modifier.PRIVATE, Modifier.FINAL).build());
            ctor.addParameter(entry.getValue(), fieldName);
            ctor.addStatement("this.$L = $L", fieldName, fieldName);
        }
        cb.addMethod(ctor.build());
        // 为每个场景动作生成强类型编排方法
        for (SceneActionSpec act : actions) {
            MethodSpec.Builder sig = MethodSpec.methodBuilder(act.actionMethodName())
                    .addModifiers(Modifier.PUBLIC, Modifier.ABSTRACT)
                    .returns(act.respVoCn())
                    .addParameter(PlanModel.STRING_TYPE, "sessionId");
            MethodSpec.Builder impl = MethodSpec.methodBuilder(act.actionMethodName())
                    .addAnnotation(Override.class)
                    .addModifiers(Modifier.PUBLIC)
                    .returns(act.respVoCn())
                    .addParameter(PlanModel.STRING_TYPE, "sessionId");
            if (!act.ins().isEmpty()) {
                sig.addParameter(act.reqDtoCn(), "req");
                impl.addParameter(act.reqDtoCn(), "req");
            }
            impl.addCode(buildSceneOrchestrationBody(scene, act, svcFields, convertUtil));
            ib.addMethod(sig.build());
            cb.addMethod(impl.build());
        }
        return List.of(
                JavaFile.builder(ifaceCn.packageName(), ib.build()).indent("    ").build(),
                JavaFile.builder(implCn.packageName(), cb.build()).indent("    ").build()
        );
    }

    private CodeBlock buildSceneOrchestrationBody(
            SceneInfo scene,
            SceneActionSpec act,
            Map<String, String> svcFields,
            ClassName convertUtil) {
        ProcInfo proc = act.proc();
        CodeBlock.Builder cb = CodeBlock.builder();
        if (!act.ins().isEmpty()) {
            cb.addStatement("$T safeReq = req != null ? req : new $T()", act.reqDtoCn(), act.reqDtoCn());
            for (ParamSlot in : act.ins()) {
                if (in.nonnull() && !externalDtoInputType(in).isPrimitive()) {
                    cb.beginControlFlow("if (safeReq.$L() == null)", in.getter());
                    cb.addStatement("throw new IllegalArgumentException($S)", "必填输入参数不能为空: " + in.zhName());
                    cb.endControlFlow();
                }
            }
        }
        cb.addStatement("boolean ephemeral = (sessionId == null || sessionId.isBlank())");
        cb.addStatement("String sid = ephemeral ? sessionManager.startSession(moduleRuntime, $S, $T.of(), null, true) : sessionId",
                scene.sceneCode(), Map.class);
        cb.beginControlFlow("try");
        cb.addStatement("$T ctx = sessionManager.require(sid).session()", PlanModel.WORLD_CTX);
        cb.addStatement("$T sceneHost = ($T) ctx.namedInstance($S)",
                scene.type().entity(), scene.type().entity(), "scene:" + scene.type().typeId());
        String ownerKey = proc.owner() == null ? "INDEPENDENT" : proc.owner().typeId();
        String svcField = svcFields.get(ownerKey);
        CodeBlock.Builder call = CodeBlock.builder().add("this.$L.$L(ctx", svcField, proc.methodName());
        if (proc.owner() != null) {
            if (proc.owner().typeId().equals(scene.type().typeId())) {
                call.add(", sceneHost");
            } else {
                ClassName ownerEntity = proc.owner().entity();
                if (!act.hostPath().isEmpty()) {
                    // 手动启动路径：经 GromaTriggerTable.resolveHost 按宿主链解析在途实例，缺失即席孵化
                    CodeBlock pathList = CodeBlock.join(
                            act.hostPath().stream().map(s -> CodeBlock.of("$S", s)).toList(), ", ");
                    cb.addStatement("$T __rawHost = $T.resolveHost(ctx, sceneHost, $T.of($L))",
                            BASE_ENTITY, TRIGGER_TABLE, List.class, pathList);
                    cb.addStatement("$T targetHost = __rawHost instanceof $T __typed ? __typed : ($T) ctx.spawn(new $T(ctx.nextInstanceId($S)))",
                            ownerEntity, ownerEntity, ownerEntity, ownerEntity, "host");
                } else {
                    cb.addStatement("$T targetHost = ($T) ctx.spawn(new $T(ctx.nextInstanceId($S)))",
                            ownerEntity, ownerEntity, ownerEntity, "host");
                }
                call.add(", targetHost");
            }
        }
        for (ParamSlot p : proc.params()) {
            if (p.reads()) {
                // KIND_REF 实体入参：对外为 String 实例标识，服务层按实例 id 绑定在途实例（缺失即席孵化）
                TypeInfo refInfo = PlanModel.KIND_REF.equals(p.kind()) ? model.typeOf(p.type()) : null;
                if (refInfo != null) {
                    String localArg = "__in_" + p.field();
                    ClassName refEntity = refInfo.entity();
                    cb.addStatement("$T $L = (safeReq.$L() == null || safeReq.$L().isBlank()) ? null "
                            + ": (ctx.findInstance(safeReq.$L()) instanceof $T __found ? __found : ($T) ctx.spawn(new $T(safeReq.$L())))",
                            refEntity, localArg, p.getter(), p.getter(), p.getter(),
                            refEntity, refEntity, refEntity, p.getter());
                    call.add(", $L", localArg);
                } else {
                    call.add(", safeReq.$L()", p.getter());
                }
            } else {
                call.add(", $L", p.defaultLiteral());
            }
        }
        call.add(")");
        cb.addStatement("$T vo = new $T()", act.respVoCn(), act.respVoCn());
        boolean inlined = cfgEmitter.canInlineAsMethod(proc);
        if (inlined && !act.outs().isEmpty()) {
            ClassName outBo = cfgEmitter.outBoCn(proc);
            cb.addStatement("$T resultBo = $L", outBo, call.build());
            cb.addStatement("vo.setSucceeded(resultBo.isSucceeded())");
            for (ParamSlot out : act.outs()) {
                cb.addStatement("vo.$L($L)", out.setter(),
                        toVoExpression(out, CodeBlock.of("resultBo.$L()", out.getter()), convertUtil));
            }
        } else if (proc.timeConsuming()) {
            cb.addStatement("$T launched = $L", PlanModel.PROCESS_TASK, call.build());
            cb.addStatement("vo.setSucceeded(launched != null)");
        } else {
            cb.addStatement("boolean ok = $L", call.build());
            cb.addStatement("vo.setSucceeded(ok)");
        }
        cb.addStatement("return vo");
        cb.nextControlFlow("finally");
        cb.beginControlFlow("if (ephemeral)");
        cb.addStatement("sessionManager.stopSession(sid)");
        cb.endControlFlow();
        cb.endControlFlow();
        return cb.build();
    }

    private JavaFile emitCleanController(SceneInfo scene, List<SceneActionSpec> actions) {
        ClassName sceneSvcIface = sceneServiceIfaceCn(scene);
        ClassName startDto = ClassName.get(model.basePkg + ".model.dto", DtoWsRepositoryLayerEmitter.startDtoSimple(scene));
        TypeSpec.Builder cb = TypeSpec.classBuilder(scene.controllerCn())
                .addModifiers(Modifier.PUBLIC)
                .addJavadoc("场景 REST 控制器：$L（Controller 仅负责协议接入与出入参暴露，业务逻辑委派 $T）\n",
                        scene.zhName(), sceneSvcIface)
                .addAnnotation(AnnotationSpec.builder(PlanModel.TAG)
                        .addMember("name", "$S", "[模型:" + model.modelLabel + "] " + scene.zhName())
                        .addMember("description", "$S", "方圆场景标准业务与推演接口 [modelCode="
                                + model.modelCode + ", sceneCode=" + scene.sceneCode() + "]")
                        .build())
                .addAnnotation(REST_CONTROLLER)
                .addAnnotation(AnnotationSpec.builder(REQUEST_MAPPING)
                        .addMember("value", "$S", "/api/v1/models/" + model.modelCode + "/scenes/" + scene.sceneCode())
                        .build())
                .addAnnotation(ProcessTaskEmitter.meta(scene.type().typeId(), scene.zhName() + "控制器", "CONTROLLER"))
                .addField(sceneSvcIface, "sceneService", Modifier.PRIVATE, Modifier.FINAL)
                .addField(PlanModel.MODULE_RUNTIME, "moduleRuntime", Modifier.PRIVATE, Modifier.FINAL)
                .addField(PlanModel.SESSION_MANAGER, "sessionManager", Modifier.PRIVATE, Modifier.FINAL);
        cb.addMethod(MethodSpec.constructorBuilder()
                .addModifiers(Modifier.PUBLIC)
                .addParameter(sceneSvcIface, "sceneService")
                .addParameter(PlanModel.MODULE_RUNTIME, "moduleRuntime")
                .addParameter(PlanModel.SESSION_MANAGER, "sessionManager")
                .addStatement("this.sceneService = sceneService")
                .addStatement("this.moduleRuntime = moduleRuntime")
                .addStatement("this.sessionManager = sessionManager")
                .build());
        // 1. 暴露场景内每一个业务过程方法（强类型出入参）
        for (SceneActionSpec act : actions) {
            ProcInfo proc = act.proc();
            ClassName verbMapping = selectHttpMapping(proc.zhName(), act.ins());
            String opId = (model.modelCode + "_" + scene.sceneCode() + "_" + act.actionMethodName())
                    .replaceAll("[^A-Za-z0-9_]", "_");
            MethodSpec.Builder mb = MethodSpec.methodBuilder(act.actionMethodName())
                    .addModifiers(Modifier.PUBLIC)
                    .returns(PlanModel.resultOf(act.respVoCn()))
                    .addAnnotation(AnnotationSpec.builder(PlanModel.OPERATION)
                            .addMember("operationId", "$S", opId)
                            .addMember("summary", "$S", proc.zhName())
                            .build())
                    .addAnnotation(AnnotationSpec.builder(PlanModel.API_RESPONSE)
                            .addMember("responseCode", "$S", "200")
                            .addMember("description", "$S", "调用成功，返回统一 Result 载荷")
                            .build())
                    .addAnnotation(AnnotationSpec.builder(verbMapping)
                            .addMember("value", "$S", "/" + act.actionMethodName())
                            .build());
            mb.addParameter(ParameterSpec.builder(PlanModel.STRING_TYPE, "sessionId")
                    .addAnnotation(AnnotationSpec.builder(REQUEST_PARAM)
                            .addMember("name", "$S", "sessionId")
                            .addMember("required", "false")
                            .build())
                    .addAnnotation(AnnotationSpec.builder(PlanModel.PARAMETER)
                            .addMember("description", "$S", "可选推演会话 ID；不传则按无状态业务接口直接执行")
                            .addMember("required", "false")
                            .build())
                    .build());
            if (act.ins().isEmpty()) {
                mb.addStatement("return $T.ok(sceneService.$L(sessionId))", PlanModel.RESULT, act.actionMethodName());
            } else if (verbMapping.equals(GET_MAPPING) || verbMapping.equals(DELETE_MAPPING)) {
                // GET / DELETE 自动拆分为 Query 参数并组装 ReqDTO
                CodeBlock.Builder pack = CodeBlock.builder().addStatement("$T req = new $T()", act.reqDtoCn(), act.reqDtoCn());
                for (ParamSlot in : act.ins()) {
                    TypeName paramType = externalDtoInputType(in).box();
                    mb.addParameter(ParameterSpec.builder(paramType, in.field())
                            .addAnnotation(AnnotationSpec.builder(REQUEST_PARAM)
                                    .addMember("name", "$S", in.field())
                                    .addMember("required", "$L", in.nonnull())
                                    .build())
                            .addAnnotation(AnnotationSpec.builder(PlanModel.PARAMETER)
                                    .addMember("description", "$S", in.zhName())
                                    .addMember("required", "$L", in.nonnull())
                                    .build())
                            .build());
                    pack.beginControlFlow("if ($L != null)", in.field());
                    pack.addStatement("req.$L($L)", in.setter(), in.field());
                    pack.endControlFlow();
                }
                mb.addCode(pack.build());
                mb.addStatement("return $T.ok(sceneService.$L(sessionId, req))", PlanModel.RESULT, act.actionMethodName());
            } else {
                mb.addParameter(ParameterSpec.builder(act.reqDtoCn(), "req")
                        .addAnnotation(AnnotationSpec.builder(REQUEST_BODY).addMember("required", "false").build())
                        .build());
                mb.addStatement("return $T.ok(sceneService.$L(sessionId, req))", PlanModel.RESULT, act.actionMethodName());
            }
            cb.addMethod(mb.build());
            // 收割（1203-3 定稿规范）：会话路径变体端点——sessionId 走路径（审计标准路由形态），
            // 与查询参数形态同源同 service，业务语义完全一致；GET/DELETE 动作保留查询参数形态
            if (verbMapping.equals(POST_MAPPING)) {
                MethodSpec.Builder pathMb = MethodSpec.methodBuilder(act.actionMethodName() + "InSession")
                        .addModifiers(Modifier.PUBLIC)
                        .returns(PlanModel.resultOf(act.respVoCn()))
                        .addAnnotation(AnnotationSpec.builder(PlanModel.OPERATION)
                                .addMember("operationId", "$S", opId + "_session")
                                .addMember("summary", "$S", proc.zhName() + "（会话沙盒内执行）")
                                .build())
                        .addAnnotation(AnnotationSpec.builder(verbMapping)
                                .addMember("value", "$S", "/sessions/{sessionId}/actions/" + act.actionMethodName())
                                .build());
                pathMb.addParameter(ParameterSpec.builder(PlanModel.STRING_TYPE, "sessionId")
                        .addAnnotation(PATH_VARIABLE).build());
                if (act.ins().isEmpty()) {
                    pathMb.addStatement("return $T.ok(sceneService.$L(sessionId))", PlanModel.RESULT, act.actionMethodName());
                } else {
                    pathMb.addParameter(ParameterSpec.builder(act.reqDtoCn(), "req")
                            .addAnnotation(AnnotationSpec.builder(REQUEST_BODY).addMember("required", "false").build())
                            .build());
                    pathMb.addStatement("return $T.ok(sceneService.$L(sessionId, req))", PlanModel.RESULT, act.actionMethodName());
                }
                cb.addMethod(pathMb.build());
            }
        }
        // 2. 兼容保留会话起停与快照端点（供 2D/3D 态势视口联调）
        cb.addMethod(MethodSpec.methodBuilder("startSession")
                .addModifiers(Modifier.PUBLIC)
                .addAnnotation(AnnotationSpec.builder(POST_MAPPING).addMember("value", "$S", "/sessions").build())
                .addParameter(ParameterSpec.builder(PlanModel.mapOfObjects(), "startParams")
                        .addAnnotation(AnnotationSpec.builder(REQUEST_BODY).addMember("required", "false").build())
                        .build())
                .returns(PlanModel.resultOf(PlanModel.STRING_TYPE))
                .addStatement("$T dto = $T.fromMap(startParams)", startDto, startDto)
                .addStatement("return $T.ok(sessionManager.startSession(moduleRuntime, $S, dto.getInitialOverrides(), dto.getSeed(), dto.getStartPaused()))",
                        PlanModel.RESULT, scene.sceneCode())
                .build());
        cb.addMethod(MethodSpec.methodBuilder("getSnapshot")
                .addModifiers(Modifier.PUBLIC)
                .addAnnotation(AnnotationSpec.builder(GET_MAPPING).addMember("value", "$S", "/sessions/{sessionId}/snapshot").build())
                .addParameter(ParameterSpec.builder(PlanModel.STRING_TYPE, "sessionId").addAnnotation(PATH_VARIABLE).build())
                .returns(PlanModel.resultOf(PlanModel.SNAPSHOT))
                .addStatement("return $T.ok(sessionManager.getSnapshot(sessionId))", PlanModel.RESULT)
                .build());
        return JavaFile.builder(scene.controllerCn().packageName(), cb.build()).indent("    ").build();
    }

    /** 领域对象引用入参对外暴露为 String 实例标识，确保 Jackson JSON 与 Query 参数 100% 可反序列化 */
    private TypeName externalDtoInputType(ParamSlot in) {
        if (PlanModel.KIND_REF.equals(in.kind()) && model.typeOf(in.type()) != null) {
            return PlanModel.STRING_TYPE;
        }
        return in.type();
    }

    private TypeName externalVoType(ParamSlot slot) {
        if (PlanModel.KIND_REF.equals(slot.kind())) {
            TypeInfo ref = model.typeOf(slot.type());
            if (ref != null) {
                return ref.vo();
            }
        }
        if (PlanModel.KIND_LIST.equals(slot.kind())) {
            String elemPlaceholder = GromaTypes.elementTypeOf(slot.placeholder());
            if (GromaTypes.isEntity(elemPlaceholder)) {
                TypeInfo elemType = model.types.get(GromaTypes.entityIdOf(elemPlaceholder));
                if (elemType != null) {
                    return PlanModel.listOf(elemType.vo());
                }
            }
        }
        return slot.type();
    }

    private CodeBlock toVoExpression(ParamSlot slot, CodeBlock rawExpr, ClassName convertUtil) {
        if (PlanModel.KIND_REF.equals(slot.kind())) {
            TypeInfo ref = model.typeOf(slot.type());
            if (ref != null) {
                return CodeBlock.of("$T.to$LVO($L)", convertUtil, ref.code(), rawExpr);
            }
        }
        if (PlanModel.KIND_LIST.equals(slot.kind())) {
            String elemPlaceholder = GromaTypes.elementTypeOf(slot.placeholder());
            if (GromaTypes.isEntity(elemPlaceholder)) {
                TypeInfo elemType = model.types.get(GromaTypes.entityIdOf(elemPlaceholder));
                if (elemType != null) {
                    return CodeBlock.of("$L == null ? $T.of() : $L.stream().map($T::to$LVO).toList()",
                            rawExpr, List.class, rawExpr, convertUtil, elemType.code());
                }
            }
        }
        return rawExpr;
    }

    /** HTTP 动词推导：查询系且入参全部 Query 友好（基本类型/String/枚举）走 GET；删除系走 DELETE；其余 POST */
    private ClassName selectHttpMapping(String zhName, List<ParamSlot> ins) {
        boolean allQueryFriendly = ins.stream().allMatch(in -> {
            TypeName t = externalDtoInputType(in);
            return t.isPrimitive() || PlanModel.STRING_TYPE.equals(t) || model.enumOf(t) != null;
        });
        if (!allQueryFriendly) {
            return POST_MAPPING;
        }
        if (zhName.startsWith("查询") || zhName.startsWith("加载")
                || zhName.startsWith("获取") || zhName.startsWith("列出")) {
            return ins.size() <= 3 ? GET_MAPPING : POST_MAPPING;
        }
        if (zhName.startsWith("删除") || zhName.startsWith("移除")) {
            return ins.size() <= 2 ? DELETE_MAPPING : POST_MAPPING;
        }
        return POST_MAPPING;
    }

    private JavaFile emitReqDto(SceneInfo scene, SceneActionSpec act) {
        TypeSpec.Builder tb = TypeSpec.classBuilder(act.reqDtoCn())
                .addModifiers(Modifier.PUBLIC)
                .addJavadoc("场景「$L」过程「$L」请求入参 DTO\n", scene.zhName(), act.proc().zhName())
                .addAnnotation(AnnotationSpec.builder(PlanModel.SCHEMA)
                        .addMember("title", "$S", act.proc().zhName() + "请求参数").build())
                .addAnnotation(ProcessTaskEmitter.meta(
                        act.proc().def().entityId() + "#req_" + act.actionMethodName(),
                        act.proc().zhName() + "入参", "REQ_DTO"));
        for (ParamSlot in : act.ins()) {
            TypeName dtoType = externalDtoInputType(in);
            tb.addField(FieldSpec.builder(dtoType, in.field(), Modifier.PRIVATE)
                    .addAnnotation(AnnotationSpec.builder(PlanModel.SCHEMA)
                            .addMember("title", "$S", in.zhName())
                            .addMember("requiredMode", "$T.$L", SCHEMA_REQ_MODE,
                                    in.nonnull() ? "REQUIRED" : "NOT_REQUIRED")
                            .build())
                    .addAnnotation(ProcessTaskEmitter.metaDir(in.entityId(), in.zhName(), "PARAM_IN", "IN"))
                    .build());
            tb.addMethod(MethodSpec.methodBuilder(in.getter()).addModifiers(Modifier.PUBLIC)
                    .returns(dtoType).addStatement("return this." + in.field()).build());
            tb.addMethod(MethodSpec.methodBuilder(in.setter()).addModifiers(Modifier.PUBLIC)
                    .addParameter(dtoType, "value").addStatement("this." + in.field() + " = value").build());
        }
        return JavaFile.builder(act.reqDtoCn().packageName(), tb.build()).indent("    ").build();
    }

    private JavaFile emitRespVo(SceneInfo scene, SceneActionSpec act) {
        TypeSpec.Builder tb = TypeSpec.classBuilder(act.respVoCn())
                .addModifiers(Modifier.PUBLIC)
                .addJavadoc("场景「$L」过程「$L」响应出参 VO\n", scene.zhName(), act.proc().zhName())
                .addAnnotation(AnnotationSpec.builder(PlanModel.SCHEMA)
                        .addMember("title", "$S", act.proc().zhName() + "响应结果").build())
                .addAnnotation(ProcessTaskEmitter.meta(
                        act.proc().def().entityId() + "#resp_" + act.actionMethodName(),
                        act.proc().zhName() + "出参", "RESP_VO"));
        tb.addField(FieldSpec.builder(TypeName.BOOLEAN, "succeeded", Modifier.PRIVATE)
                .addAnnotation(AnnotationSpec.builder(PlanModel.SCHEMA).addMember("title", "$S", "是否成功执行").build())
                .build());
        tb.addMethod(MethodSpec.methodBuilder("isSucceeded").addModifiers(Modifier.PUBLIC)
                .returns(TypeName.BOOLEAN).addStatement("return this.succeeded").build());
        tb.addMethod(MethodSpec.methodBuilder("setSucceeded").addModifiers(Modifier.PUBLIC)
                .addParameter(TypeName.BOOLEAN, "succeeded").addStatement("this.succeeded = succeeded").build());
        for (ParamSlot out : act.outs()) {
            TypeName voType = externalVoType(out);
            tb.addField(FieldSpec.builder(voType, out.field(), Modifier.PRIVATE)
                    .addAnnotation(AnnotationSpec.builder(PlanModel.SCHEMA).addMember("title", "$S", out.zhName()).build())
                    .addAnnotation(ProcessTaskEmitter.metaDir(out.entityId(), out.zhName(), "PARAM_OUT", "OUT"))
                    .build());
            tb.addMethod(MethodSpec.methodBuilder(out.getter()).addModifiers(Modifier.PUBLIC)
                    .returns(voType).addStatement("return this." + out.field()).build());
            tb.addMethod(MethodSpec.methodBuilder(out.setter()).addModifiers(Modifier.PUBLIC)
                    .addParameter(voType, "value").addStatement("this." + out.field() + " = value").build());
        }
        return JavaFile.builder(act.respVoCn().packageName(), tb.build()).indent("    ").build();
    }
}
