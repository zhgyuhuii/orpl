package com.groma.models.emergencydeduction.ws;

import java.lang.String;

/**
 * 郑州地铁暴雨内涝应急推演 场景 WebSocket 频道路由契约（设计说明书 1.x：groma-base-websocket 统一路由
 * /ws/groma/{modelCode}/{sceneCode}/{sessionId}，本类为该场景的静态路由元数据）。
 */
public final class ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneWsChannel {
    public static final String MODEL_CODE = "emergency-deduction";

    public static final String SCENE_CODE = "zhengzhouDiTieRainstormNeiLaoYingJiTuiYan";

    public static final String WS_PATH_TEMPLATE = "/ws/groma/emergency-deduction/zhengzhouDiTieRainstormNeiLaoYingJiTuiYan/{sessionId}";

    private ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanSceneWsChannel() {
    }

    /**
     * 该会话的实时态势频道路由（前端 Three.js/PixiJS 视口直连地址）
     */
    public static String channelPath(String sessionId) {
        return "/ws/groma/emergency-deduction/zhengzhouDiTieRainstormNeiLaoYingJiTuiYan/" + sessionId;
    }
}
