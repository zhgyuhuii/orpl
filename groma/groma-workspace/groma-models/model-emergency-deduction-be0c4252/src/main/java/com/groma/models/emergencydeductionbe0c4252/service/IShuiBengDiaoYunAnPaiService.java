package com.groma.models.emergencydeductionbe0c4252.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShuiBengDiaoYunAnPaiEntity;

/**
 * 水泵调运安排 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IShuiBengDiaoYunAnPaiService {
    /**
     * 水泵调运安排（方圆过程原名：选择目标车站）—— 瞬时算子：同步执行完毕
     */
    boolean xuanZeTargetStation(GromaWorldContext ctx, ShuiBengDiaoYunAnPaiEntity self);

    /**
     * 水泵调运安排（方圆过程原名：调运水泵至区间）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask diaoYunShuiBengZhiSection(GromaWorldContext ctx,
            ShuiBengDiaoYunAnPaiEntity self);

    /**
     * 水泵调运安排（方圆过程原名：选择目标区间）—— 瞬时算子：同步执行完毕
     */
    boolean xuanZeTargetSection(GromaWorldContext ctx, ShuiBengDiaoYunAnPaiEntity self);

    /**
     * 水泵调运安排（方圆过程原名：调运水泵至车站）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask diaoYunShuiBengZhiStation(GromaWorldContext ctx,
            ShuiBengDiaoYunAnPaiEntity self);

    /**
     * 水泵调运安排（方圆过程原名：经历调运耗时）—— 瞬时算子：同步执行完毕
     */
    boolean experienceDiaoYunHaoShi(GromaWorldContext ctx, ShuiBengDiaoYunAnPaiEntity self);

    /**
     * 水泵调运安排（方圆过程原名：经历调运耗时）—— 瞬时算子：同步执行完毕
     */
    boolean experienceDiaoYunHaoShi2(GromaWorldContext ctx, ShuiBengDiaoYunAnPaiEntity self);
}
