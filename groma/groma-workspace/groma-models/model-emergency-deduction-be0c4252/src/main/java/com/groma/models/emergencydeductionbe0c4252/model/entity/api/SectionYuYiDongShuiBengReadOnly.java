package com.groma.models.emergencydeductionbe0c4252.model.entity.api;

import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.YiDongShuiBengEntity;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取区间与移动水泵，编译期禁止误调写 Setter
 */
public interface SectionYuYiDongShuiBengReadOnly {
    String getInstanceId();

    /**
     * 地铁区间
     */
    MetroSectionEntity getMetroSection();

    /**
     * 移动水泵
     */
    YiDongShuiBengEntity getYiDongShuiBeng();
}
