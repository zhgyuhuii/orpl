package com.groma.models.infohubv1ffda3779.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoMoBanPeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.SessionRecordManagerEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiPeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.api.BaoGaoMoBanPeiZhiReadOnly;
import java.lang.String;
import java.util.List;

/**
 * 专题配置 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IZhuanTiPeiZhiService {
    /**
     * 专题配置（方圆过程原名：删除专题）—— 瞬时算子：同步执行完毕
     */
    boolean shanChuZhuanTi(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self, String zhuanTiId);

    /**
     * 专题配置（方圆过程原名：删除专题模板配置数据）—— 瞬时算子：同步执行完毕
     */
    boolean shanChuZhuanTiMoBanPeiZhiShuJu(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String jieDianId);

    /**
     * 专题配置（方圆过程原名：加载专题列表）—— 瞬时算子：同步执行完毕
     */
    boolean jiaZaiZhuanTiList(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            List<ZhuanTiEntity> zhuanTi1);

    /**
     * 专题配置（方圆过程原名：修改专题模板配置数据）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask xiuGaiZhuanTiMoBanPeiZhiShuJu(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            BaoGaoMoBanPeiZhiReadOnly baoGaoMoBanPeiZhi1, String zhuanTiId);

    /**
     * 专题配置（方圆过程原名：AI修改报告模板配置）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask aiXiuGaiBaoGaoMoBanPeiZhi(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String wenDaResult, String zhuanTiId, String siKaoProcedure, String zhuanTiName,
            String huiHuaId, String xiuGaiBaoGaoMoBanMiaoShu,
            SessionRecordManagerEntity sessionRecordManager1);

    /**
     * 专题配置（方圆过程原名：加载专题详情）—— 瞬时算子：同步执行完毕
     */
    boolean jiaZaiZhuanTiXiangQing(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String zhuanTiId, ZhuanTiEntity zhuanTi1);

    /**
     * 专题配置（方圆过程原名：新增专题）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask newZengZhuanTi(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String zhuanTiName, String zhuanTiYaoQiu, String moBanGenerateYaoQiu);

    /**
     * 专题配置（方圆过程原名：新增专题模板配置）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask newZengZhuanTiMoBanPeiZhi(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            BaoGaoMoBanPeiZhiReadOnly baoGaoMoBanPeiZhi1, String moBanId);

    /**
     * 专题配置（方圆过程原名：修改专题）—— 瞬时算子：同步执行完毕
     */
    boolean xiuGaiZhuanTi(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self, String zhuanTiId,
            String zhuanTiName, String zhuanTiYaoQiu);

    /**
     * 专题配置（方圆过程原名：查询专题模板配置数据）—— 瞬时算子：同步执行完毕
     */
    boolean chaXunZhuanTiMoBanPeiZhiShuJu(GromaWorldContext ctx, ZhuanTiPeiZhiEntity self,
            String suoShuZhuanTiId, List<BaoGaoMoBanPeiZhiEntity> baoGaoMoBanPeiZhi1);
}
