package com.groma.models.infohubv1ffda3779.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：专题）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "专题",
        description = "方圆对象类型：专题"
)
public record ZhuanTiVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "专题ID", description = "专题ID", example = "zhuanTiId") String zhuanTiId,
        @Schema(title = "专题名称", description = "专题名称", example = "zhuanTiName") String zhuanTiName,
        @Schema(title = "描述", description = "描述", example = "miaoShu") String miaoShu,
        @Schema(title = "创建人", description = "创建人", example = "createRen") String createRen,
        @Schema(title = "报告模板要求", description = "报告模板要求", example = "baoGaoMoBanYaoQiu") String baoGaoMoBanYaoQiu) {
}
