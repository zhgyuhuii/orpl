package com.groma.models.emergencydeductionbe0c4252.model.vo;

import com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengDiaoYunStateEnum;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengRunningStateEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：移动水泵）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "移动水泵",
        description = "方圆对象类型：移动水泵"
)
public record YiDongShuiBengVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "运行状态", description = "运行状态；默认值：关闭；初始状态：关闭", example = "关闭") ShuiBengRunningStateEnum runningState,
        @Schema(title = "调运状态", description = "调运状态；默认值：待命；初始状态：待命", example = "待命") ShuiBengDiaoYunStateEnum diaoYunState,
        @Schema(title = "名称", description = "名称", example = "name") String name,
        @Schema(title = "额定排水能力", description = "额定排水能力；单位：m³/min", example = "0.0") double eDingDrainCapacity) {
}
