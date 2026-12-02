package com.groma.models.smartplanningapplication.model.vo;

import com.groma.models.smartplanningapplication.model.enums.XianTiaoTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：路线样式）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "路线样式",
        description = "方圆对象类型：路线样式"
)
public record RouteYangShiVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "线条类型", description = "线条类型；默认值：实线；初始状态：实线", example = "实线") XianTiaoTypeEnum xianTiaoType,
        @Schema(title = "颜色", description = "颜色；默认值：#2D7FF9", example = "yanSe") String yanSe,
        @Schema(title = "间隔颜色", description = "间隔颜色", example = "jianGeYanSe") String jianGeYanSe,
        @Schema(title = "线条宽度", description = "线条宽度；默认值：3", example = "0.0") double xianTiaoWidth,
        @Schema(title = "透明度", description = "透明度；默认值：1", example = "0.0") double touMingDu,
        @Schema(title = "间隔长度", description = "间隔长度；默认值：16", example = "0.0") double jianGeLength,
        @Schema(title = "模式", description = "模式；默认值：255", example = "0.0") double moShi) {
}
