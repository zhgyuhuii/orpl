package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeduction.service.IStationYuTrainService;
import java.lang.Boolean;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 车站与列车 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class StationYuTrainServiceImpl implements IStationYuTrainService {
    @Override
    public boolean kouChe(GromaWorldContext ctx, StationYuTrainEntity self) {
        // @GromaUserCode-START ["6f6095c3e0fa4b94a0a9b699b95ce0f3"]
        // 过程「扣车」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["6f6095c3e0fa4b94a0a9b699b95ce0f3"]

        boolean notDepartureAllowed = false;
        Boolean __out0 = null;
         {
            // 赋值（assignment.assign） a = 不允许离站; 写出: b → 本对象.离站是否允许;
            boolean v0 = notDepartureAllowed;
            boolean r = v0;
            __out0 = r;
            self.setDepartureAllowed(r, ctx);
        }
        return true;
    }

    @Override
    public boolean releaseAllowed(GromaWorldContext ctx, StationYuTrainEntity self) {
        // @GromaUserCode-START ["3c81f8d5776341a2bf5d58248f70dbc2"]
        // 过程「放行」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["3c81f8d5776341a2bf5d58248f70dbc2"]

        boolean departureAllowed = true;
        Boolean __out0 = null;
         {
            // 赋值（assignment.assign） a = 允许离站; 写出: b → 本对象.离站是否允许;
            boolean v0 = departureAllowed;
            boolean r = v0;
            __out0 = r;
            self.setDepartureAllowed(r, ctx);
        }
        return true;
    }
}
