package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.engine.process.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackProcessTask;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.TrainJinRuLineOutBO;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeduction.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.enums.ShiJianJiBieEnum;
import com.groma.models.emergencydeduction.service.IIndependentProcessService;
import com.groma.models.emergencydeduction.service.IThreeStationTwoSectionWaterloggingYuTrainRunningService;
import java.lang.Override;
import java.lang.String;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * 三站两区间积水与列车运行 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class ThreeStationTwoSectionWaterloggingYuTrainRunningServiceImpl implements IThreeStationTwoSectionWaterloggingYuTrainRunningService {
    private final IIndependentProcessService independentProcessService;

    public ThreeStationTwoSectionWaterloggingYuTrainRunningServiceImpl(
            @Lazy IIndependentProcessService independentProcessService) {
        this.independentProcessService = independentProcessService;
    }

    @Override
    public ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineOutBO trainJinRuLine(
            GromaWorldContext ctx, ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            LineWithTrainEntity lineWithTrain) {
        // @GromaUserCode-START ["6cb3e50813844d968e93f7d52bc44d74"]
        // 过程「列车进入线路」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["6cb3e50813844d968e93f7d52bc44d74"]

        double startMileage = 0.0D;
        ShiJianJiBieEnum shiJianJiBie = ShiJianJiBieEnum.GUAN_KEY;
        TrainJinRuLineOutBO __res0 = null;
        ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO __res1 = null;
        __res0 = this.independentProcessService.trainJinRuLine(ctx, ((TrainEntity) ((BaseSimEntity) ctx.namedInstance("1b47d1c4d9db43f78d521e0b0e6758e4"))), ((MetroLineEntity) ((BaseSimEntity) ctx.namedInstance("25eb787f32e74690beef2bbdf6fce309"))), null, ((StationYuTrainEntity) ((BaseSimEntity) ctx.namedInstance("ac161e5bf26143dd97d9380ebd1e66ac"))), startMileage);
        if (!__res0.isSucceeded()) {
            return new com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineOutBO(false, null);
        }
        lineWithTrain = __res0.getRunningRelation();
        __res1 = this.boBaoContentZhengLi(ctx, self, ((TrainEntity) ((BaseSimEntity) ctx.namedInstance("1b47d1c4d9db43f78d521e0b0e6758e4"))).getName(), "", ((MetroLineEntity) ((BaseSimEntity) ctx.namedInstance("25eb787f32e74690beef2bbdf6fce309"))).getLineName(), ((StationYuTrainEntity) ((BaseSimEntity) ctx.namedInstance("ac161e5bf26143dd97d9380ebd1e66ac"))).getStation().getName());
        if (!__res1.isSucceeded()) {
            return new com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineOutBO(false, null);
        }
        if (!this.independentProcessService.guanKeyShiJianRecord(ctx, __res1.getZhengWen(), shiJianJiBie)) {
            return new com.groma.models.emergencydeduction.model.bo.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineOutBO(false, null);
        }
        return new ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineOutBO(true, lineWithTrain);
    }

    @Override
    public ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO boBaoContentZhengLi(
            GromaWorldContext ctx, ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            String trainName, String zhengWen, String lineName, String stationName) {
        // @GromaUserCode-START ["b74e3c53f1954359ade679670b183da0"]
        // 过程「播报内容整理」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["b74e3c53f1954359ade679670b183da0"]

        String __out0 = null;
        String __out1 = null;
         {
            // 拼接文本（text.splicingText） 文本1 = 列车名称; 文本2 = 定值8bc524cfa06947aebf7f949bac394fb5; 文本3 = 线路名称;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out0 = r;
        }
         {
            // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值df9a4e68f96a46b8b7109c3de32d9095; 文本3 = 车站名称; 写出: 结果文本 → 正文;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out1 = r;
            zhengWen = r;
        }
        return new ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiOutBO(true, zhengWen);
    }

    @Override
    public ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO zhengLiArriveTerminalStationBoBaoContent(
            GromaWorldContext ctx, ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            String trainMing, String lineMing, String content, String stationMing) {
        // @GromaUserCode-START ["8873bc2ff1d94a6d83330aa16e88e544"]
        // 过程「整理到达终点站播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["8873bc2ff1d94a6d83330aa16e88e544"]

        String __out0 = null;
        String __out1 = null;
         {
            // 拼接文本（text.splicingText） 文本1 = 列车名; 文本2 = 定值9246e6d11b6d46e49e941c2ad7a4203b; 文本3 = 线路名;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out0 = r;
        }
         {
            // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值52482cc39fbd45e1be93cb1e5f0a45e2; 文本3 = 车站名; 写出: 结果文本 → 内容;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out1 = r;
            content = r;
        }
        return new ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentOutBO(true, content);
    }

    @Override
    public boolean trainReturnBack(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            LineWithTrainEntity currentRunningRelation) {
        // @GromaUserCode-START ["7a33f666b2504f76af78878b07c5f1ba"]
        // 过程「列车折返」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["7a33f666b2504f76af78878b07c5f1ba"]

        return new ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackProcessTask(ctx, self, currentRunningRelation).startTopLevel();
    }

    @Override
    public ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO zhengLiReturnBackBoBaoContent(
            GromaWorldContext ctx, ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            String trainMing, String lineMing, String content) {
        // @GromaUserCode-START ["3ecd0c702c284dc5ab8541fba5a9d4cc"]
        // 过程「整理折返播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["3ecd0c702c284dc5ab8541fba5a9d4cc"]

        String __out0 = null;
         {
            // 拼接文本（text.splicingText） 文本1 = 列车名; 文本2 = 定值7dcfba6c627048f4aa182d8bff4d8889; 文本3 = 线路名; 写出: 结果文本 → 内容;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out0 = r;
            content = r;
        }
        return new ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentOutBO(true, content);
    }

    @Override
    public boolean trainForcedStop(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self) {
        // @GromaUserCode-START ["183962ea54cc481aae85b45b98f18595"]
        // 过程「列车迫停」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["183962ea54cc481aae85b45b98f18595"]

        return true;
    }

    @Override
    public boolean trainRun(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self) {
        // @GromaUserCode-START ["47b21f9ca16d4a94a1fff1740d9d7388"]
        // 过程「列车行驶」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["47b21f9ca16d4a94a1fff1740d9d7388"]

        return true;
    }
}
