package com.groma.models.emergencydeductionbe0c4252.model.entity.api;

import com.groma.models.emergencydeductionbe0c4252.model.entity.AreaYuStationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.RainfallYuAreaEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuStationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianQiangEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShuiBengDiaoYunAnPaiEntity;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取三站两区间积水与列车运行，编译期禁止误调写 Setter
 */
public interface ThreeStationTwoSectionWaterloggingYuTrainRunningReadOnly {
    String getInstanceId();

    /**
     * 金水区降雨
     */
    RainfallYuAreaEntity getJinshuiRainfall();

    /**
     * 金水区海滩寺站
     */
    AreaYuStationEntity getJinshuiHaitansiZhan();

    /**
     * 海滩寺站与海沙区间
     */
    SectionYuStationEntity getHaitansiZhanYuHaiShaSection();

    /**
     * 金水区沙口路站
     */
    AreaYuStationEntity getJinshuiShakouluZhan();

    /**
     * 金水区月季公园站
     */
    AreaYuStationEntity getJinshuiYueJiGongYuanZhan();

    /**
     * 沙口路站与海沙区间
     */
    SectionYuStationEntity getShakouluZhanYuHaiShaSection();

    /**
     * 沙口路站与沙月区间
     */
    SectionYuStationEntity getShakouluZhanYuShaYueSection();

    /**
     * 月季公园站与沙月区间
     */
    SectionYuStationEntity getYueJiGongYuanZhanYuShaYueSection();

    /**
     * 线路与列车
     */
    LineWithTrainEntity getLineWithTrain();

    /**
     * 水泵调运安排
     */
    ShuiBengDiaoYunAnPaiEntity getShuiBengDiaoYunAnPai();

    /**
     * 事件播报
     */
    ShiJianQiangEntity getShiJianBoBao();
}
