package com.groma.models.emergencydeductionbe0c4252.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：文件类型）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "文件类型",
        description = "方圆对象类型：文件类型"
)
public record FileTypeVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "路径", description = "路径", example = "path") String path,
        @Schema(title = "名称", description = "名称", example = "name") String name,
        @Schema(title = "类型", description = "类型", example = "type") String type,
        @Schema(title = "大小", description = "大小", example = "0.0") double size,
        @Schema(title = "创建时间", description = "创建时间", example = "0") long createTime,
        @Schema(title = "修改时间", description = "修改时间", example = "0") long modifyTime,
        @Schema(title = "哈希值", description = "哈希值", example = "hashValue") String hashValue) {
}
