package com.groma.models.fanghuaxiangdingscene.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.entity.PlanEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity;
import com.groma.models.fanghuaxiangdingscene.model.enums.ZuoYeStageEnum;
import java.lang.String;

/**
 * 对象类型可变契约（方圆对象类型原名：作业；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "294df7141f2f4bed992cf17dae116637",
        zhName = "作业",
        kind = "TYPE_API"
)
public interface IZuoYeEntity extends ZuoYeReadOnly {
    /**
     * 写入作业任务并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setZuoYeTask(ZuoYeTaskEntity value, GromaWorldContext ctx);

    /**
     * 写入情况判断并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setDecisionJudge(String value, GromaWorldContext ctx);

    /**
     * 写入方案并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setPlan(PlanEntity value, GromaWorldContext ctx);

    /**
     * 写入决心报告并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setJueXinBaoGao(String value, GromaWorldContext ctx);

    /**
     * 写入分数并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setPeopleCount(String value, GromaWorldContext ctx);

    /**
     * 写入评语并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setPingYu(String value, GromaWorldContext ctx);

    /**
     * 写入当前阶段并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCurrentStage(ZuoYeStageEnum value, GromaWorldContext ctx);
}
