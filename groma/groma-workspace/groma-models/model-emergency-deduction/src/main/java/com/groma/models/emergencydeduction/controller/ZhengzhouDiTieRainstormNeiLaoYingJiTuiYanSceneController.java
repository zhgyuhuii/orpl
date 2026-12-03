package com.groma.models.emergencydeduction.controller;

import com.groma.base.common.Result;
import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.WorldSnapshot;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.emergencydeduction.model.dto.ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneStartDTO;
import com.groma.models.emergencydeduction.service.IZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneService;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.lang.Object;
import java.lang.String;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 场景 REST 控制器：郑州地铁暴雨内涝应急推演（Controller 仅负责协议接入与出入参暴露，业务逻辑委派 IZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneService）
 */
@Tag(
        name = "[模型:应急决策推演-关联] 郑州地铁暴雨内涝应急推演",
        description = "方圆场景标准业务与推演接口 [modelCode=emergency-deduction, sceneCode=zhengzhouDiTieRainstormNeiLaoYingJiTuiYan]"
)
@RestController
@RequestMapping("/api/v1/models/emergency-deduction/scenes/zhengzhouDiTieRainstormNeiLaoYingJiTuiYan")
@GromaMeta(
        id = "8008e59963fe4686a45ecbd3a2258495",
        zhName = "郑州地铁暴雨内涝应急推演控制器",
        kind = "CONTROLLER"
)
public class ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneController {
    private final IZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneService sceneService;

    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    public ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneController(
            IZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneService sceneService,
            GromaModuleRuntime moduleRuntime, GromaSessionManager sessionManager) {
        this.sceneService = sceneService;
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
    }

    @PostMapping("/sessions")
    public Result<String> startSession(
            @RequestBody(required = false) Map<String, Object> startParams) {
        ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneStartDTO dto = ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneStartDTO.fromMap(startParams);
        return Result.ok(sessionManager.startSession(moduleRuntime, "zhengzhouDiTieRainstormNeiLaoYingJiTuiYan", dto.getInitialOverrides(), dto.getSeed(), dto.getStartPaused()));
    }

    @GetMapping("/sessions/{sessionId}/snapshot")
    public Result<WorldSnapshot> getSnapshot(@PathVariable String sessionId) {
        return Result.ok(sessionManager.getSnapshot(sessionId));
    }
}
