package com.groma.models.calculatoraigoujianmoxing.service.impl;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorChengFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorChuFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorJiaFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorJianFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiChengFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiChuFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiJiaFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiJianFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorZongHeCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiChengFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiChuFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiJiaFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiJianFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.service.ICalculatorService;
import com.groma.models.calculatoraigoujianmoxing.service.ICalculatorZongHeCeShiSceneService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 场景「计算器综合测试」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class CalculatorZongHeCeShiSceneServiceImpl implements ICalculatorZongHeCeShiSceneService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    private final ICalculatorService calculatorService;

    public CalculatorZongHeCeShiSceneServiceImpl(GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager, ICalculatorService calculatorService) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
        this.calculatorService = calculatorService;
    }

    @Override
    public CalculatorZongHeCeShiJiaFaRespVO jiaFa(String sessionId,
            CalculatorZongHeCeShiJiaFaReqDTO req) {
        CalculatorZongHeCeShiJiaFaReqDTO safeReq = req != null ? req : new CalculatorZongHeCeShiJiaFaReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "calculatorZongHeCeShi", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            CalculatorZongHeCeShiEntity sceneHost = (CalculatorZongHeCeShiEntity) ctx.namedInstance("scene:6ghDhaPWyvThzNYY1vI");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("6f74a0a9e0ce4d50995a54d74d8e943a"));
            CalculatorEntity targetHost = __rawHost instanceof CalculatorEntity __typed ? __typed : (CalculatorEntity) ctx.spawn(new CalculatorEntity(ctx.nextInstanceId("host")));
            CalculatorZongHeCeShiJiaFaRespVO vo = new CalculatorZongHeCeShiJiaFaRespVO();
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

    @Override
    public CalculatorZongHeCeShiJianFaRespVO jianFa(String sessionId,
            CalculatorZongHeCeShiJianFaReqDTO req) {
        CalculatorZongHeCeShiJianFaReqDTO safeReq = req != null ? req : new CalculatorZongHeCeShiJianFaReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "calculatorZongHeCeShi", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            CalculatorZongHeCeShiEntity sceneHost = (CalculatorZongHeCeShiEntity) ctx.namedInstance("scene:6ghDhaPWyvThzNYY1vI");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("6f74a0a9e0ce4d50995a54d74d8e943a"));
            CalculatorEntity targetHost = __rawHost instanceof CalculatorEntity __typed ? __typed : (CalculatorEntity) ctx.spawn(new CalculatorEntity(ctx.nextInstanceId("host")));
            CalculatorZongHeCeShiJianFaRespVO vo = new CalculatorZongHeCeShiJianFaRespVO();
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

    @Override
    public CalculatorZongHeCeShiChengFaRespVO chengFa(String sessionId,
            CalculatorZongHeCeShiChengFaReqDTO req) {
        CalculatorZongHeCeShiChengFaReqDTO safeReq = req != null ? req : new CalculatorZongHeCeShiChengFaReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "calculatorZongHeCeShi", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            CalculatorZongHeCeShiEntity sceneHost = (CalculatorZongHeCeShiEntity) ctx.namedInstance("scene:6ghDhaPWyvThzNYY1vI");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("6f74a0a9e0ce4d50995a54d74d8e943a"));
            CalculatorEntity targetHost = __rawHost instanceof CalculatorEntity __typed ? __typed : (CalculatorEntity) ctx.spawn(new CalculatorEntity(ctx.nextInstanceId("host")));
            CalculatorZongHeCeShiChengFaRespVO vo = new CalculatorZongHeCeShiChengFaRespVO();
            CalculatorChengFaOutBO resultBo = this.calculatorService.chengFa(ctx, targetHost, safeReq.getShuA(), safeReq.getShuB(), 0.0D);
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
    public CalculatorZongHeCeShiChuFaRespVO chuFa(String sessionId,
            CalculatorZongHeCeShiChuFaReqDTO req) {
        CalculatorZongHeCeShiChuFaReqDTO safeReq = req != null ? req : new CalculatorZongHeCeShiChuFaReqDTO();
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "calculatorZongHeCeShi", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            CalculatorZongHeCeShiEntity sceneHost = (CalculatorZongHeCeShiEntity) ctx.namedInstance("scene:6ghDhaPWyvThzNYY1vI");
            BaseSimEntity __rawHost = GromaTriggerTable.resolveHost(ctx, sceneHost, List.of("6f74a0a9e0ce4d50995a54d74d8e943a"));
            CalculatorEntity targetHost = __rawHost instanceof CalculatorEntity __typed ? __typed : (CalculatorEntity) ctx.spawn(new CalculatorEntity(ctx.nextInstanceId("host")));
            CalculatorZongHeCeShiChuFaRespVO vo = new CalculatorZongHeCeShiChuFaRespVO();
            CalculatorChuFaOutBO resultBo = this.calculatorService.chuFa(ctx, targetHost, safeReq.getShuA(), safeReq.getShuB(), 0.0D);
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
