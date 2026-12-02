package com.groma.models.smartplanningapplication.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取作战意图分析智能体，编译期禁止误调写 Setter
 */
public interface CombatIntentAnalyzeAgentReadOnly {
    String getInstanceId();
}
