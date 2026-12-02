package com.groma.base.engine.time;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 统一多时统管理服务（1202-5 收割）：在 {@link ClockDomainRegistry} 之上提供服务化封装——
 * <ul>
 *   <li>创建任意多个独立/联邦时统域（{@link #createClock}）；</li>
 *   <li>运行期无缝快进（&gt;1x）、慢放（&lt;1x）、暂停与单步——速度全程夹持
 *       [{@link #MIN_SPEED}, {@link #MAX_SPEED}]；</li>
 *   <li>内置授时调度线程（单线程 ScheduledExecutorService，非裸建 Thread，符合 NP-R10）：
 *       按、各域最快截止时刻批量 pulse 全部 RUNNING 域——授时与业务计算物理分离；</li>
 *   <li>{@link #close} 停止授时；域本身仍可被 AFAP（自驱）模式手动 {@code advanceTo} 推进。</li>
 * </ul>
 * 科学约束（1202-5 论证收编）：恒定逻辑步长 Δt——快进/慢放只缩放物理发拍间隔
 * ΔTwall = Δt / S，保证 0.1x、1x、50x 跑出的第 k 步数据比特级一致
 * （严禁变步长积分放大的反科学陷阱）。
 */
public final class GromaTimeSystemService implements AutoCloseable {

    public static final double MIN_SPEED = 0.01D;
    public static final double MAX_SPEED = 1000.0D;

    private final ClockDomainRegistry registry = new ClockDomainRegistry();
    private final ScheduledExecutorService masterPulseScheduler;
    private ScheduledFuture<?> pulseTask;
    private final AtomicBoolean pulsing = new AtomicBoolean(false);
    /** 授时周期（ms）：单线程按此间隔批量 pulse 全部域；0 表示未启动自动授时（AFAP 手驱） */
    private final long pulseIntervalMs;

    public GromaTimeSystemService(long pulseIntervalMs) {
        this.pulseIntervalMs = Math.max(1L, pulseIntervalMs);
        this.masterPulseScheduler = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "groma-master-oscillator");
            t.setDaemon(true);
            t.setPriority(Thread.MAX_PRIORITY);
            return t;
        });
    }

    /** 创建独立时统域并注册（同 id 已存在时返回既有实例） */
    public ClockDomain createClock(String clockId, long epochWorldNano, long stepMs, double initialSpeed) {
        ClockDomain domain = registry.findOrCreate(clockId, epochWorldNano, stepMs, clampSpeed(initialSpeed));
        startPulseIfNeeded();
        return domain;
    }

    /** 查找已注册时统域 */
    public ClockDomain findClock(String clockId) {
        return registry.find(clockId);
    }

    /** 运行期调速（快进/慢放）：速度夹持 [MIN_SPEED, MAX_SPEED]，网格重锚定零相位跳变 */
    public void setSpeed(String clockId, double speed) {
        ClockDomain domain = registry.find(clockId);
        if (domain != null) {
            domain.setDesiredSpeed(clampSpeed(speed));
        }
    }

    /** 暂停授时（域冻结：挂起 deadline 整体顺延，恢复后绝不追帧狂跑） */
    public void pause(String clockId, long nowMonoNano) {
        ClockDomain domain = registry.find(clockId);
        if (domain != null) {
            domain.freeze(nowMonoNano);
        }
    }

    /** 恢复授时 */
    public void resume(String clockId, long nowMonoNano) {
        ClockDomain domain = registry.find(clockId);
        if (domain != null) {
            domain.unfreeze(nowMonoNano);
        }
    }

    /** 启动自动授时线程（幂等）：按 pulseIntervalMs 批量 pulse 全部域 */
    private synchronized void startPulseIfNeeded() {
        if (pulseTask != null) {
            return;
        }
        pulseTask = masterPulseScheduler.scheduleAtFixedRate(
                this::pulseAllDomains, pulseIntervalMs, pulseIntervalMs, TimeUnit.MILLISECONDS);
    }

    private void pulseAllDomains() {
        if (!pulsing.compareAndSet(false, true)) {
            return;
        }
        try {
            long now = System.nanoTime();
            for (Map.Entry<String, ClockDomain> entry : registrySnapshot().entrySet()) {
                try {
                    entry.getValue().advanceTo(now);
                } catch (RuntimeException ignored) {
                    // 单域异常不阻断授时（域内业务自管熔断）
                }
            }
        } finally {
            pulsing.set(false);
        }
    }

    private Map<String, ClockDomain> registrySnapshot() {
        return registry.snapshot();
    }

    private static double clampSpeed(double speed) {
        if (!Double.isFinite(speed) || speed <= 0.0D) {
            return 1.0D;
        }
        return Math.max(MIN_SPEED, Math.min(MAX_SPEED, speed));
    }

    /** 停止授时线程（域保留，可改用 AFAP 手驱推进） */
    @Override
    public void close() {
        if (pulseTask != null) {
            pulseTask.cancel(false);
            pulseTask = null;
        }
        masterPulseScheduler.shutdown();
    }
}
