package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.engine.process.ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask;
import com.groma.models.emergencydeduction.engine.process.ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiStationProcessTask;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.ShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.service.IShuiBengDiaoYunAnPaiService;
import java.lang.Override;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 水泵调运安排 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class ShuiBengDiaoYunAnPaiServiceImpl implements IShuiBengDiaoYunAnPaiService {
    @Override
    public boolean xuanZeTargetStation(GromaWorldContext ctx, ShuiBengDiaoYunAnPaiEntity self) {
        // @GromaUserCode-START ["8ed96d2ac61e477dab9881b138d3deb4"]
        // 过程「选择目标车站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["8ed96d2ac61e477dab9881b138d3deb4"]

        StationEntity intermediateStation = null;
         {
            // 取消指向（assignment.clearRef） 对象 = 本对象.水泵部署车站关联; 写出: 对象 → 本对象.水泵部署车站关联;
            self.setShuiBengBuShuStationRelation(null, ctx);
        }
         {
            // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 本对象.车站标识;
            long v0 = self.getStationIdentifier();
            StationEntity r = (StationEntity) BuiltinTools.getByIndex(self.getAllStation(), v0);
        }
         {
            // 指向（assignment.assignRef） a = 选中车站;
            StationEntity v0 = intermediateStation;
            StationEntity r = v0;
        }
        return true;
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

        MetroSectionEntity __out1 = null;
         {
            // 取消指向（assignment.clearRef） 对象 = 本对象.水泵部署区间关联; 写出: 对象 → 本对象.水泵部署区间关联;
            self.setShuiBengBuShuSectionRelation(null, ctx);
        }
         {
            // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 本对象.区间标识; 写出: 元素 → 本对象.目标区间;
            long v0 = self.getSectionIdentifier();
            MetroSectionEntity r = (MetroSectionEntity) BuiltinTools.getByIndex((List<MetroSectionEntity>) ctx.namedCollection("a89efdf32b1a408896efe98f40c61e45"), v0);
            __out1 = r;
            self.setTargetSection(r, ctx);
        }
        return true;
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

        return true;
    }

    @Override
    public boolean experienceDiaoYunHaoShi2(GromaWorldContext ctx,
            ShuiBengDiaoYunAnPaiEntity self) {
        // @GromaUserCode-START ["eea97f1cf69f42ea810fbe25c1f6a507"]
        // 过程「经历调运耗时」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["eea97f1cf69f42ea810fbe25c1f6a507"]

        return true;
    }
}
