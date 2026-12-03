package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.engine.process.SectionYuTrainWaterloggingForcedStopJianChaProcessTask;
import com.groma.models.emergencydeduction.model.entity.SectionYuTrainEntity;
import com.groma.models.emergencydeduction.service.ISectionYuTrainService;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 区间与列车 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class SectionYuTrainServiceImpl implements ISectionYuTrainService {
    @Override
    public GromaProcessTask waterloggingForcedStopJianCha(GromaWorldContext ctx,
            SectionYuTrainEntity self) {
        // @GromaUserCode-START ["478d650877264457bc15597497fb7e05"]
        // 过程「积水迫停检查」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["478d650877264457bc15597497fb7e05"]

        GromaProcessTask task = new SectionYuTrainWaterloggingForcedStopJianChaProcessTask(ctx, self);
        ctx.launch(task);
        return task;
    }
}
