package com.groma.models.computeqiaigoujianmoxing.service.impl;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiChengFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.dto.ChengFaCeShiChengFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ChengFaCeShiEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeEntity;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ChengFaCeShiChengFaRespVO;
import com.groma.models.computeqiaigoujianmoxing.service.IChengFaCeShiSceneService;
import com.groma.models.computeqiaigoujianmoxing.service.IComputeService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 场景「乘法测试」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class ChengFaCeShiSceneServiceImpl implements IChengFaCeShiSceneService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    private final IComputeService computeService;

    public ChengFaCeShiSceneServiceImpl(GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager, IComputeService computeService) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
        this.computeService = computeService;
    }

    @Override
    public ChengFaCeShiChengFaRespVO chengFa(String sessionId, ChengFaCeShiChengFaReqDTO req) {
        ChengFaCeShiChengFaReqDTO safeReq = req != null ? req : new ChengFaCeShiChengFaReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "chengFaCeShi", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ChengFaCeShiEntity sceneHost = (ChengFaCeShiEntity) ctx.namedInstance("scene:b9d1e90c419240e382f989f4b0ebed10");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("bb66d1254e944e34b6b0c66d685e43e5"));
            ComputeEntity targetHost = __rawHost instanceof ComputeEntity __typed ? __typed : (ComputeEntity) ctx.spawn(new ComputeEntity(ctx.nextInstanceId("host")));
            ChengFaCeShiChengFaRespVO vo = new ChengFaCeShiChengFaRespVO();
            ComputeQiChengFaOutBO resultBo = this.computeService.chengFa(ctx, targetHost, safeReq.getShuA(), safeReq.getShuB(), 0.0D);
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
