package com.groma.models.calculatoraigoujianmoxing.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;

/**
 * 对象类型可变契约（方圆对象类型原名：地理点位；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "c4998ee1638a4a9ca0029f21d57850d4",
        zhName = "地理点位",
        kind = "TYPE_API"
)
public interface IGeoPointEntity extends GeoPointReadOnly {
    /**
     * 写入经度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setLongitude(double value, GromaWorldContext ctx);

    /**
     * 写入纬度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setLatitude(double value, GromaWorldContext ctx);

    /**
     * 写入高度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setHeight(double value, GromaWorldContext ctx);
}
