package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.emergencydeduction.service.IZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneService;
import org.springframework.stereotype.Service;

/**
 * 场景「郑州地铁暴雨内涝应急推演」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneServiceImpl implements IZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    public ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneServiceImpl(
            GromaModuleRuntime moduleRuntime, GromaSessionManager sessionManager) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
    }
}
