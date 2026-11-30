package com.groma.models.xunhuiv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：伴随信息）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "伴随信息"
)
public record BanSuiInfoVO(String instanceId, boolean alive, String htmlYeMian, double xPianYiLiang,
        double yPianYiLiang, boolean xianShiGuanBiAnNiu, boolean ziDongGuanBi,
        long ziDongGuanBiTime, boolean shiQuJiaoDianShiGuanBi, boolean qieHuanXianShi) {
}
