package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;

/**
 * 车站与列车 业务过程服务接口
 */
public interface IStationWithParkedTrainService {
    /**
     * 过程「扣车」
     */
    boolean kouChe(GromaWorldContext ctx, StationWithParkedTrainEntity self);

    /**
     * 过程「放行」
     */
    boolean releaseAllowed(GromaWorldContext ctx, StationWithParkedTrainEntity self);
}
