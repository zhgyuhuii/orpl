package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.AreaEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;

/**
 * 对象类型可变契约（方圆对象类型原名：区域与车站；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "612d8fd708a54d22823aff9f6fd0512b",
        zhName = "区域与车站",
        kind = "TYPE_API"
)
public interface IAreaWithStationEntity extends AreaWithStationReadOnly {
    /**
     * 写入区域并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setArea(AreaEntity value, GromaWorldContext ctx);

    /**
     * 写入车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStation(StationEntity value, GromaWorldContext ctx);

    /**
     * 写入本步过水量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStepFlowVolume(double value, GromaWorldContext ctx);

    /**
     * 写入当前过水流量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCurrentFlowRate(double value, GromaWorldContext ctx);
}
