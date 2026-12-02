package com.groma.models.smartplanningapplication.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取目标点，编译期禁止误调写 Setter
 */
public interface TargetDianReadOnly {
    String getInstanceId();

    /**
     * 名称
     */
    String getName();

    /**
     * 阵营
     */
    String getZhenYing();

    /**
     * 经度
     */
    String getLongitude();

    /**
     * 类型
     */
    String getType();

    /**
     * 纬度
     */
    String getLatitude();

    /**
     * 高度
     */
    String getHeight();

    /**
     * 速度
     */
    String getSpeed();
}
