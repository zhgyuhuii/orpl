package com.groma.studio.parser;

import com.groma.studio.ir.CompilePlanIR;
import com.groma.studio.ir.GromaModuleIR;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/**
 * R05 集合订阅闭环与占位过程名回归（1202-7 收割，znchyy + data 双语料实证）：
 * <ul>
 *   <li>长度订阅：znchyy 会话记录管理 designView_85c53527 的 长度 --[event=v]--> 生成会话数据——
 *       此前注册到永不派发的键（长度图元无事件源）；现注册为 持有方类型|长度id|v 且上下文路径为空，
 *       事件由集合事件汇按长度 id 派发（引擎侧回归见 CollectionProxyEventClosureTest）；</li>
 *   <li>代理属性订阅：会话记录列表.成员代理.生成过程内容 --[event=v]--> 生成会话数据——
 *       此前路径断在 PROXY 图元（pathSourcesOf 不认 proxy 线型）；现注册键为
 *       元素类型|属性 id、上下文路径=[集合成员 id]（引擎按其维护 referrers 反向索引）；</li>
 *   <li>占位过程名：data 语料 24 例 类过程N+有效 purpose（类过程3=增加元素 等）——
 *       过程 zhName 回退 purpose，杜绝 LeiGuoCheng3 式无意义类名。</li>
 * </ul>
 */
class R05SubscriptionAndNamingTest {

    private static final Path REPO_ROOT = Path.of("").toAbsolutePath();

    /** 语料文件定位：优先仓库 docs/，回退 docs/model/（语料不入库，缺失时跳过） */
    private static Path corpusFile(String file) {
        for (Path p = REPO_ROOT; p != null; p = p.getParent()) {
            for (Path candidate : List.of(p.resolve("docs").resolve(file), p.resolve("groma").resolve("docs").resolve(file),
                    p.resolve("docs/model").resolve(file))) {
                if (Files.isRegularFile(candidate)) {
                    return candidate;
                }
            }
        }
        return null;
    }

    private static GromaModuleIR parsePair(String aFile, String bFile) {
        Path a = corpusFile(aFile);
        Path b = corpusFile(bFile);
        Assumptions.assumeTrue(a != null && b != null, "语料 " + aFile + "/" + bFile + " 不在仓库内，跳过");
        return new AbModelMergerAndParser().parse(a, b);
    }

    @Test
    void znchyyLengthSubscriptionRegistersOnHolderTypeWithEmptyContextPath() {
        GromaModuleIR ir = parsePair("znchyy-a.json", "znchyy-b.json");
        CompilePlanIR plan = ir.compilePlan();

        // 长度图元进类型定义：会话记录管理.会话记录列表 → 长度
        CompilePlanIR.TypeDefIR manager = plan.types().stream()
                .filter(t -> "会话记录管理".equals(t.zhName())).findFirst().orElseThrow();
        Assertions.assertFalse(manager.lengthMembers().isEmpty(),
                "znchyy 会话记录管理必须解析出集合长度内置成员");
        CompilePlanIR.LengthMemberIR length = manager.lengthMembers().get(0);
        Assertions.assertEquals("长度", length.zhName());
        Assertions.assertFalse(length.collectionMemberId().isEmpty());
        Assertions.assertFalse(length.lengthMemberId().isEmpty());

        // 长度订阅注册键：持有方类型|长度id|v；上下文路径为空（事件源=持有方自身）
        Optional<CompilePlanIR.TriggerIR> lengthTrigger = plan.triggers().stream()
                .filter(t -> "v".equals(t.eventCode()) && length.lengthMemberId().equals(t.memberToken()))
                .findFirst();
        Assertions.assertTrue(lengthTrigger.isPresent(), "长度 v 触发器必须注册");
        Assertions.assertEquals(manager.entityId(), lengthTrigger.get().sourceTypeId(),
                "长度触发源类型应为持有方类型（会话记录管理）");
        Assertions.assertTrue(lengthTrigger.get().contextPath().isEmpty(),
                "长度触发上下文路径应为空（上下文=事件源=持有方），实际 " + lengthTrigger.get().contextPath());
    }

    @Test
    void znchyyProxiedPropertySubscriptionRegistersOnElementTypeViaCollectionToken() {
        GromaModuleIR ir = parsePair("znchyy-a.json", "znchyy-b.json");
        CompilePlanIR plan = ir.compilePlan();

        CompilePlanIR.TypeDefIR manager = plan.types().stream()
                .filter(t -> "会话记录管理".equals(t.zhName())).findFirst().orElseThrow();
        Assertions.assertFalse(manager.proxies().isEmpty(), "znchyy 会话记录管理必须解析出成员代理");
        CompilePlanIR.ProxyDefIR proxy = manager.proxies().get(0);
        Assertions.assertFalse(proxy.elementTypeId().isEmpty(), "代理定义必须携带元素类型");

        // 代理属性订阅注册键：元素类型|属性id|v；上下文路径=[集合成员 id]
        Optional<CompilePlanIR.TriggerIR> proxiedV = plan.triggers().stream()
                .filter(t -> "v".equals(t.eventCode())
                        && !t.contextPath().isEmpty()
                        && proxy.collectionMemberId().equals(t.contextPath().get(0)))
                .findFirst();
        Assertions.assertTrue(proxiedV.isPresent(), "经代理的元素属性 v 触发器必须注册");
        Assertions.assertEquals(proxy.elementTypeId(), proxiedV.get().sourceTypeId(),
                "代理属性触发源类型应为集合元素类型（会话记录），实际 " + proxiedV.get().sourceTypeId());
        Assertions.assertEquals(1, proxiedV.get().contextPath().size(),
                "代理链应剔除 PROXY 跳点，上下文路径仅保留集合成员 id");
    }

    @Test
    void dataBusinessDefsCarryNoPlaceholderNames() {
        GromaModuleIR ir = parsePair("data-a.json", "data-b.json");
        CompilePlanIR plan = ir.compilePlan();

        // 画布上的 类过程N（purpose=增加元素/清空/移除元素…，data 语料 24 例）全部是内置算子库模板，
        // 经 BUILTIN_TOOL_TOPS 排除后不得进入业务过程定义；effectiveProcessLabel（1202-7 收割）
        // 兜底保证即便未来语料出现占位名业务过程，zhName 也回退 purpose 而非产生占位类名
        Assertions.assertTrue(plan.processDefs().stream().noneMatch(d -> d.zhName().matches("^(类过程|过程|过程成员|对象|关联对象)\\s*\\d*$")),
                "业务过程 zhName 不得残留画布占位名");
        Assertions.assertTrue(plan.processDefs().stream().noneMatch(d -> "增加元素".equals(d.zhName()) && d.nodes().isEmpty()),
                "内置集合算子模板不得作为空体业务过程混入");
    }
}
