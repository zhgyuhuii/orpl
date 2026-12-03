package com.groma.models.emergencydeduction.utils;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.DiTieNeiLaoYingJiTuiYanXiTongEntity;
import com.groma.models.emergencydeduction.model.entity.ThreeStationTwoSectionEntity;

/**
 * 线上逻辑判断工具（类型 / 场景设计视图里连线上的线上判断，原生比较、零表达式引擎开销）
 */
public final class ConditionJudgeUtil {
    private ConditionJudgeUtil() {
    }

    /**
     * 线上判断：地铁内涝应急推演系统 上的 是否到达终点站 = true
     */
    public static boolean judge12(GromaWorldContext c, BaseSimEntity context) {
        DiTieNeiLaoYingJiTuiYanXiTongEntity contextEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) context;
        return contextEntity.getLineWithTrain().isArriveTerminalStation();
    }

    /**
     * 线上判断：三站两区间积水与列车运行 上的 是否到达终点站 = true
     */
    public static boolean judge23(GromaWorldContext c, BaseSimEntity context) {
        ThreeStationTwoSectionEntity contextEntity = (ThreeStationTwoSectionEntity) context;
        return contextEntity.getLineWithTrain().isArriveTerminalStation();
    }
}
