package com.groma.models.emergencydeductionbe0c4252.model.entity.api;

import com.groma.models.emergencydeductionbe0c4252.model.entity.AreaEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.RainfallEntity;
import java.lang.Double;
import java.lang.Long;
import java.lang.String;
import java.util.Map;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取降雨与区域，编译期禁止误调写 Setter
 */
public interface RainfallYuAreaReadOnly {
    String getInstanceId();

    /**
     * 降雨
     */
    RainfallEntity getRainfall();

    /**
     * 区域
     */
    AreaEntity getArea();

    /**
     * 雨量序列
     */
    Map<Long, Double> getRainfallSeries();

    /**
     * 累计雨量
     */
    double getCumulativeRainfall();

    /**
     * 当前雨强
     */
    double getCurrentRainIntensity();

    /**
     * 当前汇水流量
     */
    double getCurrentCatchmentFlow();

    /**
     * 本步进汇水量
     */
    double getStepCatchmentVolume();
}
