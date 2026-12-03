package com.groma.models.emergencydeduction.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：水泵调运安排）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "水泵调运安排",
        description = "方圆对象类型：水泵调运安排"
)
public record ShuiBengDiaoYunAnPaiVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "调运水泵", description = "调运水泵", example = "diaoYunShuiBeng_01") String diaoYunShuiBeng,
        @Schema(title = "目标区间", description = "目标区间", example = "targetSection_01") String targetSection,
        @Schema(title = "目标车站", description = "目标车站", example = "targetStation_01") String targetStation,
        @Schema(title = "水泵部署车站关联", description = "水泵部署车站关联", example = "shuiBengBuShuStationRelation_01") String shuiBengBuShuStationRelation,
        @Schema(title = "水泵部署区间关联", description = "水泵部署区间关联", example = "shuiBengBuShuSectionRelation_01") String shuiBengBuShuSectionRelation,
        @Schema(title = "车站标识", description = "车站标识", example = "0") long stationIdentifier,
        @Schema(title = "区间标识", description = "区间标识", example = "0") long sectionIdentifier,
        @Schema(title = "全部车站", description = "全部车站", example = "[]") List<String> allStation,
        @Schema(title = "全部区间", description = "全部区间", example = "[]") List<String> allSection) {
}
