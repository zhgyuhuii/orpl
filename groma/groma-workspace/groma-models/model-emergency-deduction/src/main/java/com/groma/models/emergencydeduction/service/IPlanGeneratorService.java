package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.PlanGeneratorEntity;

/**
 * 方案生成器 业务过程服务接口
 */
public interface IPlanGeneratorService {
    /**
     * 过程「计算处置时间」
     */
    boolean computeDisposalTime(GromaWorldContext ctx, PlanGeneratorEntity self);

    /**
     * 过程「形成备选响应方案」
     */
    boolean formCandidateResponsePlan(GromaWorldContext ctx, PlanGeneratorEntity self);
}
