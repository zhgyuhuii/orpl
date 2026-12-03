package com.groma.models.emergencydeduction.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.ShuiBengDiaoYunAnPaiEntity;

/**
 * 水泵调运安排 业务过程服务接口
 */
public interface IShuiBengDiaoYunAnPaiService {
    /**
     * 过程「选择目标车站」
     */
    boolean xuanZeTargetStation(GromaWorldContext ctx, ShuiBengDiaoYunAnPaiEntity self);

    /**
     * 过程「调运水泵至区间」
     */
    GromaProcessTask diaoYunShuiBengZhiSection(GromaWorldContext ctx,
            ShuiBengDiaoYunAnPaiEntity self);

    /**
     * 过程「选择目标区间」
     */
    boolean xuanZeTargetSection(GromaWorldContext ctx, ShuiBengDiaoYunAnPaiEntity self);

    /**
     * 过程「调运水泵至车站」
     */
    GromaProcessTask diaoYunShuiBengZhiStation(GromaWorldContext ctx,
            ShuiBengDiaoYunAnPaiEntity self);

    /**
     * 过程「经历调运耗时」
     */
    boolean experienceDiaoYunHaoShi(GromaWorldContext ctx, ShuiBengDiaoYunAnPaiEntity self);

    /**
     * 过程「经历调运耗时」
     */
    boolean experienceDiaoYunHaoShi2(GromaWorldContext ctx, ShuiBengDiaoYunAnPaiEntity self);
}
