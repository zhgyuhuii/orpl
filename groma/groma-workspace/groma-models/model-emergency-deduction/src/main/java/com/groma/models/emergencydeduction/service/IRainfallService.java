package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.RainfallEntity;
import java.lang.Double;
import java.lang.Long;
import java.util.Map;

/**
 * 降雨 业务过程服务接口
 */
public interface IRainfallService {
    /**
     * 过程「获取雨量序列」
     */
    boolean getRainfallSeries(GromaWorldContext ctx, RainfallEntity self,
            Map<Long, Double> newRainfallSeries, Map<Long, Double> originalRainfallSeries);

    /**
     * 过程「降雨」
     */
    GromaProcessTask rainfall(GromaWorldContext ctx, RainfallEntity self,
            Map<Long, Double> rainfallSeries, double currentRainIntensity,
            double cumulativeRainfall);

    /**
     * 过程「过程1」
     */
    boolean procedure1(GromaWorldContext ctx, RainfallEntity self, Map<Long, Double> text1);
}
