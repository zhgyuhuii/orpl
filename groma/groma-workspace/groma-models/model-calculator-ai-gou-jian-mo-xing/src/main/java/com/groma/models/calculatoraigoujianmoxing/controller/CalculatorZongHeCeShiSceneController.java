package com.groma.models.calculatoraigoujianmoxing.controller;

import com.groma.base.common.Result;
import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.WorldSnapshot;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiChengFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiChuFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiJiaFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiJianFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiSceneStartDTO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiChengFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiChuFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiJiaFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiJianFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.service.ICalculatorZongHeCeShiSceneService;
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
 * 场景 REST 控制器：计算器综合测试（Controller 仅负责协议接入与出入参暴露，业务逻辑委派 ICalculatorZongHeCeShiSceneService）
 */
@Tag(
        name = "[模型:计算器AI构建模型] 计算器综合测试",
        description = "方圆场景标准业务与推演接口 [modelCode=calculator-ai-gou-jian-mo-xing, sceneCode=calculatorZongHeCeShi]"
)
@RestController
@RequestMapping("/api/v1/models/calculator-ai-gou-jian-mo-xing/scenes/calculatorZongHeCeShi")
@GromaMeta(
        id = "6ghDhaPWyvThzNYY1vI",
        zhName = "计算器综合测试控制器",
        kind = "CONTROLLER"
)
public class CalculatorZongHeCeShiSceneController {
    private final ICalculatorZongHeCeShiSceneService sceneService;

    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    public CalculatorZongHeCeShiSceneController(ICalculatorZongHeCeShiSceneService sceneService,
            GromaModuleRuntime moduleRuntime, GromaSessionManager sessionManager) {
        this.sceneService = sceneService;
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_jiaFa",
            summary = "加法"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/jiaFa")
    public Result<CalculatorZongHeCeShiJiaFaRespVO> jiaFa(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) CalculatorZongHeCeShiJiaFaReqDTO req) {
        return Result.ok(sceneService.jiaFa(sessionId, req));
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_jiaFa_session",
            summary = "加法（会话沙盒内执行）"
    )
    @PostMapping("/sessions/{sessionId}/actions/jiaFa")
    public Result<CalculatorZongHeCeShiJiaFaRespVO> jiaFaInSession(@PathVariable String sessionId,
            @RequestBody(required = false) CalculatorZongHeCeShiJiaFaReqDTO req) {
        return Result.ok(sceneService.jiaFa(sessionId, req));
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_jianFa",
            summary = "减法"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/jianFa")
    public Result<CalculatorZongHeCeShiJianFaRespVO> jianFa(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) CalculatorZongHeCeShiJianFaReqDTO req) {
        return Result.ok(sceneService.jianFa(sessionId, req));
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_jianFa_session",
            summary = "减法（会话沙盒内执行）"
    )
    @PostMapping("/sessions/{sessionId}/actions/jianFa")
    public Result<CalculatorZongHeCeShiJianFaRespVO> jianFaInSession(@PathVariable String sessionId,
            @RequestBody(required = false) CalculatorZongHeCeShiJianFaReqDTO req) {
        return Result.ok(sceneService.jianFa(sessionId, req));
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_chengFa",
            summary = "乘法"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/chengFa")
    public Result<CalculatorZongHeCeShiChengFaRespVO> chengFa(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) CalculatorZongHeCeShiChengFaReqDTO req) {
        return Result.ok(sceneService.chengFa(sessionId, req));
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_chengFa_session",
            summary = "乘法（会话沙盒内执行）"
    )
    @PostMapping("/sessions/{sessionId}/actions/chengFa")
    public Result<CalculatorZongHeCeShiChengFaRespVO> chengFaInSession(
            @PathVariable String sessionId,
            @RequestBody(required = false) CalculatorZongHeCeShiChengFaReqDTO req) {
        return Result.ok(sceneService.chengFa(sessionId, req));
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_chuFa",
            summary = "除法"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/chuFa")
    public Result<CalculatorZongHeCeShiChuFaRespVO> chuFa(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) CalculatorZongHeCeShiChuFaReqDTO req) {
        return Result.ok(sceneService.chuFa(sessionId, req));
    }

    @Operation(
            operationId = "calculator_ai_gou_jian_mo_xing_calculatorZongHeCeShi_chuFa_session",
            summary = "除法（会话沙盒内执行）"
    )
    @PostMapping("/sessions/{sessionId}/actions/chuFa")
    public Result<CalculatorZongHeCeShiChuFaRespVO> chuFaInSession(@PathVariable String sessionId,
            @RequestBody(required = false) CalculatorZongHeCeShiChuFaReqDTO req) {
        return Result.ok(sceneService.chuFa(sessionId, req));
    }

    @PostMapping("/sessions")
    public Result<String> startSession(
            @RequestBody(required = false) Map<String, Object> startParams) {
        CalculatorZongHeCeShiSceneStartDTO dto = CalculatorZongHeCeShiSceneStartDTO.fromMap(startParams);
        return Result.ok(sessionManager.startSession(moduleRuntime, "calculatorZongHeCeShi", dto.getInitialOverrides(), dto.getSeed(), dto.getStartPaused()));
    }

    @GetMapping("/sessions/{sessionId}/snapshot")
    public Result<WorldSnapshot> getSnapshot(@PathVariable String sessionId) {
        return Result.ok(sessionManager.getSnapshot(sessionId));
    }
}
