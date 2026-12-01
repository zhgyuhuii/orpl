package com.groma.models.infohubv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：智能问答会话）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "智能问答会话",
        description = "方圆对象类型：智能问答会话"
)
public record ZhiNengWenDaHuiHuaVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "会话ID", description = "会话ID", example = "huiHuaId") String huiHuaId,
        @Schema(title = "提问人", description = "提问人", example = "tiWenRen") String tiWenRen,
        @Schema(title = "问题", description = "问题", example = "wenTi") String wenTi,
        @Schema(title = "选择专题", description = "选择专题", example = "xuanZeZhuanTi") String xuanZeZhuanTi,
        @Schema(title = "生成报告", description = "生成报告", example = "generateBaoGao") String generateBaoGao,
        @Schema(title = "提问时间", description = "提问时间", example = "0") long tiWenTime) {
}
