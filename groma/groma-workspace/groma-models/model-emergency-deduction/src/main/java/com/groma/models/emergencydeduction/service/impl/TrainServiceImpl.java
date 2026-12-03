package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.engine.process.TrainAdvanceAlongSectionProcessTask;
import com.groma.models.emergencydeduction.engine.process.TrainFaCheZhunBeiProcessTask;
import com.groma.models.emergencydeduction.engine.process.TrainPassTimeProcessTask2;
import com.groma.models.emergencydeduction.engine.process.TrainSectionRunProcessTask;
import com.groma.models.emergencydeduction.engine.process.TrainStoppedAtStationProcessTask;
import com.groma.models.emergencydeduction.engine.process.TrainTwoPassengerFlowProcessTask;
import com.groma.models.emergencydeduction.engine.process.TrainTwoSectionProcessTask;
import com.groma.models.emergencydeduction.model.bo.TrainWithPassengerFlowOutBO;
import com.groma.models.emergencydeduction.model.bo.TrainZhengLiArriveStationBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.TrainZhengLiDepartBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.TrainZhengLiStartStoppedAtStationBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.TrainZhengLiStoppedAtStationEndBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.SectionWithTrain2Entity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.MetroSectionReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.SectionWithTrain2ReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.StationReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly;
import com.groma.models.emergencydeduction.model.enums.ShiJianJiBieEnum;
import com.groma.models.emergencydeduction.model.enums.TrainStateEnum;
import com.groma.models.emergencydeduction.service.IIndependentProcessService;
import com.groma.models.emergencydeduction.service.ITrainService;
import java.lang.Double;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * 列车 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class TrainServiceImpl implements ITrainService {
    private final IIndependentProcessService independentProcessService;

    public TrainServiceImpl(@Lazy IIndependentProcessService independentProcessService) {
        this.independentProcessService = independentProcessService;
    }

    @Override
    public GromaProcessTask stoppedAtStation(GromaWorldContext ctx, TrainEntity self,
            StationWithParkedTrainEntity currentParkedRelation) {
        // @GromaUserCode-START ["b4991ae9864a4b67ba3223b607170e2c"]
        // 过程「停站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["b4991ae9864a4b67ba3223b607170e2c"]

        GromaProcessTask task = new TrainStoppedAtStationProcessTask(ctx, self, currentParkedRelation);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean enterStation(GromaWorldContext ctx, TrainEntity self) {
        // @GromaUserCode-START ["8b8a191ab3ee4ade925742c9b27dc55d"]
        // 过程「进站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["8b8a191ab3ee4ade925742c9b27dc55d"]

         {
            // 清空（assignment.clear） a = 本对象.当前速度; 写出: a → 本对象.当前速度;
            self.setCurrentSpeed(0.0D, ctx);
            // 输出转换：本对象.列车状态 → 停站
            self.setTrainState(TrainStateEnum.STOPPED_AT_STATION, ctx);
        }
        return true;
    }

    @Override
    public boolean forcedStop(GromaWorldContext ctx, TrainEntity self) {
        // @GromaUserCode-START ["90395e4cf1f34295a4ff35fbfdf22280"]
        // 过程「迫停」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["90395e4cf1f34295a4ff35fbfdf22280"]

         {
            // 清空（assignment.clear）
        }
        return true;
    }

    @Override
    public TrainZhengLiStoppedAtStationEndBoBaoContentOutBO zhengLiStoppedAtStationEndBoBaoContent(
            GromaWorldContext ctx, TrainEntity self, String stationName, String boBaoZhengWen) {
        // @GromaUserCode-START ["00e1ecd0cd0e46d491fc84b4b8f0e89a"]
        // 过程「整理停站结束播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["00e1ecd0cd0e46d491fc84b4b8f0e89a"]

        String __out0 = null;
        String __out1 = null;
         {
            // 拼接文本（text.splicingText） 文本1 = 本对象.名称; 文本2 = 定值f08ab11a34c4400e8bd8fb9f6f36747b; 文本3 = 车站名称;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out0 = r;
        }
         {
            // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值e5b9b307e6c944ca81237a969899b73d; 写出: 结果文本 → 播报正文;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out1 = r;
            boBaoZhengWen = r;
        }
        return new TrainZhengLiStoppedAtStationEndBoBaoContentOutBO(true, boBaoZhengWen);
    }

    @Override
    public boolean determineNextFlow(GromaWorldContext ctx, TrainEntity self,
            StationWithParkedTrainReadOnly currentParkedRelation, StationEntity targetStation) {
        // @GromaUserCode-START ["8dc2fb4c8ff847a593668e65a6d21a0a"]
        // 过程「确定下一站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["8dc2fb4c8ff847a593668e65a6d21a0a"]

        return new TrainPassTimeProcessTask2(ctx, self, currentParkedRelation, targetStation).startTopLevel();
    }

    @Override
    public boolean faCheZhunBei(GromaWorldContext ctx, TrainEntity self,
            boolean arriveTerminalStation, StationWithParkedTrainReadOnly currentParkedRelation,
            boolean time) {
        // @GromaUserCode-START ["94b1a4603f0d42b3a4ac052c23574c08"]
        // 过程「发车准备」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["94b1a4603f0d42b3a4ac052c23574c08"]

        return new TrainFaCheZhunBeiProcessTask(ctx, self, arriveTerminalStation, currentParkedRelation, time).startTopLevel();
    }

    @Override
    public boolean determineSectionFlowLevels(GromaWorldContext ctx, TrainEntity self,
            StationReadOnly departureStation, MetroSectionEntity runSection,
            StationReadOnly targetStation) {
        // @GromaUserCode-START ["bd278e90714846c3ae0b62155038aaf4"]
        // 过程「确定行驶区间」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["bd278e90714846c3ae0b62155038aaf4"]

        return new TrainTwoPassengerFlowProcessTask(ctx, self, departureStation, runSection, targetStation).startTopLevel();
    }

    @Override
    public TrainWithPassengerFlowOutBO arrivedTime(GromaWorldContext ctx, TrainEntity self,
            SectionWithTrain2ReadOnly currentRunningRelation,
            StationWithParkedTrainEntity currentParkedRelation) {
        // @GromaUserCode-START ["3ed48efb20304acf861ea69ac4df472f"]
        // 过程「到达站点」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["3ed48efb20304acf861ea69ac4df472f"]

        if (currentRunningRelation == null) {
            return new TrainWithPassengerFlowOutBO(false, null);
        }
        StationWithParkedTrainEntity tempDockingRelation = null;
        ShiJianJiBieEnum waterway = ShiJianJiBieEnum.GUAN_KEY;
        StationEntity __out1 = null;
        TrainEntity __out2 = null;
        StationWithParkedTrainEntity __out3 = null;
        TrainZhengLiArriveStationBoBaoContentOutBO __res4 = null;
        if (!this.generateDockingRelation(ctx, self)) {
            return new com.groma.models.emergencydeduction.model.bo.TrainWithPassengerFlowOutBO(false, null);
        }
        // 生成：临时停靠关联
        tempDockingRelation = ctx.spawn(new StationWithParkedTrainEntity(ctx.nextInstanceId("StationWithParkedTrain")));
         {
            // 指向（assignment.assignRef） a = 当前行驶关系.目标车站; 写出: b → 临时停靠关联.车站;
            StationEntity v0 = currentRunningRelation.getTargetStation();
            StationEntity r = v0;
            __out1 = r;
            tempDockingRelation.setStation(r, ctx);
        }
         {
            // 指向（assignment.assignRef） a = 当前行驶关系.列车; 写出: b → 临时停靠关联.列车;
            TrainEntity v0 = currentRunningRelation.getTrain();
            TrainEntity r = v0;
            __out2 = r;
            tempDockingRelation.setTrain(r, ctx);
        }
         {
            // 指向（assignment.assignRef） a = 临时停靠关联; 写出: b → 当前停靠关系;
            StationWithParkedTrainEntity v0 = tempDockingRelation;
            StationWithParkedTrainEntity r = v0;
            __out3 = r;
            currentParkedRelation = r;
        }
        __res4 = this.zhengLiArriveStationBoBaoContent(ctx, self, currentParkedRelation.getStation().getName(), "");
        if (!__res4.isSucceeded()) {
            return new com.groma.models.emergencydeduction.model.bo.TrainWithPassengerFlowOutBO(false, null);
        }
        if (!this.independentProcessService.guanKeyShiJianRecord(ctx, __res4.getBoBaoContent(), waterway)) {
            return new com.groma.models.emergencydeduction.model.bo.TrainWithPassengerFlowOutBO(false, null);
        }
        if (!this.enterStation(ctx, self)) {
            return new com.groma.models.emergencydeduction.model.bo.TrainWithPassengerFlowOutBO(false, null);
        }
        return new TrainWithPassengerFlowOutBO(true, currentParkedRelation);
    }

    @Override
    public boolean advanceAlongSection(GromaWorldContext ctx, TrainEntity self,
            MetroSectionReadOnly metroSection, StationReadOnly targetStation, double travelInterval,
            double travelledDistance, boolean alongIncreasingMileage, double currentLineMileage) {
        // @GromaUserCode-START ["2acffbee4aea4defb41f1bb4bfea8ad7"]
        // 过程「沿区间前进」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["2acffbee4aea4defb41f1bb4bfea8ad7"]

        return new TrainAdvanceAlongSectionProcessTask(ctx, self, metroSection, targetStation, travelInterval, travelledDistance, alongIncreasingMileage, currentLineMileage).startTopLevel();
    }

    @Override
    public boolean inflowSection(GromaWorldContext ctx, TrainEntity self,
            StationWithParkedTrainReadOnly currentParkedRelation,
            SectionWithTrain2Entity currentRunningRelation) {
        // @GromaUserCode-START ["b5ba1c22ab084b48878a54ca62aa96f4"]
        // 过程「进入区间」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["b5ba1c22ab084b48878a54ca62aa96f4"]

        return new TrainTwoSectionProcessTask(ctx, self, currentParkedRelation, currentRunningRelation).startTopLevel();
    }

    @Override
    public TrainZhengLiDepartBoBaoContentOutBO zhengLiDepartBoBaoContent(GromaWorldContext ctx,
            TrainEntity self, String stationEvacuation, String boBaoContent) {
        // @GromaUserCode-START ["799b1451e869473ebeba55c513adf85d"]
        // 过程「整理离站播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["799b1451e869473ebeba55c513adf85d"]

        String __out0 = null;
         {
            // 拼接文本（text.splicingText） 文本1 = 本对象.名称; 文本2 = 定值1e0203c4fa154365b265193299060a80; 文本3 = 车站名; 写出: 结果文本 → 播报内容;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out0 = r;
            boBaoContent = r;
        }
        return new TrainZhengLiDepartBoBaoContentOutBO(true, boBaoContent);
    }

    @Override
    public GromaProcessTask sectionRun(GromaWorldContext ctx, TrainEntity self,
            SectionWithTrain2Entity currentRunningRelation, double currentLineMileage,
            boolean alongIncreasingMileage) {
        // @GromaUserCode-START ["BubMgjTXeY6IhWjh0lr"]
        // 过程「区间行驶」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["BubMgjTXeY6IhWjh0lr"]

        GromaProcessTask task = new TrainSectionRunProcessTask(ctx, self, currentRunningRelation, currentLineMileage, alongIncreasingMileage);
        ctx.launch(task);
        return task;
    }

    @Override
    public TrainZhengLiArriveStationBoBaoContentOutBO zhengLiArriveStationBoBaoContent(
            GromaWorldContext ctx, TrainEntity self, String stationEvacuation,
            String boBaoContent) {
        // @GromaUserCode-START ["395564f2fb0e488cb13e71e8ba730e98"]
        // 过程「整理到达车站播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["395564f2fb0e488cb13e71e8ba730e98"]

        String __out0 = null;
         {
            // 拼接文本（text.splicingText） 文本1 = 本对象.名称; 文本2 = 定值48dff7461c6440dcaf3e98675cdec201; 文本3 = 车站名; 写出: 结果文本 → 播报内容;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out0 = r;
            boBaoContent = r;
        }
        return new TrainZhengLiArriveStationBoBaoContentOutBO(true, boBaoContent);
    }

    @Override
    public boolean depart(GromaWorldContext ctx, TrainEntity self,
            StationWithParkedTrainEntity currentParkedRelation) {
        // @GromaUserCode-START ["db07a139cb484550ae3f3f88d777d8ee"]
        // 过程「离站」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["db07a139cb484550ae3f3f88d777d8ee"]

        if (currentParkedRelation == null) {
            return false;
        }
        ShiJianJiBieEnum puTongShiJian = ShiJianJiBieEnum.PU_TONG;
        Long __out0 = null;
        Double __out1 = null;
        TrainZhengLiDepartBoBaoContentOutBO __res2 = null;
         {
            // 赋值（assignment.assign） a = 仿真时间.时间日期; 写出: b → 当前停靠关联.实际离站时刻;
            long v0 = ctx.currentWorldTimeMs();
            long r = v0;
            __out0 = r;
            currentParkedRelation.setActualDepartureTime(r, ctx);
        }
         {
            // 赋值（assignment.assign） a = 本对象.行驶速度; 写出: b → 本对象.当前速度;
            double v0 = self.getTravelSpeed();
            double r = v0;
            __out1 = r;
            self.setCurrentSpeed(r, ctx);
            // 输出转换：本对象.列车状态 → 行驶
            self.setTrainState(TrainStateEnum.RUN, ctx);
        }
        __res2 = this.zhengLiDepartBoBaoContent(ctx, self, currentParkedRelation.getStation().getName(), "");
        if (!__res2.isSucceeded()) {
            return false;
        }
        if (!this.independentProcessService.guanKeyShiJianRecord(ctx, __res2.getBoBaoContent(), puTongShiJian)) {
            return false;
        }
        return true;
    }

    @Override
    public TrainZhengLiStartStoppedAtStationBoBaoContentOutBO zhengLiStartStoppedAtStationBoBaoContent(
            GromaWorldContext ctx, TrainEntity self, StationWithParkedTrainReadOnly dockingRelation,
            String boBaoZhengWen) {
        // @GromaUserCode-START ["575a88cce3f84667a13ef3a3dad186df"]
        // 过程「整理开始停站播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["575a88cce3f84667a13ef3a3dad186df"]

        if (dockingRelation == null) {
            return new TrainZhengLiStartStoppedAtStationBoBaoContentOutBO(false, "");
        }
        String __out0 = null;
        String __out1 = null;
        String __out2 = null;
         {
            // 拼接文本（text.splicingText） 文本1 = 本对象.名称; 文本2 = 定值02cd4b3847214d93be05a9f80f4c5a45; 文本3 = 停靠关联.车站.名称;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out0 = r;
        }
         {
            // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值144a95f32ad945e3a521c63069b165d4; 文本3 = 停靠关联.规定停站时长;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out1 = r;
        }
         {
            // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值3d3f35d9dbbd455d8fae44186d44e44c; 写出: 结果文本 → 播报正文;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out2 = r;
            boBaoZhengWen = r;
        }
        return new TrainZhengLiStartStoppedAtStationBoBaoContentOutBO(true, boBaoZhengWen);
    }

    @Override
    public boolean generateDockingRelation(GromaWorldContext ctx, TrainEntity self) {
        // @GromaUserCode-START ["12f0958dd23248cbaa0f82902fced93a"]
        // 过程「生成停靠关联」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["12f0958dd23248cbaa0f82902fced93a"]

        return true;
    }

    @Override
    public boolean generateRelation(GromaWorldContext ctx, TrainEntity self) {
        // @GromaUserCode-START ["9b5e505145214242999941299fcaa3c5"]
        // 过程「生成关联」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["9b5e505145214242999941299fcaa3c5"]

        return true;
    }
}
