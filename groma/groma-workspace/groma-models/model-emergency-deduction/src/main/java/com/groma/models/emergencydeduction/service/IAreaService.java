package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.AreaEntity;

/**
 * 区域 业务过程服务接口
 */
public interface IAreaService {
    /**
     * 过程「降雨汇水」
     */
    GromaProcessTask rainfallCatchment(GromaWorldContext ctx, AreaEntity self,
            double currentRainIntensity, double currentCatchmentFlow, double stepCatchmentVolume);

    /**
     * 过程「地表排水」
     */
    GromaProcessTask surfaceDrain(GromaWorldContext ctx, AreaEntity self);

    /**
     * 过程「积水变化」
     */
    boolean waterloggingChange(GromaWorldContext ctx, AreaEntity self, double waterVolumeDelta);

    /**
     * 过程「转换为积水状态」
     */
    boolean toWaterloggedState(GromaWorldContext ctx, AreaEntity self);

    /**
     * 过程「转换为无积水状态」
     */
    boolean toNoWaterloggingState(GromaWorldContext ctx, AreaEntity self);
}
