package com.groma.base.websocket;

import java.util.List;
import java.util.Map;

/**
 * 2D/3D GIS 场景视口指令桥（1202-7 挂账收割）：把画布展示类过程（清空场景 / 多对象上图 /
 * 地图呈现 / 初始化时间轴 / 停止要素移动 / 更新要素弹出面板Html）统一接到
 * {@link WsRoomSubscriptionManager} 的 `GIS:` 指令帧通道——
 * 前端视口按 command 键分发渲染；零观察者静默（无订阅者不序列化）与快照通道同一约定。
 *
 * <p>指令键与方圆画布展示算子原名对齐（data-a/znchyy-b 展示视图组件实证）：
 * clearScene=清空场景、plotObjects=多对象上图、showMap=地图呈现、
 * initTimeline=初始化时间轴、stopFeatureMovement=停止要素移动、
 * updateFeaturePopupHtml=更新要素弹出面板Html。
 */
public final class GisSceneViewportBridge {

    private final WsRoomSubscriptionManager subscriptionManager;

    public GisSceneViewportBridge(WsRoomSubscriptionManager subscriptionManager) {
        this.subscriptionManager = subscriptionManager;
    }

    /** 清空场景：theme 为空按 default 处理 */
    public boolean clearScene(String simSessionId, String theme) {
        return broadcast(simSessionId, "clearScene", Map.of("theme", theme == null || theme.isBlank() ? "default" : theme));
    }

    /** 多对象上图：对象 VO/实例标识列表一次性批量上图 */
    public boolean plotObjects(String simSessionId, List<?> features) {
        return broadcast(simSessionId, "plotObjects", Map.of("features", features == null ? List.of() : features));
    }

    /** 地图呈现：底图/视角初始化（viewOptions 透传前端） */
    public boolean showMap(String simSessionId, Map<String, Object> viewOptions) {
        return broadcast(simSessionId, "showMap", viewOptions == null ? Map.of() : viewOptions);
    }

    /** 初始化时间轴：起止（世界时间毫秒）与可选当前时刻 */
    public boolean initTimeline(String simSessionId, long startEpochMs, long endEpochMs, Long currentEpochMs) {
        Map<String, Object> data = currentEpochMs == null
                ? Map.of("startEpochMs", startEpochMs, "endEpochMs", endEpochMs)
                : Map.of("startEpochMs", startEpochMs, "endEpochMs", endEpochMs, "currentEpochMs", currentEpochMs);
        return broadcast(simSessionId, "initTimeline", data);
    }

    /** 停止要素移动：单要素标识；空标识按全场景停止 */
    public boolean stopFeatureMovement(String simSessionId, String featureId) {
        return broadcast(simSessionId, "stopFeatureMovement",
                Map.of("featureId", featureId == null || featureId.isBlank() ? "*" : featureId));
    }

    /** 更新要素弹出面板Html：面板富文本与主题（富文本仅经前端白名单渲染通道消费） */
    public boolean updateFeaturePopupHtml(String simSessionId, String featureId, String popupHtml, String theme) {
        return broadcast(simSessionId, "updateFeaturePopupHtml", Map.of(
                "featureId", featureId == null ? "" : featureId,
                "popupHtml", popupHtml == null ? "" : popupHtml,
                "theme", theme == null || theme.isBlank() ? "default" : theme));
    }

    private boolean broadcast(String simSessionId, String command, Map<String, Object> data) {
        return subscriptionManager.broadcastCommandIfObserved(simSessionId, command, data);
    }
}
