package com.groma.models.smartplanningapplication.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取伴随信息，编译期禁止误调写 Setter
 */
public interface BanSuiInfoReadOnly {
    String getInstanceId();

    /**
     * HTML页面
     */
    String getHtmlYeMian();

    /**
     * X偏移量
     */
    double getXPianYiLiang();

    /**
     * Y偏移量
     */
    double getYPianYiLiang();

    /**
     * 是否显示关闭按钮
     */
    boolean isXianShiGuanBiAnNiu();

    /**
     * 是否自动关闭
     */
    boolean isZiDongGuanBi();

    /**
     * 自动关闭时间
     */
    long getZiDongGuanBiTime();

    /**
     * 是否失去焦点时关闭
     */
    boolean isShiQuJiaoDianShiGuanBi();

    /**
     * 是否切换显示
     */
    boolean isQieHuanXianShi();
}
