package com.groma.models.infohubv1bc37b778.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.BaoGaoGeneratePeiZhiEntity;
import com.groma.models.infohubv1bc37b778.model.entity.DingShiBaoGaoTaskEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ShiJianTuiSongGuiZeEntity;
import com.groma.models.infohubv1bc37b778.model.entity.api.DingShiBaoGaoTaskReadOnly;
import com.groma.models.infohubv1bc37b778.model.entity.api.ShiJianTuiSongGuiZeReadOnly;
import java.lang.String;
import java.util.List;

/**
 * 报告生成配置 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IBaoGaoGeneratePeiZhiService {
    /**
     * 报告生成配置（方圆过程原名：删除定期报告任务）—— 瞬时算子：同步执行完毕
     */
    boolean shanChuDingQiBaoGaoTask(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            String taskId);

    /**
     * 报告生成配置（方圆过程原名：定期报告任务）—— 瞬时算子：同步执行完毕
     */
    boolean dingQiBaoGaoTask(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            List<DingShiBaoGaoTaskEntity> dingShiBaoGaoTask1);

    /**
     * 报告生成配置（方圆过程原名：定期报告任务详情）—— 瞬时算子：同步执行完毕
     */
    boolean dingQiBaoGaoTaskXiangQing(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            String taskId, DingShiBaoGaoTaskEntity dingShiBaoGaoTask1);

    /**
     * 报告生成配置（方圆过程原名：启用或者停用定期报告任务）—— 瞬时算子：同步执行完毕
     */
    boolean qiYongHuoZheTingYongDingQiBaoGaoTask(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String taskId, String state);

    /**
     * 报告生成配置（方圆过程原名：启用或者停用事件推送规则）—— 瞬时算子：同步执行完毕
     */
    boolean qiYongHuoZheTingYongShiJianTuiSongGuiZe(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, String shiJianId, String state);

    /**
     * 报告生成配置（方圆过程原名：事件推送规则详情）—— 瞬时算子：同步执行完毕
     */
    boolean shiJianTuiSongGuiZeXiangQing(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            String guiZeId, ShiJianTuiSongGuiZeEntity shiJianTuiSongGuiZe1);

    /**
     * 报告生成配置（方圆过程原名：修改定期报告任务）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask xiuGaiDingQiBaoGaoTask(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            String taskId, DingShiBaoGaoTaskReadOnly dingShiBaoGaoTask1);

    /**
     * 报告生成配置（方圆过程原名：删除定事件推送规则）—— 瞬时算子：同步执行完毕
     */
    boolean shanChuDingShiJianTuiSongGuiZe(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            String shiJianId);

    /**
     * 报告生成配置（方圆过程原名：创建事件推送规则）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask createShiJianTuiSongGuiZe(GromaWorldContext ctx,
            BaoGaoGeneratePeiZhiEntity self, ShiJianTuiSongGuiZeReadOnly shiJianTuiSongGuiZe1);

    /**
     * 报告生成配置（方圆过程原名：事件推送规则）—— 瞬时算子：同步执行完毕
     */
    boolean shiJianTuiSongGuiZe(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            List<ShiJianTuiSongGuiZeEntity> shiJianTuiSongGuiZe1);

    /**
     * 报告生成配置（方圆过程原名：修改事件推送规则）—— 瞬时算子：同步执行完毕
     */
    boolean xiuGaiShiJianTuiSongGuiZe(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            String shiJianId, String shiJianXiuGaiContent);

    /**
     * 报告生成配置（方圆过程原名：创建定期报告任务）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask createDingQiBaoGaoTask(GromaWorldContext ctx, BaoGaoGeneratePeiZhiEntity self,
            DingShiBaoGaoTaskReadOnly dingShiBaoGaoTask1);
}
