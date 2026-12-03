package com.groma.runtime.registry;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaWorldContext;
import com.groma.runtime.registry.GromaModelRegistry.MountedModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

/**
 * 全景树组装服务单测（1203-3 定稿规范第三层落地断言）：
 * manifest v3 actionIndex 骨架 → actions 节点；processes[].input/outputSchema 递归结构原样透传
 * （回归护栏：参数 schema 必须是对象而非 String.valueOf 字符串化垃圾）；initialInstances/
 * enhancedModelNode/lifecycleBase 组装。
 */
class ModelTreeServiceTest {

    private GromaModelRegistry registry;
    private ModelTreeService service;
    private GromaModuleRuntime runtime;

    @BeforeEach
    void setUp() {
        registry = new GromaModelRegistry(mock(com.groma.base.engine.runtime.GromaSessionManager.class),
                null, null, null);
        service = new ModelTreeService(registry);
        runtime = new GromaModuleRuntime() {
            @Override public String modelCode() { return "tree-demo"; }
            @Override public String modelVersion() { return "3"; }
            @Override public String modelLabel() { return "树演示模型"; }
            @Override public String modelId() { return "m-tree-demo-0001"; }
            @Override public long defaultStepMs() { return 1000L; }
            @Override public String indexMarkdown() { return "# tree-demo"; }
            @Override public List<ProcessDescriptor> processes() { return List.of(); }
            @Override public List<ManualStartDescriptor> manualStarts() {
                return List.of(new ManualStartDescriptor("dv:designView_calc_add", "加法", "ent-calc",
                        List.of("数a", "数b")));
            }
            @Override public GromaTriggerTable triggerTable() { return new GromaTriggerTable(); }
            @Override public GromaWorldContext createSession(String sceneCode, String sessionId,
                    long startEpochMs, long finalStepMs, long seed, Map<String, Object> initialOverrides) { return null; }
            @Override public BaseSimEntity newEntity(String typeCode, String instanceId) { return null; }
            @Override public GromaProcessTask newProcess(String defKey, GromaWorldContext ctx,
                    BaseSimEntity host, Map<String, Object> args) { return null; }
            @Override public List<SceneDescriptor> scenes() {
                return List.of(new SceneDescriptor("demoScene", "演示场景", "测试场景", "ent-scene-1"));
            }
            @Override public List<TypeDescriptor> types() {
                return List.of(
                        new TypeDescriptor("ent-calc", "计算器", "ent-calc", List.of(
                                new GromaMemberMeta("shuA", "数a", "shuA", "BASE", "number", ""),
                                new GromaMemberMeta("result", "结果", "result", "BASE", "number", ""))),
                        // 场景自体类型（typeCode == 场景 entityId）：快照结构映射它的组合成员
                        new TypeDescriptor("ent-scene-1", "演示场景", "ent-scene-1", List.of(
                                new GromaMemberMeta("calc", "计算器实例", "calc", "REF", "ent-calc", ""),
                                new GromaMemberMeta("result", "最新结果", "result", "BASE", "number", ""))));
            }
        };
        registry.registerClasspathModel(runtime, "test-classpath");
    }

