package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.SectionYuTrainEntity;

/**
 * 区间与列车 业务过程服务接口
 */
public interface ISectionYuTrainService {
    /**
     * 过程「积水迫停检查」
     */
    GromaProcessTask waterloggingForcedStopJianCha(GromaWorldContext ctx,
            SectionYuTrainEntity self);
}
