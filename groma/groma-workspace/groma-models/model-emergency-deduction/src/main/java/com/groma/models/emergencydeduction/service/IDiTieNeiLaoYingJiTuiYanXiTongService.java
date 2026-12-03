package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.DiTieNeiLaoYingJiTuiYanXiTongBoBaoContentZhengLiOutBO;
import com.groma.models.emergencydeduction.model.bo.DiTieNeiLaoYingJiTuiYanXiTongTrainJinRuLineOutBO;
import com.groma.models.emergencydeduction.model.bo.DiTieNeiLaoYingJiTuiYanXiTongZhengLiArriveTerminalStationBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.entity.DiTieNeiLaoYingJiTuiYanXiTongEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import java.lang.String;

/**
 * 地铁内涝应急推演系统 业务过程服务接口
 */
public interface IDiTieNeiLaoYingJiTuiYanXiTongService {
    /**
     * 过程「播报内容整理」
     */
    DiTieNeiLaoYingJiTuiYanXiTongBoBaoContentZhengLiOutBO boBaoContentZhengLi(GromaWorldContext ctx,
            DiTieNeiLaoYingJiTuiYanXiTongEntity self, String trainName, String lineName,
            String zhengWen, String stationName);

    /**
     * 过程「整理到达终点站播报内容」
     */
    DiTieNeiLaoYingJiTuiYanXiTongZhengLiArriveTerminalStationBoBaoContentOutBO zhengLiArriveTerminalStationBoBaoContent(
            GromaWorldContext ctx, DiTieNeiLaoYingJiTuiYanXiTongEntity self, String train,
            String lineWithStation, String content, String stationEvacuation);

    /**
     * 过程「列车进入线路」
     */
    DiTieNeiLaoYingJiTuiYanXiTongTrainJinRuLineOutBO trainWithTime(GromaWorldContext ctx,
            DiTieNeiLaoYingJiTuiYanXiTongEntity self, LineWithTrainEntity lineWithTrain);

    /**
     * 过程「列车折返」
     */
    boolean trainReturnBack(GromaWorldContext ctx, DiTieNeiLaoYingJiTuiYanXiTongEntity self,
            LineWithTrainEntity currentRunningRelation);

    /**
     * 过程「列车行驶」
     */
    boolean trainRun(GromaWorldContext ctx, DiTieNeiLaoYingJiTuiYanXiTongEntity self);

    /**
     * 过程「列车迫停」
     */
    boolean trainForcedStop(GromaWorldContext ctx, DiTieNeiLaoYingJiTuiYanXiTongEntity self);
}
