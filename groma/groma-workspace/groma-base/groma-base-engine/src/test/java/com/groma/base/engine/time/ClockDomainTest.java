package com.groma.base.engine.time;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 时统域三件套验收（1202-4 收割）：零漂移网格锚定、孪生锁倍速仲裁、推拉游标、
 * 订阅边沿信号、冻结补偿、周期刻度轮精确性、多域隔离与联邦共享。
 */
class ClockDomainTest {

    private static final long STEP_MS = 100L;

    @Test
    void zeroDriftGridAnchoringSurvivesSchedulerJitter() {
        long t0 = System.nanoTime();
        ClockDomain clock = new ClockDomain("clk-drift", 0L, STEP_MS, 1.0D, t0);

        // 模拟 OS 调度抖动：第一次 pulse 晚 2ms，第二次准时，第三次晚 5ms
        // publishedTick 语义：已发布（可执行）的最大刻度序号，0 基；-1 为起步准备段
        clock.advanceTo(t0 + 102_000_000L);   // 第 0 拍窗口 [t0, t0+100ms) 已过 → 刻度 0 就绪
        Assertions.assertEquals(0L, clock.pullPublishedTick());
        clock.advanceTo(t0 + 200_000_000L);   // 第 1 拍窗口已过 → 刻度 1 就绪
        Assertions.assertEquals(1L, clock.pullPublishedTick());
        clock.advanceTo(t0 + 205_000_000L);   // 未过第 2 拍边界（300ms）
        Assertions.assertEquals(1L, clock.pullPublishedTick(), "未过网格边界不得推进刻度");
        clock.advanceTo(t0 + 400_000_000L);   // 越过第 2、3 拍边界 → 直接发布到刻度 3（追赶）
        Assertions.assertEquals(3L, clock.pullPublishedTick(), "越过多个网格边界应一次推进到最新刻度");

        // 零漂移核心：下一拍绝对截止时刻锚定在原始网格上（不因追赶而漂移）
        long nextDeadline = clock.advanceTo(t0 + 400_000_000L);
        Assertions.assertEquals(t0 + 500_000_000L, nextDeadline,
                "下一拍（刻度 4）截止 = 锚点 + 5×100ms（绝对网格，非相对累加）");
    }

    @Test
    void twinLockForcesSpeedOneThenReleases() {
        long t0 = System.nanoTime();
        ClockDomain clock = new ClockDomain("clk-twin", 0L, STEP_MS, 20.0D, t0);
        long now = t0;

        // 无孪生：20x 超实时 → 200ms 单调时长推进 40 拍
        now += 200_000_000L;
        clock.advanceTo(now);
        Assertions.assertEquals(39L, clock.pullPublishedTick(), "20x 倍速：200ms → 刻度 39（40 拍可执行）");

        // 孪生过程启动：强制锁 1.0x 并平滑重锚定（无跳变）
        clock.acquireTwinLock(1, now);
        Assertions.assertEquals(1.0D, clock.effectiveSpeed());
        long lockedBaseline = clock.pullPublishedTick();
        now += 100_000_000L;
        clock.advanceTo(now);
        Assertions.assertEquals(lockedBaseline + 1L, clock.pullPublishedTick(),
                "孪生锁期间 100ms 仅推进 1 个刻度（1.0x）");

        // 孪生过程结束：恢复 20x（重锚定后继续超实时）
        clock.releaseTwinLock(1, now);
        Assertions.assertEquals(20.0D, clock.effectiveSpeed());
        now += 200_000_000L;
        clock.advanceTo(now);
        Assertions.assertTrue(clock.pullPublishedTick() > lockedBaseline + 1L,
                "解锁后应恢复超实时推进");
    }

    @Test
    void edgeSignalNotifiesSubscribersAndCursorPullIsMonotonic() {
        long t0 = System.nanoTime();
        ClockDomain clock = new ClockDomain("clk-push", 0L, STEP_MS, 1.0D, t0);
        AtomicInteger signals = new AtomicInteger();
        AtomicLong lastPulled = new AtomicLong(-1L);
        TickSubscriberHandle handle = () -> {
            signals.incrementAndGet();
            long pulled = clock.pullPublishedTick();
            Assertions.assertTrue(pulled >= lastPulled.get(), "游标必须单调不减");
            lastPulled.set(pulled);
        };
        clock.subscribe(handle);

        clock.advanceTo(t0 + 350_000_000L);
        int afterFirst = signals.get();
        Assertions.assertTrue(afterFirst >= 1, "发布新刻度应做边沿信号通知");

        // 退订后不再通知
        clock.unsubscribe(handle);
        clock.advanceTo(t0 + 700_000_000L);
        Assertions.assertEquals(afterFirst, signals.get(), "退订后不应再有边沿通知");
        Assertions.assertEquals(0, clock.subscriberCount());
    }

    @Test
    void freezeShiftsDeadlineWithoutCatchUpBurst() {
        long t0 = System.nanoTime();
        ClockDomain clock = new ClockDomain("clk-freeze", 0L, STEP_MS, 1.0D, t0);
        clock.advanceTo(t0 + 100_000_000L);
        Assertions.assertEquals(0L, clock.pullPublishedTick());

        // 断点冻结 10 秒（虚拟断点停留）→ 恢复后不得追帧狂跑
        clock.freeze(t0 + 100_000_000L);
        long afterFreeze = t0 + 10_100_000_000L;
        clock.unfreeze(afterFreeze);
        clock.advanceTo(afterFreeze + 50_000_000L);
        Assertions.assertEquals(0L, clock.pullPublishedTick(),
                "冻结补偿顺延基准后，恢复瞬间不得因墙钟落后而疯狂补帧");
    }

