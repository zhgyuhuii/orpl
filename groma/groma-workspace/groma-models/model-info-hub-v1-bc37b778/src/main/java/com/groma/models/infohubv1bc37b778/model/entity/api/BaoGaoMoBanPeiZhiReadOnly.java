package com.groma.models.infohubv1bc37b778.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取报告模板配置，编译期禁止误调写 Setter
 */
public interface BaoGaoMoBanPeiZhiReadOnly {
    String getInstanceId();

    /**
     * 节点ID
     */
    String getJieDianId();

    /**
     * 父节点ID
     */
    String getFuJieDianId();

    /**
     * 名称
     */
    String getName();

    /**
     * 所属专题ID
     */
    String getSuoShuZhuanTiId();

    /**
     * 顺序
     */
    long getShunXu();

    /**
     * 类型
     */
    String getType();

    /**
     * 列定义
     */
    String getLieDingYi();

    /**
     * 生成要求
     */
    String getGenerateYaoQiu();

    /**
     * 层级
     */
    String getCengJi();

    /**
     * 编码
     */
    String getBianMa();

    /**
     * 说明
     */
    String getShuoMing();

    /**
     * 生成方式
     */
    String getGenerateFangShi();

    /**
     * 数据来源
     */
    String getShuJuLaiYuan();

    /**
     * 所属专题
     */
    String getSuoShuZhuanTi();
}
