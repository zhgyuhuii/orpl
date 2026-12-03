package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;

/**
 * 地铁区间 业务过程服务接口
 */
public interface IMetroSectionService {
    /**
     * 过程「积水变化」
     */
    boolean waterloggingChange(GromaWorldContext ctx, MetroSectionEntity self,
            double waterVolumeChange);

    /**
     * 过程「车站水流入区间」
     */
    boolean stationFlowIntoSection(GromaWorldContext ctx, MetroSectionEntity self,
            StationEntity station, double stepFlowVolume);

    /**
     * 过程「水流交换间隔」
     */
    GromaProcessTask flowExchangeInterval(GromaWorldContext ctx, MetroSectionEntity self,
            long stepSeconds);

    /**
     * 过程「车站与区间水流交换」
     */
    GromaProcessTask stationSectionFlowExchange(GromaWorldContext ctx, MetroSectionEntity self,
            double flowCoeff, double junctionFloorElevation, double stepFlowVolume,
            StationEntity endStation, double currentFlowRate, double effectiveFlowWidth);

    /**
     * 过程「区间水回流车站」
     */
    boolean sectionFlowBackStation(GromaWorldContext ctx, MetroSectionEntity self,
            StationEntity station, double stepFlowVolume);

    /**
     * 过程「水深变化」
     */
    boolean waterDepthChange(GromaWorldContext ctx, MetroSectionEntity self);

    /**
     * 过程「区间排水」
     */
    GromaProcessTask sectionDrain(GromaWorldContext ctx, MetroSectionEntity self,
            double drainCapacity);

    /**
     * 过程「区间积水」
     */
    boolean sectionWaterlogging(GromaWorldContext ctx, MetroSectionEntity self);

    /**
     * 过程「区间无积水」
     */
    boolean sectionNoWaterlogging(GromaWorldContext ctx, MetroSectionEntity self);
}
