package com.groma.models.emergencydeductionbe0c4252.model.dto;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Boolean;
import java.lang.Long;
import java.lang.Object;
import java.lang.String;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 三站两区间积水与列车运行 场景启动参数 DTO（设计说明书 3.1 跨层三件套收口）：强类型 seed / startPaused，
 * 动态想定覆盖键值归入 initialOverrides（键语义与 REST 启动参数完全一致）。
 */
@GromaMeta(
        id = "d1bcde361aa04509be8878d5de798984",
        zhName = "三站两区间积水与列车运行启动参数",
        kind = "SCENE_START_DTO"
)
@Schema(
        title = "三站两区间积水与列车运行启动参数",
        description = "创建并启动三站两区间积水与列车运行推演会话的参数"
)
public class ThreeStationTwoSectionWaterloggingYuTrainRunningSceneStartDTO {
    @Schema(
            title = "随机种子",
            description = "可选；用于复现相同的随机序列",
            example = "0"
    )
    private Long seed;

    @Schema(
            title = "暂停启动",
            description = "为 true 时创建会话后保持暂停，等待显式步进",
            defaultValue = "false",
            example = "false"
    )
    private Boolean startPaused;

    @Schema(
            title = "初始实体覆盖参数",
            description = "按模型成员语义传入的初始想定覆盖键值",
            example = "{}"
    )
    private Map<String, Object> initialOverrides = new LinkedHashMap<>(16);

    /**
     * REST Map 启动参数 → 强类型 DTO（线格式兼容既有契约；seed/startPaused 提升为字段）
     */
    public static ThreeStationTwoSectionWaterloggingYuTrainRunningSceneStartDTO fromMap(
            Map<String, Object> startParams) {
        ThreeStationTwoSectionWaterloggingYuTrainRunningSceneStartDTO dto = new ThreeStationTwoSectionWaterloggingYuTrainRunningSceneStartDTO();
        dto.seed = startParams == null || startParams.get("seed") == null ? null
                : (long) GromaValues.toLong(startParams.get("seed"));
        dto.startPaused = startParams != null && Boolean.TRUE.equals(startParams.get("startPaused"));
        if (startParams != null) {
            dto.initialOverrides.putAll(startParams);
            dto.initialOverrides.remove("seed");
            dto.initialOverrides.remove("startPaused");
            Object overrides = startParams.get("initialOverrides");
            if (overrides instanceof Map<?, ?> nestedOverrides) {
                dto.initialOverrides.remove("initialOverrides");
                nestedOverrides.forEach((key, value) -> dto.initialOverrides.put(String.valueOf(key), value));
            }
        }
        return dto;
    }

    public Long getSeed() {
        return this.seed;
    }

    public void setSeed(Long seed) {
        this.seed = seed;
    }

    public Boolean getStartPaused() {
        return this.startPaused;
    }

    public void setStartPaused(Boolean startPaused) {
        this.startPaused = startPaused;
    }

    public Map<String, Object> getInitialOverrides() {
        return this.initialOverrides;
    }

    public void setInitialOverrides(Map<String, Object> initialOverrides) {
        this.initialOverrides = initialOverrides;
    }
}
