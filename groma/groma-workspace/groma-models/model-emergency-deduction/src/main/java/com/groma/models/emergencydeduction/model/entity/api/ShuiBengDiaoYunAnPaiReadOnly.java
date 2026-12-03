package com.groma.models.emergencydeduction.model.entity.api;

import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.SectionYuYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.StationYuYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.YiDongShuiBengEntity;
import java.lang.String;
import java.util.List;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取水泵调运安排，编译期禁止误调写 Setter
 */
public interface ShuiBengDiaoYunAnPaiReadOnly {
    String getInstanceId();

    /**
     * 调运水泵
     */
    YiDongShuiBengEntity getDiaoYunShuiBeng();

    /**
     * 目标区间
     */
    MetroSectionEntity getTargetSection();

    /**
     * 目标车站
     */
    StationEntity getTargetStation();

    /**
     * 水泵部署车站关联
     */
    StationYuYiDongShuiBengEntity getShuiBengBuShuStationRelation();

    /**
     * 水泵部署区间关联
     */
    SectionYuYiDongShuiBengEntity getShuiBengBuShuSectionRelation();

    /**
     * 车站标识
     */
    long getStationIdentifier();

    /**
     * 区间标识
     */
    long getSectionIdentifier();

    /**
     * 全部车站
     */
    List<StationEntity> getAllStation();

    /**
     * 全部区间
     */
    List<MetroSectionEntity> getAllSection();
}
