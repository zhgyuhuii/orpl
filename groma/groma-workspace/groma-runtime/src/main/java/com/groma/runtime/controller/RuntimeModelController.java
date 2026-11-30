package com.groma.runtime.controller;

import com.groma.base.common.Result;
import com.groma.runtime.mount.JarModelMounter;
import com.groma.runtime.mount.JarModelMounter.MountResult;
import com.groma.runtime.mount.JarModelMounter.UnmountResult;
import com.groma.runtime.registry.GromaModelRegistry;
import com.groma.runtime.registry.GromaModelRegistry.RegisteredModelDescriptor;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.DeleteMapping;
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

    public RuntimeModelController(GromaModelRegistry modelRegistry, JarModelMounter jarModelMounter) {
        this.modelRegistry = modelRegistry;
        this.jarModelMounter = jarModelMounter;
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

    @Operation(summary = "查询已注册模型", description = "返回版本、挂载方式、位置、活跃租约和退役状态")
    @GetMapping("/models")
    public Result<List<RegisteredModelDescriptor>> listModels() {
        return Result.ok(modelRegistry.listModels());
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
}
