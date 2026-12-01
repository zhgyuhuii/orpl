package com.groma.models.emergencydeductionbe0c4252.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.AreaRainfallCatchmentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.AreaSurfaceDrainProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.AreaToNoWaterloggingStateProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.AreaToWaterloggedStateProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.AreaWaterloggingChangeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.AreaEntity;
import com.groma.models.emergencydeductionbe0c4252.service.IAreaService;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 区域 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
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

        return new AreaWaterloggingChangeProcessTask(ctx, self, waterVolumeDelta).startTopLevel();
    }

    @Override
    public boolean toWaterloggedState(GromaWorldContext ctx, AreaEntity self) {
        // @GromaUserCode-START ["3HLFTMRfA7NOuacH7QV"]
        // 过程「转换为积水状态」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["3HLFTMRfA7NOuacH7QV"]

        return new AreaToWaterloggedStateProcessTask(ctx, self).startTopLevel();
    }

    @Override
    public boolean toNoWaterloggingState(GromaWorldContext ctx, AreaEntity self) {
        // @GromaUserCode-START ["VR7B8nyCkvKvfqeFkCi"]
        // 过程「转换为无积水状态」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["VR7B8nyCkvKvfqeFkCi"]

        return new AreaToNoWaterloggingStateProcessTask(ctx, self).startTopLevel();
    }
}
