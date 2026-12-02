package com.groma.models.smartplanningapplication.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.engine.process.CombatPlanGenerateAgentGenerateCombatPlanProcessTask;
import com.groma.models.smartplanningapplication.engine.process.CombatPlanGenerateAgentSaveZuoZhanShuJuProcessTask;
import com.groma.models.smartplanningapplication.model.bo.CombatPlanGenerateAgentGuoLvShuJuTypeOutBO;
import com.groma.models.smartplanningapplication.model.bo.CombatPlanGenerateAgentNonKongJudgeOutBO;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import com.groma.models.smartplanningapplication.service.ICombatPlanGenerateAgentService;
import java.lang.Override;
import java.lang.String;
import org.springframework.stereotype.Service;

/**
 * 作战计划生成智能体 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class CombatPlanGenerateAgentServiceImpl implements ICombatPlanGenerateAgentService {
    @Override
    public GromaProcessTask generateCombatPlan(GromaWorldContext ctx,
            CombatPlanGenerateAgentEntity self, SessionRecordManagerEntity sessionRecordManager,
            String zuoZhanMingLingResult, String combatPlanGenerateProcedure, String huiHuaId,
            String combatPlan, String buChongContent,
            SmartPlanningSituationMapEntity smartPlanningSituationMap) {
        // @GromaUserCode-START ["GFrbZ5S88IaxcXiB7iw"]
        // 过程「生成作战计划」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["GFrbZ5S88IaxcXiB7iw"]

        GromaProcessTask task = new CombatPlanGenerateAgentGenerateCombatPlanProcessTask(ctx, self, sessionRecordManager, zuoZhanMingLingResult, combatPlanGenerateProcedure, huiHuaId, combatPlan, buChongContent, smartPlanningSituationMap);
        ctx.launch(task);
        return task;
    }

    @Override
    public GromaProcessTask saveZuoZhanShuJu(GromaWorldContext ctx,
            CombatPlanGenerateAgentEntity self, String huiHuaId) {
        // @GromaUserCode-START ["890d8497b7514b23ac97960308f72d79"]
        // 过程「保存作战数据」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["890d8497b7514b23ac97960308f72d79"]

        GromaProcessTask task = new CombatPlanGenerateAgentSaveZuoZhanShuJuProcessTask(ctx, self, huiHuaId);
        ctx.launch(task);
        return task;
    }

    @Override
    public CombatPlanGenerateAgentNonKongJudgeOutBO nonKongJudge(GromaWorldContext ctx,
            CombatPlanGenerateAgentEntity self, String textValue, boolean judgeResult) {
        // @GromaUserCode-START ["7181cfbba0994e38b1aae0e2b329eeba"]
        // 过程「非空判断」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["7181cfbba0994e38b1aae0e2b329eeba"]

        // --- 编译转译自画布过程代码 (原始行数: 6) ---
        String data = (String) textValue;
        Boolean result = false;
        if (data == null || data.isBlank()) {
            result = true;
        }
        judgeResult = result;
        return new CombatPlanGenerateAgentNonKongJudgeOutBO(true, judgeResult);
    }

    @Override
    public CombatPlanGenerateAgentGuoLvShuJuTypeOutBO guoLvShuJuType(GromaWorldContext ctx,
            CombatPlanGenerateAgentEntity self, String shuJuType, boolean guoLv) {
        // @GromaUserCode-START ["bIk0sJhqlVDRdOdjGGT"]
        // 过程「过滤数据类型」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["bIk0sJhqlVDRdOdjGGT"]

        // --- 编译转译自画布过程代码 (原始行数: 6) ---
        String data = (String) shuJuType;
        Boolean result = false;
        if (data.contains("request") || data.contains("result") || data.contains("done")) {
            result = true;
        }
        guoLv = result;
        return new CombatPlanGenerateAgentGuoLvShuJuTypeOutBO(true, guoLv);
    }
}
