package com.groma.models.pluginwebtest;

import com.groma.base.engine.GromaModuleRuntime;
import com.groma.runtime.GromaRuntimeApplication;
import com.groma.runtime.mount.PluginRestControllerRegistrar;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.springdoc.webmvc.core.providers.SpringWebMvcProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.lang.reflect.Proxy;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(
        classes = GromaRuntimeApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "springdoc.cache.disabled=true")
class PluginRestControllerOpenApiIntegrationTest {

    private static final Path PLUGINS_DIRECTORY = createPluginsDirectory();

    @Autowired
    private PluginRestControllerRegistrar registrar;
    @Autowired
    @Qualifier("requestMappingHandlerMapping")
    private RequestMappingHandlerMapping handlerMapping;
    @Autowired
    private SpringWebMvcProvider springWebMvcProvider;
    @LocalServerPort
    private int port;
    @Autowired
    private ObjectMapper mapper;

    @DynamicPropertySource
    static void pluginProperties(DynamicPropertyRegistry registry) {
        registry.add("groma.runtime.plugins-dir", PLUGINS_DIRECTORY::toString);
    }

    @AfterAll
    static void removePluginsDirectory() throws IOException {
        Files.deleteIfExists(PLUGINS_DIRECTORY);
    }

    @Test
    void dynamicallyRegisteredControllerAppearsAndDisappearsInOpenApi() throws Exception {
        GromaModuleRuntime runtime = (GromaModuleRuntime) Proxy.newProxyInstance(
                GromaModuleRuntime.class.getClassLoader(),
                new Class<?>[]{GromaModuleRuntime.class},
                (proxy, method, args) -> "modelCode".equals(method.getName()) ? "demo" : null);
        URL testClasses = getClass().getProtectionDomain().getCodeSource().getLocation();
        try (URLClassLoader pluginClassLoader = new URLClassLoader(
                new URL[]{testClasses}, getClass().getClassLoader())) {
            registrar.register("demo", pluginClassLoader, runtime);
            try {
                HandlerMethod demoHandler = handlerMapping.getHandlerMethods().entrySet().stream()
                        .filter(entry -> entry.getValue().getBeanType()
                                .equals(PluginRestControllerRegistrarTest.DemoController.class))
                        .map(Map.Entry::getValue)
                        .findFirst()
                        .orElseThrow();
                assertTrue(springWebMvcProvider.getHandlerMethods().containsValue(demoHandler));
                assertTrue(generatedModelOpenApi().path("paths").has("/api/v1/models/demo/ping"));
            } finally {
                registrar.unregister("demo");
            }
            assertFalse(handlerMapping.getHandlerMethods().values().stream()
                    .anyMatch(handler -> handler.getBeanType()
                            .equals(PluginRestControllerRegistrarTest.DemoController.class)));
            assertFalse(generatedModelOpenApi().path("paths").has("/api/v1/models/demo/ping"));
        }
    }

    private JsonNode generatedModelOpenApi() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:" + port + "/v3/api-docs/03-generated-models"))
                .GET().build();
        HttpResponse<String> response = HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());
        assertEquals(200, response.statusCode());
        return mapper.readTree(response.body());
    }

    private static Path createPluginsDirectory() {
        try {
            return Files.createTempDirectory("groma-plugin-web-test");
        } catch (IOException ex) {
            throw new IllegalStateException(ex);
        }
    }
}
