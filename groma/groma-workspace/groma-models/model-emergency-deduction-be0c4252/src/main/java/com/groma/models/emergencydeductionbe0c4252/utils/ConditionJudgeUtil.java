package com.groma.models.emergencydeductionbe0c4252.utils;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;

/**
 * 线上逻辑判断工具（类型 / 场景设计视图里连线上的线上判断，原生比较、零表达式引擎开销）
 */
public final class ConditionJudgeUtil {
    private ConditionJudgeUtil() {
    }

    /**
     * 线上判断：三站两区间积水与列车运行 上的 是否到达终点站 = true
     */
    public static boolean judge19(GromaWorldContext c, BaseSimEntity context) {
        ThreeStationTwoSectionWaterloggingYuTrainRunningEntity contextEntity = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) context;
        return contextEntity.getLineWithTrain().isArriveTerminalStation();
    }
}
