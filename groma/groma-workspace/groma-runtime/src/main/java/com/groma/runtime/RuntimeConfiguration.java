package com.groma.runtime;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaWorldContext;
import com.groma.base.engine.TickEventLoopGroup;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.base.engine.runtime.RuntimeMountSource;
import com.groma.base.mcp.registry.ModelToolRegistrar;
import com.groma.runtime.mount.JarModelMounter;
import com.groma.runtime.mount.PluginRestControllerRegistrar;
import com.groma.runtime.registry.GromaModelRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;

/**
 * 纯运行宿主装配（收割 1030-4）：
 * 装配自 groma-bootstrap PipelineConfiguration 迁入的 {@link GromaSessionManager}、
 * {@link JarModelMounter} 与 {@link GromaModelRegistry}，并在启动时自动将主 ClassLoader 内置的
 * GromaModuleRuntime（Spring Bean + SPI 双发现）注册进注册中心（IDEA 源码直跑与 bundle-models
 * 合包两种形态同一套代码路径）；同时联动 ModelToolRegistrar 刷新 MCP 动态工具清单。
 */
@Configuration
public class RuntimeConfiguration {

    private static final Logger log = LoggerFactory.getLogger(RuntimeConfiguration.class);

    /**
     * 会话管理器（自 PipelineConfiguration 迁入）：event-loop-threads &gt; 0 时创建单写者事件循环组
     * 进入实时模式（会话按一致性哈希固定绑定，事件循环组随会话管理器 close 一并关闭）；默认 0 保持
     * 手动 Tick 模式（调用线程逐步推进，结果确定）。
     */
    @Bean(destroyMethod = "close")
    public GromaSessionManager gromaSessionManager(
            @Value("${groma.engine.event-loop-threads:0}") int eventLoopThreads,
            @Value("${groma.engine.max-concurrent-sessions:200}") int maxConcurrentSessions) {
        TickEventLoopGroup loopGroup = eventLoopThreads > 0
                ? new TickEventLoopGroup(eventLoopThreads)
                : null;
        return new GromaSessionManager(loopGroup, maxConcurrentSessions);
    }

    @Bean
    public JarModelMounter jarModelMounter(RuntimeProperties properties) {
        return new JarModelMounter(properties);
    }

    @Bean
    public PluginRestControllerRegistrar pluginRestControllerRegistrar(
            ApplicationContext applicationContext,
            GromaSessionManager sessions,
            @Qualifier("requestMappingHandlerMapping") RequestMappingHandlerMapping handlerMapping) {
        return new PluginRestControllerRegistrar(applicationContext, sessions, handlerMapping);
    }

    @Bean
    public GromaModelRegistry gromaModelRegistry(
            GromaSessionManager sessions,
            List<RuntimeMountSource> mountSources,
            JarModelMounter jarModelMounter,
            PluginRestControllerRegistrar webRegistrar,
            ObjectProvider<GromaModuleRuntime> runtimeBeansProvider,
            ObjectProvider<ModelToolRegistrar> mcpToolRegistrarProvider,
            ObjectProvider<GromaWorldContext.ExternalScriptIoExecutor> scriptIoExecutorProvider) {
        GromaModelRegistry registry = new GromaModelRegistry(
                sessions, mountSources, mcpToolRegistrarProvider, scriptIoExecutorProvider);
        // 1. 自动采集主 ClassLoader 下的模型（适配 IDEA 源码直跑与 bundle-models 单包合编模式）：
        //    Spring Bean 与 SPI 双发现，按 modelCode 去重
        Map<String, GromaModuleRuntime> discoveredBuiltins = new LinkedHashMap<>();
        runtimeBeansProvider.orderedStream().forEach(rt -> discoveredBuiltins.put(rt.modelCode(), rt));
        ClassLoader appCl = Thread.currentThread().getContextClassLoader();
        // SPI 迭代逐条容错：坏模型 JAR（注册文件在、实现类缺）只降级告警，不得炸宿主启动
        java.util.Iterator<GromaModuleRuntime> spiIt = ServiceLoader.load(GromaModuleRuntime.class, appCl).iterator();
        while (true) {
            GromaModuleRuntime spiRt;
            try {
                if (!spiIt.hasNext()) {
                    break;
                }
                spiRt = spiIt.next();
            } catch (java.util.ServiceConfigurationError brokenSpi) {
                log.warn("[RuntimeConfiguration] 跳过损坏的模型 SPI 注册（注册文件存在但实现类缺失/不可加载）：{}",
                        brokenSpi.getMessage());
                continue;
            }
            discoveredBuiltins.putIfAbsent(spiRt.modelCode(), spiRt);
        }
        for (GromaModuleRuntime rt : discoveredBuiltins.values()) {
            String location = codeSourceLocation(rt);
            registry.registerClasspathModel(rt, location);
        }
        // 2. 绑定 JarModelMounter 与 Registry / MCP 工具注册器的生命周期回调
        //    （ModelToolRegistrar 经 Registry 内的 ObjectProvider 惰性解析：registrar → GromaMcpEnginePort → Registry 存在环，
        //     此处不得提前 getIfAvailable，否则启动期成环）
        jarModelMounter.bindRegistry(
                new JarModelMounter.GromaModelRegistryHolder() {
                    @Override
                    public void registerJarMounted(String modelCode, GromaModuleRuntime runtime, String jarPath) {
                        registry.registerJarMounted(modelCode, runtime, jarPath);
                    }

                    @Override
                    public boolean unmountJar(String modelCode) {
                        return registry.unmountJar(modelCode);
                    }
                },
                (modelCode, pluginCl) -> {
                    registry.onModelMounted(modelCode);
                    registry.peekRuntime(modelCode).ifPresent(
                            runtime -> webRegistrar.register(modelCode, pluginCl, runtime));
                },
                modelCode -> {
                    webRegistrar.unregister(modelCode);
                    log.debug("[RuntimeConfiguration] 模型 JAR [{}] 已卸载", modelCode);
                });
        return registry;
    }

    private static String codeSourceLocation(GromaModuleRuntime rt) {
        try {
            java.security.ProtectionDomain domain = rt.getClass().getProtectionDomain();
            if (domain != null && domain.getCodeSource() != null && domain.getCodeSource().getLocation() != null) {
                return domain.getCodeSource().getLocation().toString();
            }
        } catch (RuntimeException ignored) {
            // 某些类加载器实现不提供 CodeSource：回退通用标识
        }
        return "classpath";
    }
}
