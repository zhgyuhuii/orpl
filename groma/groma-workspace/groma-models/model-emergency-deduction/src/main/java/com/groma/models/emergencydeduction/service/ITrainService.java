package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.TrainWithPassengerFlowOutBO;
import com.groma.models.emergencydeduction.model.bo.TrainZhengLiArriveStationBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.TrainZhengLiDepartBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.TrainZhengLiStartStoppedAtStationBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.TrainZhengLiStoppedAtStationEndBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.SectionWithTrain2Entity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.MetroSectionReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.SectionWithTrain2ReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.StationReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly;
import java.lang.String;

/**
 * 列车 业务过程服务接口
 */
public interface ITrainService {
    /**
     * 过程「停站」
     */
    GromaProcessTask stoppedAtStation(GromaWorldContext ctx, TrainEntity self,
            StationWithParkedTrainEntity currentParkedRelation);

    /**
     * 过程「进站」
     */
    boolean enterStation(GromaWorldContext ctx, TrainEntity self);

    /**
     * 过程「迫停」
     */
    boolean forcedStop(GromaWorldContext ctx, TrainEntity self);

    /**
     * 过程「整理停站结束播报内容」
     */
    TrainZhengLiStoppedAtStationEndBoBaoContentOutBO zhengLiStoppedAtStationEndBoBaoContent(
            GromaWorldContext ctx, TrainEntity self, String stationName, String boBaoZhengWen);

    /**
     * 过程「确定下一站」
     */
    boolean determineNextFlow(GromaWorldContext ctx, TrainEntity self,
            StationWithParkedTrainReadOnly currentParkedRelation, StationEntity targetStation);

    /**
     * 过程「发车准备」
     */
    boolean faCheZhunBei(GromaWorldContext ctx, TrainEntity self, boolean arriveTerminalStation,
            StationWithParkedTrainReadOnly currentParkedRelation, boolean time);

    /**
     * 过程「确定行驶区间」
     */
    boolean determineSectionFlowLevels(GromaWorldContext ctx, TrainEntity self,
            StationReadOnly departureStation, MetroSectionEntity runSection,
            StationReadOnly targetStation);

    /**
     * 过程「到达站点」
     */
    TrainWithPassengerFlowOutBO arrivedTime(GromaWorldContext ctx, TrainEntity self,
            SectionWithTrain2ReadOnly currentRunningRelation,
            StationWithParkedTrainEntity currentParkedRelation);

    /**
     * 过程「沿区间前进」
     */
    boolean advanceAlongSection(GromaWorldContext ctx, TrainEntity self,
            MetroSectionReadOnly metroSection, StationReadOnly targetStation, double travelInterval,
            double travelledDistance, boolean alongIncreasingMileage, double currentLineMileage);

    /**
     * 过程「进入区间」
     */
    boolean inflowSection(GromaWorldContext ctx, TrainEntity self,
            StationWithParkedTrainReadOnly currentParkedRelation,
            SectionWithTrain2Entity currentRunningRelation);

    /**
     * 过程「整理离站播报内容」
     */
    TrainZhengLiDepartBoBaoContentOutBO zhengLiDepartBoBaoContent(GromaWorldContext ctx,
            TrainEntity self, String stationEvacuation, String boBaoContent);

    /**
     * 过程「区间行驶」
     */
    GromaProcessTask sectionRun(GromaWorldContext ctx, TrainEntity self,
            SectionWithTrain2Entity currentRunningRelation, double currentLineMileage,
            boolean alongIncreasingMileage);

    /**
     * 过程「整理到达车站播报内容」
     */
    TrainZhengLiArriveStationBoBaoContentOutBO zhengLiArriveStationBoBaoContent(
            GromaWorldContext ctx, TrainEntity self, String stationEvacuation, String boBaoContent);

    /**
     * 过程「离站」
     */
    boolean depart(GromaWorldContext ctx, TrainEntity self,
            StationWithParkedTrainEntity currentParkedRelation);

    /**
     * 过程「整理开始停站播报内容」
     */
    TrainZhengLiStartStoppedAtStationBoBaoContentOutBO zhengLiStartStoppedAtStationBoBaoContent(
            GromaWorldContext ctx, TrainEntity self, StationWithParkedTrainReadOnly dockingRelation,
            String boBaoZhengWen);

    /**
     * 过程「生成停靠关联」
     */
    boolean generateDockingRelation(GromaWorldContext ctx, TrainEntity self);

    /**
     * 过程「生成关联」
     */
    boolean generateRelation(GromaWorldContext ctx, TrainEntity self);
}
