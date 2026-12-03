package com.groma.base.connector.agent;

import com.groma.base.common.agent.AgentStreamFrame;

import tools.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/**
 * 智能体会话服务客户端连接器（1202-7 挂账收割，data-a 智能体会话服务 9 接口语义的底座承接）：
 * 会话生命周期（创建/详情/列表/结束）+ 消息（发送/流式 SSE/中止）+ 权限响应。
 * <p>
 * 与 {@link com.groma.base.connector.VirtualThreadHttpConnector} 同款安全与线程姿态：
 * 目标 URL 逐请求过 {@code AllowlistedMcpClientConnector} 白名单（SSRF 防护），
 * 慢外部 I/O 全部运行于 JDK 21 虚拟线程，本类不使用阻塞监视器锁以防载体钉死。
 * REST 契约（base-url 由装配方按部署配置）：
 * <pre>
 * POST   {base}/session                          {agent, workPath} → {id, createdAt, status}
 * GET    {base}/session                          → [会话...]
 * GET    {base}/session/{id}                     → 会话详情
 * DELETE {base}/session/{id}
 * POST   {base}/session/{id}/message             {content} → {messageId}
 * POST   {base}/session/{id}/message/stream      {content} → SSE（data:{type,content} … data:[DONE]）
 * POST   {base}/session/{id}/message/{mid}/abort
 * POST   {base}/session/{id}/permission/{reqId}  {allow}
 * </pre>
 */
public final class AgentSessionClientConnector implements AutoCloseable {

    private final String baseUrl;
    private final com.groma.base.connector.AllowlistedMcpClientConnector allowlist;
    private final ObjectMapper mapper = new ObjectMapper();
    private final HttpClient client;
    private final ExecutorService virtualThreads;

    public AgentSessionClientConnector(String baseUrl, com.groma.base.connector.AllowlistedMcpClientConnector allowlist) {
        this.baseUrl = baseUrl == null ? "" : baseUrl.replaceAll("/+$", "");
        this.allowlist = Objects.requireNonNull(allowlist, "allowlist");
        this.virtualThreads = Executors.newVirtualThreadPerTaskExecutor();
        this.client = HttpClient.newBuilder().executor(virtualThreads)
                .connectTimeout(Duration.ofSeconds(10)).build();
    }

    /** 会话创建（agent/workPath 可空按服务方默认） */
    public Map<String, Object> createSession(String agent, String workPath) {
        String body = mapper.writeValueAsString(Map.of(
                "agent", agent == null ? "" : agent,
                "workPath", workPath == null ? "" : workPath));
        return readMap(postJson("/session", body));
    }

    /** 活跃会话列表 */
    public List<Object> listSessions() {
        return readList(getJson("/session"));
    }

    /** 会话详情 */
    public Map<String, Object> sessionDetail(String sessionId) {
        return readMap(getJson("/session/" + segment(sessionId)));
    }

    /** 发送消息（同步短连接语义）：返回服务方回执（含 messageId） */
    public Map<String, Object> sendMessage(String sessionId, String content) {
        String body = mapper.writeValueAsString(Map.of("content", content == null ? "" : content));
        return readMap(postJson("/session/" + segment(sessionId) + "/message", body));
    }

