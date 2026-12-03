package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.DisposalPlanEntity;
import com.groma.models.emergencydeduction.model.enums.TaskStateEnum;

/**
 * 对象类型可变契约（方圆对象类型原名：方案执行器；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "UrnMgdozR6U0RD16t7e",
        zhName = "方案执行器",
        kind = "TYPE_API"
)
public interface IPlanExecutorEntity extends PlanExecutorReadOnly {
    /**
     * 写入在行方案并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setActivePlan(DisposalPlanEntity value, GromaWorldContext ctx);

    /**
     * 写入当前方案阶段并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCurrentPlanStage(TaskStateEnum value, GromaWorldContext ctx);

    /**
     * 写入实际下达时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setActualIssueTime(double value, GromaWorldContext ctx);

    /**
     * 写入实际生效时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setActualEffectiveTime(double value, GromaWorldContext ctx);
}
