package com.groma.runtime.controller;

import com.groma.base.common.Result;
import com.groma.runtime.mount.JarModelMounter;
import com.groma.runtime.mount.JarModelMounter.MountResult;
import com.groma.runtime.mount.JarModelMounter.UnmountResult;
import com.groma.runtime.registry.GromaModelRegistry;
import com.groma.runtime.registry.ModelTreeService;
import com.groma.runtime.registry.GromaModelRegistry.RegisteredModelDescriptor;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.DeleteMapping;
import java.util.ArrayList;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 运行宿主运维接口（收割 1030-4）：模型清单与健康探测、插件目录扫描 / 单 JAR 挂载 / 安全卸载。
 * 与会话运行面（/api/v1/studio/sessions，见 SessionRestController）互补——本控制器只管挂载生命周期。
 */
@Tag(name = "运行底座与插件管理", description = "模型清单、运行健康探测与插件生命周期管理")
@RestController
@RequestMapping("/api/v1/runtime")
public class RuntimeModelController {

    private final GromaModelRegistry modelRegistry;
    private final JarModelMounter jarModelMounter;

    private final com.groma.runtime.registry.ModelTreeService modelTreeService;

    public RuntimeModelController(GromaModelRegistry modelRegistry, JarModelMounter jarModelMounter, com.groma.runtime.registry.ModelTreeService modelTreeService) {
        this.modelRegistry = modelRegistry;
        this.jarModelMounter = jarModelMounter;
        this.modelTreeService = modelTreeService;
    }

    @Operation(summary = "运行健康探测", description = "返回宿主状态、插件目录与当前模型数量")
    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        List<RegisteredModelDescriptor> models = modelRegistry.listModels();
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("status", "UP");
        payload.put("pluginsDir", jarModelMounter.resolvePluginsDirectory().toString());
        payload.put("modelCount", models.size());
        return Result.ok(payload);
    }

    @Operation(summary = "查询已注册模型", description = "返回模型ID/中文名/版本/挂载方式/租约/退役状态及结构化场景清单")
    @GetMapping("/models")
    public Result<List<Map<String, Object>>> listModelsEnhanced() {
        List<Map<String, Object>> out = new ArrayList<>();
        for (RegisteredModelDescriptor node : modelRegistry.listModels()) {
            out.add(modelTreeService.enhancedModelNode(node));
        }
        return Result.ok(out);
    }

    @Operation(summary = "扫描插件目录", description = "挂载插件目录中的有效模型 JAR，返回各 JAR 的挂载结果")
    @PostMapping("/plugins/scan")
    public Result<List<MountResult>> scanPlugins() {
        return Result.ok(jarModelMounter.scanPluginsDirectory());
    }

    @Operation(summary = "挂载单个模型插件", description = "仅允许挂载插件目录内的 JAR 文件")
    @PostMapping("/plugins/load")
    public Result<List<MountResult>> loadPlugin(
            @Parameter(description = "插件目录内的 JAR 文件名", required = true, example = "model-demo-a1b2c3d4.jar")
            @RequestParam("jar") String jarFileName) throws IOException {
        Path pluginsRoot = jarModelMounter.resolvePluginsDirectory();
        Path targetJar = pluginsRoot.resolve(jarFileName).normalize();
        if (!targetJar.startsWith(pluginsRoot)) {
            throw new IllegalArgumentException("非法插件文件名（禁止路径穿越）: " + jarFileName);
        }
        return Result.ok(jarModelMounter.mountJarFile(targetJar));
    }

    @Operation(summary = "卸载模型插件", description = "安全卸载指定模型；存在活跃会话租约时不强制回收类加载器")
    @DeleteMapping("/plugins/{modelCode}")
    public Result<UnmountResult> unloadPlugin(
            @Parameter(description = "模型编码", required = true, example = "emergency-deduction")
            @PathVariable("modelCode") String modelCode) {
        return Result.ok(jarModelMounter.unloadModel(modelCode));
    }


    /** 模型→场景→接口 全景树（1203-3 定稿规范；支持 modelCode/modelId/sceneCode/includeBase 过滤） */
    @GetMapping("/models/tree")
    @Operation(summary = "模型→场景→接口 全景树（含请求参数与响应结构的递归 JSON Schema）")
    public Result<List<Map<String, Object>>> modelTree(
            @Parameter(description = "按模型编码过滤") @RequestParam(required = false) String modelCode,
            @Parameter(description = "按模型唯一ID过滤") @RequestParam(required = false) String modelId,
            @Parameter(description = "按场景编码过滤") @RequestParam(required = false) String sceneCode,
            @Parameter(description = "是否包含会话基础接口组") @RequestParam(required = false, defaultValue = "true") boolean includeBase) {
        List<Map<String, Object>> out = new ArrayList<>();
        for (GromaModelRegistry.MountedModel mounted : modelRegistry.listMounted()) {
            if (modelCode != null && !modelCode.isBlank() && !modelCode.equals(mounted.runtime().modelCode())) {
                continue;
            }
            if (modelId != null && !modelId.isBlank() && !modelId.equals(mounted.runtime().modelId())) {
                continue;
            }
            Map<String, Object> tree = modelTreeService.modelTree(mounted);
            if (sceneCode != null && !sceneCode.isBlank()) {
                List<Map<String, Object>> filtered = new ArrayList<>();
                for (Object sceneObj : (List<?>) tree.getOrDefault("scenes", List.of())) {
                    Map<?, ?> scene = (Map<?, ?>) sceneObj;
                    if (sceneCode.equals(String.valueOf(scene.get("sceneCode")))) {
                        filtered.add((Map<String, Object>) scene);
                    }
                }
                tree.put("scenes", filtered);
            }
            if (!includeBase) {
                for (Object sceneObj : (List<?>) tree.getOrDefault("scenes", List.of())) {
                    Map<?, ?> scene = (Map<?, ?>) sceneObj;
                    Object interfaces = scene.get("interfaces");
                    if (interfaces instanceof Map<?, ?> im) {
                        ((Map<String, Object>) im).remove("lifecycleBase");
                    }
                }
            }
            out.add(tree);
        }
        return Result.ok(out);
    }
}
