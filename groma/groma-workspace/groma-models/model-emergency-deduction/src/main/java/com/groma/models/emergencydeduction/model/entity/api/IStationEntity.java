package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.GeoPointEntity;
import com.groma.models.emergencydeduction.model.enums.FloodWallStateEnum;
import com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum;
import com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：车站；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "evCR8qXNrJwtoje0FEf",
        zhName = "车站",
        kind = "TYPE_API"
)
public interface IStationEntity extends StationReadOnly {
    /**
     * 写入站内积水量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStationWaterVolume(double value, GromaWorldContext ctx);

    /**
     * 写入失效超高阈值并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setFailureThreshold(double value, GromaWorldContext ctx);

    /**
     * 写入失效持续时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setFailureDuration(double value, GromaWorldContext ctx);

    /**
     * 写入挡水墙顶高程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setFloodWallTopElevation(double value, GromaWorldContext ctx);

    /**
     * 写入名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setName(String value, GromaWorldContext ctx);

    /**
     * 写入排水额定能力并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setRatedDrainCapacity(double value, GromaWorldContext ctx);

    /**
     * 写入站内底高程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStationFloorElevation(double value, GromaWorldContext ctx);

    /**
     * 写入等效蓄水面积并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setEquivalentStorageArea(double value, GromaWorldContext ctx);

    /**
     * 写入站内水深并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStationWaterDepth(double value, GromaWorldContext ctx);

    /**
     * 写入疏散能力并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setEvacuationCapacity(double value, GromaWorldContext ctx);

    /**
     * 写入位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setPosition(GeoPointEntity value, GromaWorldContext ctx);

    /**
     * 写入积水状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setWaterloggingState(WaterloggingStateEnum value, GromaWorldContext ctx);

    /**
     * 写入挡水墙状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setFloodWallState(FloodWallStateEnum value, GromaWorldContext ctx);

    /**
     * 写入完好时过水宽度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setIntactFlowWidth(double value, GromaWorldContext ctx);

    /**
     * 写入失效后过水宽度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setFailedFlowWidth(double value, GromaWorldContext ctx);

    /**
     * 写入入口底高程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setInletFloorElevation(double value, GromaWorldContext ctx);

    /**
     * 写入入口流量系数并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setInletFlowCoeff(double value, GromaWorldContext ctx);

    /**
     * 写入超限累计时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setOverlimitDuration(double value, GromaWorldContext ctx);

    /**
     * 写入车站水泵状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStationShuiBengState(ShuiBengRunningStateEnum value, GromaWorldContext ctx);
}
