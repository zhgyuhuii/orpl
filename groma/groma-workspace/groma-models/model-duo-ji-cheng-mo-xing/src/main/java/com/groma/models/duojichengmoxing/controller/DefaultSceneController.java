package com.groma.models.duojichengmoxing.controller;

import com.groma.base.common.Result;
import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.WorldSnapshot;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.duojichengmoxing.model.dto.DefaultSceneStartDTO;
import com.groma.models.duojichengmoxing.service.IDefaultSceneOrchestratorService;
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
 * 场景 REST 控制器：默认场景（Controller 仅负责协议接入与出入参暴露，业务逻辑委派 IDefaultSceneOrchestratorService）
 */
@Tag(
        name = "[模型:多继承模型] 默认场景",
        description = "方圆场景标准业务与推演接口 [modelCode=duo-ji-cheng-mo-xing, sceneCode=defaultScene]"
)
@RestController
@RequestMapping("/api/v1/models/duo-ji-cheng-mo-xing/scenes/defaultScene")
@GromaMeta(
        id = "sqTfrurkO6ytbo0Mia9",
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
