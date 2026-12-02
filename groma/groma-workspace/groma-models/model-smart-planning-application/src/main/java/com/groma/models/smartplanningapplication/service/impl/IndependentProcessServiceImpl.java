package com.groma.models.smartplanningapplication.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.engine.process.SaveCombatPlanShuJuProcessTask;
import com.groma.models.smartplanningapplication.service.IIndependentProcessService;
import java.lang.Override;
import java.lang.String;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 独立过程 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class IndependentProcessServiceImpl implements IIndependentProcessService {
    @Override
    public GromaProcessTask saveCombatPlanShuJu(GromaWorldContext ctx, String huiHuaId) {
        // @GromaUserCode-START ["e0e0a1b5ead840a9a0b3442468bbc4a8"]
        // 过程「保存作战计划数据」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["e0e0a1b5ead840a9a0b3442468bbc4a8"]

        GromaProcessTask task = new SaveCombatPlanShuJuProcessTask(ctx, huiHuaId);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean routePlanningYuSyncArrivalAlgorithm(GromaWorldContext ctx) {
        // @GromaUserCode-START ["b094d31f83d44a2886a714bd999e414e"]
        // 过程「航路规划与同步到达算法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["b094d31f83d44a2886a714bd999e414e"]

        Map<String, Object> __scriptIn = new LinkedHashMap<>();
        Map<String, Object> __scriptOut = ctx.invokeExternalScriptWithIo("routePlanningYuSyncArrivalAlgorithm_b094d31f.py", "b094d31f83d44a2886a714bd999e414e", __scriptIn);
        return true;
    }
}
