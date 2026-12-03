package com.groma.base.engine;

import com.groma.base.common.container.ObservableEntityList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/**
 * R05 集合订阅事件闭环回归（1202-7 收割）：画布上两类此前永不触发的订阅——
 * <ul>
 *   <li>集合内置成员“长度”（SETTING-MEMBER length）的 v 订阅：集合增删由事件汇按长度 id 派发 v；</li>
 *   <li>经 PROXY 代理的元素属性 v 订阅：事件源是元素实体（成员写入 v），宿主经
 *       referrers 反向索引（集合成员 id / 代理 id）解出持有方。</li>
 * </ul>
 * 语料实证（znchyy 会话记录管理 designView_85c53527）：长度/生成过程内容/会话状态 三条
 * event=v 订阅此前注册到永不派发的键上；本测试为修复后的运行期回归。
 */
class CollectionProxyEventClosureTest {

    /** 最小测试实体：状态成员 + 集合成员（与 znchyy 会话记录管理/会话记录 同构） */
    private static final class StubEntity extends BaseSimEntity {
        private final String typeCode;
        private final String typeZhName;
        private final Map<String, Object> members = new LinkedHashMap<>();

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
            return List.of(new GromaMemberMeta("attr_status", "生成过程内容", "status", "BASE", "string", ""),
                    new GromaMemberMeta("attr_records", "会话记录列表", "records", "BASE", "collection", ""));
        }

        @Override public Object getMemberValue(String memberToken) {
            return members.get(memberToken);
        }

        @Override public boolean setMemberValue(String memberToken, Object rawValue, GromaWorldContext ctx) {
            Object old = members.put(memberToken, rawValue);
            ctx.onMemberChanged(this, memberToken, old, rawValue);
            return true;
        }

