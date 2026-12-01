package com.groma.models.infohubv1ffda3779.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.WaiWangDaMoXingServiceDaMoXingWenDaProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.ResultInfoQingDanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.WaiWangDaMoXingServiceEntity;
import com.groma.models.infohubv1ffda3779.model.entity.WenTiListEntity;
import com.groma.models.infohubv1ffda3779.service.IWaiWangDaMoXingServiceService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 外网大模型服务 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class WaiWangDaMoXingServiceServiceImpl implements IWaiWangDaMoXingServiceService {
    @Override
    public GromaProcessTask daMoXingWenDa(GromaWorldContext ctx, WaiWangDaMoXingServiceEntity self,
            String shiYongMoXing, long batchNo, String shiYongLiuFanHuiShuJu,
            List<WenTiListEntity> wenTiList, List<ResultInfoQingDanEntity> resultInfoQingDan) {
        // @GromaUserCode-START ["gzjhBwbg80OOwIjFPWt"]
        // 过程「大模型问答」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["gzjhBwbg80OOwIjFPWt"]

        GromaProcessTask task = new WaiWangDaMoXingServiceDaMoXingWenDaProcessTask(ctx, self, shiYongMoXing, batchNo, shiYongLiuFanHuiShuJu, wenTiList, resultInfoQingDan);
        ctx.launch(task);
        return task;
    }
}
