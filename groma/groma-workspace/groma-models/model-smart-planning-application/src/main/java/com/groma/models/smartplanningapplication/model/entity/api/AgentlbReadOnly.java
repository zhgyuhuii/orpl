package com.groma.models.smartplanningapplication.model.entity.api;

import java.lang.String;
import java.util.List;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取agent列表，编译期禁止误调写 Setter
 */
public interface AgentlbReadOnly {
    String getInstanceId();

    /**
     * 支持能力
     */
    List<String> getZhiChiCapacity();

    /**
     * 是否可用
     */
    boolean isAvailable();

    /**
     * 名称
     */
    String getName();

    /**
     * 显示名称
     */
    String getXianShiName();

    /**
     * 默认模型
     */
    String getMoRenMoXing();

    /**
     * 版本
     */
    String getBanBen();
}
