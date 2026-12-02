package com.groma.models.smartplanningapplication.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import java.lang.String;

/**
 * 智能筹划态势地图 业务过程服务接口
 */
public interface ISmartPlanningSituationMapService {
    /**
     * 过程「展示作战计划」
     */
    boolean zhanShiCombatPlan(GromaWorldContext ctx, SmartPlanningSituationMapEntity self);

    /**
     * 过程「初始化作战计划」
     */
    boolean chuShiHuaCombatPlan(GromaWorldContext ctx, SmartPlanningSituationMapEntity self);

    /**
     * 过程「根据计划标识查询时刻」
     */
    boolean genJuPlannedIdentifierChaXunTime(GromaWorldContext ctx,
            SmartPlanningSituationMapEntity self, String zhiDingCombatPlanDePlannedIdentifier);

    /**
     * 过程「初始化地图」
     */
    boolean chuShiHuaDiTu(GromaWorldContext ctx, SmartPlanningSituationMapEntity self);

    /**
     * 过程「根据计划标识查询航线」
     */
    boolean genJuPlannedIdentifierChaXunHangXian(GromaWorldContext ctx,
            SmartPlanningSituationMapEntity self, String zhiDingCombatPlanDePlannedIdentifier);

    /**
     * 过程「作战计划上图」
     */
    boolean combatPlanShangTu(GromaWorldContext ctx, SmartPlanningSituationMapEntity self);
}
