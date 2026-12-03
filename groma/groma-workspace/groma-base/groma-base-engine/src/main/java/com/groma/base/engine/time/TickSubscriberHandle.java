package com.groma.base.engine.time;

/**
 * 时统刻度订阅句柄（1202-4 收割）：ClockDomain 发布新刻度时通过本句柄做边沿信号推送，
 * 订阅方（模型会话）被唤醒后主动拉取 {@code publishedTick} 游标——推拉混合、单槽合并背压。
 */
@FunctionalInterface
public interface TickSubscriberHandle {

    /**
     * 时统已发布新刻度（边沿信号）：实现必须非阻塞、O(1)、零业务逻辑——
     * 典型实现为 {@code AtomicBoolean.compareAndSet(false, true)} 置位后向绑核事件循环投递轻量引用。
     */
    void signalTickAvailable();
}
