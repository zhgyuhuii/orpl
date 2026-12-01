package com.groma.models.infohubv1ffda3779.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.QingBaoTotalLanEntity;
import java.lang.String;
import java.util.List;

/**
 * 情报总览 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IQingBaoTotalLanService {
    /**
     * 情报总览（方圆过程原名：查询当天的报告列表）—— 瞬时算子：同步执行完毕
     */
    boolean chaXunDangDayDeBaoGaoList(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            List<BaoGaoEntity> baoGao1);

    /**
     * 情报总览（方圆过程原名：报告中心列表）—— 瞬时算子：同步执行完毕
     */
    boolean baoGaoZhongXinList(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            List<BaoGaoEntity> baoGao1);

    /**
     * 情报总览（方圆过程原名：监控专题）—— 瞬时算子：同步执行完毕
     */
    boolean jianKongZhuanTi(GromaWorldContext ctx, QingBaoTotalLanEntity self, String zhuanTiCount);

    /**
     * 情报总览（方圆过程原名：新增情报数量）—— 瞬时算子：同步执行完毕
     */
    boolean newZengQingBaoCount(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            String newZengQingBao);

    /**
     * 情报总览（方圆过程原名：推送事件）—— 瞬时算子：同步执行完毕
     */
    boolean tuiSongShiJian(GromaWorldContext ctx, QingBaoTotalLanEntity self, String shiJianCount);

    /**
     * 情报总览（方圆过程原名：查询当天的热点事件）—— 瞬时算子：同步执行完毕
     */
    boolean chaXunDangDayDeReDianShiJian(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            List<BaoGaoEntity> baoGao1);

    /**
     * 情报总览（方圆过程原名：已生成报告）—— 瞬时算子：同步执行完毕
     */
    boolean alreadyGenerateBaoGao(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            String benYueBaoGaoCount);

    /**
     * 情报总览（方圆过程原名：热点与舆情列表）—— 瞬时算子：同步执行完毕
     */
    boolean reDianYuYuQingList(GromaWorldContext ctx, QingBaoTotalLanEntity self,
            List<BaoGaoEntity> baoGao1);
}
