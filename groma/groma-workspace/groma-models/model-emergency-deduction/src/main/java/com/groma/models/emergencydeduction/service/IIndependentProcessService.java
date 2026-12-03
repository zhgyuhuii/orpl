package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.DetermineBothWaterLevelsOutBO;
import com.groma.models.emergencydeduction.model.bo.FindAheadStationOutBO;
import com.groma.models.emergencydeduction.model.bo.TrainPassTimeOutBO;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.MetroLineReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.TrainReadOnly;
import com.groma.models.emergencydeduction.model.enums.ShiJianJiBieEnum;
import com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum;
import com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum;
import java.lang.String;

/**
 * 独立过程 业务过程服务接口
 */
public interface IIndependentProcessService {
    /**
     * 过程「确定连接处过水情况」
     */
    boolean determineJunctionFlow(GromaWorldContext ctx, double flowControlElevation,
            double flowWidth, double firstSideWaterLevel, double currentFlowRate,
            double firstSideWaterVolume, boolean firstFlowsToSecond, double secondSideWaterVolume,
            double stepFlowVolume, double secondSideWaterLevel, long stepSeconds, double flowCoeff);

    /**
     * 过程「积水状态播报」
     */
    boolean waterloggingStateBoBao(GromaWorldContext ctx, String name,
            WaterloggingStateEnum waterloggingState);

    /**
     * 过程「列车进入线路」
     */
    TrainPassTimeOutBO trainWithTime(GromaWorldContext ctx, TrainReadOnly train,
            MetroLineReadOnly line, LineWithTrainEntity runningRelation,
            StationWithParkedTrainReadOnly currentParkedRelation, double inflowSide);

    /**
     * 过程「确定两端水位」
     */
    DetermineBothWaterLevelsOutBO determineBothWaterLevels(GromaWorldContext ctx,
            double firstSideFloorElevation, double firstSideWaterLevel, double firstSideDepth,
            double secondSideWaterLevel, double secondSideFloorElevation, double secondSideDepth);

    /**
     * 过程「关键事件记录」
     */
    boolean guanKeyShiJianRecord(GromaWorldContext ctx, String shiJianContent,
            ShiJianJiBieEnum shiJianJiBie);

    /**
     * 过程「获取本步时长」
     */
    GromaProcessTask getStepDuration(GromaWorldContext ctx, long stepSeconds);

    /**
     * 过程「查找下一站」
     */
    FindAheadStationOutBO findAheadStation(GromaWorldContext ctx, boolean found);

    /**
     * 过程「水泵状态变化」
     */
    boolean shuiBengStateChange(GromaWorldContext ctx, String name,
            ShuiBengRunningStateEnum shuiBengRunningState);

    /**
     * 过程「创建新事件」
     */
    boolean createNewShiJian(GromaWorldContext ctx);

    /**
     * 过程「创建运行关联」
     */
    boolean createRunningRelation(GromaWorldContext ctx);
}
