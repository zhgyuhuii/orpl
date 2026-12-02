package com.groma.models.smartplanningapplication.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取作战计划，编译期禁止误调写 Setter
 */
public interface CombatPlanReadOnly {
    String getInstanceId();

    /**
     * 名称
     */
    String getName();

    /**
     * 描述
     */
    String getMiaoShu();

    /**
     * 计划标识
     */
    String getPlannedIdentifier();

    /**
     * 创建时间
     */
    long getCreateTime();
}
