package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：三站两区间积水与列车运行）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "三站两区间积水与列车运行",
        description = "方圆对象类型：三站两区间积水与列车运行"
)
public record ThreeStationTwoSectionWaterloggingYuTrainRunningVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "金水区降雨", description = "金水区降雨", example = "jinshuiRainfall_01") String jinshuiRainfall,
        @Schema(title = "金水区海滩寺站", description = "金水区海滩寺站", example = "jinshuiHaitansiZhan_01") String jinshuiHaitansiZhan,
        @Schema(title = "海滩寺站与海沙区间", description = "海滩寺站与海沙区间", example = "haitansiZhanYuHaiShaSection_01") String haitansiZhanYuHaiShaSection,
        @Schema(title = "金水区沙口路站", description = "金水区沙口路站", example = "jinshuiShakouluZhan_01") String jinshuiShakouluZhan,
        @Schema(title = "金水区月季公园站", description = "金水区月季公园站", example = "jinshuiYueJiGongYuanZhan_01") String jinshuiYueJiGongYuanZhan,
        @Schema(title = "沙口路站与海沙区间", description = "沙口路站与海沙区间", example = "shakouluZhanYuHaiShaSection_01") String shakouluZhanYuHaiShaSection,
        @Schema(title = "沙口路站与沙月区间", description = "沙口路站与沙月区间", example = "shakouluZhanYuShaYueSection_01") String shakouluZhanYuShaYueSection,
        @Schema(title = "月季公园站与沙月区间", description = "月季公园站与沙月区间", example = "yueJiGongYuanZhanYuShaYueSection_01") String yueJiGongYuanZhanYuShaYueSection,
        @Schema(title = "线路与列车", description = "线路与列车", example = "lineWithTrain_01") String lineWithTrain,
        @Schema(title = "水泵调运安排", description = "水泵调运安排", example = "shuiBengDiaoYunAnPai_01") String shuiBengDiaoYunAnPai,
        @Schema(title = "事件播报", description = "事件播报", example = "shiJianBoBao_01") String shiJianBoBao) {
}
