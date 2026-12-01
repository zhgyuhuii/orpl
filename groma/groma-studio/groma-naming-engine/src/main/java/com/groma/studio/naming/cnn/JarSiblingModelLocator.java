package com.groma.studio.naming.cnn;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.security.CodeSource;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 卷积模型寻址与自动下载器（1201-1 收割 + 1201-2 红线收敛，NP-R01 合规：全链路 SLF4J 日志）：
 * <ol>
 *   <li>优先读取 JAR 同级目录 {@code {jarDir}/models/cnn-zh2en/}</li>
 *   <li>其次检查 Classpath resources（{@code /models/cnn-zh2en/}，随打包进入 JAR）并释放至 JAR 同级目录</li>
 *   <li>本地缺失且已配置下载源时自动通过 HTTP(S) 下载（进程内仅一轮）；未配置下载源时零网络请求</li>
 *   <li>无模型且无法下载时，输出一次下载地址与放置路径指引（SLF4J + 测试可断言的 lastNotice），
 *       随后自动熔断降级拼音兜底</li>
 * </ol>
 * 兼容 Spring Boot Fat-JAR 的 {@code nested:} / {@code jar:file:} URI（直接 {@code Path.of(uri)} 会在生产包崩溃）。
 */
public final class JarSiblingModelLocator {

    private static final Logger LOG = LoggerFactory.getLogger(JarSiblingModelLocator.class);

    /** 确保同一进程生命周期内缺模型指引只记录一次，避免编译上百个实体时刷屏 */
    private static final AtomicBoolean MISSING_WARNED = new AtomicBoolean(false);
    /** 进程级下载尝试熔断：同进程只发一轮下载请求，失败后各实例直接走离线指引（一次连接超时上限） */
    private static final AtomicBoolean DOWNLOAD_ATTEMPTED = new AtomicBoolean(false);
    /** 最近一次缺模型指引文案（不受日志 provider 缺失影响，供测试断言） */
    private static final AtomicReference<String> LAST_NOTICE = new AtomicReference<>("");

    private final CnnModelConfig config;

    public JarSiblingModelLocator(CnnModelConfig config) {
        this.config = config;
    }

    /**
     * 解析并准备就绪本地模型目录；若本地无模型且无法下载，输出放置指引并返回 Optional.empty()
     */
    public Optional<Path> locateOrDownloadModelDir() {
        Path targetDir = resolveTargetModelDir();
        // 1. 检查 JAR 同级目录是否已存在完整模型文件
        if (isModelComplete(targetDir)) {
            return Optional.of(targetDir);
        }
        try {
            Files.createDirectories(targetDir);
        } catch (IOException ex) {
            emitMissingNotice(targetDir, "无法创建模型目录: " + ex.getMessage());
            return Optional.empty();
        }
        // 加进程级文件锁，防止并发测试或多模块同时触发重复下载写坏文件
        Path lockFile = targetDir.resolve(".model.lock");
        try (FileChannel channel = FileChannel.open(lockFile,
                StandardOpenOption.CREATE, StandardOpenOption.WRITE);
             FileLock ignored = channel.lock()) {
            // 双重检查：可能前一个持有锁的线程已经解压或下载完毕
            if (isModelComplete(targetDir)) {
                return Optional.of(targetDir);
            }
            // 2. 尝试从 Classpath（src/main/resources/models/cnn-zh2en 随包分发）释放至 JAR 同级目录
            if (extractFromClasspathResources(targetDir)) {
                return Optional.of(targetDir);
            }
            // 3. 本地与 resources 均无模型：已配置下载源才联网自动下载（进程内仅一轮）
            if (config.autoDownloadEnabled() && config.hasConfiguredDownloadUrl()
                    && DOWNLOAD_ATTEMPTED.compareAndSet(false, true) && downloadModelFiles(targetDir)) {
                return Optional.of(targetDir);
            }
            // 4. 无模型且无法下载（或未配置下载源）：输出明确操作指引后熔断降级
            emitMissingNotice(targetDir, config.hasConfiguredDownloadUrl()
                    ? "本地未检测到模型且当前环境无法连接模型仓库"
                    : "本地及 resources 下未放入模型权重，且未配置 -Dgroma.naming.cnn.download-url");
            return Optional.empty();
        } catch (IOException ex) {
            emitMissingNotice(targetDir, ex.getMessage());
            return Optional.empty();
        }
    }

