package com.groma.models.infohubv1bc37b778.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取智能问答会话，编译期禁止误调写 Setter
 */
public interface ZhiNengWenDaHuiHuaReadOnly {
    String getInstanceId();

    /**
     * 会话ID
     */
    String getHuiHuaId();

    /**
     * 提问人
     */
    String getTiWenRen();

    /**
     * 问题
     */
    String getWenTi();

    /**
     * 选择专题
     */
    String getXuanZeZhuanTi();

    /**
     * 生成报告
     */
    String getGenerateBaoGao();

    /**
     * 提问时间
     */
    long getTiWenTime();
}
