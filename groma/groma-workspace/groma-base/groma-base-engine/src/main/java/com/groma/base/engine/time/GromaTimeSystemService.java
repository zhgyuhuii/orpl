package com.groma.base.engine.time;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 统一多时统管理服务——纯域管理内核（1202-5 收割瘦身处：授时调度线程移至宿主装配，
 * engine 内核零线程、零阻塞原语，符合 NP-R05/R06/R10）。
 * <ul>
 *   <li>创建任意多个独立/联邦时统域（{@link #createClock}）；</li>
 *   <li>运行期调速全程夹持 [{@link #MIN_SPEED}, {@link #MAX_SPEED}]——
 *       恒定逻辑步长 Δt，快进/慢放只缩放物理发拍间隔 ΔTwall = Δt / S，
 *       保证 0.1x、1x、50x 跑出的第 k 步数据比特级一致（严禁变步长积分放大）；</li>
 *   <li>{@link #pulseAllDomains} 供授时方（宿主调度线程 / 步进循环 / AFAP 自驱）批量推进；
 *       授时线程装配见 groma-bootstrap PipelineConfiguration。</li>
 * </ul>
 */
public final class GromaTimeSystemService {

    public static final double MIN_SPEED = 0.01D;
    public static final double MAX_SPEED = 1000.0D;

    private final Map<String, ClockDomain> clocks = new ConcurrentHashMap<>();

    /** 创建独立时统域并注册（同 id 已存在时返回既有实例=联邦共享） */
    public ClockDomain createClock(String clockId, long epochWorldNano, long stepMs, double initialSpeed) {
        return clocks.computeIfAbsent(clockId,
                k -> new ClockDomain(k, epochWorldNano, stepMs, clampSpeed(initialSpeed)));
    }

    /** 查找已注册时统域 */
    public ClockDomain findClock(String clockId) {
        return clocks.get(clockId);
    }

    /** 运行期调速（快进/慢放）：速度夹持 [MIN_SPEED, MAX_SPEED]，网格重锚定零相位跳变 */
    public void setSpeed(String clockId, double speed) {
        ClockDomain domain = clocks.get(clockId);
        if (domain != null) {
            domain.setDesiredSpeed(clampSpeed(speed));
        }
    }

    /** 暂停授时（域冻结：挂起 deadline 整体顺延，恢复后绝不追帧狂跑） */
    public void pause(String clockId, long nowMonoNano) {
        ClockDomain domain = clocks.get(clockId);
        if (domain != null) {
            domain.freeze(nowMonoNano);
        }
    }

    /** 恢复授时 */
    public void resume(String clockId, long nowMonoNano) {
        ClockDomain domain = clocks.get(clockId);
        if (domain != null) {
            domain.unfreeze(nowMonoNano);
        }
    }

    /** 批量推进全部时统域（授时方按固定间隔调用；单域异常不阻断授时） */
    public void pulseAllDomains(long nowMonoNano) {
        for (ClockDomain domain : clocks.values()) {
            try {
                domain.advanceTo(nowMonoNano);
            } catch (RuntimeException ignored) {
                // 单域异常不阻断授时（域内业务自管熔断）
            }
        }
    }

    /** 已注册时统域数量（诊断用） */
    public int size() {
        return clocks.size();
    }

    private static double clampSpeed(double speed) {
        if (!Double.isFinite(speed) || speed <= 0.0D) {
            return 1.0D;
        }
        return Math.max(MIN_SPEED, Math.min(MAX_SPEED, speed));
    }
}
