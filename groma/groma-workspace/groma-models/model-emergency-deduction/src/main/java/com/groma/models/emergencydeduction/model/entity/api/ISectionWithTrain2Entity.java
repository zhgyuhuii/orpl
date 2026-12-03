package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;

/**
 * 对象类型可变契约（方圆对象类型原名：区间与列车；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "1916076d4756478480784128311562e6",
        zhName = "区间与列车",
        kind = "TYPE_API"
)
public interface ISectionWithTrain2Entity extends SectionWithTrain2ReadOnly {
    /**
     * 写入地铁区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setMetroSection(MetroSectionEntity value, GromaWorldContext ctx);

    /**
     * 写入列车并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTrain(TrainEntity value, GromaWorldContext ctx);

    /**
     * 写入出发车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setDepartureStation(StationEntity value, GromaWorldContext ctx);

    /**
     * 写入目标车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTargetStation(StationEntity value, GromaWorldContext ctx);

    /**
     * 写入已行驶距离并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTravelledDistance(double value, GromaWorldContext ctx);

    /**
     * 写入是否到达目标车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setArrivedTargetStation(boolean value, GromaWorldContext ctx);
}
