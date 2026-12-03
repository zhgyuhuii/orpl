package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.AreaEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;

/**
 * 车站 业务过程服务接口
 */
public interface IStationService {
    /**
     * 过程「积水变化」
     */
    boolean waterloggingChange(GromaWorldContext ctx, StationEntity self, double waterVolumeDelta);

    /**
     * 过程「车站事件墙播报」
     */
    boolean stationShiJianQiangBoBao(GromaWorldContext ctx, StationEntity self);

    /**
     * 过程「车站排水」
     */
    GromaProcessTask stationDrain(GromaWorldContext ctx, StationEntity self, double drainCapacity);

    /**
     * 过程「区域与站内水流交换」
     */
    GromaProcessTask areaStationFlowExchange(GromaWorldContext ctx, StationEntity self,
            double currentFlowRate, double stepFlowVolume, AreaEntity area);

    /**
     * 过程「水流交换间隔」
     */
    GromaProcessTask flowExchangeInterval(GromaWorldContext ctx, StationEntity self,
            long stepDuration);

    /**
     * 过程「挡水墙承受水压」
     */
    boolean floodWallBearPressure(GromaWorldContext ctx, StationEntity self, long stepSeconds,
            double areaWaterLevel);

    /**
     * 过程「站内水回流地面」
     */
    boolean stationFlowBackSurface(GromaWorldContext ctx, StationEntity self, AreaEntity area,
            double stepFlowVolume);

    /**
     * 过程「入口过水」
     */
    boolean inletFlow(GromaWorldContext ctx, StationEntity self, boolean flowsIntoStation,
            double areaWaterLevel, long stepSeconds, double currentFlowRate,
            double stationWaterLevel, double stepFlowVolume, double areaWaterVolume);

    /**
     * 过程「地面水流入车站」
     */
    boolean surfaceFlowIntoStation(GromaWorldContext ctx, StationEntity self, AreaEntity area,
            double stepFlowVolume);

    /**
     * 过程「车站无积水」
     */
    boolean stationNoWaterlogging(GromaWorldContext ctx, StationEntity self);

    /**
     * 过程「车站有积水」
     */
    boolean stationHasWaterlogging(GromaWorldContext ctx, StationEntity self);

    /**
     * 过程「挡水墙失效」
     */
    boolean floodWallFailure(GromaWorldContext ctx, StationEntity self);
}
