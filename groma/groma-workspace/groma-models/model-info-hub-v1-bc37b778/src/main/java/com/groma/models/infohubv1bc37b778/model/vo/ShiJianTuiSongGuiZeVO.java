package com.groma.models.infohubv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：事件推送规则）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "事件推送规则",
        description = "方圆对象类型：事件推送规则"
)
public record ShiJianTuiSongGuiZeVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "事件推送规则ID", description = "事件推送规则ID", example = "shiJianTuiSongGuiZeId") String shiJianTuiSongGuiZeId,
        @Schema(title = "规则名称", description = "规则名称", example = "guiZeName") String guiZeName,
        @Schema(title = "所属专题", description = "所属专题", example = "suoShuZhuanTi") String suoShuZhuanTi,
        @Schema(title = "事件描述", description = "事件描述", example = "shiJianMiaoShu") String shiJianMiaoShu,
        @Schema(title = "上次执行日期", description = "上次执行日期", example = "0") long shangCiExecuteRiQi,
        @Schema(title = "所属专题ID", description = "所属专题ID", example = "suoShuZhuanTiId") String suoShuZhuanTiId) {
}
