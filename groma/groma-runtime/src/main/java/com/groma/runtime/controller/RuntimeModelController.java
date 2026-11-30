package com.groma.runtime.controller;

import com.groma.base.common.Result;
import com.groma.runtime.mount.JarModelMounter;
import com.groma.runtime.mount.JarModelMounter.MountResult;
import com.groma.runtime.mount.JarModelMounter.UnmountResult;
import com.groma.runtime.registry.GromaModelRegistry;
import com.groma.runtime.registry.GromaModelRegistry.RegisteredModelDescriptor;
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
@RestController
@RequestMapping("/api/v1/runtime")
public class RuntimeModelController {

    private final GromaModelRegistry modelRegistry;
    private final JarModelMounter jarModelMounter;

    public RuntimeModelController(GromaModelRegistry modelRegistry, JarModelMounter jarModelMounter) {
        this.modelRegistry = modelRegistry;
        this.jarModelMounter = jarModelMounter;
    }

    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        List<RegisteredModelDescriptor> models = modelRegistry.listModels();
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("status", "UP");
        payload.put("pluginsDir", jarModelMounter.resolvePluginsDirectory().toString());
        payload.put("modelCount", models.size());
        return Result.ok(payload);
    }

    @GetMapping("/models")
    public Result<List<RegisteredModelDescriptor>> listModels() {
        return Result.ok(modelRegistry.listModels());
    }

    @PostMapping("/plugins/scan")
    public Result<List<MountResult>> scanPlugins() {
        return Result.ok(jarModelMounter.scanPluginsDirectory());
    }

    @PostMapping("/plugins/load")
    public Result<List<MountResult>> loadPlugin(@RequestParam("jar") String jarFileName) throws IOException {
        Path pluginsRoot = jarModelMounter.resolvePluginsDirectory();
        Path targetJar = pluginsRoot.resolve(jarFileName).normalize();
        if (!targetJar.startsWith(pluginsRoot)) {
            throw new IllegalArgumentException("非法插件文件名（禁止路径穿越）: " + jarFileName);
        }
        return Result.ok(jarModelMounter.mountJarFile(targetJar));
    }

    @DeleteMapping("/plugins/{modelCode}")
    public Result<UnmountResult> unloadPlugin(@PathVariable("modelCode") String modelCode) {
        return Result.ok(jarModelMounter.unloadModel(modelCode));
    }
}
