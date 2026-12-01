package com.groma.models.infohubv1ffda3779.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：报告模板）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "报告模板",
        description = "方圆对象类型：报告模板"
)
public record BaoGaoMoBanVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "模板ID", description = "模板ID", example = "moBanId") String moBanId,
        @Schema(title = "结构名称", description = "结构名称", example = "jieGouName") String jieGouName,
        @Schema(title = "章节顺序", description = "章节顺序", example = "0.0") double zhangJieShunXu,
        @Schema(title = "所属专题", description = "所属专题", example = "suoShuZhuanTi") String suoShuZhuanTi,
        @Schema(title = "是否可配置", description = "是否可配置", example = "shiFouKePeiZhi") String shiFouKePeiZhi) {
}
