package com.groma.models.infohubv1bc37b778.model.entity.api;

import com.groma.models.infohubv1bc37b778.model.entity.ShiJianTuiSongGuiZeEntity;
import com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiEntity;
import java.lang.String;
import java.util.List;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取属于推送规则，编译期禁止误调写 Setter
 */
public interface ShuYuTuiSongGuiZeReadOnly {
    String getInstanceId();

    /**
     * 事件推送规则
     */
    List<ShiJianTuiSongGuiZeEntity> getShiJianTuiSongGuiZe();

    /**
     * 专题
     */
    List<ZhuanTiEntity> getZhuanTi();
}
