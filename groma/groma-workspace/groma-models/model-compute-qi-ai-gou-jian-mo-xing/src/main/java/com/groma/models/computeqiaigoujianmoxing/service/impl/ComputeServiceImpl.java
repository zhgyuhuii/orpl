package com.groma.models.computeqiaigoujianmoxing.service.impl;

import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiChengFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiChuFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiJiaFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiJianFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeEntity;
import com.groma.models.computeqiaigoujianmoxing.service.IComputeService;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 计算器 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class ComputeServiceImpl implements IComputeService {
    @Override
    public ComputeQiJianFaOutBO jianFa(GromaWorldContext ctx, ComputeEntity self, double shuA,
            double shuB, double result) {
        // @GromaUserCode-START ["4ef0214d5b10446987512f70b87416ee"]
        // 过程「减法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["4ef0214d5b10446987512f70b87416ee"]

         {
            // 减（arithmetic.minus） a = 数a; b = 数b;
            double v0 = shuA;
            double v1 = shuB;
            double r = v0 - v1;
        }
         {
            // 赋值（assignment.assign） a = 结果;
            double v0 = result;
            double r = v0;
        }
        return new ComputeQiJianFaOutBO(true, result);
    }

    @Override
    public ComputeQiJiaFaOutBO jiaFa(GromaWorldContext ctx, ComputeEntity self, double shuA,
            double shuB, double result) {
        // @GromaUserCode-START ["90c6614f36484147a34e9dad1dccffb2"]
        // 过程「加法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["90c6614f36484147a34e9dad1dccffb2"]

         {
            // 加（arithmetic.add） a = 数a; b = 数b;
            double v0 = shuA;
            double v1 = shuB;
            double r = v0 + v1;
        }
         {
            // 赋值（assignment.assign） a = 结果;
            double v0 = result;
            double r = v0;
        }
        return new ComputeQiJiaFaOutBO(true, result);
    }

    @Override
    public ComputeQiChuFaOutBO chuFa(GromaWorldContext ctx, ComputeEntity self, double shuA,
            double shuB, double result) {
        // @GromaUserCode-START ["54758b0729ed4c77a54775993a005175"]
        // 过程「除法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["54758b0729ed4c77a54775993a005175"]

         {
            // 除（arithmetic.divide） a = 数a; b = 数b;
            double v0 = shuA;
            double v1 = shuB;
            double r = BuiltinTools.divide(v0, v1);
        }
        return new ComputeQiChuFaOutBO(true, result);
    }

    @Override
    public ComputeQiChengFaOutBO chengFa(GromaWorldContext ctx, ComputeEntity self, double shuA,
            double shuB, double result) {
        // @GromaUserCode-START ["947301348f2840e29de54e12517a8d4b"]
        // 过程「乘法」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["947301348f2840e29de54e12517a8d4b"]

         {
            // 乘（arithmetic.multiply） a = 数a; b = 数b;
            double v0 = shuA;
            double v1 = shuB;
            double r = v0 * v1;
        }
         {
            // 赋值（assignment.assign） a = 结果;
            double v0 = result;
            double r = v0;
        }
        return new ComputeQiChengFaOutBO(true, result);
    }
}
