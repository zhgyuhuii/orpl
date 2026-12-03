package com.groma.models.duojichengmoxing.service.impl;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.duojichengmoxing.service.IDefaultSceneOrchestratorService;
import org.springframework.stereotype.Service;

/**
 * 场景「默认场景」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class DefaultSceneOrchestratorServiceImpl implements IDefaultSceneOrchestratorService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    public DefaultSceneOrchestratorServiceImpl(GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
    }
}
