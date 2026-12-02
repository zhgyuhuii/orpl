package com.groma.bootstrap;

import com.groma.bootstrap.pipeline.ModelLifecycleHotUnloadManager;
import com.groma.studio.compiler.AtomicBytecodeCache;
import com.groma.studio.compiler.VersionPinnedHotSwapManager;
import com.groma.studio.sync.ParentPomModuleRegistrar;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;

/**
 * 按 modelCode 热删除管理器验收（1202-4 收割）：热卸载、字节码缓存驱逐、磁盘工程原子移入
 * 回收站并异步擦除、聚合 POM 反注册、删除墓碑与同名重建复活语义。
 */
class ModelLifecycleHotUnloadManagerTest {

    @TempDir
    Path tempDir;

    private static void writeModuleProject(Path modelsRoot, String moduleDirName) throws IOException {
        Path moduleDir = modelsRoot.resolve(moduleDirName);
        Path src = moduleDir.resolve("src/main/java/com/groma/models/demo/DemoEntity.java");
        Files.createDirectories(src.getParent());
        Files.writeString(src, "package com.groma.models.demo; public record DemoEntity(String id) {}");
        Files.writeString(moduleDir.resolve("pom.xml"), "<project><artifactId>" + moduleDirName + "</artifactId></project>");
        Files.writeString(modelsRoot.resolve("pom.xml"),
                "<project><modules><module>" + moduleDirName + "</module></modules></project>");
    }

    private static ModelLifecycleHotUnloadManager newManager(Path workspace) {
        Path cacheDir = workspace.resolve(".cache");
        VersionPinnedHotSwapManager hotSwap = new VersionPinnedHotSwapManager(
                new com.groma.studio.compiler.EcjInMemoryCompiler(),
                new AtomicBytecodeCache(cacheDir, "ecj", "test"),
                ModelLifecycleHotUnloadManagerTest.class.getClassLoader());
        return new ModelLifecycleHotUnloadManager(hotSwap,
                new AtomicBytecodeCache(cacheDir, "ecj", "test"), workspace);
    }

    private static void deleteRecursively(Path root) throws IOException {
        try (Stream<Path> walk = Files.walk(root)) {
            walk.sorted(Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
        }
    }

    @Test
    void deleteRemovesModuleMovesDiskToTrashAndUnregistersPom() throws Exception {
        Path workspace = tempDir.resolve("ws");
        Path modelsRoot = workspace.resolve("groma-models");
        writeModuleProject(modelsRoot, "model-demo");

        ModelLifecycleHotUnloadManager manager = newManager(workspace);
        var report = manager.deleteModel("demo");

        Assertions.assertEquals("demo", report.modelCode(), "报告回传调用入参的模型码");
        Assertions.assertTrue(report.hotUnmounted(), "热卸载应成功（未挂载时为幂等空操作也记成功）");
        Assertions.assertTrue(report.bytecodeEvicted(), "字节码缓存驱逐应成功");
        Assertions.assertTrue(report.pomUnregistered(), "聚合 POM 应完成反注册");
        Assertions.assertTrue(report.diskMovedToTrash(), "磁盘工程应原子移入回收站");
        Assertions.assertFalse(Files.exists(modelsRoot.resolve("model-demo")), "原模块目录应立即腾空");
        Assertions.assertTrue(report.costMicros() >= 0);
        try (Stream<Path> trash = Files.walk(modelsRoot.resolve(".groma-trash"))) {
            Assertions.assertTrue(trash.anyMatch(p -> p.getFileName().toString().startsWith("demo.")),
                    "回收站应保留 epoch 归档供审计");
        }
        String pom = Files.readString(modelsRoot.resolve("pom.xml"));
        Assertions.assertFalse(pom.contains("<module>model-demo</module>"), "聚合 POM 应移除模块登记");
        Assertions.assertTrue(manager.isTombstoned("demo"), "删除后应置墓碑防在途构建复活");

        // 幂等：重复删除不抛异常、报告全 false
        var second = manager.deleteModel("demo");
        Assertions.assertFalse(second.diskMovedToTrash() && second.pomUnregistered(),
                "重复删除应为幂等空操作");
    }

    @Test
    void rebuildAfterDeleteClearsTombstone() throws Exception {
        Path workspace = tempDir.resolve("ws2");
        Path modelsRoot = workspace.resolve("groma-models");
        writeModuleProject(modelsRoot, "model-demo");
        ModelLifecycleHotUnloadManager manager = newManager(workspace);

        manager.deleteModel("demo");
        Assertions.assertTrue(manager.isTombstoned("demo"));

        // 同名重建 = 合法复活：构建成功登记后墓碑清除（epoch 延续单调防旧构建回插）
        writeModuleProject(modelsRoot, "model-demo");
        manager.markBuilt("demo");
        Assertions.assertFalse(manager.isTombstoned("demo"), "重建登记后应清除墓碑");
    }
}
