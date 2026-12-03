package com.groma.models.fanghuaxiangdingscene.service.impl;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.fanghuaxiangdingscene.model.bo.Scene10FaBuZuoYeOutBO;
import com.groma.models.fanghuaxiangdingscene.model.bo.Scene12GenerateChuPingOutBO;
import com.groma.models.fanghuaxiangdingscene.model.bo.Scene12GenerateQingKuangJudgeOutBO;
import com.groma.models.fanghuaxiangdingscene.model.bo.Scene13GenerateBingDuiBiCandidatePlanOutBO;
import com.groma.models.fanghuaxiangdingscene.model.bo.Scene13QueRenPingJiaOutBO;
import com.groma.models.fanghuaxiangdingscene.model.bo.Scene14GenerateJueXinBaoGaoOutBO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GenerateBingDuiBiCandidatePlan3ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GenerateChuPing2ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GenerateJueXinBaoGao4ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GenerateTwoSection2ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GeoRoute1ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1QueRenPingJia3ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.entity.Scene1Entity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1FaBuZuoYe0RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GenerateBingDuiBiCandidatePlan3RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GenerateChuPing2RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GenerateJueXinBaoGao4RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GenerateTwoSection2RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GeoRoute1RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1Procedure12RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1Procedure13RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1Procedure14RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1Procedure1RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1QueRenPingJia3RespVO;
import com.groma.models.fanghuaxiangdingscene.service.IScene1SceneService;
import com.groma.models.fanghuaxiangdingscene.service.IScene1Service;
import com.groma.models.fanghuaxiangdingscene.utils.ModelConvertUtil;
import java.lang.Override;
import java.lang.String;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 场景「场景1」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class Scene1SceneServiceImpl implements IScene1SceneService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    private final IScene1Service scene1Service;

    public Scene1SceneServiceImpl(GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager, IScene1Service scene1Service) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
        this.scene1Service = scene1Service;
    }

    @Override
    public Scene1GenerateJueXinBaoGao4RespVO generateJueXinBaoGao4(String sessionId,
            Scene1GenerateJueXinBaoGao4ReqDTO req) {
        Scene1GenerateJueXinBaoGao4ReqDTO safeReq = req != null ? req : new Scene1GenerateJueXinBaoGao4ReqDTO();
        if (safeReq.getZuoYe() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 作业");
        }
        if (safeReq.getXueShengBuChong() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 学生补充");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "scene1", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            Scene1Entity sceneHost = (Scene1Entity) ctx.namedInstance("scene:f7b78c9d420c4e6e8bd6d9341cce68d6");
            ZuoYeEntity __in_zuoYe = (safeReq.getZuoYe() == null || safeReq.getZuoYe().isBlank()) ? null : (ctx.findInstance(safeReq.getZuoYe()) instanceof ZuoYeEntity __found ? __found : (ZuoYeEntity) ctx.spawn(new ZuoYeEntity(safeReq.getZuoYe())));
            Scene1GenerateJueXinBaoGao4RespVO vo = new Scene1GenerateJueXinBaoGao4RespVO();
            Scene14GenerateJueXinBaoGaoOutBO resultBo = this.scene1Service.generateJueXinBaoGao4(ctx, sceneHost, __in_zuoYe, "", safeReq.getXueShengBuChong());
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setZuoYe(ModelConvertUtil.toZuoYeVO(resultBo.getZuoYe()));
            vo.setAnalyzeProcedure(resultBo.getAnalyzeProcedure());
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public Scene1GenerateTwoSection2RespVO generateTwoSection2(String sessionId,
            Scene1GenerateTwoSection2ReqDTO req) {
        Scene1GenerateTwoSection2ReqDTO safeReq = req != null ? req : new Scene1GenerateTwoSection2ReqDTO();
        if (safeReq.getZuoYe() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 作业");
        }
        if (safeReq.getXueShengBuChong() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 学生补充");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "scene1", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            Scene1Entity sceneHost = (Scene1Entity) ctx.namedInstance("scene:f7b78c9d420c4e6e8bd6d9341cce68d6");
            ZuoYeEntity __in_zuoYe = (safeReq.getZuoYe() == null || safeReq.getZuoYe().isBlank()) ? null : (ctx.findInstance(safeReq.getZuoYe()) instanceof ZuoYeEntity __found ? __found : (ZuoYeEntity) ctx.spawn(new ZuoYeEntity(safeReq.getZuoYe())));
            Scene1GenerateTwoSection2RespVO vo = new Scene1GenerateTwoSection2RespVO();
            Scene12GenerateQingKuangJudgeOutBO resultBo = this.scene1Service.generateTwoSection2(ctx, sceneHost, __in_zuoYe, safeReq.getXueShengBuChong(), "");
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setZuoYe(ModelConvertUtil.toZuoYeVO(resultBo.getZuoYe()));
            vo.setAnalyzeResult(resultBo.getAnalyzeResult());
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public Scene1GenerateChuPing2RespVO generateChuPing2(String sessionId,
            Scene1GenerateChuPing2ReqDTO req) {
        Scene1GenerateChuPing2ReqDTO safeReq = req != null ? req : new Scene1GenerateChuPing2ReqDTO();
        if (safeReq.getZuoYe() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 作业");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "scene1", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            Scene1Entity sceneHost = (Scene1Entity) ctx.namedInstance("scene:f7b78c9d420c4e6e8bd6d9341cce68d6");
            ZuoYeEntity __in_zuoYe = (safeReq.getZuoYe() == null || safeReq.getZuoYe().isBlank()) ? null : (ctx.findInstance(safeReq.getZuoYe()) instanceof ZuoYeEntity __found ? __found : (ZuoYeEntity) ctx.spawn(new ZuoYeEntity(safeReq.getZuoYe())));
            Scene1GenerateChuPing2RespVO vo = new Scene1GenerateChuPing2RespVO();
            Scene12GenerateChuPingOutBO resultBo = this.scene1Service.generateChuPing2(ctx, sceneHost, __in_zuoYe);
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setZuoYe(ModelConvertUtil.toZuoYeVO(resultBo.getZuoYe()));
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public Scene1GenerateBingDuiBiCandidatePlan3RespVO generateBingDuiBiCandidatePlan3(
            String sessionId, Scene1GenerateBingDuiBiCandidatePlan3ReqDTO req) {
        Scene1GenerateBingDuiBiCandidatePlan3ReqDTO safeReq = req != null ? req : new Scene1GenerateBingDuiBiCandidatePlan3ReqDTO();
        if (safeReq.getZuoYe() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 作业");
        }
        if (safeReq.getXueShengBuChong() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 学生补充");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "scene1", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            Scene1Entity sceneHost = (Scene1Entity) ctx.namedInstance("scene:f7b78c9d420c4e6e8bd6d9341cce68d6");
            ZuoYeEntity __in_zuoYe = (safeReq.getZuoYe() == null || safeReq.getZuoYe().isBlank()) ? null : (ctx.findInstance(safeReq.getZuoYe()) instanceof ZuoYeEntity __found ? __found : (ZuoYeEntity) ctx.spawn(new ZuoYeEntity(safeReq.getZuoYe())));
            Scene1GenerateBingDuiBiCandidatePlan3RespVO vo = new Scene1GenerateBingDuiBiCandidatePlan3RespVO();
            Scene13GenerateBingDuiBiCandidatePlanOutBO resultBo = this.scene1Service.generateBingDuiBiCandidatePlan3(ctx, sceneHost, __in_zuoYe, "", safeReq.getXueShengBuChong());
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setZuoYe(ModelConvertUtil.toZuoYeVO(resultBo.getZuoYe()));
            vo.setAnalyzeProcedure(resultBo.getAnalyzeProcedure());
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public Scene1Procedure1RespVO procedure1(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "scene1", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            Scene1Entity sceneHost = (Scene1Entity) ctx.namedInstance("scene:f7b78c9d420c4e6e8bd6d9341cce68d6");
            Scene1Procedure1RespVO vo = new Scene1Procedure1RespVO();
            boolean ok = this.scene1Service.procedure1(ctx, sceneHost);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public Scene1FaBuZuoYe0RespVO faBuZuoYe0(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "scene1", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            Scene1Entity sceneHost = (Scene1Entity) ctx.namedInstance("scene:f7b78c9d420c4e6e8bd6d9341cce68d6");
            Scene1FaBuZuoYe0RespVO vo = new Scene1FaBuZuoYe0RespVO();
            Scene10FaBuZuoYeOutBO resultBo = this.scene1Service.faBuZuoYe0(ctx, sceneHost, null);
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setZuoYeTask(ModelConvertUtil.toZuoYeTaskVO(resultBo.getZuoYeTask()));
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public Scene1Procedure12RespVO procedure12(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "scene1", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            Scene1Entity sceneHost = (Scene1Entity) ctx.namedInstance("scene:f7b78c9d420c4e6e8bd6d9341cce68d6");
            Scene1Procedure12RespVO vo = new Scene1Procedure12RespVO();
            boolean ok = this.scene1Service.procedure12(ctx, sceneHost);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public Scene1GeoRoute1RespVO geoRoute1(String sessionId, Scene1GeoRoute1ReqDTO req) {
        Scene1GeoRoute1ReqDTO safeReq = req != null ? req : new Scene1GeoRoute1ReqDTO();
        if (safeReq.getZuoYeTask() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 作业任务");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "scene1", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            Scene1Entity sceneHost = (Scene1Entity) ctx.namedInstance("scene:f7b78c9d420c4e6e8bd6d9341cce68d6");
            ZuoYeTaskEntity __in_zuoYeTask = (safeReq.getZuoYeTask() == null || safeReq.getZuoYeTask().isBlank()) ? null : (ctx.findInstance(safeReq.getZuoYeTask()) instanceof ZuoYeTaskEntity __found ? __found : (ZuoYeTaskEntity) ctx.spawn(new ZuoYeTaskEntity(safeReq.getZuoYeTask())));
            Scene1GeoRoute1RespVO vo = new Scene1GeoRoute1RespVO();
            boolean ok = this.scene1Service.geoRoute1(ctx, sceneHost, __in_zuoYeTask);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public Scene1QueRenPingJia3RespVO queRenPingJia3(String sessionId,
            Scene1QueRenPingJia3ReqDTO req) {
        Scene1QueRenPingJia3ReqDTO safeReq = req != null ? req : new Scene1QueRenPingJia3ReqDTO();
        if (safeReq.getZuoYe() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 作业");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "scene1", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            Scene1Entity sceneHost = (Scene1Entity) ctx.namedInstance("scene:f7b78c9d420c4e6e8bd6d9341cce68d6");
            ZuoYeEntity __in_zuoYe = (safeReq.getZuoYe() == null || safeReq.getZuoYe().isBlank()) ? null : (ctx.findInstance(safeReq.getZuoYe()) instanceof ZuoYeEntity __found ? __found : (ZuoYeEntity) ctx.spawn(new ZuoYeEntity(safeReq.getZuoYe())));
            Scene1QueRenPingJia3RespVO vo = new Scene1QueRenPingJia3RespVO();
            Scene13QueRenPingJiaOutBO resultBo = this.scene1Service.queRenPingJia3(ctx, sceneHost, __in_zuoYe);
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setZuoYe(ModelConvertUtil.toZuoYeVO(resultBo.getZuoYe()));
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public Scene1Procedure13RespVO procedure13(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "scene1", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            Scene1Entity sceneHost = (Scene1Entity) ctx.namedInstance("scene:f7b78c9d420c4e6e8bd6d9341cce68d6");
            Scene1Procedure13RespVO vo = new Scene1Procedure13RespVO();
            boolean ok = this.scene1Service.procedure13(ctx, sceneHost);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public Scene1Procedure14RespVO procedure14(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "scene1", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            Scene1Entity sceneHost = (Scene1Entity) ctx.namedInstance("scene:f7b78c9d420c4e6e8bd6d9341cce68d6");
            Scene1Procedure14RespVO vo = new Scene1Procedure14RespVO();
            boolean ok = this.scene1Service.procedure14(ctx, sceneHost);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }
}
