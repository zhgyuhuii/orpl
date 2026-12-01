package com.groma.models.emergencydeductionbe0c4252.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import java.lang.String;

/**
 * 三站两区间积水与列车运行 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IThreeStationTwoSectionWaterloggingYuTrainRunningService {
    /**
     * 三站两区间积水与列车运行（方圆过程原名：列车进入线路）—— 瞬时算子：同步执行完毕
     */
    boolean trainJinRuLine(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            LineWithTrainEntity lineWithTrain);

    /**
     * 三站两区间积水与列车运行（方圆过程原名：播报内容整理）—— 瞬时算子：同步执行完毕
     */
    boolean boBaoContentZhengLi(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self, String trainName,
            String zhengWen, String lineName, String stationName);

    /**
     * 三站两区间积水与列车运行（方圆过程原名：整理到达终点站播报内容）—— 瞬时算子：同步执行完毕
     */
    boolean zhengLiArriveTerminalStationBoBaoContent(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self, String trainMing,
            String lineMing, String content, String stationMing);

    /**
     * 三站两区间积水与列车运行（方圆过程原名：列车折返）—— 瞬时算子：同步执行完毕
     */
    boolean trainReturnBack(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            LineWithTrainEntity currentRunningRelation);

    /**
     * 三站两区间积水与列车运行（方圆过程原名：整理折返播报内容）—— 瞬时算子：同步执行完毕
     */
    boolean zhengLiReturnBackBoBaoContent(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self, String trainMing,
            String lineMing, String content);
}
