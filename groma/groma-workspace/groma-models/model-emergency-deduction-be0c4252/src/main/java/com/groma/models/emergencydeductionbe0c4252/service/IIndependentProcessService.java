package com.groma.models.emergencydeductionbe0c4252.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.MetroLineReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.StationYuTrainReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.TrainReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShiJianJiBieEnum;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengRunningStateEnum;
import java.lang.String;

/**
 * 独立过程服务接口：模型内共 9 个独立过程（无宿主对象，经由 engine 层 *ProcessTask 状态机执行）
 */
public interface IIndependentProcessService {
    /**
     * 确定连接处过水情况（方圆独立过程原名：确定连接处过水情况）—— 独立瞬时算子：同步执行完毕
     */
    boolean determineJunctionFlow(GromaWorldContext ctx, double flowControlElevation,
            double flowWidth, double firstSideWaterLevel, double currentFlowRate,
            double firstSideWaterVolume, boolean firstFlowsToSecond, double secondSideWaterVolume,
            double stepFlowVolume, double secondSideWaterLevel, long stepSeconds, double flowCoeff);

    /**
     * 列车进入线路（方圆独立过程原名：列车进入线路）—— 独立瞬时算子：同步执行完毕
     */
    boolean trainJinRuLine(GromaWorldContext ctx, TrainReadOnly train, MetroLineReadOnly line,
            LineWithTrainEntity runningRelation, StationYuTrainReadOnly currentParkedRelation,
            double jinRuLineMileage);

    /**
     * 确定两端水位（方圆独立过程原名：确定两端水位）—— 独立瞬时算子：同步执行完毕
     */
    boolean determineBothWaterLevels(GromaWorldContext ctx, double firstSideFloorElevation,
            double firstSideWaterLevel, double firstSideDepth, double secondSideWaterLevel,
            double secondSideFloorElevation, double secondSideDepth);

    /**
     * 关键事件记录（方圆独立过程原名：关键事件记录）—— 独立瞬时算子：同步执行完毕
     */
    boolean guanKeyShiJianRecord(GromaWorldContext ctx, String shiJianContent,
            ShiJianJiBieEnum shiJianJiBie);

    /**
     * 获取本步时长（方圆独立过程原名：获取本步时长）—— 独立耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask getStepDuration(GromaWorldContext ctx, long stepSeconds);

    /**
     * 查找下一站（方圆独立过程原名：查找下一站）—— 独立瞬时算子：同步执行完毕
     */
    boolean chaZhaoXiaYiZhan(GromaWorldContext ctx, boolean found);

    /**
     * 水泵状态变化（方圆独立过程原名：水泵状态变化）—— 独立瞬时算子：同步执行完毕
     */
    boolean shuiBengStateChange(GromaWorldContext ctx, String name,
            ShuiBengRunningStateEnum shuiBengRunningState);

    /**
     * 创建新事件（方圆独立过程原名：创建新事件）—— 独立瞬时算子：同步执行完毕
     */
    boolean createNewShiJian(GromaWorldContext ctx);

    /**
     * 创建运行关联（方圆独立过程原名：创建运行关联）—— 独立瞬时算子：同步执行完毕
     */
    boolean createRunningRelation(GromaWorldContext ctx);
}
