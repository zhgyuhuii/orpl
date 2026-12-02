package com.groma.bootstrap.pipeline;

import com.groma.base.common.Result;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

/**
 * 模型构建 REST（阶段 2-C3）：上传语料目录或两个语料文件路径，触发六步流水线并立即热挂载；
 * 支持按 modelCode 热删除模块（1202-4 收割：热卸载/缓存驱逐/磁盘回收站/POM 反注册）。
 */
@RestController
@RequestMapping("/api/v1/studio/models")
public class StudioBuildController {

    private final ModelPipelineService pipeline;
    private final ModelLifecycleHotUnloadManager hotUnload;

    public StudioBuildController(ModelPipelineService pipeline, ModelLifecycleHotUnloadManager hotUnload) {
        this.pipeline = pipeline;
        this.hotUnload = hotUnload;
    }

    /** 构建请求体：语料目录（含 data-a.json/data-b.json）或两个文件路径 */
    public record BuildRequest(String corpusDir, String dataA, String dataB) {}

    /** 构建并热挂载一个模型 */
    @PostMapping("/build")
    public Result<ModelPipelineService.BuildReport> build(@RequestBody BuildRequest request) {
        Path dataA;
        Path dataB;
        if (request.corpusDir() != null && !request.corpusDir().isBlank()) {
            Path dir = Path.of(request.corpusDir());
            dataA = dir.resolve("data-a.json");
            dataB = dir.resolve("data-b.json");
        } else if (notBlank(request.dataA()) && notBlank(request.dataB())) {
            dataA = Path.of(request.dataA());
            dataB = Path.of(request.dataB());
        } else {
            return Result.fail("MODEL_BUILD_BAD_REQUEST", "需提供 corpusDir 或 dataA+dataB", null);
        }
        if (!Files.isRegularFile(dataA) || !Files.isRegularFile(dataB)) {
            return Result.fail("MODEL_BUILD_CORPUS_NOT_FOUND", "语料文件不存在 " + dataA + " / " + dataB, null);
        }
        pipeline.assertReadableCorpus(dataA, dataB);
        ModelPipelineService.BuildReport report = pipeline.buildFromCorpus(dataA, dataB);
        // P05 可观测性收口（1202-6 收割）：编译/校验问题非空时不得返回 success——
        // 否则调用方误认为构建成功（1202-6 取证 response_1796198461119.json 实证 46 条错误仍 OK）
        if (!report.problems().isEmpty()) {
            hotUnload.markBuilt(report.modelCode());
            return Result.fail("MODEL_BUILD_HAS_PROBLEMS",
                    "构建完成但存在 " + report.problems().size() + " 条问题（modelCode=" + report.modelCode()
                            + "，problems 见构建报告日志）", null);
        }
        // 构建成功即合法复活：清除删除墓碑（同名重建 epoch 延续单调，防旧构建回插）
        hotUnload.markBuilt(report.modelCode());
        return Result.ok(report);
    }

    /** 当前可见模型（合包 + 本宿主热挂载） */
    @GetMapping
    public Result<Map<String, Object>> models() {
        return Result.ok(Map.of("models", pipeline.mountedModels()));
    }

    /**
     * 按 modelCode 热删除模型（1202-4 收割）：热卸载挂载槽、驱逐字节码缓存、
     * 磁盘工程原子移入 .groma-trash 回收站并异步擦除、聚合 POM 反注册；旁路模型零感知。
     */
    @DeleteMapping("/{modelCode}")
    public Result<ModelLifecycleHotUnloadManager.DeleteModelReport> deleteModel(
            @PathVariable("modelCode") String modelCode) {
        try {
            return Result.ok(hotUnload.deleteModel(modelCode));
        } catch (IOException ex) {
            return Result.fail("MODEL_DELETE_IO_ERROR", "删除失败: " + ex.getMessage(), null);
        }
    }

    private static boolean notBlank(String value) {
        return value != null && !value.isBlank();
    }
}
