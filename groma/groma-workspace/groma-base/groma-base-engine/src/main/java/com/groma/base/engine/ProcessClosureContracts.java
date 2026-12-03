package com.groma.base.engine;

import java.util.List;
import java.util.function.BooleanSupplier;

/**
 * 《方圆语言标准-1117》14.1.1 父过程收尾契约校验（1202-6 P12 收割）：
 * 无附加代码的父过程自身不重复执行消耗/生成/状态转换，但子过程全部结束后，
 * 必须显式校验「声明动作均已达成」与「无遗留活跃/等待子过程」——由生成代码在父过程收尾点调用。
 * <p>
 * 其余标准节律（14.5.2 执行周期 P、14.5.3/14.5.4 闭式收尾、14.5.5 pca/pcd、
 * 9.4.7 lastEnd 级联、12.5.3 暂停/终止条件）已由 {@link GromaProcessTask} 与
 * {@link AbstractWorldSession} 内建实现，本类不重复承接。
 * </p>
 */
public final class ProcessClosureContracts {

    private ProcessClosureContracts() {
    }

    /** 待收尾子过程参与者：显示名 + 活跃判定（生成端适配 {@code () -> !task.finished()}） */
    public record PendingChild(String displayName, BooleanSupplier stillActive) {
    }

    /** 后置断言：描述 + 校验函数（生成端按父过程「消耗/生成/状态转换」声明逐条生成） */
    public record PostConditionAssertion(String description, BooleanSupplier check) {
    }

    /**
     * 父过程正常收尾前契约校验：存在活跃/等待子过程、或任一后置断言未达成时抛
     * {@link GromaProcessException}（收尾即失败，绝不静默放行）。
     */
    public static void verifyParentPostConditions(String parentProcessName,
                                                  List<PendingChild> children,
                                                  List<PostConditionAssertion> assertions) {
        for (PendingChild child : children) {
            if (child != null && child.stillActive().getAsBoolean()) {
                throw new GromaProcessException("父过程 [" + parentProcessName
                        + "] 正常结束前仍存在未收尾的活跃/等待子过程: " + child.displayName());
            }
        }
        for (PostConditionAssertion assertion : assertions) {
            if (assertion != null && !assertion.check().getAsBoolean()) {
                throw new GromaProcessException("父过程 [" + parentProcessName
                        + "] 后置动作校验失败：" + assertion.description());
            }
        }
    }

    /** 生成端便利重载：直接从任务列表适配（活跃判定 = !finished()）。泛型擦除后与核心重载同签名，故独立命名 */
    public static void verifyParentPostConditionsForTasks(String parentProcessName,
                                                          List<GromaProcessTask> childTasks,
                                                          List<PostConditionAssertion> assertions) {
        List<PendingChild> children = childTasks.stream()
                .map(t -> new PendingChild(t.processName(), () -> !t.finished()))
                .toList();
        verifyParentPostConditions(parentProcessName, children, assertions);
    }
}
