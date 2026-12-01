package com.groma.models.emergencydeductionbe0c4252.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.MetroSectionFlowExchangeIntervalProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.MetroSectionSectionDrainProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.MetroSectionSectionFlowBackStationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.MetroSectionSectionNoWaterloggingProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.MetroSectionSectionWaterloggingProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.MetroSectionStationFlowIntoSectionProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.MetroSectionStationSectionFlowExchangeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.MetroSectionWaterDepthChangeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.MetroSectionWaterloggingChangeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity;
import com.groma.models.emergencydeductionbe0c4252.service.IMetroSectionService;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 地铁区间 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class MetroSectionServiceImpl implements IMetroSectionService {
    @Override
    public boolean waterloggingChange(GromaWorldContext ctx, MetroSectionEntity self,
            double waterVolumeChange) {
        // @GromaUserCode-START ["3abf495a21964773849b76d88ff79d9d"]
        // 过程「积水变化」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["3abf495a21964773849b76d88ff79d9d"]

        return new MetroSectionWaterloggingChangeProcessTask(ctx, self, waterVolumeChange).startTopLevel();
    }

    @Override
    public boolean stationFlowIntoSection(GromaWorldContext ctx, MetroSectionEntity self,
            StationEntity station, double stepFlowVolume) {
        // @GromaUserCode-START ["41ae782928644a3eac2546c822939858"]
        // 过程「车站水流入区间」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["41ae782928644a3eac2546c822939858"]

        return new MetroSectionStationFlowIntoSectionProcessTask(ctx, self, station, stepFlowVolume).startTopLevel();
    }

    @Override
    public GromaProcessTask flowExchangeInterval(GromaWorldContext ctx, MetroSectionEntity self,
            long stepSeconds) {
        // @GromaUserCode-START ["29bbca6a7d03435bb7616d4eb557336b"]
        // 过程「水流交换间隔」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["29bbca6a7d03435bb7616d4eb557336b"]

        GromaProcessTask task = new MetroSectionFlowExchangeIntervalProcessTask(ctx, self, stepSeconds);
        ctx.launch(task);
        return task;
    }

    @Override
    public GromaProcessTask stationSectionFlowExchange(GromaWorldContext ctx,
            MetroSectionEntity self, double flowCoeff, double junctionFloorElevation,
            double stepFlowVolume, StationEntity endStation, double currentFlowRate,
            double effectiveFlowWidth) {
        // @GromaUserCode-START ["z1DiHlSmITbYR4VWDAD"]
        // 过程「车站与区间水流交换」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["z1DiHlSmITbYR4VWDAD"]

        GromaProcessTask task = new MetroSectionStationSectionFlowExchangeProcessTask(ctx, self, flowCoeff, junctionFloorElevation, stepFlowVolume, endStation, currentFlowRate, effectiveFlowWidth);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean sectionFlowBackStation(GromaWorldContext ctx, MetroSectionEntity self,
            StationEntity station, double stepFlowVolume) {
        // @GromaUserCode-START ["cb44b83e8e7547629a8afe8600910811"]
        // 过程「区间水回流车站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["cb44b83e8e7547629a8afe8600910811"]

        return new MetroSectionSectionFlowBackStationProcessTask(ctx, self, station, stepFlowVolume).startTopLevel();
    }

    @Override
    public boolean waterDepthChange(GromaWorldContext ctx, MetroSectionEntity self) {
        // @GromaUserCode-START ["2cbe03df788a4b2f828bb808a0a1cd02"]
        // 过程「水深变化」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["2cbe03df788a4b2f828bb808a0a1cd02"]

        return new MetroSectionWaterDepthChangeProcessTask(ctx, self).startTopLevel();
    }

    @Override
    public GromaProcessTask sectionDrain(GromaWorldContext ctx, MetroSectionEntity self,
            double drainCapacity) {
        // @GromaUserCode-START ["Tz6Ao7NDKuc8ZRBoumy"]
        // 过程「区间排水」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["Tz6Ao7NDKuc8ZRBoumy"]

        GromaProcessTask task = new MetroSectionSectionDrainProcessTask(ctx, self, drainCapacity);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean sectionWaterlogging(GromaWorldContext ctx, MetroSectionEntity self) {
        // @GromaUserCode-START ["117a2c663af644e4b66488d2c3883ef5"]
        // 过程「区间积水」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["117a2c663af644e4b66488d2c3883ef5"]

        return new MetroSectionSectionWaterloggingProcessTask(ctx, self).startTopLevel();
    }

    @Override
    public boolean sectionNoWaterlogging(GromaWorldContext ctx, MetroSectionEntity self) {
        // @GromaUserCode-START ["87ca38bebf4b48ad9f34c55ed275b53e"]
        // 过程「区间无积水」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["87ca38bebf4b48ad9f34c55ed275b53e"]

        return new MetroSectionSectionNoWaterloggingProcessTask(ctx, self).startTopLevel();
    }
}
