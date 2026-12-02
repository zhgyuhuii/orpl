package com.groma.models.smartplanningapplication.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取水面舰艇单元，编译期禁止误调写 Setter
 */
public interface WaterSurfaceJianTingDanYuanReadOnly extends DiTuZhanShiObjectReadOnly {
    /**
     * 经度
     */
    String getLongitude();

    /**
     * 阵营
     */
    String getZhenYing();

    /**
     * 类型
     */
    String getType();

    /**
     * 数量
     */
    String getCount();

    /**
     * 所属单元信息
     */
    String getSuoShuDanYuanInfo();

    /**
     * 名称
     */
    String getName();

    /**
     * 纬度
     */
    String getLatitude();

    /**
     * 实例名称
     */
    String getShiLiName();
}
