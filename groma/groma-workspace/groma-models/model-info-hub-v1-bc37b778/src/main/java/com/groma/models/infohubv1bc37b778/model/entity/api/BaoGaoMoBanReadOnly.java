package com.groma.models.infohubv1bc37b778.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取报告模板，编译期禁止误调写 Setter
 */
public interface BaoGaoMoBanReadOnly {
    String getInstanceId();

    /**
     * 模板ID
     */
    String getMoBanId();

    /**
     * 结构名称
     */
    String getJieGouName();

    /**
     * 章节顺序
     */
    double getZhangJieShunXu();

    /**
     * 所属专题
     */
    String getSuoShuZhuanTi();

    /**
     * 是否可配置
     */
    String getShiFouKePeiZhi();
}
