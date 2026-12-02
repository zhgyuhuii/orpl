package com.groma.models.smartplanningapplication.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.CombatIntentAnalyzeAgentGuoLvShuJuTypeOutBO;
import com.groma.models.smartplanningapplication.model.bo.CombatIntentAnalyzeAgentNonKongJudgeOutBO;
import com.groma.models.smartplanningapplication.model.entity.CombatIntentAnalyzeAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import java.lang.String;

/**
 * 作战意图分析智能体 业务过程服务接口
 */
public interface ICombatIntentAnalyzeAgentService {
    /**
     * 过程「分析作战意图」
     */
    GromaProcessTask analyzeCombatIntent(GromaWorldContext ctx, CombatIntentAnalyzeAgentEntity self,
            SessionRecordManagerEntity sessionRecordManager, String wenTiContent,
            String buChongContent, String combatIntentAnalyzeProcedure, String huiHuaId,
            String combatIntentResult);

    /**
     * 过程「过滤数据类型」
     */
    CombatIntentAnalyzeAgentGuoLvShuJuTypeOutBO guoLvShuJuType(GromaWorldContext ctx,
            CombatIntentAnalyzeAgentEntity self, String shuJuType, boolean guoLv);

    /**
     * 过程「非空判断」
     */
    CombatIntentAnalyzeAgentNonKongJudgeOutBO nonKongJudge(GromaWorldContext ctx,
            CombatIntentAnalyzeAgentEntity self, String textValue, boolean judgeResult);
}
