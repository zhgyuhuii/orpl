package com.groma.runtime.registry;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.base.engine.runtime.RuntimeMountSource;
import com.groma.base.engine.runtime.RuntimeMountSource.ModelLease;
import com.groma.base.engine.runtime.RuntimeMountSource.MountedRuntimeView;
import com.groma.base.mcp.manifest.GromaToolManifest;
import com.groma.base.mcp.registry.ModelToolRegistrar;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 全局模型注册中心（设计书第一章 bootstrap/registry 规划，T3 落地；1030-4 收割改造）：
 * 统一"合包（ServiceLoader / 主类路径内置）+ 动态挂载源（{@link RuntimeMountSource}：编译器热替换
 * 与磁盘 JAR 双实现）"模型来源的解析入口，消除
 * {@code ModelPipelineService.hotMounted} / {@code GromaMcpEnginePortImpl.hotRuntimes} /
 * {@code SessionArchiveService.resolveRuntimeOf} 三处各自为政的注册表。
 * <p>
 * 关键语义（修复原实现的两个正确性缺陷）：
 * <ol>
 *   <li>会话级租约持有：动态挂载模型的 {@link ModelLease} 由本中心持有到会话停止
 *       （经 {@link GromaSessionManager.SessionLifecycleListener} 回调释放），
 *       热更新挂新版本 retire 旧版本时旧类加载器因引用计数 &gt; 0 而保活，运行中会话不被提前回收；</li>
 *   <li>新会话始终解析最新版本：不再缓存 modelCode → runtime 映射，热更后新会话立即用上新版本，
 *       并回调 {@link ModelToolRegistrar#onModelMountedAsync} 刷新 MCP 动态工具清单。</li>
 * </ol>
 * 挂载源解析顺序：合包（ServiceLoader / 已注册内置）在前，动态挂载源按装配顺序
 * （hotswap 优先于 jar）在后；同名模型以动态源为最新（{@link #listMounted()} 覆盖展示）。
 * 由 {@code RuntimeConfiguration#gromaModelRegistry} 装配为 Bean（需在构造后采集内置模型并绑定挂载回调）。
 */
public class GromaModelRegistry {

    private static final Logger LOG = LoggerFactory.getLogger(GromaModelRegistry.class);

    /** 已挂载模型视图 */
    public record MountedModel(GromaModuleRuntime runtime, String mountKind) {
    }

    /** 挂载详情描述（RuntimeModelController 运维视图；1030-4 收割新增） */
    public record RegisteredModelDescriptor(
            String modelCode,
            String version,
            String kind,
            String location,
            int activeLeases,
            boolean retiring,
            Instant updatedAt
    ) {
    }

    /** 主类路径内置模型登记（IDEA 源码直跑 / bundle-models 合包） */
    private record StaticEntry(
            String modelCode,
            String version,
            GromaModuleRuntime runtime,
            Instant registeredAt
    ) {
    }

    private record JarCatalogMeta(
            String modelCode,
            String version,
            String jarPath,
            Instant mountedAt
    ) {
    }

    private final GromaSessionManager sessions;
    /** 动态挂载源（装配顺序即解析顺序：hotswap @Order(10) 在前、jar @Order(20) 在后） */
    private final List<RuntimeMountSource> mountSources;
    private final ObjectProvider<ModelToolRegistrar> registrarProvider;
    private final ObjectProvider<GromaWorldContext.ExternalScriptIoExecutor> scriptIoExecutorProvider;
    private final ObjectMapper mapper = new ObjectMapper();
    /** 会话 id → 动态挂载模型租约（宿主生命周期内由会话持有，停止时释放） */
    private final ConcurrentHashMap<String, ModelLease> sessionLeases = new ConcurrentHashMap<>();
    private final Map<String, StaticEntry> classpathModels = new ConcurrentHashMap<>();
    private final Map<String, JarCatalogMeta> jarCatalog = new ConcurrentHashMap<>();

    public GromaModelRegistry(GromaSessionManager sessions,
                              List<RuntimeMountSource> mountSources,
                              ObjectProvider<ModelToolRegistrar> registrarProvider,
                              ObjectProvider<GromaWorldContext.ExternalScriptIoExecutor> scriptIoExecutorProvider) {
        this.sessions = sessions;
        this.mountSources = mountSources != null ? List.copyOf(mountSources) : List.of();
        this.registrarProvider = registrarProvider;
        this.scriptIoExecutorProvider = scriptIoExecutorProvider;
        this.sessions.addLifecycleListener(this::releaseSessionLease);
    }

    // ---------------- 内置模型登记（IDEA 源码直跑 / bundle-models 合包） ----------------

    /**
     * 注册主类加载器已内置的模型（RuntimeConfiguration 启动时自动采集 Spring Bean 与 SPI）。
     */
    public void registerClasspathModel(GromaModuleRuntime runtime, String location) {
        java.util.Objects.requireNonNull(runtime, "runtime");
        String modelCode = runtime.modelCode();
        classpathModels.put(modelCode, new StaticEntry(
                modelCode, normalizeVersion(runtime.modelVersion()), runtime, Instant.now()));
        LOG.info("[Registry] 已注册内置/合包模型: modelCode={}, version={}, location={}",
                modelCode, runtime.modelVersion(), location);
    }

    /**
     * 由 JarModelMounter 在挂载/更新磁盘模型 JAR 后登记元数据（version 取 runtime.modelVersion()）。
     */
    public void registerJarMounted(String modelCode, GromaModuleRuntime runtime, String jarPath) {
        java.util.Objects.requireNonNull(modelCode, "modelCode");
        java.util.Objects.requireNonNull(runtime, "runtime");
        jarCatalog.put(modelCode, new JarCatalogMeta(
                modelCode, normalizeVersion(runtime.modelVersion()), jarPath, Instant.now()));
    }

    /**
     * 由 JarModelMounter 在卸载磁盘模型 JAR 时移除登记。
     */
    public boolean unmountJar(String modelCode) {
        return jarCatalog.remove(modelCode) != null;
    }

    // ---------------- 模型解析 ----------------

    /** 全量已挂载模型：合包在前、动态挂载源视图在后（同 code 以动态源为最新） */
    public List<MountedModel> listMounted() {
        List<MountedModel> out = new ArrayList<>();
        // 收割（1203-3）：ServiceLoader 容忍单个 provider 失败（陈旧模型包 skipMain 后类不在但
        // META-INF/services 注册文件仍在 classpath，迭代会抛 ServiceConfigurationError）
        var loader = ServiceLoader.load(GromaModuleRuntime.class, GromaModelRegistry.class.getClassLoader());
        var it = loader.iterator();
        while (true) {
            GromaModuleRuntime runtime;
            try {
                if (!it.hasNext()) break;
                runtime = it.next();
            } catch (java.util.ServiceConfigurationError ex) {
                LOG.warn("[Registry] 跳过不可加载的模型 provider: {}", ex.getMessage());
                continue;
            }
            out.add(new MountedModel(runtime, "bundled"));
        }
        for (StaticEntry entry : classpathModels.values()) {
            if (out.stream().noneMatch(m -> m.runtime().modelCode().equals(entry.modelCode()))) {
                out.add(new MountedModel(entry.runtime(), "classpath"));
            }
        }
        for (RuntimeMountSource source : mountSources) {
            for (MountedRuntimeView view : source.listMounted()) {
                out.removeIf(m -> m.runtime().modelCode().equals(view.modelCode()));
                out.add(new MountedModel(view.runtime(), view.kind() + "@" + view.version()));
            }
        }
        return out;
    }

    /** 汇总当前服务内所有可用模型描述（动态挂载源覆盖同名内置；RuntimeModelController 消费） */
    public List<RegisteredModelDescriptor> listModels() {
        Map<String, RegisteredModelDescriptor> merged = new LinkedHashMap<>();
        for (StaticEntry entry : classpathModels.values()) {
            merged.put(entry.modelCode(), new RegisteredModelDescriptor(
                    entry.modelCode(), entry.version(), "classpath", "classpath", 0, false, entry.registeredAt()));
        }
        for (RuntimeMountSource source : mountSources) {
            for (MountedRuntimeView view : source.listMounted()) {
                JarCatalogMeta jarMeta = jarCatalog.get(view.modelCode());
                Instant ts = jarMeta != null ? jarMeta.mountedAt() : Instant.now();
                merged.put(view.modelCode(), new RegisteredModelDescriptor(
                        view.modelCode(), view.version(), view.kind(), view.sourceLocation(),
                        view.activeLeases(), view.retiring(), ts));
            }
        }
        return new ArrayList<>(merged.values());
    }

    public Optional<MountedModel> find(String modelCode, String expectedVersionOrNull) {
        return listMounted().stream()
                .filter(m -> m.runtime().modelCode().equals(modelCode))
                .filter(m -> expectedVersionOrNull == null || m.runtime().modelVersion().equals(expectedVersionOrNull))
                .findFirst();
    }

    /**
     * 为新会话解析模型并创建会话：合包模型直接启动；动态挂载模型申请租约并持有至会话停止。
     * sceneCode 为空时取模型首个场景（无状态过程执行的默认语义）。返回新会话 id。
     */
    public String startSession(String modelCode, String sceneCode, Map<String, Object> initialOverrides,
                               Long seed, boolean startPaused) {
        GromaWorldContext.ExternalScriptIoExecutor scriptExecutor = scriptIoExecutorProvider.getIfAvailable();
        java.util.function.Consumer<GromaWorldContext> beforeInit = scriptExecutor == null ? null
                : ctx -> ctx.setExternalScriptIoExecutor(scriptExecutor);
        GromaModuleRuntime bundled = findBundled(modelCode);
        if (bundled != null) {
            return sessions.startSession(bundled, defaultSceneOf(bundled, sceneCode), initialOverrides, seed,
                    startPaused, beforeInit);
        }
        StaticEntry registered = classpathModels.get(modelCode);
        if (registered != null) {
            return sessions.startSession(registered.runtime(), defaultSceneOf(registered.runtime(), sceneCode),
                    initialOverrides, seed, startPaused, beforeInit);
        }
        for (RuntimeMountSource source : mountSources) {
            Optional<ModelLease> lease = source.lease(modelCode);
            if (lease.isEmpty()) {
                continue;
            }
            try {
                GromaModuleRuntime runtime = lease.get().runtime();
                String sessionId = sessions.startSession(runtime, defaultSceneOf(runtime, sceneCode),
                        initialOverrides, seed, startPaused, beforeInit);
                sessionLeases.put(sessionId, lease.get());
                return sessionId;
            } catch (RuntimeException ex) {
                // 会话创建失败（场景不存在 / 并发超限等）时立即归还租约，避免引用计数泄漏
                lease.get().close();
                throw ex;
            }
        }
        throw new IllegalArgumentException("MODEL_NOT_FOUND: 模型未挂载 -> " + modelCode);
    }

    private String defaultSceneOf(GromaModuleRuntime runtime, String sceneCode) {
        if (sceneCode != null && !sceneCode.isBlank()) {
            return sceneCode;
        }
        return runtime.scenes().isEmpty() ? null : runtime.scenes().get(0).sceneCode();
    }

    /** 仅读取解析（存档恢复等需要运行时实例但不经 startSession 的场景一律改走 startSession） */
    public Optional<GromaModuleRuntime> peekRuntime(String modelCode) {
        return find(modelCode, null).map(MountedModel::runtime);
    }

    // ---------------- 动态挂载回调 ----------------

    /**
     * 模型构建流水线热挂载 / 插件 JAR 挂载完成后调用：无注册中心缓存需要失效（每次会话解析均取最新），
     * 负责从最新挂载视图的隔离类加载器读取 MCP 工具清单并异步刷新动态工具
     * （旧版本工具先卸载再注册，见 ModelToolRegistrar）。
     */
    public void onModelMounted(String modelCode) {
        ModelToolRegistrar registrar = registrarProvider.getIfAvailable();
        if (registrar == null) {
            return;
        }
        for (RuntimeMountSource source : mountSources) {
            Optional<MountedRuntimeView> view = source.peek(modelCode);
            if (view.isPresent()) {
                GromaToolManifest manifest = readManifest(view.get().classLoader(), modelCode);
                if (manifest != null) {
                    registrar.onModelMountedAsync(manifest);
                    LOG.info("[Registry] 模型 {}@{}（{}）已触发 MCP 动态工具异步刷新",
                            modelCode, view.get().version(), view.get().kind());
                }
                return;
            }
        }
    }

    // ---------------- 内部 ----------------

    private void releaseSessionLease(String sessionId) {
        ModelLease lease = sessionLeases.remove(sessionId);
        if (lease != null) {
            lease.close();
            LOG.debug("[Registry] 会话 {} 已释放模型 {}@{} 租约", sessionId, lease.modelCode(), lease.version());
        }
    }

    private GromaModuleRuntime findBundled(String modelCode) {
        var it = ServiceLoader.load(GromaModuleRuntime.class,
                GromaModelRegistry.class.getClassLoader()).iterator();
        while (true) {
            GromaModuleRuntime runtime;
            try {
                if (!it.hasNext()) break;
                runtime = it.next();
            } catch (java.util.ServiceConfigurationError ex) {
                LOG.warn("[Registry] 跳过不可加载的模型 provider: {}", ex.getMessage());
                continue;
            }
            if (runtime.modelCode().equals(modelCode)) {
                return runtime;
            }
        }
        return null;
    }

    private static String normalizeVersion(String raw) {
        return (raw == null || raw.isBlank()) ? "1.0.0" : raw.trim();
    }

    private GromaToolManifest readManifest(ClassLoader loader, String modelCode) {
        if (loader == null) {
            return null;
        }
        try (InputStream in = loader.getResourceAsStream("META-INF/groma/mcp/manifest.json")) {
            if (in == null) {
                return null;
            }
            return mapper.readValue(new String(in.readAllBytes(), StandardCharsets.UTF_8), GromaToolManifest.class);
        } catch (Exception ex) {
            LOG.warn("[Registry] 模型 {} 工具清单读取失败: {}", modelCode, ex.getMessage());
            return null;
        }
    }
}
