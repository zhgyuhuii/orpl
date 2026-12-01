package com.groma.models.infohubv1ffda3779.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.ChaXunDingQiBaoGaoTaskProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ChaXunMeiRiBaoGaoXiangQingProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ChaXunShiJianTuiSongGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.DingShiBaoGaoTaskCaiJiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GenerateMeiRiBaoGaoProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.JieXiResultFetchCountProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ShiJianGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity;
import com.groma.models.infohubv1ffda3779.service.IIndependentProcessService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 独立过程服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class IndependentProcessServiceImpl implements IIndependentProcessService {
    @Override
    public boolean chaXunMeiRiBaoGaoXiangQing(GromaWorldContext ctx, String baoGaoId,
            BaoGaoEntity baoGao1) {
        // @GromaUserCode-START ["0473e4bc29574d39afb1cd909404d2ad"]
        // 过程「查询每日报告详情」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["0473e4bc29574d39afb1cd909404d2ad"]

        return new ChaXunMeiRiBaoGaoXiangQingProcessTask(ctx, baoGaoId, baoGao1).startTopLevel();
    }

    @Override
    public boolean chaXunShiJianTuiSongGuiZe(GromaWorldContext ctx,
            List<ShiJianTuiSongGuiZeEntity> shiJianTuiSongGuiZe1) {
        // @GromaUserCode-START ["b38b06c3f98147ee83de0ac1cbb27662"]
        // 过程「查询事件推送规则」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["b38b06c3f98147ee83de0ac1cbb27662"]

        return new ChaXunShiJianTuiSongGuiZeProcessTask(ctx, shiJianTuiSongGuiZe1).startTopLevel();
    }

    @Override
    public boolean chaXunDingQiBaoGaoTask(GromaWorldContext ctx,
            List<DingShiBaoGaoTaskEntity> dingShiBaoGaoTask1) {
        // @GromaUserCode-START ["624047be96ef465990b67a25b2a70fbe"]
        // 过程「查询定期报告任务」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["624047be96ef465990b67a25b2a70fbe"]

        return new ChaXunDingQiBaoGaoTaskProcessTask(ctx, dingShiBaoGaoTask1).startTopLevel();
    }

    @Override
    public GromaProcessTask shiJianGuiZe(GromaWorldContext ctx,
            String zhuanTiHeDuiYingDeMoBanText) {
        // @GromaUserCode-START ["d95a29a5efc84ad2a09f4a8834b44c93"]
        // 过程「事件规则」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["d95a29a5efc84ad2a09f4a8834b44c93"]

        GromaProcessTask task = new ShiJianGuiZeProcessTask(ctx, zhuanTiHeDuiYingDeMoBanText);
        ctx.launch(task);
        return task;
    }

    @Override
    public GromaProcessTask dingShiBaoGaoTaskCaiJi(GromaWorldContext ctx,
            String zhuanTiHeDuiYingDeMoBanText) {
        // @GromaUserCode-START ["89239b5ad30343b6b852aaf17b670f03"]
        // 过程「定时报告任务采集」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["89239b5ad30343b6b852aaf17b670f03"]

        GromaProcessTask task = new DingShiBaoGaoTaskCaiJiProcessTask(ctx, zhuanTiHeDuiYingDeMoBanText);
        ctx.launch(task);
        return task;
    }

    @Override
    public GromaProcessTask generateMeiRiBaoGao(GromaWorldContext ctx) {
        // @GromaUserCode-START ["723bcc00a52e46558f9b90232eb3fcab"]
        // 过程「生成每日报告」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["723bcc00a52e46558f9b90232eb3fcab"]

        GromaProcessTask task = new GenerateMeiRiBaoGaoProcessTask(ctx);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean jieXiResultFetchCount(GromaWorldContext ctx, String chaXunResult, String count) {
        // @GromaUserCode-START ["c0a7cc15e6a24260bb279d544e828854"]
        // 过程「解析结果获取数量」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["c0a7cc15e6a24260bb279d544e828854"]

        return new JieXiResultFetchCountProcessTask(ctx, chaXunResult, count).startTopLevel();
    }
}
