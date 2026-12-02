package com.groma.models.smartplanningapplication.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.ScenarioConfigGenerateAgentGuoLvShuJuTypeOutBO;
import com.groma.models.smartplanningapplication.model.bo.ScenarioConfigGenerateAgentNonKongJudgeOutBO;
import com.groma.models.smartplanningapplication.model.entity.ScenarioConfigGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import java.lang.String;

/**
 * 想定配置生成智能体 业务过程服务接口
 */
public interface IScenarioConfigGenerateAgentService {
    /**
     * 过程「智能生成想定配置」
     */
    GromaProcessTask zhiNengGenerateScenarioConfig(GromaWorldContext ctx,
            ScenarioConfigGenerateAgentEntity self, SessionRecordManagerEntity sessionRecordManager,
            String combatPlan, String shuChuContent, String huiHuaId, String scenarioConfigResult,
            String buChongContent);

    /**
     * 过程「过滤数据类型」
     */
    ScenarioConfigGenerateAgentGuoLvShuJuTypeOutBO guoLvShuJuType(GromaWorldContext ctx,
            ScenarioConfigGenerateAgentEntity self, String shuJuType, boolean guoLv);

    /**
     * 过程「非空判断」
     */
    ScenarioConfigGenerateAgentNonKongJudgeOutBO nonKongJudge(GromaWorldContext ctx,
            ScenarioConfigGenerateAgentEntity self, String textValue, boolean judgeResult);
}
