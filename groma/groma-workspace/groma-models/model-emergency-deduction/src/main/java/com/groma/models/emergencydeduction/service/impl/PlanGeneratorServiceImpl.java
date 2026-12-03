package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.PlanGeneratorEntity;
import com.groma.models.emergencydeduction.service.IPlanGeneratorService;
import java.lang.Double;
import java.lang.Override;
import org.springframework.stereotype.Service;

/**
 * 方案生成器 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class PlanGeneratorServiceImpl implements IPlanGeneratorService {
    @Override
    public boolean computeDisposalTime(GromaWorldContext ctx, PlanGeneratorEntity self) {
        // @GromaUserCode-START ["ezFrplTnwYOgGctzhFY"]
        // 过程「计算处置时间」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["ezFrplTnwYOgGctzhFY"]

        double catchmentSpeed = 0.0D;
        double netWaterloggingSpeed = 0.0D;
        Double __out0 = null;
        Double __out1 = null;
        Double __out2 = null;
        Double __out3 = null;
        Double __out4 = null;
         {
            // 除（arithmetic.divide） b = 换算;
            double v0 = BuiltinTools.toDoubleValue(null);
            double v1 = 3600000.0D;
            double r = BuiltinTools.divide(v0, v1);
            __out0 = r;
        }
         {
            // 乘（arithmetic.multiply） a = 除.c; b = 本对象.地面积水区.汇水面积;
            double v0 = (double) (__out0);
            double v1 = self.getSurfaceWaterloggingArea().getCatchmentArea();
            double r = v0 * v1;
            __out1 = r;
        }
         {
            // 乘（arithmetic.multiply） a = 乘.c; b = 本对象.地面积水区.径流系数; 写出: c → 汇水速度;
            double v0 = (double) (__out1);
            double v1 = self.getSurfaceWaterloggingArea().getRunoffCoeff();
            double r = v0 * v1;
            __out2 = r;
            catchmentSpeed = r;
        }
         {
            // 除（arithmetic.divide） a = 本对象.地面积水区.地表排水能力; b = 换算;
            double v0 = self.getSurfaceWaterloggingArea().getSurfaceDrainCapacity();
            double v1 = 60.0D;
            double r = BuiltinTools.divide(v0, v1);
            __out3 = r;
        }
         {
            // 减（arithmetic.minus） a = 汇水速度; b = 除.c; 写出: c → 净积水速度;
            double v0 = catchmentSpeed;
            double v1 = (double) (__out3);
            double r = v0 - v1;
            __out4 = r;
            netWaterloggingSpeed = r;
        }
        return true;
    }

    @Override
    public boolean formCandidateResponsePlan(GromaWorldContext ctx, PlanGeneratorEntity self) {
        // @GromaUserCode-START ["v9LJkTS4EvrkKheijfw"]
        // 过程「形成备选响应方案」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["v9LJkTS4EvrkKheijfw"]

        return true;
    }
}
