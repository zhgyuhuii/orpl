package com.groma.models.calculatoraigoujianmoxing.service.impl;

import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorChengFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorChuFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorJiaFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.bo.CalculatorJianFaOutBO;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.service.ICalculatorService;
import java.lang.Double;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 计算器 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class CalculatorServiceImpl implements ICalculatorService {
    @Override
    public CalculatorJianFaOutBO jianFa(GromaWorldContext ctx, CalculatorEntity self, double shuA,
            double shuB, double result) {
        // @GromaUserCode-START ["4ef0214d5b10446987512f70b87416ee"]
        // 过程「减法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["4ef0214d5b10446987512f70b87416ee"]

        Double __out0 = null;
        Double __out1 = null;
         {
            // 减（arithmetic.minus） a = 数a; b = 数b; 写出: c → 结果;
            double v0 = shuA;
            double v1 = shuB;
            double r = v0 - v1;
            __out0 = r;
            result = r;
        }
         {
            // 赋值（assignment.assign） a = 结果; 写出: b → 本对象.最新结果;
            double v0 = result;
            double r = v0;
            __out1 = r;
            self.setZuiNewResult(r, ctx);
        }
        return new CalculatorJianFaOutBO(true, result);
    }

    @Override
    public CalculatorJiaFaOutBO jiaFa(GromaWorldContext ctx, CalculatorEntity self, double shuA,
            double shuB, double result) {
        // @GromaUserCode-START ["90c6614f36484147a34e9dad1dccffb2"]
        // 过程「加法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["90c6614f36484147a34e9dad1dccffb2"]

        Double __out0 = null;
        Double __out1 = null;
         {
            // 加（arithmetic.add） a = 数a; b = 数b; 写出: c → 结果;
            double v0 = shuA;
            double v1 = shuB;
            double r = v0 + v1;
            __out0 = r;
            result = r;
        }
         {
            // 赋值（assignment.assign） a = 结果; 写出: b → 本对象.最新结果;
            double v0 = result;
            double r = v0;
            __out1 = r;
            self.setZuiNewResult(r, ctx);
        }
        return new CalculatorJiaFaOutBO(true, result);
    }

    @Override
    public CalculatorChuFaOutBO chuFa(GromaWorldContext ctx, CalculatorEntity self, double shuA,
            double shuB, double result) {
        // @GromaUserCode-START ["54758b0729ed4c77a54775993a005175"]
        // 过程「除法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["54758b0729ed4c77a54775993a005175"]

        Double __out0 = null;
         {
            // 除（arithmetic.divide） a = 数a; b = 数b; 写出: c → 结果;
            double v0 = shuA;
            double v1 = shuB;
            double r = BuiltinTools.divide(v0, v1);
            __out0 = r;
            result = r;
        }
        return new CalculatorChuFaOutBO(true, result);
    }

    @Override
    public CalculatorChengFaOutBO chengFa(GromaWorldContext ctx, CalculatorEntity self, double shuA,
            double shuB, double result) {
        // @GromaUserCode-START ["947301348f2840e29de54e12517a8d4b"]
        // 过程「乘法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["947301348f2840e29de54e12517a8d4b"]

        Double __out0 = null;
        Double __out1 = null;
         {
            // 乘（arithmetic.multiply） a = 数a; b = 数b; 写出: c → 结果;
            double v0 = shuA;
            double v1 = shuB;
            double r = v0 * v1;
            __out0 = r;
            result = r;
        }
         {
            // 赋值（assignment.assign） a = 结果; 写出: b → 本对象.最新结果;
            double v0 = result;
            double r = v0;
            __out1 = r;
            self.setZuiNewResult(r, ctx);
        }
        return new CalculatorChengFaOutBO(true, result);
    }
}
