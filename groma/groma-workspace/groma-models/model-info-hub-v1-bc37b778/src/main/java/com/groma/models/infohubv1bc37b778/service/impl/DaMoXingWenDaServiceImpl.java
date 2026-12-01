package com.groma.models.infohubv1bc37b778.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.engine.process.DaMoXingWenDaExecuteHuiDaProcessTask;
import com.groma.models.infohubv1bc37b778.model.entity.DaMoXingWenDaEntity;
import com.groma.models.infohubv1bc37b778.service.IDaMoXingWenDaService;
import java.lang.Override;
import java.lang.String;
import org.springframework.stereotype.Service;

/**
 * 大模型问答 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class DaMoXingWenDaServiceImpl implements IDaMoXingWenDaService {
    @Override
    public GromaProcessTask executeHuiDa(GromaWorldContext ctx, DaMoXingWenDaEntity self,
            String moXing, String daAn, String wenTi) {
        // @GromaUserCode-START ["Xl1Y1baM4dWqqn2Co5y"]
        // 过程「执行回答」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["Xl1Y1baM4dWqqn2Co5y"]

        GromaProcessTask task = new DaMoXingWenDaExecuteHuiDaProcessTask(ctx, self, moXing, daAn, wenTi);
        ctx.launch(task);
        return task;
    }
}
