package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.engine.process.AreaRainfallCatchmentProcessTask;
import com.groma.models.emergencydeduction.engine.process.AreaSurfaceDrainProcessTask;
import com.groma.models.emergencydeduction.model.entity.AreaEntity;
import com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum;
import com.groma.models.emergencydeduction.service.IAreaService;
import java.lang.Boolean;
import java.lang.Double;
import java.lang.Math;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 区域 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class AreaServiceImpl implements IAreaService {
    @Override
    public GromaProcessTask rainfallCatchment(GromaWorldContext ctx, AreaEntity self,
            double currentRainIntensity, double currentCatchmentFlow, double stepCatchmentVolume) {
        // @GromaUserCode-START ["0a697c6e18b54082a8f1c9b127a2c01f"]
        // 过程「降雨汇水」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["0a697c6e18b54082a8f1c9b127a2c01f"]

        GromaProcessTask task = new AreaRainfallCatchmentProcessTask(ctx, self, currentRainIntensity, currentCatchmentFlow, stepCatchmentVolume);
        ctx.launch(task);
        return task;
    }

    @Override
    public GromaProcessTask surfaceDrain(GromaWorldContext ctx, AreaEntity self) {
        // @GromaUserCode-START ["10623ab0246a4119aa419ef8f63e6224"]
        // 过程「地表排水」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["10623ab0246a4119aa419ef8f63e6224"]

        GromaProcessTask task = new AreaSurfaceDrainProcessTask(ctx, self);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean waterloggingChange(GromaWorldContext ctx, AreaEntity self,
            double waterVolumeDelta) {
        // @GromaUserCode-START ["02VF8jfZ7JzW21N3U9G"]
        // 过程「积水变化」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["02VF8jfZ7JzW21N3U9G"]

        double availableWaterVolume = 0.0D;
        Double __out0 = null;
        Double __out1 = null;
        Boolean __out2 = null;
        Double __out5 = null;
        Double __out6 = null;
         {
            // 加（arithmetic.add） a = 水量变化值; b = 本对象.积水量; 写出: c → 可用水量;
            double v0 = waterVolumeDelta;
            double v1 = self.getWaterVolume();
            double r = v0 + v1;
            __out0 = r;
            availableWaterVolume = r;
        }
         {
            // 取大（arithmetic.max） a = 可用水量; b = 定值f1e5a899074a45b5be13d44c17334c05; 写出: c → 本对象.积水量;
            double v0 = availableWaterVolume;
            double v1 = 0L;
            double r = Math.max(v0, v1);
            __out1 = r;
            self.setWaterVolume(r, ctx);
        }
         {
            // 大于（compare.gt） a = 本对象.积水量; b = 定值f1e5a899074a45b5be13d44c17334c05;
            double v0 = self.getWaterVolume();
            double v1 = 0L;
            boolean r = v0 > v1;
            __out2 = r;
        }
        if (BuiltinTools.judge(__out2, "=", "false")) {
            if (!this.toNoWaterloggingState(ctx, self)) {
                return false;
            }
            // 输出转换：本对象.积水状态 → 无积水
            self.setWaterloggingState(WaterloggingStateEnum.NO_WATERLOGGING, ctx);
             {
                // 赋值（assignment.assign） a = 定值77575daf12b94b3397b54ebb7dad9a42; 写出: b → 本对象.积水深度;
                double v0 = 0.0D;
                double r = v0;
                __out5 = r;
                self.setWaterDepth(r, ctx);
            }
        }
        if (BuiltinTools.judge(__out2, "=", "true")) {
            if (!this.toWaterloggedState(ctx, self)) {
                return false;
            }
            // 输出转换：本对象.积水状态 → 积水
            self.setWaterloggingState(WaterloggingStateEnum.WATERLOGGING, ctx);
             {
                // 除（arithmetic.divide） a = 本对象.积水量; b = 本对象.等效蓄水面积; 写出: c → 本对象.积水深度;
                double v0 = self.getWaterVolume();
                double v1 = self.getEquivalentStorageArea();
                double r = BuiltinTools.divide(v0, v1);
                __out6 = r;
                self.setWaterDepth(r, ctx);
            }
        }
        return true;
    }

    @Override
    public boolean toWaterloggedState(GromaWorldContext ctx, AreaEntity self) {
        // @GromaUserCode-START ["3HLFTMRfA7NOuacH7QV"]
        // 过程「转换为积水状态」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["3HLFTMRfA7NOuacH7QV"]

        return true;
    }

    @Override
    public boolean toNoWaterloggingState(GromaWorldContext ctx, AreaEntity self) {
        // @GromaUserCode-START ["VR7B8nyCkvKvfqeFkCi"]
        // 过程「转换为无积水状态」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["VR7B8nyCkvKvfqeFkCi"]

        return true;
    }
}
