package com.groma.models.infohubv1ffda3779.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取证据，编译期禁止误调写 Setter
 */
public interface ZhengJuReadOnly {
    String getInstanceId();

    /**
     * 所属报告
     */
    String getSuoShuBaoGao();

    /**
     * 采集时间
     */
    String getCaiJiTime();

    /**
     * 发布时间
     */
    String getFaBuTime();

    /**
     * 证据描述
     */
    String getZhengJuMiaoShu();

    /**
     * 引用数据源
     */
    String getYinYongShuJuYuan();

    /**
     * 原文链接
     */
    String getOriginalWenLianJie();

    /**
     * 原文快照
     */
    String getOriginalWenKuaiZhao();

    /**
     * 证据ID
     */
    String getZhengJuId();
}
