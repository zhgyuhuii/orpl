package com.groma.models.infohubv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：数据源）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "数据源",
        description = "方圆对象类型：数据源"
)
public record ShuJuYuanVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "数据源ID", description = "数据源ID", example = "shuJuYuanId") String shuJuYuanId,
        @Schema(title = "名称", description = "名称", example = "name") String name,
        @Schema(title = "域名链接", description = "域名链接", example = "yuMingLianJie") String yuMingLianJie,
        @Schema(title = "采集频率限制", description = "采集频率限制", example = "caiJiPinLvXianZhi") String caiJiPinLvXianZhi) {
}
