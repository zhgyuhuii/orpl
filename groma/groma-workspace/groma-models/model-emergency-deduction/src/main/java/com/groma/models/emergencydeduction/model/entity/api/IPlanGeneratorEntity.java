package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.AreaEntity;
import com.groma.models.emergencydeduction.model.entity.DisposalPlanEntity;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.RainfallEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import java.util.List;

/**
 * 对象类型可变契约（方圆对象类型原名：方案生成器；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "Ixg8yNnjX5kMBXtkNHq",
        zhName = "方案生成器",
        kind = "TYPE_API"
)
public interface IPlanGeneratorEntity extends PlanGeneratorReadOnly {
    /**
     * 写入备选方案列表并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCandidatePlanList(List<DisposalPlanEntity> value, GromaWorldContext ctx);

    /**
     * 写入降雨并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setRainfall(RainfallEntity value, GromaWorldContext ctx);

    /**
     * 写入地面积水区并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setSurfaceWaterloggingArea(AreaEntity value, GromaWorldContext ctx);

    /**
     * 写入挡水墙并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setFloodWall(StationEntity value, GromaWorldContext ctx);

    /**
     * 写入地铁区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setMetroSection(MetroSectionEntity value, GromaWorldContext ctx);

    /**
     * 写入列车并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTrain(TrainEntity value, GromaWorldContext ctx);
}
