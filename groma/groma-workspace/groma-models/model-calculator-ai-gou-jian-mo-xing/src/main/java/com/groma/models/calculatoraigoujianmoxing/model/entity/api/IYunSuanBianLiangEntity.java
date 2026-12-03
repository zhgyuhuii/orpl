package com.groma.models.calculatoraigoujianmoxing.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;

/**
 * 对象类型可变契约（方圆对象类型原名：运算变量；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "f23241b1a2e3411b8129c9136e435ad7",
        zhName = "运算变量",
        kind = "TYPE_API"
)
public interface IYunSuanBianLiangEntity extends YunSuanBianLiangReadOnly {
    /**
     * 写入变量b并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setBianLiangB(double value, GromaWorldContext ctx);

    /**
     * 写入变量a并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setBianLiangA(double value, GromaWorldContext ctx);
}
