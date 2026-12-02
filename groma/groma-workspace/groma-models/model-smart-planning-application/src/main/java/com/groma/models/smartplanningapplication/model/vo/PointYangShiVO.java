package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：点位样式）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "点位样式",
        description = "方圆对象类型：点位样式"
)
public record PointYangShiVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "图片地址", description = "图片地址", example = "tuPianDiZhi") String tuPianDiZhi,
        @Schema(title = "外观名称", description = "外观名称", example = "waiGuanName") String waiGuanName,
        @Schema(title = "是否根据图片生成名称", description = "是否根据图片生成名称；默认值：true", example = "false") boolean genJuTuPianGenerateName,
        @Schema(title = "颜色", description = "颜色；默认值：#2D7FF9", example = "yanSe") String yanSe,
        @Schema(title = "缩放比例", description = "缩放比例；默认值：1", example = "0.0") double suoFangBiLi,
        @Schema(title = "方向角", description = "方向角；默认值：0", example = "0.0") double directionJiao,
        @Schema(title = "透明度", description = "透明度；默认值：1", example = "0.0") double touMingDu,
        @Schema(title = "是否随距离缩放", description = "是否随距离缩放；默认值：false", example = "false") boolean suiDistanceSuoFang) {
}
