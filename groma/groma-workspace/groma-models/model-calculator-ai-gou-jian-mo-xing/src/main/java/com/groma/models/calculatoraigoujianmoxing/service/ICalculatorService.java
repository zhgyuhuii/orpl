package com.groma.models.calculatoraigoujianmoxing.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorChengFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorChuFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorJiaFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorJianFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;

/**
 * 计算器 业务过程服务接口
 */
public interface ICalculatorService {
    /**
     * 过程「减法」
     */
    CalculatorJianFaOutBO jianFa(GromaWorldContext ctx, CalculatorEntity self, double shuA,
            double shuB, double result);

    /**
     * 过程「加法」
     */
    CalculatorJiaFaOutBO jiaFa(GromaWorldContext ctx, CalculatorEntity self, double shuA,
            double shuB, double result);

    /**
     * 过程「除法」
     */
    CalculatorChuFaOutBO chuFa(GromaWorldContext ctx, CalculatorEntity self, double shuA,
            double shuB, double result);

    /**
     * 过程「乘法」
     */
    CalculatorChengFaOutBO chengFa(GromaWorldContext ctx, CalculatorEntity self, double shuA,
            double shuB, double result);
}
