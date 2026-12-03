package com.groma.models.emergencydeduction.service;

import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionBoBaoContentZhengLiReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionTrainReturnBackReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentReqDTO;
import com.groma.models.emergencydeduction.model.dto.ThreeStationTwoSectionZhengLiReturnBackBoBaoContentReqDTO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionBoBaoContentZhengLiRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionTrainForcedStopRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionTrainReturnBackRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionTrainRunRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionTrainWithTimeRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentRespVO;
import com.groma.models.emergencydeduction.model.vo.ThreeStationTwoSectionZhengLiReturnBackBoBaoContentRespVO;
import java.lang.String;

/**
 * 场景「三站两区间积水与列车运行」业务编排服务接口
 */
public interface IThreeStationTwoSectionSceneService {
    ThreeStationTwoSectionTrainWithTimeRespVO trainWithTime(String sessionId);

    ThreeStationTwoSectionBoBaoContentZhengLiRespVO boBaoContentZhengLi(String sessionId,
            ThreeStationTwoSectionBoBaoContentZhengLiReqDTO req);

    ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentRespVO zhengLiArriveTerminalStationBoBaoContent(
            String sessionId,
            ThreeStationTwoSectionZhengLiArriveTerminalStationBoBaoContentReqDTO req);

    ThreeStationTwoSectionTrainReturnBackRespVO trainReturnBack(String sessionId,
            ThreeStationTwoSectionTrainReturnBackReqDTO req);

    ThreeStationTwoSectionZhengLiReturnBackBoBaoContentRespVO zhengLiReturnBackBoBaoContent(
            String sessionId, ThreeStationTwoSectionZhengLiReturnBackBoBaoContentReqDTO req);

    ThreeStationTwoSectionTrainForcedStopRespVO trainForcedStop(String sessionId);

    ThreeStationTwoSectionTrainRunRespVO trainRun(String sessionId);
}
