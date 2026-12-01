package com.groma.models.infohubv1bc37b778.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoEntity;
import com.groma.models.infohubv1bc37b778.model.entity.DingShiBaoGaoTaskEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ShiJianTuiSongGuiZeEntity;
import java.lang.String;
import java.util.List;

/**
 * 独立过程服务接口：模型内共 7 个独立过程（无宿主对象，经由 engine 层 *ProcessTask 状态机执行）
 */
public interface IIndependentProcessService {
    /**
     * 查询每日报告详情（方圆独立过程原名：查询每日报告详情）—— 独立瞬时算子：同步执行完毕
     */
    boolean chaXunMeiRiBaoGaoXiangQing(GromaWorldContext ctx, String baoGaoId,
            BaoGaoEntity baoGao1);

    /**
     * 查询事件推送规则（方圆独立过程原名：查询事件推送规则）—— 独立瞬时算子：同步执行完毕
     */
    boolean chaXunShiJianTuiSongGuiZe(GromaWorldContext ctx,
            List<ShiJianTuiSongGuiZeEntity> shiJianTuiSongGuiZe1);

    /**
     * 查询定期报告任务（方圆独立过程原名：查询定期报告任务）—— 独立瞬时算子：同步执行完毕
     */
    boolean chaXunDingQiBaoGaoTask(GromaWorldContext ctx,
            List<DingShiBaoGaoTaskEntity> dingShiBaoGaoTask1);

    /**
     * 事件规则（方圆独立过程原名：事件规则）—— 独立耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask shiJianGuiZe(GromaWorldContext ctx, String zhuanTiHeDuiYingDeMoBanText);

    /**
     * 定时报告任务采集（方圆独立过程原名：定时报告任务采集）—— 独立耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask dingShiBaoGaoTaskCaiJi(GromaWorldContext ctx,
            String zhuanTiHeDuiYingDeMoBanText);

    /**
     * 生成每日报告（方圆独立过程原名：生成每日报告）—— 独立耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask generateMeiRiBaoGao(GromaWorldContext ctx);

    /**
     * 解析结果获取数量（方圆独立过程原名：解析结果获取数量）—— 独立瞬时算子：同步执行完毕
     */
    boolean jieXiResultFetchCount(GromaWorldContext ctx, String chaXunResult, String count);
}
