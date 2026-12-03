package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.StationYuTrainEntity;

/**
 * 车站与列车 业务过程服务接口
 */
public interface IStationYuTrainService {
    /**
     * 过程「扣车」
     */
    boolean kouChe(GromaWorldContext ctx, StationYuTrainEntity self);

    /**
     * 过程「放行」
     */
    boolean releaseAllowed(GromaWorldContext ctx, StationYuTrainEntity self);
}
