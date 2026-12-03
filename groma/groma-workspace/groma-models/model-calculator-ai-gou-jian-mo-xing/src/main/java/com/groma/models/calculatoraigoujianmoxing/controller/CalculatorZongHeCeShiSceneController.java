package com.groma.models.calculatoraigoujianmoxing.controller;

import com.groma.base.common.Result;
import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.WorldSnapshot;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiSceneStartDTO;
import com.groma.models.calculatoraigoujianmoxing.repository.CalculatorZongHeCeShiSceneSnapshotRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.lang.Object;
import java.lang.String;
import java.lang.Void;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 场景 REST 控制器：计算器综合测试（统一挂载 /api/v1/models/calculator-ai-gou-jian-mo-xing/scenes/calculatorZongHeCeShi；无认证直接可达，后期由微服务网关按交接清单统一管控）
 */
@Tag(
        name = "[模型:计算器AI构建模型] 计算器综合测试",
        description = "方圆语言自动生成推演场景接口 [modelCode=calculator-ai-gou-jian-mo-xing, sceneCode=calculatorZongHeCeShi]"
)
@RestController
@RequestMapping("/api/v1/models/calculator-ai-gou-jian-mo-xing/scenes/calculatorZongHeCeShi")
@GromaMeta(
        id = "6ghDhaPWyvThzNYY1vI",
        zhName = "计算器综合测试控制器",
        kind = "CONTROLLER"
)
public class CalculatorZongHeCeShiSceneController {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    private final CalculatorZongHeCeShiSceneSnapshotRepository snapshotRepository = new CalculatorZongHeCeShiSceneSnapshotRepository();

    public CalculatorZongHeCeShiSceneController(GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_startSession",
            summary = "启动场景推演会话（startPaused=true 时创建为暂停态，仅响应逐步推进）"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/sessions")
    @RequestBody(
            required = false,
            description = "场景启动参数；支持 seed、startPaused 与初始实体覆盖键值",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CalculatorZongHeCeShiSceneStartDTO.class))
    )
    public Result<String> startSession(
            @org.springframework.web.bind.annotation.RequestBody(required = false) @Parameter(description = "场景启动参数；支持 seed、startPaused 与初始实体覆盖键值", required = false) Map<String, Object> startParams) {
        // 强类型启动参数收口（设计说明书 3.1 三件套）：线格式与既有 REST 契约完全一致
        CalculatorZongHeCeShiSceneStartDTO dto = CalculatorZongHeCeShiSceneStartDTO.fromMap(startParams);
        return Result.ok(sessionManager.startSession(moduleRuntime, "calculatorZongHeCeShi", dto.getInitialOverrides(), dto.getSeed(), dto.getStartPaused()));
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_listSessions",
            summary = "列出本场景在途会话摘要"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @GetMapping("/sessions")
    public Result<List<GromaSessionManager.SessionSummary>> listSessions() {
        return Result.ok(sessionManager.listSessions(moduleRuntime.modelCode()).stream().filter(s -> "calculatorZongHeCeShi".equals(s.sceneCode())).toList());
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_stepSession",
            summary = "精确推进 N 个仿真步进并停在步末，返回步进边界不可变快照"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/sessions/{sessionId}/step")
    public Result<WorldSnapshot> stepSession(
            @PathVariable @Parameter(description = "推演会话 ID", required = true, example = "session-001") String sessionId,
            @RequestParam(defaultValue = "1") @Parameter(description = "推进步数", required = false, example = "1") int steps) {
        return Result.ok(sessionManager.stepSession(sessionId, steps));
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_getSnapshot",
            summary = "获取步进边界一致性快照（实例、在途过程、近期事件）"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @GetMapping("/sessions/{sessionId}/snapshot")
    public Result<WorldSnapshot> getSnapshot(
            @PathVariable @Parameter(description = "推演会话 ID", required = true, example = "session-001") String sessionId) {
        var snapshot = sessionManager.getSnapshot(sessionId);
        snapshotRepository.save(sessionId, snapshot);
        return Result.ok(snapshot);
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_setSpeed",
            summary = "设置期望倍速（孪生过程运行期间由底座强制锁 1x）"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/sessions/{sessionId}/speed/{speed}")
    public Result<Void> setSpeed(
            @PathVariable @Parameter(description = "推演会话 ID", required = true, example = "session-001") String sessionId,
            @PathVariable @Parameter(description = "推演倍速；孪生过程运行期间由底座锁定为 1x", required = true, example = "1.0") double speed) {
        sessionManager.setSpeed(sessionId, speed);
        return Result.ok(null);
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_pause",
            summary = "暂停推演"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/sessions/{sessionId}/pause")
    public Result<Void> pause(
            @PathVariable @Parameter(description = "推演会话 ID", required = true, example = "session-001") String sessionId) {
        sessionManager.pause(sessionId);
        return Result.ok(null);
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_resume",
            summary = "恢复实时推进"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/sessions/{sessionId}/resume")
    public Result<Void> resume(
            @PathVariable @Parameter(description = "推演会话 ID", required = true, example = "session-001") String sessionId) {
        sessionManager.resume(sessionId);
        return Result.ok(null);
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_stopSession",
            summary = "结束并移除推演会话"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @DeleteMapping("/sessions/{sessionId}")
    public Result<Void> stopSession(
            @PathVariable @Parameter(description = "推演会话 ID", required = true, example = "session-001") String sessionId) {
        sessionManager.stopSession(sessionId);
        snapshotRepository.remove(sessionId);
        return Result.ok(null);
    }
}
