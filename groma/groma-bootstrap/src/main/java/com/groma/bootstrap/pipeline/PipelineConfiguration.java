package com.groma.bootstrap.pipeline;

import com.groma.studio.compiler.AtomicBytecodeCache;
import com.groma.studio.compiler.EcjInMemoryCompiler;
import com.groma.studio.compiler.JavacParityVerifier;
import com.groma.studio.compiler.VersionPinnedHotSwapManager;
import com.groma.studio.sync.WorkspaceSyncService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Path;

/**
 * 流水线组件装配（阶段 2-C3）：ECJ 内存编译器、字节码缓存、版本钉住热挂载管理器、
 * 工程同步服务与 javac 对拍器；模型注册中心（T3）在热挂载管理器之上组装。
 */
@Configuration
public class PipelineConfiguration {

    @Bean(destroyMethod = "")
    @org.springframework.core.annotation.Order(10)
    public VersionPinnedHotSwapManager versionPinnedHotSwapManager(
            @Value("${groma.pipeline.bytecode-cache-dir:}") String cacheDir,
            @Value("${groma.pipeline.workspace-root:groma-workspace}") String workspaceRoot) {
        AtomicBytecodeCache cache = cacheDir == null || cacheDir.isBlank()
                ? null
                : new AtomicBytecodeCache(Path.of(cacheDir), "ecj", "base");
        ClassLoader parent = Thread.currentThread().getContextClassLoader();
        return new VersionPinnedHotSwapManager(new EcjInMemoryCompiler(), cache, parent);
    }

    /** 统一多时统管理服务（1202-5 收割）：纯域管理内核，零线程零阻塞原语 */
    @org.springframework.context.annotation.Bean
    public com.groma.base.engine.time.GromaTimeSystemService gromaTimeSystemService() {
        return new com.groma.base.engine.time.GromaTimeSystemService();
    }

    /**
     * 主授时振荡调度线程（1202-4/1202-5 收割）：单线程守护调度、按固定间隔批量 pulse 全部时统域——
     * 授时与业务计算物理分离；域内业务再慢也不影响 publishedTick 稳步推进。
     */
    @org.springframework.context.annotation.Bean(destroyMethod = "shutdownNow")
    public java.util.concurrent.ScheduledExecutorService masterOscillatorScheduler(
            com.groma.base.engine.time.GromaTimeSystemService timeSystemService,
            @Value("${groma.pipeline.pulse-interval-ms:10}") long pulseIntervalMs) {
        java.util.concurrent.ScheduledExecutorService scheduler =
                java.util.concurrent.Executors.newSingleThreadScheduledExecutor(r -> {
                    Thread t = new Thread(r, "groma-master-oscillator");
                    t.setDaemon(true);
                    t.setPriority(Thread.MAX_PRIORITY);
                    return t;
                });
        scheduler.scheduleAtFixedRate(
                () -> timeSystemService.pulseAllDomains(System.nanoTime()),
                pulseIntervalMs, pulseIntervalMs, java.util.concurrent.TimeUnit.MILLISECONDS);
        return scheduler;
    }

    /** 按 modelCode 热删除管理器（1202-4 收割）：热卸载/缓存驱逐/磁盘回收站/POM 反注册 */
    @Bean
    public ModelLifecycleHotUnloadManager modelLifecycleHotUnloadManager(
            VersionPinnedHotSwapManager hotSwap,
            @Value("${groma.pipeline.bytecode-cache-dir:}") String cacheDir,
            @Value("${groma.pipeline.workspace-root:groma-workspace}") String workspaceRoot) {
        AtomicBytecodeCache cache = cacheDir == null || cacheDir.isBlank()
                ? null
                : new AtomicBytecodeCache(Path.of(cacheDir), "ecj", "base");
        return new ModelLifecycleHotUnloadManager(hotSwap, cache, Path.of(workspaceRoot));
    }

    @Bean
    public WorkspaceSyncService workspaceSyncService() {
        return new WorkspaceSyncService();
    }

    @Bean
    public JavacParityVerifier javacParityVerifier() {
        return new JavacParityVerifier();
    }

    // 会话管理器 bean 已迁入 groma-runtime RuntimeConfiguration（1030-4 收割，双宿主共用同一装配）

    /** Swagger 分组：模型构建 / 会话 REST 与 MCP 端点各自成组（设计书 2-E 第 5 项） */
    @Bean
    public org.springdoc.core.models.GroupedOpenApi studioApiGroup() {
        return org.springdoc.core.models.GroupedOpenApi.builder()
                .group("groma-studio")
                .pathsToMatch("/api/v1/**")
                .build();
    }

    @Bean
    public org.springdoc.core.models.GroupedOpenApi mcpApiGroup() {
        return org.springdoc.core.models.GroupedOpenApi.builder()
                .group("groma-mcp")
                .pathsToMatch("/mcp/**")
                .build();
    }
}
