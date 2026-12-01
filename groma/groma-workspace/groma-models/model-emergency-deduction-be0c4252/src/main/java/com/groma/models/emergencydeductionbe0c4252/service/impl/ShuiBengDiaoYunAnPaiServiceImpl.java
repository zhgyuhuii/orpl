package com.groma.models.emergencydeductionbe0c4252.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiStationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShuiBengDiaoYunAnPaiExperienceDiaoYunHaoShiProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShuiBengDiaoYunAnPaiExperienceDiaoYunHaoShiProcessTask2;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShuiBengDiaoYunAnPaiXuanZeTargetSectionProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShuiBengDiaoYunAnPaiXuanZeTargetStationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeductionbe0c4252.service.IShuiBengDiaoYunAnPaiService;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 水泵调运安排 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class ShuiBengDiaoYunAnPaiServiceImpl implements IShuiBengDiaoYunAnPaiService {
    @Override
    public boolean xuanZeTargetStation(GromaWorldContext ctx, ShuiBengDiaoYunAnPaiEntity self) {
        // @GromaUserCode-START ["8ed96d2ac61e477dab9881b138d3deb4"]
        // 过程「选择目标车站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["8ed96d2ac61e477dab9881b138d3deb4"]

        return new ShuiBengDiaoYunAnPaiXuanZeTargetStationProcessTask(ctx, self).startTopLevel();
    }

    @Override
    public GromaProcessTask diaoYunShuiBengZhiSection(GromaWorldContext ctx,
            ShuiBengDiaoYunAnPaiEntity self) {
        // @GromaUserCode-START ["d46371c80e74483281015518d991c1ec"]
        // 过程「调运水泵至区间」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["d46371c80e74483281015518d991c1ec"]

        GromaProcessTask task = new ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask(ctx, self);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean xuanZeTargetSection(GromaWorldContext ctx, ShuiBengDiaoYunAnPaiEntity self) {
        // @GromaUserCode-START ["82ff79e0d8d24c82b25936a5ed9a64fd"]
        // 过程「选择目标区间」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["82ff79e0d8d24c82b25936a5ed9a64fd"]

        return new ShuiBengDiaoYunAnPaiXuanZeTargetSectionProcessTask(ctx, self).startTopLevel();
    }

    @Override
    public GromaProcessTask diaoYunShuiBengZhiStation(GromaWorldContext ctx,
            ShuiBengDiaoYunAnPaiEntity self) {
        // @GromaUserCode-START ["ad78404b0c1c449596865751579cec32"]
        // 过程「调运水泵至车站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["ad78404b0c1c449596865751579cec32"]

        GromaProcessTask task = new ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiStationProcessTask(ctx, self);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean experienceDiaoYunHaoShi(GromaWorldContext ctx, ShuiBengDiaoYunAnPaiEntity self) {
        // @GromaUserCode-START ["12dd0d1e7bb742338b207e744d0babba"]
        // 过程「经历调运耗时」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["12dd0d1e7bb742338b207e744d0babba"]

        return new ShuiBengDiaoYunAnPaiExperienceDiaoYunHaoShiProcessTask(ctx, self).startTopLevel();
    }

    @Override
    public boolean experienceDiaoYunHaoShi2(GromaWorldContext ctx,
            ShuiBengDiaoYunAnPaiEntity self) {
        // @GromaUserCode-START ["eea97f1cf69f42ea810fbe25c1f6a507"]
        // 过程「经历调运耗时」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["eea97f1cf69f42ea810fbe25c1f6a507"]

        return new ShuiBengDiaoYunAnPaiExperienceDiaoYunHaoShiProcessTask2(ctx, self).startTopLevel();
    }
}
