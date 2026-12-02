package com.groma.models.smartplanningapplication.controller;

import com.groma.base.common.Result;
import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.WorldSnapshot;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppAnalyzeCombatIntentReqDTO;
import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppFetchCombatIntentJiQingBaoInfoReqDTO;
import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppGenerateCombatPlanReqDTO;
import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppSceneStartDTO;
import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppZhiNengGenerateScenarioConfigReqDTO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppAnalyzeCombatIntentRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppFaQiSmartPlanningHuiHuaRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppFetchCombatIntentJiQingBaoInfoRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppGenerateCombatPlanRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppZhanShiCombatPlanRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppZhiNengGenerateScenarioConfigRespVO;
import com.groma.models.smartplanningapplication.service.ISmartPlanningAppSceneOrchestratorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.lang.Object;
import java.lang.String;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 场景 REST 控制器：智能筹划应用场景（Controller 仅负责协议接入与出入参暴露，业务逻辑委派 ISmartPlanningAppSceneOrchestratorService）
 */
@Tag(
        name = "[模型:智能筹划应用] 智能筹划应用场景",
        description = "方圆场景标准业务与推演接口 [modelCode=smart-planning-application, sceneCode=smartPlanningAppScene]"
)
@RestController
@RequestMapping("/api/v1/models/smart-planning-application/scenes/smartPlanningAppScene")
@GromaMeta(
        id = "hC1vBfHTMO5wGNwivnD",
        zhName = "智能筹划应用场景控制器",
        kind = "CONTROLLER"
)
public class SmartPlanningAppSceneController {
    private final ISmartPlanningAppSceneOrchestratorService sceneService;

    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    public SmartPlanningAppSceneController(ISmartPlanningAppSceneOrchestratorService sceneService,
            GromaModuleRuntime moduleRuntime, GromaSessionManager sessionManager) {
        this.sceneService = sceneService;
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
    }

    @Operation(
            operationId = "smart_planning_application_smartPlanningAppScene_fetchCombatIntentJiQingBaoInfo",
            summary = "获取作战意图及情报信息"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/fetchCombatIntentJiQingBaoInfo")
    public Result<SmartPlanningAppFetchCombatIntentJiQingBaoInfoRespVO> fetchCombatIntentJiQingBaoInfo(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) SmartPlanningAppFetchCombatIntentJiQingBaoInfoReqDTO req) {
        return Result.ok(sceneService.fetchCombatIntentJiQingBaoInfo(sessionId, req));
    }

    @Operation(
            operationId = "smart_planning_application_smartPlanningAppScene_faQiSmartPlanningHuiHua",
            summary = "发起智能筹划会话"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/faQiSmartPlanningHuiHua")
    public Result<SmartPlanningAppFaQiSmartPlanningHuiHuaRespVO> faQiSmartPlanningHuiHua(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId) {
        return Result.ok(sceneService.faQiSmartPlanningHuiHua(sessionId));
    }

    @Operation(
            operationId = "smart_planning_application_smartPlanningAppScene_analyzeCombatIntent",
            summary = "分析作战意图"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/analyzeCombatIntent")
    public Result<SmartPlanningAppAnalyzeCombatIntentRespVO> analyzeCombatIntent(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) SmartPlanningAppAnalyzeCombatIntentReqDTO req) {
        return Result.ok(sceneService.analyzeCombatIntent(sessionId, req));
    }

    @Operation(
            operationId = "smart_planning_application_smartPlanningAppScene_generateCombatPlan",
            summary = "生成作战计划"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/generateCombatPlan")
    public Result<SmartPlanningAppGenerateCombatPlanRespVO> generateCombatPlan(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) SmartPlanningAppGenerateCombatPlanReqDTO req) {
        return Result.ok(sceneService.generateCombatPlan(sessionId, req));
    }

    @Operation(
            operationId = "smart_planning_application_smartPlanningAppScene_zhiNengGenerateScenarioConfig",
            summary = "智能生成想定配置"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/zhiNengGenerateScenarioConfig")
    public Result<SmartPlanningAppZhiNengGenerateScenarioConfigRespVO> zhiNengGenerateScenarioConfig(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) SmartPlanningAppZhiNengGenerateScenarioConfigReqDTO req) {
        return Result.ok(sceneService.zhiNengGenerateScenarioConfig(sessionId, req));
    }

    @Operation(
            operationId = "smart_planning_application_smartPlanningAppScene_zhanShiCombatPlan",
            summary = "展示作战计划"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/zhanShiCombatPlan")
    public Result<SmartPlanningAppZhanShiCombatPlanRespVO> zhanShiCombatPlan(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId) {
        return Result.ok(sceneService.zhanShiCombatPlan(sessionId));
    }

    @PostMapping("/sessions")
    public Result<String> startSession(
            @RequestBody(required = false) Map<String, Object> startParams) {
        SmartPlanningAppSceneStartDTO dto = SmartPlanningAppSceneStartDTO.fromMap(startParams);
        return Result.ok(sessionManager.startSession(moduleRuntime, "smartPlanningAppScene", dto.getInitialOverrides(), dto.getSeed(), dto.getStartPaused()));
    }

    @GetMapping("/sessions/{sessionId}/snapshot")
    public Result<WorldSnapshot> getSnapshot(@PathVariable String sessionId) {
        return Result.ok(sessionManager.getSnapshot(sessionId));
    }
}
