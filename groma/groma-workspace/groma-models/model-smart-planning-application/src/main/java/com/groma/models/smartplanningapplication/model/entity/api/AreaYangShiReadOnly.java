package com.groma.models.smartplanningapplication.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取区域样式，编译期禁止误调写 Setter
 */
public interface AreaYangShiReadOnly {
    String getInstanceId();

    /**
     * 是否填充
     */
    boolean isTianChong();

    /**
     * 填充颜色
     */
    String getTianChongYanSe();

    /**
     * 填充透明度
     */
    double getTianChongTouMingDu();

    /**
     * 材质类型
     */
    String getCaiZhiType();

    /**
     * 是否显示边框
     */
    boolean isXianShiBianKuang();

    /**
     * 边框颜色
     */
    String getBianKuangYanSe();

    /**
     * 边框宽度
     */
    double getBianKuangWidth();

    /**
     * 边框透明度
     */
    double getBianKuangTouMingDu();
}
