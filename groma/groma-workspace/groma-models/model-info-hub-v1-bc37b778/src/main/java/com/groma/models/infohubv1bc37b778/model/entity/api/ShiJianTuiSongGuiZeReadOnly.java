package com.groma.models.infohubv1bc37b778.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取事件推送规则，编译期禁止误调写 Setter
 */
public interface ShiJianTuiSongGuiZeReadOnly {
    String getInstanceId();

    /**
     * 事件推送规则ID
     */
    String getShiJianTuiSongGuiZeId();

    /**
     * 规则名称
     */
    String getGuiZeName();

    /**
     * 所属专题
     */
    String getSuoShuZhuanTi();

    /**
     * 事件描述
     */
    String getShiJianMiaoShu();

    /**
     * 上次执行日期
     */
    long getShangCiExecuteRiQi();

    /**
     * 所属专题ID
     */
    String getSuoShuZhuanTiId();
}