    /**
     * 发送消息（流式 SSE）：逐帧回调 frameConsumer，[DONE] 哨兵归一为 done 帧后返回。
     * 阻塞至流结束——调用方按存量语义在虚拟线程上以 WAITING_SYNC_IO 让出 TickEventLoop。
     */
    public void sendMessageStreaming(String sessionId, String content, Consumer<AgentStreamFrame> frameConsumer) {
        Objects.requireNonNull(frameConsumer, "frameConsumer");
        String body = mapper.writeValueAsString(Map.of("content", content == null ? "" : content));
        URI uri = allowlist.validateTargetEndpoint(baseUrl + "/session/" + segment(sessionId) + "/message/stream");
        HttpRequest request = HttpRequest.newBuilder(uri)
                .timeout(Duration.ofMinutes(10))
                .header("Content-Type", "application/json")
                .header("Accept", "text/event-stream")
                .POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8)).build();
        try {
            HttpResponse<java.io.InputStream> resp =
                    client.send(request, HttpResponse.BodyHandlers.ofInputStream());
            if (resp.statusCode() >= 400) {
                throw new IllegalStateException("EXT_AGENT_HTTP_" + resp.statusCode() + ": 流式消息请求失败");
            }
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(resp.body(), StandardCharsets.UTF_8))) {
                long batchNo = 0L;
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.startsWith("data:")) {
                        continue;
                    }
                    String payload = line.substring(5).trim();
                    if ("[DONE]".equals(payload)) {
                        frameConsumer.accept(new AgentStreamFrame(++batchNo, AgentStreamFrame.TYPE_DONE, ""));
                        return;
                    }
                    if (payload.isEmpty()) {
                        continue;
                    }
                    var node = mapper.readTree(payload);
                    frameConsumer.accept(new AgentStreamFrame(
                            ++batchNo,
                            node.path("type").asString("delta"),
                            node.path("content").asString("")));
                }
            }
        } catch (java.io.IOException | InterruptedException ex) {
            if (ex instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            throw new IllegalStateException("EXT_AGENT_STREAM_FAILED: " + ex.getMessage(), ex);
        }
    }

    /** 发送消息（流式）的异步形态：虚拟线程承载，句柄供等待表/取消使用 */
    public CompletableFuture<Void> sendMessageStreamingAsync(
            String sessionId, String content, Consumer<AgentStreamFrame> frameConsumer) {
        return CompletableFuture.runAsync(
                () -> sendMessageStreaming(sessionId, content, frameConsumer), virtualThreads);
    }

    /** 中止进行中的消息 */
    public void abortMessage(String sessionId, String messageId) {
        postEmpty("/session/" + segment(sessionId) + "/message/" + segment(messageId) + "/abort");
    }

    /** 响应权限请求（画布 权限响应 交互算子语义） */
    public void respondPermission(String sessionId, String requestId, boolean allow) {
        String body = mapper.writeValueAsString(Map.of("allow", allow));
        postJson("/session/" + segment(sessionId) + "/permission/" + segment(requestId), body);
    }

    /** 结束会话 */
    public void closeSession(String sessionId) {
        URI uri = allowlist.validateTargetEndpoint(baseUrl + "/session/" + segment(sessionId));
        HttpRequest request = HttpRequest.newBuilder(uri).DELETE().build();
        try {
            client.send(request, HttpResponse.BodyHandlers.discarding());
        } catch (java.io.IOException | InterruptedException ex) {
            if (ex instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            throw new IllegalStateException("EXT_AGENT_CLOSE_FAILED: " + ex.getMessage(), ex);
        }
    }

    // ------------------------------------------------------------------ HTTP 与解析

    private String getJson(String path) {
        URI uri = allowlist.validateTargetEndpoint(baseUrl + path);
        HttpRequest request = HttpRequest.newBuilder(uri)
                .timeout(Duration.ofSeconds(30)).header("Accept", "application/json").GET().build();
        try {
            return client.send(request, HttpResponse.BodyHandlers.ofString()).body();
        } catch (java.io.IOException | InterruptedException ex) {
            if (ex instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            throw new IllegalStateException("EXT_AGENT_GET_FAILED: " + path, ex);
        }
    }

    private String postJson(String path, String jsonBody) {
        URI uri = allowlist.validateTargetEndpoint(baseUrl + path);
        HttpRequest request = HttpRequest.newBuilder(uri)
                .timeout(Duration.ofSeconds(60))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody, StandardCharsets.UTF_8)).build();
        try {
            return client.send(request, HttpResponse.BodyHandlers.ofString()).body();
        } catch (java.io.IOException | InterruptedException ex) {
            if (ex instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            throw new IllegalStateException("EXT_AGENT_POST_FAILED: " + path, ex);
        }
    }

    private void postEmpty(String path) {
        postJson(path, "{}");
    }

    private Map<String, Object> readMap(String json) {
        return json == null || json.isBlank() ? Map.of() : mapper.readValue(json, Map.class);
    }

    private List<Object> readList(String json) {
        return json == null || json.isBlank() ? List.of() : mapper.readValue(json, List.class);
    }

    /** 路径段防注入：会话/消息标识仅允许安全字符，越界即拒绝 */
    private static String segment(String raw) {
        if (raw == null || !raw.matches("[A-Za-z0-9_\\-]{1,128}")) {
            throw new IllegalArgumentException("[EXT-AGENT-002] 非法的路径段标识: " + raw);
        }
        return raw;
    }

    @Override
    public void close() {
        virtualThreads.shutdown();
        try {
            if (!virtualThreads.awaitTermination(5, TimeUnit.SECONDS)) {
                virtualThreads.shutdownNow();
            }
        } catch (InterruptedException ex) {
            virtualThreads.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
