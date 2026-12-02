package com.groma.base.engine.time;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 时统域注册表（1202-4 收割）：统一时统引擎与多时统实例的汇合点。
 * <ul>
 *   <li>模块/会话独占时统：{@code register(new ClockDomain(id, epoch, stepMs, speed))}；</li>
 *   <li>跨模块联邦共享时统：多个协同模块用相同 clockId 注册/查找同一 ClockDomain 实例；</li>
 *   <li>按 clockId 热卸载（模块删除协议的时统侧：独占域销毁、共享域仅退订）。</li>
 * </ul>
 * 全并发安全：ConcurrentHashMap 原子 putIfAbsent/remove，旁路时统零锁竞争。
 */
public final class ClockDomainRegistry {

    private final Map<String, ClockDomain> domains = new ConcurrentHashMap<>();

    /** 注册时统域；同 id 已存在时返回既有实例（联邦共享语义） */
    public ClockDomain register(ClockDomain domain) {
        return domains.putIfAbsent(domain.clockId(), domain);
    }

    /** 按 clockId 查找（无则 null） */
    public ClockDomain find(String clockId) {
        return domains.get(clockId);
    }

    /** 按 clockId 查找，不存在时以给定参数创建（独占时统一步到位） */
    public ClockDomain findOrCreate(String clockId, long epochWorldNano, long stepMs, double desiredSpeed) {
        return domains.computeIfAbsent(clockId,
                k -> new ClockDomain(k, epochWorldNano, stepMs, desiredSpeed));
    }

    /** 销毁时统域（模块热删除：仅独占域应销毁，共享域由最后一名订阅者退订后销毁） */
    public ClockDomain unregister(String clockId) {
        return domains.remove(clockId);
    }

    /** 全部时统域快照（授时批量 pulse 用；读多写少） */
    public Map<String, ClockDomain> snapshot() {
        return Map.copyOf(domains);
    }

    /** 当前活跃时统域数量（诊断/压测断言用） */
    public int size() {
        return domains.size();
    }
}
