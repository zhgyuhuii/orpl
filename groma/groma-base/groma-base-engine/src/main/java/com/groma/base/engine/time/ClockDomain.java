package com.groma.base.engine.time;

import com.groma.base.engine.GromaTimeSystem;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 独立逻辑时统域实例（1202-4 收割）：支持单模块独占或多模块联邦共享。
 * <p>
 * 与现网 {@link GromaTimeSystem 网格数学} 组合而非替换：刻度发布游标、订阅推拉、
 * 孪生锁倍速、断点冻结补偿全部叠加在 GromaTimeSystem 的绝对网格语义之上——
 * 时统走动与业务耗时 100% 物理隔离（授时方仅调 {@link #advanceTo}，单次 &lt;50ns、
 * 零堆分配、零锁阻塞）；模型侧经 {@link #pullPublishedTick} 无锁拉取最新游标。
 * </p>
 * 热路径并发说明：publishedTick 授时方单写、订阅方读——VarHandle acquire/release；
 * 重锚定（变速/冻结补偿/孪生锁翻转）低频，ReentrantLock 保护（禁监视器锁，虚拟线程安全）。
 */
public final class ClockDomain {

    private static final VarHandle PUBLISHED_TICK;

    static {
        try {
            PUBLISHED_TICK = MethodHandles.lookup()
                    .findVarHandle(ClockDomain.class, "publishedTickRaw", long.class);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static final double MIN_SPEED = 0.01D;
    public static final double MAX_SPEED = 1000.0D;
    /** 最大允许超前未消费步数（1202-6 加固）：高倍快进积压失控背压钳制 */
    public static final int DEFAULT_MAX_LAG_TICKS = 4;

    private final String clockId;
    private final long epochWorldNano;
    private final GromaTimeSystem timeSystem;
    private volatile double desiredSpeed;
    private final AtomicInteger activeTwinCount = new AtomicInteger(0);
    /** 会话级孪生锁账本（1202-6 加固）：热卸载时 detachSessionSafely 一键归还防 1.0x 死锁 */
    private final java.util.concurrent.ConcurrentHashMap<String, java.util.concurrent.atomic.AtomicInteger> sessionTwinLocks
            = new java.util.concurrent.ConcurrentHashMap<>();
    /** 消费水位账本：各订阅会话已完成的刻度（算力背压钳制依据） */
    private final java.util.concurrent.ConcurrentHashMap<String, Long> sessionConsumedTicks
            = new java.util.concurrent.ConcurrentHashMap<>();

    private final ReentrantLock reanchorLock = new ReentrantLock();
    private long anchorMonoNano;
    private long anchorTick;
    private long freezeStartMonoNano;
    private volatile boolean frozen;

    /** 核心发布游标：授时线程唯一写（release），模型计算线程无锁原子拉取（acquire） */
    @SuppressWarnings("unused")
    private volatile long publishedTickRaw = -1L;
    /** 累计连续虚拟纳秒（1202-6 加固）：亚刻度调速零相位跳变的连续游标 */
    private long accumulatedSimNanos = 0L;

    private final CopyOnWriteArrayList<TickSubscriberHandle> subscribers = new CopyOnWriteArrayList<>();

    public ClockDomain(String clockId, long epochWorldNano, long stepMs, double desiredSpeed) {
        this(clockId, epochWorldNano, stepMs, desiredSpeed, System.nanoTime());
    }

    /**
     * 显式锚点构造：单调锚点可由调用方指定（测试精确网格对照 / 联邦时钟对齐 / 存档续跑重锚定）。
     *
     * @param anchorMonoNano 初始单调锚点（锚定刻度 0 的 monotonic 时刻）
     */
    public ClockDomain(String clockId, long epochWorldNano, long stepMs, double desiredSpeed,
                       long anchorMonoNano) {
        this.clockId = clockId == null || clockId.isBlank() ? "clock-default" : clockId;
        this.epochWorldNano = epochWorldNano;
        this.timeSystem = new GromaTimeSystem(stepMs, epochWorldNano);
        this.desiredSpeed = clampSpeed(desiredSpeed);
        this.anchorMonoNano = anchorMonoNano;
        this.anchorTick = -1L;
    }

    public String clockId() {
        return clockId;
    }

    public long stepNano() {
        return timeSystem.getStepNs();
    }

    public long stepMs() {
        return timeSystem.getStepNs() / 1_000_000L;
    }

    public long epochWorldNano() {
        return epochWorldNano;
    }

    // ===================== 孪生锁倍速仲裁 =====================

    /** 有效倍速：任一孪生过程活跃时强制锁死 1.0x（真机数据同步红线） */
    public double effectiveSpeed() {
        return activeTwinCount.get() > 0 ? 1.0D : desiredSpeed;
    }

    public void setDesiredSpeed(double speed) {
        if (!Double.isFinite(speed) || speed <= 0.0D) {
            return;
        }
        reanchorLock.lock();
        try {
            settleVirtualProgress(System.nanoTime());
            this.desiredSpeed = Math.max(MIN_SPEED, Math.min(MAX_SPEED, speed));
            reanchor(System.nanoTime());
        } finally {
            reanchorLock.unlock();
        }
    }

    /** 孪生过程启动钩子：引用计数 0→正 时锁 1.0x 并平滑重锚定（无跳变变速） */
    public void acquireTwinLock(int count, long nowMonoNano) {
        if (count <= 0) {
            return;
        }
        reanchorLock.lock();
        try {
            boolean flipped = activeTwinCount.getAndAdd(count) == 0;
            if (flipped) {
                reanchor(nowMonoNano);
            }
        } finally {
            reanchorLock.unlock();
        }
    }

    /** 孪生过程结束钩子：计数归零时恢复期望倍速并重锚定（含模块热删除批量扣减回滚） */
    public void releaseTwinLock(int count, long nowMonoNano) {
        if (count <= 0) {
            return;
        }
        reanchorLock.lock();
        try {
            if (activeTwinCount.addAndGet(-count) <= 0) {
                activeTwinCount.set(0);
                reanchor(nowMonoNano);
            }
        } finally {
            reanchorLock.unlock();
        }
    }

    // ===================== 断点冻结补偿 =====================

    /** 断点命中：冻结授时（挂起的 deadline 基准整体顺延，恢复后绝不追帧狂跑） */
    public void freeze(long nowMonoNano) {
        reanchorLock.lock();
        try {
            if (!frozen) {
                frozen = true;
                freezeStartMonoNano = nowMonoNano;
                timeSystem.enterDebugFreeze(nowMonoNano);
            }
        } finally {
            reanchorLock.unlock();
        }
    }

    /** 断点恢复：冻结时长整体顺延时间基准，平滑续走；返回顺延时长（毫秒，供调度日志） */
    public long unfreeze(long nowMonoNano) {
        reanchorLock.lock();
        try {
            if (frozen) {
                frozen = false;
                long shiftedMs = timeSystem.exitDebugFreezeAndShiftDeadline(nowMonoNano);
                freezeStartMonoNano = 0L;
                reanchor(nowMonoNano);
                return shiftedMs;
            }
            return 0L;
        } finally {
            reanchorLock.unlock();
        }
    }

    public boolean isFrozen() {
        return frozen;
    }

    // ===================== 调度器委托（1202-6 时统接线：会话时间轮与域同源同锚） =====================

    /** 机器步进物理间隔下限下的可达最高倍速（调度器节拍夹持用，与 GromaTimeSystem 同源） */
    public double maxReachableSpeed() {
        return timeSystem.maxReachableSpeed();
    }

    /**
     * 调度器节拍委托：下一拍绝对网格截止时刻。与 {@link GromaTimeSystem#nextDeadlineNano}
     * 同函数同锚（域构造即以同参创建内部时间系统），倍速变化由时间系统内部重定位基准。
     */
    public long nextDeadlineNanoForStep(long nowMonoNano, long nextStepOrder, double speed) {
        return timeSystem.nextDeadlineNano(nowMonoNano, nextStepOrder, speed);
    }

    // ===================== 授时与推拉 =====================

    /**
     * 授时推进（仅由授时方调用：单调振荡线程 / 步进驱动循环 / AFAP 自驱循环）。
     * 0 业务逻辑、0 锁、0 堆分配：按绝对网格计算目标刻度，仅在新刻度时发布并做边沿通知。
     *
     * @return 本时统下一拍的绝对网格截止时刻（nanoTime 轴），供授时方挂时间轮无忙等等待
     */
    public long advanceTo(long nowMonoNano) {
        if (frozen) {
            return Long.MAX_VALUE;
        }
        double speed = effectiveSpeed();
        long elapsed = Math.max(0L, nowMonoNano - anchorMonoNano);
        // 连续虚拟纳秒游标（1202-6 加固）：亚刻度调速零相位跳变
        long candidateSimNanos = accumulatedSimNanos + (long) (elapsed * speed);
        long targetTick = candidateSimNanos / timeSystem.getStepNs() - 1L; // 0 基起步段偏移
        // 算力背压钳制（1202-6 加固）：最慢订阅会话落后超 DEFAULT_MAX_LAG_TICKS 时
        // 钳制发布并平滑重锚定——防高倍快进积压雪崩
        long minConsumed = minConsumedTick();
        long ceilingTick = (minConsumed == Long.MAX_VALUE) ? Long.MAX_VALUE
                : minConsumed + DEFAULT_MAX_LAG_TICKS;
        boolean clamped = false;
        if (targetTick > ceilingTick && targetTick > publishedTickRaw) {
            targetTick = ceilingTick;
            clamped = true;
        }
        long current = publishedTickRaw;
        if (targetTick > current) {
            PUBLISHED_TICK.setRelease(this, targetTick);
            for (int i = 0, len = subscribers.size(); i < len; i++) {
                subscribers.get(i).signalTickAvailable();
            }
        }
        long nextTick = Math.max(targetTick, current) + 1L;
        long nextDeadline = anchorMonoNano + (long) ((nextTick - anchorTick) * timeSystem.getStepNs() / speed);
        if (clamped) {
            accumulatedSimNanos = targetTick * timeSystem.getStepNs();
            anchorMonoNano = nowMonoNano;
            nextDeadline = nowMonoNano + timeSystem.getStepNs();
        }
        return nextDeadline;
    }

    /** 订阅会话上报消费水位（背压钳制依据；会话销毁时 detachSessionSafely 清除） */
    public void reportConsumedTick(String sessionId, long tick) {
        sessionConsumedTicks.put(sessionId, tick);
    }

    private long minConsumedTick() {
        // 无任何消费上报时不参与背压钳制（返回 +∞），避免与 published 自我参考形成死锁——
        // 有订阅会话上报水位后才按最慢会话 + LAG 钳制
        if (sessionConsumedTicks.isEmpty()) {
            return Long.MAX_VALUE;
        }
        long min = Long.MAX_VALUE;
        for (long v : sessionConsumedTicks.values()) {
            if (v < min) {
                min = v;
            }
        }
        return min == Long.MAX_VALUE ? 0L : min;
    }

    /** 步长协商（1202-6 加固）：联邦挂载更细精度模型时向下收敛；运行中禁止缩减 */
    public void negotiateMinStepNanos(long modelMinAccuracyNs) {
        if (modelMinAccuracyNs <= 0L) {
            return;
        }
        reanchorLock.lock();
        try {
            if (publishedTickRaw >= 0L) {
                throw new IllegalStateException("运行中的共享时统禁止动态缩减基准步长，请在启动前完成挂载");
            }
            if (modelMinAccuracyNs < timeSystem.getStepNs()) {
                timeSystem.renegotiateStepNanos(modelMinAccuracyNs);
            }
        } finally {
            reanchorLock.unlock();
        }
    }

    /** 会话销毁/热卸载：回收该会话孪生锁与消费水位（1202-6 加固，防 1.0x 死锁） */
    public void detachSessionSafely(String sessionId, long nowMonoNano) {
        sessionConsumedTicks.remove(sessionId);
        java.util.concurrent.atomic.AtomicInteger leaked = sessionTwinLocks.remove(sessionId);
        if (leaked != null && leaked.get() > 0) {
            releaseTwinLock(leaked.get(), nowMonoNano);
        }
    }

    /** 会话级孪生锁：按 sessionId 记账（acquire/release 走 count 通道并同步账本） */
    public void acquireTwinLockForSession(String sessionId, int count, long nowMonoNano) {
        acquireTwinLock(count, nowMonoNano);
        sessionTwinLocks.computeIfAbsent(sessionId, k -> new java.util.concurrent.atomic.AtomicInteger())
                .addAndGet(count);
    }

    public void releaseTwinLockForSession(String sessionId, int count, long nowMonoNano) {
        releaseTwinLock(count, nowMonoNano);
        java.util.concurrent.atomic.AtomicInteger ledger = sessionTwinLocks.get(sessionId);
        if (ledger != null) {
            ledger.updateAndGet(v -> Math.max(0, v - count));
        }
    }

    /** 模型工作线程无锁拉取当前最新发布刻度游标 */
    public long pullPublishedTick() {
        return (long) PUBLISHED_TICK.getAcquire(this);
    }

    /** 世界时间（毫秒）：整数刻度换算，零浮点 */
    public long worldTimeMs(long tickIndex) {
        return GromaTimeSystem.worldTimeMs(epochWorldNano / 1_000_000L, stepMs(), tickIndex);
    }

    // ===================== 订阅管理 =====================

    /** 订阅刻度边沿信号（读多写少，支持运行期安全动态增删；热卸载时必须退订） */
    public void subscribe(TickSubscriberHandle handle) {
        subscribers.addIfAbsent(handle);
    }

    /** 退订（模块热删除/会话销毁时调用，防僵尸句柄常驻） */
    public void unsubscribe(TickSubscriberHandle handle) {
        subscribers.remove(handle);
    }

    private static double clampSpeed(double speed) {
        if (!Double.isFinite(speed) || speed <= 0.0D) {
            return 1.0D;
        }
        return Math.max(MIN_SPEED, Math.min(MAX_SPEED, speed));
    }

    
    public int subscriberCount() {
        return subscribers.size();
    }

    // ===================== 内部 =====================

    /** 平滑重锚定：以当前发布刻度为基准、当前单调时刻为新原点，消除变速/冻结跳变与追帧 */
    private void reanchor(long nowMonoNano) {
        long published = publishedTickRaw;
        anchorTick = Math.max(-1L, published);
        anchorMonoNano = nowMonoNano;
        accumulatedSimNanos = (anchorTick + 1L) * timeSystem.getStepNs();
    }

    /** 结算当前亚刻度虚拟纳秒进度到连续游标并重锚（变速/孪生锁翻转/调速滑块时调用，零相位跳变） */
    private void settleVirtualProgress(long nowMonoNano) {
        if (!frozen) {
            double speed = effectiveSpeed();
            long elapsed = Math.max(0L, nowMonoNano - anchorMonoNano);
            accumulatedSimNanos += (long) (elapsed * speed);
        }
        anchorMonoNano = nowMonoNano;
    }

    /** 全部订阅句柄快照（诊断/热卸载排空用） */
    public List<TickSubscriberHandle> subscribersSnapshot() {
        return List.copyOf(subscribers);
    }
}
