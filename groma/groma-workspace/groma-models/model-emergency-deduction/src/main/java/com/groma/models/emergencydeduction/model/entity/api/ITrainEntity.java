package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.GeoPointEntity;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.enums.TrainStateEnum;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：列车；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "blmgbWSWp2tl8mLS8Hl",
        zhName = "列车",
        kind = "TYPE_API"
)
public interface ITrainEntity extends TrainReadOnly {
    /**
     * 写入当前速度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCurrentSpeed(double value, GromaWorldContext ctx);

    /**
     * 写入迫停时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setForcedStopTime(double value, GromaWorldContext ctx);

    /**
     * 写入初始位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setInitialPosition(GeoPointEntity value, GromaWorldContext ctx);

    /**
     * 写入名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setName(String value, GromaWorldContext ctx);

    /**
     * 写入列车状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTrainState(TrainStateEnum value, GromaWorldContext ctx);

    /**
     * 写入方向并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setDirection(double value, GromaWorldContext ctx);

    /**
     * 写入当前位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCurrentPosition(GeoPointEntity value, GromaWorldContext ctx);

    /**
     * 写入行驶速度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTravelSpeed(double value, GromaWorldContext ctx);

    /**
     * 写入当前线路并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCurrentLine(MetroLineEntity value, GromaWorldContext ctx);

    /**
     * 写入是否到达终点站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setArriveTerminalStation(boolean value, GromaWorldContext ctx);
}
