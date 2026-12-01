package com.groma.models.infohubv1ffda3779.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiCreateDingQiBaoGaoTaskProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiCreateShiJianTuiSongGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiDingQiBaoGaoTaskProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiDingQiBaoGaoTaskXiangQingProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiQiYongHuoZheTingYongDingQiBaoGaoTaskProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiQiYongHuoZheTingYongShiJianTuiSongGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiShanChuDingQiBaoGaoTaskProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiShanChuDingShiJianTuiSongGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeXiangQingProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiXiuGaiDingQiBaoGaoTaskProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiXiuGaiShiJianTuiSongGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoGeneratePeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity;
import com.groma.models.infohubv1ffda3779.model.entity.api.DingShiBaoGaoTaskReadOnly;
import com.groma.models.infohubv1ffda3779.model.entity.api.ShiJianTuiSongGuiZeReadOnly;
import com.groma.models.infohubv1ffda3779.service.IBaoGaoGeneratePeiZhiService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 报告生成配置 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class BaoGaoGeneratePeiZhiServiceImpl implements IBaoGaoGeneratePeiZhiService {
    @Override
    public boolean shanChuDingQiBaoGaoTask(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            String taskId) {
        // @GromaUserCode-START ["7cdfbd174b2b48d5830e0522ac5ee554"]
        // 过程「删除定期报告任务」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["7cdfbd174b2b48d5830e0522ac5ee554"]

        return new BaoGaoGeneratePeiZhiShanChuDingQiBaoGaoTaskProcessTask(ctx, self, taskId).startTopLevel();
    }

    @Override
    public boolean dingQiBaoGaoTask(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            List<DingShiBaoGaoTaskEntity> dingShiBaoGaoTask1) {
        // @GromaUserCode-START ["02856f88dd2e423a8abddab0da623027"]
        // 过程「定期报告任务」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["02856f88dd2e423a8abddab0da623027"]

        return new BaoGaoGeneratePeiZhiDingQiBaoGaoTaskProcessTask(ctx, self, dingShiBaoGaoTask1).startTopLevel();
    }

    @Override
    public boolean dingQiBaoGaoTaskXiangQing(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            String taskId, DingShiBaoGaoTaskEntity dingShiBaoGaoTask1) {
        // @GromaUserCode-START ["653504ddded84becba7b54191b775f06"]
        // 过程「定期报告任务详情」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["653504ddded84becba7b54191b775f06"]

        return new BaoGaoGeneratePeiZhiDingQiBaoGaoTaskXiangQingProcessTask(ctx, self, taskId, dingShiBaoGaoTask1).startTopLevel();
    }

    @Override
    public boolean qiYongHuoZheTingYongDingQiBaoGaoTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String taskId, String state) {
        // @GromaUserCode-START ["518193d3440f4e7dad2d79ea20e4ac8f"]
        // 过程「启用或者停用定期报告任务」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["518193d3440f4e7dad2d79ea20e4ac8f"]

        return new BaoGaoGeneratePeiZhiQiYongHuoZheTingYongDingQiBaoGaoTaskProcessTask(ctx, self, taskId, state).startTopLevel();
    }

    @Override
    public boolean qiYongHuoZheTingYongShiJianTuiSongGuiZe(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String shiJianId, String state) {
        // @GromaUserCode-START ["04ee905fb760445db7b2f79b7b28f9bf"]
        // 过程「启用或者停用事件推送规则」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["04ee905fb760445db7b2f79b7b28f9bf"]

        return new BaoGaoGeneratePeiZhiQiYongHuoZheTingYongShiJianTuiSongGuiZeProcessTask(ctx, self, shiJianId, state).startTopLevel();
    }

    @Override
    public boolean shiJianTuiSongGuiZeXiangQing(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String guiZeId,
            ShiJianTuiSongGuiZeEntity shiJianTuiSongGuiZe1) {
        // @GromaUserCode-START ["abfbede2ac0c45aca690233d7b2ecd30"]
        // 过程「事件推送规则详情」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["abfbede2ac0c45aca690233d7b2ecd30"]

        return new BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeXiangQingProcessTask(ctx, self, guiZeId, shiJianTuiSongGuiZe1).startTopLevel();
    }

    @Override
    public GromaProcessTask xiuGaiDingQiBaoGaoTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String taskId,
            DingShiBaoGaoTaskReadOnly dingShiBaoGaoTask1) {
        // @GromaUserCode-START ["802ea047e5934d8b847bd8ef039e8cd0"]
        // 过程「修改定期报告任务」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["802ea047e5934d8b847bd8ef039e8cd0"]

        GromaProcessTask task = new BaoGaoGeneratePeiZhiXiuGaiDingQiBaoGaoTaskProcessTask(ctx, self, taskId, dingShiBaoGaoTask1);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean shanChuDingShiJianTuiSongGuiZe(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String shiJianId) {
        // @GromaUserCode-START ["bb4e575078b54dddb13e5a846cc767b2"]
        // 过程「删除定事件推送规则」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["bb4e575078b54dddb13e5a846cc767b2"]

        return new BaoGaoGeneratePeiZhiShanChuDingShiJianTuiSongGuiZeProcessTask(ctx, self, shiJianId).startTopLevel();
    }

    @Override
    public GromaProcessTask createShiJianTuiSongGuiZe(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, ShiJianTuiSongGuiZeReadOnly shiJianTuiSongGuiZe1) {
        // @GromaUserCode-START ["f9a9aca81cef486b86bd8e8fb9e80302"]
        // 过程「创建事件推送规则」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["f9a9aca81cef486b86bd8e8fb9e80302"]

        GromaProcessTask task = new BaoGaoGeneratePeiZhiCreateShiJianTuiSongGuiZeProcessTask(ctx, self, shiJianTuiSongGuiZe1);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean shiJianTuiSongGuiZe(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            List<ShiJianTuiSongGuiZeEntity> shiJianTuiSongGuiZe1) {
        // @GromaUserCode-START ["64639c69544c4f2389c6ce0457854f3a"]
        // 过程「事件推送规则」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["64639c69544c4f2389c6ce0457854f3a"]

        return new BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeProcessTask(ctx, self, shiJianTuiSongGuiZe1).startTopLevel();
    }

    @Override
    public boolean xiuGaiShiJianTuiSongGuiZe(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            String shiJianId, String shiJianXiuGaiContent) {
        // @GromaUserCode-START ["9af866d0a8e642d2ad6647e22b12f600"]
        // 过程「修改事件推送规则」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["9af866d0a8e642d2ad6647e22b12f600"]

        return new BaoGaoGeneratePeiZhiXiuGaiShiJianTuiSongGuiZeProcessTask(ctx, self, shiJianId, shiJianXiuGaiContent).startTopLevel();
    }

    @Override
    public GromaProcessTask createDingQiBaoGaoTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, DingShiBaoGaoTaskReadOnly dingShiBaoGaoTask1) {
        // @GromaUserCode-START ["e5e0d0ad2be44b2c898e8fdd06bd4c54"]
        // 过程「创建定期报告任务」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["e5e0d0ad2be44b2c898e8fdd06bd4c54"]

        GromaProcessTask task = new BaoGaoGeneratePeiZhiCreateDingQiBaoGaoTaskProcessTask(ctx, self, dingShiBaoGaoTask1);
        ctx.launch(task);
        return task;
    }
}
