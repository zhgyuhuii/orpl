package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.AreaEntity;
import com.groma.models.emergencydeduction.model.entity.RainfallEntity;
import java.lang.Double;
import java.lang.Long;
import java.util.Map;

/**
 * 对象类型可变契约（方圆对象类型原名：降雨与区域；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "3209f03990ff471e956a9d2f38c92324",
        zhName = "降雨与区域",
        kind = "TYPE_API"
)
public interface IRainfallAffectedAreaEntity extends RainfallAffectedAreaReadOnly {
    /**
     * 写入降雨并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setRainfall(RainfallEntity value, GromaWorldContext ctx);

    /**
     * 写入区域并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setArea(AreaEntity value, GromaWorldContext ctx);

    /**
     * 写入雨量序列并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setRainfallSeries(Map<Long, Double> value, GromaWorldContext ctx);

    /**
     * 写入累计雨量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCumulativeRainfall(double value, GromaWorldContext ctx);

    /**
     * 写入当前雨强并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCurrentRainIntensity(double value, GromaWorldContext ctx);

    /**
     * 写入当前汇水流量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCurrentCatchmentFlow(double value, GromaWorldContext ctx);

    /**
     * 写入本步进汇水量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStepCatchmentVolume(double value, GromaWorldContext ctx);
}
