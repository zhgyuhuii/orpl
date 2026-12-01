package com.groma.models.infohubv1ffda3779.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取报告，编译期禁止误调写 Setter
 */
public interface BaoGaoReadOnly {
    String getInstanceId();

    /**
     * 报告ID
     */
    String getBaoGaoId();

    /**
     * 标题
     */
    String getBiaoTi();

    /**
     * 正文
     */
    String getZhengWen();

    /**
     * 摘要
     */
    String getZhaiYao();

    /**
     * 生成时间
     */
    String getGenerateTime();

    /**
     * 所属时间
     */
    String getSuoShuTime();

    /**
     * 创建人
     */
    String getCreateRen();

    /**
     * 所属专题
     */
    String getSuoShuZhuanTi();

    /**
     * 报告任务ID
     */
    String getBaoGaoTaskId();

    /**
     * 任务类型
     */
    String getTaskType();
}
