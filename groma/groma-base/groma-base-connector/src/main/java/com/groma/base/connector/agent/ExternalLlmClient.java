package com.groma.base.connector.agent;

import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Map;
import java.util.Objects;

/**
 * 外部大模型问答客户端（1202-7 挂账收割，画布 外网大模型服务.大模型问答 算子的底座承接）：
 * 单轮 prompt → completion 文本。与 {@link AgentSessionClientConnector} 同款白名单 + 虚拟线程姿态。
 * REST 契约：POST {base}/chat，体 {prompt, systemHint, maxTokens}，回体 {content}（或 OpenAI 形态
 * {choices:[{message:{content}}]} 自适应提取）。
 */
public final class ExternalLlmClient implements AutoCloseable {

    private final String baseUrl;
    private final com.groma.base.connector.AllowlistedMcpClientConnector allowlist;
    private final ObjectMapper mapper = new ObjectMapper();
    private final HttpClient client;

    public ExternalLlmClient(String baseUrl, com.groma.base.connector.AllowlistedMcpClientConnector allowlist) {
        this.baseUrl = baseUrl == null ? "" : baseUrl.replaceAll("/+$", "");
        this.allowlist = Objects.requireNonNull(allowlist, "allowlist");
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    }

    /**
     * 大模型问答（同步；调用方按存量语义在虚拟线程上让出事件循环）
     *
     * @param prompt     用户提示词（必填语义，空白按空串透传）
     * @param systemHint 系统提示（可空）
     * @param maxTokens  生成上限（&le;0 表示服务方默认）
     */
    public String chat(String prompt, String systemHint, int maxTokens) {
        Map<String, Object> body = maxTokens > 0
                ? Map.of("prompt", prompt == null ? "" : prompt,
                        "systemHint", systemHint == null ? "" : systemHint,
                        "maxTokens", maxTokens)
                : Map.of("prompt", prompt == null ? "" : prompt,
                        "systemHint", systemHint == null ? "" : systemHint);
        URI uri = allowlist.validateTargetEndpoint(baseUrl + "/chat");
        HttpRequest request = HttpRequest.newBuilder(uri)
                .timeout(Duration.ofSeconds(120))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(body), StandardCharsets.UTF_8))
                .build();
        String resp;
        try {
            resp = client.send(request, HttpResponse.BodyHandlers.ofString()).body();
        } catch (java.io.IOException | InterruptedException ex) {
            if (ex instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            throw new IllegalStateException("EXT_LLM_FAILED: " + ex.getMessage(), ex);
        }
        var node = mapper.readTree(resp == null || resp.isBlank() ? "{}" : resp);
        if (node.has("content")) {
            return node.path("content").asString("");
        }
        // OpenAI 形态自适应提取：choices[0].message.content
        var choice = node.path("choices");
        if (choice.isArray() && !choice.isEmpty()) {
            return choice.get(0).path("message").path("content").asString("");
        }
        return "";
    }

    @Override
    public void close() {
        // HttpClient 无需显式释放（无独占线程池）
    }
}
