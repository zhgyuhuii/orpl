package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.engine.process.DetermineJunctionFlowProcessTask;
import com.groma.models.emergencydeduction.engine.process.GetStepDurationProcessTask;
import com.groma.models.emergencydeduction.model.bo.DetermineBothWaterLevelsOutBO;
import com.groma.models.emergencydeduction.model.bo.FindAheadStationOutBO;
import com.groma.models.emergencydeduction.model.bo.TrainPassTimeOutBO;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianQiangEntity;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.MetroLineReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.TrainReadOnly;
import com.groma.models.emergencydeduction.model.enums.ShiJianJiBieEnum;
import com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum;
import com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum;
import com.groma.models.emergencydeduction.service.IIndependentProcessService;
import java.lang.Boolean;
import java.lang.Double;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import org.springframework.stereotype.Service;

/**
 * 独立过程 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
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
    public boolean waterloggingStateBoBao(GromaWorldContext ctx, String name,
            WaterloggingStateEnum waterloggingState) {
        // @GromaUserCode-START ["980ed12d959847118a7e83b1eb5370b5"]
        // 过程「积水状态播报」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["980ed12d959847118a7e83b1eb5370b5"]

        if (waterloggingState == null) {
            return false;
        }
        ShiJianJiBieEnum shiJianJiBie = ShiJianJiBieEnum.GUAN_KEY;
        String __out0 = null;
         {
            // 拼接文本（text.splicingText） 文本1 = 名称; 文本2 = 定值2edbde97052946868ecdb19586c93741; 文本3 = 积水状态;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out0 = r;
        }
        if (!this.guanKeyShiJianRecord(ctx, __out0, shiJianJiBie)) {
            return false;
        }
        return true;
    }

    @Override
    public TrainPassTimeOutBO trainWithTime(GromaWorldContext ctx, TrainReadOnly train,
            MetroLineReadOnly line, LineWithTrainEntity runningRelation,
            StationWithParkedTrainReadOnly currentParkedRelation, double inflowSide) {
        // @GromaUserCode-START ["712d0d0c239a41e79b7b4ebbdf98f74a"]
        // 过程「列车进入线路」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["712d0d0c239a41e79b7b4ebbdf98f74a"]

        if (train == null) {
            return new TrainPassTimeOutBO(false, null);
        }
        if (line == null) {
            return new TrainPassTimeOutBO(false, null);
        }
        if (currentParkedRelation == null) {
            return new TrainPassTimeOutBO(false, null);
        }
        LineWithTrainEntity runningRelation2 = null;
        MetroLineEntity __out1 = null;
        TrainEntity __out2 = null;
        StationWithParkedTrainEntity __out3 = null;
        Double __out4 = null;
        Boolean __out5 = null;
        MetroLineEntity __out6 = null;
        LineWithTrainEntity __out7 = null;
        if (!this.createRunningRelation(ctx)) {
            return new com.groma.models.emergencydeduction.model.bo.TrainPassTimeOutBO(false, null);
        }
        // 生成：运行关联
        runningRelation2 = ctx.spawn(new LineWithTrainEntity(ctx.nextInstanceId("LineWithTrain")));
         {
            // 指向（assignment.assignRef） a = 线路; 写出: b → 运行关联.地铁线路;
            MetroLineReadOnly v0 = line;
            MetroLineReadOnly r = v0;
            __out1 = (MetroLineEntity) (r);
            runningRelation2.setMetroLine((MetroLineEntity) (r), ctx);
        }
         {
            // 指向（assignment.assignRef） a = 列车; 写出: b → 运行关联.列车;
            TrainReadOnly v0 = train;
            TrainReadOnly r = v0;
            __out2 = (TrainEntity) (r);
            runningRelation2.setTrain((TrainEntity) (r), ctx);
        }
         {
            // 指向（assignment.assignRef） a = 当前停靠关联; 写出: b → 运行关联.当前停靠关联;
            StationWithParkedTrainReadOnly v0 = currentParkedRelation;
            StationWithParkedTrainReadOnly r = v0;
            __out3 = (StationWithParkedTrainEntity) (r);
            runningRelation2.setCurrentParkedRelation((StationWithParkedTrainEntity) (r), ctx);
        }
         {
            // 赋值（assignment.assign） a = 进入线路里程; 写出: b → 运行关联.当前线路里程;
            double v0 = inflowSide;
            double r = v0;
            __out4 = r;
            runningRelation2.setCurrentLineMileage(r, ctx);
        }
         {
            // 赋值（assignment.assign） a = 是否到达终点站; 写出: b → 运行关联.是否到达终点站;
            boolean v0 = false;
            boolean r = v0;
            __out5 = r;
            runningRelation2.setArriveTerminalStation(r, ctx);
        }
         {
            // 指向（assignment.assignRef） a = 线路; 写出: b → 运行关联.列车.当前线路;
            MetroLineReadOnly v0 = line;
            MetroLineReadOnly r = v0;
            __out6 = (MetroLineEntity) (r);
            runningRelation2.getTrain().setCurrentLine((MetroLineEntity) (r), ctx);
        }
         {
            // 指向（assignment.assignRef） a = 运行关联; 写出: b → 运行关联;
            LineWithTrainEntity v0 = runningRelation2;
            LineWithTrainEntity r = v0;
            __out7 = r;
            runningRelation = r;
        }
        return new TrainPassTimeOutBO(true, runningRelation);
    }

    @Override
    public DetermineBothWaterLevelsOutBO determineBothWaterLevels(GromaWorldContext ctx,
            double firstSideFloorElevation, double firstSideWaterLevel, double firstSideDepth,
            double secondSideWaterLevel, double secondSideFloorElevation, double secondSideDepth) {
        // @GromaUserCode-START ["f3209b88378344bf9007d2f37a14b396"]
        // 过程「确定两端水位」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["f3209b88378344bf9007d2f37a14b396"]

        Double __out0 = null;
        Double __out1 = null;
         {
            // 加（arithmetic.add） a = 第一侧底高程; b = 第一侧水深; 写出: c → 第一侧水面高程;
            double v0 = firstSideFloorElevation;
            double v1 = firstSideDepth;
            double r = v0 + v1;
            __out0 = r;
            firstSideWaterLevel = r;
        }
         {
            // 加（arithmetic.add） a = 第二侧底高程; b = 第二侧水深; 写出: c → 第二侧水面高程;
            double v0 = secondSideFloorElevation;
            double v1 = secondSideDepth;
            double r = v0 + v1;
            __out1 = r;
            secondSideWaterLevel = r;
        }
        return new DetermineBothWaterLevelsOutBO(true, firstSideWaterLevel, secondSideWaterLevel);
    }

    @Override
    public boolean guanKeyShiJianRecord(GromaWorldContext ctx, String shiJianContent,
            ShiJianJiBieEnum shiJianJiBie) {
        // @GromaUserCode-START ["1c1a893344694c1fb4b0137ba913c8e1"]
        // 过程「关键事件记录」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["1c1a893344694c1fb4b0137ba913c8e1"]

        if (shiJianJiBie == null) {
            return false;
        }
        ShiJianEntity newShiJian = null;
        String __out1 = null;
        ShiJianJiBieEnum __out2 = null;
        Long __out3 = null;
        if (!this.createNewShiJian(ctx)) {
            return false;
        }
        // 生成：新事件
        newShiJian = ctx.spawn(new ShiJianEntity(ctx.nextInstanceId("ShiJian")));
         {
            // 赋值（assignment.assign） a = 事件内容; 写出: b → 新事件.事件内容;
            String v0 = shiJianContent;
            String r = v0;
            __out1 = r;
            newShiJian.setShiJianContent(r, ctx);
        }
         {
            // 赋值（assignment.assign） a = 事件级别; 写出: b → 新事件.事件级别;
            ShiJianJiBieEnum v0 = shiJianJiBie;
            ShiJianJiBieEnum r = v0;
            __out2 = r;
            newShiJian.setShiJianJiBie(r, ctx);
        }
         {
            // 赋值（assignment.assign） a = 仿真时间.时间日期; 写出: b → 新事件.时间;
            long v0 = ctx.currentWorldTimeMs();
            long r = v0;
            __out3 = r;
            newShiJian.setTime(r, ctx);
        }
         {
            // 头部增加元素（innerCollectionArray.addHead） 元素 = 新事件;
            ShiJianEntity v0 = newShiJian;
            BuiltinTools.addHead(((ShiJianQiangEntity) ((BaseSimEntity) ctx.namedInstance("f0b7dc12a655412a88efc9bb4732ec75"))).getShiJianList(), v0);
        }
        return true;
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
    public FindAheadStationOutBO findAheadStation(GromaWorldContext ctx, boolean found) {
        // @GromaUserCode-START ["83e884099f1740a2b714d1cf935ea7b9"]
        // 过程「查找下一站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["83e884099f1740a2b714d1cf935ea7b9"]

        long directionFactor = 0L;
        long stationIdentifier = 1L;
        double nearestDistance = 0.0D;
        double candidateDistance = 0.0D;
        Boolean __out0 = null;
        Long __out1 = null;
        Long __out2 = null;
        Boolean __out3 = null;
        Boolean __out4 = null;
        Boolean __out5 = null;
        Boolean __out6 = null;
        Object __out7 = null;
        Object __out8 = null;
        Boolean __out10 = null;
        Double __out11 = null;
        Boolean __out13 = null;
        Boolean __out14 = null;
        java.util.ArrayDeque<Integer> __q = new java.util.ArrayDeque<>(17);
        __q.addLast(0);
        int __guard = 0;
        while (!__q.isEmpty()) {
            if (++__guard > 10000) {
                ctx.recordPublicProblem("零时间循环超过安全配额: 查找下一站");
                return new FindAheadStationOutBO(false, false);
            }
            switch (__q.removeFirst()) {
                case 0 -> {
                     {
                        // 等于（compare.eq） b = 里程增大方向;
                        Object v0 = null;
                        Boolean v1 = true;
                        boolean r = BuiltinTools.eq(v0, v1);
                        __out0 = r;
                    }
                    if (BuiltinTools.judge(__out0, "=", "false")) {
                        __q.addLast(1);
                    }
                    if (BuiltinTools.judge(__out0, "=", "true")) {
                        __q.addLast(2);
                    }
                }
                case 1 -> {
                     {
                        // 赋值（assignment.assign） a = 里程减小方向; 写出: b → 方向系数;
                        long v0 = -1L;
                        long r = v0;
                        __out1 = r;
                        directionFactor = r;
                    }
                    __q.addLast(3);
                }
                case 2 -> {
                     {
                        // 赋值（assignment.assign） a = 里程增大方向; 写出: b → 方向系数;
                        long v0 = 1L;
                        long r = v0;
                        __out2 = r;
                        directionFactor = r;
                    }
                    __q.addLast(3);
                }
                case 3 -> {
                     {
                        // 大于等于（compare.ge） b = 车站标识;
                        double v0 = BuiltinTools.toDoubleValue(null);
                        double v1 = stationIdentifier;
                        boolean r = v0 >= v1;
                        __out3 = r;
                    }
                    if (BuiltinTools.judge(__out3, "=", "false")) {
                        __q.addLast(4);
                    }
                }
                case 4 -> {
                     {
                        // 大于（compare.gt） a = 最近距离; b = 定值584ce308543241a398762b3685167615;
                        double v0 = nearestDistance;
                        double v1 = 0L;
                        boolean r = v0 > v1;
                        __out4 = r;
                    }
                    if (BuiltinTools.judge(__out4, "=", "false")) {
                        __q.addLast(5);
                    }
                    if (BuiltinTools.judge(__out4, "=", "true")) {
                        __q.addLast(6);
                    }
                }
                case 5 -> {
                     {
                        // 赋值（assignment.assign） a = 未找到; 写出: b → 是否找到;
                        boolean v0 = false;
                        boolean r = v0;
                        __out5 = r;
                        found = r;
                    }
                }
                case 6 -> {
                     {
                        // 赋值（assignment.assign） a = 找到; 写出: b → 是否找到;
                        boolean v0 = true;
                        boolean r = v0;
                        __out6 = r;
                        found = r;
                    }
                }
                case 7 -> {
                     {
                        // 减（arithmetic.minus）
                        double v0 = BuiltinTools.toDoubleValue(null);
                        double v1 = BuiltinTools.toDoubleValue(null);
                        double r = v0 - v1;
                        __out7 = r;
                    }
                    __q.addLast(8);
                }
                case 8 -> {
                     {
                        // 乘（arithmetic.multiply） a = 减.c; b = 方向系数; 写出: c → 候选距离;
                        double v0 = BuiltinTools.toDoubleValue(__out7);
                        double v1 = directionFactor;
                        double r = v0 * v1;
                        __out8 = r;
                        candidateDistance = r;
                    }
                    __q.addLast(10);
                }
                case 9 -> {
                     {
                        // 赋值（assignment.assign）
                        Object v0 = null;
                        Object r = v0;
                    }
                    __q.addLast(12);
                }
                case 10 -> {
                     {
                        // 大于（compare.gt） a = 候选距离; b = 定值584ce308543241a398762b3685167615;
                        double v0 = candidateDistance;
                        double v1 = 0L;
                        boolean r = v0 > v1;
                        __out10 = r;
                    }
                    if (BuiltinTools.judge(__out10, "=", "false")) {
                        __q.addLast(12);
                    }
                    if (BuiltinTools.judge(__out10, "=", "true")) {
                        __q.addLast(13);
                    }
                }
                case 11 -> {
                     {
                        // 赋值（assignment.assign） a = 候选距离; 写出: b → 最近距离;
                        double v0 = candidateDistance;
                        double r = v0;
                        __out11 = r;
                        nearestDistance = r;
                    }
                    __q.addLast(9);
                }
                case 12 -> {
                     {
                        // 递增（automatic.inc） a = 车站标识; 写出: a → 车站标识;
                        long v0 = stationIdentifier;
                        stationIdentifier = v0 + 1L;
                    }
                    __q.addLast(3);
                }
                case 13 -> {
                     {
                        // 等于（compare.eq） a = 最近距离; b = 定值584ce308543241a398762b3685167615;
                        Double v0 = nearestDistance;
                        Long v1 = 0L;
                        boolean r = BuiltinTools.eq(v0, v1);
                        __out13 = r;
                    }
                    if (BuiltinTools.judge(__out13, "=", "true")) {
                        __q.addLast(11);
                    }
                    if (BuiltinTools.judge(__out13, "=", "false")) {
                        __q.addLast(14);
                    }
                }
                case 14 -> {
                     {
                        // 小于（compare.lt） a = 候选距离; b = 最近距离;
                        double v0 = candidateDistance;
                        double v1 = nearestDistance;
                        boolean r = v0 < v1;
                        __out14 = r;
                    }
                    if (BuiltinTools.judge(__out14, "=", "true")) {
                        __q.addLast(11);
                    }
                    if (BuiltinTools.judge(__out14, "=", "false")) {
                        __q.addLast(12);
                    }
                }
                default -> {}
            }
        }
        return new FindAheadStationOutBO(true, found);
    }

    @Override
    public boolean shuiBengStateChange(GromaWorldContext ctx, String name,
            ShuiBengRunningStateEnum shuiBengRunningState) {
        // @GromaUserCode-START ["6bb70738689f40b4a136eedebd43be4d"]
        // 过程「水泵状态变化」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["6bb70738689f40b4a136eedebd43be4d"]

        if (shuiBengRunningState == null) {
            return false;
        }
         {
            // 拼接文本（text.splicingText） 文本1 = 名称; 文本2 = 定值0181aa7ad0e5498885999c99f08423fa; 文本3 = 水泵运行状态;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
        }
        return true;
    }

    @Override
    public boolean createNewShiJian(GromaWorldContext ctx) {
        // @GromaUserCode-START ["14b26236d04b4786a0f155a68a567a88"]
        // 过程「创建新事件」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["14b26236d04b4786a0f155a68a567a88"]

        return true;
    }

    @Override
    public boolean createRunningRelation(GromaWorldContext ctx) {
        // @GromaUserCode-START ["4d2ce0d5a9df46a1bd4d889be9c1f7f1"]
        // 过程「创建运行关联」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["4d2ce0d5a9df46a1bd4d889be9c1f7f1"]

        return true;
    }
}
