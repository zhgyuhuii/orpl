package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoTrainOutBO;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.ThreeStationTwoSectionEntity;
import java.lang.String;

/**
 * 三站两区间积水与列车运行 业务过程服务接口
 */
public interface IThreeStationTwoSectionService {
    /**
     * 过程「列车进入线路」
     */
    ThreeStationTwoTrainOutBO trainWithTime(GromaWorldContext ctx,
            ThreeStationTwoSectionEntity self, LineWithTrainEntity lineWithTrain);

    /**
     * 过程「播报内容整理」
     */
    ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO boBaoContentZhengLi(
            GromaWorldContext ctx, ThreeStationTwoSectionEntity self, String trainName,
            String zhengWen, String lineName, String stationName);

    /**
     * 过程「整理到达终点站播报内容」
     */
    ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO zhengLiArriveTerminalStationBoBaoContent(
            GromaWorldContext ctx, ThreeStationTwoSectionEntity self, String train,
            String lineWithStation, String content, String stationEvacuation);

    /**
     * 过程「列车折返」
     */
    boolean trainReturnBack(GromaWorldContext ctx, ThreeStationTwoSectionEntity self,
            LineWithTrainEntity currentRunningRelation);

    /**
     * 过程「整理折返播报内容」
     */
    ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO zhengLiReturnBackBoBaoContent(
            GromaWorldContext ctx, ThreeStationTwoSectionEntity self, String train,
            String lineWithStation, String content);

    /**
     * 过程「列车迫停」
     */
    boolean trainForcedStop(GromaWorldContext ctx, ThreeStationTwoSectionEntity self);

    /**
     * 过程「列车行驶」
     */
    boolean trainRun(GromaWorldContext ctx, ThreeStationTwoSectionEntity self);
}
