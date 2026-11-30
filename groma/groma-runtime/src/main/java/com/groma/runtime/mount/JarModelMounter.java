package com.groma.runtime.mount;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.runtime.RuntimeMountSource;
import com.groma.base.engine.runtime.RuntimeMountSource.ModelLease;
import com.groma.base.engine.runtime.RuntimeMountSource.MountedRuntimeView;
import com.groma.runtime.RuntimeProperties;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.SmartLifecycle;
import org.springframework.core.annotation.Order;

import java.io.IOException;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Stream;

/**
 * 核心磁盘 JAR 挂载器（收割 1030-4，引擎对齐替换原 494 行 Spring 子容器方案）：
 * 实现 {@link RuntimeMountSource}，内置 SHA-256 幂等判重 + 影子临时 JAR 防锁 +
 * Child-First 模型包隔离（防止合包旧类抢占外部新插件类）+ ServiceLoader SPI 与类扫描双发现 +
 * 活跃会话租约归零自动关闭 ClassLoader。挂载语义与 VersionPinnedHotSwapManager 同源：
 * 新会话永远解析激活槽位，退役槽位在活跃租约归零后才释放类加载器，运行中会话不被打断。
 */
@Order(20)
public class JarModelMounter implements RuntimeMountSource, SmartLifecycle {

    private static final Logger log = LoggerFactory.getLogger(JarModelMounter.class);

    public record MountResult(
            String modelCode,
            String version,
            String sha256,
            String jarPath,
            String status
    ) {
    }

    public record UnmountResult(
            String modelCode,
            boolean unmounted,
            String state,
            int remainingLeases
    ) {
    }

    private static final class JarSlot {
        final String modelCode;
        final String version;
        final String sha256;
        final Path sourceJar;
        final Path shadowJar;
        final ChildFirstModelClassLoader classLoader;
        final GromaModuleRuntime runtime;
        final AtomicInteger activeLeases = new AtomicInteger(0);
        final AtomicBoolean retiring = new AtomicBoolean(false);
        final AtomicBoolean closed = new AtomicBoolean(false);

        JarSlot(
                String modelCode,
                String version,
                String sha256,
                Path sourceJar,
                Path shadowJar,
                ChildFirstModelClassLoader classLoader,
                GromaModuleRuntime runtime) {
            this.modelCode = modelCode;
            this.version = version;
            this.sha256 = sha256;
            this.sourceJar = sourceJar;
            this.shadowJar = shadowJar;
            this.classLoader = classLoader;
            this.runtime = runtime;
        }
    }

    /**
     * 模型包优先类加载器：
     * - com.groma.models.* 与模型专属资源优先从当前插件 JAR 加载，防止 bundle-models 合包旧类抢占；
     * - com.groma.base.* / JDK / Spring 严格走父加载器，杜绝 GromaModuleRuntime 等底座类型冲突。
     */
    static final class ChildFirstModelClassLoader extends URLClassLoader {
        private static final String SPI_RESOURCE = "META-INF/services/" + GromaModuleRuntime.class.getName();

        static {
            ClassLoader.registerAsParallelCapable();
        }

        ChildFirstModelClassLoader(URL[] urls, ClassLoader parent) {
            super(urls, parent);
        }

        @Override
        protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
            synchronized (getClassLoadingLock(name)) {
                Class<?> c = findLoadedClass(name);
                if (c == null) {
                    if (name.startsWith("com.groma.models.")) {
                        try {
                            c = findClass(name);
                        } catch (ClassNotFoundException ignored) {
                            c = super.loadClass(name, false);
                        }
                    } else {
                        c = super.loadClass(name, false);
                    }
                }
                if (resolve) {
                    resolveClass(c);
                }
                return c;
            }
        }

        @Override
        public URL getResource(String name) {
            if (isStrictlyIsolatedResource(name)) {
                return findResource(name);
            }
            if (isModelScopedResource(name)) {
                URL local = findResource(name);
                return local != null ? local : super.getResource(name);
            }
            return super.getResource(name);
        }

        @Override
        public Enumeration<URL> getResources(String name) throws IOException {
            if (isStrictlyIsolatedResource(name)) {
                return findResources(name);
            }
            if (isModelScopedResource(name)) {
                Set<URL> ordered = new LinkedHashSet<>(Collections.list(findResources(name)));
                ClassLoader parent = getParent();
                if (parent != null) {
                    ordered.addAll(Collections.list(parent.getResources(name)));
                }
                return Collections.enumeration(ordered);
            }
            return super.getResources(name);
        }

        private static boolean isStrictlyIsolatedResource(String name) {
            return SPI_RESOURCE.equals(name) || name.startsWith("META-INF/groma/");
        }

