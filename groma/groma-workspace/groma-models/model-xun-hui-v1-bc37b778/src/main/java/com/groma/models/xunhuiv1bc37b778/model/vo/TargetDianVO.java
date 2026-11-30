package com.groma.models.xunhuiv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：目标点）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "目标点"
)
public record TargetDianVO(String instanceId, boolean alive, String name, String zhenYing,
        String longitude, String type, String latitude, String height, String speed) {
}
