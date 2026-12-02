package com.groma.models.smartplanningapplication.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.SessionRecordManagerCreateSessionRecordOutBO;
import com.groma.models.smartplanningapplication.model.bo.SessionRecordManagerGenerateHuiHuaShuJuOutBO;
import com.groma.models.smartplanningapplication.model.bo.SessionRecordManagerJinRuHuiHuaGenerateStateOutBO;
import com.groma.models.smartplanningapplication.model.bo.SessionRecordManagerUpdateHuiHuaProcedureContentOutBO;
import com.groma.models.smartplanningapplication.model.bo.SessionRecordManagerWanChengSessionRecordOutBO;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import java.lang.String;
import java.util.List;

/**
 * 会话记录管理 业务过程服务接口
 */
public interface ISessionRecordManagerService {
    /**
     * 过程「进入会话生成状态」
     */
    SessionRecordManagerJinRuHuiHuaGenerateStateOutBO jinRuHuiHuaGenerateState(
            GromaWorldContext ctx, SessionRecordManagerEntity self,
            SessionRecordEntity currentSessionRecord);

    /**
     * 过程「更新会话过程内容」
     */
    SessionRecordManagerUpdateHuiHuaProcedureContentOutBO updateHuiHuaProcedureContent(
            GromaWorldContext ctx, SessionRecordManagerEntity self,
            SessionRecordEntity currentSessionRecord, String generateProcedureContent);

    /**
     * 过程「完成会话记录」
     */
    SessionRecordManagerWanChengSessionRecordOutBO wanChengSessionRecord(GromaWorldContext ctx,
            SessionRecordManagerEntity self, SessionRecordEntity currentSessionRecord,
            String generateResultContent);

    /**
     * 过程「创建会话记录」
     */
    SessionRecordManagerCreateSessionRecordOutBO createSessionRecord(GromaWorldContext ctx,
            SessionRecordManagerEntity self, String wenTi,
            SessionRecordEntity currentSessionRecord);

    /**
     * 过程「创建一个会话记录」
     */
    boolean createYiGeSessionRecord(GromaWorldContext ctx, SessionRecordManagerEntity self);

    /**
     * 过程「生成会话数据」
     */
    SessionRecordManagerGenerateHuiHuaShuJuOutBO generateHuiHuaShuJu(GromaWorldContext ctx,
            SessionRecordManagerEntity self, List<SessionRecordEntity> sessionRecordList,
            String huiHuaShuJu);
}
