package com.groma.models.emergencydeductionbe0c4252.model.entity.api;

import com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.YiDongShuiBengEntity;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取车站与移动水泵，编译期禁止误调写 Setter
 */
public interface StationYuYiDongShuiBengReadOnly {
    String getInstanceId();

    /**
     * 车站
     */
    StationEntity getStation();

    /**
     * 移动水泵
     */
    YiDongShuiBengEntity getYiDongShuiBeng();
}
