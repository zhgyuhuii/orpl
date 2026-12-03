package com.groma.models.fanghuaxiangdingscene.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：场景1）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "场景1",
        description = "方圆对象类型：场景1"
)
public record Scene1VO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "作业", description = "作业", example = "zuoYe_01") String zuoYe,
        @Schema(title = "学生补充", description = "学生补充", example = "xueShengBuChong") String xueShengBuChong,
        @Schema(title = "分析过程", description = "分析过程", example = "analyzeProcedure") String analyzeProcedure,
        @Schema(title = "已提交作业集合", description = "已提交作业集合", example = "[]") List<String> alreadyTiJiaoZuoYeSet,
        @Schema(title = "本次批改作业", description = "本次批改作业", example = "thisTimePiGaiZuoYe_01") String thisTimePiGaiZuoYe,
        @Schema(title = "学生补充2", description = "学生补充2", example = "xueShengBuChong2") String xueShengBuChong2,
        @Schema(title = "分析过程2", description = "分析过程2", example = "analyzeProcedure2") String analyzeProcedure2,
        @Schema(title = "学生补充3", description = "学生补充3", example = "xueShengBuChong3") String xueShengBuChong3,
        @Schema(title = "分析过程3", description = "分析过程3", example = "analyzeProcedure3") String analyzeProcedure3) {
}
