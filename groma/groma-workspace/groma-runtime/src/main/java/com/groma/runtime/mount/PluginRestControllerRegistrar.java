package com.groma.runtime.mount;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.runtime.GromaSessionManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.core.type.filter.AnnotationTypeFilter;
import org.springdoc.webmvc.core.providers.SpringWebMvcProvider;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Stream;

public final class PluginRestControllerRegistrar {

    private static final Logger log = LoggerFactory.getLogger(PluginRestControllerRegistrar.class);

    private final ApplicationContext applicationContext;
    private final GromaSessionManager sessionManager;
    private final RequestMappingHandlerMapping handlerMapping;
    private final Map<String, List<Registration>> registrations = new LinkedHashMap<>();

    public PluginRestControllerRegistrar(ApplicationContext applicationContext, GromaSessionManager sessionManager,
                                         RequestMappingHandlerMapping handlerMapping) {
        this.applicationContext = applicationContext;
        this.sessionManager = sessionManager;
        this.handlerMapping = handlerMapping;
    }

    public synchronized void register(String modelCode, ClassLoader classLoader, GromaModuleRuntime runtime) {
        unregister(modelCode);
        List<Registration> added = new ArrayList<>();
        try {
            for (Class<?> controllerType : findControllers(classLoader)) {
                Object controller = instantiate(controllerType, runtime);
                // SpringDoc 2.8 uses HandlerMethod.getBean().toString() to match controller mappings.
                String beanName = controller.toString();
                DefaultListableBeanFactory beanFactory = beanFactory();
                RootBeanDefinition definition = new RootBeanDefinition();
                definition.setBeanClass(controller.getClass());
                definition.setInstanceSupplier(() -> controller);
                beanFactory.registerBeanDefinition(beanName, definition);
                List<RequestMappingInfo> mappings = new ArrayList<>();
                try {
                    MappingRegistrar registrar = new MappingRegistrar(applicationContext, handlerMapping);
                    mappings.addAll(registrar.register(controller));
                    added.add(new Registration(beanName, controller, mappings));
                } catch (RuntimeException ex) {
                    mappings.forEach(handlerMapping::unregisterMapping);
                    if (beanFactory.containsBeanDefinition(beanName)) {
                        beanFactory.destroySingleton(beanName);
                        beanFactory.removeBeanDefinition(beanName);
                    }
                    throw ex;
                }
            }
            registrations.put(modelCode, new ArrayList<>(added));
            invalidateOpenApiHandlerCache();
            log.info("[PluginWeb] 模型 {} 注册 REST 控制器数量={}", modelCode, added.size());
        } catch (RuntimeException ex) {
            added.forEach(this::removeRegistration);
            invalidateOpenApiHandlerCache();
            throw ex;
        }
    }

    public synchronized void unregister(String modelCode) {
        List<Registration> removed = registrations.remove(modelCode);
        if (removed != null) {
            removed.forEach(this::removeRegistration);
            invalidateOpenApiHandlerCache();
            log.info("[PluginWeb] 模型 {} 已注销 REST 控制器数量={}", modelCode, removed.size());
        }
    }

    private void removeRegistration(Registration registration) {
        DefaultListableBeanFactory beanFactory = beanFactory();
        registration.mappings().forEach(handlerMapping::unregisterMapping);
        if (beanFactory.containsBeanDefinition(registration.beanName())) {
            beanFactory.destroySingleton(registration.beanName());
            beanFactory.removeBeanDefinition(registration.beanName());
        }
    }

    private DefaultListableBeanFactory beanFactory() {
        return (DefaultListableBeanFactory) applicationContext.getAutowireCapableBeanFactory();
    }

    private void invalidateOpenApiHandlerCache() {
        SpringWebMvcProvider provider = applicationContext.getBeanProvider(SpringWebMvcProvider.class)
                .getIfAvailable();
        if (provider == null) {
            return;
        }
        // SpringDoc 2.8 没有公开的刷新 API；插件热挂载必须失效其首次文档构建时的 HandlerMethod 快照。
        java.lang.reflect.Field cache = ReflectionUtils.findField(SpringWebMvcProvider.class, "handlerMethods");
        if (cache != null) {
            ReflectionUtils.makeAccessible(cache);
            ReflectionUtils.setField(cache, provider, null);
            log.debug("[PluginWeb] SpringDoc HandlerMethod 缓存已失效，当前映射数={}",
                    provider.getHandlerMethods().size());
        }
    }

