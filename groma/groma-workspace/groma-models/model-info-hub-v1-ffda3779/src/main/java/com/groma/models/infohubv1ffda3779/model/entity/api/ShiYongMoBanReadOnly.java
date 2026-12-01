package com.groma.models.infohubv1ffda3779.model.entity.api;

import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoMoBanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity;
import java.lang.String;
import java.util.List;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取使用模板，编译期禁止误调写 Setter
 */
public interface ShiYongMoBanReadOnly {
    String getInstanceId();

    /**
     * 专题
     */
    List<ZhuanTiEntity> getZhuanTi();

    /**
     * 报告模板
     */
    List<BaoGaoMoBanEntity> getBaoGaoMoBan();
}
