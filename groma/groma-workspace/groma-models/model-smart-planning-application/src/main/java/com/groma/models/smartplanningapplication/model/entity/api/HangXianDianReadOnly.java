package com.groma.models.smartplanningapplication.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取航线点，编译期禁止误调写 Setter
 */
public interface HangXianDianReadOnly extends DiTuZhanShiObjectReadOnly {
    /**
     * 经度
     */
    String getLongitude();

    /**
     * 纬度
     */
    String getLatitude();

    /**
     * 高度
     */
    String getHeight();

    /**
     * 所属单元标识
     */
    String getSuoShuDanYuanIdentifier();

    /**
     * 所属航线标识
     */
    String getSuoShuHangXianIdentifier();

    /**
     * 序号
     */
    String getIndex();

    /**
     * 计划标识
     */
    String getPlannedIdentifier();

    /**
     * 阵营标识
     */
    String getZhenYingIdentifier();
}
