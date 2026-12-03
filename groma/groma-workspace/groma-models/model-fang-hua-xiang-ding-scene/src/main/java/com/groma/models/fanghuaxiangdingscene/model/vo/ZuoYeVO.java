package com.groma.models.fanghuaxiangdingscene.model.vo;

import com.groma.models.fanghuaxiangdingscene.model.enums.ZuoYeStageEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：作业）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "作业",
        description = "方圆对象类型：作业"
)
public record ZuoYeVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "作业任务", description = "作业任务", example = "zuoYeTask_01") String zuoYeTask,
        @Schema(title = "情况判断", description = "情况判断", example = "decisionJudge") String decisionJudge,
        @Schema(title = "方案", description = "方案", example = "plan_01") String plan,
        @Schema(title = "决心报告", description = "决心报告", example = "jueXinBaoGao") String jueXinBaoGao,
        @Schema(title = "分数", description = "分数", example = "peopleCount") String peopleCount,
        @Schema(title = "评语", description = "评语", example = "pingYu") String pingYu,
        @Schema(title = "当前阶段", description = "当前阶段") ZuoYeStageEnum currentStage) {
}
