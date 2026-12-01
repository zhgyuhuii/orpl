package com.groma.models.infohubv1bc37b778.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取session列表，编译期禁止误调写 Setter
 */
public interface Sessionlb2ReadOnly {
    String getInstanceId();

    /**
     * agent名称
     */
    String getAgentName();

    /**
     * 创建时间
     */
    String getCreateTime();

    /**
     * 会话状态
     */
    String getHuiHuaState();

    /**
     * 会话id
     */
    String getHuiHuaId();
}
