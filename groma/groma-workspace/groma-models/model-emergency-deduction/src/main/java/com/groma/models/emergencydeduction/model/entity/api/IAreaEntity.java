package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.GeoRegionEntity;
import com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：区域；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "Ap9lIerPholgB6pZsPK",
        zhName = "区域",
        kind = "TYPE_API"
)
public interface IAreaEntity extends AreaReadOnly {
    /**
     * 写入汇水面积并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCatchmentArea(double value, GromaWorldContext ctx);

    /**
     * 写入径流系数并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setRunoffCoeff(double value, GromaWorldContext ctx);

    /**
     * 写入等效蓄水面积并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setEquivalentStorageArea(double value, GromaWorldContext ctx);

    /**
     * 写入地面高程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setGroundElevation(double value, GromaWorldContext ctx);

    /**
     * 写入地表排水能力并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setSurfaceDrainCapacity(double value, GromaWorldContext ctx);

    /**
     * 写入积水量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setWaterVolume(double value, GromaWorldContext ctx);

    /**
     * 写入积水深度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setWaterDepth(double value, GromaWorldContext ctx);

    /**
     * 写入名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setName(String value, GromaWorldContext ctx);

    /**
     * 写入位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setPosition(GeoRegionEntity value, GromaWorldContext ctx);

    /**
     * 写入积水状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setWaterloggingState(WaterloggingStateEnum value, GromaWorldContext ctx);
}