    private Object instantiate(Class<?> controllerType, GromaModuleRuntime runtime) {
        Constructor<?> constructor = controllerType.getDeclaredConstructors()[0];
        Object[] arguments = new Object[constructor.getParameterCount()];
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        for (int i = 0; i < parameterTypes.length; i++) {
            Class<?> parameterType = parameterTypes[i];
            if (parameterType.isInstance(runtime)) {
                arguments[i] = runtime;
            } else if (parameterType.isInstance(sessionManager)) {
                arguments[i] = sessionManager;
            } else {
                arguments[i] = applicationContext.getBean(parameterType);
            }
        }
        try {
            return constructor.newInstance(arguments);
        } catch (ReflectiveOperationException ex) {
            throw new IllegalStateException("无法实例化模型 REST 控制器: " + controllerType.getName(), ex);
        }
    }

    private static List<Class<?>> findControllers(ClassLoader classLoader) {
        ClassPathScanningCandidateComponentProvider scanner = new ClassPathScanningCandidateComponentProvider(false);
        scanner.addIncludeFilter(new AnnotationTypeFilter(RestController.class));
        ResourcePatternResolver resources = new PathMatchingResourcePatternResolver(classLoader) {
            @Override
            public Resource[] getResources(String locationPattern) throws IOException {
                if ("classpath*:com/groma/models/**/*.class".equals(locationPattern)
                        && classLoader instanceof URLClassLoader urlClassLoader) {
                    List<Resource> pluginResources = new ArrayList<>();
                    for (URL url : urlClassLoader.getURLs()) {
                        pluginResources.addAll(findPluginResources(url));
                    }
                    return pluginResources.toArray(Resource[]::new);
                }
                return super.getResources(locationPattern);
            }
        };
        scanner.setResourceLoader(resources);
        List<Class<?>> controllers = new ArrayList<>();
        scanner.findCandidateComponents("com.groma.models").forEach(candidate -> {
            try {
                controllers.add(Class.forName(candidate.getBeanClassName(), false, classLoader));
            } catch (ClassNotFoundException ex) {
                throw new IllegalStateException("无法加载模型 REST 控制器: " + candidate.getBeanClassName(), ex);
            }
        });
        return controllers;
    }

    private static List<Resource> findPluginResources(URL root) throws IOException {
        List<Resource> resources = new ArrayList<>();
        Path rootPath;
        try {
            rootPath = Path.of(root.toURI());
        } catch (Exception ex) {
            throw new IOException("无法解析插件类路径: " + root, ex);
        }
        if (Files.isRegularFile(rootPath) && rootPath.toString().endsWith(".jar")) {
            try (JarFile jar = new JarFile(rootPath.toFile())) {
                Enumeration<JarEntry> entries = jar.entries();
                while (entries.hasMoreElements()) {
                    JarEntry entry = entries.nextElement();
                    if (!entry.isDirectory() && entry.getName().startsWith("com/groma/models/")
                            && entry.getName().endsWith(".class")) {
                        resources.add(new UrlResource("jar:" + root + "!/" + entry.getName()));
                    }
                }
            }
            return resources;
        }
        Path packageRoot = rootPath.resolve("com/groma/models");
        if (!Files.isDirectory(packageRoot)) {
            return resources;
        }
        try (Stream<Path> paths = Files.walk(packageRoot)) {
            for (Path path : paths.filter(Files::isRegularFile)
                    .filter(candidate -> candidate.toString().endsWith(".class")).toList()) {
                resources.add(new UrlResource(path.toUri().toURL()));
            }
        }
        return resources;
    }

    private record Registration(String beanName, Object controller, List<RequestMappingInfo> mappings) {
    }

    private static final class MappingRegistrar extends RequestMappingHandlerMapping {

        private final RequestMappingHandlerMapping target;
        private final ApplicationContext applicationContext;

        private MappingRegistrar(ApplicationContext applicationContext, RequestMappingHandlerMapping target) {
            this.applicationContext = applicationContext;
            this.target = target;
        }

        private List<RequestMappingInfo> register(Object controller) {
            setApplicationContext(applicationContext);
            List<RequestMappingInfo> mappings = new ArrayList<>();
            ReflectionUtils.doWithMethods(controller.getClass(), method -> {
                RequestMappingInfo mapping = getMappingForMethod(method, controller.getClass());
                if (mapping != null) {
                    target.registerMapping(mapping, controller, method);
                    mappings.add(mapping);
                }
            });
            return mappings;
        }
    }
}
