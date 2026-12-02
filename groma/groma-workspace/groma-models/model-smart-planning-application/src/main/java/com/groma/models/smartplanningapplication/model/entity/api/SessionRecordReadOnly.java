package com.groma.models.smartplanningapplication.model.entity.api;

import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取会话记录，编译期禁止误调写 Setter
 */
public interface SessionRecordReadOnly {
    String getInstanceId();

    /**
     * 会话标识
     */
    String getHuiHuaIdentifier();

    /**
     * 提交内容
     */
    String getTiJiaoContent();

    /**
     * 会话状态
     */
    String getHuiHuaState();

    /**
     * 生成过程内容
     */
    String getGenerateProcedureContent();

    /**
     * 生成结果内容
     */
    String getGenerateResultContent();

    /**
     * 错误信息
     */
    String getErrorMessage();
}
