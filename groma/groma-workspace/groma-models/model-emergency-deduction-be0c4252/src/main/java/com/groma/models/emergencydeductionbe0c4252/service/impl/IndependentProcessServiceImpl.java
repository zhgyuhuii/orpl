package com.groma.models.emergencydeductionbe0c4252.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ChaZhaoXiaYiZhanProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.CreateNewShiJianProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.CreateRunningRelationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.DetermineBothWaterLevelsProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.DetermineJunctionFlowProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.GetStepDurationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.GuanKeyShiJianRecordProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShuiBengStateChangeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainJinRuLineProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.MetroLineReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.StationYuTrainReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.TrainReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShiJianJiBieEnum;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengRunningStateEnum;
import com.groma.models.emergencydeductionbe0c4252.service.IIndependentProcessService;
import java.lang.Override;
import java.lang.String;
import org.springframework.stereotype.Service;

/**
 * 独立过程服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class IndependentProcessServiceImpl implements IIndependentProcessService {
    @Override
    public boolean determineJunctionFlow(GromaWorldContext ctx, double flowControlElevation,
            double flowWidth, double firstSideWaterLevel, double currentFlowRate,
            double firstSideWaterVolume, boolean firstFlowsToSecond, double secondSideWaterVolume,
            double stepFlowVolume, double secondSideWaterLevel, long stepSeconds,
            double flowCoeff) {
        // @GromaUserCode-START ["4b19b9f71d134f588bb6407e2dee8e49"]
        // 过程「确定连接处过水情况」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["4b19b9f71d134f588bb6407e2dee8e49"]

        return new DetermineJunctionFlowProcessTask(ctx, flowControlElevation, flowWidth, firstSideWaterLevel, currentFlowRate, firstSideWaterVolume, firstFlowsToSecond, secondSideWaterVolume, stepFlowVolume, secondSideWaterLevel, stepSeconds, flowCoeff).startTopLevel();
    }

    @Override
    public boolean trainJinRuLine(GromaWorldContext ctx, TrainReadOnly train,
            MetroLineReadOnly line, LineWithTrainEntity runningRelation,
            StationYuTrainReadOnly currentParkedRelation, double jinRuLineMileage) {
        // @GromaUserCode-START ["712d0d0c239a41e79b7b4ebbdf98f74a"]
        // 过程「列车进入线路」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["712d0d0c239a41e79b7b4ebbdf98f74a"]

        return new TrainJinRuLineProcessTask(ctx, train, line, runningRelation, currentParkedRelation, jinRuLineMileage).startTopLevel();
    }

    @Override
    public boolean determineBothWaterLevels(GromaWorldContext ctx, double firstSideFloorElevation,
            double firstSideWaterLevel, double firstSideDepth, double secondSideWaterLevel,
            double secondSideFloorElevation, double secondSideDepth) {
        // @GromaUserCode-START ["f3209b88378344bf9007d2f37a14b396"]
        // 过程「确定两端水位」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["f3209b88378344bf9007d2f37a14b396"]

        return new DetermineBothWaterLevelsProcessTask(ctx, firstSideFloorElevation, firstSideWaterLevel, firstSideDepth, secondSideWaterLevel, secondSideFloorElevation, secondSideDepth).startTopLevel();
    }

    @Override
    public boolean guanKeyShiJianRecord(GromaWorldContext ctx, String shiJianContent,
            ShiJianJiBieEnum shiJianJiBie) {
        // @GromaUserCode-START ["1c1a893344694c1fb4b0137ba913c8e1"]
        // 过程「关键事件记录」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["1c1a893344694c1fb4b0137ba913c8e1"]

        return new GuanKeyShiJianRecordProcessTask(ctx, shiJianContent, shiJianJiBie).startTopLevel();
    }

    @Override
    public GromaProcessTask getStepDuration(GromaWorldContext ctx, long stepSeconds) {
        // @GromaUserCode-START ["6470f8dd90d4403797502d919a83f64e"]
        // 过程「获取本步时长」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["6470f8dd90d4403797502d919a83f64e"]

        GromaProcessTask task = new GetStepDurationProcessTask(ctx, stepSeconds);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean chaZhaoXiaYiZhan(GromaWorldContext ctx, boolean found) {
        // @GromaUserCode-START ["83e884099f1740a2b714d1cf935ea7b9"]
        // 过程「查找下一站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["83e884099f1740a2b714d1cf935ea7b9"]

        return new ChaZhaoXiaYiZhanProcessTask(ctx, found).startTopLevel();
    }

    @Override
    public boolean shuiBengStateChange(GromaWorldContext ctx, String name,
            ShuiBengRunningStateEnum shuiBengRunningState) {
        // @GromaUserCode-START ["6bb70738689f40b4a136eedebd43be4d"]
        // 过程「水泵状态变化」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["6bb70738689f40b4a136eedebd43be4d"]

        return new ShuiBengStateChangeProcessTask(ctx, name, shuiBengRunningState).startTopLevel();
    }

    @Override
    public boolean createNewShiJian(GromaWorldContext ctx) {
        // @GromaUserCode-START ["14b26236d04b4786a0f155a68a567a88"]
        // 过程「创建新事件」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["14b26236d04b4786a0f155a68a567a88"]

        return new CreateNewShiJianProcessTask(ctx).startTopLevel();
    }

    @Override
    public boolean createRunningRelation(GromaWorldContext ctx) {
        // @GromaUserCode-START ["4d2ce0d5a9df46a1bd4d889be9c1f7f1"]
        // 过程「创建运行关联」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["4d2ce0d5a9df46a1bd4d889be9c1f7f1"]

        return new CreateRunningRelationProcessTask(ctx).startTopLevel();
    }
}
