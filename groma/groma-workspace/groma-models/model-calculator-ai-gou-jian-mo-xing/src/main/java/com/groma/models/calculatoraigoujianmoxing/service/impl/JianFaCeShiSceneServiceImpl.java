package com.groma.models.calculatoraigoujianmoxing.service.impl;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorJianFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.JianFaCeShiJianFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.JianFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.vo.JianFaCeShiJianFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.service.ICalculatorService;
import com.groma.models.calculatoraigoujianmoxing.service.IJianFaCeShiSceneService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 场景「减法测试」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class JianFaCeShiSceneServiceImpl implements IJianFaCeShiSceneService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    private final ICalculatorService calculatorService;

    public JianFaCeShiSceneServiceImpl(GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager, ICalculatorService calculatorService) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
        this.calculatorService = calculatorService;
    }

    @Override
    public JianFaCeShiJianFaRespVO jianFa(String sessionId, JianFaCeShiJianFaReqDTO req) {
        JianFaCeShiJianFaReqDTO safeReq = req != null ? req : new JianFaCeShiJianFaReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "jianFaCeShi", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            JianFaCeShiEntity sceneHost = (JianFaCeShiEntity) ctx.namedInstance("scene:5406f05de0d145c4b3fb07f5c2ebd623");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("465098b6fa7c428ba42b6e52056c0c50"));
            CalculatorEntity targetHost = __rawHost instanceof CalculatorEntity __typed ? __typed : (CalculatorEntity) ctx.spawn(new CalculatorEntity(ctx.nextInstanceId("host")));
            JianFaCeShiJianFaRespVO vo = new JianFaCeShiJianFaRespVO();
            CalculatorJianFaOutBO resultBo = this.calculatorService.jianFa(ctx, targetHost, safeReq.getShuA(), safeReq.getShuB(), 0.0D);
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
