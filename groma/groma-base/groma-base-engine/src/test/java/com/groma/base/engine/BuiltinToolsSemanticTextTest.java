package com.groma.base.engine;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * 1202-7 收割的三个缺口内置算子语义回归（五语料实证使用：data 对象转文本 ×7、
 * scene 查询对象实例组 ×4、yjjcty 获取本体语义文本 ×1，此前一律生成 fail(unsupported) 分支）：
 * <ul>
 *   <li>text.objectToText / ontology.getOntologySemanticsText 共用 {@link BuiltinTools#objectToText}：
 *       实体按成员元数据表以中文成员名展开为 JSON；集合展开为 JSON 数组；循环引用截断；</li>
 *   <li>types.getOntologyInstArray 走 {@link BuiltinTools#ontologyInstances}：
 *       按类型中文名/编码筛选存活实例。</li>
 * </ul>
 */
class BuiltinToolsSemanticTextTest {

    /** 最小测试实体：一个基础成员 + 一个引用成员 + 一个集合成员 */
    private static final class StubEntity extends BaseSimEntity {
        private final String typeCode;
        private final String typeZhName;
        private Object status = "";
        private StubEntity peer;
        private final List<Object> cards = new java.util.ArrayList<>();

        StubEntity(String instanceId, String typeCode) {
            this(instanceId, typeCode, typeCode + "中文");
        }

        StubEntity(String instanceId, String typeCode, String typeZhName) {
            super(instanceId);
            this.typeCode = typeCode;
            this.typeZhName = typeZhName;
        }

        @Override public BaseSimEntity copy(GromaWorldContext ctx) {
            return new StubEntity(getInstanceId() + "_copy", typeCode, typeZhName);
        }

        @Override public String getTypeCode() {
            return typeCode;
        }

        @Override public String getTypeZhName() {
            return typeZhName;
        }

        @Override public List<GromaMemberMeta> memberMetas() {
            return List.of(new GromaMemberMeta("attr_status", "会话状态", "status", "BASE", "string", ""),
                    new GromaMemberMeta("attr_peer", "对端", "peer", "REF", "ref", ""),
                    new GromaMemberMeta("attr_cards", "卡片集合", "cards", "BASE", "collection", ""));
        }

        @Override public Object getMemberValue(String memberToken) {
            return switch (memberToken) {
                case "attr_status" -> status;
                case "attr_peer" -> peer;
                case "attr_cards" -> cards;
                default -> null;
            };
        }

        @Override public boolean setMemberValue(String memberToken, Object rawValue, GromaWorldContext ctx) {
            switch (memberToken) {
                case "attr_status" -> status = rawValue;
                case "attr_peer" -> peer = (StubEntity) rawValue;
                case "attr_cards" -> {
                    cards.clear();
                    if (rawValue instanceof Iterable<?> items) {
                        for (Object item : items) {
                            cards.add(item);
                        }
                    }
                }
                default -> {
                    return false;
                }
            }
            return true;
        }
    }

    @Test
    void objectToTextExpandsEntityWithChineseMemberKeys() {
        StubEntity entity = new StubEntity("inst_1", "Record");
        entity.setMemberValue("attr_status", "生成中", null);
        entity.setMemberValue("attr_peer", new StubEntity("inst_2", "Record"), null);
        entity.getMemberValue("attr_cards");
        ((List<Object>) entity.getMemberValue("attr_cards")).add("卡1");

        String text = BuiltinTools.objectToText(entity);
        Assertions.assertTrue(text.contains("\"会话状态\":\"生成中\""), "成员键必须是中文原名，实际 " + text);
        Assertions.assertTrue(text.contains("\"卡片集合\":[\"卡1\"]"), "集合成员展开为 JSON 数组");
        Assertions.assertTrue(text.contains("\"对端\":{\"会话状态\""), "引用成员深展开为中文语义 JSON");
        Assertions.assertEquals('{', text.charAt(0));
        Assertions.assertEquals('}', text.charAt(text.length() - 1));
    }

    @Test
    void objectToTextHandlesCollectionsScalarsAndCycles() {
        Assertions.assertEquals("null", BuiltinTools.objectToText(null));
        Assertions.assertEquals("\"纯文本\"", BuiltinTools.objectToText("纯文本"));

        StubEntity a = new StubEntity("cyc_a", "Node");
        StubEntity b = new StubEntity("cyc_b", "Node");
        a.setMemberValue("attr_peer", b, null);
        b.setMemberValue("attr_peer", a, null);
        String cyclic = BuiltinTools.objectToText(List.of(a));
        Assertions.assertTrue(cyclic.contains("[{"), "集合展开为数组");
        Assertions.assertTrue(cyclic.contains("\"对端\":\"cyc_a\""),
                "循环引用以实例标识字符串截断（b 的对端指回已在展开栈中的 a），实际 " + cyclic);
    }

    @Test
    void ontologyInstancesFiltersByTypeZhNameOrCode() {
        StubRuntime runtime = new StubRuntime();
        StubContext ctx = new StubContext(runtime);
        ctx.initializeOnLoop();

        Assertions.assertEquals(3, BuiltinTools.ontologyInstances(ctx, "").size(), "空语句返回全部实例");
        Assertions.assertEquals(2, BuiltinTools.ontologyInstances(ctx, "会话记录").size(),
                "按类型中文名全等筛选");
        Assertions.assertEquals(1, BuiltinTools.ontologyInstances(ctx, "SessionRecordManager").size(),
                "按类型编码筛选");
        Assertions.assertTrue(BuiltinTools.ontologyInstances(ctx, "不存在的类型").isEmpty(), "无命中返回空组");
    }

    /** 与 CollectionProxyEventClosureTest 同构的最小桩世界（仅实例注册表） */
    private static final class StubContext extends GromaWorldContext {
        StubContext(StubRuntime runtime) {
            super(runtime, "sess-onto", "场景1", 0L, 1000L, 42L);
        }

        @Override protected void buildInitialWorld() {
            register(new StubEntity("rec_1", "SessionRecord", "会话记录"));
            register(new StubEntity("rec_2", "SessionRecord", "会话记录"));
            register(new StubEntity("mgr_1", "SessionRecordManager", "会话记录管理"));
        }

        @Override protected BaseSimEntity newNamedInstance(String instanceId) {
            return new StubEntity(instanceId, "SessionRecord", "会话记录");
        }

        @Override protected Object newNamedCollection(String instanceId) {
            return new java.util.ArrayList<>();
        }
    }

    private static final class StubRuntime implements GromaModuleRuntime {
        private final GromaTriggerTable table = new GromaTriggerTable();

        @Override public String modelCode() {
            return "onto-probe";
        }

        @Override public String modelVersion() {
            return "1";
        }

        @Override public String modelLabel() {
            return "本体语义探针";
        }

        @Override public String modelId() {
            return "RM_ONTO";
        }

        @Override public long defaultStepMs() {
            return 1000L;
        }

        @Override public List<SceneDescriptor> scenes() {
            return List.of();
        }

        @Override public GromaTriggerTable triggerTable() {
            return table;
        }

        @Override public GromaWorldContext createSession(String sceneCode, String sessionId, long startEpochMs,
                                                         long finalStepMs, long seed,
                                                         java.util.Map<String, Object> initialOverrides) {
            return new StubContext(this);
        }

        @Override public BaseSimEntity newEntity(String typeCode, String instanceId) {
            return new StubEntity(instanceId, typeCode);
        }

        @Override public GromaProcessTask newProcess(String defKey, GromaWorldContext ctx, BaseSimEntity host,
                                                     java.util.Map<String, Object> args) {
            throw new UnsupportedOperationException("桩运行时不装配过程");
        }

        @Override public List<TypeDescriptor> types() {
            return List.of();
        }

        @Override public List<ProcessDescriptor> processes() {
            return List.of();
        }

        @Override public String indexMarkdown() {
            return "";
        }
    }
}
