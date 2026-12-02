package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：伴随信息）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "伴随信息",
        description = "方圆对象类型：伴随信息"
)
public record BanSuiInfoVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "HTML页面", description = "HTML页面", example = "htmlYeMian") String htmlYeMian,
        @Schema(title = "X偏移量", description = "X偏移量", example = "0.0") double xPianYiLiang,
        @Schema(title = "Y偏移量", description = "Y偏移量", example = "0.0") double yPianYiLiang,
        @Schema(title = "是否显示关闭按钮", description = "是否显示关闭按钮；默认值：true", example = "false") boolean xianShiGuanBiAnNiu,
        @Schema(title = "是否自动关闭", description = "是否自动关闭；默认值：true", example = "false") boolean ziDongGuanBi,
        @Schema(title = "自动关闭时间", description = "自动关闭时间；默认值：0", example = "0") long ziDongGuanBiTime,
        @Schema(title = "是否失去焦点时关闭", description = "是否失去焦点时关闭；默认值：false", example = "false") boolean shiQuJiaoDianShiGuanBi,
        @Schema(title = "是否切换显示", description = "是否切换显示；默认值：true", example = "false") boolean qieHuanXianShi) {
}
