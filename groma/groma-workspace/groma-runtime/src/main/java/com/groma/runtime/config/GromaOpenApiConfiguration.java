package com.groma.runtime.config;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.annotation.SemanticTag;
import com.groma.base.common.annotation.SemanticTags;
import com.groma.runtime.registry.GromaModelRegistry;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.tags.Tag;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springdoc.core.customizers.PropertyCustomizer;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Configuration
public class GromaOpenApiConfiguration {

    private static final String MANIFEST_PATH = "META-INF/groma/mcp/manifest.json";

    @Bean
    public OpenAPI gromaBaseOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Groma 多模型推演运行底座 API")
                .version("1.0.0")
                .description("运行底座、推演会话与生成模型场景接口。")
                .contact(new Contact().name("Groma")));
    }

    @Bean
    public GroupedOpenApi allApisGroup(OpenApiCustomizer dynamicMountedModelsCustomizer) {
        return GroupedOpenApi.builder()
                .group("00-all-apis")
                .displayName("00 - 全部接口总览")
                .pathsToMatch("/api/**")
                .addOpenApiCustomizer(dynamicMountedModelsCustomizer)
                .build();
    }

    @Bean
    public GroupedOpenApi runtimeAdminGroup() {
        return GroupedOpenApi.builder()
                .group("01-runtime-admin")
                .displayName("01 - 运行底座与插件管理")
                .pathsToMatch("/api/v1/runtime/**")
                .build();
    }

    @Bean
    public GroupedOpenApi simulationSessionGroup(OpenApiCustomizer dynamicMountedModelsCustomizer) {
        return GroupedOpenApi.builder()
                .group("02-simulation-sessions")
                .displayName("02 - 推演会话")
                .pathsToMatch("/api/v1/studio/sessions/**", "/api/v1/sessions/**")
                .addOpenApiCustomizer(dynamicMountedModelsCustomizer)
                .build();
    }

    @Bean
    public GroupedOpenApi generatedModelControllersGroup(OpenApiCustomizer dynamicMountedModelsCustomizer) {
        return GroupedOpenApi.builder()
                .group("03-generated-models")
                .displayName("03 - 生成模型业务接口")
                .pathsToMatch("/api/v1/models/**", "/api/v1/scenes/**")
                .packagesToScan("com.groma.models")
                .addOpenApiCustomizer(dynamicMountedModelsCustomizer)
                .build();
    }

    @Bean
    public PropertyCustomizer gromaMetaPropertyCustomizer() {
        return (schema, annotatedType) -> {
            Annotation[] annotations = annotatedType.getCtxAnnotations();
            if (annotations == null) {
                return schema;
            }
            for (Annotation annotation : annotations) {
                if (annotation instanceof GromaMeta meta) {
                    applyMeta(schema, meta);
                } else if (annotation instanceof SemanticTags tags) {
                    applySemanticTags(schema, tags.value());
                } else if (annotation instanceof SemanticTag tag) {
                    applySemanticTags(schema, new SemanticTag[]{tag});
                }
            }
            return schema;
        };
    }

    private void applyMeta(Schema<?> schema, GromaMeta meta) {
        if (!meta.zhName().isBlank()) {
            schema.setTitle(meta.zhName());
            appendDescription(schema, meta.zhName());
        }
        if (!meta.essence().isBlank()) {
            appendDescription(schema, meta.essence());
        }
        if (!meta.unit().isBlank()) {
            appendDescription(schema, "单位：" + meta.unit());
        }
        addExtensionIfPresent(schema, "x-groma-id", meta.id());
        addExtensionIfPresent(schema, "x-groma-kind", meta.kind());
        addExtensionIfPresent(schema, "x-groma-unit", meta.unit());
        addExtensionIfPresent(schema, "x-groma-init-state", meta.initState());
        addExtensionIfPresent(schema, "x-groma-relations", meta.relations());
        if (!meta.min().isBlank()) {
            schema.setMinimum(new BigDecimal(meta.min()));
        }
        if (!meta.max().isBlank()) {
            schema.setMaximum(new BigDecimal(meta.max()));
        }
    }

    private void applySemanticTags(Schema<?> schema, SemanticTag[] tags) {
        List<Map<String, Object>> values = new ArrayList<>();
        for (SemanticTag tag : tags) {
            Map<String, Object> value = new LinkedHashMap<>();
            value.put("relationId", tag.relationId());
            value.put("targetType", tag.targetType());
            value.put("forwardLabel", tag.forwardLabel());
            value.put("reverseLabel", tag.reverseLabel());
            value.put("bidirectional", tag.bidirectional());
            values.add(value);
        }
        if (!values.isEmpty()) {
            schema.addExtension("x-groma-semantic-tags", values);
        }
    }

    private void appendDescription(Schema<?> schema, String text) {
        String current = schema.getDescription();
        schema.setDescription(current == null || current.isBlank() ? text : current + "；" + text);
    }

    private void addExtensionIfPresent(Schema<?> schema, String name, String value) {
        if (value != null && !value.isBlank()) {
            schema.addExtension(name, value);
        }
    }

    @Bean
    public OpenApiCustomizer dynamicMountedModelsCustomizer(GromaModelRegistry modelRegistry, ObjectMapper mapper) {
        return openApi -> {
            List<Map<String, Object>> mountedModels = new ArrayList<>();
            Map<String, GromaModelRegistry.MountedModel> runtimes = new LinkedHashMap<>();
            for (GromaModelRegistry.MountedModel mounted : modelRegistry.listMounted()) {
                runtimes.put(mounted.runtime().modelCode(), mounted);
            }
            for (GromaModelRegistry.RegisteredModelDescriptor descriptor : modelRegistry.listModels()) {
                Map<String, Object> metadata = new LinkedHashMap<>();
                metadata.put("modelCode", descriptor.modelCode());
                metadata.put("version", descriptor.version());
                metadata.put("kind", descriptor.kind());
                metadata.put("activeLeases", descriptor.activeLeases());
                metadata.put("location", descriptor.location());

                GromaModelRegistry.MountedModel mounted = runtimes.get(descriptor.modelCode());
                ClassLoader classLoader = mounted == null
                        ? GromaOpenApiConfiguration.class.getClassLoader()
                        : mounted.runtime().getClass().getClassLoader();
                JsonNode manifest = readManifest(classLoader, mapper);
                metadata.put("modelLabel", manifest == null
                        ? descriptor.modelCode() : manifest.path("modelLabel").asText(descriptor.modelCode()));
                metadata.put("processCount", manifest == null ? 0 : manifest.path("processes").size());
                metadata.put("sceneCount", mounted == null ? 0 : mounted.runtime().scenes().size());
                mountedModels.add(metadata);

                String tagName = "模型 " + descriptor.modelCode() + " (" + descriptor.version() + ")";
                String description = "加载方式：" + descriptor.kind() + "；活跃租约：" + descriptor.activeLeases();
                openApi.addTagsItem(new Tag().name(tagName).description(description));
            }
            if (!mountedModels.isEmpty()) {
                openApi.addExtension("x-groma-mounted-models", mountedModels);
            }
        };
    }

    private JsonNode readManifest(ClassLoader classLoader, ObjectMapper mapper) {
        try (InputStream input = classLoader.getResourceAsStream(MANIFEST_PATH)) {
            return input == null ? null : mapper.readTree(input);
        } catch (Exception ex) {
            return null;
        }
    }
}
