package com.groma.studio.sync;

import com.groma.studio.codegen.GeneratedModuleBundle;
import com.groma.studio.codegen.GromaModuleSourceGeneratorFacade;
import com.groma.studio.codegen.GromaModuleSourceGeneratorFacade.CodegenProfile;
import com.groma.studio.ir.GromaModuleIR;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * 标准多模块 Maven 工程目录导出服务（1201-3 收割，对接 export-folder 挂账与
 * {@link CodegenProfile#CLEAN_SERVICE_EXPORT}）：
 * <p>
 * 导出目录结构严格遵循架构说明书 1.1 节与 1.3 节：
 * <pre>
 * &lt;exportRoot&gt;/
 * ├── pom.xml                    (顶层父工程 com.groma:groma:1.0.0)
 * ├── groma-models/
 * │   ├── pom.xml                (模型聚合 POM：统一继承公共底座依赖并自动注册勾选的 1..N 个子模块)
 * │   └── model-{code}/          (标准五层源码树 + @GromaUserCode 无损迁移)
 * └── groma-bootstrap/
 *     ├── pom.xml                (Spring Boot 可执行宿主 POM，按需挂载勾选的模型子模块)
 *     └── src/main/
 *         ├── java/com/groma/bootstrap/GromaSimulationApplication.java
 *         └── resources/application.yml
 * </pre>
 * 在线工作区已编写的 @GromaUserCode 二次开发代码经 {@link UserCodeRegionMerger} 无损合并进导出工程。
 */
public final class WorkspaceFolderExportService {

    private static final Logger log = LoggerFactory.getLogger(WorkspaceFolderExportService.class);
    /** 固定 ZIP 条目时间戳（2026-01-01T00:00:00Z），确保同一工程多次导出 .zip 哈希确定一致 */
    private static final FileTime DETERMINISTIC_ZIP_TIME = FileTime.fromMillis(1767225600000L);

    /** 单个待导出模型：IR + 既有符号锁（保证命名跨导出稳定）+ 语料短哈希 */
    public record ModelExportItem(
            GromaModuleIR moduleIr,
            Map<String, String> existingSymbolLocks,
            String versionHash
    ) {
        public ModelExportItem(GromaModuleIR moduleIr) {
            this(moduleIr, Map.of(), null);
        }
    }

    public record ExportFolderRequest(
            List<ModelExportItem> models,
            Path onlineWorkspaceRoot,
            CodegenProfile profile,
            int serverPort
    ) {
        public ExportFolderRequest {
            if (models == null || models.isEmpty()) {
                throw new IllegalArgumentException("导出模型列表不能为空");
            }
            profile = (profile == null) ? CodegenProfile.CLEAN_SERVICE_EXPORT : profile;
            serverPort = (serverPort <= 0) ? 18080 : serverPort;
        }

        public static ExportFolderRequest ofCleanExport(List<ModelExportItem> models, Path onlineWorkspaceRoot) {
            return new ExportFolderRequest(models, onlineWorkspaceRoot, CodegenProfile.CLEAN_SERVICE_EXPORT, 18080);
        }
    }

    public record ExportFolderReport(
            Path exportRoot,
            CodegenProfile profile,
            List<String> exportedModuleDirs,
            int totalWrittenFiles,
            List<String> preservedUserCodeRegionIds,
            List<String> mergeWarnings,
            Map<String, GeneratedModuleBundle> exportedBundles
    ) {}

    private final UserCodeRegionMerger regionMerger;
    private final ParentPomModuleRegistrar pomRegistrar;

    public WorkspaceFolderExportService() {
        this(new UserCodeRegionMerger(), new ParentPomModuleRegistrar());
    }

    public WorkspaceFolderExportService(
            UserCodeRegionMerger regionMerger,
            ParentPomModuleRegistrar pomRegistrar) {
        this.regionMerger = regionMerger;
        this.pomRegistrar = pomRegistrar;
    }

    /** 将勾选的 1 个或多个方圆模型按指定画像（默认 CLEAN_SERVICE_EXPORT）导出为完整可独立编译的 Maven 多模块工程目录 */
    public ExportFolderReport exportProjectToFolder(Path targetExportRoot, ExportFolderRequest request) throws IOException {
        Path exportRoot = targetExportRoot.toAbsolutePath().normalize();
        Files.createDirectories(exportRoot);
        Path modelsRoot = exportRoot.resolve("groma-models").normalize();
        Files.createDirectories(modelsRoot);
        int writtenFiles = 0;
        List<String> moduleDirNames = new ArrayList<>();
        List<String> moduleArtifactIds = new ArrayList<>();
        List<String> preservedRegions = new ArrayList<>();
        List<String> warnings = new ArrayList<>();
        Map<String, GeneratedModuleBundle> finalBundles = new LinkedHashMap<>();
        // 1. 预置 groma-models 聚合器父 POM（承载所有模型子模块的公共依赖契约）
        Path aggregatorPomPath = modelsRoot.resolve("pom.xml");
        ParentPomModuleRegistrar.atomicWriteString(aggregatorPomPath, buildModelsAggregatorBasePom());
        writtenFiles++;
        // 2. 逐个模型出码、合并在线工作区 @GromaUserCode 保护区并原子落盘
        for (ModelExportItem item : request.models()) {
            // 出码画像属 facade 实例属性：按请求画像现场构造（facade 轻量无状态）
            GeneratedModuleBundle rawBundle = new GromaModuleSourceGeneratorFacade(request.profile())
                    .generateModule(
                            item.moduleIr(),
                            item.existingSymbolLocks() == null ? Map.of() : item.existingSymbolLocks(),
                            item.versionHash()
                    );
            String moduleDirName = rawBundle.getModuleDirName();
            Path targetModuleDir = modelsRoot.resolve(moduleDirName).normalize();
            if (!targetModuleDir.startsWith(modelsRoot)) {
                throw new SecurityException("非法的导出模型目录名越界: " + moduleDirName);
            }
            Files.createDirectories(targetModuleDir);
            GeneratedModuleBundle mergedBundle = new GeneratedModuleBundle(
                    moduleDirName, rawBundle.getBasePackage(), rawBundle.getSourceMap());
            for (Map.Entry<String, String> fileEntry : rawBundle.getFiles().entrySet()) {
                String relPath = fileEntry.getKey().replace('\\', '/');
                Path destFile = targetModuleDir.resolve(relPath).normalize();
                if (!destFile.startsWith(targetModuleDir)) {
                    throw new SecurityException("非法的子模块内相对路径越界: " + relPath);
                }
                String contentToExport = fileEntry.getValue();
                if (relPath.endsWith(".java") && request.onlineWorkspaceRoot() != null) {
                    Path onlineFile = request.onlineWorkspaceRoot().toAbsolutePath().normalize()
                            .resolve("groma-models").resolve(moduleDirName).resolve(relPath).normalize();
                    if (Files.isRegularFile(onlineFile)) {
                        String onlineDiskSource = Files.readString(onlineFile, StandardCharsets.UTF_8);
                        UserCodeRegionMerger.MergeResult mergeRes =
                                regionMerger.mergeJavaFile(relPath, contentToExport, onlineDiskSource, null);
                        contentToExport = mergeRes.mergedContent();
                        preservedRegions.addAll(mergeRes.preservedRegionIds());
                        warnings.addAll(mergeRes.warnings());
                        mergedBundle.getSourceMap().indexJavaSource(relPath, contentToExport);
                    }
                }
                mergedBundle.putFile(relPath, contentToExport);
                ParentPomModuleRegistrar.atomicWriteString(destFile, contentToExport);
                writtenFiles++;
            }
            pomRegistrar.ensureModuleRegistered(modelsRoot, moduleDirName);
            moduleDirNames.add(moduleDirName);
            moduleArtifactIds.add(extractArtifactIdFromPom(rawBundle.getFiles().get("pom.xml"), moduleDirName));
            finalBundles.put(moduleDirName, mergedBundle);
        }
        // 3. 生成顶层父工程 pom.xml 与 groma-bootstrap 宿主启动模块
        ParentPomModuleRegistrar.atomicWriteString(exportRoot.resolve("pom.xml"), buildWorkspaceRootPom());
        writtenFiles++;
        writtenFiles += writeBootstrapModule(exportRoot.resolve("groma-bootstrap"), moduleArtifactIds, request.serverPort());
        Collections.sort(moduleDirNames);
        log.info("[ExportFolder] 成功导出 {} 个模型模块至 {}（模式={}，总文件数={}，无损迁移手写区={} 处）",
                moduleDirNames.size(), exportRoot, request.profile(), writtenFiles, preservedRegions.size());
        return new ExportFolderReport(
                exportRoot,
                request.profile(),
                List.copyOf(moduleDirNames),
                writtenFiles,
                List.copyOf(preservedRegions),
                List.copyOf(warnings),
                Collections.unmodifiableMap(finalBundles)
        );
    }

    /** 一键导出并打包为确定性 .zip 工程归档（供前端 Studio 工作台下载本地 IDE 开发） */
    public ExportFolderReport exportProjectToZip(Path targetExportDir, Path targetZipFile, ExportFolderRequest request)
            throws IOException {
        ExportFolderReport report = exportProjectToFolder(targetExportDir, request);
        if (targetZipFile.toAbsolutePath().normalize().getParent() != null) {
            Files.createDirectories(targetZipFile.toAbsolutePath().normalize().getParent());
        }
        List<Path> allFiles;
        try (Stream<Path> walk = Files.walk(report.exportRoot())) {
            allFiles = walk.filter(Files::isRegularFile).sorted().toList();
        }
        try (OutputStream fos = Files.newOutputStream(targetZipFile);
             ZipOutputStream zos = new ZipOutputStream(fos, StandardCharsets.UTF_8)) {
            for (Path file : allFiles) {
                String entryName = report.exportRoot().relativize(file).toString().replace('\\', '/');
                ZipEntry entry = new ZipEntry(entryName);
                entry.setLastModifiedTime(DETERMINISTIC_ZIP_TIME);
                zos.putNextEntry(entry);
                zos.write(Files.readAllBytes(file));
                zos.closeEntry();
            }
        }
        return report;
    }

    private int writeBootstrapModule(Path bootstrapDir, List<String> modelArtifactIds, int serverPort) throws IOException {
        int count = 0;
        ParentPomModuleRegistrar.atomicWriteString(
                bootstrapDir.resolve("pom.xml"), buildBootstrapPom(modelArtifactIds));
        count++;
        Path mainClassFile = bootstrapDir.resolve("src/main/java/com/groma/bootstrap/GromaSimulationApplication.java");
        ParentPomModuleRegistrar.atomicWriteString(mainClassFile, buildBootstrapApplicationJava());
        count++;
        Path ymlFile = bootstrapDir.resolve("src/main/resources/application.yml");
        ParentPomModuleRegistrar.atomicWriteString(ymlFile, buildBootstrapApplicationYml(serverPort));
        count++;
        return count;
    }

    private static String extractArtifactIdFromPom(String pomXml, String fallback) {
        if (pomXml == null) {
            return fallback;
        }
        int parentEnd = pomXml.indexOf("</parent>");
        String searchArea = parentEnd > 0 ? pomXml.substring(parentEnd) : pomXml;
        int start = searchArea.indexOf("<artifactId>");
        int end = searchArea.indexOf("</artifactId>");
        if (start >= 0 && end > start) {
            return searchArea.substring(start + "<artifactId>".length(), end).trim();
        }
        return fallback;
    }

    private static String buildWorkspaceRootPom() {
        return """
                <?xml version="1.0" encoding="UTF-8"?>
                <project xmlns="http://maven.apache.org/POM/4.0.0"
                         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
                    <modelVersion>4.0.0</modelVersion>
                    <groupId>com.groma</groupId>
                    <artifactId>groma</artifactId>
                    <version>1.0.0</version>
                    <packaging>pom</packaging>
                    <name>Groma Simulation Exported Workspace</name>
                    <modules>
                        <module>groma-models</module>
                        <module>groma-bootstrap</module>
                    </modules>
                    <properties>
                        <java.version>21</java.version>
                        <maven.compiler.source>21</maven.compiler.source>
                        <maven.compiler.target>21</maven.compiler.target>
                        <maven.compiler.parameters>true</maven.compiler.parameters>
                        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
                        <spring-boot.version>4.1.0</spring-boot.version>
                        <swagger.version>2.2.28</swagger.version>
                    </properties>
                    <dependencyManagement>
                        <dependencies>
                            <dependency>
                                <groupId>org.springframework.boot</groupId>
                                <artifactId>spring-boot-dependencies</artifactId>
                                <version>${spring-boot.version}</version>
                                <type>pom</type>
                                <scope>import</scope>
                            </dependency>
                            <dependency>
                                <groupId>com.groma</groupId>
                                <artifactId>groma-base-common</artifactId>
                                <version>${project.version}</version>
                            </dependency>
                            <dependency>
                                <groupId>com.groma</groupId>
                                <artifactId>groma-base-engine</artifactId>
                                <version>${project.version}</version>
                            </dependency>
                            <dependency>
                                <groupId>com.groma</groupId>
                                <artifactId>groma-base-websocket</artifactId>
                                <version>${project.version}</version>
                            </dependency>
                            <dependency>
                                <groupId>com.groma</groupId>
                                <artifactId>groma-base-connector</artifactId>
                                <version>${project.version}</version>
                            </dependency>
                            <dependency>
                                <groupId>io.swagger.core.v3</groupId>
                                <artifactId>swagger-annotations-jakarta</artifactId>
                                <version>${swagger.version}</version>
                            </dependency>
                        </dependencies>
                    </dependencyManagement>
                </project>
                """;
    }

    private static String buildModelsAggregatorBasePom() {
        return """
                <?xml version="1.0" encoding="UTF-8"?>
                <project xmlns="http://maven.apache.org/POM/4.0.0"
                         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
                    <modelVersion>4.0.0</modelVersion>
                    <parent>
                        <groupId>com.groma</groupId>
                        <artifactId>groma</artifactId>
                        <version>1.0.0</version>
                    </parent>
                    <artifactId>groma-models</artifactId>
                    <packaging>pom</packaging>
                    <name>Groma Compiled Models Aggregator</name>
                    <modules>
                    </modules>
                    <dependencies>
                        <dependency>
                            <groupId>com.groma</groupId>
                            <artifactId>groma-base-common</artifactId>
                        </dependency>
                        <dependency>
                            <groupId>com.groma</groupId>
                            <artifactId>groma-base-engine</artifactId>
                        </dependency>
                        <dependency>
                            <groupId>com.groma</groupId>
                            <artifactId>groma-base-websocket</artifactId>
                        </dependency>
                        <dependency>
                            <groupId>com.groma</groupId>
                            <artifactId>groma-base-connector</artifactId>
                        </dependency>
                        <dependency>
                            <groupId>org.springframework.boot</groupId>
                            <artifactId>spring-boot-starter-web</artifactId>
                        </dependency>
                        <dependency>
                            <groupId>io.swagger.core.v3</groupId>
                            <artifactId>swagger-annotations-jakarta</artifactId>
                        </dependency>
                    </dependencies>
                </project>
                """;
    }

    private static String buildBootstrapPom(List<String> modelArtifactIds) {
        List<String> sortedIds = new ArrayList<>(modelArtifactIds);
        Collections.sort(sortedIds);
        StringBuilder deps = new StringBuilder();
        for (String artifactId : sortedIds) {
            deps.append("""
                            <dependency>
                                <groupId>com.groma</groupId>
                                <artifactId>%s</artifactId>
                                <version>${project.version}</version>
                            </dependency>
                            """.formatted(artifactId));
        }
        return """
                <?xml version="1.0" encoding="UTF-8"?>
                <project xmlns="http://maven.apache.org/POM/4.0.0"
                         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
                    <modelVersion>4.0.0</modelVersion>
                    <parent>
                        <groupId>com.groma</groupId>
                        <artifactId>groma</artifactId>
                        <version>1.0.0</version>
                    </parent>
                    <artifactId>groma-bootstrap</artifactId>
                    <name>Groma Simulation Unified Bootstrap</name>
                    <dependencies>
                    %s </dependencies>
                    <build>
                        <plugins>
                            <plugin>
                                <groupId>org.springframework.boot</groupId>
                                <artifactId>spring-boot-maven-plugin</artifactId>
                            </plugin>
                        </plugins>
                    </build>
                </project>
                """.formatted(deps.toString());
    }

    private static String buildBootstrapApplicationJava() {
        return """
                package com.groma.bootstrap;

                import org.springframework.boot.SpringApplication;
                import org.springframework.boot.autoconfigure.SpringBootApplication;
                import org.springframework.context.annotation.FullyQualifiedAnnotationBeanNameGenerator;

                /**
                 * 方圆多模块推演与业务服务统一宿主入口（装配全限定名 Bean 生成器，彻底隔离多模型同名类）
                 */
                @SpringBootApplication(
                        scanBasePackages = {"com.groma.base", "com.groma.models", "com.groma.bootstrap"},
                        nameGenerator = FullyQualifiedAnnotationBeanNameGenerator.class
                )
                public class GromaSimulationApplication {
                    public static void main(String[] args) {
                        SpringApplication.run(GromaSimulationApplication.class, args);
                    }
                }
                """;
    }

    private static String buildBootstrapApplicationYml(int port) {
        return """
                server:
                  port: %d
                spring:
                  application:
                    name: groma-simulation-bootstrap
                  threads:
                    virtual:
                      enabled: true
                """.formatted(port);
    }
}