    /**
     * 精确定位当前运行的 JAR 包所在同级目录（兼容 IDE classes 目录、普通 JAR 及 Spring Boot nested:/jar: Fat-JAR）
     */
    public Path resolveTargetModelDir() {
        if (config.explicitModelDirOverride() != null) {
            return config.explicitModelDirOverride().toAbsolutePath().normalize();
        }
        try {
            CodeSource codeSource = JarSiblingModelLocator.class.getProtectionDomain().getCodeSource();
            if (codeSource != null && codeSource.getLocation() != null) {
                Path baseDir = extractHostDirectory(codeSource.getLocation());
                if (baseDir != null && Files.isWritable(baseDir)) {
                    return baseDir.resolve(config.relativeModelSubDir()).toAbsolutePath().normalize();
                }
            }
        } catch (Exception ignored) {
            // 降级使用工作目录
        }
        return Path.of(System.getProperty("user.dir"))
                .resolve(config.relativeModelSubDir())
                .toAbsolutePath()
                .normalize();
    }

    private Path extractHostDirectory(URL location) throws Exception {
        String raw = location.toURI().toString();
        // 兼容 Spring Boot 3.2+ 的 jar:nested:/opt/app/boot.jar/!BOOT-INF/... 与传统 jar:file:/opt/app/boot.jar!/...
        if (raw.startsWith("jar:")) {
            raw = raw.substring("jar:".length());
        }
        if (raw.startsWith("nested:")) {
            raw = "file:" + raw.substring("nested:".length());
        }
        int bangIdx = raw.indexOf('!');
        if (bangIdx > 0) {
            raw = raw.substring(0, bangIdx);
        }
        // 去除 Spring Boot nested 尾部可能残留的分隔斜杠
        if (raw.endsWith(".jar/")) {
            raw = raw.substring(0, raw.length() - 1);
        }
        Path codePath = Path.of(URI.create(raw)).toAbsolutePath().normalize();
        if (Files.isRegularFile(codePath)) {
            // 运行于 xxx.jar 时，返回该 jar 所在的父目录（即与 jar 包同级！）
            return codePath.getParent();
        }
        // IDE 开发态运行于 target/classes 时，返回 target 目录（模型与编译产物同 target 根）
        if (codePath.endsWith("classes") && codePath.getParent() != null) {
            return codePath.getParent();
        }
        return codePath;
    }

    private boolean isModelComplete(Path dir) {
        if (dir == null || !Files.isDirectory(dir)) {
            return false;
        }
        for (String fileName : CnnModelConfig.REQUIRED_FILES) {
            Path f = dir.resolve(fileName);
            try {
                if (!Files.isRegularFile(f) || Files.size(f) <= 16L) {
                    return false;
                }
            } catch (IOException ex) {
                return false;
            }
        }
        return true;
    }

