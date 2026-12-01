package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：事件）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "事件",
        description = "方圆对象类型：事件"
)
public record ShiJianVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "时间", description = "时间", example = "0") long time,
        @Schema(title = "事件内容", description = "事件内容", example = "shiJianContent") String shiJianContent,
        @Schema(title = "事件级别", description = "事件级别；默认值：普通", example = "shiJianJiBie_01") String shiJianJiBie,
        @Schema(title = "事件图片", description = "事件图片", example = "shiJianTuPian") String shiJianTuPian,
        @Schema(title = "事件链接", description = "事件链接", example = "shiJianLianJie") String shiJianLianJie) {
}
