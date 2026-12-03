package com.groma.models.computeqiaigoujianmoxing.service.impl;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiChuFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.dto.ChuFaCeShiChuFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ChuFaCeShiEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeEntity;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ChuFaCeShiChuFaRespVO;
import com.groma.models.computeqiaigoujianmoxing.service.IChuFaCeShiSceneService;
import com.groma.models.computeqiaigoujianmoxing.service.IComputeService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 场景「除法测试」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class ChuFaCeShiSceneServiceImpl implements IChuFaCeShiSceneService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    private final IComputeService computeService;

    public ChuFaCeShiSceneServiceImpl(GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager, IComputeService computeService) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
        this.computeService = computeService;
    }

    @Override
    public ChuFaCeShiChuFaRespVO chuFa(String sessionId, ChuFaCeShiChuFaReqDTO req) {
        ChuFaCeShiChuFaReqDTO safeReq = req != null ? req : new ChuFaCeShiChuFaReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "chuFaCeShi", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ChuFaCeShiEntity sceneHost = (ChuFaCeShiEntity) ctx.namedInstance("scene:9e8f6d62f88d4b3ab496b078913e7d78");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("663eb0d98390474392d5f16aed6b4095"));
            ComputeEntity targetHost = __rawHost instanceof ComputeEntity __typed ? __typed : (ComputeEntity) ctx.spawn(new ComputeEntity(ctx.nextInstanceId("host")));
            ChuFaCeShiChuFaRespVO vo = new ChuFaCeShiChuFaRespVO();
            ComputeQiChuFaOutBO resultBo = this.computeService.chuFa(ctx, targetHost, safeReq.getShuA(), safeReq.getShuB(), 0.0D);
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
