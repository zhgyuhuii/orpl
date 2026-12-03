package com.groma.models.emergencydeduction.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：郑州地铁暴雨内涝应急推演）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "郑州地铁暴雨内涝应急推演",
        description = "方圆对象类型：郑州地铁暴雨内涝应急推演"
)
public record ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "郑州地铁5号线三站两区间", description = "郑州地铁5号线三站两区间", example = "zhengzhouDiTie5LineThreeStationTwoSection_01") String zhengzhouDiTie5LineThreeStationTwoSection) {
}
