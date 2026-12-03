package com.groma.models.fanghuaxiangdingscene.controller;

import com.groma.base.common.Result;
import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.WorldSnapshot;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GenerateBingDuiBiCandidatePlan3ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GenerateChuPing2ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GenerateJueXinBaoGao4ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GenerateTwoSection2ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GeoRoute1ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1QueRenPingJia3ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1SceneStartDTO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1FaBuZuoYe0RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GenerateBingDuiBiCandidatePlan3RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GenerateChuPing2RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GenerateJueXinBaoGao4RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GenerateTwoSection2RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GeoRoute1RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1Procedure12RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1Procedure13RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1Procedure14RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1Procedure1RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1QueRenPingJia3RespVO;
import com.groma.models.fanghuaxiangdingscene.service.IScene1SceneService;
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
 * 场景 REST 控制器：场景1（Controller 仅负责协议接入与出入参暴露，业务逻辑委派 IScene1SceneService）
 */
@Tag(
        name = "[模型:防化想定场景] 场景1",
        description = "方圆场景标准业务与推演接口 [modelCode=fang-hua-xiang-ding-scene, sceneCode=scene1]"
)
@RestController
@RequestMapping("/api/v1/models/fang-hua-xiang-ding-scene/scenes/scene1")
@GromaMeta(
        id = "f7b78c9d420c4e6e8bd6d9341cce68d6",
        zhName = "场景1控制器",
        kind = "CONTROLLER"
)
public class Scene1SceneController {
    private final IScene1SceneService sceneService;

    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    public Scene1SceneController(IScene1SceneService sceneService, GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager) {
        this.sceneService = sceneService;
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
    }

    @Operation(
            operationId = "fang_hua_xiang_ding_scene_scene1_generateJueXinBaoGao4",
            summary = "4-生成决心报告"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/generateJueXinBaoGao4")
    public Result<Scene1GenerateJueXinBaoGao4RespVO> generateJueXinBaoGao4(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) Scene1GenerateJueXinBaoGao4ReqDTO req) {
        return Result.ok(sceneService.generateJueXinBaoGao4(sessionId, req));
    }

    @Operation(
            operationId = "fang_hua_xiang_ding_scene_scene1_generateTwoSection2",
            summary = "2-生成情况判断"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/generateTwoSection2")
    public Result<Scene1GenerateTwoSection2RespVO> generateTwoSection2(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) Scene1GenerateTwoSection2ReqDTO req) {
        return Result.ok(sceneService.generateTwoSection2(sessionId, req));
    }

    @Operation(
            operationId = "fang_hua_xiang_ding_scene_scene1_generateChuPing2",
            summary = "2-生成初评"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/generateChuPing2")
    public Result<Scene1GenerateChuPing2RespVO> generateChuPing2(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) Scene1GenerateChuPing2ReqDTO req) {
        return Result.ok(sceneService.generateChuPing2(sessionId, req));
    }

    @Operation(
            operationId = "fang_hua_xiang_ding_scene_scene1_generateBingDuiBiCandidatePlan3",
            summary = "3-生成并对比候选方案"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/generateBingDuiBiCandidatePlan3")
    public Result<Scene1GenerateBingDuiBiCandidatePlan3RespVO> generateBingDuiBiCandidatePlan3(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) Scene1GenerateBingDuiBiCandidatePlan3ReqDTO req) {
        return Result.ok(sceneService.generateBingDuiBiCandidatePlan3(sessionId, req));
    }

    @Operation(
            operationId = "fang_hua_xiang_ding_scene_scene1_procedure1",
            summary = "过程1"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/procedure1")
    public Result<Scene1Procedure1RespVO> procedure1(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId) {
        return Result.ok(sceneService.procedure1(sessionId));
    }

    @Operation(
            operationId = "fang_hua_xiang_ding_scene_scene1_faBuZuoYe0",
            summary = "0-发布作业"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/faBuZuoYe0")
    public Result<Scene1FaBuZuoYe0RespVO> faBuZuoYe0(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId) {
        return Result.ok(sceneService.faBuZuoYe0(sessionId));
    }

    @Operation(
            operationId = "fang_hua_xiang_ding_scene_scene1_procedure12",
            summary = "过程1"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/procedure12")
    public Result<Scene1Procedure12RespVO> procedure12(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId) {
        return Result.ok(sceneService.procedure12(sessionId));
    }

    @Operation(
            operationId = "fang_hua_xiang_ding_scene_scene1_geoRoute1",
            summary = "1-受理任务"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/geoRoute1")
    public Result<Scene1GeoRoute1RespVO> geoRoute1(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) Scene1GeoRoute1ReqDTO req) {
        return Result.ok(sceneService.geoRoute1(sessionId, req));
    }

    @Operation(
            operationId = "fang_hua_xiang_ding_scene_scene1_queRenPingJia3",
            summary = "3-确认评价"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/queRenPingJia3")
    public Result<Scene1QueRenPingJia3RespVO> queRenPingJia3(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) Scene1QueRenPingJia3ReqDTO req) {
        return Result.ok(sceneService.queRenPingJia3(sessionId, req));
    }

    @Operation(
            operationId = "fang_hua_xiang_ding_scene_scene1_procedure13",
            summary = "过程1"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/procedure13")
    public Result<Scene1Procedure13RespVO> procedure13(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId) {
        return Result.ok(sceneService.procedure13(sessionId));
    }

    @Operation(
            operationId = "fang_hua_xiang_ding_scene_scene1_procedure14",
            summary = "过程1"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/procedure14")
    public Result<Scene1Procedure14RespVO> procedure14(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId) {
        return Result.ok(sceneService.procedure14(sessionId));
    }

    @PostMapping("/sessions")
    public Result<String> startSession(
            @RequestBody(required = false) Map<String, Object> startParams) {
        Scene1SceneStartDTO dto = Scene1SceneStartDTO.fromMap(startParams);
        return Result.ok(sessionManager.startSession(moduleRuntime, "scene1", dto.getInitialOverrides(), dto.getSeed(), dto.getStartPaused()));
    }

    @GetMapping("/sessions/{sessionId}/snapshot")
    public Result<WorldSnapshot> getSnapshot(@PathVariable String sessionId) {
        return Result.ok(sessionManager.getSnapshot(sessionId));
    }
}
