package com.groma.models.fanghuaxiangdingscene.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：会话记录；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "S9DrA4smSBcjxbUuoz5",
        zhName = "会话记录",
        kind = "TYPE_API"
)
public interface ISessionRecordEntity extends SessionRecordReadOnly {
    /**
     * 写入会话标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setHuiHuaIdentifier(String value, GromaWorldContext ctx);

    /**
     * 写入提交内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTiJiaoContent(String value, GromaWorldContext ctx);

    /**
     * 写入会话状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setHuiHuaState(String value, GromaWorldContext ctx);

    /**
     * 写入生成过程内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setGenerateProcedureContent(String value, GromaWorldContext ctx);

    /**
     * 写入生成结果内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setGenerateResultContent(String value, GromaWorldContext ctx);

    /**
     * 写入错误信息并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setErrorMessage(String value, GromaWorldContext ctx);
}
