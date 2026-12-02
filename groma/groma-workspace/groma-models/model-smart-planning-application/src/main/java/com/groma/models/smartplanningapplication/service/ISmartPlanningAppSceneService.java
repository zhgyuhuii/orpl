package com.groma.models.smartplanningapplication.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.SmartPlanningAppSceneFaQiSmartPlanningHuiHuaOutBO;
import com.groma.models.smartplanningapplication.model.bo.SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoOutBO;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningAppSceneEntity;
import java.lang.String;

/**
 * 智能筹划应用场景 业务过程服务接口
 */
public interface ISmartPlanningAppSceneService {
    /**
     * 过程「获取作战意图及情报信息」
     */
    SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoOutBO fetchCombatIntentJiQingBaoInfo(
            GromaWorldContext ctx, SmartPlanningAppSceneEntity self, String yiTu,
            String qingQiuWenZi, String yueShu, String bingLi, String diFangQingBao);

    /**
     * 过程「发起智能筹划会话」
     */
    SmartPlanningAppSceneFaQiSmartPlanningHuiHuaOutBO faQiSmartPlanningHuiHua(GromaWorldContext ctx,
            SmartPlanningAppSceneEntity self, String huiHua);
}
