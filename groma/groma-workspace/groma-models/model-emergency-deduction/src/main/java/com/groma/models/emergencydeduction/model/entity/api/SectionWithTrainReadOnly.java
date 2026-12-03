package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.enums.SectionXiangDuiStationDePositionEnum;
import com.groma.models.emergencydeduction.model.enums.StationXiangDuiSectionDePositionEnum;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取区间与车站，编译期禁止误调写 Setter
 */
public interface SectionWithTrainReadOnly {
    String getInstanceId();

    /**
     * 区间
     */
    MetroSectionEntity getSection();

    /**
     * 车站
     */
    StationEntity getStation();

    /**
     * 区间相对车站的位置
     */
    SectionXiangDuiStationDePositionEnum getSectionXiangDuiStationDePosition();

    /**
     * 车站相对区间的位置
     */
    StationXiangDuiSectionDePositionEnum getStationXiangDuiSectionDePosition();

    /**
     * 本步过水量
     */
    double getStepFlowVolume();

    /**
     * 连接处底高程
     */
    double getJunctionFloorElevation();

    /**
     * 有效过水宽度
     */
    double getEffectiveFlowWidth();

    /**
     * 当前过水流量
     */
    double getCurrentFlowRate();

    /**
     * 水流系数
     */
    double getFlowCoeff();
}
