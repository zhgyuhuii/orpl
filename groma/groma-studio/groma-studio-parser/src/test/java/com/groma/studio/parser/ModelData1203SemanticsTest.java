package com.groma.studio.parser;

import com.groma.studio.ir.CompilePlanIR;
import com.groma.studio.ir.GromaModuleIR;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * 1203-1 收割回归（模型7 计算器AI构建 + 模型8 多继承，docs/model-data）：
 * <ul>
 *   <li>断流1：正向输出锚点线（源=过程输出端口 → 目标=形参/成员）必须进 writes——
 *       修复前四则运算 raw.writes 全空、运算结果算出即扔；</li>
 *   <li>断流2：场景调用点 firstStart 标记必须注册默认启动——修复前四个测试场景一拍不跑；</li>
 *   <li>断流3：消耗关系的入向连线（对象 → 过程）必须进 postActions——修复前 3-b 消耗 100% 丢失；</li>
 *   <li>裁定记录：两模型 triggers 无线上判断（withJudge=0）且无定值 → ConditionJudgeUtil /
 *       ModelConstants 空发射是正确行为（1203-1 缺陷1/2 对该语料不属实，机制本身存在）。</li>
 * </ul>
 */
class ModelData1203SemanticsTest {

    static Path corpus(String name) {
        for (Path p = Path.of("").toAbsolutePath(); p != null; p = p.getParent()) {
            for (Path c : List.of(p.resolve("docs/model-data").resolve(name),
                    p.resolve("groma/docs/model-data").resolve(name))) {
                if (Files.isRegularFile(c)) {
                    return c;
                }
            }
        }
        return null;
    }

    @Test
    void calculatorForwardOutputAnchorsReachWritesAndFirstStartScenesStart() {
        Path a = corpus("2-a.json");
        org.junit.jupiter.api.Assumptions.assumeTrue(a != null, "model-data 语料不入库，缺失时跳过");
        GromaModuleIR ir = new AbModelMergerAndParser().parse(a, corpus("2-b.json"));
        CompilePlanIR plan = ir.compilePlan();

        // 断流1：加法的第一节点（加）必须把结果写回 形参 结果
        CompilePlanIR.ProcessDefIR add = plan.processDefs().stream()
                .filter(d -> "加法".equals(d.zhName())).findFirst().orElseThrow();
        CompilePlanIR.NodeIR addNode = add.nodes().get(0);
        Assertions.assertEquals(1, addNode.writes().size(), "加法工具节点必须有正向输出回写");
        Assertions.assertTrue(addNode.writes().get(0).operand() instanceof CompilePlanIR.ParamIR,
                "回写目标应是 OUT 形参 结果");
        // 赋值节点把结果写进成员（最新结果）
        CompilePlanIR.NodeIR assign = add.nodes().get(1);
        Assertions.assertEquals(1, assign.writes().size(), "赋值节点必须有正向回写");
        Assertions.assertTrue(assign.writes().get(0).operand() instanceof CompilePlanIR.MemberPathIR,
                "赋值回写目标应是 最新结果 成员");

        // 断流2：四个 firstStart 测试场景 + 综合测试 defaultStart 全部进默认启动（场景 typeId 维度）
        long sceneStarts = plan.defaultStarts().stream()
                .map(CompilePlanIR.DefaultStartIR::typeId)
                .filter(id -> ir.scenes().stream().anyMatch(s -> s.entityId().equals(id)))
                .count();
        Assertions.assertTrue(sceneStarts >= 5, "五个测试场景（加/减/乘/除/综合）都应随场景启动，实际 "
                + sceneStarts);

        // 裁定记录：该模型无线上判断、无定值——空 ConditionJudgeUtil / ModelConstants 是正确发射
        Assertions.assertEquals(0, plan.triggers().stream().filter(t -> !t.judge().isEmpty()).count());
        Assertions.assertEquals(0, ir.constants().size());
    }

    @Test
    void multiInheritanceIncomingConsumptionEdgesBecomePostActions() {
        Path a = corpus("3-a.json");
        org.junit.jupiter.api.Assumptions.assumeTrue(a != null, "model-data 语料不入库，缺失时跳过");
        GromaModuleIR ir = new AbModelMergerAndParser().parse(a, corpus("3-b.json"));
        CompilePlanIR plan = ir.compilePlan();

        // 消耗线挂在类型/场景视图的调用点上 → 后置动作在接线层（defaultStarts/manualStarts/triggers）
        long consumePosts = plan.defaultStarts().stream().map(CompilePlanIR.DefaultStartIR::postActions)
                .flatMap(List::stream)
                .filter(p -> "CONSUME".equals(p.kind()))
                .count()
                + plan.manualStarts().stream().map(CompilePlanIR.ManualStartIR::postActions)
                .flatMap(List::stream)
                .filter(p -> "CONSUME".equals(p.kind()))
                .count()
                + plan.triggers().stream().map(CompilePlanIR.TriggerIR::postActions)
                .flatMap(List::stream)
                .filter(p -> "CONSUME".equals(p.kind()))
                .count();
        Assertions.assertTrue(consumePosts >= 2, "3-b 两条入向消耗线（事件 v/a）必须成为接线层 CONSUME 后置动作，实际 "
                + consumePosts);
    }
}
