package com.groma.models.computeqiaigoujianmoxing.service.impl;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiChengFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiChuFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiJianFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.dto.ComputeQiZongHeCeShiChengFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.dto.ComputeQiZongHeCeShiChuFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.dto.ComputeQiZongHeCeShiJianFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeEntity;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeQiZongHeCeShiEntity;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ComputeQiZongHeCeShiChengFaRespVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ComputeQiZongHeCeShiChuFaRespVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ComputeQiZongHeCeShiJianFaRespVO;
import com.groma.models.computeqiaigoujianmoxing.service.IComputeQiZongHeCeShiSceneService;
import com.groma.models.computeqiaigoujianmoxing.service.IComputeService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 场景「计算器综合测试」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class ComputeQiZongHeCeShiSceneServiceImpl implements IComputeQiZongHeCeShiSceneService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    private final IComputeService computeService;

    public ComputeQiZongHeCeShiSceneServiceImpl(GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager, IComputeService computeService) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
        this.computeService = computeService;
    }

    @Override
    public ComputeQiZongHeCeShiJianFaRespVO jianFa(String sessionId,
            ComputeQiZongHeCeShiJianFaReqDTO req) {
        ComputeQiZongHeCeShiJianFaReqDTO safeReq = req != null ? req : new ComputeQiZongHeCeShiJianFaReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "computeQiZongHeCeShi", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ComputeQiZongHeCeShiEntity sceneHost = (ComputeQiZongHeCeShiEntity) ctx.namedInstance("scene:6ghDhaPWyvThzNYY1vI");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("6f74a0a9e0ce4d50995a54d74d8e943a"));
            ComputeEntity targetHost = __rawHost instanceof ComputeEntity __typed ? __typed : (ComputeEntity) ctx.spawn(new ComputeEntity(ctx.nextInstanceId("host")));
            ComputeQiZongHeCeShiJianFaRespVO vo = new ComputeQiZongHeCeShiJianFaRespVO();
            ComputeQiJianFaOutBO resultBo = this.computeService.jianFa(ctx, targetHost, safeReq.getShuA(), safeReq.getShuB(), 0.0D);
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setResult(resultBo.getResult());
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public ComputeQiZongHeCeShiChengFaRespVO chengFa(String sessionId,
            ComputeQiZongHeCeShiChengFaReqDTO req) {
        ComputeQiZongHeCeShiChengFaReqDTO safeReq = req != null ? req : new ComputeQiZongHeCeShiChengFaReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "computeQiZongHeCeShi", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ComputeQiZongHeCeShiEntity sceneHost = (ComputeQiZongHeCeShiEntity) ctx.namedInstance("scene:6ghDhaPWyvThzNYY1vI");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("6f74a0a9e0ce4d50995a54d74d8e943a"));
            ComputeEntity targetHost = __rawHost instanceof ComputeEntity __typed ? __typed : (ComputeEntity) ctx.spawn(new ComputeEntity(ctx.nextInstanceId("host")));
            ComputeQiZongHeCeShiChengFaRespVO vo = new ComputeQiZongHeCeShiChengFaRespVO();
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

    @Override
    public ComputeQiZongHeCeShiChuFaRespVO chuFa(String sessionId,
            ComputeQiZongHeCeShiChuFaReqDTO req) {
        ComputeQiZongHeCeShiChuFaReqDTO safeReq = req != null ? req : new ComputeQiZongHeCeShiChuFaReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "computeQiZongHeCeShi", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ComputeQiZongHeCeShiEntity sceneHost = (ComputeQiZongHeCeShiEntity) ctx.namedInstance("scene:6ghDhaPWyvThzNYY1vI");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("6f74a0a9e0ce4d50995a54d74d8e943a"));
            ComputeEntity targetHost = __rawHost instanceof ComputeEntity __typed ? __typed : (ComputeEntity) ctx.spawn(new ComputeEntity(ctx.nextInstanceId("host")));
            ComputeQiZongHeCeShiChuFaRespVO vo = new ComputeQiZongHeCeShiChuFaRespVO();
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
