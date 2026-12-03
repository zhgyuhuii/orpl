package com.groma.models.emergencydeduction.service;

import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentReqDTO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainForcedStopRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainRunRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentRespVO;
import java.lang.String;

/**
 * 场景「三站两区间积水与列车运行」业务编排服务接口
 */
public interface IThreeStationTwoSectionWaterloggingYuTrainRunningSceneService {
    ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineRespVO trainJinRuLine(
            String sessionId);

    ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiRespVO boBaoContentZhengLi(
            String sessionId,
            ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiReqDTO req);

    ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentRespVO zhengLiArriveTerminalStationBoBaoContent(
            String sessionId,
            ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentReqDTO req);

    ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackRespVO trainReturnBack(
            String sessionId,
            ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackReqDTO req);

    ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentRespVO zhengLiReturnBackBoBaoContent(
            String sessionId,
            ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentReqDTO req);

    ThreeStationTwoSectionWaterloggingYuTrainRunningTrainForcedStopRespVO trainForcedStop(
            String sessionId);

    ThreeStationTwoSectionWaterloggingYuTrainRunningTrainRunRespVO trainRun(String sessionId);
}
