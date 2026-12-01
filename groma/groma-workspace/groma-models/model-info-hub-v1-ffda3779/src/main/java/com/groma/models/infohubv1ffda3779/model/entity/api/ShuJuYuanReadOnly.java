package com.groma.models.infohubv1ffda3779.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取数据源，编译期禁止误调写 Setter
 */
public interface ShuJuYuanReadOnly {
    String getInstanceId();

    /**
     * 数据源ID
     */
    String getShuJuYuanId();

    /**
     * 名称
     */
    String getName();

    /**
     * 域名链接
     */
    String getYuMingLianJie();

    /**
     * 采集频率限制
     */
    String getCaiJiPinLvXianZhi();
}
