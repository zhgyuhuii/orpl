package com.groma.models.calculatoraigoujianmoxing.ws;

import java.lang.String;

/**
 * 计算器综合测试 场景 WebSocket 频道路由契约（设计说明书 1.x：groma-base-websocket 统一路由
 * /ws/groma/{modelCode}/{sceneCode}/{sessionId}，本类为该场景的静态路由元数据）。
 */
public final class CalculatorZongHeCeShiSceneWsChannel {
    public static final String MODEL_CODE = "calculator-ai-gou-jian-mo-xing";

    public static final String SCENE_CODE = "calculatorZongHeCeShi";

    public static final String WS_PATH_TEMPLATE = "/ws/groma/calculator-ai-gou-jian-mo-xing/calculatorZongHeCeShi/{sessionId}";

    private CalculatorZongHeCeShiSceneWsChannel() {
    }

    /**
     * 该会话的实时态势频道路由（前端 Three.js/PixiJS 视口直连地址）
     */
    public static String channelPath(String sessionId) {
        return "/ws/groma/calculator-ai-gou-jian-mo-xing/calculatorZongHeCeShi/" + sessionId;
    }
}
