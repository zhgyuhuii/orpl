package com.groma.base.connector.agent;

import com.groma.base.common.agent.AgentStreamFrame;

import com.groma.base.connector.AllowlistedMcpClientConnector;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 智能体会话服务客户端回归（1202-7 挂账收割）：会话生命周期 + 流式 SSE 帧归一 + 路径段防注入。
 * 以 JDK 内置 HttpServer 桩服务承载 REST 契约（见 AgentSessionClientConnector 类头契约）。
 */
class AgentSessionClientConnectorTest {

    private static HttpServer server;
    private static AgentSessionClientConnector connector;
    private static final AtomicReference<String> lastDeletedSession = new AtomicReference<>("");

    @BeforeAll
    static void setUp() throws Exception {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/session", exchange -> {
            String path = exchange.getRequestURI().getPath();
            String method = exchange.getRequestMethod();
            byte[] body;
            int status = 200;
            if ("/session".equals(path) && "POST".equals(method)) {
                body = "{\"id\":\"sess_abc-1\",\"createdAt\":\"2026-12-02\",\"status\":\"active\"}".getBytes(StandardCharsets.UTF_8);
            } else if ("/session".equals(path) && "GET".equals(method)) {
                body = "[]".getBytes(StandardCharsets.UTF_8);
            } else if (path.matches("/session/sess_abc-1") && "GET".equals(method)) {
                body = "{\"id\":\"sess_abc-1\",\"status\":\"active\"}".getBytes(StandardCharsets.UTF_8);
            } else if (path.matches("/session/sess_abc-1") && "DELETE".equals(method)) {
                lastDeletedSession.set("sess_abc-1");
                body = "{}".getBytes(StandardCharsets.UTF_8);
            } else if (path.matches("/session/sess_abc-1/message") && "POST".equals(method)) {
                body = "{\"messageId\":\"msg_9\"}".getBytes(StandardCharsets.UTF_8);
            } else if (path.matches("/session/sess_abc-1/message/stream") && "POST".equals(method)) {
                StringBuilder sse = new StringBuilder();
                sse.append("data: {\"type\":\"text\",\"content\":\"你好\"}\n\n");
                sse.append("event: ping\n\n");
                sse.append("data: {\"type\":\"tool_call\",\"content\":\"<tool>\"}\n\n");
                sse.append("data: [DONE]\n\n");
                // 坑：Content-Length 必须按 UTF-8 字节数声明——字符数会让定长响应流写出超限断连
                byte[] payload = sse.toString().getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().add("Content-Type", "text/event-stream");
                exchange.sendResponseHeaders(200, payload.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(payload);
                }
                return;
            } else {
                status = 404;
                body = "{}".getBytes(StandardCharsets.UTF_8);
            }
            exchange.sendResponseHeaders(status, body.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(body);
            }
        });
        server.start();
        connector = new AgentSessionClientConnector(
                "http://127.0.0.1:" + server.getAddress().getPort(),
                new AllowlistedMcpClientConnector(Set.of("127.0.0.1")));
    }

    @AfterAll
    static void tearDown() {
        connector.close();
        server.stop(0);
    }

    @Test
    void sessionLifecycleAndSyncMessageRoundTrip() {
        Map<String, Object> ack = connector.createSession("筹划智能体", "/work");
        Assertions.assertEquals("sess_abc-1", ack.get("id"));
        Assertions.assertEquals("sess_abc-1", connector.sessionDetail("sess_abc-1").get("id"));
        Assertions.assertEquals("msg_9", connector.sendMessage("sess_abc-1", "问题内容").get("messageId"));
        Assertions.assertTrue(connector.listSessions().isEmpty());
        connector.respondPermission("sess_abc-1", "perm_1", true);
        connector.closeSession("sess_abc-1");
        Assertions.assertEquals("sess_abc-1", lastDeletedSession.get());
    }

    @Test
    void streamingFramesNormalizeSentinelAndSkipNonDataLines() {
        List<AgentStreamFrame> frames = new ArrayList<>();
        connector.sendMessageStreaming("sess_abc-1", "分析", frames::add);
        Assertions.assertEquals(3, frames.size(), "两数据帧 + [DONE] 哨兵归一帧，event: 行跳过，实际 " + frames);
        Assertions.assertEquals("你好", frames.get(0).content());
        Assertions.assertEquals("text", frames.get(0).dataType());
        Assertions.assertEquals(1L, frames.get(0).batchNo(), "批次号 1 基递增");
        Assertions.assertEquals("tool_call", frames.get(1).dataType());
        Assertions.assertTrue(frames.get(2).isDone());
    }

    @Test
    void streamingAsyncCompletesAndDeliversSameFrames() {
        List<AgentStreamFrame> frames = new ArrayList<>();
        connector.sendMessageStreamingAsync("sess_abc-1", "异步", frames::add).join();
        Assertions.assertEquals(3, frames.size());
        Assertions.assertTrue(frames.get(2).isDone());
    }

    @Test
    void pathSegmentInjectionIsRejected() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> connector.sessionDetail("../etc/passwd"));
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> connector.sendMessage("id with space", "x"));
    }
}
