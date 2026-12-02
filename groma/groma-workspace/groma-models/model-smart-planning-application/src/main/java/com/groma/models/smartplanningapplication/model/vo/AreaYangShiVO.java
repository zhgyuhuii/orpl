package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：区域样式）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "区域样式",
        description = "方圆对象类型：区域样式"
)
public record AreaYangShiVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "是否填充", description = "是否填充；默认值：true", example = "false") boolean tianChong,
        @Schema(title = "填充颜色", description = "填充颜色；默认值：#2D7FF9", example = "tianChongYanSe") String tianChongYanSe,
        @Schema(title = "填充透明度", description = "填充透明度；默认值：0.25", example = "0.0") double tianChongTouMingDu,
        @Schema(title = "材质类型", description = "材质类型", example = "caiZhiType") String caiZhiType,
        @Schema(title = "是否显示边框", description = "是否显示边框；默认值：true", example = "false") boolean xianShiBianKuang,
        @Schema(title = "边框颜色", description = "边框颜色；默认值：#2D7FF9", example = "bianKuangYanSe") String bianKuangYanSe,
        @Schema(title = "边框宽度", description = "边框宽度；默认值：2", example = "0.0") double bianKuangWidth,
        @Schema(title = "边框透明度", description = "边框透明度；默认值：1", example = "0.0") double bianKuangTouMingDu) {
}
