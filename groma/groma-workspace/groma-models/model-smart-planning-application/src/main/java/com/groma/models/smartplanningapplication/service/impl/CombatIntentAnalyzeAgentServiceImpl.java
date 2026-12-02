package com.groma.models.smartplanningapplication.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.engine.process.CombatIntentAnalyzeAgentAnalyzeCombatIntentProcessTask;
import com.groma.models.smartplanningapplication.model.bo.CombatIntentAnalyzeAgentGuoLvShuJuTypeOutBO;
import com.groma.models.smartplanningapplication.model.bo.CombatIntentAnalyzeAgentNonKongJudgeOutBO;
import com.groma.models.smartplanningapplication.model.entity.CombatIntentAnalyzeAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import com.groma.models.smartplanningapplication.service.ICombatIntentAnalyzeAgentService;
import java.lang.Override;
import java.lang.String;
import org.springframework.stereotype.Service;

/**
 * 作战意图分析智能体 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class CombatIntentAnalyzeAgentServiceImpl implements ICombatIntentAnalyzeAgentService {
    @Override
    public GromaProcessTask analyzeCombatIntent(GromaWorldContext ctx,
            CombatIntentAnalyzeAgentEntity self, SessionRecordManagerEntity sessionRecordManager,
            String wenTiContent, String buChongContent, String combatIntentAnalyzeProcedure,
            String huiHuaId, String combatIntentResult) {
        // @GromaUserCode-START ["CtlGDPMSyLoYo7ljKpc"]
        // 过程「分析作战意图」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["CtlGDPMSyLoYo7ljKpc"]

        GromaProcessTask task = new CombatIntentAnalyzeAgentAnalyzeCombatIntentProcessTask(ctx, self, sessionRecordManager, wenTiContent, buChongContent, combatIntentAnalyzeProcedure, huiHuaId, combatIntentResult);
        ctx.launch(task);
        return task;
    }

    @Override
    public CombatIntentAnalyzeAgentGuoLvShuJuTypeOutBO guoLvShuJuType(GromaWorldContext ctx,
            CombatIntentAnalyzeAgentEntity self, String shuJuType, boolean guoLv) {
        // @GromaUserCode-START ["Et6agC23COkJj06kUMt"]
        // 过程「过滤数据类型」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["Et6agC23COkJj06kUMt"]

        // --- 编译转译自画布过程代码 (原始行数: 6) ---
        String data = (String) shuJuType;
        Boolean result = false;
        if (data.contains("request") || data.contains("result") || data.contains("done")) {
            result = true;
        }
        guoLv = result;
        return new CombatIntentAnalyzeAgentGuoLvShuJuTypeOutBO(true, guoLv);
    }

    @Override
    public CombatIntentAnalyzeAgentNonKongJudgeOutBO nonKongJudge(GromaWorldContext ctx,
            CombatIntentAnalyzeAgentEntity self, String textValue, boolean judgeResult) {
        // @GromaUserCode-START ["e1ba4f783dc042a0b11c8731a1b67cc4"]
        // 过程「非空判断」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["e1ba4f783dc042a0b11c8731a1b67cc4"]

        // --- 编译转译自画布过程代码 (原始行数: 6) ---
        String data = (String) textValue;
        Boolean result = false;
        if (data == null || data.isBlank()) {
            result = true;
        }
        judgeResult = result;
        return new CombatIntentAnalyzeAgentNonKongJudgeOutBO(true, judgeResult);
    }
}
