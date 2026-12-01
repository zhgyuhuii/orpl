package com.groma.models.emergencydeductionbe0c4252.model.entity.api;

import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroLineEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取线路与列车，编译期禁止误调写 Setter
 */
public interface LineWithTrainReadOnly {
    String getInstanceId();

    /**
     * 地铁线路
     */
    MetroLineEntity getMetroLine();

    /**
     * 列车
     */
    TrainEntity getTrain();

    /**
     * 当前停靠关联
     */
    StationYuTrainEntity getCurrentParkedRelation();

    /**
     * 当前线路里程
     */
    double getCurrentLineMileage();

    /**
     * 当前行驶关联
     */
    SectionYuTrainEntity getCurrentRunningRelation();

    /**
     * 是否到达终点站
     */
    boolean isArriveTerminalStation();
}
