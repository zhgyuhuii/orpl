package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.SectionWithTrain2Entity;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;

/**
 * 对象类型可变契约（方圆对象类型原名：线路与列车；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "0320b84f44344951a936220ffd518380",
        zhName = "线路与列车",
        kind = "TYPE_API"
)
public interface ILineWithTrainEntity extends LineWithTrainReadOnly {
    /**
     * 写入地铁线路并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setMetroLine(MetroLineEntity value, GromaWorldContext ctx);

    /**
     * 写入列车并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTrain(TrainEntity value, GromaWorldContext ctx);

    /**
     * 写入当前停靠关联并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCurrentParkedRelation(StationWithParkedTrainEntity value, GromaWorldContext ctx);

    /**
     * 写入当前线路里程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCurrentLineMileage(double value, GromaWorldContext ctx);

    /**
     * 写入当前行驶关联并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCurrentRunningRelation(SectionWithTrain2Entity value, GromaWorldContext ctx);

    /**
     * 写入是否到达终点站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setArriveTerminalStation(boolean value, GromaWorldContext ctx);
}
