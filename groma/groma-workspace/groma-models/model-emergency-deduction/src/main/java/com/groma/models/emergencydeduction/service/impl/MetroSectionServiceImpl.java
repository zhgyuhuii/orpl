package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.engine.process.MetroSectionFlowExchangeIntervalProcessTask;
import com.groma.models.emergencydeduction.engine.process.MetroSectionSectionDrainProcessTask;
import com.groma.models.emergencydeduction.engine.process.MetroSectionStationSectionFlowExchangeProcessTask;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum;
import com.groma.models.emergencydeduction.service.IMetroSectionService;
import com.groma.models.emergencydeduction.service.IStationService;
import java.lang.Boolean;
import java.lang.Double;
import java.lang.Math;
import java.lang.Override;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * 地铁区间 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class MetroSectionServiceImpl implements IMetroSectionService {
    private final IStationService stationService;

    public MetroSectionServiceImpl(@Lazy IStationService stationService) {
        this.stationService = stationService;
    }

    @Override
    public boolean waterloggingChange(GromaWorldContext ctx, MetroSectionEntity self,
            double waterVolumeChange) {
        // @GromaUserCode-START ["3abf495a21964773849b76d88ff79d9d"]
        // 过程「积水变化」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["3abf495a21964773849b76d88ff79d9d"]

        Double __out0 = null;
        Double __out1 = null;
         {
            // 加（arithmetic.add） a = 本对象.积水量; b = 水量变化;
            double v0 = self.getWaterVolume();
            double v1 = waterVolumeChange;
            double r = v0 + v1;
            __out0 = r;
        }
         {
            // 取大（arithmetic.max） a = 加.c; b = 定值9bc02657f5b44db8b09cda715db6ee94; 写出: c → 本对象.积水量;
            double v0 = (double) (__out0);
            double v1 = 0.0D;
            double r = Math.max(v0, v1);
            __out1 = r;
            self.setWaterVolume(r, ctx);
        }
        if (!this.waterDepthChange(ctx, self)) {
            return false;
        }
        return true;
    }

    @Override
    public boolean stationFlowIntoSection(GromaWorldContext ctx, MetroSectionEntity self,
            StationEntity station, double stepFlowVolume) {
        // @GromaUserCode-START ["41ae782928644a3eac2546c822939858"]
        // 过程「车站水流入区间」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["41ae782928644a3eac2546c822939858"]

        if (station == null) {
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
        if (!this.stationService.waterloggingChange(ctx, station, (double) (__out1))) {
            return false;
        }
        return true;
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

        if (station == null) {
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
        if (!this.stationService.waterloggingChange(ctx, station, stepFlowVolume)) {
            return false;
        }
        return true;
    }

    @Override
    public boolean waterDepthChange(GromaWorldContext ctx, MetroSectionEntity self) {
        // @GromaUserCode-START ["2cbe03df788a4b2f828bb808a0a1cd02"]
        // 过程「水深变化」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["2cbe03df788a4b2f828bb808a0a1cd02"]

        Double __out0 = null;
        Double __out1 = null;
        Boolean __out2 = null;
        Boolean __out5 = null;
        Boolean __out6 = null;
        Boolean __out7 = null;
         {
            // 乘（arithmetic.multiply） a = 本对象.长度; b = 本对象.等效储水宽度;
            double v0 = self.getLength();
            double v1 = self.getEquivalentStorageWidth();
            double r = v0 * v1;
            __out0 = r;
        }
         {
            // 除（arithmetic.divide） a = 本对象.积水量; b = 乘.c; 写出: c → 本对象.代表性水深;
            double v0 = self.getWaterVolume();
            double v1 = (double) (__out0);
            double r = BuiltinTools.divide(v0, v1);
            __out1 = r;
            self.setRepresentativeDepth(r, ctx);
        }
         {
            // 大于（compare.gt） a = 本对象.代表性水深; b = 定值8b06b50735c84f0e8868d121dc22d11a;
            double v0 = self.getRepresentativeDepth();
            double v1 = 1.0E-4D;
            boolean r = v0 > v1;
            __out2 = r;
        }
        if (BuiltinTools.judge(__out2, "=", "false")) {
            if (!this.sectionNoWaterlogging(ctx, self)) {
                return false;
            }
            // 输出转换：本对象.积水状态 → 无积水
            self.setWaterloggingState(WaterloggingStateEnum.NO_WATERLOGGING, ctx);
        }
        if (BuiltinTools.judge(__out2, "=", "true")) {
            if (!this.sectionWaterlogging(ctx, self)) {
                return false;
            }
            // 输出转换：本对象.积水状态 → 积水
            self.setWaterloggingState(WaterloggingStateEnum.WATERLOGGING, ctx);
             {
                // 大于（compare.gt） a = 本对象.代表性水深; b = 本对象.危险水深;
                double v0 = self.getRepresentativeDepth();
                double v1 = self.getDangerDepth();
                boolean r = v0 > v1;
                __out5 = r;
            }
            if (BuiltinTools.judge(__out5, "=", "false")) {
                 {
                    // 赋值（assignment.assign） a = 允许放行; 写出: b → 本对象.是否放行;
                    boolean v0 = true;
                    boolean r = v0;
                    __out6 = r;
                    self.setReleaseAllowed(r, ctx);
                }
            }
            if (BuiltinTools.judge(__out5, "=", "true")) {
                 {
                    // 赋值（assignment.assign） a = 不允许放行; 写出: b → 本对象.是否放行;
                    boolean v0 = false;
                    boolean r = v0;
                    __out7 = r;
                    self.setReleaseAllowed(r, ctx);
                }
            }
        }
        return true;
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

        return true;
    }

    @Override
    public boolean sectionNoWaterlogging(GromaWorldContext ctx, MetroSectionEntity self) {
        // @GromaUserCode-START ["87ca38bebf4b48ad9f34c55ed275b53e"]
        // 过程「区间无积水」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["87ca38bebf4b48ad9f34c55ed275b53e"]

        return true;
    }
}
