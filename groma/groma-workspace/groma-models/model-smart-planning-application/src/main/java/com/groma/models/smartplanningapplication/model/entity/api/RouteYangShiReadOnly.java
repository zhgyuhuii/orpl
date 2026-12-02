package com.groma.models.smartplanningapplication.model.entity.api;

import com.groma.models.smartplanningapplication.model.enums.XianTiaoTypeEnum;
import java.lang.String;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取路线样式，编译期禁止误调写 Setter
 */
public interface RouteYangShiReadOnly {
    String getInstanceId();

    /**
     * 线条类型
     */
    XianTiaoTypeEnum getXianTiaoType();

    /**
     * 颜色
     */
    String getYanSe();

    /**
     * 间隔颜色
     */
    String getJianGeYanSe();

    /**
     * 线条宽度
     */
    double getXianTiaoWidth();

    /**
     * 透明度
     */
    double getTouMingDu();

    /**
     * 间隔长度
     */
    double getJianGeLength();

    /**
     * 模式
     */
    double getMoShi();
}
