package com.groma.models.emergencydeductionbe0c4252.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.Scene1ProcedureMember1ProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.Scene1Entity;
import com.groma.models.emergencydeductionbe0c4252.service.IScene1Service;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 场景1 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class Scene1ServiceImpl implements IScene1Service {
    @Override
    public boolean procedureMember1(GromaWorldContext ctx, Scene1Entity self) {
        // @GromaUserCode-START ["a944e7a39bd345bcb5a86ca9e01c5fc5"]
        // 过程「过程成员1」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["a944e7a39bd345bcb5a86ca9e01c5fc5"]

        return new Scene1ProcedureMember1ProcessTask(ctx, self).startTopLevel();
    }
}
