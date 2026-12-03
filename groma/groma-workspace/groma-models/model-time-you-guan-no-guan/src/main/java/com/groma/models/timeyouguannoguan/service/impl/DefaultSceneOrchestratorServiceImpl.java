package com.groma.models.timeyouguannoguan.service.impl;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.timeyouguannoguan.model.entity.DefaultSceneEntity;
import com.groma.models.timeyouguannoguan.model.vo.DefaultSuanZiProcedureRespVO;
import com.groma.models.timeyouguannoguan.model.vo.DefaultTimeYouGuanProcedureRespVO;
import com.groma.models.timeyouguannoguan.service.IDefaultSceneOrchestratorService;
import com.groma.models.timeyouguannoguan.service.IDefaultSceneService;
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
    public DefaultTimeYouGuanProcedureRespVO timeYouGuanProcedure(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "defaultScene", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            DefaultSceneEntity sceneHost = (DefaultSceneEntity) ctx.namedInstance("scene:JERevRDeQAIXE5xb41k");
            DefaultTimeYouGuanProcedureRespVO vo = new DefaultTimeYouGuanProcedureRespVO();
            GromaProcessTask launched = this.defaultSceneService.timeYouGuanProcedure(ctx, sceneHost);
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
