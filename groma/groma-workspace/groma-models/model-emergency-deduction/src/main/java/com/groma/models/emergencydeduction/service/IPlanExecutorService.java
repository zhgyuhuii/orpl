package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.PlanExecutorEntity;

/**
 * 方案执行器 业务过程服务接口
 */
public interface IPlanExecutorService {
    /**
     * 过程「执行方案」
     */
    boolean executePlan(GromaWorldContext ctx, PlanExecutorEntity self);
}
