package com.groma.models.smartplanningapplication.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取作战时刻，编译期禁止误调写 Setter
 */
public interface ZuoZhanTimeReadOnly {
    String getInstanceId();

    /**
     * 阶段
     */
    String getStage();

    /**
     * 开始时间
     */
    String getStartTime();

    /**
     * 计划标识
     */
    String getPlannedIdentifier();

    /**
     * 结束时间
     */
    String getEndTime();

    /**
     * 时间单位
     */
    String getTimeDanWei();

    /**
     * 地域
     */
    String getDiYu();

    /**
     * 任务名称
     */
    String getTaskName();

    /**
     * 完成标志
     */
    String getWanChengBiaoZhi();

    /**
     * 阵营标识
     */
    String getZhenYingIdentifier();

    /**
     * 任务执行主体
     */
    String getTaskExecuteZhuTi();
}
