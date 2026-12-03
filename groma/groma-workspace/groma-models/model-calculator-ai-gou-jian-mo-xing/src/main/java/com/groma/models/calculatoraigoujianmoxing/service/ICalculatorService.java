package com.groma.models.calculatoraigoujianmoxing.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;

/**
 * 计算器 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface ICalculatorService {
    /**
     * 计算器（方圆过程原名：减法）—— 瞬时算子：同步执行完毕
     */
    boolean jianFa(GromaWorldContext ctx, CalculatorEntity self, double shuA, double shuB,
            double result);

    /**
     * 计算器（方圆过程原名：加法）—— 瞬时算子：同步执行完毕
     */
    boolean jiaFa(GromaWorldContext ctx, CalculatorEntity self, double shuA, double shuB,
            double result);

    /**
     * 计算器（方圆过程原名：除法）—— 瞬时算子：同步执行完毕
     */
    boolean chuFa(GromaWorldContext ctx, CalculatorEntity self, double shuA, double shuB,
            double result);

    /**
     * 计算器（方圆过程原名：乘法）—— 瞬时算子：同步执行完毕
     */
    boolean chengFa(GromaWorldContext ctx, CalculatorEntity self, double shuA, double shuB,
            double result);
}
