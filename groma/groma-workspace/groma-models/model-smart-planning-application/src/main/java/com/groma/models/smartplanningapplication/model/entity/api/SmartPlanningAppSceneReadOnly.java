package com.groma.models.smartplanningapplication.model.entity.api;

import com.groma.models.smartplanningapplication.model.entity.CombatIntentAnalyzeAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.ScenarioConfigGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取智能筹划应用场景，编译期禁止误调写 Setter
 */
public interface SmartPlanningAppSceneReadOnly {
    String getInstanceId();

    /**
     * 我方意图
     */
    String getWoFangYiTu();

    /**
     * 我方可用兵力
     */
    String getWoFangAvailableBingLi();

    /**
     * 约束
     */
    String getYueShu();

    /**
     * 作战意图及情报信息
     */
    String getCombatIntentJiQingBaoInfo();

    /**
     * 智能筹划会话
     */
    String getSmartPlanningHuiHua();

    /**
     * 分析作战意图智能体
     */
    CombatIntentAnalyzeAgentEntity getAnalyzeCombatIntentAgent();

    /**
     * 想定配置生成过程
     */
    String getScenarioConfigGenerateProcedure();

    /**
     * 生成作战计划智能体
     */
    CombatPlanGenerateAgentEntity getGenerateCombatPlanAgent();

    /**
     * 生成想定配置智能体
     */
    ScenarioConfigGenerateAgentEntity getGenerateScenarioConfigAgent();

    /**
     * 作战意图分析过程
     */
    String getCombatIntentAnalyzeProcedure();

    /**
     * 作战计划生成过程
     */
    String getCombatPlanGenerateProcedure();

    /**
     * 作战意图分析结果
     */
    String getCombatIntentAnalyzeResult();

    /**
     * 作战计划生成结果
     */
    String getCombatPlanGenerateResult();

    /**
     * 想定配置结果
     */
    String getScenarioConfigResult();

    /**
     * 敌方情报
     */
    String getDiFangQingBao();

    /**
     * 作战意图补充内容
     */
    String getCombatIntentBuChongContent();

    /**
     * 作战计划补充内容
     */
    String getCombatPlanBuChongContent();

    /**
     * 想定生成补充内容
     */
    String getXiangDingGenerateBuChongContent();

    /**
     * 智能筹划态势地图
     */
    SmartPlanningSituationMapEntity getSmartPlanningSituationMap();

    /**
     * 会话记录管理
     */
    SessionRecordManagerEntity getSessionRecordManager();
}
