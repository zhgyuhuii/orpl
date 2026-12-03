package com.groma.base.engine.time;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 会话内离散刻度时间轮（1202-4 收割）：耗时过程按周期 {@code P = max(1, ⌈ΔTs / Δt⌉)} 挂入
 * 目标刻度槽，中间 P-1 个步进零遍历、零 CPU 消耗，到刻度由 {@link #pollDueTasks} O(1) 精确取出。
 * <p>
 * 替代"每个步进全量遍历活跃过程判断 step % P == 0"的轮询形态（分支预测失败与缓存污染消除）。
 * 确定性约定：同刻度多任务按挂入序返回（调用方在执行前做确定性种子洗牌满足标准 14.4 节）。
 * 单写者约定：会话内仅绑定 TickEventLoop 的工作线程读写（ReentrantLock 仅防边界并发查看）。
 * </p>
 */
public final class LocalTickWheel {

    private final Map<Long, List<Runnable>> slots = new ConcurrentHashMap<>();
    private final ReentrantLock lock = new ReentrantLock();

    /**
     * 将任务挂到指定刻度槽（同刻度重复挂入按顺序追加）
     *
     * @param tickIndex 目标刻度（绝对刻度序号）
     * @param task      到期执行体
     */
    public void scheduleAtTick(long tickIndex, Runnable task) {
        if (tickIndex < 0 || task == null) {
            return;
        }
        lock.lock();
        try {
            slots.computeIfAbsent(tickIndex, k -> new ArrayList<>()).add(task);
        } finally {
            lock.unlock();
        }
    }

    /**
     * 取出并移除指定刻度的全部到期任务（挂入序返回，调用方确定性洗牌后执行）
     */
    public List<Runnable> pollDueTasks(long tickIndex) {
        lock.lock();
        try {
            List<Runnable> due = slots.remove(tickIndex);
            return due == null ? List.of() : List.copyOf(due);
        } finally {
            lock.unlock();
        }
    }

    /** 查看指定刻度到期任务数（不移除；诊断/断言用） */
    public int dueCount(long tickIndex) {
        List<Runnable> due = slots.get(tickIndex);
        return due == null ? 0 : due.size();
    }

    /** 当前挂入中的全部刻度（升序；诊断用） */
    public List<Long> scheduledTicks() {
        lock.lock();
        try {
            List<Long> ticks = new ArrayList<>(slots.keySet());
            ticks.sort(Comparator.naturalOrder());
            return ticks;
        } finally {
            lock.unlock();
        }
    }

    /** 清空全部挂入任务（会话销毁/热卸载排空用） */
    public void clear() {
        lock.lock();
        try {
            slots.clear();
        } finally {
            lock.unlock();
        }
    }
}
