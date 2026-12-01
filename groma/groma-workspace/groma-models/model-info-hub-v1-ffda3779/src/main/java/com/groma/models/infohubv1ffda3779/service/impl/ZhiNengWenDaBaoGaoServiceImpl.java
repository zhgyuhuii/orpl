package com.groma.models.infohubv1ffda3779.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.ZhiNengWenDaBaoGaoWenDaProcedureProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.SessionRecordManagerEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhiNengWenDaBaoGaoEntity;
import com.groma.models.infohubv1ffda3779.service.IZhiNengWenDaBaoGaoService;
import java.lang.Override;
import java.lang.String;
import org.springframework.stereotype.Service;

/**
 * 智能问答报告 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class ZhiNengWenDaBaoGaoServiceImpl implements IZhiNengWenDaBaoGaoService {
    @Override
    public GromaProcessTask wenDaProcedure(GromaWorldContext ctx, ZhiNengWenDaBaoGaoEntity self,
            SessionRecordManagerEntity sessionRecordManager1, String huiHuaId, String yongHuWenTi,
            String tiShiCi, String siKaoProcedure, String wenDaResult) {
        // @GromaUserCode-START ["53c80ba586574cf3a7e3f0a34a7d0d66"]
        // 过程「问答过程」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["53c80ba586574cf3a7e3f0a34a7d0d66"]

        GromaProcessTask task = new ZhiNengWenDaBaoGaoWenDaProcedureProcessTask(ctx, self, sessionRecordManager1, huiHuaId, yongHuWenTi, tiShiCi, siKaoProcedure, wenDaResult);
        ctx.launch(task);
        return task;
    }
}
