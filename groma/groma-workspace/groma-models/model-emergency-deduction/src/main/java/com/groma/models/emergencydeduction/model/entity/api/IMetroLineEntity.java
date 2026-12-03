package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：地铁线路；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "212361c29e6a4b8ba0e465f794bbf402",
        zhName = "地铁线路",
        kind = "TYPE_API"
)
public interface IMetroLineEntity extends MetroLineReadOnly {
    /**
     * 写入线路名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setLineName(String value, GromaWorldContext ctx);

    /**
     * 写入起点里程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStartMileage(double value, GromaWorldContext ctx);

    /**
     * 写入终点里程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setEndMileage(double value, GromaWorldContext ctx);

    /**
     * 写入沿里程增大方向并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setAlongIncreasingMileage(boolean value, GromaWorldContext ctx);
}
