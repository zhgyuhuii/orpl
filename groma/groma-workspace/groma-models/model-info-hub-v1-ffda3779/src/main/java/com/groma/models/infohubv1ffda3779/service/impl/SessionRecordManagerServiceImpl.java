package com.groma.models.infohubv1ffda3779.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerCreateSessionRecordProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerCreateYiGeSessionRecordProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerGenerateHuiHuaShuJuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerWanChengSessionRecordProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.SessionRecordEntity;
import com.groma.models.infohubv1ffda3779.model.entity.SessionRecordManagerEntity;
import com.groma.models.infohubv1ffda3779.service.ISessionRecordManagerService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 会话记录管理 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class SessionRecordManagerServiceImpl implements ISessionRecordManagerService {
    @Override
    public boolean jinRuHuiHuaGenerateState(GromaWorldContext ctx, SessionRecordManagerEntity self,
            SessionRecordEntity currentSessionRecord) {
        // @GromaUserCode-START ["E0iQk2TWTy2rAOl87jm"]
        // 过程「进入会话生成状态」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["E0iQk2TWTy2rAOl87jm"]

        return new SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask(ctx, self, currentSessionRecord).startTopLevel();
    }

    @Override
    public boolean createSessionRecord(GromaWorldContext ctx, SessionRecordManagerEntity self,
            String wenTi, SessionRecordEntity currentSessionRecord) {
        // @GromaUserCode-START ["fhyeoioag1qS8IMEE63"]
        // 过程「创建会话记录」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["fhyeoioag1qS8IMEE63"]

        return new SessionRecordManagerCreateSessionRecordProcessTask(ctx, self, wenTi, currentSessionRecord).startTopLevel();
    }

    @Override
    public boolean updateHuiHuaProcedureContent(GromaWorldContext ctx,
            SessionRecordManagerEntity self, SessionRecordEntity currentSessionRecord,
            String generateProcedureContent) {
        // @GromaUserCode-START ["jQCbnNXVmn6qpYiexFQ"]
        // 过程「更新会话过程内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["jQCbnNXVmn6qpYiexFQ"]

        return new SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask(ctx, self, currentSessionRecord, generateProcedureContent).startTopLevel();
    }

    @Override
    public boolean wanChengSessionRecord(GromaWorldContext ctx, SessionRecordManagerEntity self,
            SessionRecordEntity currentSessionRecord, String generateResultContent) {
        // @GromaUserCode-START ["392FI5a2LDiwE2ER32N"]
        // 过程「完成会话记录」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["392FI5a2LDiwE2ER32N"]

        return new SessionRecordManagerWanChengSessionRecordProcessTask(ctx, self, currentSessionRecord, generateResultContent).startTopLevel();
    }

    @Override
    public boolean createYiGeSessionRecord(GromaWorldContext ctx, SessionRecordManagerEntity self) {
        // @GromaUserCode-START ["1gCAvcELpm2qTJKro2E"]
        // 过程「创建一个会话记录」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["1gCAvcELpm2qTJKro2E"]

        return new SessionRecordManagerCreateYiGeSessionRecordProcessTask(ctx, self).startTopLevel();
    }

    @Override
    public boolean generateHuiHuaShuJu(GromaWorldContext ctx, SessionRecordManagerEntity self,
            List<SessionRecordEntity> sessionRecordList, String huiHuaShuJu) {
        // @GromaUserCode-START ["N5MwwKhPIhTUllHbjRE"]
        // 过程「生成会话数据」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["N5MwwKhPIhTUllHbjRE"]

        return new SessionRecordManagerGenerateHuiHuaShuJuProcessTask(ctx, self, sessionRecordList, huiHuaShuJu).startTopLevel();
    }
}
