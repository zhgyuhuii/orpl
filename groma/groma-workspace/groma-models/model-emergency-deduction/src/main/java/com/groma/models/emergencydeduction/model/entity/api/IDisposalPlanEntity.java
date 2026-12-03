package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：处置方案；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "tC68Fd9LVtosk0k99dh",
        zhName = "处置方案",
        kind = "TYPE_API"
)
public interface IDisposalPlanEntity extends DisposalPlanReadOnly {
    /**
     * 写入方案编号并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setPlanCode(String value, GromaWorldContext ctx);

    /**
     * 写入方案名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setPlanName(String value, GromaWorldContext ctx);

    /**
     * 写入关联列车并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setAssociatedTrain(TrainEntity value, GromaWorldContext ctx);

    /**
     * 写入列车通过所需时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setTrainPassTime(double value, GromaWorldContext ctx);

    /**
     * 写入停运下达时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setSuspensionIssueTime(double value, GromaWorldContext ctx);

    /**
     * 写入停止放行时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setReleaseStopTime(double value, GromaWorldContext ctx);
}