        /** 元素属性写入（带事件）：会话记录.生成过程内容 setter 的同构 */
        void setStatus(GromaWorldContext ctx, String value) {
            Object old = members.put("attr_status", value);
            ctx.onMemberChanged(this, "attr_status", old, value);
        }
    }

    /** 最小测试世界：两记录 + 一管理器（znchyy 会话记录管理 的同构） */
    private static final class StubContext extends GromaWorldContext {
        StubEntity record1;
        StubEntity record2;
        StubEntity manager;

        StubContext(StubRuntime runtime) {
            super(runtime, "sess-r05", "场景1", 0L, 1000L, 42L);
        }

        @Override protected void buildInitialWorld() {
            record1 = new StubEntity("rec_1", "SessionRecord", "会话记录");
            record2 = new StubEntity("rec_2", "SessionRecord", "会话记录");
            manager = new StubEntity("mgr_1", "SessionRecordManager", "会话记录管理");
            register(record1);
            register(record2);
            register(manager);
        }

        @Override protected BaseSimEntity newNamedInstance(String instanceId) {
            return new StubEntity(instanceId, "SessionRecord", "会话记录");
        }

        @Override protected Object newNamedCollection(String instanceId) {
            return new ArrayList<>();
        }
    }

    /** 触发表登记的桩运行时（仅通表；其余描述接口空实现） */
    private static final class StubRuntime implements GromaModuleRuntime {
        final GromaTriggerTable table = new GromaTriggerTable();

        @Override public String modelCode() {
            return "r05-probe";
        }

        @Override public String modelVersion() {
            return "1";
        }

        @Override public String modelLabel() {
            return "R05 集合订阅探针";
        }

        @Override public String modelId() {
            return "RM_R05";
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
                                                         Map<String, Object> initialOverrides) {
            return new StubContext(this);
        }

        @Override public BaseSimEntity newEntity(String typeCode, String instanceId) {
            return new StubEntity(instanceId, typeCode, typeCode + "中文名");
        }

        @Override public GromaProcessTask newProcess(String defKey, GromaWorldContext ctx, BaseSimEntity host,
                                                     Map<String, Object> args) {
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

    private record Fired(AtomicInteger count, AtomicReference<String> hostId) {
        Fired() {
            this(new AtomicInteger(), new AtomicReference<>(""));
        }

        GromaProcessStarter starter() {
            return (ctx, context, host) -> {
                count.incrementAndGet();
                hostId.set(host == null ? "" : host.getInstanceId());
            };
        }
    }

    /** 四参事件汇（长度 + 代理）挂接的受观察列表：与生成实体的 setter 接线同构 */
    @SuppressWarnings("unchecked")
    private static ObservableEntityList<Object> wiredList(StubContext ctx, StubEntity owner) {
        return new ObservableEntityList<>(new ArrayList<>(),
                ctx.collectionSinkWithProxies(owner, "attr_records",
                        List.of("attr_proxy"), List.of("attr_len")));
    }

    @Test
    void lengthSettingMemberFiresValueEventOnCollectionGrowth() {
        StubRuntime runtime = new StubRuntime();
        // 画布订阅形态：长度图元 v 触发 → 生成会话数据（事件源=持有方自身，上下文路径为空）
        Fired lengthV = new Fired();
        runtime.table.onEvent("SessionRecordManager", "attr_len", "v", "", null, List.of(), List.of(),
                lengthV.starter(), "长度值变化");

        StubContext ctx = new StubContext(runtime);
        ctx.initializeOnLoop();
        ctx.drainPendingEventsNow();

        ObservableEntityList<Object> list = wiredList(ctx, ctx.manager);
        list.add(ctx.record1);
        ctx.drainPendingEventsNow();
        Assertions.assertEquals(1, lengthV.count().get(), "集合加入应派发长度 v");
        Assertions.assertEquals("mgr_1", lengthV.hostId().get(), "长度 v 宿主应为持有方");

        list.add(ctx.record2);
        ctx.drainPendingEventsNow();
        Assertions.assertEquals(2, lengthV.count().get(), "再次加入累计派发");

        list.remove(1);
        ctx.drainPendingEventsNow();
        Assertions.assertEquals(3, lengthV.count().get(), "移除同样派发长度 v");
    }

    @Test
    void proxiedElementPropertyChangeResolvesHolderViaReferrers() {
        StubRuntime runtime = new StubRuntime();
        // 画布订阅形态：会话记录.生成过程内容 v 触发（经成员代理）→ 生成会话数据(this.会话记录列表)
        // 注册键 = 元素类型 + 属性 id；上下文沿 集合成员 id 反向索引解出持有方
        Fired proxyPropertyV = new Fired();
        runtime.table.onEvent("SessionRecord", "attr_status", "v", "", null, List.of("attr_records"), List.of(),
                proxyPropertyV.starter(), "代理属性值变化");

        StubContext ctx = new StubContext(runtime);
        ctx.initializeOnLoop();
        ctx.drainPendingEventsNow();

        ObservableEntityList<Object> list = wiredList(ctx, ctx.manager);
        list.add(ctx.record1);
        ctx.drainPendingEventsNow();
        Assertions.assertEquals(0, proxyPropertyV.count().get(), "元素仅入列不应触发属性订阅");

        ctx.record1.setStatus(ctx, "生成中");
        ctx.drainPendingEventsNow();
        Assertions.assertEquals(1, proxyPropertyV.count().get(),
                "元素属性变化应命中经代理的属性订阅");
        Assertions.assertEquals("mgr_1", proxyPropertyV.hostId().get(),
                "宿主应经 referrers 反向索引解出持有方（会话记录管理），而非元素自身");

        // 元素移出：反向索引解除，属性变化不再触发持有方订阅
        list.remove(0);
        ctx.drainPendingEventsNow();
        ctx.record1.setStatus(ctx, "已脱离");
        ctx.drainPendingEventsNow();
        Assertions.assertEquals(1, proxyPropertyV.count().get(), "元素出列后反向索引解除，订阅不再命中");
    }

    @Test
    void proxyTokenRedispatchAndReferrerIndexCoexist() {
        StubRuntime runtime = new StubRuntime();
        Fired proxyMa = new Fired();
        // 既有行为回归：代理图元订阅 ma（注册键 Box|代理id|ma）仍同步派发
        runtime.table.onEvent("SessionRecordManager", "attr_proxy", "ma", "", null, List.of(), List.of(),
                proxyMa.starter(), "代理元素加入");

        StubContext ctx = new StubContext(runtime);
        ctx.initializeOnLoop();
        ctx.drainPendingEventsNow();

        ObservableEntityList<Object> list = wiredList(ctx, ctx.manager);
        list.add(ctx.record1);
        ctx.drainPendingEventsNow();
        Assertions.assertEquals(1, proxyMa.count().get(), "代理 id 的 ma 同码事件保留");
        // 同一次加入同时入反向索引（双键），元素属性订阅即刻可用
        Fired viaProxyKey = new Fired();
        runtime.table.onEvent("SessionRecord", "attr_status", "v", "", null, List.of("attr_proxy"), List.of(),
                viaProxyKey.starter(), "经代理 id 的反向索引");
        ctx.record1.setStatus(ctx, "再变");
        ctx.drainPendingEventsNow();
        Assertions.assertEquals(1, viaProxyKey.count().get(), "代理 id 反向索引同样可解析持有方");
        Assertions.assertEquals("mgr_1", viaProxyKey.hostId().get());
    }
}