    private boolean extractFromClasspathResources(Path targetDir) {
        String prefix = config.classpathResourcePrefix().replaceAll("/+$", "");
        // 先探测全部必需文件是否均存在于 resources 下，避免释放到一半失败留下残缺模型
        for (String fileName : CnnModelConfig.REQUIRED_FILES) {
            if (JarSiblingModelLocator.class.getResource(prefix + "/" + fileName) == null) {
                return false;
            }
        }
        try {
            for (String fileName : CnnModelConfig.REQUIRED_FILES) {
                try (InputStream in = JarSiblingModelLocator.class.getResourceAsStream(prefix + "/" + fileName)) {
                    if (in == null) {
                        return false;
                    }
                    Path tmp = targetDir.resolve(fileName + ".extract.part");
                    Path dest = targetDir.resolve(fileName);
                    Files.copy(in, tmp, StandardCopyOption.REPLACE_EXISTING);
                    Files.move(tmp, dest, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                }
            }
            return true;
        } catch (IOException ex) {
            return false;
        }
    }

    private boolean downloadModelFiles(Path targetDir) {
        try (HttpClient client = HttpClient.newBuilder()
                .connectTimeout(config.connectTimeout())
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build()) {
            LOG.info("[Groma-Naming] 本地未找到卷积翻译模型，正在尝试自动下载至: {}", targetDir);
            for (String fileName : CnnModelConfig.REQUIRED_FILES) {
                String fileUrl = config.downloadBaseUrl() + "/" + fileName;
                Path tmpFile = targetDir.resolve(fileName + ".download.part");
                try {
                    HttpRequest request = HttpRequest.newBuilder()
                            .uri(URI.create(fileUrl))
                            .timeout(config.downloadTimeout())
                            .header("User-Agent", "Groma-Naming-Engine/2.0")
                            .GET()
                            .build();
                    HttpResponse<Path> response = client.send(request, HttpResponse.BodyHandlers.ofFile(tmpFile));
                    if (response.statusCode() < 200 || response.statusCode() >= 300 || Files.size(tmpFile) <= 16L) {
                        Files.deleteIfExists(tmpFile);
                        return false;
                    }
                    Files.move(tmpFile, targetDir.resolve(fileName),
                            StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                    LOG.info("[Groma-Naming] 已下载模型组件: {}", fileName);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    silentDelete(tmpFile);
                    return false;
                } catch (Exception ex) {
                    silentDelete(tmpFile);
                    return false;
                }
            }
            LOG.info("[Groma-Naming] 卷积翻译模型自动下载完成，存放路径: {}", targetDir);
            return true;
        }
    }

    /**
     * 缺模型放置指引（NP-R01 合规：SLF4J 输出 + AtomicReference 存档供测试断言）。
     * 文案保持规范要求格式："没有翻译模型 请到 {地址} 下载 放在 {路径} 地方"。
     */
    public void emitMissingNotice(Path expectedDir, String detailReason) {
        Path actualPlaceDir = expectedDir != null ? expectedDir : resolveTargetModelDir();
        String downloadSource = config.hasConfiguredDownloadUrl()
                ? config.downloadBaseUrl()
                : "<内网模型制品库地址（可通过 -Dgroma.naming.cnn.download-url 配置）>";
        String notice = "没有翻译模型 请到 " + downloadSource + " 下载 放在 " + actualPlaceDir
                + " 地方（原因：" + (detailReason == null ? "模型不可用" : detailReason)
                + "；所需文件：" + String.join(", ", CnnModelConfig.REQUIRED_FILES)
                + "；当前已自动切换为领域词典+完整拼音音节兜底）";
        LAST_NOTICE.set(notice);
        if (MISSING_WARNED.compareAndSet(false, true)) {
            LOG.warn("[Groma-Naming] {}", notice);
        }
    }

    /** 最近一次缺模型指引文案（测试断言用；无 SLF4J provider 的环境下日志不可见，此值始终可读） */
    public static String lastNoticeForTest() {
        return LAST_NOTICE.get();
    }

    /** 仅供单测重置进程级"只提示一次 / 只下载一轮"状态 */
    static void resetNoticeForTest() {
        MISSING_WARNED.set(false);
        DOWNLOAD_ATTEMPTED.set(false);
        LAST_NOTICE.set("");
    }

    private static void silentDelete(Path p) {
        try {
            Files.deleteIfExists(p);
        } catch (IOException ignored) {
        }
    }
}