    @Test
    void localTickWheelSchedulesExactTicksDeterministically() {
        LocalTickWheel wheel = new LocalTickWheel();
        List<String> executed = new ArrayList<>();
        // 周期 P=3：任务在第 0 拍执行后挂第 3 拍，再到第 6 拍（中间 1、2、4、5 拍零遍历）
        wheel.scheduleAtTick(3, () -> executed.add("t0-again"));
        wheel.scheduleAtTick(3, () -> executed.add("t0-second"));
        wheel.scheduleAtTick(6, () -> executed.add("t3-again"));

        Assertions.assertTrue(wheel.pollDueTasks(0).isEmpty(), "第 0 拍无挂入任务");
        for (Runnable task : wheel.pollDueTasks(3)) {
            task.run();
        }
        Assertions.assertEquals(List.of("t0-again", "t0-second"), executed,
                "同刻度按挂入序返回并执行（调用方再确定性洗牌）");
        Assertions.assertTrue(wheel.pollDueTasks(3).isEmpty(), "取出即移除（不重复执行）");
        for (Runnable task : wheel.pollDueTasks(6)) {
            task.run();
        }
        Assertions.assertEquals(List.of("t0-again", "t0-second", "t3-again"), executed);
        Assertions.assertTrue(wheel.scheduledTicks().isEmpty(), "全部取出后无残留刻度");
    }

    @Test
    void backpressureClampsAndDetachReleasesTwinLock() {
        ClockDomain clock = new ClockDomain("clk-bp", 0L, STEP_MS, 50.0D, System.nanoTime());
        clock.subscribe(() -> { });
        // 未上报消费水位时 minConsumed=已发布 → 无钳制，快进全速
        clock.advanceTo(System.nanoTime() + 1_000_000_000L);
        long freeRun = clock.pullPublishedTick();
        Assertions.assertTrue(freeRun >= 0L);

        // 订阅会话上报消费水位后：发布被钳制在 minConsumed + MAX_LAG 内
        clock.reportConsumedTick("s1", freeRun - 1L);
        clock.advanceTo(System.nanoTime() + 1_000_000_000L);
        Assertions.assertTrue(clock.pullPublishedTick() <= freeRun - 1L + ClockDomain.DEFAULT_MAX_LAG_TICKS,
                "背压钳制：发布不得超过 minConsumed + DEFAULT_MAX_LAG_TICKS");

        // 会话级孪生账本：detachSessionSafely 一键归还防 1.0x 死锁
        long nowNano = System.nanoTime();
        clock.acquireTwinLockForSession("s1", 2, nowNano);
        Assertions.assertEquals(1.0D, clock.effectiveSpeed(), "孪生锁期间强制 1.0x");
        clock.detachSessionSafely("s1", System.nanoTime());
        Assertions.assertEquals(50.0D, clock.effectiveSpeed(), "会话热卸载应归还全部孪生锁恢复原倍速");
    }

    @Test
    void speedClampedAndStepNegotiated() {
        ClockDomain clock = new ClockDomain("clk-clamp", 0L, STEP_MS, 5000.0D, System.nanoTime());
        Assertions.assertEquals(ClockDomain.MAX_SPEED, clock.effectiveSpeed(), "初始速度应被夹持");
        clock.setDesiredSpeed(0.00001D);
        Assertions.assertEquals(ClockDomain.MIN_SPEED, clock.effectiveSpeed(), "慢放应被夹持");
        clock.negotiateMinStepNanos(50_000_000L); // 50ms < 100ms：向下收敛
        Assertions.assertEquals(50_000_000L, clock.stepNano(), "步长应向下收敛");
        // 运行期拒绝：恢复正常速 + advance 推过起步段使 published >= 0 后，动态缩减应被拒
        clock.setDesiredSpeed(1.0D); // 恢复 1x（0.01x 慢放 500ms 仅 5ms 虚拟时间不够一步）
        clock.advanceTo(System.nanoTime() + 500_000_000L);
        Assertions.assertTrue(clock.pullPublishedTick() >= 0L, "前置 pull=" + clock.pullPublishedTick());
        Assertions.assertThrows(IllegalStateException.class, () -> clock.negotiateMinStepNanos(1L),
                "运行中（published>=0）禁止动态缩减基准步长");
    }

    @Test
    void registrySupportsExclusiveAndFederatedDomains() {
        ClockDomainRegistry registry = new ClockDomainRegistry();
        ClockDomain first = registry.findOrCreate("clk-shared", 0L, STEP_MS, 1.0D);
        ClockDomain second = registry.findOrCreate("clk-shared", 0L, STEP_MS, 20.0D);
        Assertions.assertSame(first, second, "同 clockId 联邦共享应返回同一实例（不覆盖既有配置）");

        ClockDomain exclusive = registry.findOrCreate("clk-exclusive", 0L, 50L, 1.0D);
        Assertions.assertNotSame(first, exclusive);
        Assertions.assertEquals(2, registry.size());
        Assertions.assertSame(exclusive, registry.unregister("clk-exclusive"));
        Assertions.assertNull(registry.find("clk-exclusive"));
        Assertions.assertEquals(1, registry.size());
    }
}
