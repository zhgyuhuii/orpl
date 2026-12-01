package com.groma.models.infohubv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：返回结果）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "返回结果",
        description = "方圆对象类型：返回结果"
)
public record FanHuiResultVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "结果信息清单", description = "结果信息清单", example = "[]") List<String> resultInfoQingDan,
        @Schema(title = "批次号", description = "批次号", example = "0") long batchNo) {
}
