package com.groma.models.emergencydeductionbe0c4252.model.vo;

import com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengRunningStateEnum;
import com.groma.models.emergencydeductionbe0c4252.model.enums.WaterloggingStateEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：地铁区间）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "地铁区间",
        description = "方圆对象类型：地铁区间"
)
public record MetroSectionVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "长度", description = "长度；单位：m", example = "0.0") double length,
        @Schema(title = "等效储水宽度", description = "等效储水宽度；单位：m；默认值：3", example = "0.0") double equivalentStorageWidth,
        @Schema(title = "危险水深", description = "危险水深；单位：m；默认值：0.1", example = "0.0") double dangerDepth,
        @Schema(title = "迫停水深", description = "迫停水深；单位：m；默认值：0.15", example = "0.0") double forcedStopDepth,
        @Schema(title = "积水量", description = "积水量；单位：m³", example = "0.0") double waterVolume,
        @Schema(title = "代表性水深", description = "代表性水深；单位：m", example = "0.0") double representativeDepth,
        @Schema(title = "是否放行", description = "是否放行；默认值：true", example = "false") boolean releaseAllowed,
        @Schema(title = "名称", description = "名称", example = "name") String name,
        @Schema(title = "位置", description = "位置", example = "position_01") String position,
        @Schema(title = "代表底高程", description = "代表底高程；单位：m", example = "0.0") double representativeFloorElevation,
        @Schema(title = "积水状态", description = "积水状态") WaterloggingStateEnum waterloggingState,
        @Schema(title = "区间水泵状态", description = "区间水泵状态；默认值：关闭；初始状态：关闭", example = "关闭") ShuiBengRunningStateEnum sectionShuiBengState,
        @Schema(title = "排水额定能力", description = "排水额定能力；单位：m³/min；默认值：20", example = "0.0") double ratedDrainCapacity) {
}
