package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;

/**
 * 对象类型可变契约（方圆对象类型原名：线路与区间；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "fa64a4c407624ad38071946811136c6e",
        zhName = "线路与区间",
        kind = "TYPE_API"
)
public interface ILineWithSectionEntity extends LineWithSectionReadOnly {
    /**
     * 写入地铁线路并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setMetroLine(MetroLineEntity value, GromaWorldContext ctx);

    /**
     * 写入地铁区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setMetroSection(MetroSectionEntity value, GromaWorldContext ctx);

    /**
     * 写入区间起点里程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setSectionStartMileage(double value, GromaWorldContext ctx);

    /**
     * 写入区间终点里程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setSectionEndMileage(double value, GromaWorldContext ctx);
}
