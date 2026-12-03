package com.groma.models.timeyouguannoguan.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.timeyouguannoguan.engine.process.DefaultSceneSuanZiProcedureProcessTask;
import com.groma.models.timeyouguannoguan.engine.process.DefaultSceneTimeYouGuanProcedureProcessTask;
import com.groma.models.timeyouguannoguan.model.entity.DefaultSceneEntity;
import com.groma.models.timeyouguannoguan.service.IDefaultSceneService;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 默认场景 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class DefaultSceneServiceImpl implements IDefaultSceneService {
    @Override
    public GromaProcessTask timeYouGuanProcedure(GromaWorldContext ctx, DefaultSceneEntity self) {
        // @GromaUserCode-START ["16ecb89b42db4243a0a4bf6e5b66bb01"]
        // 过程「时间有关过程」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["16ecb89b42db4243a0a4bf6e5b66bb01"]

        GromaProcessTask task = new DefaultSceneTimeYouGuanProcedureProcessTask(ctx, self);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean suanZiProcedure(GromaWorldContext ctx, DefaultSceneEntity self) {
        // @GromaUserCode-START ["84b91ffcbdcf4cbc982b2e384d52872e"]
        // 过程「算子过程」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["84b91ffcbdcf4cbc982b2e384d52872e"]

        return new DefaultSceneSuanZiProcedureProcessTask(ctx, self).startTopLevel();
    }
}
