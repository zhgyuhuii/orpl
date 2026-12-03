package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.PlanExecutorEntity;
import com.groma.models.emergencydeduction.service.IPlanExecutorService;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 方案执行器 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class PlanExecutorServiceImpl implements IPlanExecutorService {
    @Override
    public boolean executePlan(GromaWorldContext ctx, PlanExecutorEntity self) {
        // @GromaUserCode-START ["kM2NIf5GDJU9zu4oqLF"]
        // 过程「执行方案」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["kM2NIf5GDJU9zu4oqLF"]

        return true;
    }
}