    @Test
    @SuppressWarnings("unchecked")
    void treeCarriesActionSkeletonAndRecursiveSchemaPassthrough() {
        Map<String, Object> tree = service.modelTree(new MountedModel(runtime, "classpath"));
        assertEquals("m-tree-demo-0001", tree.get("modelId"));
        assertEquals("tree-demo", tree.get("modelCode"));

        List<Map<String, Object>> scenes = (List<Map<String, Object>>) tree.get("scenes");
        assertEquals(1, scenes.size());
        Map<String, Object> scene = scenes.get(0);
        assertEquals("/api/v1/models/tree-demo/scenes/demoScene", scene.get("baseUrl"));
        assertEquals("/ws/groma/tree-demo/demoScene/{sessionId}", scene.get("wsEndpoint"));

        // initialInstances：manifest scenes[].initialInstances 直出
        List<Map<String, Object>> instances =
                (List<Map<String, Object>>) scene.get("initialInstances");
        assertEquals(1, instances.size());
        assertEquals("inst-calc-1", instances.get(0).get("instanceId"));

        // actions：actionIndex 骨架 + schema 透传
        Map<String, Object> interfaces = (Map<String, Object>) scene.get("interfaces");
        List<Map<String, Object>> actions =
                (List<Map<String, Object>>) interfaces.get("actions");
        assertEquals(1, actions.size());
        Map<String, Object> action = actions.get(0);
        assertEquals("jiaFa", action.get("operationCode"));
        assertEquals(List.of("STATELESS", "SESSION"), action.get("supportedModes"));
        assertEquals("STATELESS", action.get("defaultMode"));
        Map<String, Object> semantics = (Map<String, Object>) action.get("executionSemantics");
        assertEquals("SYNC_OPERATOR", semantics.get("kind"));
        assertEquals(Boolean.FALSE, semantics.get("timeConsuming"));
        // 真实可调路由（第一层强类型端点落地前不开空头支票）
        assertEquals("/api/v1/studio/sessions/{sessionId}/processes", action.get("invokePath"));
        // invokePayloadTemplate.processRef 必须是路由真实可解析的 defKey（回归护栏：曾误发布
        // operationCode，触发端 resolveDefKey 不认，PROCESS_NOT_FOUND）
        Map<String, Object> payload = (Map<String, Object>) action.get("invokePayloadTemplate");
        assertEquals("dv:designView_calc_add", payload.get("processRef"));
        assertEquals("加法", payload.get("processRefAlias"));

        // 请求 Schema：递归对象原样透传（非字符串化），required 表来自 manifest
        Map<String, Object> request = (Map<String, Object>) action.get("request");
        Map<String, Object> bodySchema = (Map<String, Object>) request.get("bodySchema");
        assertEquals("object", bodySchema.get("type"));
        Map<String, Object> props = (Map<String, Object>) bodySchema.get("properties");
        Map<String, Object> shuA = (Map<String, Object>) props.get("数a");
        assertEquals("number", shuA.get("type"));
        List<String> required = (List<String>) bodySchema.get("required");
        assertTrue(required.contains("数a") && required.contains("数b"));

        // 响应 Schema：Result 信封 + $.data 绑定路径 + outputSchema 透传
        Map<String, Object> response = (Map<String, Object>) action.get("response");
        assertEquals("Result", response.get("envelopeType"));
        assertEquals("$.data", response.get("valueBindPath"));
        Map<String, Object> dataSchema = (Map<String, Object>) response.get("dataSchema");
        Map<String, Object> outProps = (Map<String, Object>) dataSchema.get("properties");
        assertNotNull(outProps.get("结果"));

        // lifecycleBase：8 条标准生命周期端点
        List<Map<String, Object>> lifecycleBase =
                (List<Map<String, Object>>) interfaces.get("lifecycleBase");
        assertEquals(8, lifecycleBase.size());
    }

    @Test
    @SuppressWarnings("unchecked")
    void snapshotSchemaMapsSceneCompositeMembers() {
        Map<String, Object> tree = service.modelTree(new MountedModel(runtime, "classpath"));
        Map<String, Object> scene =
                ((List<Map<String, Object>>) tree.get("scenes")).get(0);
        Map<String, Object> snapshot = (Map<String, Object>) scene.get("snapshotSchema");
        assertEquals("Result", snapshot.get("envelopeType"));
        assertEquals("$.data", snapshot.get("valueBindPath"));
        Map<String, Object> dataSchema = (Map<String, Object>) snapshot.get("dataSchema");
        Map<String, Object> props = (Map<String, Object>) dataSchema.get("properties");
        // 场景自体类型成员（REF 实体成员 + BASE 成员）逐个映射，供态势组件按成员名直绑
        assertTrue(props.containsKey("计算器实例"));
        assertTrue(props.containsKey("最新结果"));
        assertEquals("ent-calc", ((Map<?, ?>) props.get("计算器实例")).get("type"));
    }

    @Test
    @SuppressWarnings("unchecked")
    void enhancedNodeAddsModelIdAndStructuredScenes() {
        var descriptor = registry.listModels().get(0);
        Map<String, Object> node = service.enhancedModelNode(descriptor);
        assertEquals("m-tree-demo-0001", node.get("modelId"));
        assertEquals("树演示模型", node.get("modelName"));
        List<Map<String, Object>> scenes = (List<Map<String, Object>>) node.get("scenes");
        assertEquals(1, scenes.size());
        Map<String, Object> scene = scenes.get(0);
        assertEquals("demoScene", scene.get("sceneCode"));
        assertEquals("ent-scene-1", scene.get("sceneId"));
        // 原运维字段零破坏
        assertEquals("tree-demo", node.get("modelCode"));
        assertTrue(node.containsKey("activeLeases"));
        assertTrue(node.containsKey("retiring"));
    }

    @Test
    void evictClearsManifestCacheAndTreeStaysSelfContained() {
        Map<String, Object> first = service.modelTree(new MountedModel(runtime, "classpath"));
        service.evict("tree-demo");
        Map<String, Object> second = service.modelTree(new MountedModel(runtime, "classpath"));
        assertEquals(first.get("modelId"), second.get("modelId"));
        // 未知动作（无 processes 对齐）不产生垃圾字段，回退空 schema
        Map<String, Object> tree = second;
        assertNotNull(tree.get("schemas"));
        assertFalse(((Map<?, ?>) tree.get("schemas")).isEmpty());
    }
}
