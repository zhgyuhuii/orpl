package com.groma.models.calculatoraigoujianmoxing.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;

/**
 * 对象类型可变契约（方圆对象类型原名：计算器；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "e76a3690b67a4524a9af87dec110d7ed",
        zhName = "计算器",
        kind = "TYPE_API"
)
public interface ICalculatorEntity extends CalculatorReadOnly {
    /**
     * 写入最新结果并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setZuiNewResult(double value, GromaWorldContext ctx);
}
