package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.enums.ZhanDianJiaoSeEnum;

/**
 * 对象类型可变契约（方圆对象类型原名：线路与车站；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "aa1646b4532d42a59dfd3a91ffcc88e1",
        zhName = "线路与车站",
        kind = "TYPE_API"
)
public interface ILineWithStationEntity extends LineWithStationReadOnly {
    /**
     * 写入地铁线路并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setMetroLine(MetroLineEntity value, GromaWorldContext ctx);

    /**
     * 写入车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStation(StationEntity value, GromaWorldContext ctx);

    /**
     * 写入线路里程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setLineMileage(double value, GromaWorldContext ctx);

    /**
     * 写入站点序号并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setStationLevel(long value, GromaWorldContext ctx);

    /**
     * 写入站点角色并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setZhanDianJiaoSe(ZhanDianJiaoSeEnum value, GromaWorldContext ctx);
}
