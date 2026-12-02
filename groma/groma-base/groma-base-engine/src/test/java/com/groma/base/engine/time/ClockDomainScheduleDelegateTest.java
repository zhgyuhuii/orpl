package com.groma.base.engine.time;

import com.groma.base.engine.GromaTimeSystem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * 时统接线对拍（1202-6）：会话时间轮迁移 ClockDomain 后，调度委托与
 * GromaTimeSystem 直连逐值等价（同参同锚同序列），保证行为等价迁移。
 */
class ClockDomainScheduleDelegateTest {

    private static final long ANCHOR = 1_000_000_000_000L;
    private static final long STEP_MS = 500L;

    @Test
    void maxReachableSpeedMatchesDirectGromaTimeSystem() {
        ClockDomain domain = new ClockDomain("parity-max", ANCHOR, STEP_MS, 1.0D, ANCHOR);
        GromaTimeSystem direct = new GromaTimeSystem(STEP_MS, ANCHOR);
        Assertions.assertEquals(direct.maxReachableSpeed(), domain.maxReachableSpeed());
        Assertions.assertTrue(domain.maxReachableSpeed() >= 1.0D);
    }

    @Test
    void nextDeadlineParityAcrossSpeedsAndStepOrders() {
        ClockDomain domain = new ClockDomain("parity-deadline", ANCHOR, STEP_MS, 1.0D, ANCHOR);
        GromaTimeSystem direct = new GromaTimeSystem(STEP_MS, ANCHOR);
        long[] nows = {ANCHOR, ANCHOR + 120_000_000L, ANCHOR + 3 * STEP_MS * 1_000_000L};
        double[] speeds = {1.0D, 0.5D, 2.0D, 1.0D};
        long stepOrder = 1L;
        for (int i = 0; i < speeds.length; i++) {
            long now = nows[Math.min(i, nows.length - 1)];
            long expected = direct.nextDeadlineNano(now, stepOrder, speeds[i]);
            long actual = domain.nextDeadlineNanoForStep(now, stepOrder, speeds[i]);
            Assertions.assertEquals(expected, actual, "stepOrder=" + stepOrder + " speed=" + speeds[i]);
            stepOrder++;
        }
    }

    @Test
    void unfreezeReturnsShiftedMillis() {
        ClockDomain domain = new ClockDomain("parity-freeze", ANCHOR, STEP_MS, 1.0D, ANCHOR);
        domain.freeze(ANCHOR);
        Assertions.assertTrue(domain.isFrozen());
        long shifted = domain.unfreeze(ANCHOR + 250_000_000L);
        // 与 GromaTimeSystem.exitDebugFreezeAndShiftDeadline 同源：返回顺延毫秒
        GromaTimeSystem direct = new GromaTimeSystem(STEP_MS, ANCHOR);
        direct.enterDebugFreeze(ANCHOR);
        long directShifted = direct.exitDebugFreezeAndShiftDeadline(ANCHOR + 250_000_000L);
        Assertions.assertEquals(directShifted, shifted);
        Assertions.assertFalse(domain.isFrozen());
        // 未冻结时恢复返回 0
        Assertions.assertEquals(0L, domain.unfreeze(ANCHOR));
    }

    @Test
    void cursorPublishesOnAdvanceWhileSchedulerBeatsIndependently() {
        ClockDomain domain = new ClockDomain("parity-cursor", ANCHOR, STEP_MS, 1.0D, ANCHOR);
        Assertions.assertEquals(-1L, domain.pullPublishedTick());
        // 时间轮到点后由 stepDueSessions 调 advanceTo 发布游标：500ms 处应发布 0 基起步段后的刻度
        domain.advanceTo(ANCHOR + STEP_MS * 1_000_000L);
        Assertions.assertTrue(domain.pullPublishedTick() >= 0L,
                "过起步段后应已发布刻度，实际=" + domain.pullPublishedTick());
    }
}
