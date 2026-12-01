package com.groma.models.emergencydeductionbe0c4252.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.MetroSectionReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.SectionYuTrainReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.StationReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.StationYuTrainReadOnly;
import java.lang.String;

/**
 * 列车 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface ITrainService {
    /**
     * 列车（方圆过程原名：停站）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask stoppedAtStation(GromaWorldContext ctx, TrainEntity self,
            StationYuTrainEntity currentParkedRelation);

    /**
     * 列车（方圆过程原名：进站）—— 瞬时算子：同步执行完毕
     */
    boolean enterStation(GromaWorldContext ctx, TrainEntity self);

    /**
     * 列车（方圆过程原名：整理停站结束播报内容）—— 瞬时算子：同步执行完毕
     */
    boolean zhengLiStoppedAtStationEndBoBaoContent(GromaWorldContext ctx, TrainEntity self,
            String stationName, String boBaoZhengWen);

    /**
     * 列车（方圆过程原名：确定下一站）—— 瞬时算子：同步执行完毕
     */
    boolean queDingXiaYiZhan(GromaWorldContext ctx, TrainEntity self,
            StationYuTrainReadOnly currentDockingGuanXi, StationEntity targetStation);

    /**
     * 列车（方圆过程原名：发车准备）—— 瞬时算子：同步执行完毕
     */
    boolean faCheZhunBei(GromaWorldContext ctx, TrainEntity self, boolean arriveTerminalStation,
            StationYuTrainReadOnly currentParkedRelation,
            boolean thisTimeShiFouArriveTerminalStation);

    /**
     * 列车（方圆过程原名：确定行驶区间）—— 瞬时算子：同步执行完毕
     */
    boolean queDingRunSection(GromaWorldContext ctx, TrainEntity self,
            StationReadOnly departureStation, MetroSectionEntity runSection,
            StationReadOnly targetStation);

    /**
     * 列车（方圆过程原名：到达站点）—— 瞬时算子：同步执行完毕
     */
    boolean arriveZhanDian(GromaWorldContext ctx, TrainEntity self,
            SectionYuTrainReadOnly currentRunGuanXi, StationYuTrainEntity currentDockingGuanXi);

    /**
     * 列车（方圆过程原名：沿区间前进）—— 瞬时算子：同步执行完毕
     */
    boolean advanceAlongSection(GromaWorldContext ctx, TrainEntity self,
            MetroSectionReadOnly metroSection, StationReadOnly targetStation, double travelInterval,
            double travelledDistance, boolean alongIncreasingMileage, double currentLineMileage);

    /**
     * 列车（方圆过程原名：进入区间）—— 瞬时算子：同步执行完毕
     */
    boolean jinRuSection(GromaWorldContext ctx, TrainEntity self,
            StationYuTrainReadOnly currentDockingGuanXi, SectionYuTrainEntity currentRunGuanXi);

    /**
     * 列车（方圆过程原名：整理离站播报内容）—— 瞬时算子：同步执行完毕
     */
    boolean zhengLiDepartBoBaoContent(GromaWorldContext ctx, TrainEntity self, String stationMing,
            String boBaoContent);

    /**
     * 列车（方圆过程原名：区间行驶）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask sectionRun(GromaWorldContext ctx, TrainEntity self,
            SectionYuTrainEntity currentRunningRelation, double currentLineMileage,
            boolean alongIncreasingMileage);

    /**
     * 列车（方圆过程原名：整理到达车站播报内容）—— 瞬时算子：同步执行完毕
     */
    boolean zhengLiArriveStationBoBaoContent(GromaWorldContext ctx, TrainEntity self,
            String stationMing, String boBaoContent);

    /**
     * 列车（方圆过程原名：离站）—— 瞬时算子：同步执行完毕
     */
    boolean depart(GromaWorldContext ctx, TrainEntity self,
            StationYuTrainEntity currentParkedRelation);

    /**
     * 列车（方圆过程原名：整理开始停站播报内容）—— 瞬时算子：同步执行完毕
     */
    boolean zhengLiStartStoppedAtStationBoBaoContent(GromaWorldContext ctx, TrainEntity self,
            StationYuTrainReadOnly dockingRelation, String boBaoZhengWen);

    /**
     * 列车（方圆过程原名：生成停靠关联）—— 瞬时算子：同步执行完毕
     */
    boolean generateDockingRelation(GromaWorldContext ctx, TrainEntity self);

    /**
     * 列车（方圆过程原名：生成关联）—— 瞬时算子：同步执行完毕
     */
    boolean generateRelation(GromaWorldContext ctx, TrainEntity self);
}
