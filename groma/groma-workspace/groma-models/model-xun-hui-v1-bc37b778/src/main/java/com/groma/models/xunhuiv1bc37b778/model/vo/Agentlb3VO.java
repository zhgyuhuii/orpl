package com.groma.models.xunhuiv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：agent列表）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "agent列表"
)
public record Agentlb3VO(String instanceId, boolean alive, List<String> zhiChiCapacity,
        boolean available, String name, String xianShiName, String moRenMoXing, String banBen) {
}
