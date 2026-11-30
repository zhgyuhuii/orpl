package com.groma.models.xunhuiv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：作战时刻）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "作战时刻"
)
public record ZuoZhanTimeVO(String instanceId, boolean alive, String stage, String startTime,
        String plannedIdentifier, String endTime, String timeDanWei, String diYu, String taskName,
        String wanChengBiaoZhi, String zhenYingIdentifier, String taskExecuteZhuTi) {
}
