package com.groma.models.infohubv1ffda3779.ws;

import java.lang.String;

/**
 * 默认场景 场景 WebSocket 频道路由契约（设计说明书 1.x：groma-base-websocket 统一路由
 * /ws/groma/{modelCode}/{sceneCode}/{sessionId}，本类为该场景的静态路由元数据）。
 */
public final class DefaultSceneSceneWsChannel {
    public static final String MODEL_CODE = "info-hub-v1-ffda3779";

    public static final String SCENE_CODE = "defaultScene";

    public static final String WS_PATH_TEMPLATE = "/ws/groma/info-hub-v1-ffda3779/defaultScene/{sessionId}";

    private DefaultSceneSceneWsChannel() {
    }

    /**
     * 该会话的实时态势频道路由（前端 Three.js/PixiJS 视口直连地址）
     */
    public static String channelPath(String sessionId) {
        return "/ws/groma/info-hub-v1-ffda3779/defaultScene/" + sessionId;
    }
}
