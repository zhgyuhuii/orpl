package com.groma.models.smartplanningapplication.service.impl;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.smartplanningapplication.model.bo.SmartPlanningAppSceneFaQiSmartPlanningHuiHuaOutBO;
import com.groma.models.smartplanningapplication.model.bo.SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoOutBO;
import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppAnalyzeCombatIntentReqDTO;
import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppFetchCombatIntentJiQingBaoInfoReqDTO;
import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppGenerateCombatPlanReqDTO;
import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppZhiNengGenerateScenarioConfigReqDTO;
import com.groma.models.smartplanningapplication.model.entity.CombatIntentAnalyzeAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.ScenarioConfigGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningAppSceneEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppAnalyzeCombatIntentRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppFaQiSmartPlanningHuiHuaRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppFetchCombatIntentJiQingBaoInfoRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppGenerateCombatPlanRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppZhanShiCombatPlanRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppZhiNengGenerateScenarioConfigRespVO;
import com.groma.models.smartplanningapplication.service.ICombatIntentAnalyzeAgentService;
import com.groma.models.smartplanningapplication.service.ICombatPlanGenerateAgentService;
import com.groma.models.smartplanningapplication.service.IScenarioConfigGenerateAgentService;
import com.groma.models.smartplanningapplication.service.ISmartPlanningAppSceneOrchestratorService;
import com.groma.models.smartplanningapplication.service.ISmartPlanningAppSceneService;
import com.groma.models.smartplanningapplication.service.ISmartPlanningSituationMapService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 场景「智能筹划应用场景」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class SmartPlanningAppSceneOrchestratorServiceImpl implements ISmartPlanningAppSceneOrchestratorService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    private final ISmartPlanningAppSceneService smartPlanningAppSceneService;

    private final ICombatIntentAnalyzeAgentService combatIntentAnalyzeAgentService;

    private final ICombatPlanGenerateAgentService combatPlanGenerateAgentService;

    private final IScenarioConfigGenerateAgentService scenarioConfigGenerateAgentService;

    private final ISmartPlanningSituationMapService smartPlanningSituationMapService;

    public SmartPlanningAppSceneOrchestratorServiceImpl(GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager,
            ISmartPlanningAppSceneService smartPlanningAppSceneService,
            ICombatIntentAnalyzeAgentService combatIntentAnalyzeAgentService,
            ICombatPlanGenerateAgentService combatPlanGenerateAgentService,
            IScenarioConfigGenerateAgentService scenarioConfigGenerateAgentService,
            ISmartPlanningSituationMapService smartPlanningSituationMapService) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
        this.smartPlanningAppSceneService = smartPlanningAppSceneService;
        this.combatIntentAnalyzeAgentService = combatIntentAnalyzeAgentService;
        this.combatPlanGenerateAgentService = combatPlanGenerateAgentService;
        this.scenarioConfigGenerateAgentService = scenarioConfigGenerateAgentService;
        this.smartPlanningSituationMapService = smartPlanningSituationMapService;
    }

    @Override
    public SmartPlanningAppFetchCombatIntentJiQingBaoInfoRespVO fetchCombatIntentJiQingBaoInfo(
            String sessionId, SmartPlanningAppFetchCombatIntentJiQingBaoInfoReqDTO req) {
        SmartPlanningAppFetchCombatIntentJiQingBaoInfoReqDTO safeReq = req != null ? req : new SmartPlanningAppFetchCombatIntentJiQingBaoInfoReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "smartPlanningAppScene", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            SmartPlanningAppSceneEntity sceneHost = (SmartPlanningAppSceneEntity) ctx.namedInstance("scene:hC1vBfHTMO5wGNwivnD");
            SmartPlanningAppFetchCombatIntentJiQingBaoInfoRespVO vo = new SmartPlanningAppFetchCombatIntentJiQingBaoInfoRespVO();
            SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoOutBO resultBo = this.smartPlanningAppSceneService.fetchCombatIntentJiQingBaoInfo(ctx, sceneHost, safeReq.getYiTu(), "", safeReq.getYueShu(), safeReq.getBingLi(), safeReq.getDiFangQingBao());
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setQingQiuWenZi(resultBo.getQingQiuWenZi());
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public SmartPlanningAppFaQiSmartPlanningHuiHuaRespVO faQiSmartPlanningHuiHua(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "smartPlanningAppScene", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            SmartPlanningAppSceneEntity sceneHost = (SmartPlanningAppSceneEntity) ctx.namedInstance("scene:hC1vBfHTMO5wGNwivnD");
            SmartPlanningAppFaQiSmartPlanningHuiHuaRespVO vo = new SmartPlanningAppFaQiSmartPlanningHuiHuaRespVO();
            SmartPlanningAppSceneFaQiSmartPlanningHuiHuaOutBO resultBo = this.smartPlanningAppSceneService.faQiSmartPlanningHuiHua(ctx, sceneHost, "");
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setHuiHua(resultBo.getHuiHua());
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public SmartPlanningAppAnalyzeCombatIntentRespVO analyzeCombatIntent(String sessionId,
            SmartPlanningAppAnalyzeCombatIntentReqDTO req) {
        SmartPlanningAppAnalyzeCombatIntentReqDTO safeReq = req != null ? req : new SmartPlanningAppAnalyzeCombatIntentReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "smartPlanningAppScene", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            SmartPlanningAppSceneEntity sceneHost = (SmartPlanningAppSceneEntity) ctx.namedInstance("scene:hC1vBfHTMO5wGNwivnD");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("3Kgm6syuRxTdlWwIy4h"));
            CombatIntentAnalyzeAgentEntity targetHost = __rawHost instanceof CombatIntentAnalyzeAgentEntity __typed ? __typed : (CombatIntentAnalyzeAgentEntity) ctx.spawn(new CombatIntentAnalyzeAgentEntity(ctx.nextInstanceId("host")));
            SessionRecordManagerEntity __in_sessionRecordManager = (safeReq.getSessionRecordManager() == null || safeReq.getSessionRecordManager().isBlank()) ? null : (ctx.findInstance(safeReq.getSessionRecordManager()) instanceof SessionRecordManagerEntity __found ? __found : (SessionRecordManagerEntity) ctx.spawn(new SessionRecordManagerEntity(safeReq.getSessionRecordManager())));
            SmartPlanningAppAnalyzeCombatIntentRespVO vo = new SmartPlanningAppAnalyzeCombatIntentRespVO();
            GromaProcessTask launched = this.combatIntentAnalyzeAgentService.analyzeCombatIntent(ctx, targetHost, __in_sessionRecordManager, safeReq.getWenTiContent(), safeReq.getBuChongContent(), "", safeReq.getHuiHuaId(), "");
            vo.setSucceeded(launched != null);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public SmartPlanningAppGenerateCombatPlanRespVO generateCombatPlan(String sessionId,
            SmartPlanningAppGenerateCombatPlanReqDTO req) {
        SmartPlanningAppGenerateCombatPlanReqDTO safeReq = req != null ? req : new SmartPlanningAppGenerateCombatPlanReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "smartPlanningAppScene", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            SmartPlanningAppSceneEntity sceneHost = (SmartPlanningAppSceneEntity) ctx.namedInstance("scene:hC1vBfHTMO5wGNwivnD");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("1aIY5v8TLn4v8QrWb8H"));
            CombatPlanGenerateAgentEntity targetHost = __rawHost instanceof CombatPlanGenerateAgentEntity __typed ? __typed : (CombatPlanGenerateAgentEntity) ctx.spawn(new CombatPlanGenerateAgentEntity(ctx.nextInstanceId("host")));
            SessionRecordManagerEntity __in_sessionRecordManager = (safeReq.getSessionRecordManager() == null || safeReq.getSessionRecordManager().isBlank()) ? null : (ctx.findInstance(safeReq.getSessionRecordManager()) instanceof SessionRecordManagerEntity __found ? __found : (SessionRecordManagerEntity) ctx.spawn(new SessionRecordManagerEntity(safeReq.getSessionRecordManager())));
            SmartPlanningAppGenerateCombatPlanRespVO vo = new SmartPlanningAppGenerateCombatPlanRespVO();
            GromaProcessTask launched = this.combatPlanGenerateAgentService.generateCombatPlan(ctx, targetHost, __in_sessionRecordManager, safeReq.getZuoZhanMingLingResult(), "", safeReq.getHuiHuaId(), "", safeReq.getBuChongContent(), null);
            vo.setSucceeded(launched != null);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public SmartPlanningAppZhiNengGenerateScenarioConfigRespVO zhiNengGenerateScenarioConfig(
            String sessionId, SmartPlanningAppZhiNengGenerateScenarioConfigReqDTO req) {
        SmartPlanningAppZhiNengGenerateScenarioConfigReqDTO safeReq = req != null ? req : new SmartPlanningAppZhiNengGenerateScenarioConfigReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "smartPlanningAppScene", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            SmartPlanningAppSceneEntity sceneHost = (SmartPlanningAppSceneEntity) ctx.namedInstance("scene:hC1vBfHTMO5wGNwivnD");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("fb59Eq0VfysDAyHx7pO"));
            ScenarioConfigGenerateAgentEntity targetHost = __rawHost instanceof ScenarioConfigGenerateAgentEntity __typed ? __typed : (ScenarioConfigGenerateAgentEntity) ctx.spawn(new ScenarioConfigGenerateAgentEntity(ctx.nextInstanceId("host")));
            SessionRecordManagerEntity __in_sessionRecordManager = (safeReq.getSessionRecordManager() == null || safeReq.getSessionRecordManager().isBlank()) ? null : (ctx.findInstance(safeReq.getSessionRecordManager()) instanceof SessionRecordManagerEntity __found ? __found : (SessionRecordManagerEntity) ctx.spawn(new SessionRecordManagerEntity(safeReq.getSessionRecordManager())));
            SmartPlanningAppZhiNengGenerateScenarioConfigRespVO vo = new SmartPlanningAppZhiNengGenerateScenarioConfigRespVO();
            GromaProcessTask launched = this.scenarioConfigGenerateAgentService.zhiNengGenerateScenarioConfig(ctx, targetHost, __in_sessionRecordManager, safeReq.getCombatPlan(), "", safeReq.getHuiHuaId(), "", safeReq.getBuChongContent());
            vo.setSucceeded(launched != null);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public SmartPlanningAppZhanShiCombatPlanRespVO zhanShiCombatPlan(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "smartPlanningAppScene", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            SmartPlanningAppSceneEntity sceneHost = (SmartPlanningAppSceneEntity) ctx.namedInstance("scene:hC1vBfHTMO5wGNwivnD");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("13f26153bfb3432b88c312b4f1a66da9"));
            SmartPlanningSituationMapEntity targetHost = __rawHost instanceof SmartPlanningSituationMapEntity __typed ? __typed : (SmartPlanningSituationMapEntity) ctx.spawn(new SmartPlanningSituationMapEntity(ctx.nextInstanceId("host")));
            SmartPlanningAppZhanShiCombatPlanRespVO vo = new SmartPlanningAppZhanShiCombatPlanRespVO();
            boolean ok = this.smartPlanningSituationMapService.zhanShiCombatPlan(ctx, targetHost);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }
}
