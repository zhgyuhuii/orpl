package com.groma.models.smartplanningapplication.service;

import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppAnalyzeCombatIntentReqDTO;
import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppFetchCombatIntentJiQingBaoInfoReqDTO;
import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppGenerateCombatPlanReqDTO;
import com.groma.models.smartplanningapplication.model.dto.SmartPlanningAppZhiNengGenerateScenarioConfigReqDTO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppAnalyzeCombatIntentRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppFaQiSmartPlanningHuiHuaRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppFetchCombatIntentJiQingBaoInfoRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppGenerateCombatPlanRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppZhanShiCombatPlanRespVO;
import com.groma.models.smartplanningapplication.model.vo.SmartPlanningAppZhiNengGenerateScenarioConfigRespVO;
import java.lang.String;

/**
 * 场景「智能筹划应用场景」业务编排服务接口
 */
public interface ISmartPlanningAppSceneOrchestratorService {
    SmartPlanningAppFetchCombatIntentJiQingBaoInfoRespVO fetchCombatIntentJiQingBaoInfo(
            String sessionId, SmartPlanningAppFetchCombatIntentJiQingBaoInfoReqDTO req);

    SmartPlanningAppFaQiSmartPlanningHuiHuaRespVO faQiSmartPlanningHuiHua(String sessionId);

    SmartPlanningAppAnalyzeCombatIntentRespVO analyzeCombatIntent(String sessionId,
            SmartPlanningAppAnalyzeCombatIntentReqDTO req);

    SmartPlanningAppGenerateCombatPlanRespVO generateCombatPlan(String sessionId,
            SmartPlanningAppGenerateCombatPlanReqDTO req);

    SmartPlanningAppZhiNengGenerateScenarioConfigRespVO zhiNengGenerateScenarioConfig(
            String sessionId, SmartPlanningAppZhiNengGenerateScenarioConfigReqDTO req);

    SmartPlanningAppZhanShiCombatPlanRespVO zhanShiCombatPlan(String sessionId);
}
