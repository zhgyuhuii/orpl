package com.groma.studio.naming.cnn;

import java.nio.file.Path;
import java.time.Duration;
import java.util.List;

/**
 * 卷积神经网络（ConvS2Seq）中英命名翻译模型配置契约（1201-1.html 收割，接口口径适配现网）。
 * <p>
 * 下载地址与模型目录均可通过系统属性或环境变量覆盖，便于内网制品库（Nexus / MinIO）部署：
 * <ul>
 *   <li>{@code -Dgroma.naming.cnn.download-url=...} / {@code GROMA_CNN_DOWNLOAD_URL}</li>
 *   <li>{@code -Dgroma.naming.cnn.model-dir=...} / {@code GROMA_CNN_MODEL_DIR}</li>
 *   <li>{@code -Dgroma.naming.cnn.auto-download=false} 关闭自动联网下载</li>
 * </ul>
 */
public record CnnModelConfig(
        String downloadBaseUrl,
        String relativeModelSubDir,
        String classpathResourcePrefix,
        Path explicitModelDirOverride,
        Duration connectTimeout,
        Duration downloadTimeout,
        boolean autoDownloadEnabled
) {

    public static final String ENCODER_FILE = "encoder.onnx";
    public static final String DECODER_FILE = "decoder.onnx";
    public static final String VOCAB_FILE = "vocab.json";
    public static final List<String> REQUIRED_FILES = List.of(ENCODER_FILE, DECODER_FILE, VOCAB_FILE);
    public static final String DEFAULT_RELATIVE_SUB_DIR = "models/cnn-zh2en";
    public static final String DEFAULT_CLASSPATH_PREFIX = "/models/cnn-zh2en";

    public static CnnModelConfig defaults() {
        // 默认不写死任何虚构外网域名（1201-2 收敛）：生产/内网通过
        // -Dgroma.naming.cnn.download-url 或环境变量 GROMA_CNN_DOWNLOAD_URL 注入真实地址；
        // 未配置时零网络请求，直接走本地放置指引并降级拼音兜底。
        // -Dgroma.naming.cnn.enabled=false 显式禁用 CNN 通路（回归基线锁定为词典+拼音）。
        String rawUrl = System.getProperty("groma.naming.cnn.download-url",
                System.getenv().getOrDefault("GROMA_CNN_DOWNLOAD_URL", "")).trim();
        String overrideDir = System.getProperty("groma.naming.cnn.model-dir",
                System.getenv().getOrDefault("GROMA_CNN_MODEL_DIR", "")).trim();
        boolean autoDownload = Boolean.parseBoolean(
                System.getProperty("groma.naming.cnn.auto-download", "true"));
        boolean enabled = Boolean.parseBoolean(
                System.getProperty("groma.naming.cnn.enabled", "true"));
        return new CnnModelConfig(
                enabled ? rawUrl.replaceAll("/+$", "") : "",
                DEFAULT_RELATIVE_SUB_DIR,
                enabled ? DEFAULT_CLASSPATH_PREFIX : "/disabled-by-flag",
                overrideDir.isBlank() || !enabled ? null : Path.of(overrideDir),
                Duration.ofSeconds(3),
                Duration.ofSeconds(60),
                autoDownload && enabled
        );
    }

    /** 是否配置了可用的 HTTP(S) 下载源（未配置时不发起任何网络请求） */
    public boolean hasConfiguredDownloadUrl() {
        return downloadBaseUrl != null
                && (downloadBaseUrl.startsWith("http://") || downloadBaseUrl.startsWith("https://"));
    }
}
