package com.groma.models.smartplanningapplication.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.CombatPlanGenerateAgentGuoLvShuJuTypeOutBO;
import com.groma.models.smartplanningapplication.model.bo.CombatPlanGenerateAgentNonKongJudgeOutBO;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import java.lang.String;

/**
 * 作战计划生成智能体 业务过程服务接口
 */
public interface ICombatPlanGenerateAgentService {
    /**
     * 过程「生成作战计划」
     */
    GromaProcessTask generateCombatPlan(GromaWorldContext ctx, CombatPlanGenerateAgentEntity self,
            SessionRecordManagerEntity sessionRecordManager, String zuoZhanMingLingResult,
            String combatPlanGenerateProcedure, String huiHuaId, String combatPlan,
            String buChongContent, SmartPlanningSituationMapEntity smartPlanningSituationMap);

    /**
     * 过程「保存作战数据」
     */
    GromaProcessTask saveZuoZhanShuJu(GromaWorldContext ctx, CombatPlanGenerateAgentEntity self,
            String huiHuaId);

    /**
     * 过程「非空判断」
     */
    CombatPlanGenerateAgentNonKongJudgeOutBO nonKongJudge(GromaWorldContext ctx,
            CombatPlanGenerateAgentEntity self, String textValue, boolean judgeResult);

    /**
     * 过程「过滤数据类型」
     */
    CombatPlanGenerateAgentGuoLvShuJuTypeOutBO guoLvShuJuType(GromaWorldContext ctx,
            CombatPlanGenerateAgentEntity self, String shuJuType, boolean guoLv);
}
