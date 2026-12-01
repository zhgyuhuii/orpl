package com.groma.models.infohubv1ffda3779.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：报告模板配置）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "报告模板配置",
        description = "方圆对象类型：报告模板配置"
)
public record BaoGaoMoBanPeiZhiVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "节点ID", description = "节点ID", example = "jieDianId") String jieDianId,
        @Schema(title = "父节点ID", description = "父节点ID", example = "fuJieDianId") String fuJieDianId,
        @Schema(title = "名称", description = "名称", example = "name") String name,
        @Schema(title = "所属专题ID", description = "所属专题ID", example = "suoShuZhuanTiId") String suoShuZhuanTiId,
        @Schema(title = "顺序", description = "顺序", example = "0") long shunXu,
        @Schema(title = "类型", description = "类型", example = "type") String type,
        @Schema(title = "列定义", description = "列定义", example = "lieDingYi") String lieDingYi,
        @Schema(title = "生成要求", description = "生成要求", example = "generateYaoQiu") String generateYaoQiu,
        @Schema(title = "层级", description = "层级", example = "cengJi") String cengJi,
        @Schema(title = "编码", description = "编码", example = "bianMa") String bianMa,
        @Schema(title = "说明", description = "说明", example = "shuoMing") String shuoMing,
        @Schema(title = "生成方式", description = "生成方式", example = "generateFangShi") String generateFangShi,
        @Schema(title = "数据来源", description = "数据来源", example = "shuJuLaiYuan") String shuJuLaiYuan,
        @Schema(title = "所属专题", description = "所属专题", example = "suoShuZhuanTi") String suoShuZhuanTi) {
}
