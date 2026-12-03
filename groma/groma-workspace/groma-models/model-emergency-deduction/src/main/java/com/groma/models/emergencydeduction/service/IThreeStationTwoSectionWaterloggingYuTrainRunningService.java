package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import java.lang.String;

/**
 * 三站两区间积水与列车运行 业务过程服务接口
 */
public interface IThreeStationTwoSectionWaterloggingYuTrainRunningService {
    /**
     * 过程「列车进入线路」
     */
    ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineOutBO trainJinRuLine(
            GromaWorldContext ctx, ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            LineWithTrainEntity lineWithTrain);

    /**
     * 过程「播报内容整理」
     */
    ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO boBaoContentZhengLi(
            GromaWorldContext ctx, ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            String trainName, String zhengWen, String lineName, String stationName);

    /**
     * 过程「整理到达终点站播报内容」
     */
    ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO zhengLiArriveTerminalStationBoBaoContent(
            GromaWorldContext ctx, ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            String trainMing, String lineMing, String content, String stationMing);

    /**
     * 过程「列车折返」
     */
    boolean trainReturnBack(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            LineWithTrainEntity currentRunningRelation);

    /**
     * 过程「整理折返播报内容」
     */
    ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO zhengLiReturnBackBoBaoContent(
            GromaWorldContext ctx, ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            String trainMing, String lineMing, String content);

    /**
     * 过程「列车迫停」
     */
    boolean trainForcedStop(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self);

    /**
     * 过程「列车行驶」
     */
    boolean trainRun(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self);
}
