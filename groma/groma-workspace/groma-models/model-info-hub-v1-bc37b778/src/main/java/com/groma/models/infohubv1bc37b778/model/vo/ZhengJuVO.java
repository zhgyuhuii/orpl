package com.groma.models.infohubv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：证据）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "证据",
        description = "方圆对象类型：证据"
)
public record ZhengJuVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "所属报告", description = "所属报告", example = "suoShuBaoGao") String suoShuBaoGao,
        @Schema(title = "采集时间", description = "采集时间", example = "caiJiTime") String caiJiTime,
        @Schema(title = "发布时间", description = "发布时间", example = "faBuTime") String faBuTime,
        @Schema(title = "证据描述", description = "证据描述", example = "zhengJuMiaoShu") String zhengJuMiaoShu,
        @Schema(title = "引用数据源", description = "引用数据源", example = "yinYongShuJuYuan") String yinYongShuJuYuan,
        @Schema(title = "原文链接", description = "原文链接", example = "originalWenLianJie") String originalWenLianJie,
        @Schema(title = "原文快照", description = "原文快照", example = "originalWenKuaiZhao") String originalWenKuaiZhao,
        @Schema(title = "证据ID", description = "证据ID", example = "zhengJuId") String zhengJuId) {
}
