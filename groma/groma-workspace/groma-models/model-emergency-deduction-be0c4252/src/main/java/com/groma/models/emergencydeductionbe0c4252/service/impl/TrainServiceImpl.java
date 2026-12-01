package com.groma.models.emergencydeductionbe0c4252.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainAdvanceAlongSectionProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainArriveZhanDianProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainDepartProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainEnterStationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainFaCheZhunBeiProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainGenerateDockingRelationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainGenerateRelationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainJinRuSectionProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainQueDingRunSectionProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainQueDingXiaYiZhanProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainSectionRunProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainStoppedAtStationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainZhengLiArriveStationBoBaoContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainZhengLiDepartBoBaoContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainZhengLiStartStoppedAtStationBoBaoContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainZhengLiStoppedAtStationEndBoBaoContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.MetroSectionReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.SectionYuTrainReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.StationReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.StationYuTrainReadOnly;
import com.groma.models.emergencydeductionbe0c4252.service.ITrainService;
import java.lang.Override;
import java.lang.String;
import org.springframework.stereotype.Service;

/**
 * 列车 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class TrainServiceImpl implements ITrainService {
    @Override
    public GromaProcessTask stoppedAtStation(GromaWorldContext ctx, TrainEntity self,
            StationYuTrainEntity currentParkedRelation) {
        // @GromaUserCode-START ["b4991ae9864a4b67ba3223b607170e2c"]
        // 过程「停站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["b4991ae9864a4b67ba3223b607170e2c"]

        GromaProcessTask task = new TrainStoppedAtStationProcessTask(ctx, self, currentParkedRelation);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean enterStation(GromaWorldContext ctx, TrainEntity self) {
        // @GromaUserCode-START ["8b8a191ab3ee4ade925742c9b27dc55d"]
        // 过程「进站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["8b8a191ab3ee4ade925742c9b27dc55d"]

        return new TrainEnterStationProcessTask(ctx, self).startTopLevel();
    }

    @Override
    public boolean zhengLiStoppedAtStationEndBoBaoContent(GromaWorldContext ctx, TrainEntity self,
            String stationName, String boBaoZhengWen) {
        // @GromaUserCode-START ["00e1ecd0cd0e46d491fc84b4b8f0e89a"]
        // 过程「整理停站结束播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["00e1ecd0cd0e46d491fc84b4b8f0e89a"]

        return new TrainZhengLiStoppedAtStationEndBoBaoContentProcessTask(ctx, self, stationName, boBaoZhengWen).startTopLevel();
    }

    @Override
    public boolean queDingXiaYiZhan(GromaWorldContext ctx, TrainEntity self,
            StationYuTrainReadOnly currentDockingGuanXi, StationEntity targetStation) {
        // @GromaUserCode-START ["8dc2fb4c8ff847a593668e65a6d21a0a"]
        // 过程「确定下一站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["8dc2fb4c8ff847a593668e65a6d21a0a"]

        return new TrainQueDingXiaYiZhanProcessTask(ctx, self, currentDockingGuanXi, targetStation).startTopLevel();
    }

    @Override
    public boolean faCheZhunBei(GromaWorldContext ctx, TrainEntity self,
            boolean arriveTerminalStation, StationYuTrainReadOnly currentParkedRelation,
            boolean thisTimeShiFouArriveTerminalStation) {
        // @GromaUserCode-START ["94b1a4603f0d42b3a4ac052c23574c08"]
        // 过程「发车准备」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["94b1a4603f0d42b3a4ac052c23574c08"]

        return new TrainFaCheZhunBeiProcessTask(ctx, self, arriveTerminalStation, currentParkedRelation, thisTimeShiFouArriveTerminalStation).startTopLevel();
    }

    @Override
    public boolean queDingRunSection(GromaWorldContext ctx, TrainEntity self,
            StationReadOnly departureStation, MetroSectionEntity runSection,
            StationReadOnly targetStation) {
        // @GromaUserCode-START ["bd278e90714846c3ae0b62155038aaf4"]
        // 过程「确定行驶区间」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["bd278e90714846c3ae0b62155038aaf4"]

        return new TrainQueDingRunSectionProcessTask(ctx, self, departureStation, runSection, targetStation).startTopLevel();
    }

    @Override
    public boolean arriveZhanDian(GromaWorldContext ctx, TrainEntity self,
            SectionYuTrainReadOnly currentRunGuanXi, StationYuTrainEntity currentDockingGuanXi) {
        // @GromaUserCode-START ["3ed48efb20304acf861ea69ac4df472f"]
        // 过程「到达站点」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["3ed48efb20304acf861ea69ac4df472f"]

        return new TrainArriveZhanDianProcessTask(ctx, self, currentRunGuanXi, currentDockingGuanXi).startTopLevel();
    }

    @Override
    public boolean advanceAlongSection(GromaWorldContext ctx, TrainEntity self,
            MetroSectionReadOnly metroSection, StationReadOnly targetStation, double travelInterval,
            double travelledDistance, boolean alongIncreasingMileage, double currentLineMileage) {
        // @GromaUserCode-START ["2acffbee4aea4defb41f1bb4bfea8ad7"]
        // 过程「沿区间前进」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["2acffbee4aea4defb41f1bb4bfea8ad7"]

        return new TrainAdvanceAlongSectionProcessTask(ctx, self, metroSection, targetStation, travelInterval, travelledDistance, alongIncreasingMileage, currentLineMileage).startTopLevel();
    }

    @Override
    public boolean jinRuSection(GromaWorldContext ctx, TrainEntity self,
            StationYuTrainReadOnly currentDockingGuanXi, SectionYuTrainEntity currentRunGuanXi) {
        // @GromaUserCode-START ["b5ba1c22ab084b48878a54ca62aa96f4"]
        // 过程「进入区间」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["b5ba1c22ab084b48878a54ca62aa96f4"]

        return new TrainJinRuSectionProcessTask(ctx, self, currentDockingGuanXi, currentRunGuanXi).startTopLevel();
    }

    @Override
    public boolean zhengLiDepartBoBaoContent(GromaWorldContext ctx, TrainEntity self,
            String stationMing, String boBaoContent) {
        // @GromaUserCode-START ["799b1451e869473ebeba55c513adf85d"]
        // 过程「整理离站播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["799b1451e869473ebeba55c513adf85d"]

        return new TrainZhengLiDepartBoBaoContentProcessTask(ctx, self, stationMing, boBaoContent).startTopLevel();
    }

    @Override
    public GromaProcessTask sectionRun(GromaWorldContext ctx, TrainEntity self,
            SectionYuTrainEntity currentRunningRelation, double currentLineMileage,
            boolean alongIncreasingMileage) {
        // @GromaUserCode-START ["BubMgjTXeY6IhWjh0lr"]
        // 过程「区间行驶」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["BubMgjTXeY6IhWjh0lr"]

        GromaProcessTask task = new TrainSectionRunProcessTask(ctx, self, currentRunningRelation, currentLineMileage, alongIncreasingMileage);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean zhengLiArriveStationBoBaoContent(GromaWorldContext ctx, TrainEntity self,
            String stationMing, String boBaoContent) {
        // @GromaUserCode-START ["395564f2fb0e488cb13e71e8ba730e98"]
        // 过程「整理到达车站播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["395564f2fb0e488cb13e71e8ba730e98"]

        return new TrainZhengLiArriveStationBoBaoContentProcessTask(ctx, self, stationMing, boBaoContent).startTopLevel();
    }

    @Override
    public boolean depart(GromaWorldContext ctx, TrainEntity self,
            StationYuTrainEntity currentParkedRelation) {
        // @GromaUserCode-START ["db07a139cb484550ae3f3f88d777d8ee"]
        // 过程「离站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["db07a139cb484550ae3f3f88d777d8ee"]

        return new TrainDepartProcessTask(ctx, self, currentParkedRelation).startTopLevel();
    }

    @Override
    public boolean zhengLiStartStoppedAtStationBoBaoContent(GromaWorldContext ctx, TrainEntity self,
            StationYuTrainReadOnly dockingRelation, String boBaoZhengWen) {
        // @GromaUserCode-START ["575a88cce3f84667a13ef3a3dad186df"]
        // 过程「整理开始停站播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["575a88cce3f84667a13ef3a3dad186df"]

        return new TrainZhengLiStartStoppedAtStationBoBaoContentProcessTask(ctx, self, dockingRelation, boBaoZhengWen).startTopLevel();
    }

    @Override
    public boolean generateDockingRelation(GromaWorldContext ctx, TrainEntity self) {
        // @GromaUserCode-START ["12f0958dd23248cbaa0f82902fced93a"]
        // 过程「生成停靠关联」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["12f0958dd23248cbaa0f82902fced93a"]

        return new TrainGenerateDockingRelationProcessTask(ctx, self).startTopLevel();
    }

    @Override
    public boolean generateRelation(GromaWorldContext ctx, TrainEntity self) {
        // @GromaUserCode-START ["9b5e505145214242999941299fcaa3c5"]
        // 过程「生成关联」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["9b5e505145214242999941299fcaa3c5"]

        return new TrainGenerateRelationProcessTask(ctx, self).startTopLevel();
    }
}
