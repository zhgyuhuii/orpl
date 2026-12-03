package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.GeoRouteEntity;
import com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum;
import com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：地铁区间；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "ePti21Ff4NoXX0BEFnG",
        zhName = "地铁区间",
        kind = "TYPE_API"
)
public interface IMetroSectionEntity extends MetroSectionReadOnly {
    /**
     * 写入长度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setLength(double value, GromaWorldContext ctx);

    /**
     * 写入等效储水宽度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setEquivalentStorageWidth(double value, GromaWorldContext ctx);

    /**
     * 写入危险水深并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setDangerDepth(double value, GromaWorldContext ctx);

    /**
     * 写入迫停水深并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setForcedStopDepth(double value, GromaWorldContext ctx);

    /**
     * 写入积水量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setWaterVolume(double value, GromaWorldContext ctx);

    /**
     * 写入代表性水深并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setRepresentativeDepth(double value, GromaWorldContext ctx);

    /**
     * 写入是否放行并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setReleaseAllowed(boolean value, GromaWorldContext ctx);

    /**
     * 写入名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setName(String value, GromaWorldContext ctx);

    /**
     * 写入位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setPosition(GeoRouteEntity value, GromaWorldContext ctx);

    /**
     * 写入代表底高程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setRepresentativeFloorElevation(double value, GromaWorldContext ctx);

    /**
     * 写入积水状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setWaterloggingState(WaterloggingStateEnum value, GromaWorldContext ctx);

    /**
     * 写入区间水泵状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setSectionShuiBengState(ShuiBengRunningStateEnum value, GromaWorldContext ctx);

    /**
     * 写入排水额定能力并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setRatedDrainCapacity(double value, GromaWorldContext ctx);
}
