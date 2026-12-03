package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentReqDTO;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainForcedStopRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainRunRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentRespVO;
import com.groma.models.emergencydeduction.service.IThreeStationTwoSectionWaterloggingYuTrainRunningSceneService;
import com.groma.models.emergencydeduction.service.IThreeStationTwoSectionWaterloggingYuTrainRunningService;
import com.groma.models.emergencydeduction.utils.ModelConvertUtil;
import java.lang.Override;
import java.lang.String;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 场景「三站两区间积水与列车运行」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class ThreeStationTwoSectionWaterloggingYuTrainRunningSceneServiceImpl implements IThreeStationTwoSectionWaterloggingYuTrainRunningSceneService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    private final IThreeStationTwoSectionWaterloggingYuTrainRunningService threeStationTwoSectionWaterloggingYuTrainRunningService;

    public ThreeStationTwoSectionWaterloggingYuTrainRunningSceneServiceImpl(
            GromaModuleRuntime moduleRuntime, GromaSessionManager sessionManager,
            IThreeStationTwoSectionWaterloggingYuTrainRunningService threeStationTwoSectionWaterloggingYuTrainRunningService) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
        this.threeStationTwoSectionWaterloggingYuTrainRunningService = threeStationTwoSectionWaterloggingYuTrainRunningService;
    }

    @Override
    public ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineRespVO trainJinRuLine(
            String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSectionWaterloggingYuTrainRunning", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity sceneHost = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineRespVO vo = new ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineRespVO();
            ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineOutBO resultBo = this.threeStationTwoSectionWaterloggingYuTrainRunningService.trainJinRuLine(ctx, sceneHost, null);
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setLineWithTrain(ModelConvertUtil.toLineWithTrainVO(resultBo.getLineWithTrain()));
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiRespVO boBaoContentZhengLi(
            String sessionId,
            ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiReqDTO req) {
        ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiReqDTO safeReq = req != null ? req : new ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiReqDTO();
        if (safeReq.getTrainName() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 列车名称");
        }
        if (safeReq.getLineName() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 线路名称");
        }
        if (safeReq.getStationName() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 车站名称");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSectionWaterloggingYuTrainRunning", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity sceneHost = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiRespVO vo = new ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiRespVO();
            ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO resultBo = this.threeStationTwoSectionWaterloggingYuTrainRunningService.boBaoContentZhengLi(ctx, sceneHost, safeReq.getTrainName(), "", safeReq.getLineName(), safeReq.getStationName());
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setZhengWen(resultBo.getZhengWen());
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentRespVO zhengLiArriveTerminalStationBoBaoContent(
            String sessionId,
            ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentReqDTO req) {
        ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentReqDTO safeReq = req != null ? req : new ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentReqDTO();
        if (safeReq.getTrainMing() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 列车名");
        }
        if (safeReq.getLineMing() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 线路名");
        }
        if (safeReq.getStationMing() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 车站名");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSectionWaterloggingYuTrainRunning", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity sceneHost = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentRespVO vo = new ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentRespVO();
            ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO resultBo = this.threeStationTwoSectionWaterloggingYuTrainRunningService.zhengLiArriveTerminalStationBoBaoContent(ctx, sceneHost, safeReq.getTrainMing(), safeReq.getLineMing(), "", safeReq.getStationMing());
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setContent(resultBo.getContent());
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackRespVO trainReturnBack(
            String sessionId,
            ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackReqDTO req) {
        ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackReqDTO safeReq = req != null ? req : new ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackReqDTO();
        if (safeReq.getCurrentRunningRelation() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 当前运行关联");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSectionWaterloggingYuTrainRunning", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity sceneHost = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            LineWithTrainEntity __in_currentRunningRelation = (safeReq.getCurrentRunningRelation() == null || safeReq.getCurrentRunningRelation().isBlank()) ? null : (ctx.findInstance(safeReq.getCurrentRunningRelation()) instanceof LineWithTrainEntity __found ? __found : (LineWithTrainEntity) ctx.spawn(new LineWithTrainEntity(safeReq.getCurrentRunningRelation())));
            ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackRespVO vo = new ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackRespVO();
            boolean ok = this.threeStationTwoSectionWaterloggingYuTrainRunningService.trainReturnBack(ctx, sceneHost, __in_currentRunningRelation);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentRespVO zhengLiReturnBackBoBaoContent(
            String sessionId,
            ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentReqDTO req) {
        ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentReqDTO safeReq = req != null ? req : new ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentReqDTO();
        if (safeReq.getTrainMing() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 列车名");
        }
        if (safeReq.getLineMing() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 线路名");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSectionWaterloggingYuTrainRunning", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity sceneHost = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentRespVO vo = new ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentRespVO();
            ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO resultBo = this.threeStationTwoSectionWaterloggingYuTrainRunningService.zhengLiReturnBackBoBaoContent(ctx, sceneHost, safeReq.getTrainMing(), safeReq.getLineMing(), "");
            vo.setSucceeded(resultBo.isSucceeded());
            vo.setContent(resultBo.getContent());
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public ThreeStationTwoSectionWaterloggingYuTrainRunningTrainForcedStopRespVO trainForcedStop(
            String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSectionWaterloggingYuTrainRunning", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity sceneHost = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            ThreeStationTwoSectionWaterloggingYuTrainRunningTrainForcedStopRespVO vo = new ThreeStationTwoSectionWaterloggingYuTrainRunningTrainForcedStopRespVO();
            boolean ok = this.threeStationTwoSectionWaterloggingYuTrainRunningService.trainForcedStop(ctx, sceneHost);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public ThreeStationTwoSectionWaterloggingYuTrainRunningTrainRunRespVO trainRun(
            String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSectionWaterloggingYuTrainRunning", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity sceneHost = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            ThreeStationTwoSectionWaterloggingYuTrainRunningTrainRunRespVO vo = new ThreeStationTwoSectionWaterloggingYuTrainRunningTrainRunRespVO();
            boolean ok = this.threeStationTwoSectionWaterloggingYuTrainRunningService.trainRun(ctx, sceneHost);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }
}
