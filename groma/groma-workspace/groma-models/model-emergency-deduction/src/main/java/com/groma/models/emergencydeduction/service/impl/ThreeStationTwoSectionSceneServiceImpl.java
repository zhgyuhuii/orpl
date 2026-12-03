package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoTrainOutBO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionBoBaoContentZhengLiReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionTrainReturnBackReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionZhengLiReturnBackBoBaoContentReqDTO;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.ThreeStationTwoSectionEntity;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionBoBaoContentZhengLiRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionTrainForcedStopRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionTrainReturnBackRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionTrainRunRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionTrainWithTimeRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionZhengLiReturnBackBoBaoContentRespVO;
import com.groma.models.emergencydeduction.service.IThreeStationTwoSectionSceneService;
import com.groma.models.emergencydeduction.service.IThreeStationTwoSectionService;
import com.groma.models.emergencydeduction.utils.ModelConvertUtil;
import java.lang.Override;
import java.lang.String;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 场景「三站两区间积水与列车运行」业务编排服务实现：串联会话沙盒与各领域 Service 方法，对外输出 VO
 */
@Service
public class ThreeStationTwoSectionSceneServiceImpl implements IThreeStationTwoSectionSceneService {
    private final GromaModuleRuntime moduleRuntime;

    private final GromaSessionManager sessionManager;

    private final IThreeStationTwoSectionService threeStationTwoSectionService;

    public ThreeStationTwoSectionSceneServiceImpl(GromaModuleRuntime moduleRuntime,
            GromaSessionManager sessionManager,
            IThreeStationTwoSectionService threeStationTwoSectionService) {
        this.moduleRuntime = moduleRuntime;
        this.sessionManager = sessionManager;
        this.threeStationTwoSectionService = threeStationTwoSectionService;
    }

    @Override
    public ThreeStationTwoSectionTrainWithTimeRespVO trainWithTime(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSection", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionEntity sceneHost = (ThreeStationTwoSectionEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            ThreeStationTwoSectionTrainWithTimeRespVO vo = new ThreeStationTwoSectionTrainWithTimeRespVO();
            ThreeStationTwoTrainOutBO resultBo = this.threeStationTwoSectionService.trainWithTime(ctx, sceneHost, null);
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
    public ThreeStationTwoSectionBoBaoContentZhengLiRespVO boBaoContentZhengLi(String sessionId,
            ThreeStationTwoSectionBoBaoContentZhengLiReqDTO req) {
        ThreeStationTwoSectionBoBaoContentZhengLiReqDTO safeReq = req != null ? req : new ThreeStationTwoSectionBoBaoContentZhengLiReqDTO();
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
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSection", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionEntity sceneHost = (ThreeStationTwoSectionEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            ThreeStationTwoSectionBoBaoContentZhengLiRespVO vo = new ThreeStationTwoSectionBoBaoContentZhengLiRespVO();
            ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO resultBo = this.threeStationTwoSectionService.boBaoContentZhengLi(ctx, sceneHost, safeReq.getTrainName(), "", safeReq.getLineName(), safeReq.getStationName());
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
    public ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentRespVO zhengLiArriveTerminalStationBoBaoContent(
            String sessionId,
            ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentReqDTO req) {
        ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentReqDTO safeReq = req != null ? req : new ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentReqDTO();
        if (safeReq.getTrain() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 列车名");
        }
        if (safeReq.getLineWithStation() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 线路名");
        }
        if (safeReq.getStationEvacuation() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 车站名");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSection", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionEntity sceneHost = (ThreeStationTwoSectionEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentRespVO vo = new ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentRespVO();
            ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO resultBo = this.threeStationTwoSectionService.zhengLiArriveTerminalStationBoBaoContent(ctx, sceneHost, safeReq.getTrain(), safeReq.getLineWithStation(), "", safeReq.getStationEvacuation());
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
    public ThreeStationTwoSectionTrainReturnBackRespVO trainReturnBack(String sessionId,
            ThreeStationTwoSectionTrainReturnBackReqDTO req) {
        ThreeStationTwoSectionTrainReturnBackReqDTO safeReq = req != null ? req : new ThreeStationTwoSectionTrainReturnBackReqDTO();
        if (safeReq.getCurrentRunningRelation() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 当前运行关联");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSection", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionEntity sceneHost = (ThreeStationTwoSectionEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            LineWithTrainEntity __in_currentRunningRelation = (safeReq.getCurrentRunningRelation() == null || safeReq.getCurrentRunningRelation().isBlank()) ? null : (ctx.findInstance(safeReq.getCurrentRunningRelation()) instanceof LineWithTrainEntity __found ? __found : (LineWithTrainEntity) ctx.spawn(new LineWithTrainEntity(safeReq.getCurrentRunningRelation())));
            ThreeStationTwoSectionTrainReturnBackRespVO vo = new ThreeStationTwoSectionTrainReturnBackRespVO();
            boolean ok = this.threeStationTwoSectionService.trainReturnBack(ctx, sceneHost, __in_currentRunningRelation);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public ThreeStationTwoSectionZhengLiReturnBackBoBaoContentRespVO zhengLiReturnBackBoBaoContent(
            String sessionId, ThreeStationTwoSectionZhengLiReturnBackBoBaoContentReqDTO req) {
        ThreeStationTwoSectionZhengLiReturnBackBoBaoContentReqDTO safeReq = req != null ? req : new ThreeStationTwoSectionZhengLiReturnBackBoBaoContentReqDTO();
        if (safeReq.getTrain() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 列车名");
        }
        if (safeReq.getLineWithStation() == null) {
            throw new IllegalArgumentException("必填输入参数不能为空: 线路名");
        }
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSection", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionEntity sceneHost = (ThreeStationTwoSectionEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            ThreeStationTwoSectionZhengLiReturnBackBoBaoContentRespVO vo = new ThreeStationTwoSectionZhengLiReturnBackBoBaoContentRespVO();
            ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO resultBo = this.threeStationTwoSectionService.zhengLiReturnBackBoBaoContent(ctx, sceneHost, safeReq.getTrain(), safeReq.getLineWithStation(), "");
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
    public ThreeStationTwoSectionTrainForcedStopRespVO trainForcedStop(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSection", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionEntity sceneHost = (ThreeStationTwoSectionEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            ThreeStationTwoSectionTrainForcedStopRespVO vo = new ThreeStationTwoSectionTrainForcedStopRespVO();
            boolean ok = this.threeStationTwoSectionService.trainForcedStop(ctx, sceneHost);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }

    @Override
    public ThreeStationTwoSectionTrainRunRespVO trainRun(String sessionId) {
        boolean ephemeral = (sessionId == null || sessionId.isBlank());
        String sid = ephemeral ? sessionManager.startSession(moduleRuntime, "threeStationTwoSection", Map.of(), null, true) : sessionId;
        try {
            GromaWorldContext ctx = sessionManager.require(sid).session();
            ThreeStationTwoSectionEntity sceneHost = (ThreeStationTwoSectionEntity) ctx.namedInstance("scene:d1bcde361aa04509be8878d5de798984");
            ThreeStationTwoSectionTrainRunRespVO vo = new ThreeStationTwoSectionTrainRunRespVO();
            boolean ok = this.threeStationTwoSectionService.trainRun(ctx, sceneHost);
            vo.setSucceeded(ok);
            return vo;
        } finally {
            if (ephemeral) {
                sessionManager.stopSession(sid);
            }
        }
    }
}
