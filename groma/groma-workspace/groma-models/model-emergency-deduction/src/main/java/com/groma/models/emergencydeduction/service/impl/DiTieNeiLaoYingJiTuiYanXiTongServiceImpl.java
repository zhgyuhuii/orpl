package com.groma.models.emergencydeduction.service.impl;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.engine.process.DiTieNeiLaoYingJiTuiYanXiTongTrainReturnBackProcessTask;
import com.groma.models.emergencydeduction.model.bo.DiTieNeiLaoYingJiTuiYanXiTongBoBaoContentZhengLiOutBO;
import com.groma.models.emergencydeduction.model.bo.DiTieNeiLaoYingJiTuiYanXiTongTrainJinRuLineOutBO;
import com.groma.models.emergencydeduction.model.bo.DiTieNeiLaoYingJiTuiYanXiTongZhengLiArriveTerminalStationBoBaoContentOutBO;
import com.groma.models.emergencydeduction.model.bo.TrainPassTimeOutBO;
import com.groma.models.emergencydeduction.model.entity.DiTieNeiLaoYingJiTuiYanXiTongEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.enums.ShiJianJiBieEnum;
import com.groma.models.emergencydeduction.service.IDiTieNeiLaoYingJiTuiYanXiTongService;
import com.groma.models.emergencydeduction.service.IIndependentProcessService;
import java.lang.Override;
import java.lang.String;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * 地铁内涝应急推演系统 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class DiTieNeiLaoYingJiTuiYanXiTongServiceImpl implements IDiTieNeiLaoYingJiTuiYanXiTongService {
    private final IIndependentProcessService independentProcessService;

    public DiTieNeiLaoYingJiTuiYanXiTongServiceImpl(
            @Lazy IIndependentProcessService independentProcessService) {
        this.independentProcessService = independentProcessService;
    }

    @Override
    public DiTieNeiLaoYingJiTuiYanXiTongBoBaoContentZhengLiOutBO boBaoContentZhengLi(
            GromaWorldContext ctx, DiTieNeiLaoYingJiTuiYanXiTongEntity self, String trainName,
            String lineName, String zhengWen, String stationName) {
        // @GromaUserCode-START ["bfca716e4f5a405c8374a7efe1bf6f0f"]
        // 过程「播报内容整理」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["bfca716e4f5a405c8374a7efe1bf6f0f"]

        String __out0 = null;
         {
            // 拼接文本（text.splicingText） 文本1 = 列车名称; 文本2 = 定值bbc60b9f0b444a2f8c0e32cdc88e47e6; 文本3 = 线路名称;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out0 = r;
        }
         {
            // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 定值4cf8504824704198bf8e88fd05beeaea; 文本3 = 车站名称;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
        }
        return new DiTieNeiLaoYingJiTuiYanXiTongBoBaoContentZhengLiOutBO(true, zhengWen);
    }

    @Override
    public DiTieNeiLaoYingJiTuiYanXiTongZhengLiArriveTerminalStationBoBaoContentOutBO zhengLiArriveTerminalStationBoBaoContent(
            GromaWorldContext ctx, DiTieNeiLaoYingJiTuiYanXiTongEntity self, String train,
            String lineWithStation, String content, String stationEvacuation) {
        // @GromaUserCode-START ["51a2b61944f348dfa72d9a6a42c2c196"]
        // 过程「整理到达终点站播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["51a2b61944f348dfa72d9a6a42c2c196"]

         {
            // 拼接文本（text.splicingText）
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
        }
        return new DiTieNeiLaoYingJiTuiYanXiTongZhengLiArriveTerminalStationBoBaoContentOutBO(true, content);
    }

    @Override
    public DiTieNeiLaoYingJiTuiYanXiTongTrainJinRuLineOutBO trainWithTime(GromaWorldContext ctx,
            DiTieNeiLaoYingJiTuiYanXiTongEntity self, LineWithTrainEntity lineWithTrain) {
        // @GromaUserCode-START ["9e7d262259174e2fa894db2a53142d7e"]
        // 过程「列车进入线路」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["9e7d262259174e2fa894db2a53142d7e"]

        double startMileage = 0.0D;
        ShiJianJiBieEnum shiJianJiBie = ShiJianJiBieEnum.GUAN_KEY;
        DiTieNeiLaoYingJiTuiYanXiTongBoBaoContentZhengLiOutBO __res1 = null;
        TrainPassTimeOutBO __tmpRes0 = this.independentProcessService.trainWithTime(ctx, ((TrainEntity) ((BaseSimEntity) ctx.namedInstance("1b47d1c4d9db43f78d521e0b0e6758e4"))), ((MetroLineEntity) ((BaseSimEntity) ctx.namedInstance("25eb787f32e74690beef2bbdf6fce309"))), null, ((StationWithParkedTrainEntity) ((BaseSimEntity) ctx.namedInstance("ac161e5bf26143dd97d9380ebd1e66ac"))), startMileage);
        if (!__tmpRes0.isSucceeded()) {
            return new com.groma.models.emergencydeduction.model.bo.DiTieNeiLaoYingJiTuiYanXiTongTrainJinRuLineOutBO(false, null);
        }
        __res1 = this.boBaoContentZhengLi(ctx, self, ((TrainEntity) ((BaseSimEntity) ctx.namedInstance("1b47d1c4d9db43f78d521e0b0e6758e4"))).getName(), ((MetroLineEntity) ((BaseSimEntity) ctx.namedInstance("25eb787f32e74690beef2bbdf6fce309"))).getLineName(), "", ((StationWithParkedTrainEntity) ((BaseSimEntity) ctx.namedInstance("ac161e5bf26143dd97d9380ebd1e66ac"))).getStation().getName());
        if (!__res1.isSucceeded()) {
            return new com.groma.models.emergencydeduction.model.bo.DiTieNeiLaoYingJiTuiYanXiTongTrainJinRuLineOutBO(false, null);
        }
        if (!this.independentProcessService.guanKeyShiJianRecord(ctx, __res1.getZhengWen(), shiJianJiBie)) {
            return new com.groma.models.emergencydeduction.model.bo.DiTieNeiLaoYingJiTuiYanXiTongTrainJinRuLineOutBO(false, null);
        }
        return new DiTieNeiLaoYingJiTuiYanXiTongTrainJinRuLineOutBO(true, lineWithTrain);
    }

    @Override
    public boolean trainReturnBack(GromaWorldContext ctx, DiTieNeiLaoYingJiTuiYanXiTongEntity self,
            LineWithTrainEntity currentRunningRelation) {
        // @GromaUserCode-START ["fceae21af0534063b83853dd21192a34"]
        // 过程「列车折返」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["fceae21af0534063b83853dd21192a34"]

        return new DiTieNeiLaoYingJiTuiYanXiTongTrainReturnBackProcessTask(ctx, self, currentRunningRelation).startTopLevel();
    }

    @Override
    public boolean trainRun(GromaWorldContext ctx, DiTieNeiLaoYingJiTuiYanXiTongEntity self) {
        // @GromaUserCode-START ["c5516e54061349418d8d441cd99205fc"]
        // 过程「列车行驶」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["c5516e54061349418d8d441cd99205fc"]

        return true;
    }

    @Override
    public boolean trainForcedStop(GromaWorldContext ctx,
            DiTieNeiLaoYingJiTuiYanXiTongEntity self) {
        // @GromaUserCode-START ["d913a06eb7e04c14ba9c41839eafe57d"]
        // 过程「列车迫停」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["d913a06eb7e04c14ba9c41839eafe57d"]

        return true;
    }
}
