package com.groma.models.infohubv1bc37b778.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.SessionRecordEntity;
import com.groma.models.infohubv1bc37b778.model.entity.SessionRecordManagerEntity;
import java.lang.String;
import java.util.List;

/**
 * 会话记录管理 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface ISessionRecordManagerService {
    /**
     * 会话记录管理（方圆过程原名：进入会话生成状态）—— 瞬时算子：同步执行完毕
     */
    boolean jinRuHuiHuaGenerateState(GromaWorldContext ctx, SessionRecordManagerEntity self,
            SessionRecordEntity currentSessionRecord);

    /**
     * 会话记录管理（方圆过程原名：创建会话记录）—— 瞬时算子：同步执行完毕
     */
    boolean createSessionRecord(GromaWorldContext ctx, SessionRecordManagerEntity self,
            String wenTi, SessionRecordEntity currentSessionRecord);

    /**
     * 会话记录管理（方圆过程原名：更新会话过程内容）—— 瞬时算子：同步执行完毕
     */
    boolean updateHuiHuaProcedureContent(GromaWorldContext ctx, SessionRecordManagerEntity self,
            SessionRecordEntity currentSessionRecord, String generateProcedureContent);

    /**
     * 会话记录管理（方圆过程原名：完成会话记录）—— 瞬时算子：同步执行完毕
     */
    boolean wanChengSessionRecord(GromaWorldContext ctx, SessionRecordManagerEntity self,
            SessionRecordEntity currentSessionRecord, String generateResultContent);

    /**
     * 会话记录管理（方圆过程原名：创建一个会话记录）—— 瞬时算子：同步执行完毕
     */
    boolean createYiGeSessionRecord(GromaWorldContext ctx, SessionRecordManagerEntity self);

    /**
     * 会话记录管理（方圆过程原名：生成会话数据）—— 瞬时算子：同步执行完毕
     */
    boolean generateHuiHuaShuJu(GromaWorldContext ctx, SessionRecordManagerEntity self,
            List<SessionRecordEntity> sessionRecordList, String huiHuaShuJu);
}
