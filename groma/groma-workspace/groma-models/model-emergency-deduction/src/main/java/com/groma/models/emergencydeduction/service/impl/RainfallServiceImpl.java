package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.engine.process.RainfallRainfallProcessTask;
import com.groma.models.emergencydeduction.model.entity.RainfallEntity;
import com.groma.models.emergencydeduction.service.IRainfallService;
import java.lang.Double;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * 降雨 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class RainfallServiceImpl implements IRainfallService {
    @Override
    public boolean getRainfallSeries(GromaWorldContext ctx, RainfallEntity self,
            Map<Long, Double> newRainfallSeries, Map<Long, Double> originalRainfallSeries) {
        // @GromaUserCode-START ["8fc86200cd7e4a48a15b6d8782cb800a"]
        // 过程「获取雨量序列」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["8fc86200cd7e4a48a15b6d8782cb800a"]

        if (originalRainfallSeries == null) {
            return false;
        }
        String __out1 = null;
        if (!this.procedure1(ctx, self, newRainfallSeries)) {
            return false;
        }
         {
            // 键值对转文本（innerCollectionMap.keyValueToText）
            String r = BuiltinTools.toJsonText(originalRainfallSeries);
            __out1 = r;
        }
         {
            // 文本转键值对（innerCollectionMap.textToKeyValue） 文本 = 键值对转文本.文本;
            String v0 = __out1;
            BuiltinTools.textToKeyValueInto(newRainfallSeries, v0);
        }
        return true;
    }

    @Override
    public GromaProcessTask rainfall(GromaWorldContext ctx, RainfallEntity self,
            Map<Long, Double> rainfallSeries, double currentRainIntensity,
            double cumulativeRainfall) {
        // @GromaUserCode-START ["gBuS0gKq7jd1fw7Zfmy"]
        // 过程「降雨」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["gBuS0gKq7jd1fw7Zfmy"]

        GromaProcessTask task = new RainfallRainfallProcessTask(ctx, self, rainfallSeries, currentRainIntensity, cumulativeRainfall);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean procedure1(GromaWorldContext ctx, RainfallEntity self, Map<Long, Double> text1) {
        // @GromaUserCode-START ["92138cf35daa4b36ba3173891e6197a5"]
        // 过程「过程1」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["92138cf35daa4b36ba3173891e6197a5"]

        // --- 编译转译自画布过程代码 (原始行数: 1) ---
        com.groma.base.engine.BuiltinTools.clearCollection(text1);
        return true;
    }
}
