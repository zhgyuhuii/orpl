package com.groma.models.calculatoraigoujianmoxing.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.engine.process.CalculatorChengFaProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.CalculatorChuFaProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.CalculatorJiaFaProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.CalculatorJianFaProcessTask;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.service.ICalculatorService;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 计算器 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class CalculatorServiceImpl implements ICalculatorService {
    @Override
    public boolean jianFa(GromaWorldContext ctx, CalculatorEntity self, double shuA, double shuB,
            double result) {
        // @GromaUserCode-START ["4ef0214d5b10446987512f70b87416ee"]
        // 过程「减法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["4ef0214d5b10446987512f70b87416ee"]

        return new CalculatorJianFaProcessTask(ctx, self, shuA, shuB, result).startTopLevel();
    }

    @Override
    public boolean jiaFa(GromaWorldContext ctx, CalculatorEntity self, double shuA, double shuB,
            double result) {
        // @GromaUserCode-START ["90c6614f36484147a34e9dad1dccffb2"]
        // 过程「加法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["90c6614f36484147a34e9dad1dccffb2"]

        return new CalculatorJiaFaProcessTask(ctx, self, shuA, shuB, result).startTopLevel();
    }

    @Override
    public boolean chuFa(GromaWorldContext ctx, CalculatorEntity self, double shuA, double shuB,
            double result) {
        // @GromaUserCode-START ["54758b0729ed4c77a54775993a005175"]
        // 过程「除法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["54758b0729ed4c77a54775993a005175"]

        return new CalculatorChuFaProcessTask(ctx, self, shuA, shuB, result).startTopLevel();
    }

    @Override
    public boolean chengFa(GromaWorldContext ctx, CalculatorEntity self, double shuA, double shuB,
            double result) {
        // @GromaUserCode-START ["947301348f2840e29de54e12517a8d4b"]
        // 过程「乘法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["947301348f2840e29de54e12517a8d4b"]

        return new CalculatorChengFaProcessTask(ctx, self, shuA, shuB, result).startTopLevel();
    }
}
