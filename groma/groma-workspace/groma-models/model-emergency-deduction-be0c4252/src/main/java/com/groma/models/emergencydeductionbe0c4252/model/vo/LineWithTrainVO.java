package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：线路与列车）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "线路与列车",
        description = "方圆对象类型：线路与列车"
)
public record LineWithTrainVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "地铁线路", description = "地铁线路", example = "metroLine_01") String metroLine,
        @Schema(title = "列车", description = "列车", example = "train_01") String train,
        @Schema(title = "当前停靠关联", description = "当前停靠关联", example = "currentParkedRelation_01") String currentParkedRelation,
        @Schema(title = "当前线路里程", description = "当前线路里程", example = "0.0") double currentLineMileage,
        @Schema(title = "当前行驶关联", description = "当前行驶关联", example = "currentRunningRelation_01") String currentRunningRelation,
        @Schema(title = "是否到达终点站", description = "是否到达终点站；默认值：false", example = "false") boolean arriveTerminalStation) {
}
