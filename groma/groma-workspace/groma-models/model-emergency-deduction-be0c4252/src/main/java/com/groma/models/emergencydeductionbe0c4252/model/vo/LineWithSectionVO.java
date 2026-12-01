package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：线路与区间）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "线路与区间",
        description = "方圆对象类型：线路与区间"
)
public record LineWithSectionVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "地铁线路", description = "地铁线路", example = "metroLine_01") String metroLine,
        @Schema(title = "地铁区间", description = "地铁区间", example = "metroSection_01") String metroSection,
        @Schema(title = "区间起点里程", description = "区间起点里程；单位：m", example = "0.0") double sectionStartMileage,
        @Schema(title = "区间终点里程", description = "区间终点里程；单位：m", example = "0.0") double sectionEndMileage) {
}
