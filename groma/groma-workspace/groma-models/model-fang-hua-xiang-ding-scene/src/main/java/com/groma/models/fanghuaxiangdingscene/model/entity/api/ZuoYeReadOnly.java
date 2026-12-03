package com.groma.models.fanghuaxiangdingscene.model.entity.api;

import com.groma.models.fanghuaxiangdingscene.model.entity.PlanEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity;
import com.groma.models.fanghuaxiangdingscene.model.enums.ZuoYeStageEnum;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取作业，编译期禁止误调写 Setter
 */
public interface ZuoYeReadOnly {
    String getInstanceId();

    /**
     * 作业任务
     */
    ZuoYeTaskEntity getZuoYeTask();

    /**
     * 情况判断
     */
    String getDecisionJudge();

    /**
     * 方案
     */
    PlanEntity getPlan();

    /**
     * 决心报告
     */
    String getJueXinBaoGao();

    /**
     * 分数
     */
    String getPeopleCount();

    /**
     * 评语
     */
    String getPingYu();

    /**
     * 当前阶段
     */
    ZuoYeStageEnum getCurrentStage();
}
