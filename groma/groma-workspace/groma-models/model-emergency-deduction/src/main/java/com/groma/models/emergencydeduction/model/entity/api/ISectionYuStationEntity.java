package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.enums.SectionXiangDuiStationDePositionEnum;
import com.groma.models.emergencydeduction.model.enums.StationXiangDuiSectionDePositionEnum;

/**
 * 对象类型可变契约（方圆对象类型原名：区间与车站；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "10eb08be94324d159d7f239ac80c6b19",
        zhName = "区间与车站",
        kind = "TYPE_API"
)
public interface ISectionYuStationEntity extends SectionYuStationReadOnly {
    /**
     * 写入区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setSection(MetroSectionEntity value, GromaWorldContext ctx);

    /**
     * 写入车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStation(StationEntity value, GromaWorldContext ctx);

    /**
     * 写入区间相对车站的位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setSectionXiangDuiStationDePosition(SectionXiangDuiStationDePositionEnum value,
            GromaWorldContext ctx);

    /**
     * 写入车站相对区间的位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStationXiangDuiSectionDePosition(StationXiangDuiSectionDePositionEnum value,
            GromaWorldContext ctx);

    /**
     * 写入本步过水量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStepFlowVolume(double value, GromaWorldContext ctx);

    /**
     * 写入连接处底高程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setJunctionFloorElevation(double value, GromaWorldContext ctx);

    /**
     * 写入有效过水宽度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setEffectiveFlowWidth(double value, GromaWorldContext ctx);

    /**
     * 写入当前过水流量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCurrentFlowRate(double value, GromaWorldContext ctx);

    /**
     * 写入水流系数并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setFlowCoeff(double value, GromaWorldContext ctx);
}
