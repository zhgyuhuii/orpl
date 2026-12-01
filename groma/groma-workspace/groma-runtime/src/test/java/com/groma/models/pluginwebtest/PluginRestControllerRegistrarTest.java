package com.groma.models.pluginwebtest;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.runtime.GromaSessionManager;
import com.groma.runtime.mount.PluginRestControllerRegistrar;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.lang.reflect.Proxy;
import java.net.URL;
import java.net.URLClassLoader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PluginRestControllerRegistrarTest {

    @Test
    void registersAndUnregistersGeneratedControllerMappings() throws Exception {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
            context.registerBean(RequestMappingHandlerMapping.class);
            context.refresh();
            GromaSessionManager sessions = new GromaSessionManager(null, 4);
            try {
                RequestMappingHandlerMapping mapping = context.getBean(RequestMappingHandlerMapping.class);
                PluginRestControllerRegistrar registrar =
                        new PluginRestControllerRegistrar(context, sessions, mapping);
                GromaModuleRuntime runtime = (GromaModuleRuntime) Proxy.newProxyInstance(
                        GromaModuleRuntime.class.getClassLoader(),
                        new Class<?>[]{GromaModuleRuntime.class},
                        (proxy, method, args) -> "modelCode".equals(method.getName()) ? "demo" : null);

                URL testClasses = getClass().getProtectionDomain().getCodeSource().getLocation();
                try (URLClassLoader pluginClassLoader = new URLClassLoader(
                        new URL[]{testClasses}, getClass().getClassLoader())) {
                    registrar.register("demo", pluginClassLoader, runtime);

                    assertEquals(1, mapping.getHandlerMethods().size());
                    assertNotNull(mapping.getHandlerMethods().keySet().iterator().next());
                    registrar.unregister("demo");
                    assertEquals(0, mapping.getHandlerMethods().size());
                }
            } finally {
                sessions.close();
            }
        }
    }

    @RestController
    public static class DemoController {

        public DemoController(GromaModuleRuntime runtime, GromaSessionManager sessions) {
        }

        @GetMapping("/api/v1/models/demo/ping")
        String ping() {
            return "pong";
        }
    }
}
