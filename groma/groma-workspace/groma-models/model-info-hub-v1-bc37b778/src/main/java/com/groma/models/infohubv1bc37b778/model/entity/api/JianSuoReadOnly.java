package com.groma.models.infohubv1bc37b778.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取检索，编译期禁止误调写 Setter
 */
public interface JianSuoReadOnly {
    String getInstanceId();

    /**
     * 检索ID
     */
    String getJianSuoId();

    /**
     * 检索人
     */
    String getJianSuoRen();

    /**
     * 检索词
     */
    String getJianSuoCi();

    /**
     * 所属专题
     */
    String getSuoShuZhuanTi();

    /**
     * 检索时间
     */
    long getJianSuoTime();

    /**
     * 结果数量
     */
    double getResultCount();
}
