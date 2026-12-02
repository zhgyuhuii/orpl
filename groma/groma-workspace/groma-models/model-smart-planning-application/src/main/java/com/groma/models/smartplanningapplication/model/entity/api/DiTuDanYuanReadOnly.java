package com.groma.models.smartplanningapplication.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取地图单元，编译期禁止误调写 Setter
 */
public interface DiTuDanYuanReadOnly {
    String getInstanceId();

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
     * 名称
     */
    String getName();

    /**
     * 类型
     */
    String getType();

    /**
     * 标识
     */
    String getIdentifier();

    /**
     * 计划标识
     */
    String getPlannedIdentifier();

    /**
     * 阵营标识
     */
    String getZhenYingIdentifier();

    /**
     * 数量
     */
    String getCount();

    /**
     * 所属编组
     */
    String getSuoShuBianGroup();
}
