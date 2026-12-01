package com.groma.models.emergencydeductionbe0c4252.ws;

import java.lang.String;

/**
 * 三站两区间积水与列车运行 场景 WebSocket 频道路由契约（设计说明书 1.x：groma-base-websocket 统一路由
 * /ws/groma/{modelCode}/{sceneCode}/{sessionId}，本类为该场景的静态路由元数据）。
 */
public final class ThreeStationTwoSectionWaterloggingYuTrainRunningSceneWsChannel {
    public static final String MODEL_CODE = "emergency-deduction-be0c4252";

    public static final String SCENE_CODE = "threeStationTwoSectionWaterloggingYuTrainRunning";

    public static final String WS_PATH_TEMPLATE = "/ws/groma/emergency-deduction-be0c4252/threeStationTwoSectionWaterloggingYuTrainRunning/{sessionId}";

    private ThreeStationTwoSectionWaterloggingYuTrainRunningSceneWsChannel() {
    }

    /**
     * 该会话的实时态势频道路由（前端 Three.js/PixiJS 视口直连地址）
     */
    public static String channelPath(String sessionId) {
        return "/ws/groma/emergency-deduction-be0c4252/threeStationTwoSectionWaterloggingYuTrainRunning/" + sessionId;
    }
}
