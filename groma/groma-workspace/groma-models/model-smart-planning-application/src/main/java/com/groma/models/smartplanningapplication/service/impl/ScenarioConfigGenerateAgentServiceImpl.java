package com.groma.models.smartplanningapplication.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.engine.process.ScenarioConfigGenerateAgentZhiNengGenerateScenarioConfigProcessTask;
import com.groma.models.smartplanningapplication.model.bo.ScenarioConfigGenerateAgentGuoLvShuJuTypeOutBO;
import com.groma.models.smartplanningapplication.model.bo.ScenarioConfigGenerateAgentNonKongJudgeOutBO;
import com.groma.models.smartplanningapplication.model.entity.ScenarioConfigGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import com.groma.models.smartplanningapplication.service.IScenarioConfigGenerateAgentService;
import java.lang.Override;
import java.lang.String;
import org.springframework.stereotype.Service;

/**
 * 想定配置生成智能体 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class ScenarioConfigGenerateAgentServiceImpl implements IScenarioConfigGenerateAgentService {
    @Override
    public GromaProcessTask zhiNengGenerateScenarioConfig(GromaWorldContext ctx,
            ScenarioConfigGenerateAgentEntity self, SessionRecordManagerEntity sessionRecordManager,
            String combatPlan, String shuChuContent, String huiHuaId, String scenarioConfigResult,
            String buChongContent) {
        // @GromaUserCode-START ["YzjlbNNR3MJuuOext8I"]
        // 过程「智能生成想定配置」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["YzjlbNNR3MJuuOext8I"]

        GromaProcessTask task = new ScenarioConfigGenerateAgentZhiNengGenerateScenarioConfigProcessTask(ctx, self, sessionRecordManager, combatPlan, shuChuContent, huiHuaId, scenarioConfigResult, buChongContent);
        ctx.launch(task);
        return task;
    }

    @Override
    public ScenarioConfigGenerateAgentGuoLvShuJuTypeOutBO guoLvShuJuType(GromaWorldContext ctx,
            ScenarioConfigGenerateAgentEntity self, String shuJuType, boolean guoLv) {
        // @GromaUserCode-START ["269dca64d8b04b2daa6597bf50d478b2"]
        // 过程「过滤数据类型」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["269dca64d8b04b2daa6597bf50d478b2"]

        // --- 编译转译自画布过程代码 (原始行数: 6) ---
        String data = (String) shuJuType;
        Boolean result = false;
        if (data.contains("request") || data.contains("result") || data.contains("done")) {
            result = true;
        }
        guoLv = result;
        return new ScenarioConfigGenerateAgentGuoLvShuJuTypeOutBO(true, guoLv);
    }

    @Override
    public ScenarioConfigGenerateAgentNonKongJudgeOutBO nonKongJudge(GromaWorldContext ctx,
            ScenarioConfigGenerateAgentEntity self, String textValue, boolean judgeResult) {
        // @GromaUserCode-START ["bd5cff1ad4844665baacf62e59c5d4b4"]
        // 过程「非空判断」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["bd5cff1ad4844665baacf62e59c5d4b4"]

        // --- 编译转译自画布过程代码 (原始行数: 6) ---
        String data = (String) textValue;
        Boolean result = false;
        if (data == null || data.isBlank()) {
            result = true;
        }
        judgeResult = result;
        return new ScenarioConfigGenerateAgentNonKongJudgeOutBO(true, judgeResult);
    }
}