        private static boolean isModelScopedResource(String name) {
            return name.startsWith("com/groma/models/") || name.startsWith("scripts/");
        }
    }

    private final RuntimeProperties properties;
    private GromaModelRegistryHolder registryHolder;
    private BiConsumer<String, ClassLoader> onModelMountedHook = (id, cl) -> {
    };
    private Consumer<String> onModelUnmountedHook = id -> {
    };
    private final Map<String, JarSlot> activeSlots = new ConcurrentHashMap<>();
    private final Set<JarSlot> retiringSlots = ConcurrentHashMap.newKeySet();
    private volatile boolean running = false;

    public JarModelMounter(RuntimeProperties properties) {
        this.properties = Objects.requireNonNull(properties, "properties");
    }

    /** 挂载生命周期回调持有（避免 mounter ↔ registry 构造环依赖） */
    public interface GromaModelRegistryHolder {
        void registerJarMounted(String modelCode, GromaModuleRuntime runtime, String jarPath);

        boolean unmountJar(String modelCode);
    }

    public void bindRegistry(
            GromaModelRegistryHolder registryHolder,
            BiConsumer<String, ClassLoader> onModelMountedHook,
            Consumer<String> onModelUnmountedHook) {
        this.registryHolder = Objects.requireNonNull(registryHolder, "registryHolder");
        if (onModelMountedHook != null) {
            this.onModelMountedHook = onModelMountedHook;
        }
        if (onModelUnmountedHook != null) {
            this.onModelUnmountedHook = onModelUnmountedHook;
        }
    }

    // ===================== RuntimeMountSource 实现 =====================

    @Override
    public Optional<MountedRuntimeView> peek(String modelCode) {
        JarSlot slot = activeSlots.get(modelCode);
        if (slot == null || slot.retiring.get()) {
            return Optional.empty();
        }
        return Optional.of(toView(slot));
    }

    @Override
    public Optional<GromaModuleRuntime> latest(String modelCode) {
        JarSlot slot = activeSlots.get(modelCode);
        return (slot != null && !slot.retiring.get()) ? Optional.of(slot.runtime) : Optional.empty();
    }

    @Override
    public Optional<ModelLease> lease(String modelCode) {
        while (true) {
            JarSlot slot = activeSlots.get(modelCode);
            if (slot == null || slot.retiring.get()) {
                return Optional.empty();
            }
            slot.activeLeases.incrementAndGet();
            // 双重校验防止并发进入 retiring 状态
            if (slot.retiring.get() || activeSlots.get(modelCode) != slot) {
                releaseSlotLease(slot);
                continue;
            }
            AtomicBoolean leaseClosed = new AtomicBoolean(false);
            return Optional.of(new ModelLease() {
                @Override
                public String modelCode() {
                    return slot.modelCode;
                }

                @Override
                public String version() {
                    return slot.version;
                }

                @Override
                public String kind() {
                    return "jar";
                }

                @Override
                public GromaModuleRuntime runtime() {
                    return slot.runtime;
                }

                @Override
                public ClassLoader classLoader() {
                    return slot.classLoader;
                }

                @Override
                public void close() {
                    if (leaseClosed.compareAndSet(false, true)) {
                        releaseSlotLease(slot);
                    }
                }
            });
        }
    }

    @Override
    public List<MountedRuntimeView> listMounted() {
        return activeSlots.values().stream()
                .filter(s -> !s.retiring.get())
                .map(this::toView)
                .toList();
    }

    // ===================== 扫描、挂载与安全卸载 API =====================

    public synchronized List<MountResult> scanPluginsDirectory() {
        Path dir = resolvePluginsDirectory();
        if (!Files.isDirectory(dir)) {
            return List.of();
        }
        List<MountResult> results = new ArrayList<>();
        try (Stream<Path> stream = Files.list(dir)) {
            List<Path> jars = stream
                    .filter(Files::isRegularFile)
                    .filter(this::isCandidatePluginJar)
                    .sorted()
                    .toList();
            for (Path jar : jars) {
                try {
                    results.addAll(mountJarFile(jar));
                } catch (Exception ex) {
                    log.error("[JarModelMounter] 挂载插件 JAR 失败: {}", jar, ex);
                }
            }
        } catch (IOException ex) {
            log.warn("[JarModelMounter] 扫描插件目录异常: {}", dir, ex);
        }
        return results;
    }

    public synchronized List<MountResult> mountJarFile(Path jarFile) throws IOException {
        Path normalized = jarFile.toAbsolutePath().normalize();
        if (!Files.isRegularFile(normalized)) {
            throw new IllegalArgumentException("模型 JAR 文件不存在: " + normalized);
        }
        String sha256 = sha256Hex(normalized);
        // 若同 SHA-256 的 JAR 当前已处于激活状态，幂等跳过避免重复创建 ClassLoader
        boolean alreadyActiveSameDigest = activeSlots.values().stream()
                .anyMatch(s -> !s.retiring.get() && s.sha256.equals(sha256) && s.sourceJar.equals(normalized));
        if (alreadyActiveSameDigest) {
            return activeSlots.values().stream()
                    .filter(s -> s.sha256.equals(sha256) && s.sourceJar.equals(normalized))
                    .map(s -> new MountResult(s.modelCode, s.version, s.sha256, normalized.toString(), "UNCHANGED"))
                    .toList();
        }
        // 复制为影子临时 JAR，避免 Windows 下锁定 dist/plugins 目录中的原文件影响覆盖部署
        Path shadowDir = Files.createTempDirectory("groma-jar-mount-");
        Path shadowJar = shadowDir.resolve(normalized.getFileName().toString());
        Files.copy(normalized, shadowJar, StandardCopyOption.REPLACE_EXISTING);
        ClassLoader parentCl = resolveParentClassLoader();
        ChildFirstModelClassLoader cl = new ChildFirstModelClassLoader(new URL[]{shadowJar.toUri().toURL()}, parentCl);
        try {
            List<GromaModuleRuntime> runtimes = discoverModuleRuntimes(shadowJar, cl);
            if (runtimes.isEmpty()) {
                throw new IllegalArgumentException("JAR 内未发现 GromaModuleRuntime 实现（SPI 或子类）: " + normalized);
            }
            List<MountResult> mounted = new ArrayList<>();
            for (GromaModuleRuntime runtime : runtimes) {
                String modelCode = runtime.modelCode();
                String version = (runtime.modelVersion() == null || runtime.modelVersion().isBlank())
                        ? "1.0.0"
                        : runtime.modelVersion().trim();
                JarSlot newSlot = new JarSlot(modelCode, version, sha256, normalized, shadowJar, cl, runtime);
                JarSlot previous = activeSlots.put(modelCode, newSlot);
                if (registryHolder != null) {
                    registryHolder.registerJarMounted(modelCode, runtime, normalized.toString());
                }
                onModelMountedHook.accept(modelCode, cl);
                if (previous != null) {
                    markRetiringAndCloseIfIdle(previous);
                }
                String status = previous == null ? "MOUNTED" : "HOT_SWAPPED";
                mounted.add(new MountResult(modelCode, version, sha256, normalized.toString(), status));
                log.info("[JarModelMounter] {} modelCode={}, version={}, jar={}", status, modelCode, version, normalized);
            }
            return mounted;
        } catch (Exception ex) {
            closeQuietly(cl);
            deleteShadowQuietly(shadowJar);
            if (ex instanceof IOException ioEx) {
                throw ioEx;
            }
            throw new IOException("加载模型 JAR 失败: " + normalized, ex);
        }
    }

    /**
     * 安全卸载模型：立即从激活表与 Registry 摘除（禁止新会话接入）；
     * 若活跃租约归零则立即 close ClassLoader，否则转入 RETIRING 待最后一个会话结束时自动 close。
     */
    public synchronized UnmountResult unloadModel(String modelCode) {
        JarSlot removed = activeSlots.remove(modelCode);
        if (removed == null) {
            return new UnmountResult(modelCode, false, "NOT_FOUND", 0);
        }
        if (registryHolder != null) {
            registryHolder.unmountJar(modelCode);
        }
        onModelUnmountedHook.accept(modelCode);
        markRetiringAndCloseIfIdle(removed);
        int remaining = removed.activeLeases.get();
        String state = removed.closed.get() ? "CLOSED" : "RETIRING_DRAINING";
        log.info("[JarModelMounter] Unmount modelCode={}, state={}, remainingLeases={}", modelCode, state, remaining);
        return new UnmountResult(modelCode, true, state, remaining);
    }

    public Path resolvePluginsDirectory() {
        return Paths.get(properties.getPluginsDir()).toAbsolutePath().normalize();
    }

    // ===================== SmartLifecycle 生命周期管理 =====================

    @Override
    public void start() {
        this.running = true;
        if (properties.isAutoScanOnStartup()) {
            List<MountResult> initial = scanPluginsDirectory();
            if (!initial.isEmpty()) {
                log.info("[JarModelMounter] 启动自动挂载完成，加载模型 JAR 数量: {}", initial.size());
            }
        }
    }

    @Override
    @PreDestroy
    public synchronized void stop() {
        this.running = false;
        for (String modelCode : new ArrayList<>(activeSlots.keySet())) {
            JarSlot slot = activeSlots.remove(modelCode);
            if (slot != null) {
                forceCloseSlot(slot);
            }
        }
        for (JarSlot retiring : new ArrayList<>(retiringSlots)) {
            forceCloseSlot(retiring);
        }
        retiringSlots.clear();
    }

    @Override
    public boolean isRunning() {
        return running;
    }

    // ===================== 内部辅助逻辑 =====================

    private List<GromaModuleRuntime> discoverModuleRuntimes(Path jarPath, ClassLoader cl) throws Exception {
        List<GromaModuleRuntime> discovered = new ArrayList<>();
        ServiceLoader<GromaModuleRuntime> loader = ServiceLoader.load(GromaModuleRuntime.class, cl);
        for (GromaModuleRuntime rt : loader) {
            discovered.add(rt);
        }
        if (!discovered.isEmpty()) {
            return discovered;
        }
        // 兜底：若模型未生成 META-INF/services SPI 文件，扫描 com/groma/models/** 下的具体子类
        try (JarFile jf = new JarFile(jarPath.toFile())) {
            Enumeration<JarEntry> entries = jf.entries();
            while (entries.hasMoreElements()) {
                JarEntry entry = entries.nextElement();
                String name = entry.getName();
                if (!name.startsWith("com/groma/models/") || !name.endsWith(".class") || name.contains("$")) {
                    continue;
                }
                String className = name.substring(0, name.length() - 6).replace('/', '.');
                Class<?> candidate = Class.forName(className, false, cl);
                if (!candidate.isInterface()
                        && !Modifier.isAbstract(candidate.getModifiers())
                        && GromaModuleRuntime.class.isAssignableFrom(candidate)) {
                    @SuppressWarnings("unchecked")
                    Class<? extends GromaModuleRuntime> rtClass = (Class<? extends GromaModuleRuntime>) candidate;
                    discovered.add(rtClass.getDeclaredConstructor().newInstance());
                }
            }
        }
        return discovered;
    }

    private void releaseSlotLease(JarSlot slot) {
        int remaining = slot.activeLeases.decrementAndGet();
        if (remaining <= 0 && slot.retiring.get()) {
            forceCloseSlot(slot);
        }
    }

    private void markRetiringAndCloseIfIdle(JarSlot slot) {
        slot.retiring.set(true);
        retiringSlots.add(slot);
        if (slot.activeLeases.get() <= 0) {
            forceCloseSlot(slot);
        }
    }

    private void forceCloseSlot(JarSlot slot) {
        if (!slot.closed.compareAndSet(false, true)) {
            return;
        }
        retiringSlots.remove(slot);
        // 仅当没有其他激活模型共享同一个多模型 JAR 的 ClassLoader 时关闭
        boolean sharedByActive = activeSlots.values().stream()
                .anyMatch(other -> other != slot && other.classLoader == slot.classLoader && !other.closed.get());
        boolean sharedByRetiring = retiringSlots.stream()
                .anyMatch(other -> other != slot && other.classLoader == slot.classLoader && !other.closed.get());
        if (!sharedByActive && !sharedByRetiring) {
            closeQuietly(slot.classLoader);
            deleteShadowQuietly(slot.shadowJar);
        }
    }

    private MountedRuntimeView toView(JarSlot slot) {
        return new MountedRuntimeView(
                slot.modelCode,
                slot.version,
                "jar",
                slot.sourceJar.toString(),
                slot.runtime,
                slot.classLoader,
                slot.activeLeases.get(),
                slot.retiring.get());
    }

    private ClassLoader resolveParentClassLoader() {
        ClassLoader ctx = Thread.currentThread().getContextClassLoader();
        return ctx != null ? ctx : JarModelMounter.class.getClassLoader();
    }

    private boolean isCandidatePluginJar(Path p) {
        String name = p.getFileName().toString();
        return name.endsWith(".jar")
                && !name.endsWith("-sources.jar")
                && !name.endsWith("-javadoc.jar")
                && !name.endsWith("-exec.jar")
                && !name.startsWith("original-");
    }

    private static String sha256Hex(Path file) throws IOException {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(Files.readAllBytes(file));
            return HexFormat.of().formatHex(md.digest());
        } catch (Exception ex) {
            throw new IOException("计算 JAR SHA-256 失败: " + file, ex);
        }
    }

    private static void closeQuietly(URLClassLoader cl) {
        if (cl != null) {
            try {
                cl.close();
            } catch (IOException ignored) {
            }
        }
    }

    private static void deleteShadowQuietly(Path shadowJar) {
        if (shadowJar != null) {
            try {
                Files.deleteIfExists(shadowJar);
                if (shadowJar.getParent() != null) {
                    Files.deleteIfExists(shadowJar.getParent());
                }
            } catch (IOException ignored) {
            }
        }
    }
}
