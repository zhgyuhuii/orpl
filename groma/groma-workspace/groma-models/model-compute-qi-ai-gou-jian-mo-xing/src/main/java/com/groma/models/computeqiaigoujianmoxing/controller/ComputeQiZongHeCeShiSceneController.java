package com.groma.models.computeqiaigoujianmoxing.controller;

import com.groma.base.common.Result;
import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.WorldSnapshot;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.computeqiaigoujianmoxing.model.dto.ComputeQiZongHeCeShiChengFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.dto.ComputeQiZongHeCeShiChuFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.dto.ComputeQiZongHeCeShiJianFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.dto.ComputeQiZongHeCeShiSceneStartDTO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ComputeQiZongHeCeShiChengFaRespVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ComputeQiZongHeCeShiChuFaRespVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ComputeQiZongHeCeShiJianFaRespVO;
import com.groma.models.computeqiaigoujianmoxing.service.IComputeQiZongHeCeShiSceneService;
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
 * 场景 REST 控制器：计算器综合测试（Controller 仅负责协议接入与出入参暴露，业务逻辑委派 IComputeQiZongHeCeShiSceneService）
 */
@Tag(
        name = "[模型:计算器AI构建模型] 计算器综合测试",
        description = "方圆场景标准业务与推演接口 [modelCode=compute-qi-ai-gou-jian-mo-xing, sceneCode=computeQiZongHeCeShi]"
)
@RestController
@RequestMapping("/api/v1/models/compute-qi-ai-gou-jian-mo-xing/scenes/computeQiZongHeCeShi")
@GromaMeta(
        id = "6ghDhaPWyvThzNYY1vI",
        zhName = "计算器综合测试控制器",
        kind = "CONTROLLER"
)
public class ComputeQiZongHeCeShiSceneController {
    private final IComputeQiZongHeCeShiSceneService sceneService;

    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    public ComputeQiZongHeCeShiSceneController(IComputeQiZongHeCeShiSceneService sceneService,
            GromaModuleRuntime moduleRuntime, GromaSessionManager sessionManager) {
        this.sceneService = sceneService;
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
    }

    @Operation(
            operationId = "compute_qi_ai_gou_jian_mo_xing_computeQiZongHeCeShi_jianFa",
            summary = "减法"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/jianFa")
    public Result<ComputeQiZongHeCeShiJianFaRespVO> jianFa(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) ComputeQiZongHeCeShiJianFaReqDTO req) {
        return Result.ok(sceneService.jianFa(sessionId, req));
    }

    @Operation(
            operationId = "compute_qi_ai_gou_jian_mo_xing_computeQiZongHeCeShi_chengFa",
            summary = "乘法"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/chengFa")
    public Result<ComputeQiZongHeCeShiChengFaRespVO> chengFa(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) ComputeQiZongHeCeShiChengFaReqDTO req) {
        return Result.ok(sceneService.chengFa(sessionId, req));
    }

    @Operation(
            operationId = "compute_qi_ai_gou_jian_mo_xing_computeQiZongHeCeShi_chuFa",
            summary = "除法"
    )
    @ApiResponse(
            responseCode = "200",
            description = "调用成功，返回统一 Result 载荷"
    )
    @PostMapping("/chuFa")
    public Result<ComputeQiZongHeCeShiChuFaRespVO> chuFa(
            @RequestParam(name = "sessionId", required = false) @Parameter(description = "可选推演会话 ID；不传则按无状态业务接口直接执行", required = false) String sessionId,
            @RequestBody(required = false) ComputeQiZongHeCeShiChuFaReqDTO req) {
        return Result.ok(sceneService.chuFa(sessionId, req));
    }

    @PostMapping("/sessions")
    public Result<String> startSession(
            @RequestBody(required = false) Map<String, Object> startParams) {
        ComputeQiZongHeCeShiSceneStartDTO dto = ComputeQiZongHeCeShiSceneStartDTO.fromMap(startParams);
        return Result.ok(sessionManager.startSession(moduleRuntime, "computeQiZongHeCeShi", dto.getInitialOverrides(), dto.getSeed(), dto.getStartPaused()));
    }

    @GetMapping("/sessions/{sessionId}/snapshot")
    public Result<WorldSnapshot> getSnapshot(@PathVariable String sessionId) {
        return Result.ok(sessionManager.getSnapshot(sessionId));
    }
}
