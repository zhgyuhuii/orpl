package com.groma.models.emergencydeduction.controller;

import com.groma.base.common.Result;
import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.WorldSnapshot;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionBoBaoContentZhengLiReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionSceneStartDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionTrainReturnBackReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionZhengLiReturnBackBoBaoContentReqDTO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionBoBaoContentZhengLiRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionTrainForcedStopRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionTrainReturnBackRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionTrainRunRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionTrainWithTimeRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionZhengLiReturnBackBoBaoContentRespVO;
import com.groma.models.emergencydeduction.service.IThreeStationTwoSectionSceneService;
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
 * 场景 REST 控制器：三站两区间积水与列车运行（Controller 仅负责协议接入与出入参暴露，业务逻辑委派 IThreeStationTwoSectionSceneService）
 */
@Tag(
        name = "[模型:应急决策推演-关联] 三站两区间积水与列车运行",
        description = "方圆场景标准业务与推演接口 [modelCode=emergency-deduction, sceneCode=threeStationTwoSection]"
)
@RestController
@RequestMapping("/api/v1/models/emergency-deduction/scenes/threeStationTwoSection")
@GromaMeta(
        id = "d1bcde361aa04509be8878d5de798984",
        zhName = "三站两区间积水与列车运行控制器",
        kind = "CONTROLLER"
)
public class ThreeStationTwoSectionSceneController {
    private final IThreeStationTwoSectionSceneService sceneService;

    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    public ThreeStationTwoSectionSceneController(IThreeStationTwoSectionSceneService sceneService,
            GromaModuleRuntime moduleRuntime, GromaSessionManager sessionManager) {
        this.sceneService = sceneService;
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
    }

    @Operation(
            operationId = "emergency_deduction_threeStationTwoSection_trainWithTime",
            summary = "列车进入线路"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/trainWithTime")
    public Result<ThreeStationTwoSectionTrainWithTimeRespVO> trainWithTime(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId) {
        return Result.ok(sceneService.trainWithTime(sessionId));
    }

    @Operation(
            operationId = "emergency_deduction_threeStationTwoSection_boBaoContentZhengLi",
            summary = "播报内容整理"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/boBaoContentZhengLi")
    public Result<ThreeStationTwoSectionBoBaoContentZhengLiRespVO> boBaoContentZhengLi(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) ThreeStationTwoSectionBoBaoContentZhengLiReqDTO req) {
        return Result.ok(sceneService.boBaoContentZhengLi(sessionId, req));
    }

    @Operation(
            operationId = "emergency_deduction_threeStationTwoSection_zhengLiArriveTerminalStationBoBaoContent",
            summary = "整理到达终点站播报内容"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/zhengLiArriveTerminalStationBoBaoContent")
    public Result<ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentRespVO> zhengLiArriveTerminalStationBoBaoContent(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentReqDTO req) {
        return Result.ok(sceneService.zhengLiArriveTerminalStationBoBaoContent(sessionId, req));
    }

    @Operation(
            operationId = "emergency_deduction_threeStationTwoSection_trainReturnBack",
            summary = "列车折返"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/trainReturnBack")
    public Result<ThreeStationTwoSectionTrainReturnBackRespVO> trainReturnBack(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) ThreeStationTwoSectionTrainReturnBackReqDTO req) {
        return Result.ok(sceneService.trainReturnBack(sessionId, req));
    }

    @Operation(
            operationId = "emergency_deduction_threeStationTwoSection_zhengLiReturnBackBoBaoContent",
            summary = "整理折返播报内容"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/zhengLiReturnBackBoBaoContent")
    public Result<ThreeStationTwoSectionZhengLiReturnBackBoBaoContentRespVO> zhengLiReturnBackBoBaoContent(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) ThreeStationTwoSectionZhengLiReturnBackBoBaoContentReqDTO req) {
        return Result.ok(sceneService.zhengLiReturnBackBoBaoContent(sessionId, req));
    }

    @Operation(
            operationId = "emergency_deduction_threeStationTwoSection_trainForcedStop",
            summary = "列车迫停"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/trainForcedStop")
    public Result<ThreeStationTwoSectionTrainForcedStopRespVO> trainForcedStop(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId) {
        return Result.ok(sceneService.trainForcedStop(sessionId));
    }

    @Operation(
            operationId = "emergency_deduction_threeStationTwoSection_trainRun",
            summary = "列车行驶"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/trainRun")
    public Result<ThreeStationTwoSectionTrainRunRespVO> trainRun(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId) {
        return Result.ok(sceneService.trainRun(sessionId));
    }

    @PostMapping("/sessions")
    public Result<String> startSession(
            @RequestBody(required = false) Map<String, Object> startParams) {
        ThreeStationTwoSectionSceneStartDTO dto = ThreeStationTwoSectionSceneStartDTO.fromMap(startParams);
        return Result.ok(sessionManager.startSession(moduleRuntime, "threeStationTwoSection", dto.getInitialOverrides(), dto.getSeed(), dto.getStartPaused()));
    }

    @GetMapping("/sessions/{sessionId}/snapshot")
    public Result<WorldSnapshot> getSnapshot(@PathVariable String sessionId) {
        return Result.ok(sessionManager.getSnapshot(sessionId));
    }
}
