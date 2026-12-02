package com.groma.bootstrap;

import com.groma.base.engine.time.ClockDomain;
import com.groma.base.engine.time.GromaTimeSystemService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * 统一多时统管理服务验收（1202-5 收割，宿主侧）：多时统创建、速度夹持 0.01x~1000x、
 * 主授时振荡线程自动推进 publishedTick、暂停/恢复冻结门。
 */
class GromaTimeSystemServiceTest {

    private static final long STEP_MS = 10L;

    @Test
    void createsMultipleClocksAndClampsSpeed() {
        GromaTimeSystemService service = new GromaTimeSystemService();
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
        Assertions.assertEquals(2, service.size());
    }

    @Test
    void oscillatorThreadDrivesPublishedTickAutomatically() throws Exception {
        GromaTimeSystemService service = new GromaTimeSystemService();
        ClockDomain clock = service.createClock("clk-auto", 0L, STEP_MS, 1.0D);
        try (var scheduler = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "test-master-oscillator");
            t.setDaemon(true);
            return t;
        })) {
            CountDownLatch reached = new CountDownLatch(1);
            clock.subscribe(() -> {
                if (clock.pullPublishedTick() >= 40L) {
                    reached.countDown();
                }
            });
            scheduler.scheduleAtFixedRate(
                    () -> service.pulseAllDomains(System.nanoTime()), 10L, 10L, TimeUnit.MILLISECONDS);
            Assertions.assertTrue(reached.await(2, TimeUnit.SECONDS),
                    "授时线程按 10ms 脉冲：600ms 内应推进 ≥40 拍（实际 "
                            + clock.pullPublishedTick() + "）");
        }
    }

    @Test
    void pauseAndResumeGateTickProgress() throws Exception {
        GromaTimeSystemService service = new GromaTimeSystemService();
        ClockDomain clock = service.createClock("clk-pause", 0L, STEP_MS, 1.0D);
        try (var scheduler = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "test-master-oscillator");
            t.setDaemon(true);
            return t;
        })) {
            CountDownLatch started = new CountDownLatch(1);
            clock.subscribe(() -> {
                if (clock.pullPublishedTick() >= 3L) {
                    started.countDown();
                }
            });
            scheduler.scheduleAtFixedRate(
                    () -> service.pulseAllDomains(System.nanoTime()), 10L, 10L, TimeUnit.MILLISECONDS);
            Assertions.assertTrue(started.await(2, TimeUnit.SECONDS));
            service.pause("clk-pause", System.nanoTime());
            long frozenAt = clock.pullPublishedTick();
            Thread.sleep(120L);
            Assertions.assertEquals(frozenAt, clock.pullPublishedTick(), "暂停期间刻度不得推进");
            service.resume("clk-pause", System.nanoTime());
            Thread.sleep(60L);
            Assertions.assertTrue(clock.pullPublishedTick() > frozenAt, "恢复后应继续推进");
        }
    }
}
