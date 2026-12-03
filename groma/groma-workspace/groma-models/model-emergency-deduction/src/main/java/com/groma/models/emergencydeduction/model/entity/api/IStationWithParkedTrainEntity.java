package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;

/**
 * 对象类型可变契约（方圆对象类型原名：车站与列车；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "c61960a6818045c3a9ba041ec986599e",
        zhName = "车站与列车",
        kind = "TYPE_API"
)
public interface IStationWithParkedTrainEntity extends StationWithParkedTrainReadOnly {
    /**
     * 写入车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStation(StationEntity value, GromaWorldContext ctx);

    /**
     * 写入列车并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTrain(TrainEntity value, GromaWorldContext ctx);

    /**
     * 写入离站是否允许并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setDepartureAllowed(boolean value, GromaWorldContext ctx);

    /**
     * 写入规定停站时长并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setPrescribedStopDuration(long value, GromaWorldContext ctx);

    /**
     * 写入实际到站时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setActualArrivalTime(long value, GromaWorldContext ctx);

    /**
     * 写入实际离站时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setActualDepartureTime(long value, GromaWorldContext ctx);
}
