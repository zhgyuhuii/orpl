package com.groma.bootstrap;

import com.groma.bootstrap.pipeline.StudioWorkspaceExportService;
import com.groma.bootstrap.pipeline.StudioWorkspaceExportService.ExportFlavor;
import com.groma.bootstrap.pipeline.StudioWorkspaceExportService.ExportFolderResult;
import com.groma.bootstrap.pipeline.StudioWorkspaceExportService.ExportPlan;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * SOURCE 纯源码工程导出测试（收割 1030-4）：
 * 工程隔离（无 groma-studio / groma-bootstrap 泄漏）、模型 pom 归一化（缺陷四）、
 * exec classifier 剥离与 bundle-models 注入、ZIP 无 fat jar 前置、原地同步保留 target/（缺陷三）、
 * 多模型目录名安全折叠（缺陷五）。
 */
class StudioWorkspaceExportSourceTest {

    @TempDir
    Path tempWorkspace;

    private StudioWorkspaceExportService exportService;

    @BeforeEach
    void setUp() throws IOException {
        exportService = new StudioWorkspaceExportService(locateRepoRoot(), tempWorkspace);
        createDummyModel("model-alpha");
        createDummyModel("model-beta");
        createDummyRuntime();
    }

    @Test
    void materializeSourceProjectIsolatesStudioAndNormalizesPoms() throws IOException {
        ExportPlan plan = exportService.createPlan(List.of("alpha", "beta"), ExportFlavor.SOURCE);
        ExportFolderResult res = exportService.materializeSourceProject(plan, null);
        Path root = Paths.get(res.path());
        // 1. 三大运行模块就位，且无任何 groma-studio / groma-bootstrap 源码泄漏
        assertTrue(Files.isDirectory(root.resolve("groma-base/groma-base-engine")));
        assertTrue(Files.isDirectory(root.resolve("groma-runtime")));
        assertTrue(Files.isDirectory(root.resolve("groma-models/model-alpha")));
        assertTrue(Files.isDirectory(root.resolve("groma-models/model-beta")));
        assertFalse(Files.exists(root.resolve("groma-studio")));
        assertFalse(Files.exists(root.resolve("groma-bootstrap")));
        // 2. 根 POM 版本为 1.0.0，modules 严格为 groma-base, groma-models, groma-runtime
        String rootPom = Files.readString(root.resolve("pom.xml"), StandardCharsets.UTF_8);
        assertTrue(rootPom.contains("<version>1.0.0</version>"));
        assertTrue(rootPom.contains("<module>groma-base</module>"));
        assertTrue(rootPom.contains("<module>groma-models</module>"));
        assertTrue(rootPom.contains("<module>groma-runtime</module>"));
        assertFalse(rootPom.contains("<module>groma-studio</module>"));
        assertFalse(rootPom.contains("<module>groma-bootstrap</module>"));
        assertTrue(rootPom.contains("<swagger-annotations.version>2.2.25</swagger-annotations.version>"));
        String modelsPom = Files.readString(root.resolve("groma-models/pom.xml"), StandardCharsets.UTF_8);
        assertTrue(modelsPom.contains("<artifactId>swagger-annotations-jakarta</artifactId>"));
        assertFalse(modelsPom.contains("<version>2.2.25</version>"), "模型聚合器应继承统一版本管理");
        // 3. 模型父 POM 已收敛至 com.groma:groma-models (../pom.xml)
        String alphaPom = Files.readString(root.resolve("groma-models/model-alpha/pom.xml"), StandardCharsets.UTF_8);
        assertTrue(alphaPom.contains("<artifactId>groma-models</artifactId>"));
        assertTrue(alphaPom.contains("<relativePath>../pom.xml</relativePath>"));
        assertFalse(alphaPom.contains("../../../../pom.xml"));
        // 4. 独立工程 groma-runtime/pom.xml 已移除 exec classifier 并注入所选模型至 bundle-models
        String runtimePom = Files.readString(root.resolve("groma-runtime/pom.xml"), StandardCharsets.UTF_8);
        assertFalse(runtimePom.contains("<classifier>exec</classifier>"));
        assertTrue(runtimePom.contains("<artifactId>model-alpha</artifactId>"));
        assertTrue(runtimePom.contains("<artifactId>model-beta</artifactId>"));
        // 5. 重复物化幂等且清除导出目录内的旧文件
        Path stale = root.resolve("stale.tmp");
        Files.writeString(stale, "x", StandardCharsets.UTF_8);
        exportService.materializeSourceProject(plan, null);
        assertFalse(Files.exists(stale));
    }

