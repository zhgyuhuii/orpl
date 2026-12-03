package com.groma.studio.codegen;

import com.groma.studio.codegen.plan.SubProcessGraphPlanner;
import com.groma.studio.codegen.plan.SubProcessGraphPlanner.EdgeSpec;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * SubProcessGraphPlanner 单测（1202-6 P07/P09）：数据流融合入口推断、
 * 纯环图兜底、显式 firstStart 优先、锚点门控判定。
 */
class SubProcessGraphPlannerTest {

    @Test
    void explicitFirstStartTakesPriority() {
        List<String> entries = SubProcessGraphPlanner.inferEntryNodesWithDataflow(
                Set.of("p1", "p2"), List.of(), Map.of(), Map.of(), Set.of("p2"));
        Assertions.assertEquals(List.of("p2"), entries);
    }

    @Test
    void invocationEdgeGivesTargetNonZeroInDegree() {
        List<String> entries = SubProcessGraphPlanner.inferEntryNodesWithDataflow(
                Set.of("p1", "p2"),
                List.of(new EdgeSpec("e1", "p1", null, "p2", null)),
                Map.of(), Map.of(), Set.of());
        Assertions.assertEquals(List.of("p1"), entries);
    }

    @Test
    void dataflowWriterGivesReaderNonZeroInDegree() {
        // 无显式调用边：p1 写对象 o，p2 读对象 o —— p2 不得再被误判为零入度入口（VAL-004）
        List<String> entries = SubProcessGraphPlanner.inferEntryNodesWithDataflow(
                Set.of("p1", "p2"), List.of(),
                Map.of("o1", Set.of("p1")),
                Map.of("o1", Set.of("p2")),
                Set.of());
        Assertions.assertEquals(List.of("p1"), entries);
    }

    @Test
    void pureCycleFallsBackToFirstCanvasNode() {
        // A→B→A 全部入度 ≥ 1：兜底取画布首节点作为唯一循环头
        List<String> entries = SubProcessGraphPlanner.inferEntryNodesWithDataflow(
                new java.util.LinkedHashSet<>(List.of("A", "B")),
                List.of(new EdgeSpec("e1", "A", null, "B", null),
                        new EdgeSpec("e2", "B", null, "A", null)),
                Map.of(), Map.of(), Set.of());
        Assertions.assertEquals(List.of("A"), entries);
    }

    @Test
    void selfLoopEdgeDoesNotBlockEntry() {
        // 自环调用边（回边重入）不计入前驱入度：p1 仍是合法入口
        List<String> entries = SubProcessGraphPlanner.inferEntryNodesWithDataflow(
                Set.of("p1"),
                List.of(new EdgeSpec("e1", "p1", null, "p1", null)),
                Map.of(), Map.of(), Set.of());
        Assertions.assertEquals(List.of("p1"), entries);
    }

    @Test
    void anchorGatedDetectionByPortId() {
        EdgeSpec gated = new EdgeSpec("e1", "p1", "out-0", "p2", "> 0");
        EdgeSpec plain = new EdgeSpec("e2", "p1", null, "p3", null);
        EdgeSpec blank = new EdgeSpec("e3", "p1", "  ", "p4", null);
        Assertions.assertTrue(SubProcessGraphPlanner.isAnchorGatedInvocation(gated));
        Assertions.assertFalse(SubProcessGraphPlanner.isAnchorGatedInvocation(plain));
        Assertions.assertFalse(SubProcessGraphPlanner.isAnchorGatedInvocation(blank));
        Assertions.assertFalse(SubProcessGraphPlanner.isAnchorGatedInvocation(null));
    }
}
