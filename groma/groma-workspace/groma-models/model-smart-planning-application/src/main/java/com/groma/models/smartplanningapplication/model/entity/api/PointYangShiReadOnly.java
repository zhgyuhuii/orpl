package com.groma.models.smartplanningapplication.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取点位样式，编译期禁止误调写 Setter
 */
public interface PointYangShiReadOnly {
    String getInstanceId();

    /**
     * 图片地址
     */
    String getTuPianDiZhi();

    /**
     * 外观名称
     */
    String getWaiGuanName();

    /**
     * 是否根据图片生成名称
     */
    boolean isGenJuTuPianGenerateName();

    /**
     * 颜色
     */
    String getYanSe();

    /**
     * 缩放比例
     */
    double getSuoFangBiLi();

    /**
     * 方向角
     */
    double getDirectionJiao();

    /**
     * 透明度
     */
    double getTouMingDu();

    /**
     * 是否随距离缩放
     */
    boolean isSuiDistanceSuoFang();
}
