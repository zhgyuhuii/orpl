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

    private final String clockId;
    private final long epochWorldNano;
    private final GromaTimeSystem timeSystem;
    private volatile double desiredSpeed;
    private final AtomicInteger activeTwinCount = new AtomicInteger(0);

    private final ReentrantLock reanchorLock = new ReentrantLock();
    private long anchorMonoNano;
    private long anchorTick;
    private long freezeStartMonoNano;
    private volatile boolean frozen;

    /** 核心发布游标：授时线程唯一写（release），模型计算线程无锁原子拉取（acquire） */
    @SuppressWarnings("unused")
    private volatile long publishedTickRaw = -1L;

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
        this.desiredSpeed = desiredSpeed <= 0.0D ? 1.0D : desiredSpeed;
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
        if (speed > 0.0D && Double.isFinite(speed)) {
            reanchorLock.lock();
            try {
                this.desiredSpeed = speed;
                reanchor(System.nanoTime());
            } finally {
                reanchorLock.unlock();
            }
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

    /** 断点恢复：冻结时长整体顺延时间基准，平滑续走 */
    public void unfreeze(long nowMonoNano) {
        reanchorLock.lock();
        try {
            if (frozen) {
                frozen = false;
                timeSystem.exitDebugFreezeAndShiftDeadline(nowMonoNano);
                freezeStartMonoNano = 0L;
                reanchor(nowMonoNano);
            }
        } finally {
            reanchorLock.unlock();
        }
    }

    public boolean isFrozen() {
        return frozen;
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
        long targetTick = anchorTick + (long) (elapsed * speed / timeSystem.getStepNs());
        long current = publishedTickRaw;
        if (targetTick > current) {
            PUBLISHED_TICK.setRelease(this, targetTick);
            for (int i = 0, len = subscribers.size(); i < len; i++) {
                subscribers.get(i).signalTickAvailable();
            }
        }
        long nextTick = Math.max(targetTick, current) + 1L;
        return anchorMonoNano + (long) ((nextTick - anchorTick) * timeSystem.getStepNs() / speed);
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

    public int subscriberCount() {
        return subscribers.size();
    }

    // ===================== 内部 =====================

    /** 平滑重锚定：以当前发布刻度为基准、当前单调时刻为新原点，消除变速/冻结跳变与追帧 */
    private void reanchor(long nowMonoNano) {
        long published = publishedTickRaw;
        anchorTick = Math.max(-1L, published);
        anchorMonoNano = nowMonoNano;
    }

    /** 全部订阅句柄快照（诊断/热卸载排空用） */
    public List<TickSubscriberHandle> subscribersSnapshot() {
        return List.copyOf(subscribers);
    }
}
