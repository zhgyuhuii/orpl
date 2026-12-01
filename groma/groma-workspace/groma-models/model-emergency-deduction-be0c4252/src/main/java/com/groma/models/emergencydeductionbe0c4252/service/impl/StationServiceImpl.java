package com.groma.models.emergencydeductionbe0c4252.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationAreaStationFlowExchangeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationFloodWallBearPressureProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationFloodWallFailureProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationFlowExchangeIntervalProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationInletFlowProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationStationDrainProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationStationFlowBackSurfaceProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationStationHasWaterloggingProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationStationNoWaterloggingProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationSurfaceFlowIntoStationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationWaterloggingChangeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.AreaEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity;
import com.groma.models.emergencydeductionbe0c4252.service.IStationService;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 车站 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class StationServiceImpl implements IStationService {
    @Override
    public boolean waterloggingChange(GromaWorldContext ctx, StationEntity self,
            double waterVolumeDelta) {
        // @GromaUserCode-START ["a3ae31f2fca0416db515dbbd5359819f"]
        // 过程「积水变化」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["a3ae31f2fca0416db515dbbd5359819f"]

        return new StationWaterloggingChangeProcessTask(ctx, self, waterVolumeDelta).startTopLevel();
    }

    @Override
    public GromaProcessTask stationDrain(GromaWorldContext ctx, StationEntity self,
            double drainCapacity) {
        // @GromaUserCode-START ["24e5278e1e344669af651c1e243375cd"]
        // 过程「车站排水」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["24e5278e1e344669af651c1e243375cd"]

        GromaProcessTask task = new StationStationDrainProcessTask(ctx, self, drainCapacity);
        ctx.launch(task);
        return task;
    }

    @Override
    public GromaProcessTask areaStationFlowExchange(GromaWorldContext ctx, StationEntity self,
            double currentFlowRate, double stepFlowVolume, AreaEntity area) {
        // @GromaUserCode-START ["298f7e2bd38e40bc986a6ae59ccd13da"]
        // 过程「区域与站内水流交换」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["298f7e2bd38e40bc986a6ae59ccd13da"]

        GromaProcessTask task = new StationAreaStationFlowExchangeProcessTask(ctx, self, currentFlowRate, stepFlowVolume, area);
        ctx.launch(task);
        return task;
    }

    @Override
    public GromaProcessTask flowExchangeInterval(GromaWorldContext ctx, StationEntity self,
            long stepDuration) {
        // @GromaUserCode-START ["19b10600868b4cf7a973c37ff9f8cb72"]
        // 过程「水流交换间隔」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["19b10600868b4cf7a973c37ff9f8cb72"]

        GromaProcessTask task = new StationFlowExchangeIntervalProcessTask(ctx, self, stepDuration);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean floodWallBearPressure(GromaWorldContext ctx, StationEntity self,
            long stepSeconds, double areaWaterLevel) {
        // @GromaUserCode-START ["9543a258c6704e0db6587002aecbca33"]
        // 过程「挡水墙承受水压」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["9543a258c6704e0db6587002aecbca33"]

        return new StationFloodWallBearPressureProcessTask(ctx, self, stepSeconds, areaWaterLevel).startTopLevel();
    }

    @Override
    public boolean stationFlowBackSurface(GromaWorldContext ctx, StationEntity self,
            AreaEntity area, double stepFlowVolume) {
        // @GromaUserCode-START ["06abcd24dc3d437d87848a530b6497c0"]
        // 过程「站内水回流地面」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["06abcd24dc3d437d87848a530b6497c0"]

        return new StationStationFlowBackSurfaceProcessTask(ctx, self, area, stepFlowVolume).startTopLevel();
    }

    @Override
    public boolean inletFlow(GromaWorldContext ctx, StationEntity self, boolean flowsIntoStation,
            double areaWaterLevel, long stepSeconds, double currentFlowRate,
            double stationWaterLevel, double stepFlowVolume, double areaWaterVolume) {
        // @GromaUserCode-START ["5346109c71f540feb1d20af2eb5264fb"]
        // 过程「入口过水」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["5346109c71f540feb1d20af2eb5264fb"]

        return new StationInletFlowProcessTask(ctx, self, flowsIntoStation, areaWaterLevel, stepSeconds, currentFlowRate, stationWaterLevel, stepFlowVolume, areaWaterVolume).startTopLevel();
    }

    @Override
    public boolean surfaceFlowIntoStation(GromaWorldContext ctx, StationEntity self,
            AreaEntity area, double stepFlowVolume) {
        // @GromaUserCode-START ["0d6c7afa2ece467cbdb684e5f169999d"]
        // 过程「地面水流入车站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["0d6c7afa2ece467cbdb684e5f169999d"]

        return new StationSurfaceFlowIntoStationProcessTask(ctx, self, area, stepFlowVolume).startTopLevel();
    }

    @Override
    public boolean stationNoWaterlogging(GromaWorldContext ctx, StationEntity self) {
        // @GromaUserCode-START ["0488f0a1f31c4dd0903937cd1a66bf31"]
        // 过程「车站无积水」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["0488f0a1f31c4dd0903937cd1a66bf31"]

        return new StationStationNoWaterloggingProcessTask(ctx, self).startTopLevel();
    }

    @Override
    public boolean stationHasWaterlogging(GromaWorldContext ctx, StationEntity self) {
        // @GromaUserCode-START ["caf5bfb8f902429f9a93da284b154715"]
        // 过程「车站有积水」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["caf5bfb8f902429f9a93da284b154715"]

        return new StationStationHasWaterloggingProcessTask(ctx, self).startTopLevel();
    }

    @Override
    public boolean floodWallFailure(GromaWorldContext ctx, StationEntity self) {
        // @GromaUserCode-START ["d71e069fa1a54d0bb2127e94e1fe8cb6"]
        // 过程「挡水墙失效」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["d71e069fa1a54d0bb2127e94e1fe8cb6"]

        return new StationFloodWallFailureProcessTask(ctx, self).startTopLevel();
    }
}
