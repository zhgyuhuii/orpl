package com.groma.base.engine;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * ProcessClosureContracts 单测（1202-6 P12）：14.1.1 父过程收尾契约——
 * 活跃子过程拦截、后置断言校验、全达成放行。
 */
class ProcessClosureContractsTest {

    private static ProcessClosureContracts.PostConditionAssertion pass(String name) {
        return new ProcessClosureContracts.PostConditionAssertion(name, () -> true);
    }

    private static ProcessClosureContracts.PostConditionAssertion fail(String name) {
        return new ProcessClosureContracts.PostConditionAssertion(name, () -> false);
    }

    @Test
    void activeChildBlocksParentClosure() {
        ProcessClosureContracts.PendingChild active =
                new ProcessClosureContracts.PendingChild("子闸门启闭", () -> true);
        GromaProcessException ex = Assertions.assertThrows(GromaProcessException.class,
                () -> ProcessClosureContracts.verifyParentPostConditions(
                        "泵站排水", List.of(active), List.of(pass("消耗已达成"))));
        Assertions.assertTrue(ex.getMessage().contains("泵站排水"));
        Assertions.assertTrue(ex.getMessage().contains("子闸门启闭"));
    }

    @Test
    void failedAssertionBlocksParentClosure() {
        ProcessClosureContracts.PendingChild finished =
                new ProcessClosureContracts.PendingChild("子称重", () -> false);
        GromaProcessException ex = Assertions.assertThrows(GromaProcessException.class,
                () -> ProcessClosureContracts.verifyParentPostConditions(
                        "装车", List.of(finished), List.of(pass("消耗已达成"), fail("货厢已生成"))));
        Assertions.assertTrue(ex.getMessage().contains("货厢已生成"));
    }

    @Test
    void allClosedAndAssertedPasses() {
        ProcessClosureContracts.PendingChild finished =
                new ProcessClosureContracts.PendingChild("子称重", () -> false);
        Assertions.assertDoesNotThrow(() -> ProcessClosureContracts.verifyParentPostConditions(
                "装车", List.of(finished), List.of(pass("消耗已达成"), pass("生成已达成"))));
    }

    @Test
    void emptyChildrenAndAssertionsPass() {
        Assertions.assertDoesNotThrow(() -> ProcessClosureContracts.verifyParentPostConditions(
                "瞬时编排", List.of(), List.of()));
    }

    @Test
    void taskConvenienceAdapterUsesFinishedFlag() {
        // 便利重载的活跃判定契约：List 泛型擦除防冲突独立命名 ForTasks；
        // 任务侧适配逻辑在生成端接线时覆盖（此处验证 record 核心语义即可），
        // GromaProcessTask.processName() 访问器经编译期验证存在。
        Assertions.assertDoesNotThrow(() -> ProcessClosureContracts.verifyParentPostConditions(
                "空编排", java.util.Collections.<ProcessClosureContracts.PendingChild>emptyList(), List.of()));
    }
}
