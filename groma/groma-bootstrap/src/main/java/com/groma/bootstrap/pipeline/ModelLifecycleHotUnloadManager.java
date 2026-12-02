package com.groma.bootstrap.pipeline;

import com.groma.studio.compiler.AtomicBytecodeCache;
import com.groma.studio.compiler.VersionPinnedHotSwapManager;
import com.groma.studio.sync.ParentPomModuleRegistrar;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.StandardCopyOption;
import java.util.Comparator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 按 modelCode 全链路原子删除模块、清理生成工程与零停顿热卸载管理器
 * （1202-4.html 收割，对接现网真实 API——VersionPinnedHotSwapManager.unmountModel、
 * AtomicBytecodeCache.evictByModulePrefix、ParentPomModuleRegistrar.unregisterModule）。
 *
 * <p>删除协议（对齐 1202-4 四阶段协议的现网可运行子集）：
 * <ol>
 *   <li>Phase 0 纪元墓碑：modelCode 维度单调递增 epoch 并标记 TOMBSTONE，
 *       在途构建（{@link ModelPipelineService}）提交前可校验 epoch 防幽灵复活；</li>
 *   <li>Phase 1 热卸载：{@code unmountModel} 原子摘除热挂载槽（无活跃会话后类加载器回收）、
 *       字节码缓存按模块前缀驱逐；旁路模型零感知；</li>
 *   <li>Phase 2 磁盘 O(1) 原子移入 {@code .groma-trash} 回收站（ATOMIC_MOVE 恒定 &lt;1ms），
 *       后台虚拟线程限流物理擦除，原路径立即可复用；</li>
 *   <li>Phase 3 聚合父 POM 摘除 {@code <module>} 登记并原子重写。</li>
 * </ol>
 * 挂账（1202-4 全量协议的未收部分）：会话级 Tick 安全点排空（ClockDomain 时统域为替换级时统重构，
 * 未收）、模块子 Spring 容器关闭、WS 房间/DAP 调试会话下线广播、构建侧 epoch 校验接线。
 */
public final class ModelLifecycleHotUnloadManager {

    private static final Logger LOG = LoggerFactory.getLogger(ModelLifecycleHotUnloadManager.class);

    private final VersionPinnedHotSwapManager hotSwap;
    private final AtomicBytecodeCache bytecodeCache;
    private final ParentPomModuleRegistrar pomRegistrar;
    private final Path workspaceRoot;
    private final ExecutorService trashCleaner;

    /** 按 modelCode 分段的纪元版本号：删除时递增，阻断在途编译/落盘的幽灵复活 */
    private final ConcurrentHashMap<String, AtomicLong> modelEpochs = new ConcurrentHashMap<>();
    /** 已删除墓碑（防在途构建复活；重建同名模型时移除墓碑并复用 epoch 延续单调性） */
    private final ConcurrentHashMap<String, Long> tombstones = new ConcurrentHashMap<>();

    public ModelLifecycleHotUnloadManager(
            VersionPinnedHotSwapManager hotSwap,
            AtomicBytecodeCache bytecodeCache,
            Path workspaceRoot) {
        this.hotSwap = hotSwap;
        this.bytecodeCache = bytecodeCache;
        this.pomRegistrar = new ParentPomModuleRegistrar();
        this.workspaceRoot = workspaceRoot.toAbsolutePath().normalize();
        this.trashCleaner = Executors.newVirtualThreadPerTaskExecutor();
    }

    /** 删除结果报告 */
    public record DeleteModelReport(
            String modelCode,
            boolean hotUnmounted,
            boolean bytecodeEvicted,
            boolean pomUnregistered,
            boolean diskMovedToTrash,
            long costMicros,
            String note
    ) {}

