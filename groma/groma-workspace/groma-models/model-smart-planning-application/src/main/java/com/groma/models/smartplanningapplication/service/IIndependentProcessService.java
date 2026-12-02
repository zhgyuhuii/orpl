package com.groma.models.smartplanningapplication.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import java.lang.String;

/**
 * 独立过程 业务过程服务接口
 */
public interface IIndependentProcessService {
    /**
     * 过程「保存作战计划数据」
     */
    GromaProcessTask saveCombatPlanShuJu(GromaWorldContext ctx, String huiHuaId);

    /**
     * 过程「航路规划与同步到达算法」
     */
    boolean routePlanningYuSyncArrivalAlgorithm(GromaWorldContext ctx);
}
