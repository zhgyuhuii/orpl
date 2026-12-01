package com.groma.models.infohubv1ffda3779.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：报告）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "报告",
        description = "方圆对象类型：报告"
)
public record BaoGaoVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "报告ID", description = "报告ID", example = "baoGaoId") String baoGaoId,
        @Schema(title = "标题", description = "标题", example = "biaoTi") String biaoTi,
        @Schema(title = "正文", description = "正文", example = "zhengWen") String zhengWen,
        @Schema(title = "摘要", description = "摘要", example = "zhaiYao") String zhaiYao,
        @Schema(title = "生成时间", description = "生成时间", example = "generateTime") String generateTime,
        @Schema(title = "所属时间", description = "所属时间", example = "suoShuTime") String suoShuTime,
        @Schema(title = "创建人", description = "创建人", example = "createRen") String createRen,
        @Schema(title = "所属专题", description = "所属专题", example = "suoShuZhuanTi") String suoShuZhuanTi,
        @Schema(title = "报告任务ID", description = "报告任务ID", example = "baoGaoTaskId") String baoGaoTaskId,
        @Schema(title = "任务类型", description = "任务类型", example = "taskType") String taskType) {
}
