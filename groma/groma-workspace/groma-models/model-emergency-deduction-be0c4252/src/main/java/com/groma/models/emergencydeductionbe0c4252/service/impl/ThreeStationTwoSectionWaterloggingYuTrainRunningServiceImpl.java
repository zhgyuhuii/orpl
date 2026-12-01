package com.groma.models.emergencydeductionbe0c4252.service.impl;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import com.groma.models.emergencydeductionbe0c4252.service.IThreeStationTwoSectionWaterloggingYuTrainRunningService;
import java.lang.Override;
import java.lang.String;
import org.springframework.stereotype.Service;

/**
 * 三站两区间积水与列车运行 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class ThreeStationTwoSectionWaterloggingYuTrainRunningServiceImpl implements IThreeStationTwoSectionWaterloggingYuTrainRunningService {
    @Override
    public boolean trainJinRuLine(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            LineWithTrainEntity lineWithTrain) {
        // @GromaUserCode-START ["6cb3e50813844d968e93f7d52bc44d74"]
        // 过程「列车进入线路」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["6cb3e50813844d968e93f7d52bc44d74"]

        return new ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineProcessTask(ctx, self, lineWithTrain).startTopLevel();
    }

    @Override
    public boolean boBaoContentZhengLi(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self, String trainName,
            String zhengWen, String lineName, String stationName) {
        // @GromaUserCode-START ["b74e3c53f1954359ade679670b183da0"]
        // 过程「播报内容整理」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["b74e3c53f1954359ade679670b183da0"]

        return new ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiProcessTask(ctx, self, trainName, zhengWen, lineName, stationName).startTopLevel();
    }

    @Override
    public boolean zhengLiArriveTerminalStationBoBaoContent(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self, String trainMing,
            String lineMing, String content, String stationMing) {
        // @GromaUserCode-START ["8873bc2ff1d94a6d83330aa16e88e544"]
        // 过程「整理到达终点站播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["8873bc2ff1d94a6d83330aa16e88e544"]

        return new ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentProcessTask(ctx, self, trainMing, lineMing, content, stationMing).startTopLevel();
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
    public boolean zhengLiReturnBackBoBaoContent(GromaWorldContext ctx,
            ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self, String trainMing,
            String lineMing, String content) {
        // @GromaUserCode-START ["3ecd0c702c284dc5ab8541fba5a9d4cc"]
        // 过程「整理折返播报内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["3ecd0c702c284dc5ab8541fba5a9d4cc"]

        return new ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentProcessTask(ctx, self, trainMing, lineMing, content).startTopLevel();
    }
}
