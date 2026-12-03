package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.engine.process.StationAreaStationFlowExchangeProcessTask;
import com.groma.models.emergencydeduction.engine.process.StationFloodWallBearPressureProcessTask;
import com.groma.models.emergencydeduction.engine.process.StationFlowExchangeIntervalProcessTask;
import com.groma.models.emergencydeduction.engine.process.StationInletFlowProcessTask;
import com.groma.models.emergencydeduction.engine.process.StationStationDrainProcessTask;
import com.groma.models.emergencydeduction.model.entity.AreaEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum;
import com.groma.models.emergencydeduction.service.IAreaService;
import com.groma.models.emergencydeduction.service.IIndependentProcessService;
import com.groma.models.emergencydeduction.service.IStationService;
import java.lang.Boolean;
import java.lang.Double;
import java.lang.Math;
import java.lang.Override;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * 车站 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class StationServiceImpl implements IStationService {
    private final IIndependentProcessService independentProcessService;

    private final IAreaService areaService;

    public StationServiceImpl(@Lazy IIndependentProcessService independentProcessService,
            @Lazy IAreaService areaService) {
        this.independentProcessService = independentProcessService;
        this.areaService = areaService;
    }

    @Override
    public boolean waterloggingChange(GromaWorldContext ctx, StationEntity self,
            double waterVolumeDelta) {
        // @GromaUserCode-START ["a3ae31f2fca0416db515dbbd5359819f"]
        // 过程「积水变化」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["a3ae31f2fca0416db515dbbd5359819f"]

        Double __out0 = null;
        Double __out1 = null;
        Double __out2 = null;
        Boolean __out3 = null;
         {
            // 加（arithmetic.add） a = 本对象.站内积水量; b = 水量变化值;
            double v0 = self.getStationWaterVolume();
            double v1 = waterVolumeDelta;
            double r = v0 + v1;
            __out0 = r;
        }
         {
            // 取大（arithmetic.max） a = 加.c; b = 定值69ffe6aafc6a4abfbf16fbbcff3a0c57; 写出: c → 本对象.站内积水量;
            double v0 = (double) (__out0);
            double v1 = 0.0D;
            double r = Math.max(v0, v1);
            __out1 = r;
            self.setStationWaterVolume(r, ctx);
        }
         {
            // 除（arithmetic.divide） a = 本对象.站内积水量; b = 本对象.等效蓄水面积; 写出: c → 本对象.站内水深;
            double v0 = self.getStationWaterVolume();
            double v1 = self.getEquivalentStorageArea();
            double r = BuiltinTools.divide(v0, v1);
            __out2 = r;
            self.setStationWaterDepth(r, ctx);
        }
         {
            // 大于（compare.gt） a = 本对象.站内水深; b = 定值69ffe6aafc6a4abfbf16fbbcff3a0c57;
            double v0 = self.getStationWaterDepth();
            double v1 = 0.0D;
            boolean r = v0 > v1;
            __out3 = r;
        }
        if (BuiltinTools.judge(__out3, "=", "true")) {
            if (!this.stationHasWaterlogging(ctx, self)) {
                return false;
            }
            // 输出转换：本对象.积水状态 → 积水
            self.setWaterloggingState(WaterloggingStateEnum.WATERLOGGING, ctx);
        }
        if (BuiltinTools.judge(__out3, "=", "false")) {
            if (!this.stationNoWaterlogging(ctx, self)) {
                return false;
            }
            // 输出转换：本对象.积水状态 → 无积水
            self.setWaterloggingState(WaterloggingStateEnum.NO_WATERLOGGING, ctx);
        }
        return true;
    }

    @Override
    public boolean stationShiJianQiangBoBao(GromaWorldContext ctx, StationEntity self) {
        // @GromaUserCode-START ["2dfb54b219e34284af0ac134a6b2bbce"]
        // 过程「车站事件墙播报」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["2dfb54b219e34284af0ac134a6b2bbce"]

        if (!this.independentProcessService.waterloggingStateBoBao(ctx, self.getName(), self.getWaterloggingState())) {
            return false;
        }
        return true;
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

        if (area == null) {
            return false;
        }
        Double __out0 = null;
         {
            // 取相反数（arithmetic.reverse） a = 本步过水量;
            double v0 = stepFlowVolume;
            double r = -v0;
            __out0 = r;
        }
        if (!this.waterloggingChange(ctx, self, (double) (__out0))) {
            return false;
        }
        if (!this.areaService.waterloggingChange(ctx, area, stepFlowVolume)) {
            return false;
        }
        return true;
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

        if (area == null) {
            return false;
        }
        Double __out1 = null;
        if (!this.waterloggingChange(ctx, self, stepFlowVolume)) {
            return false;
        }
         {
            // 取相反数（arithmetic.reverse） a = 本步过水量;
            double v0 = stepFlowVolume;
            double r = -v0;
            __out1 = r;
        }
        if (!this.areaService.waterloggingChange(ctx, area, (double) (__out1))) {
            return false;
        }
        return true;
    }

    @Override
    public boolean stationNoWaterlogging(GromaWorldContext ctx, StationEntity self) {
        // @GromaUserCode-START ["0488f0a1f31c4dd0903937cd1a66bf31"]
        // 过程「车站无积水」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["0488f0a1f31c4dd0903937cd1a66bf31"]

        return true;
    }

    @Override
    public boolean stationHasWaterlogging(GromaWorldContext ctx, StationEntity self) {
        // @GromaUserCode-START ["caf5bfb8f902429f9a93da284b154715"]
        // 过程「车站有积水」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["caf5bfb8f902429f9a93da284b154715"]

        return true;
    }

    @Override
    public boolean floodWallFailure(GromaWorldContext ctx, StationEntity self) {
        // @GromaUserCode-START ["d71e069fa1a54d0bb2127e94e1fe8cb6"]
        // 过程「挡水墙失效」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["d71e069fa1a54d0bb2127e94e1fe8cb6"]

        return true;
    }
}
