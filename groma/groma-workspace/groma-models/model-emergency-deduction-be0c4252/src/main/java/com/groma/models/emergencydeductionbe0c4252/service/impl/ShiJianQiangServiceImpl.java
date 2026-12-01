package com.groma.models.emergencydeductionbe0c4252.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShiJianQiangZhuanHuanJsonProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianQiangEntity;
import com.groma.models.emergencydeductionbe0c4252.service.IShiJianQiangService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 事件墙 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class ShiJianQiangServiceImpl implements IShiJianQiangService {
    @Override
    public boolean zhuanHuanJson(GromaWorldContext ctx, ShiJianQiangEntity self,
            List<ShiJianEntity> shiJianList, String text) {
        // @GromaUserCode-START ["WgK8PvOdlWTIEGBJmhY"]
        // 过程「转换JSON」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["WgK8PvOdlWTIEGBJmhY"]

        return new ShiJianQiangZhuanHuanJsonProcessTask(ctx, self, shiJianList, text).startTopLevel();
    }
}