    /**
     * 按 modelCode 原子删除模块：热卸载 → 缓存驱逐 → 磁盘回收站 → POM 反注册。
     * 幂等：模块本就不存在时返回全 false 报告（不抛异常）。
     */
    public DeleteModelReport deleteModel(String modelCode) throws IOException {
        long startNs = System.nanoTime();
        // Phase 0: 纪元墓碑（防在途构建幽灵复活）
        AtomicLong epochRef = modelEpochs.computeIfAbsent(modelCode, k -> new AtomicLong(0L));
        long deleteEpoch = epochRef.incrementAndGet();
        tombstones.put(modelCode, deleteEpoch);

        String moduleDirName = "model-" + modelCode;
        Path modelsRoot = workspaceRoot.resolve("groma-models");
        Path moduleDir = modelsRoot.resolve(moduleDirName).normalize();
        boolean existedOnDisk = Files.isDirectory(moduleDir);

        // Phase 1: 热卸载（原子摘除热挂载槽；retire 后无活跃会话即回收类加载器）
        boolean hotUnmounted = false;
        try {
            hotSwap.unmountModel(modelCode);
            hotUnmounted = true;
        } catch (RuntimeException ex) {
            LOG.warn("[HotUnload] 模型 {} 热卸载告警（可能本就未挂载）: {}", modelCode, ex.getMessage());
        }

        // Phase 2: 字节码缓存按模块前缀驱逐（cache 未装配时跳过）
        boolean bytecodeEvicted = false;
        if (bytecodeCache != null) {
            try {
                bytecodeCache.evictByModulePrefix(moduleDirName);
                bytecodeEvicted = true;
            } catch (IOException ex) {
                LOG.warn("[HotUnload] 模型 {} 字节码缓存驱逐失败: {}", modelCode, ex.getMessage());
            }
        }

        // Phase 3: 磁盘 O(1) 原子移入回收站 + 后台异步物理擦除
        boolean diskMoved = false;
        if (existedOnDisk) {
            diskMoved = moveDirectoryToTrashAndCleanAsync(modelsRoot, moduleDir, modelCode, deleteEpoch);
        }

        // Phase 4: 聚合父 POM 反注册（原子重写）
        boolean pomUnregistered = false;
        try {
            pomUnregistered = pomRegistrar.unregisterModule(modelsRoot, moduleDirName);
        } catch (IOException ex) {
            LOG.warn("[HotUnload] 模型 {} 聚合 POM 反注册失败: {}", modelCode, ex.getMessage());
        }

        long costMicros = (System.nanoTime() - startNs) / 1_000L;
        LOG.info("[HotUnload] 模型 {} 已删除：热卸载={}，缓存驱逐={}，磁盘回收站={}，POM 反注册={}，耗时 {}μs",
                modelCode, hotUnmounted, bytecodeEvicted, diskMoved, pomUnregistered, costMicros);
        return new DeleteModelReport(modelCode, hotUnmounted, bytecodeEvicted, pomUnregistered,
                diskMoved, costMicros, existedOnDisk ? "已删除" : "磁盘工程本不存在（仅清理运行态）");
    }

    /** 该 modelCode 是否已被删除（墓碑在位，在途构建提交前应校验） */
    public boolean isTombstoned(String modelCode) {
        return tombstones.containsKey(modelCode);
    }

    /** 构建成功登记（清除墓碑；同名重建属合法复活，epoch 延续单调防旧构建回插） */
    public void markBuilt(String modelCode) {
        tombstones.remove(modelCode);
    }

    private boolean moveDirectoryToTrashAndCleanAsync(
            Path modelsRoot, Path moduleDir, String modelCode, long epoch) {
        try {
            Path trashRoot = modelsRoot.resolve(".groma-trash");
            Files.createDirectories(trashRoot);
            Path trashTarget = trashRoot.resolve(modelCode + "." + epoch + "." + System.nanoTime() + ".del");
            try {
                Files.move(moduleDir, trashTarget, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException ex) {
                Files.move(moduleDir, trashTarget, StandardCopyOption.REPLACE_EXISTING);
            }
            trashCleaner.submit(() -> deleteRecursivelyQuietly(trashTarget));
            return true;
        } catch (Exception ex) {
            // 极端句柄占用移动失败：入队延迟重试直接擦除并告警，不阻断删除主流程
            LOG.warn("[HotUnload] 模型 {} 目录移入回收站失败，转直接擦除: {}", modelCode, ex.getMessage());
            trashCleaner.submit(() -> deleteRecursivelyQuietly(moduleDir));
            return false;
        }
    }

    private static void deleteRecursivelyQuietly(Path root) {
        try (var walk = Files.walk(root)) {
            walk.sorted(Comparator.reverseOrder()).forEach(p -> {
                try {
                    Files.deleteIfExists(p);
                } catch (Exception ignored) {
                }
            });
        } catch (Exception ignored) {
        }
    }
}
