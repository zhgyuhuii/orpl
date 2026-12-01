package com.groma.models.infohubv1bc37b778.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取定时报告任务，编译期禁止误调写 Setter
 */
public interface DingShiBaoGaoTaskReadOnly {
    String getInstanceId();

    /**
     * 定时报告任务ID
     */
    String getDingShiBaoGaoTaskId();

    /**
     * 任务名称
     */
    String getTaskName();

    /**
     * 所属专题
     */
    String getSuoShuZhuanTi();

    /**
     * 执行日期
     */
    String getExecuteRiQi();

    /**
     * 执行时间
     */
    String getExecuteTime();

    /**
     * 补充要求
     */
    String getBuChongYaoQiu();

    /**
     * 接收范围
     */
    String getJieShouFanWei();

    /**
     * 创建人
     */
    String getCreateRen();

    /**
     * 上次执行日期
     */
    long getShangCiExecuteRiQi();

    /**
     * 启用状态
     */
    String getQiYongState();

    /**
     * 所属专题ID
     */
    String getSuoShuZhuanTiId();
}
