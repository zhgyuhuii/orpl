package com.groma.models.infohubv1ffda3779.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取专题，编译期禁止误调写 Setter
 */
public interface ZhuanTiReadOnly {
    String getInstanceId();

    /**
     * 专题ID
     */
    String getZhuanTiId();

    /**
     * 专题名称
     */
    String getZhuanTiName();

    /**
     * 描述
     */
    String getMiaoShu();

    /**
     * 创建人
     */
    String getCreateRen();

    /**
     * 报告模板要求
     */
    String getBaoGaoMoBanYaoQiu();
}
