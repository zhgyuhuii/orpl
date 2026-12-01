package com.groma.studio.naming;

import com.groma.studio.naming.IdentifierTranslator.NamingTargetKind;
import com.groma.studio.naming.IdentifierTranslator.TranslationItem;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class OpenAiCompatibleBatchTranslator implements IdentifierTranslator {

    private static final Logger LOG = Logger.getLogger(OpenAiCompatibleBatchTranslator.class.getName());
    private static final int CHUNK_SIZE = 60;
    private static final String SYSTEM_PROMPT = """
            You are a deterministic Java compiler naming engine.
            Translate each Chinese modeling label into concise, idiomatic English words suitable for Java identifiers.
            Never use Chinese pinyin. Use an English verb for processes and methods.
            Use an adjective or participle without is/whether for boolean fields.
            Return only a flat JSON object mapping each input key to its English phrase.
            """;

    private final String endpoint;
    private final String apiKey;
    private final String model;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(3))
            .build();

    public OpenAiCompatibleBatchTranslator(String baseUrl, String apiKey, String model) {
        String normalized = normalizeEndpoint(baseUrl);
        if (!normalized.isEmpty()) {
            URI uri = URI.create(normalized);
            if (!("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()))
                    || uri.getHost() == null) {
                throw new IllegalArgumentException("命名翻译端点必须是完整的 HTTP(S) URL");
            }
        }
        this.endpoint = normalized;
        this.apiKey = apiKey == null ? "" : apiKey.trim();
        this.model = model == null || model.isBlank() ? "qwen2.5-coder:7b" : model.trim();
    }

    @Override
    public boolean isAvailable() {
        return !endpoint.isEmpty();
    }

    @Override
    public String providerName() {
        return "openai-compatible:" + model;
    }

    @Override
    public String translateToEnglishPhrase(String chineseText, NamingTargetKind kind, String domainHint) {
        return translateBatch(List.of(new TranslationItem("item", chineseText, kind, domainHint)))
                .getOrDefault("item", "");
    }

    @Override
    public Map<String, String> translateBatch(List<TranslationItem> items) {
        Map<String, String> translated = new LinkedHashMap<>();
        if (!isAvailable() || items == null || items.isEmpty()) {
            return translated;
        }
        for (int start = 0; start < items.size(); start += CHUNK_SIZE) {
            translated.putAll(translateChunk(items.subList(start, Math.min(items.size(), start + CHUNK_SIZE))));
        }
        return Collections.unmodifiableMap(new LinkedHashMap<>(translated));
    }

    private Map<String, String> translateChunk(List<TranslationItem> chunk) {
        List<Map<String, String>> input = chunk.stream()
                .map(item -> Map.of(
                        "key", item.key(),
                        "zh", item.sourceText(),
                        "role", item.targetKind().name(),
                        "domain", item.domainHint() == null ? "simulation" : item.domainHint()))
                .toList();
        Map<String, Object> body = Map.of(
                "model", model,
                "temperature", 0.0,
                "response_format", Map.of("type", "json_object"),
                "messages", List.of(
                        Map.of("role", "system", "content", SYSTEM_PROMPT),
                        Map.of("role", "user", "content", objectMapper.writeValueAsString(input))));
        HttpRequest.Builder request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .timeout(Duration.ofSeconds(20))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(body), StandardCharsets.UTF_8));
        if (!apiKey.isEmpty()) {
            request.header("Authorization", "Bearer " + apiKey);
        }
        try {
            HttpResponse<String> response = httpClient.send(request.build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new IOException("HTTP " + response.statusCode());
            }
            JsonNode root = objectMapper.readTree(response.body());
            String content = root.path("choices").path(0).path("message").path("content").asText("");
            return objectMapper.readValue(stripMarkdownFence(content), new TypeReference<LinkedHashMap<String, String>>() {
            });
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            LOG.log(Level.WARNING, "批量命名翻译被中断");
            return Map.of();
        } catch (IOException | RuntimeException ex) {
            LOG.log(Level.WARNING, "批量命名翻译调用失败: " + ex.getMessage());
            return Map.of();
        }
    }

    @Override
    public void close() {
        httpClient.close();
    }

    private static String normalizeEndpoint(String baseUrl) {
        if (baseUrl == null || baseUrl.isBlank()) {
            return "";
        }
        String normalized = baseUrl.trim().replaceAll("/+$", "");
        return normalized.endsWith("/chat/completions") ? normalized : normalized + "/chat/completions";
    }

    private static String stripMarkdownFence(String content) {
        String trimmed = content.trim();
        if (trimmed.startsWith("```")) {
            int newline = trimmed.indexOf('\n');
            int end = trimmed.lastIndexOf("```");
            if (newline > 0 && end > newline) {
                return trimmed.substring(newline + 1, end).trim();
            }
        }
        return trimmed;
    }
}
