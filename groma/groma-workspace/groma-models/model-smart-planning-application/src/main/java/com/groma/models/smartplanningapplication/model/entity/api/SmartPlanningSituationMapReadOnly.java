package com.groma.models.smartplanningapplication.model.entity.api;

import com.groma.models.smartplanningapplication.model.entity.CombatPlanEntity;
import com.groma.models.smartplanningapplication.model.entity.GisDiTuServiceEntity;
import com.groma.models.smartplanningapplication.model.entity.HangXianDianEntity;
import com.groma.models.smartplanningapplication.model.entity.SheShiDanYuanEntity;
import com.groma.models.smartplanningapplication.model.entity.ZuoZhanTimeEntity;
import java.lang.String;
import java.util.List;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取智能筹划态势地图，编译期禁止误调写 Setter
 */
public interface SmartPlanningSituationMapReadOnly {
    String getInstanceId();

    /**
     * 筹划地图
     */
    GisDiTuServiceEntity getChouHuaDiTu();

    /**
     * 态势设施单元
     */
    List<SheShiDanYuanEntity> getTaiShiSheShiDanYuan();

    /**
     * 作战时刻
     */
    List<ZuoZhanTimeEntity> getZuoZhanTime();

    /**
     * 航线点
     */
    List<HangXianDianEntity> getHangXianDian();

    /**
     * 作战计划
     */
    List<CombatPlanEntity> getCombatPlan();

    /**
     * 指定作战计划标识
     */
    long getZhiDingCombatPlanIdentifier();
}
