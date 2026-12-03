package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.models.emergencydeduction.model.entity.AreaWithStationEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.RainfallAffectedAreaEntity;
import com.groma.models.emergencydeduction.model.entity.SectionWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianQiangEntity;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取地铁内涝应急推演系统，编译期禁止误调写 Setter
 */
public interface DiTieNeiLaoYingJiTuiYanXiTongReadOnly {
    String getInstanceId();

    /**
     * 金水区降雨
     */
    RainfallAffectedAreaEntity getJinshuiRainfall();

    /**
     * 金水区海滩寺站
     */
    AreaWithStationEntity getJinshui();

    /**
     * 金水区沙口路站
     */
    AreaWithStationEntity getJinshui2();

    /**
     * 金水区月季公园站
     */
    AreaWithStationEntity getJinshuiYueJiGongYuanZhan();

    /**
     * 海滩寺站与海沙区间
     */
    SectionWithTrainEntity getHaitansi();

    /**
     * 沙口路站与海沙区间
     */
    SectionWithTrainEntity getInletFlowSection();

    /**
     * 沙口路站与沙月区间
     */
    SectionWithTrainEntity getShakouluZhanYuShaYueSection();

    /**
     * 月季公园站与沙月区间
     */
    SectionWithTrainEntity getYueJiGongYuanZhanYuShaYueSection();

    /**
     * 事件播报
     */
    ShiJianQiangEntity getShiJianBoBao();

    /**
     * 线路与列车
     */
    LineWithTrainEntity getLineWithTrain();
}
