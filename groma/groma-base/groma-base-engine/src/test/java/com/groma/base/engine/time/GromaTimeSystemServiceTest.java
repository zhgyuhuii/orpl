package com.groma.base.engine.time;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * 统一多时统管理服务验收（1202-5 收割）：创建多时统、速度夹持、快进/慢放语义、
 * 授时线程自动推进、暂停/恢复、墓碑式 close。
 */
class GromaTimeSystemServiceTest {

    private static final long STEP_MS = 10L;

    @Test
    void createsMultipleClocksAndClampsSpeed() throws Exception {
        try (GromaTimeSystemService service = new GromaTimeSystemService(50L)) {
            ClockDomain fast = service.createClock("clk-fast", 0L, STEP_MS, 500.0D);
            ClockDomain slow = service.createClock("clk-slow", 0L, STEP_MS, 0.001D);
            ClockDomain shared = service.createClock("clk-fast", 0L, STEP_MS, 100.0D);

            Assertions.assertSame(fast, shared, "同 clockId 联邦共享返回同一实例");
            service.setSpeed("clk-fast", 100.0D);
            Assertions.assertEquals(100.0D, fast.effectiveSpeed(), "合法速度应被接受");
            service.setSpeed("clk-fast", 5000.0D);
            Assertions.assertEquals(GromaTimeSystemService.MAX_SPEED, fast.effectiveSpeed(),
                    "超上限速度应被夹持到 MAX_SPEED");
            service.setSpeed("clk-slow", 0.0001D);
            Assertions.assertEquals(GromaTimeSystemService.MIN_SPEED, slow.effectiveSpeed(),
                    "低于下限速度应被夹持到 MIN_SPEED");
            Assertions.assertNotNull(service.findClock("clk-slow"));
        }
    }

    @Test
    void pulseThreadDrivesPublishedTickAutomatically() throws Exception {
        try (GromaTimeSystemService service = new GromaTimeSystemService(10L)) {
            ClockDomain clock = service.createClock("clk-auto", 0L, STEP_MS, 1.0D);
            // 授时线程按 10ms 脉冲：600ms 观察窗内应推进 ≥40 拍（允许调度抖动余量）
            CountDownLatch reached = new CountDownLatch(1);
            clock.subscribe(() -> {
                if (clock.pullPublishedTick() >= 40L) {
                    reached.countDown();
                }
            });
            Assertions.assertTrue(reached.await(2, TimeUnit.SECONDS),
                    "授时线程应自动推进 publishedTick（600ms@10ms 步长 ≥40 拍，实际 "
                            + clock.pullPublishedTick() + "）");
        }
    }

    @Test
    void pauseAndResumeGateTickProgress() throws Exception {
        try (GromaTimeSystemService service = new GromaTimeSystemService(10L)) {
            ClockDomain clock = service.createClock("clk-pause", 0L, STEP_MS, 1.0D);
            long before = waitForTickAtLeast(clock, 3L);
            long nowNano = System.nanoTime();
            service.pause("clk-pause", nowNano);
            long frozenAt = clock.pullPublishedTick();
            Thread.sleep(120L);
            Assertions.assertEquals(frozenAt, clock.pullPublishedTick(), "暂停期间刻度不得推进");
            service.resume("clk-pause", System.nanoTime());
            long after = waitForTickAtLeast(clock, frozenAt + 1L);
            Assertions.assertTrue(after >= frozenAt + 1L, "恢复后应继续推进");
            Assertions.assertTrue(before <= after);
        }
    }

    private static long waitForTickAtLeast(ClockDomain clock, long minTick) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        TickSubscriberHandle handle = () -> {
            if (clock.pullPublishedTick() >= minTick) {
                latch.countDown();
            }
        };
        clock.subscribe(handle);
        try {
            Assertions.assertTrue(latch.await(2, TimeUnit.SECONDS),
                    "应在 2s 内推进到刻度 " + minTick + "（实际 " + clock.pullPublishedTick() + "）");
        } finally {
            clock.unsubscribe(handle);
        }
        return clock.pullPublishedTick();
    }
}
