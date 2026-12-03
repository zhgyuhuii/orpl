package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.DiTieNeiLaoYingJiTuiYanXiTongEntity;

/**
 * 对象类型可变契约（方圆对象类型原名：郑州地铁暴雨内涝应急推演；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "8008e59963fe4686a45ecbd3a2258495",
        zhName = "郑州地铁暴雨内涝应急推演",
        kind = "TYPE_API"
)
public interface IZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity extends ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanReadOnly {
    /**
     * 写入郑州地铁5号线三站两区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setZhengzhouDiTie5LineThreeStationTwoSection(DiTieNeiLaoYingJiTuiYanXiTongEntity value,
            GromaWorldContext ctx);
}