    @Test
    void exportZipSourceFlavorRequiresNoFatJar() throws IOException {
        ExportPlan plan = exportService.createPlan(List.of("model-alpha"), ExportFlavor.SOURCE);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        exportService.exportZip(plan, "alpha-standalone", baos);
        Set<String> names = new HashSet<>();
        try (ZipInputStream zis = new ZipInputStream(new ByteArrayInputStream(baos.toByteArray()))) {
            ZipEntry e;
            while ((e = zis.getNextEntry()) != null) {
                names.add(e.getName());
            }
        }
        assertTrue(names.contains("alpha-standalone/pom.xml"));
        assertTrue(names.contains("alpha-standalone/groma-runtime/pom.xml"));
        assertTrue(names.contains("alpha-standalone/groma-models/model-alpha/pom.xml"));
        assertFalse(names.contains("alpha-standalone/groma-models/model-beta/pom.xml"));
        assertTrue(names.stream().noneMatch(n -> n.contains("groma-studio") || n.contains("groma-bootstrap")));
    }

    @Test
    void syncWorkspaceUsesSingleBaseAndPreservesRuntimeArtifacts() throws IOException {
        exportService.syncWorkspaceAsStandaloneProject();
        assertTrue(Files.isRegularFile(tempWorkspace.resolve("pom.xml")));
        assertTrue(Files.isRegularFile(tempWorkspace.resolve("groma-runtime/pom.xml")));
        assertFalse(Files.exists(tempWorkspace.resolve("groma-base")), "工作区不得复制唯一底座源码");
        Path simulatedCompiledClass = tempWorkspace.resolve("groma-runtime/target/classes/Dummy.class");
        Files.createDirectories(simulatedCompiledClass.getParent());
        Files.writeString(simulatedCompiledClass, "compiled-bytecode", StandardCharsets.UTF_8);
        Path userFile = tempWorkspace.resolve("user-notes.txt");
        Files.writeString(userFile, "keep", StandardCharsets.UTF_8);
        exportService.syncWorkspaceAsStandaloneProject();
        assertTrue(Files.isRegularFile(simulatedCompiledClass), "原地同步必须保留 target/ 编译产物");
        assertTrue(Files.isRegularFile(userFile), "原地同步不得清理用户文件");
        assertTrue(Files.isRegularFile(tempWorkspace.resolve("groma-models/model-alpha/pom.xml")));
    }

    @Test
    void buildSafeProjectNameFoldsLongMultiModelListWithinLimit() {
        List<String> manyModels = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            manyModels.add("model-emergency-deduction-flood-station-v" + i + "-bc37b778");
        }
        String safe = exportService.buildSafeProjectName(manyModels, null);
        assertTrue(safe.length() <= 80, "折叠后目录名超长: " + safe);
        assertTrue(safe.contains("-plus-11-models-"));
        assertEquals(safe, exportService.buildSafeProjectName(manyModels, null));
    }

    private void createDummyRuntime() throws IOException {
        Path dir = tempWorkspace.resolve("groma-runtime");
        Files.createDirectories(dir);
        Files.writeString(dir.resolve("pom.xml"), """
                <?xml version="1.0" encoding="UTF-8"?>
                <project xmlns="http://maven.apache.org/POM/4.0.0">
                <modelVersion>4.0.0</modelVersion>
                <parent>
                <groupId>com.groma</groupId>
                <artifactId>groma-workspace</artifactId>
                <version>1.0.0</version>
                <relativePath>../pom.xml</relativePath>
                </parent>
                <artifactId>groma-runtime</artifactId>
                <build><plugins><plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
                <configuration><classifier>exec</classifier></configuration>
                </plugin></plugins></build>
                </project>
                """, StandardCharsets.UTF_8);
    }

    private void createDummyModel(String modelDirName) throws IOException {
        Path dir = tempWorkspace.resolve("groma-models").resolve(modelDirName);
        Files.createDirectories(dir.resolve("src/main/resources/META-INF/groma/mcp"));
        Files.writeString(dir.resolve("pom.xml"), """
                <?xml version="1.0" encoding="UTF-8"?>
                <project xmlns="http://maven.apache.org/POM/4.0.0">
                <modelVersion>4.0.0</modelVersion>
                <parent>
                <groupId>com.groma</groupId>
                <artifactId>groma</artifactId>
                <version>1.0.0</version>
                <relativePath>../../../../pom.xml</relativePath>
                </parent>
                <artifactId>%s</artifactId>
                <dependencies>
                <dependency>
                <groupId>com.groma</groupId>
                <artifactId>groma-base-engine</artifactId>
                <version>${project.version}</version>
                </dependency>
                </dependencies>
                </project>
                """.formatted(modelDirName), StandardCharsets.UTF_8);
        Files.writeString(dir.resolve("src/main/resources/META-INF/groma/mcp/manifest.json"),
                "{\"modelId\":\"" + modelDirName + "\"}", StandardCharsets.UTF_8);
    }

    private static Path locateRepoRoot() {
        Path cur = Paths.get("").toAbsolutePath().normalize();
        for (Path p = cur; p != null; p = p.getParent()) {
            if (Files.isRegularFile(p.resolve("pom.xml")) && Files.isDirectory(p.resolve("groma-base"))) {
                return p;
            }
        }
        throw new IllegalStateException("未定位到仓库根目录: " + cur);
    }
}
