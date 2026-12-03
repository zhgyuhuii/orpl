package com.groma.models.calculatoraigoujianmoxing.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.entity.GeoPointEntity;
import java.util.List;

/**
 * 对象类型可变契约（方圆对象类型原名：地理路线；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "3e8a3fd5eea84ed5a3a97e97cfbf8b21",
        zhName = "地理路线",
        kind = "TYPE_API"
)
public interface IGeoRouteEntity extends GeoRouteReadOnly {
    /**
     * 写入坐标组并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCoordinateGroup(List<GeoPointEntity> value, GromaWorldContext ctx);
}
