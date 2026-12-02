package com.groma.models.smartplanningapplication.model.entity.api;

import com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取地图展示对象，编译期禁止误调写 Setter
 */
public interface DiTuZhanShiObjectReadOnly {
    String getInstanceId();

    /**
     * 对象标识
     */
    String getObjectIdentifier();

    /**
     * 对象名称
     */
    String getObjectName();

    /**
     * 对象类型
     */
    String getObjectType();

    /**
     * 主题
     */
    String getZhuTi();

    /**
     * 图层
     */
    String getTuCeng();

    /**
     * 半径
     */
    double getBanJing();

    /**
     * 状态标识
     */
    long getStateIdentifier();

    /**
     * 空间类型
     */
    KongJianTypeEnum getKongJianType();

    /**
     * 点位样式
     */
    String getPointYangShi();

    /**
     * 路线样式
     */
    String getRouteYangShi();

    /**
     * 地理点位
     */
    String getGeoPoint();

    /**
     * 地理路线
     */
    String getGeoRoute();

    /**
     * 地理区域
     */
    String getGeoRegion();

    /**
     * 区域样式
     */
    String getAreaYangShi();

    /**
     * 伴随信息
     */
    String getBanSuiInfo();
}
