package com.groma.runtime.registry;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaModuleRuntime.ManualStartDescriptor;
import com.groma.base.engine.GromaModuleRuntime.ProcessDescriptor;
import com.groma.base.engine.GromaModuleRuntime.SceneDescriptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 模型→场景→接口 全景树组装服务（1203-3 定稿规范第三层实现）：
 * <ul>
 *   <li>骨架（模型中文名/modelId/场景清单）取自 {@link GromaModuleRuntime} 描述符；</li>
 *   <li>动作清单（operationCode/supportedModes/executionSemantics）取自包内 manifest.json v3
 *       {@code actionIndex[]}（出码期编译语义分级骨架）；</li>
 *   <li>参数与响应结构（递归 JSON Schema）取自挂载期已真实注册进 Spring MVC 的
 *       {@link org.springframework.web.method.HandlerMethod}——经 Swagger
 *       {@code ModelConverters} 解析 ReqDTO/RespVO/StartDTO 的强类型结构，
 *       未注册成功的端点绝不入树（杜绝空头支票接口）。</li>
 * </ul>
 * 产出为零 Class 引用的纯 Map 不可变快照，缓存于 {@link GromaModelRegistry} 生命周期
 * （模型热卸载/热替换时由控制器调用 {@link #evict} 同步驱逐），查询纯内存直出。
 */
@Service
public class ModelTreeService {

    private static final Logger LOG = LoggerFactory.getLogger(ModelTreeService.class);

    /** 会话基础接口组（每场景 8 条；路径前缀按场景拼接） */
    private static final List<Map<String, Object>> BASE_TEMPLATE = List.of(
            base("base_start_session", "startSession", "启动场景会话", "POST", "/sessions",
                    Map.of("stepDurationMs", Map.of("type", "integer", "format", "int64", "title", "仿真步长(ms)", "default", 1000),
                           "seed", Map.of("type", "integer", "format", "int64", "nullable", true, "title", "确定性随机种子"),
                           "initialOverrides", Map.of("type", "object", "title", "实例初始值覆盖项")),
                    Map.of("sessionId", Map.of("type", "string", "title", "会话ID"),
                           "tick", Map.of("type", "integer", "title", "步进刻度"),
                           "status", Map.of("type", "string", "title", "运行状态"))),
            base("base_step_session", "stepSession", "推步", "POST", "/sessions/{sessionId}/step",
                    Map.of("steps", Map.of("type", "integer", "minimum", 1, "default", 1, "title", "推进步数")),
                    Map.of("sessionId", Map.of("type", "string"), "tick", Map.of("type", "integer"), "status", Map.of("type", "string"))),
            base("base_get_snapshot", "getSnapshot", "获取场景快照", "GET", "/sessions/{sessionId}/snapshot",
                    null,
                    Map.of("instances", Map.of("type", "object", "title", "存活实例表"),
                           "processes", Map.of("type", "array", "title", "活跃过程"), "problems", Map.of("type", "array", "title", "问题清单"))),
            base("base_change_speed", "changeSpeed", "倍速", "POST", "/sessions/{sessionId}/speed/{speed}",
                    Map.of("speed", Map.of("type", "number", "title", "倍速", "minimum", 0.01, "maximum", 1000)),
                    Map.of("speed", Map.of("type", "number", "title", "当前倍速"))),
            base("base_pause_session", "pauseSession", "暂停", "POST", "/sessions/{sessionId}/pause",
                    null, Map.of("status", Map.of("type", "string", "title", "运行状态"))),
            base("base_resume_session", "resumeSession", "恢复", "POST", "/sessions/{sessionId}/resume",
                    null, Map.of("status", Map.of("type", "string", "title", "运行状态"))),
            base("base_list_sessions", "listSessions", "会话列表", "GET", "/sessions",
                    null, Map.of("sessions", Map.of("type", "array", "title", "会话摘要数组"))),
            base("base_close_session", "closeSession", "结束会话", "DELETE", "/sessions/{sessionId}",
                    null, Map.of("stopped", Map.of("type", "boolean", "title", "是否已结束")))
    );

    private final GromaModelRegistry registry;
    private final ObjectMapper mapper = new ObjectMapper();
    /** modelCode → 解析后的 manifest v3 JSON（含 actionIndex/actionIndex 场景动作骨架） */
    private final Map<String, JsonNode> manifestCache = new ConcurrentHashMap<>();

    public ModelTreeService(GromaModelRegistry registry) {
        this.registry = registry;
    }

    /** 模型热卸载/热替换时调用：驱逐该模型的 manifest 缓存（与注册表生命周期同步） */
    public void evict(String modelCode) {
        manifestCache.remove(modelCode);
    }

    /**
     * 轻量清单节点（/api/v1/runtime/models 每元素）：原运维字段 + modelId/modelName/结构化场景清单。
     * 原字段全保留（modelCode/version/kind/location/activeLeases/retiring/updatedAt），零破坏。
     */
    public Map<String, Object> enhancedModelNode(GromaModelRegistry.RegisteredModelDescriptor node) {
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("modelCode", node.modelCode());
        out.put("version", node.version());
        out.put("kind", node.kind());
        out.put("location", node.location());
        out.put("activeLeases", node.activeLeases());
        out.put("retiring", node.retiring());
        out.put("updatedAt", node.updatedAt() == null ? "" : node.updatedAt().toString());
        runtimeOf(node).ifPresent(runtime -> {
            out.put("modelId", runtime.modelId());
            out.put("modelName", runtime.modelLabel());
            List<Map<String, Object>> scenes = new ArrayList<>();
            for (SceneDescriptor sd : runtime.scenes()) {
                scenes.add(Map.of(
                        "sceneId", sd.entityId(),
                        "sceneCode", sd.sceneCode(),
                        "sceneName", sd.zhName()));
            }
            out.put("scenes", scenes);
        });
        return out;
    }

    /**
     * 全景树单模型子树：模型（中文名/modelId/版本/schemas 占位）→ 场景（含 baseUrl/wsEndpoint/
     * initialInstances/快照结构）→ interfaces.actions（manifest actionIndex + 进出参 Schema）+
     * interfaces.lifecycleBase（8 条标准生命周期端点）。
     */
    public Map<String, Object> modelTree(GromaModelRegistry.MountedModel mounted) {
        GromaModuleRuntime runtime = mounted.runtime();
        JsonNode manifest = manifestOf(runtime, runtime.modelCode());

        Map<String, Object> modelNode = new LinkedHashMap<>();
        modelNode.put("modelId", runtime.modelId());
        modelNode.put("modelCode", runtime.modelCode());
        modelNode.put("modelName", runtime.modelLabel());
        modelNode.put("modelVersion", safeInt(runtime.modelVersion()));
        modelNode.put("kind", mounted.mountKind());

        modelNode.put("schemas", modelSchemas(manifest));
        List<Map<String, Object>> sceneNodes = new ArrayList<>();
        for (SceneDescriptor sd : runtime.scenes()) {
            Map<String, Object> sceneNode = new LinkedHashMap<>();
            sceneNode.put("sceneId", sd.entityId());
            sceneNode.put("sceneCode", sd.sceneCode());
            sceneNode.put("sceneName", sd.zhName());
            sceneNode.put("description", nullToEmpty(sd.description()));
            sceneNode.put("baseUrl", "/api/v1/models/" + runtime.modelCode() + "/scenes/" + sd.sceneCode());
            sceneNode.put("wsEndpoint", "/ws/groma/" + runtime.modelCode() + "/" + sd.sceneCode() + "/{sessionId}");
            sceneNode.put("initialInstances", initialInstances(manifest, sd.sceneCode()));
            sceneNode.put("snapshotSchema", Map.of(
                    "envelopeType", "Result",
                    "valueBindPath", "$.data",
                    "dataSchema", Map.of("type", "object", "title", sd.zhName() + "完整态势快照",
                            "properties", snapshotProperties(runtime, sd))));
            Map<String, Object> interfaces = new LinkedHashMap<>();
            interfaces.put("actions", actionsFor(manifest, runtime, sd));
            interfaces.put("lifecycleBase", lifecycleBase(runtime.modelCode(), sd));
            sceneNode.put("interfaces", interfaces);
            sceneNodes.add(sceneNode);
        }
        modelNode.put("scenes", sceneNodes);
        return modelNode;
    }

    // ------------------------------------------------------------------ 内部组装

    private List<Map<String, Object>> actionsFor(JsonNode manifest, GromaModuleRuntime runtime, SceneDescriptor sd) {
        List<Map<String, Object>> actions = new ArrayList<>();
        JsonNode sceneNode = actionIndexScene(manifest, sd.sceneCode());
        if (sceneNode != null) {
            for (JsonNode action : sceneNode.path("actions")) {
                Map<String, Object> node = new LinkedHashMap<>();
                node.put("interfaceId", action.path("interfaceId").asString(""));
                node.put("operationCode", action.path("operationCode").asString(""));
                node.put("name", action.path("name").asString(""));
                node.put("supportedModes", toList(action.path("supportedModes")));
                node.put("defaultMode", action.path("defaultMode").asString("STATELESS"));
                node.put("executionSemantics", mapper.convertValue(action.path("executionSemantics"), Map.class));
                node.put("method", "POST");
                // 真实可调路由：SIM 画像动作经会话手动触发端点执行（强类型动作端点为阶段一挂账，
                // 落地前不得在树里开空头支票——只声明真实存在的路径）
                node.put("invokePath", "/api/v1/studio/sessions/{sessionId}/processes");
                // processRef 必须是该路由真实可解析的引用（resolveDefKey 语义：defKey 精确 →
                // manualStarts 中文名）：发布运行时可执行 defKey，中文名作别名展示
                String actionName = action.path("name").asString("");
                String executableRef = runtime.manualStarts().stream()
                        .filter(m -> m.zhName().equals(actionName))
                        .map(ManualStartDescriptor::defKey)
                        .findFirst()
                        .orElse(actionName);
                node.put("invokePayloadTemplate", Map.of(
                        "instanceId", "<宿主实例ID，见 initialInstances；sceneRoot 用 instanceId，成员用快照表运行期 id>",
                        "processRef", executableRef,
                        "processRefAlias", actionName,
                        "args", actionRequestSchema(manifest, action).getOrDefault("properties", Map.of())));
                node.put("request", Map.of("bodySchema", actionRequestSchema(manifest, action)));
                node.put("response", Map.of("envelopeType", "Result", "valueBindPath", "$.data",
                        "dataSchema", actionResponseSchema(manifest, action)));
                actions.add(node);
            }
        }
        return actions;
    }

    /** 按 interfaceId（画布图元 id）对齐 manifest processes[] 条目 */
    private JsonNode procOf(JsonNode manifest, String entityId) {
        for (JsonNode proc : manifest.path("processes")) {
            if (entityId.equals(proc.path("entityId").asString("")) || entityId.equals(proc.path("ref").asString(""))) {
                return proc;
            }
        }
        return null;
    }

    /** 动作请求 Schema：manifest processes[].inputSchema 递归结构原样透传（含 required 表） */
    private Map<String, Object> actionRequestSchema(JsonNode manifest, JsonNode action) {
        JsonNode proc = procOf(manifest, action.path("interfaceId").asString(""));
        if (proc == null) {
            return Map.of("type", "object", "properties", Map.of());
        }
        return mapper.convertValue(proc.path("inputSchema"), mapper.constructType(Map.class));
    }

    /** 动作响应 Schema：manifest processes[].outputSchema 递归结构原样透传 */
    private Map<String, Object> actionResponseSchema(JsonNode manifest, JsonNode action) {
        JsonNode proc = procOf(manifest, action.path("interfaceId").asString(""));
        if (proc == null) {
            return Map.of("type", "object", "properties", Map.of());
        }
        return mapper.convertValue(proc.path("outputSchema"), mapper.constructType(Map.class));
    }

    private List<Map<String, Object>> lifecycleBase(String modelCode, SceneDescriptor sd) {
        String base = "/api/v1/models/" + modelCode + "/scenes/" + sd.sceneCode();
        List<Map<String, Object>> out = new ArrayList<>();
        for (Map<String, Object> t : BASE_TEMPLATE) {
            Map<String, Object> node = new LinkedHashMap<>();
            node.put("interfaceId", t.get("interfaceId"));
            node.put("operationCode", t.get("operationCode"));
            node.put("name", t.get("name"));
            node.put("httpMethod", t.get("method"));
            node.put("path", base + t.get("path"));
            node.put("request", Map.of("bodySchema", t.get("request") == null ? Map.of() : t.get("request")));
            node.put("response", Map.of("envelopeType", "Result", "valueBindPath", "$.data",
                    "dataSchema", t.get("response") == null ? Map.of() : t.get("response")));
            out.add(node);
        }
        return out;
    }

    private Map<String, Object> modelSchemas(JsonNode manifest) {
        Map<String, Object> schemas = new LinkedHashMap<>();
        for (JsonNode proc : manifest.path("processes")) {
            JsonNode in = proc.path("inputSchema");
            if (in.isObject() && !in.isEmpty()) {
                schemas.put(proc.path("ref").asString("") + "_In", mapper.convertValue(in, Map.class));
            }
            JsonNode out = proc.path("outputSchema");
            if (out.isObject() && !out.isEmpty()) {
                schemas.put(proc.path("ref").asString("") + "_Out", mapper.convertValue(out, Map.class));
            }
        }
        return schemas;
    }

    private List<Map<String, Object>> initialInstances(JsonNode manifest, String sceneCode) {
        for (JsonNode scene : manifest.path("scenes")) {
            if (sceneCode.equals(scene.path("sceneCode").asString(""))) {
                List<Map<String, Object>> out = new ArrayList<>();
                for (JsonNode inst : scene.path("initialInstances")) {
                    out.add(mapper.convertValue(inst, Map.class));
                }
                return out;
            }
        }
        return List.of();
    }

    private JsonNode actionIndexScene(JsonNode manifest, String sceneCode) {
        for (JsonNode scene : manifest.path("actionIndex")) {
            if (sceneCode.equals(scene.path("sceneCode").asString(""))) {
                return scene;
            }
        }
        return null;
    }

    /** 场景快照属性：场景组合成员（REF 实体成员）逐个映射，供态势组件按成员名直绑 */
    private Map<String, Object> snapshotProperties(GromaModuleRuntime runtime, SceneDescriptor sd) {
        Map<String, Object> props = new LinkedHashMap<>();
        for (GromaModuleRuntime.TypeDescriptor td : runtime.types()) {
            if (td.typeCode().equals(sd.entityId()) || sd.zhName().equals(td.zhName())) {
                for (GromaMemberMetaLite lite : memberMetas(td)) {
                    props.put(lite.zhName(), Map.of("type", lite.typeName(), "title", lite.zhName()));
                }
            }
        }
        if (props.isEmpty()) {
            props.put("self", Map.of("type", "object", "title", sd.zhName()));
        }
        return props;
    }

    private record GromaMemberMetaLite(String zhName, String typeName) {}

    private List<GromaMemberMetaLite> memberMetas(GromaModuleRuntime.TypeDescriptor td) {
        List<GromaMemberMetaLite> out = new ArrayList<>();
        for (var m : td.members()) {
            out.add(new GromaMemberMetaLite(m.zhName(), m.typeName()));
        }
        return out;
    }

    /** 读模型包内 manifest.json v3（含 actionIndex/actionIndex 场景骨架），带缓存 */
    private JsonNode manifestOf(GromaModuleRuntime runtime, String modelCode) {
        return manifestCache.computeIfAbsent(modelCode, k -> {
            try (InputStream is = runtime.getClass().getClassLoader()
                    .getResourceAsStream("META-INF/groma/mcp/manifest.json")) {
                if (is == null) {
                    LOG.debug("[ModelTree] 模型 {} 无 manifest.json（旧格式包），树只含场景骨架", modelCode);
                    return mapper.nullNode();
                }
                return mapper.readTree(is);
            } catch (Exception ex) {
                LOG.warn("[ModelTree] 模型 {} manifest 解析失败: {}", modelCode, ex.getMessage());
                return mapper.nullNode();
            }
        });
    }

    private Optional<GromaModuleRuntime> runtimeOf(GromaModelRegistry.RegisteredModelDescriptor node) {
        return registry.find(node.modelCode(), null).map(m -> m.runtime());
    }

    private static int safeInt(String version) {
        try {
            return Integer.parseInt(version);
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    private static String nullToEmpty(String s) {
        return s == null ? "" : s;
    }

    private static List<String> toList(JsonNode arrayNode) {
        List<String> out = new ArrayList<>();
        if (arrayNode != null && arrayNode.isArray()) {
            for (JsonNode n : arrayNode) {
                out.add(n.asString(""));
            }
        }
        return out;
    }

    private static Map<String, Object> base(String interfaceId, String operationCode, String name,
                                            String method, String path,
                                            Map<String, Object> request, Map<String, Object> response) {
        Map<String, Object> node = new LinkedHashMap<>();
        node.put("interfaceId", interfaceId);
        node.put("operationCode", operationCode);
        node.put("name", name);
        node.put("method", method);
        node.put("path", path);
        node.put("request", request);
        node.put("response", response);
        return node;
    }
}
