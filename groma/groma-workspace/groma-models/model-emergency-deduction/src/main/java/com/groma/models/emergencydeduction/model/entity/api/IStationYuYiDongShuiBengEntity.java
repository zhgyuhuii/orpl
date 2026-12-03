package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.YiDongShuiBengEntity;

/**
 * 对象类型可变契约（方圆对象类型原名：车站与移动水泵；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "6d768fbe4af64230870d4be3b2a2c2f2",
        zhName = "车站与移动水泵",
        kind = "TYPE_API"
)
public interface IStationYuYiDongShuiBengEntity extends StationYuYiDongShuiBengReadOnly {
    /**
     * 写入车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStation(StationEntity value, GromaWorldContext ctx);

    /**
     * 写入移动水泵并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setYiDongShuiBeng(YiDongShuiBengEntity value, GromaWorldContext ctx);
}
