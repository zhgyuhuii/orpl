package com.groma.models.sectionwithendstation.service.impl;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.sectionwithendstation.model.entity.DefaultSceneEntity;
import com.groma.models.sectionwithendstation.model.vo.DefaultSectionWithEndStationRespVO;
import com.groma.models.sectionwithendstation.model.vo.DefaultSuanZiProcedureRespVO;
import com.groma.models.sectionwithendstation.service.IDefaultSceneOrchestratorService;
import com.groma.models.sectionwithendstation.service.IDefaultSceneService;
import java.lang.Override;
import java.lang.String;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 场景「默认场景」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class DefaultSceneOrchestratorServiceImpl implements IDefaultSceneOrchestratorService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    private final IDefaultSceneService defaultSceneService;

    public DefaultSceneOrchestratorServiceImpl(GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager, IDefaultSceneService defaultSceneService) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
        this.defaultSceneService = defaultSceneService;
    }

    @Override
    public DefaultSectionWithEndStationRespVO sectionWithEndStation(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "defaultScene", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            DefaultSceneEntity sceneHost = (DefaultSceneEntity) ctx.namedInstance("scene:JERevRDeQAIXE5xb41k");
            DefaultSectionWithEndStationRespVO vo = new DefaultSectionWithEndStationRespVO();
            GromaProcessTask launched = this.defaultSceneService.sectionWithEndStation(ctx, sceneHost);
            vo.setSucceeded(launched != null);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public DefaultSuanZiProcedureRespVO suanZiProcedure(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "defaultScene", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            DefaultSceneEntity sceneHost = (DefaultSceneEntity) ctx.namedInstance("scene:JERevRDeQAIXE5xb41k");
            DefaultSuanZiProcedureRespVO vo = new DefaultSuanZiProcedureRespVO();
            boolean ok = this.defaultSceneService.suanZiProcedure(ctx, sceneHost);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }
}
