package com.groma.models.smartplanningapplication.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.AgentServiceCreateHuiHuaOutBO;
import com.groma.models.smartplanningapplication.model.bo.SmartPlanningAppSceneFaQiSmartPlanningHuiHuaOutBO;
import com.groma.models.smartplanningapplication.model.bo.SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoOutBO;
import com.groma.models.smartplanningapplication.model.entity.AgentfwEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningAppSceneEntity;
import com.groma.models.smartplanningapplication.service.IAgentfwService;
import com.groma.models.smartplanningapplication.service.ISmartPlanningAppSceneService;
import java.lang.Override;
import java.lang.String;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * 智能筹划应用场景 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class SmartPlanningAppSceneServiceImpl implements ISmartPlanningAppSceneService {
    private final IAgentfwService agentfwService;

    public SmartPlanningAppSceneServiceImpl(@Lazy IAgentfwService agentfwService) {
        this.agentfwService = agentfwService;
    }

    @Override
    public SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoOutBO fetchCombatIntentJiQingBaoInfo(
            GromaWorldContext ctx, SmartPlanningAppSceneEntity self, String yiTu,
            String qingQiuWenZi, String yueShu, String bingLi, String diFangQingBao) {
        // @GromaUserCode-START ["c1cd44f6445740bf98e7d5e528e62bc3"]
        // 过程「获取作战意图及情报信息」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["c1cd44f6445740bf98e7d5e528e62bc3"]

        String __out0 = null;
        String __out1 = null;
         {
            // 拼接文本（text.splicingText） 文本1 = 意图; 文本2 = 兵力; 文本3 = 约束;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out0 = r;
        }
         {
            // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本3 = 敌方情报; 写出: 结果文本 → 请求文字;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out1 = r;
            qingQiuWenZi = r;
        }
        return new SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoOutBO(true, qingQiuWenZi);
    }

    @Override
    public SmartPlanningAppSceneFaQiSmartPlanningHuiHuaOutBO faQiSmartPlanningHuiHua(
            GromaWorldContext ctx, SmartPlanningAppSceneEntity self, String huiHua) {
        // @GromaUserCode-START ["3KzRbQVjm5pJADHZbue"]
        // 过程「发起智能筹划会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["3KzRbQVjm5pJADHZbue"]

        AgentfwEntity agentService = null;
        String gongZuoPath = "D:\\\\frq\\\\afsim";
        AgentServiceCreateHuiHuaOutBO __res0 = null;
        __res0 = this.agentfwService.createHuiHua(ctx, agentService, "", "", gongZuoPath, "", "");
        if (!__res0.isSucceeded()) {
            return new com.groma.models.smartplanningapplication.model.bo.SmartPlanningAppSceneFaQiSmartPlanningHuiHuaOutBO(false, "");
        }
        huiHua = __res0.getSessionId();
        return new SmartPlanningAppSceneFaQiSmartPlanningHuiHuaOutBO(true, huiHua);
    }
}
