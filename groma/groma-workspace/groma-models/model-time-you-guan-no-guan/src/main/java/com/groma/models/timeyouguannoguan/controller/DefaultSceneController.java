package com.groma.models.timeyouguannoguan.controller;

import com.groma.base.common.Result;
import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.WorldSnapshot;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.timeyouguannoguan.model.dto.DefaultSceneStartDTO;
import com.groma.models.timeyouguannoguan.model.vo.DefaultSuanZiProcedureRespVO;
import com.groma.models.timeyouguannoguan.model.vo.DefaultTimeYouGuanProcedureRespVO;
import com.groma.models.timeyouguannoguan.service.IDefaultSceneOrchestratorService;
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
 * 场景 REST 控制器：默认场景（Controller 仅负责协议接入与出入参暴露，业务逻辑委派 IDefaultSceneOrchestratorService）
 */
@Tag(
        name = "[模型:时间有关无关] 默认场景",
        description = "方圆场景标准业务与推演接口 [modelCode=time-you-guan-no-guan, sceneCode=defaultScene]"
)
@RestController
@RequestMapping("/api/v1/models/time-you-guan-no-guan/scenes/defaultScene")
@GromaMeta(
        id = "JERevRDeQAIXE5xb41k",
        zhName = "默认场景控制器",
        kind = "CONTROLLER"
)
public class DefaultSceneController {
    private final IDefaultSceneOrchestratorService sceneService;

    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    public DefaultSceneController(IDefaultSceneOrchestratorService sceneService,
            GromaModuleRuntime moduleRuntime, GromaSessionManager sessionManager) {
        this.sceneService = sceneService;
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
    }

    @Operation(
            operationId = "time_you_guan_no_guan_defaultScene_timeYouGuanProcedure",
            summary = "时间有关过程"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/timeYouGuanProcedure")
    public Result<DefaultTimeYouGuanProcedureRespVO> timeYouGuanProcedure(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId) {
        return Result.ok(sceneService.timeYouGuanProcedure(sessionId));
    }

    @Operation(
            operationId = "time_you_guan_no_guan_defaultScene_timeYouGuanProcedure_session",
            summary = "时间有关过程（会话沙盒内执行）"
    )
    @PostMapping("/sessions/{sessionId}/actions/timeYouGuanProcedure")
    public Result<DefaultTimeYouGuanProcedureRespVO> timeYouGuanProcedureInSession(
            @PathVariable String sessionId) {
        return Result.ok(sceneService.timeYouGuanProcedure(sessionId));
    }

    @Operation(
            operationId = "time_you_guan_no_guan_defaultScene_suanZiProcedure",
            summary = "算子过程"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/suanZiProcedure")
    public Result<DefaultSuanZiProcedureRespVO> suanZiProcedure(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId) {
        return Result.ok(sceneService.suanZiProcedure(sessionId));
    }

    @Operation(
            operationId = "time_you_guan_no_guan_defaultScene_suanZiProcedure_session",
            summary = "算子过程（会话沙盒内执行）"
    )
    @PostMapping("/sessions/{sessionId}/actions/suanZiProcedure")
    public Result<DefaultSuanZiProcedureRespVO> suanZiProcedureInSession(
            @PathVariable String sessionId) {
        return Result.ok(sceneService.suanZiProcedure(sessionId));
    }

    @PostMapping("/sessions")
    public Result<String> startSession(
            @RequestBody(required = false) Map<String, Object> startParams) {
        DefaultSceneStartDTO dto = DefaultSceneStartDTO.fromMap(startParams);
        return Result.ok(sessionManager.startSession(moduleRuntime, "defaultScene", dto.getInitialOverrides(), dto.getSeed(), dto.getStartPaused()));
    }

    @GetMapping("/sessions/{sessionId}/snapshot")
    public Result<WorldSnapshot> getSnapshot(@PathVariable String sessionId) {
        return Result.ok(sessionManager.getSnapshot(sessionId));
    }
}
