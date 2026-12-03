package com.groma.models.calculatoraigoujianmoxing.service.impl;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorJiaFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.JiaFaCeShiJiaFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.JiaFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.vo.JiaFaCeShiJiaFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.service.ICalculatorService;
import com.groma.models.calculatoraigoujianmoxing.service.IJiaFaCeShiSceneService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 场景「加法测试」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class JiaFaCeShiSceneServiceImpl implements IJiaFaCeShiSceneService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    private final ICalculatorService calculatorService;

    public JiaFaCeShiSceneServiceImpl(GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager, ICalculatorService calculatorService) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
        this.calculatorService = calculatorService;
    }

    @Override
    public JiaFaCeShiJiaFaRespVO jiaFa(String sessionId, JiaFaCeShiJiaFaReqDTO req) {
        JiaFaCeShiJiaFaReqDTO safeReq = req != null ? req : new JiaFaCeShiJiaFaReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "jiaFaCeShi", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            JiaFaCeShiEntity sceneHost = (JiaFaCeShiEntity) ctx.namedInstance("scene:cf53997833864da090fd4fb004ae4bb1");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("32a7dbcac6bf4f478423f89ec6ea22c1"));
            CalculatorEntity targetHost = __rawHost instanceof CalculatorEntity __typed ? __typed : (CalculatorEntity) ctx.spawn(new CalculatorEntity(ctx.nextInstanceId("host")));
            JiaFaCeShiJiaFaRespVO vo = new JiaFaCeShiJiaFaRespVO();
            CalculatorJiaFaOutBO resultBo = this.calculatorService.jiaFa(ctx, targetHost, safeReq.getShuA(), safeReq.getShuB(), 0.0D);
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setResult(resultBo.getResult());
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }
}
