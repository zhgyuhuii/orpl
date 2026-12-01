package com.groma.models.emergencydeductionbe0c4252.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.DaYinDaYinProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.DaYinEntity;
import com.groma.models.emergencydeductionbe0c4252.service.IDaYinService;
import java.lang.Override;
import java.lang.String;
import org.springframework.stereotype.Service;

/**
 * 打印 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class DaYinServiceImpl implements IDaYinService {
    @Override
    public boolean daYin(GromaWorldContext ctx, DaYinEntity self, String shuRuContent) {
        // @GromaUserCode-START ["b2b2a3b6e5de4dcf92a3b27d5cbd8f4a"]
        // 过程「打印」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["b2b2a3b6e5de4dcf92a3b27d5cbd8f4a"]

        return new DaYinDaYinProcessTask(ctx, self, shuRuContent).startTopLevel();
    }
}
