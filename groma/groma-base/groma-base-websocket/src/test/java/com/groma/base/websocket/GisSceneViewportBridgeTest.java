package com.groma.base.websocket;

import jakarta.websocket.RemoteEndpoint;
import jakarta.websocket.Session;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * GIS 视口指令桥回归（1202-7 挂账收割）：`GIS:` 指令帧经房间订阅者下行、
 * 零观察者静默（无订阅者不广播）、指令载荷逐命令键正确。
 */
class GisSceneViewportBridgeTest {

    /** 动态代理桩会话：捕获 sendText 帧；jakarta.websocket.Session/RemoteEndpoint 均为接口可代理 */
    private record CapturingSession(CopyOnWriteArrayList<String> frames) {
        Session proxy() {
            AtomicBoolean open = new AtomicBoolean(true);
            RemoteEndpoint.Async asyncRemote = (RemoteEndpoint.Async) Proxy.newProxyInstance(
                    getClass().getClassLoader(), new Class<?>[]{RemoteEndpoint.Async.class},
                    (p, m, a) -> {
                        if ("sendText".equals(m.getName())) {
                            frames.add(String.valueOf(a[0]));
                            return null;
                        }
                        return defaultValue(m.getReturnType());
                    });
            return (Session) Proxy.newProxyInstance(
                    getClass().getClassLoader(), new Class<?>[]{Session.class},
                    (p, m, a) -> switch (m.getName()) {
                        case "isOpen" -> open.get();
                        case "getId" -> "ws-probe-1";
                        case "getAsyncRemote" -> asyncRemote;
                        case "setMaxTextMessageBufferSize", "setMaxBinaryMessageBufferSize",
                                "setMaxIdleTimeout", "addMessageHandler", "removeMessageHandler" -> null;
                        case "close" -> {
                            open.set(false);
                            yield null;
                        }
                        default -> defaultValue(m.getReturnType());
                    });
        }

        private static Object defaultValue(Class<?> type) {
            if (type == boolean.class) {
                return false;
            }
            if (type == int.class) {
                return 0;
            }
            if (type == long.class) {
                return 0L;
            }
            return null;
        }
    }

    /** 轮询等待帧数达到期望（虚拟线程异步推送） */
    private static void awaitFrame(java.util.List<String> frames, int expected) {
        for (int i = 0; i < 100 && frames.size() < expected; i++) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    @Test
    void commandFramesReachSubscribersWithGisEnvelope() throws Exception {
        WsRoomSubscriptionManager manager = new WsRoomSubscriptionManager(10);
        GisSceneViewportBridge bridge = new GisSceneViewportBridge(manager);
        CopyOnWriteArrayList<String> frames = new CopyOnWriteArrayList<>();
        CapturingSession stub = new CapturingSession(frames);
        Assertions.assertTrue(manager.registerSubscriber("sim-1", stub.proxy()), "订阅注册应成功");

        // ConflationWsSender 是单槽最新帧合并器：快速连发会同槽覆盖（设计语义）。
        // 逐条等待排空后再发下一条，验证每条指令都能完整送达订阅端。
        Assertions.assertTrue(bridge.clearScene("sim-1", "作战底图"));
        awaitFrame(frames, 1);
        Assertions.assertTrue(bridge.plotObjects("sim-1", List.of(Map.of("id", "f1", "lng", 116.1))));
        awaitFrame(frames, 2);
        Assertions.assertTrue(bridge.initTimeline("sim-1", 1000L, 2000L, 1500L));
        awaitFrame(frames, 3);
        Assertions.assertTrue(bridge.stopFeatureMovement("sim-1", "f1"));
        awaitFrame(frames, 4);
        Assertions.assertTrue(bridge.updateFeaturePopupHtml("sim-1", "f1", "<b>详情</b>", "dark"));
        awaitFrame(frames, 5);
        Assertions.assertFalse(bridge.showMap("sim-2", Map.of()), "无订阅者房间应静默不广播");

        Assertions.assertEquals(5, frames.size(), "五条指令帧应全部送达，实际 " + frames.size());
        for (String frame : frames) {
            Assertions.assertTrue(frame.startsWith("GIS:"), "指令帧必须带 GIS: 前缀");
            Assertions.assertTrue(frame.contains("\"type\":\"GIS\""));
        }
        Assertions.assertTrue(frames.get(0).contains("\"command\":\"clearScene\"")
                && frames.get(0).contains("\"theme\":\"作战底图\""));
        Assertions.assertTrue(frames.get(2).contains("\"command\":\"initTimeline\"")
                && frames.get(2).contains("1500"));
        Assertions.assertTrue(frames.get(4).contains("\"command\":\"updateFeaturePopupHtml\""));
    }

    @Test
    void zeroSubscriberRoomsStaySilent() {
        WsRoomSubscriptionManager manager = new WsRoomSubscriptionManager(10);
        GisSceneViewportBridge bridge = new GisSceneViewportBridge(manager);
        Assertions.assertFalse(bridge.clearScene("empty-room", null));
        Assertions.assertFalse(bridge.plotObjects("empty-room", null));
        Assertions.assertEquals(0, manager.subscriberCount("empty-room"));
    }
}
