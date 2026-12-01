package com.groma.models.infohubv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：检索）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "检索",
        description = "方圆对象类型：检索"
)
public record JianSuoVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "检索ID", description = "检索ID", example = "jianSuoId") String jianSuoId,
        @Schema(title = "检索人", description = "检索人", example = "jianSuoRen") String jianSuoRen,
        @Schema(title = "检索词", description = "检索词", example = "jianSuoCi") String jianSuoCi,
        @Schema(title = "所属专题", description = "所属专题", example = "suoShuZhuanTi") String suoShuZhuanTi,
        @Schema(title = "检索时间", description = "检索时间", example = "0") long jianSuoTime,
        @Schema(title = "结果数量", description = "结果数量", example = "0.0") double resultCount) {
}
