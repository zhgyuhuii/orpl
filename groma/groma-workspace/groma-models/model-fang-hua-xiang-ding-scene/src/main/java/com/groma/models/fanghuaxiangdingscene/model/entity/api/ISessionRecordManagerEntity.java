package com.groma.models.fanghuaxiangdingscene.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity;
import java.lang.String;
import java.util.List;

/**
 * 对象类型可变契约（方圆对象类型原名：会话记录管理；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "64aV85V3lYBY90GHWLs",
        zhName = "会话记录管理",
        kind = "TYPE_API"
)
public interface ISessionRecordManagerEntity extends SessionRecordManagerReadOnly {
    /**
     * 写入会话记录列表并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setSessionRecordList(List<SessionRecordEntity> value, GromaWorldContext ctx);

    /**
     * 写入会话数据并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setHuiHuaShuJu(String value, GromaWorldContext ctx);
}
