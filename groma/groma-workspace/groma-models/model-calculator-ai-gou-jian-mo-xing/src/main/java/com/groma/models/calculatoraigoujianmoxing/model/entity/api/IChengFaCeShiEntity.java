package com.groma.models.calculatoraigoujianmoxing.model.entity.api;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity;

/**
 * 对象类型可变契约（方圆对象类型原名：乘法测试；含继承链上级成员的可变操作随父接口继承）
 */
@GromaMeta(
        id = "b9d1e90c419240e382f989f4b0ebed10",
        zhName = "乘法测试",
        kind = "TYPE_API"
)
public interface IChengFaCeShiEntity extends ChengFaCeShiReadOnly {
    /**
     * 写入计算器实例并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCalculatorShiLi(CalculatorEntity value, GromaWorldContext ctx);

    /**
     * 写入测试变量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    void setCeShiBianLiang(YunSuanBianLiangEntity value, GromaWorldContext ctx);
}
