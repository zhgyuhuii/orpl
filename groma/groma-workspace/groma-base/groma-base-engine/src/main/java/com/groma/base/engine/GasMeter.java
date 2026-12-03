package com.groma.base.engine;

/**
 * 字节码级循环燃气表（1202-7 架构收割，ASM 织入护栏的运行期内核）：
 * 织入器（groma-compiler-hotswap 的 BytecodeGuardrailWeaver）在模型字节码的每条循环回边
 * 静态调用 {@link #chargeLoop()}——按线程累加、预算耗尽即抛 {@link GasQuotaExceededException}。
 * 与节点级"零时间循环配额"（GromaProcessTask，护解释器走查）互补：本表护住任意生成节点体内、
 * 手写代码框与热补丁字节码里的原生循环——存量引擎管不到的最后一层。
 * <p>
 * 预算起点：{@link #resetBudget()} 由过程任务入口（startTopLevel / runProcess）调用；
 * 配置：{@code groma.gas.loop-quota}（单预算内最多回边数，默认 5,000,000）。
 * 无锁形态：线程私有预算（NP-R05 禁阻塞监视器锁）。
 * </p>
 */
public final class GasMeter {

    /** 单预算内允许通过的最大循环回边数 */
    public static final long DEFAULT_LOOP_QUOTA = 5_000_000L;

    private static final long LOOP_QUOTA = Long.getLong("groma.gas.loop-quota", DEFAULT_LOOP_QUOTA);

    private static final ThreadLocal<Long> BUDGET = ThreadLocal.withInitial(() -> LOOP_QUOTA);

    private GasMeter() {
    }

    /** 循环回边计费（织入器在每条回边 GOTO 前插入）；预算耗尽抛配额熔断异常 */
    public static void chargeLoop() {
        long remaining = BUDGET.get() - 1L;
        if (remaining < 0L) {
            BUDGET.set(LOOP_QUOTA);
            throw new GasQuotaExceededException(
                    "字节码循环配额熔断：单预算回边数超过 " + LOOP_QUOTA + "（疑似失控循环）");
        }
        BUDGET.set(remaining);
    }

    /** 过程任务入口重置当前线程预算（新过程 = 新预算窗口） */
    public static void resetBudget() {
        BUDGET.set(LOOP_QUOTA);
    }

    /** 当前线程剩余预算（测试与观测用） */
    public static long remainingBudget() {
        return BUDGET.get();
    }

    /** 测试用：按给定配额覆盖当前线程预算 */
    /** 测试用：按给定配额覆盖当前线程预算（跨模块测试可见） */
    public static void setBudgetForTest(long quota) {
        BUDGET.set(quota);
    }
}
