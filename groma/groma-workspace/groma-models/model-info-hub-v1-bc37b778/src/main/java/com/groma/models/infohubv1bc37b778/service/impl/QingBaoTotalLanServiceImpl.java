package com.groma.models.infohubv1bc37b778.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.engine.process.QingBaoTotalLanAlreadyGenerateBaoGaoProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.QingBaoTotalLanBaoGaoZhongXinListProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.QingBaoTotalLanChaXunDangDayDeBaoGaoListProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.QingBaoTotalLanChaXunDangDayDeReDianShiJianProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.QingBaoTotalLanJianKongZhuanTiProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.QingBaoTotalLanNewZengQingBaoCountProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.QingBaoTotalLanReDianYuYuQingListProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.QingBaoTotalLanTuiSongShiJianProcessTask;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoEntity;
import com.groma.models.infohubv1bc37b778.model.entity.QingBaoTotalLanEntity;
import com.groma.models.infohubv1bc37b778.service.IQingBaoTotalLanService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 情报总览 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class QingBaoTotalLanServiceImpl implements IQingBaoTotalLanService {
    @Override
    public boolean chaXunDangDayDeBaoGaoList(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            List<BaoGaoEntity> baoGao1) {
        // @GromaUserCode-START ["26edf8c5ed88493aa06124d7cc609daa"]
        // 过程「查询当天的报告列表」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["26edf8c5ed88493aa06124d7cc609daa"]

        return new QingBaoTotalLanChaXunDangDayDeBaoGaoListProcessTask(ctx, self, baoGao1).startTopLevel();
    }

    @Override
    public boolean baoGaoZhongXinList(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            List<BaoGaoEntity> baoGao1) {
        // @GromaUserCode-START ["71690944184346d6956d030a247fdcaa"]
        // 过程「报告中心列表」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["71690944184346d6956d030a247fdcaa"]

        return new QingBaoTotalLanBaoGaoZhongXinListProcessTask(ctx, self, baoGao1).startTopLevel();
    }

    @Override
    public boolean jianKongZhuanTi(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            String zhuanTiCount) {
        // @GromaUserCode-START ["6b8d943526874a52921b7fefb174d44f"]
        // 过程「监控专题」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["6b8d943526874a52921b7fefb174d44f"]

        return new QingBaoTotalLanJianKongZhuanTiProcessTask(ctx, self, zhuanTiCount).startTopLevel();
    }

    @Override
    public boolean newZengQingBaoCount(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            String newZengQingBao) {
        // @GromaUserCode-START ["1864bd2fa23442809272b56b559861ca"]
        // 过程「新增情报数量」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["1864bd2fa23442809272b56b559861ca"]

        return new QingBaoTotalLanNewZengQingBaoCountProcessTask(ctx, self, newZengQingBao).startTopLevel();
    }

    @Override
    public boolean tuiSongShiJian(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            String shiJianCount) {
        // @GromaUserCode-START ["f02ad323c9cd469fa1528b2e274f0b85"]
        // 过程「推送事件」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["f02ad323c9cd469fa1528b2e274f0b85"]

        return new QingBaoTotalLanTuiSongShiJianProcessTask(ctx, self, shiJianCount).startTopLevel();
    }

    @Override
    public boolean chaXunDangDayDeReDianShiJian(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            List<BaoGaoEntity> baoGao1) {
        // @GromaUserCode-START ["3bc67df407074076a9549a6736348dcd"]
        // 过程「查询当天的热点事件」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["3bc67df407074076a9549a6736348dcd"]

        return new QingBaoTotalLanChaXunDangDayDeReDianShiJianProcessTask(ctx, self, baoGao1).startTopLevel();
    }

    @Override
    public boolean alreadyGenerateBaoGao(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            String benYueBaoGaoCount) {
        // @GromaUserCode-START ["908acb92bf5c4bc48429ef2705543934"]
        // 过程「已生成报告」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["908acb92bf5c4bc48429ef2705543934"]

        return new QingBaoTotalLanAlreadyGenerateBaoGaoProcessTask(ctx, self, benYueBaoGaoCount).startTopLevel();
    }

    @Override
    public boolean reDianYuYuQingList(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            List<BaoGaoEntity> baoGao1) {
        // @GromaUserCode-START ["daa3fae02ad742d5a06e09e984d15425"]
        // 过程「热点与舆情列表」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["daa3fae02ad742d5a06e09e984d15425"]

        return new QingBaoTotalLanReDianYuYuQingListProcessTask(ctx, self, baoGao1).startTopLevel();
    }
}
