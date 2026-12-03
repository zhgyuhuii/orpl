package com.groma.models.calculatoraigoujianmoxing.controller;

import com.groma.base.common.Result;
import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.WorldSnapshot;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.calculatoraigoujianmoxing.model.dto.ChengFaCeShiChengFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.ChengFaCeShiSceneStartDTO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.ChengFaCeShiChengFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.service.IChengFaCeShiSceneService;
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
 * 场景 REST 控制器：乘法测试（Controller 仅负责协议接入与出入参暴露，业务逻辑委派 IChengFaCeShiSceneService）
 */
@Tag(
        name = "[模型:计算器AI构建模型] 乘法测试",
        description = "方圆场景标准业务与推演接口 [modelCode=calculator-ai-gou-jian-mo-xing, sceneCode=chengFaCeShi]"
)
@RestController
@RequestMapping("/api/v1/models/calculator-ai-gou-jian-mo-xing/scenes/chengFaCeShi")
@GromaMeta(
        id = "b9d1e90c419240e382f989f4b0ebed10",
        zhName = "乘法测试控制器",
        kind = "CONTROLLER"
)
public class ChengFaCeShiSceneController {
    private final IChengFaCeShiSceneService sceneService;

    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    public ChengFaCeShiSceneController(IChengFaCeShiSceneService sceneService,
            GromaModuleRuntime moduleRuntime, GromaSessionManager sessionManager) {
        this.sceneService = sceneService;
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_chengFaCeShi_chengFa",
            summary = "乘法"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/chengFa")
    public Result<ChengFaCeShiChengFaRespVO> chengFa(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) ChengFaCeShiChengFaReqDTO req) {
        return Result.ok(sceneService.chengFa(sessionId, req));
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_chengFaCeShi_chengFa_session",
            summary = "乘法（会话沙盒内执行）"
    )
    @PostMapping("/sessions/{sessionId}/actions/chengFa")
    public Result<ChengFaCeShiChengFaRespVO> chengFaInSession(@PathVariable String sessionId,
            @RequestBody(required = false) ChengFaCeShiChengFaReqDTO req) {
        return Result.ok(sceneService.chengFa(sessionId, req));
    }

    @PostMapping("/sessions")
    public Result<String> startSession(
            @RequestBody(required = false) Map<String, Object> startParams) {
        ChengFaCeShiSceneStartDTO dto = ChengFaCeShiSceneStartDTO.fromMap(startParams);
        return Result.ok(sessionManager.startSession(moduleRuntime, "chengFaCeShi", dto.getInitialOverrides(), dto.getSeed(), dto.getStartPaused()));
    }

    @GetMapping("/sessions/{sessionId}/snapshot")
    public Result<WorldSnapshot> getSnapshot(@PathVariable String sessionId) {
        return Result.ok(sessionManager.getSnapshot(sessionId));
    }
}
