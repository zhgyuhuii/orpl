package com.groma.models.infohubv1bc37b778.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.engine.process.ZhuanTiPeiZhiAiXiuGaiBaoGaoMoBanPeiZhiProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.ZhuanTiPeiZhiChaXunZhuanTiMoBanPeiZhiShuJuProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.ZhuanTiPeiZhiJiaZaiZhuanTiListProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.ZhuanTiPeiZhiJiaZaiZhuanTiXiangQingProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.ZhuanTiPeiZhiNewZengZhuanTiMoBanPeiZhiProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.ZhuanTiPeiZhiNewZengZhuanTiProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.ZhuanTiPeiZhiShanChuZhuanTiMoBanPeiZhiShuJuProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.ZhuanTiPeiZhiShanChuZhuanTiProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.ZhuanTiPeiZhiXiuGaiZhuanTiMoBanPeiZhiShuJuProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.ZhuanTiPeiZhiXiuGaiZhuanTiProcessTask;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoMoBanPeiZhiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.SessionRecordManagerEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiPeiZhiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.api.BaoGaoMoBanPeiZhiReadOnly;
import com.groma.models.infohubv1bc37b778.service.IZhuanTiPeiZhiService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 专题配置 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class ZhuanTiPeiZhiServiceImpl implements IZhuanTiPeiZhiService {
    @Override
    public boolean shanChuZhuanTi(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String zhuanTiId) {
        // @GromaUserCode-START ["334d91c1ede04edab2bbaba876c1764d"]
        // 过程「删除专题」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["334d91c1ede04edab2bbaba876c1764d"]

        return new ZhuanTiPeiZhiShanChuZhuanTiProcessTask(ctx, self, zhuanTiId).startTopLevel();
    }

    @Override
    public boolean shanChuZhuanTiMoBanPeiZhiShuJu(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String jieDianId) {
        // @GromaUserCode-START ["ae8fd14bdefe4073a5fa609271a215dc"]
        // 过程「删除专题模板配置数据」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["ae8fd14bdefe4073a5fa609271a215dc"]

        return new ZhuanTiPeiZhiShanChuZhuanTiMoBanPeiZhiShuJuProcessTask(ctx, self, jieDianId).startTopLevel();
    }

    @Override
    public boolean jiaZaiZhuanTiList(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            List<ZhuanTiEntity> zhuanTi1) {
        // @GromaUserCode-START ["10244e848d024a4c890231ec16497fb1"]
        // 过程「加载专题列表」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["10244e848d024a4c890231ec16497fb1"]

        return new ZhuanTiPeiZhiJiaZaiZhuanTiListProcessTask(ctx, self, zhuanTi1).startTopLevel();
    }

    @Override
    public GromaProcessTask xiuGaiZhuanTiMoBanPeiZhiShuJu(GromaWorldContext ctx,
            ZhuanTiPeiZhiEntity self, BaoGaoMoBanPeiZhiReadOnly baoGaoMoBanPeiZhi1,
            String zhuanTiId) {
        // @GromaUserCode-START ["4086ccc066e347348b2399843991f29f"]
        // 过程「修改专题模板配置数据」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["4086ccc066e347348b2399843991f29f"]

        GromaProcessTask task = new ZhuanTiPeiZhiXiuGaiZhuanTiMoBanPeiZhiShuJuProcessTask(ctx, self, baoGaoMoBanPeiZhi1, zhuanTiId);
        ctx.launch(task);
        return task;
    }

    @Override
    public GromaProcessTask aiXiuGaiBaoGaoMoBanPeiZhi(GromaWorldContext ctx,
            ZhuanTiPeiZhiEntity self, String wenDaResult, String zhuanTiId, String siKaoProcedure,
            String zhuanTiName, String huiHuaId, String xiuGaiBaoGaoMoBanMiaoShu,
            SessionRecordManagerEntity sessionRecordManager1) {
        // @GromaUserCode-START ["472936f4182b4a5cbde7380b7db292b9"]
        // 过程「AI修改报告模板配置」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["472936f4182b4a5cbde7380b7db292b9"]

        GromaProcessTask task = new ZhuanTiPeiZhiAiXiuGaiBaoGaoMoBanPeiZhiProcessTask(ctx, self, wenDaResult, zhuanTiId, siKaoProcedure, zhuanTiName, huiHuaId, xiuGaiBaoGaoMoBanMiaoShu, sessionRecordManager1);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean jiaZaiZhuanTiXiangQing(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String zhuanTiId, ZhuanTiEntity zhuanTi1) {
        // @GromaUserCode-START ["6bccbff9da274f5d8b32907131f5025c"]
        // 过程「加载专题详情」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["6bccbff9da274f5d8b32907131f5025c"]

        return new ZhuanTiPeiZhiJiaZaiZhuanTiXiangQingProcessTask(ctx, self, zhuanTiId, zhuanTi1).startTopLevel();
    }

    @Override
    public GromaProcessTask newZengZhuanTi(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String zhuanTiName, String zhuanTiYaoQiu, String moBanGenerateYaoQiu) {
        // @GromaUserCode-START ["c2378cdb6ddb4dff8c709ac244fb65ad"]
        // 过程「新增专题」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["c2378cdb6ddb4dff8c709ac244fb65ad"]

        GromaProcessTask task = new ZhuanTiPeiZhiNewZengZhuanTiProcessTask(ctx, self, zhuanTiName, zhuanTiYaoQiu, moBanGenerateYaoQiu);
        ctx.launch(task);
        return task;
    }

    @Override
    public GromaProcessTask newZengZhuanTiMoBanPeiZhi(GromaWorldContext ctx,
            ZhuanTiPeiZhiEntity self, BaoGaoMoBanPeiZhiReadOnly baoGaoMoBanPeiZhi1,
            String moBanId) {
        // @GromaUserCode-START ["765f060525c54229a3c06216171b8d00"]
        // 过程「新增专题模板配置」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["765f060525c54229a3c06216171b8d00"]

        GromaProcessTask task = new ZhuanTiPeiZhiNewZengZhuanTiMoBanPeiZhiProcessTask(ctx, self, baoGaoMoBanPeiZhi1, moBanId);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean xiuGaiZhuanTi(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self, String zhuanTiId,
            String zhuanTiName, String zhuanTiYaoQiu) {
        // @GromaUserCode-START ["a988fb67ff474368b4fa613eee1b3e12"]
        // 过程「修改专题」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["a988fb67ff474368b4fa613eee1b3e12"]

        return new ZhuanTiPeiZhiXiuGaiZhuanTiProcessTask(ctx, self, zhuanTiId, zhuanTiName, zhuanTiYaoQiu).startTopLevel();
    }

    @Override
    public boolean chaXunZhuanTiMoBanPeiZhiShuJu(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String suoShuZhuanTiId, List<BaoGaoMoBanPeiZhiEntity> baoGaoMoBanPeiZhi1) {
        // @GromaUserCode-START ["3e8536126f864f8e8c6974e1b361a8de"]
        // 过程「查询专题模板配置数据」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["3e8536126f864f8e8c6974e1b361a8de"]

        return new ZhuanTiPeiZhiChaXunZhuanTiMoBanPeiZhiShuJuProcessTask(ctx, self, suoShuZhuanTiId, baoGaoMoBanPeiZhi1).startTopLevel();
    }
}
