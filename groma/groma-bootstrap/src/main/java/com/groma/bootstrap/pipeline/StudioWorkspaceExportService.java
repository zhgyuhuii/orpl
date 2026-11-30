package com.groma.bootstrap.pipeline;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.PosixFilePermission;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * 源码工程导出与工作区自包含同步服务（收割 1030-4 定稿）。
 * <p>
 * 三种形态（{@link ExportFlavor}）：
 * <ul>
 *   <li><b>SOURCE</b>（默认）：纯源码独立工程——裁剪版根 pom（modules=groma-base,groma-models,groma-runtime）
 *       + groma-base 整体源码 + groma-models（聚合 pom 归一化 parent relativePath）+ groma-runtime 源码
 *       （剥离 exec classifier + 注入 bundle-models 所选模型）+ README + 运维脚本。与建模编译引擎
 *       （groma-studio / groma-bootstrap）完全物理隔离，IDEA 一次打开即可编辑调试运行；</li>
 *   <li><b>RUNTIME</b>：纯运行态精简交付（要求宿主以可执行 fat jar 运行，E4 收割契约不变）；</li>
 *   <li><b>FULL</b>：全量源码工程（base + studio + 所选模型 + bootstrap 注入版 pom，E1 决策契约不变）。</li>
 * </ul>
 * ZIP 下载与磁盘物化（{@code materializeSourceProject}）共用同一套 {@link ProjectEntry} 条目清单；
 * 目录替换采用 staging 兄弟目录 + 原子迁移 + .backup 回滚。{@code syncWorkspaceAsStandaloneProject}
 * 原地把 workspaceRoot 补齐为 IDEA 可直接打开的自包含 Maven 工程（增量同步保留 target/ 与文件时间戳）。
 * </p>
 */
@Service
public class StudioWorkspaceExportService {

    private static final Logger log = LoggerFactory.getLogger(StudioWorkspaceExportService.class);

    private static final Set<String> EXCLUDED_DIRS = Set.of(
            "target", ".git", ".idea", ".vscode", "node_modules", "groma-workspace", "export", "exports", "dist");
    private static final Set<String> EXCLUDED_SUFFIXES = Set.of(".iml", ".DS_Store", ".log");

    public enum ExportFlavor {
        SOURCE,
        RUNTIME,
        FULL;

        public static ExportFlavor parse(String raw) {
            if (raw == null || raw.isBlank()) {
                return SOURCE;
            }
            return switch (raw.trim().toLowerCase(Locale.ROOT)) {
                case "source", "src", "standalone" -> SOURCE;
                case "runtime" -> RUNTIME;
                case "full" -> FULL;
                default -> throw new IllegalArgumentException("不支持的导出 flavor=" + raw + "，可选值: source | runtime | full");
            };
        }
    }

    /** 模型构件坐标（从模型 pom 解析；bundle-models 注入用） */
    public record ModelCoordinate(String groupId, String artifactId, String version, String dirName) {
    }

    /**
     * 导出计划。保留旧契约访问名：{@code modelModules()} / {@code modelDirs()} / {@code runtimeFlavor()}。
     */
    public record ExportPlan(
            ExportFlavor flavor,
            List<String> modelModules,
            List<Path> modelDirs,
            List<ModelCoordinate> modelCoordinates,
            String rootVersion
    ) {
        /** 旧契约兼容：RUNTIME 形态判定 */
        public boolean runtimeFlavor() {
            return flavor == ExportFlavor.RUNTIME;
        }
    }

    /** 磁盘物化 / 原地同步结果 */
    public record ExportFolderResult(String path, List<String> models) {
    }

    /** 工程条目（ZIP 与目录两个 sink 共用；相对路径统一 '/' 分隔） */
    public sealed interface ProjectEntry permits FileEntry, TextEntry {
        String relativePath();

        boolean executable();
    }

    public record FileEntry(String relativePath, Path sourceFile, boolean executable) implements ProjectEntry {
    }

    public record TextEntry(String relativePath, String content, boolean executable) implements ProjectEntry {
    }

    private final Path repoRoot;
    private final Path workspaceRoot;

    @Autowired
    public StudioWorkspaceExportService(
            @Value("${groma.repo.root:}") String configuredRepoRoot,
            @Value("${groma.pipeline.workspace-root:groma-workspace}") String configuredWorkspaceDir) {
        this.repoRoot = resolveRepoRoot(configuredRepoRoot);
        this.workspaceRoot = resolveWorkspaceRoot(configuredWorkspaceDir, this.repoRoot);
    }

    /** 测试与显式装配用 */
    public StudioWorkspaceExportService(Path repoRoot, Path workspaceRoot) {
        this.repoRoot = Objects.requireNonNull(repoRoot, "repoRoot").toAbsolutePath().normalize();
        this.workspaceRoot = Objects.requireNonNull(workspaceRoot, "workspaceRoot").toAbsolutePath().normalize();
    }

    public Path getRepoRoot() {
        return repoRoot;
    }

    public Path getWorkspaceRoot() {
        return workspaceRoot;
    }

    // ===================== 计划构建 =====================

    /**
     * 构建导出计划：校验所选模型已落盘（workspace 内含 pom 与 src 的模块目录）。
     * 模型名可传 {@code model-a} 或 {@code a}，"all" 选全部。
     */
    public ExportPlan createPlan(List<String> requestedModels, ExportFlavor flavor) throws IOException {
        Path modelsRoot = workspaceRoot.resolve("groma-models");
        List<String> available = discoverModelDirs(modelsRoot);
        if (available.isEmpty()) {
            throw new IllegalStateException("EXPORT_MODEL_NOT_FOUND: 工作区中尚无已生成的模型: " + modelsRoot
                    + "（请先经 /api/v1/studio/models/build|upload 构建）");
        }
        List<String> selected = selectModels(requestedModels, available);
        if (flavor == ExportFlavor.RUNTIME && hostExecutableJar() == null) {
            throw new IllegalStateException(
                    "EXPORT_RUNTIME_JAR_MISSING: flavor=runtime 要求当前服务以可执行 fat-jar 启动；"
                            + "请改用 flavor=source 导出纯源码工程");
        }
        String rawRootPom = Files.readString(repoRoot.resolve("pom.xml"), StandardCharsets.UTF_8);
        String rootVersion = extractRootVersion(rawRootPom);
        List<ModelCoordinate> coords = new ArrayList<>();
        for (String dir : selected) {
            coords.add(parseModelCoordinate(modelsRoot.resolve(dir).resolve("pom.xml"), dir, rootVersion));
        }
        List<Path> dirs = selected.stream().map(modelsRoot::resolve).toList();
        return new ExportPlan(flavor, List.copyOf(selected), List.copyOf(dirs), List.copyOf(coords), rootVersion);
    }

    /** 旧契约兼容：布尔运行态形态 */
    public ExportPlan plan(List<String> models) throws IOException {
        return createPlan(models, ExportFlavor.SOURCE);
    }

    public ExportPlan plan(List<String> models, boolean runtimeFlavor) throws IOException {
        return createPlan(models, runtimeFlavor ? ExportFlavor.RUNTIME : ExportFlavor.SOURCE);
    }

    // ===================== ZIP 导出 =====================

    /** 写出 ZIP 流（与磁盘物化共用同一套 ProjectEntry 清单；SOURCE 形态带工程名根目录，RUNTIME/FULL 保持仓内根级条目旧契约） */
    public void exportZip(ExportPlan plan, String customFolderName, OutputStream out) throws IOException {
        boolean prefixed = plan.flavor() == ExportFlavor.SOURCE;
        String rootPrefix = prefixed ? buildSafeProjectName(plan.modelModules(), customFolderName) : null;
        List<ProjectEntry> entries = buildEntries(plan);
        try (ZipOutputStream zos = new ZipOutputStream(out, StandardCharsets.UTF_8)) {
            for (ProjectEntry entry : entries) {
                String name = rootPrefix == null ? entry.relativePath() : rootPrefix + "/" + entry.relativePath();
                ZipEntry ze = new ZipEntry(name);
                zos.putNextEntry(ze);
                if (entry instanceof FileEntry fe) {
                    Files.copy(fe.sourceFile(), zos);
                } else if (entry instanceof TextEntry te) {
                    zos.write(te.content().getBytes(StandardCharsets.UTF_8));
                }
                zos.closeEntry();
            }
        }
        log.info("[WorkspaceExport] ZIP 导出完成: flavor={}, models={}", plan.flavor(), plan.modelModules());
    }

    /** 旧契约兼容（无自定义工程名） */
    public void exportZip(ExportPlan plan, OutputStream out) throws IOException {
        exportZip(plan, null, out);
    }

    // ===================== 磁盘物化与原地同步 =====================

    /**
     * 物化 SOURCE 纯源码工程至本地磁盘目录（默认落盘 groma-workspace/.groma-data/exports/&lt;安全工程名&gt;/）：
     * staging 兄弟目录 → 原子替换（.backup 回滚）。
     */
    public ExportFolderResult materializeSourceProject(ExportPlan plan, Path explicitTargetDir) throws IOException {
        if (plan.flavor() != ExportFlavor.SOURCE) {
            throw new IllegalArgumentException("materializeSourceProject 仅支持 ExportFlavor.SOURCE");
        }
        String safeName = buildSafeProjectName(plan.modelModules(), null);
        Path targetDir = (explicitTargetDir != null)
                ? explicitTargetDir.toAbsolutePath().normalize()
                : workspaceRoot.resolve(".groma-data/exports").resolve(safeName).toAbsolutePath().normalize();
        List<ProjectEntry> entries = buildSourceEntries(plan);
        Path parentDir = targetDir.getParent();
        Files.createDirectories(parentDir);
        Path stagingDir = parentDir.resolve(".staging-" + safeName + "-" + UUID.randomUUID().toString().substring(0, 8));
        try {
            writeEntriesToDirectory(entries, stagingDir);
            atomicReplaceWithBackupRollback(stagingDir, targetDir);
        } finally {
            if (Files.exists(stagingDir)) {
                deleteRecursively(stagingDir);
            }
        }
        log.info("[WorkspaceExport] 独立源码工程已物化至: {}, models={}", targetDir, plan.modelModules());
        return new ExportFolderResult(targetDir.toString(), plan.modelModules());
    }

    /**
     * 原地补齐 workspace 的 Maven 工程文件与运行宿主模型依赖：
     * 底座和运行宿主源码均保持唯一物理副本，仅更新 POM 与运维脚本，不复制或清理源码目录。
     */
    public synchronized ExportFolderResult syncWorkspaceAsStandaloneProject() throws IOException {
        Path modelsRoot = workspaceRoot.resolve("groma-models");
        Files.createDirectories(modelsRoot);
        List<String> modelDirs = discoverModelDirs(modelsRoot);
        String rawRootPom = Files.readString(repoRoot.resolve("pom.xml"), StandardCharsets.UTF_8);
        String rootVersion = extractRootVersion(rawRootPom);
        List<ModelCoordinate> coords = new ArrayList<>();
        for (String dir : modelDirs) {
            Path modelPom = modelsRoot.resolve(dir).resolve("pom.xml");
            String normalized = normalizeModelPom(Files.readString(modelPom, StandardCharsets.UTF_8), rootVersion);
            writeTextIfChanged(modelPom, normalized, false);
            coords.add(parseModelCoordinate(modelPom, dir, rootVersion));
        }
        Path workspacePom = repoRoot.resolve("groma-workspace/pom.xml");
        if (!Files.isRegularFile(workspacePom)) {
            throw new IllegalStateException("未找到工作区 POM: " + workspacePom);
        }
        writeTextIfChanged(workspaceRoot.resolve("pom.xml"),
                Files.readString(workspacePom, StandardCharsets.UTF_8), false);
        writeTextIfChanged(workspaceRoot.resolve(".gitignore"), sourceGitignore(), false);
        writeTextIfChanged(workspaceRoot.resolve("README-PROJECT.md"), sourceReadme(modelDirs), false);
        writeTextIfChanged(workspaceRoot.resolve("scripts/package-plugins.sh"), packagePluginsSh(), true);
        writeTextIfChanged(workspaceRoot.resolve("scripts/run-runtime.sh"), runRuntimeSh(), true);
        writeTextIfChanged(modelsRoot.resolve("pom.xml"),
                buildModelsAggregatorPom(rootVersion, modelDirs, "groma-workspace"), false);

        Path runtimePom = workspaceRoot.resolve("groma-runtime/pom.xml");
        if (!Files.isRegularFile(runtimePom)) {
            throw new IllegalStateException("未找到工作区运行宿主 POM: " + runtimePom);
        }
        writeTextIfChanged(runtimePom,
                prepareWorkspaceRuntimePom(Files.readString(runtimePom, StandardCharsets.UTF_8), coords), false);
        return new ExportFolderResult(workspaceRoot.toString(), modelDirs);
    }

    // ===================== 条目清单组装 =====================

    public List<ProjectEntry> buildEntries(ExportPlan plan) throws IOException {
        return switch (plan.flavor()) {
            case SOURCE -> buildSourceEntries(plan);
            case RUNTIME -> buildRuntimeEntries(plan);
            case FULL -> buildFullEntries(plan);
        };
    }

    private List<ProjectEntry> buildSourceEntries(ExportPlan plan) throws IOException {
        Map<String, ProjectEntry> manifest = new LinkedHashMap<>();
        String rawRootPom = Files.readString(repoRoot.resolve("pom.xml"), StandardCharsets.UTF_8);
        putText(manifest, "pom.xml", buildStandaloneRootPom(rawRootPom), false);
        putText(manifest, ".gitignore", sourceGitignore(), false);
        putText(manifest, "README-PROJECT.md", sourceReadme(plan.modelModules()), false);
        putText(manifest, "scripts/package-plugins.sh", packagePluginsSh(), true);
        putText(manifest, "scripts/run-runtime.sh", runRuntimeSh(), true);
        // 1. groma-base 整体源码（5 子模块完整可编辑）
        putTree(manifest, repoRoot.resolve("groma-base"), "groma-base");
        // 2. groma-models 聚合 POM + 所选模型源码（归一化 parent relativePath）
        putModelsAggregatorAndSelectedModels(manifest, plan.rootVersion(), plan.modelModules());
        // 3. groma-runtime 纯运行宿主源码（移除 exec classifier，注入 bundle-models 所选模型坐标）
        Path runtimeDir = workspaceRoot.resolve("groma-runtime");
        if (!Files.isDirectory(runtimeDir) || !Files.isRegularFile(runtimeDir.resolve("pom.xml"))) {
            throw new IllegalStateException("未找到 groma-runtime 模块目录: " + runtimeDir);
        }
        putTree(manifest, runtimeDir, "groma-runtime");
        String rawRuntimePom = Files.readString(runtimeDir.resolve("pom.xml"), StandardCharsets.UTF_8);
        putText(manifest, "groma-runtime/pom.xml",
                prepareStandaloneRuntimePom(rawRuntimePom, plan.modelCoordinates()), false);
        return new ArrayList<>(manifest.values());
    }

    /** RUNTIME 形态（E4 收割契约不变）：fat jar + 裁剪根 pom + base + 模型 */
    private List<ProjectEntry> buildRuntimeEntries(ExportPlan plan) throws IOException {
        Map<String, ProjectEntry> manifest = new LinkedHashMap<>();
        String rawRootPom = Files.readString(repoRoot.resolve("pom.xml"), StandardCharsets.UTF_8);
        putText(manifest, "pom.xml", trimmedRootPom(rawRootPom, List.of("groma-base", "groma-models")), false);
        putText(manifest, ".gitignore", sourceGitignore(), false);
        putText(manifest, "README-PROJECT.md", sourceReadme(plan.modelModules()), false);
        putTree(manifest, repoRoot.resolve("groma-base"), "groma-base");
        putModelsAggregatorAndSelectedModels(manifest, plan.rootVersion(), plan.modelModules());
        Path hostJar = Objects.requireNonNull(hostExecutableJar(), "hostExecutableJar");
        putFile(manifest, "dist/" + hostJar.getFileName().toString(), hostJar, false);
        return new ArrayList<>(manifest.values());
    }

    /** FULL 形态：完整生成工具链、唯一底座、运行宿主与所选模型，导出为压平 Maven 工程 */
    private List<ProjectEntry> buildFullEntries(ExportPlan plan) throws IOException {
        Map<String, ProjectEntry> manifest = new LinkedHashMap<>();
        String rawRootPom = Files.readString(repoRoot.resolve("pom.xml"), StandardCharsets.UTF_8);
        putText(manifest, "pom.xml", trimmedRootPom(rawRootPom,
                List.of("groma-base", "groma-models", "groma-runtime", "groma-bootstrap", "groma-studio")), false);
        putTree(manifest, repoRoot.resolve("groma-base"), "groma-base");
        putTree(manifest, repoRoot.resolve("groma-studio"), "groma-studio");
        Path runtimeDir = workspaceRoot.resolve("groma-runtime");
        putTree(manifest, runtimeDir, "groma-runtime");
        putText(manifest, "groma-runtime/pom.xml",
                prepareStandaloneRuntimePom(Files.readString(runtimeDir.resolve("pom.xml"), StandardCharsets.UTF_8),
                        plan.modelCoordinates()), false);
        putModelsAggregatorAndSelectedModels(manifest, plan.rootVersion(), plan.modelModules());
        // bootstrap：pom 写注入版（追加所选模型依赖），src 整棵打包
        Path bootstrap = repoRoot.resolve("groma-bootstrap");
        String originalPom = Files.readString(bootstrap.resolve("pom.xml"), StandardCharsets.UTF_8);
        putText(manifest, "groma-bootstrap/pom.xml",
                bootstrapPomWithModels(originalPom, plan.modelCoordinates()), false);
        putTree(manifest, bootstrap.resolve("src"), "groma-bootstrap/src");
        return new ArrayList<>(manifest.values());
    }

    private void putModelsAggregatorAndSelectedModels(
            Map<String, ProjectEntry> manifest, String rootVersion, List<String> selectedModels) throws IOException {
        putText(manifest, "groma-models/pom.xml", buildModelsAggregatorPom(rootVersion, selectedModels), false);
        Path modelsRoot = workspaceRoot.resolve("groma-models");
        for (String modelDir : selectedModels) {
            Path srcDir = modelsRoot.resolve(modelDir);
            String prefix = "groma-models/" + modelDir;
            putTree(manifest, srcDir, prefix);
            String rawModelPom = Files.readString(srcDir.resolve("pom.xml"), StandardCharsets.UTF_8);
            putText(manifest, prefix + "/pom.xml", normalizeModelPom(rawModelPom, rootVersion), false);
        }
    }

    // ===================== 安全 XML 解析与 POM 转换 =====================

    /** 独立工程根 pom：modules 严格限定三模块 + dependencyManagement 剔除引擎构件 */
    public String buildStandaloneRootPom(String rawRootPom) {
        return trimmedRootPom(rawRootPom, List.of("groma-base", "groma-models", "groma-runtime"));
    }

    private String trimmedRootPom(String rawRootPom, List<String> modules) {
        Document doc = parseXmlSecurely(rawRootPom);
        Element project = doc.getDocumentElement();
        Element modulesEl = findDirectChild(project, "modules");
        if (modulesEl == null) {
            modulesEl = doc.createElement("modules");
            project.appendChild(modulesEl);
        } else {
            clearChildren(modulesEl);
        }
        for (String m : modules) {
            appendTextChild(doc, modulesEl, "module", m);
        }
        Element depMgmt = findDirectChild(project, "dependencyManagement");
        if (depMgmt != null) {
            Element deps = findDirectChild(depMgmt, "dependencies");
            if (deps != null) {
                removeDependenciesByArtifactId(deps, Set.of("groma-studio", "groma-bootstrap"));
            }
        }
        return serializeXml(doc);
    }

    /** groma-models 聚合 pom：parent 相对指回根 pom + 动态 modules（缺陷四收口） */
    public String buildModelsAggregatorPom(String rootVersion, List<String> models) {
        return buildModelsAggregatorPom(rootVersion, models, "groma");
    }

    private String buildModelsAggregatorPom(String rootVersion, List<String> models, String parentArtifactId) {
        StringBuilder modulesXml = new StringBuilder();
        for (String m : models) {
            modulesXml.append("        <module>").append(m).append("</module>\n");
        }
        return """
                <?xml version="1.0" encoding="UTF-8"?>
                <project xmlns="http://maven.apache.org/POM/4.0.0"
                         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
                    <modelVersion>4.0.0</modelVersion>
                    <parent>
                        <groupId>com.groma</groupId>
                        <artifactId>%s</artifactId>
                        <version>%s</version>
                        <relativePath>../pom.xml</relativePath>
                    </parent>
                    <artifactId>groma-models</artifactId>
                    <packaging>pom</packaging>
                    <name>Groma Compiled Business Models</name>
                    <modules>
                    %s    </modules>
                    <dependencies>
                        <dependency>
                            <groupId>com.groma</groupId>
                            <artifactId>groma-base-common</artifactId>
                            <version>${project.version}</version>
                            <scope>provided</scope>
                        </dependency>
                        <dependency>
                            <groupId>com.groma</groupId>
                            <artifactId>groma-base-engine</artifactId>
                            <version>${project.version}</version>
                            <scope>provided</scope>
                        </dependency>
                        <dependency>
                            <groupId>com.groma</groupId>
                            <artifactId>groma-base-websocket</artifactId>
                            <version>${project.version}</version>
                            <scope>provided</scope>
                        </dependency>
                        <dependency>
                            <groupId>org.springframework.boot</groupId>
                            <artifactId>spring-boot-starter-web</artifactId>
                            <scope>provided</scope>
                        </dependency>
                        <dependency>
                            <groupId>io.swagger.core.v3</groupId>
                            <artifactId>swagger-annotations-jakarta</artifactId>
                            <scope>provided</scope>
                        </dependency>
                    </dependencies>
                </project>
                """.formatted(parentArtifactId, rootVersion, modulesXml.toString());
    }

    /**
     * 归一化模型 pom（缺陷四收口）：parent 统一收敛至 com.groma:groma-models +
     * {@code <relativePath>../pom.xml</relativePath>}，剔除引擎构件依赖。
     */
    public String normalizeModelPom(String rawModelPom, String rootVersion) {
        Document doc = parseXmlSecurely(rawModelPom);
        Element project = doc.getDocumentElement();
        Element parent = findDirectChild(project, "parent");
        if (parent == null) {
            parent = doc.createElement("parent");
            project.insertBefore(parent, project.getFirstChild());
        } else {
            clearChildren(parent);
        }
        appendTextChild(doc, parent, "groupId", "com.groma");
        appendTextChild(doc, parent, "artifactId", "groma-models");
        appendTextChild(doc, parent, "version", rootVersion);
        appendTextChild(doc, parent, "relativePath", "../pom.xml");
        Element deps = findDirectChild(project, "dependencies");
        if (deps != null) {
            removeDependenciesByArtifactId(deps, Set.of("groma-studio", "groma-bootstrap",
                    "groma-base-common", "groma-base-engine", "groma-base-websocket",
                    "spring-boot-starter-web", "swagger-annotations-jakarta"));
        }
        return serializeXml(doc);
    }

    /**
     * 生成可移植工程内的 groma-runtime/pom.xml：parent 归一为独立根工程，
     * 移除 exec classifier，并在 bundle-models Profile 注入所选模型坐标。
     */
    public String prepareStandaloneRuntimePom(String rawRuntimePom, List<ModelCoordinate> coordinates) {
        Document doc = parseXmlSecurely(rawRuntimePom);
        Element project = doc.getDocumentElement();
        Element parent = findDirectChild(project, "parent");
        String parentVersion = parent == null ? null : childText(parent, "version");
        if (parent == null) {
            parent = doc.createElement("parent");
            project.insertBefore(parent, project.getFirstChild());
        } else {
            clearChildren(parent);
        }
        appendTextChild(doc, parent, "groupId", "com.groma");
        appendTextChild(doc, parent, "artifactId", "groma");
        appendTextChild(doc, parent, "version", parentVersion == null ? "1.0.0" : parentVersion);
        appendTextChild(doc, parent, "relativePath", "../pom.xml");
        Element depsRoot = findDirectChild(project, "dependencies");
        if (depsRoot != null) {
            removeDependenciesByArtifactId(depsRoot, Set.of("groma-studio", "groma-bootstrap"));
        }
        removeExecClassifier(doc);
        Element properties = findDirectChild(project, "properties");
        if (properties == null) {
            properties = doc.createElement("properties");
            project.insertBefore(properties, findDirectChild(project, "dependencies"));
        }
        Element packagedJar = findDirectChild(properties, "groma.runtime.packaged-jar");
        if (packagedJar == null) {
            appendTextChild(doc, properties, "groma.runtime.packaged-jar", "groma-runtime.jar");
        } else {
            packagedJar.setTextContent("groma-runtime.jar");
        }
        return injectBundleModelDependencies(doc, coordinates);
    }

    /** 工作区运行宿主保留 exec classifier 与 workspace parent，仅刷新模型合包依赖。 */
    public String prepareWorkspaceRuntimePom(String rawRuntimePom, List<ModelCoordinate> coordinates) {
        return injectBundleModelDependencies(parseXmlSecurely(rawRuntimePom), coordinates);
    }

    private void removeExecClassifier(Document doc) {
        Element build = findDirectChild(doc.getDocumentElement(), "build");
        if (build == null) {
            return;
        }
        Element plugins = findDirectChild(build, "plugins");
        if (plugins == null) {
            return;
        }
        NodeList pluginList = plugins.getChildNodes();
        for (int i = 0; i < pluginList.getLength(); i++) {
            if (pluginList.item(i) instanceof Element plugin && "plugin".equals(plugin.getTagName())) {
                String aid = childText(plugin, "artifactId");
                if ("spring-boot-maven-plugin".equals(aid)) {
                    Element cfg = findDirectChild(plugin, "configuration");
                    if (cfg != null) {
                        Element classifier = findDirectChild(cfg, "classifier");
                        if (classifier != null) {
                            cfg.removeChild(classifier);
                        }
                    }
                }
            }
        }
    }

    private String injectBundleModelDependencies(Document doc, List<ModelCoordinate> coordinates) {
        Element project = doc.getDocumentElement();
        // 注入所选模型至 bundle-models Profile
        Element profiles = findDirectChild(project, "profiles");
        if (profiles == null) {
            profiles = doc.createElement("profiles");
            project.appendChild(profiles);
        }
        Element bundleProfile = null;
        NodeList pList = profiles.getChildNodes();
        for (int i = 0; i < pList.getLength(); i++) {
            if (pList.item(i) instanceof Element prof && "profile".equals(prof.getTagName())) {
                if ("bundle-models".equals(childText(prof, "id"))) {
                    bundleProfile = prof;
                    break;
                }
            }
        }
        if (bundleProfile == null) {
            bundleProfile = doc.createElement("profile");
            appendTextChild(doc, bundleProfile, "id", "bundle-models");
            Element activation = doc.createElement("activation");
            appendTextChild(doc, activation, "activeByDefault", "true");
            bundleProfile.appendChild(activation);
            profiles.appendChild(bundleProfile);
        }
        Element profileDeps = findDirectChild(bundleProfile, "dependencies");
        if (profileDeps == null) {
            profileDeps = doc.createElement("dependencies");
            bundleProfile.appendChild(profileDeps);
        }
        clearChildren(profileDeps);
        for (ModelCoordinate coord : coordinates) {
            Element dep = doc.createElement("dependency");
            appendTextChild(doc, dep, "groupId", coord.groupId());
            appendTextChild(doc, dep, "artifactId", coord.artifactId());
            appendTextChild(doc, dep, "version", coord.version());
            profileDeps.appendChild(dep);
        }
        return serializeXml(doc);
    }

    /** bootstrap pom 注入所选模型的真实 Maven 坐标 */
    static String bootstrapPomWithModels(String originalPom, List<ModelCoordinate> coordinates) {
        StringBuilder deps = new StringBuilder();
        deps.append("        <!-- 选中模型静态合包（export-zip 自动注入；SPI 入口随包，启动即挂载） -->\n");
        for (ModelCoordinate coordinate : coordinates) {
            deps.append("        <dependency>\n")
                    .append("            <groupId>").append(coordinate.groupId()).append("</groupId>\n")
                    .append("            <artifactId>").append(coordinate.artifactId()).append("</artifactId>\n")
                    .append("            <version>").append(coordinate.version()).append("</version>\n")
                    .append("        </dependency>\n");
        }
        int insertAt = originalPom.indexOf("</dependencies>");
        if (insertAt < 0) {
            return originalPom;
        }
        return originalPom.substring(0, insertAt) + deps + originalPom.substring(insertAt);
    }

    // ===================== 安全工程名（缺陷五收口） =====================

    /**
     * 多模型导出工程名安全折叠：&gt;2 个模型或拼接超 64 字符时折叠为
     * {@code 首模型前28字符-plus-N-models-<sha8>}；目录名上限 80 字符。
     */
    public String buildSafeProjectName(List<String> selectedModels, String customName) {
        if (customName != null && !customName.isBlank()) {
            return sanitizeFolderName(customName);
        }
        if (selectedModels == null || selectedModels.isEmpty()) {
            return "groma-standalone-workspace";
        }
        if (selectedModels.size() <= 2) {
            String joined = sanitizeFolderName(String.join("-", selectedModels));
            if (joined.length() <= 64) {
                return joined;
            }
        }
        String first = sanitizeFolderName(selectedModels.get(0));
        if (first.length() > 28) {
            first = first.substring(0, 28).replaceAll("-+$", "");
        }
        int extraCount = Math.max(0, selectedModels.size() - 1);
        String sha8 = shortSha256(String.join(",", selectedModels));
        String folded = first + "-plus-" + extraCount + "-models-" + sha8;
        return sanitizeFolderName(folded);
    }

    public String sanitizeFolderName(String raw) {
        String cleaned = raw.trim()
                .replaceAll("[^a-zA-Z0-9._-]", "-")
                .replaceAll("-{2,}", "-")
                .replaceAll("^-+|-+$", "");
        if (cleaned.isEmpty()) {
            cleaned = "groma-project";
        }
        if (cleaned.length() > 80) {
            cleaned = cleaned.substring(0, 71).replaceAll("-+$", "") + "-" + shortSha256(raw);
        }
        return cleaned;
    }

    public String shortSha256(String text) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(text.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest).substring(0, 8);
        } catch (Exception ex) {
            return String.format("%08x", text.hashCode());
        }
    }

    // ===================== 文本模板（README / .gitignore / 运维脚本） =====================

    private String sourceGitignore() {
        return """
                target/
                dist/
                .groma-data/
                archives/
                export/
                exports/
                .staging-*/
                .idea/
                .vscode/
                *.iml
                .DS_Store
                *.log
                """;
    }

    private String sourceReadme(List<String> models) {
        String modelItems = models.isEmpty()
                ? "- （暂无模型，生成后自动写入 `groma-models/`）"
                : models.stream().map(m -> "- `" + m + "`").collect(Collectors.joining("\n"));
        return """
                # Groma 模型独立运行工程

                本工程包含 **底座核心库 (`groma-base`) + 纯运行宿主 (`groma-runtime`) + 业务模型 (`groma-models`)**，
                与建模编译引擎 (`groma-studio`) 完全物理隔离。使用 IntelliJ IDEA 直接打开本目录即可编辑、调试、运行。

                ## 当前模型清单
                %s

                ## 一、使用 IDEA 一次性打开与编辑调试
                1. 使用 IntelliJ IDEA 直接打开本目录根部的 `pom.xml` 导入 Maven 工程。
                2. 默认激活 `bundle-models` Profile，`groma-base`、`groma-models` 与 `groma-runtime` 在同一 Reactor 下联动解析。
                3. 直接运行或 Debug `com.groma.runtime.GromaRuntimeApplication`（默认端口 `18080`）。

                ## 二、运维方式 A：单包合编独立服务（底座 + 多模型打包为单一可执行 JAR）
                ```bash
                mvn clean package -DskipTests
                java -jar groma-runtime/target/groma-runtime.jar
                ```

                ## 三、运维方式 B：插件分离部署（纯净底座 + 每个模型独立薄 JAR）
                ```bash
                ./scripts/package-plugins.sh
                # 产物：
                #   dist/groma-runtime.jar       （不含模型代码的纯净底座宿主）
                #   dist/plugins/model-*.jar     （每个模型独立的薄 JAR，支持一个底座运行多个模型）
                ./scripts/run-runtime.sh
                ```

                ## 四、核心运行与管理接口
                - 健康状态：`GET /api/v1/runtime/health`
                - 已挂载模型列表：`GET /api/v1/runtime/models`
                - 扫描 `dist/plugins` 增量挂载/热替换：`POST /api/v1/runtime/plugins/scan`
                - 指定加载单个插件 JAR：`POST /api/v1/runtime/plugins/load?jar=model-xxx-1.0.0.jar`
                - 安全排空卸载模型：`DELETE /api/v1/runtime/plugins/{modelCode}`
                - 推演会话栈入口：`/api/v1/studio/sessions`
                """.formatted(modelItems);
    }

    private String packagePluginsSh() {
        return """
                #!/usr/bin/env bash
                set -euo pipefail
                ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
                cd "${ROOT_DIR}"
                # 关闭 bundle-models Profile，使底座包保持零模型纯净，同时编译所有模型薄 JAR
                mvn clean package -P!bundle-models -DskipTests
                mkdir -p "${ROOT_DIR}/dist/plugins"
                rm -f "${ROOT_DIR}/dist/plugins/"*.jar
                cp "${ROOT_DIR}/groma-runtime/target/groma-runtime.jar" "${ROOT_DIR}/dist/groma-runtime.jar"
                for jar in "${ROOT_DIR}"/groma-models/*/target/*.jar; do
                [ -e "$jar" ] || continue
                fname="$(basename "$jar")"
                case "$fname" in
                *-sources.jar|*-javadoc.jar|original-*.jar) continue ;;
                esac
                cp "$jar" "${ROOT_DIR}/dist/plugins/${fname}"
                done
                echo "[OK] 纯净宿主: dist/groma-runtime.jar"
                echo "[OK] 模型插件目录: dist/plugins/"
                ls -lh "${ROOT_DIR}/dist/plugins/"
                """;
    }

    private String runRuntimeSh() {
        return """
                #!/usr/bin/env bash
                set -euo pipefail
                ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
                PLUGINS_DIR="${GROMA_PLUGINS_DIR:-${ROOT_DIR}/dist/plugins}"
                mkdir -p "${PLUGINS_DIR}"
                if [ -f "${ROOT_DIR}/dist/groma-runtime.jar" ]; then
                HOST_JAR="${ROOT_DIR}/dist/groma-runtime.jar"
                elif [ -f "${ROOT_DIR}/groma-runtime/target/groma-runtime.jar" ]; then
                HOST_JAR="${ROOT_DIR}/groma-runtime/target/groma-runtime.jar"
                else
                echo "未检测到可执行宿主 JAR，请先执行 mvn clean package 或 ./scripts/package-plugins.sh" >&2
                exit 1
                fi
                exec java -jar "${HOST_JAR}" --groma.runtime.plugins-dir="${PLUGINS_DIR}" "$@"
                """;
    }

    // ===================== 模型发现 =====================

    public List<String> discoverModelDirs(Path modelsRoot) throws IOException {
        if (!Files.isDirectory(modelsRoot)) {
            return List.of();
        }
        try (Stream<Path> s = Files.list(modelsRoot)) {
            return s.filter(Files::isDirectory)
                    .filter(d -> Files.isRegularFile(d.resolve("pom.xml")))
                    .map(d -> d.getFileName().toString())
                    .sorted()
                    .toList();
        }
    }

    private List<String> selectModels(List<String> requested, List<String> available) {
        if (requested == null || requested.isEmpty()
                || (requested.size() == 1 && "all".equalsIgnoreCase(requested.get(0).trim()))) {
            return available;
        }
        Set<String> selected = new LinkedHashSet<>();
        for (String raw : requested) {
            if (raw == null || raw.isBlank()) {
                continue;
            }
            for (String item : raw.split(",")) {
                String token = item.trim();
                if (token.isEmpty()) {
                    continue;
                }
                if (available.contains(token)) {
                    selected.add(token);
                } else if (available.contains("model-" + token)) {
                    selected.add("model-" + token);
                } else {
                    throw new IllegalArgumentException("EXPORT_MODEL_NOT_FOUND: 未找到指定模型: " + token
                            + "，可用模型: " + available);
                }
            }
        }
        if (selected.isEmpty()) {
            throw new IllegalArgumentException("EXPORT_BAD_REQUEST: 未指定有效模型");
        }
        return new ArrayList<>(selected);
    }

    /** 定位正在运行的宿主可执行 JAR（fat jar 直启时存在；IDE/exploded 运行为 null） */
    public Path hostExecutableJar() {
        try {
            org.springframework.boot.system.ApplicationHome home =
                    new org.springframework.boot.system.ApplicationHome(StudioWorkspaceExportService.class);
            java.io.File source = home.getSource();
            if (source != null && source.isFile() && source.getName().endsWith(".jar")) {
                return source.toPath().toAbsolutePath().normalize();
            }
        } catch (RuntimeException ignored) {
            // 非 jar 运行（IDE/exploded）：运行态交付不可用
        }
        return null;
    }

    private ModelCoordinate parseModelCoordinate(Path modelPom, String dirName, String fallbackVersion)
            throws IOException {
        Document doc = parseXmlSecurely(Files.readString(modelPom, StandardCharsets.UTF_8));
        Element project = doc.getDocumentElement();
        Element parent = findDirectChild(project, "parent");
        String groupId = childText(project, "groupId");
        if (groupId == null && parent != null) {
            groupId = childText(parent, "groupId");
        }
        String artifactId = childText(project, "artifactId");
        String version = childText(project, "version");
        if (version == null && parent != null) {
            version = childText(parent, "version");
        }
        return new ModelCoordinate(
                groupId != null ? groupId : "com.groma",
                artifactId != null ? artifactId : dirName,
                version != null ? version : fallbackVersion,
                dirName);
    }

    private String extractRootVersion(String rootPomXml) {
        Document doc = parseXmlSecurely(rootPomXml);
        String ver = childText(doc.getDocumentElement(), "version");
        return (ver != null && !ver.isBlank()) ? ver : "1.0.0";
    }

    // ===================== 安全 XML 底层工具 =====================

    private Document parseXmlSecurely(String xml) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            factory.setExpandEntityReferences(false);
            DocumentBuilder builder = factory.newDocumentBuilder();
            return builder.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception ex) {
            throw new IllegalStateException("安全解析 POM XML 失败", ex);
        }
    }

    private String serializeXml(Document doc) {
        try {
            stripBlankTextNodes(doc.getDocumentElement());
            TransformerFactory tf = TransformerFactory.newInstance();
            tf.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            Transformer t = tf.newTransformer();
            t.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            t.setOutputProperty(OutputKeys.INDENT, "yes");
            t.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
            StringWriter sw = new StringWriter();
            t.transform(new DOMSource(doc), new StreamResult(sw));
            return sw.toString();
        } catch (Exception ex) {
            throw new IllegalStateException("序列化 POM XML 失败", ex);
        }
    }

    private void stripBlankTextNodes(Node node) {
        NodeList nl = node.getChildNodes();
        for (int i = nl.getLength() - 1; i >= 0; i--) {
            Node c = nl.item(i);
            if (c.getNodeType() == Node.TEXT_NODE && c.getTextContent().trim().isEmpty()) {
                node.removeChild(c);
            } else if (c.getNodeType() == Node.ELEMENT_NODE) {
                stripBlankTextNodes(c);
            }
        }
    }

    private Element findDirectChild(Element parent, String tagName) {
        NodeList nl = parent.getChildNodes();
        for (int i = 0; i < nl.getLength(); i++) {
            if (nl.item(i) instanceof Element el && tagName.equals(el.getTagName())) {
                return el;
            }
        }
        return null;
    }

    private String childText(Element parent, String tagName) {
        Element el = findDirectChild(parent, tagName);
        return el != null ? el.getTextContent().trim() : null;
    }

    private void appendTextChild(Document doc, Element parent, String tag, String text) {
        Element el = doc.createElement(tag);
        el.setTextContent(text);
        parent.appendChild(el);
    }

    private void clearChildren(Element el) {
        while (el.hasChildNodes()) {
            el.removeChild(el.getFirstChild());
        }
    }

    private void removeDependenciesByArtifactId(Element depsEl, Set<String> forbidden) {
        NodeList nl = depsEl.getChildNodes();
        for (int i = nl.getLength() - 1; i >= 0; i--) {
            if (nl.item(i) instanceof Element dep && "dependency".equals(dep.getTagName())) {
                String aid = childText(dep, "artifactId");
                if (aid != null && forbidden.contains(aid)) {
                    depsEl.removeChild(dep);
                }
            }
        }
    }

    // ===================== 条目写出、原子替换与保留 target 增量同步 =====================

    private boolean isExcludedFile(Path file) {
        String name = file.getFileName().toString();
        return EXCLUDED_SUFFIXES.stream().anyMatch(name::endsWith);
    }

    private String normalizePath(String raw) {
        String p = raw.replace('\\', '/');
        while (p.startsWith("/")) {
            p = p.substring(1);
        }
        return p;
    }

    private void markExecutableIfPosix(Path file) {
        try {
            if (file.getFileSystem().supportedFileAttributeViews().contains("posix")) {
                Files.setPosixFilePermissions(file, EnumSet.of(
                        PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE,
                        PosixFilePermission.GROUP_READ, PosixFilePermission.GROUP_EXECUTE,
                        PosixFilePermission.OTHERS_READ, PosixFilePermission.OTHERS_EXECUTE));
            }
        } catch (IOException ignored) {
        }
    }

    private void putTree(Map<String, ProjectEntry> manifest, Path sourceDir, String prefix) throws IOException {
        if (!Files.isDirectory(sourceDir)) {
            throw new IllegalArgumentException("目录不存在: " + sourceDir);
        }
        Files.walkFileTree(sourceDir, new SimpleFileVisitor<>() {
            @Override
            public java.nio.file.FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                if (!dir.equals(sourceDir) && EXCLUDED_DIRS.contains(dir.getFileName().toString())) {
                    return java.nio.file.FileVisitResult.SKIP_SUBTREE;
                }
                return java.nio.file.FileVisitResult.CONTINUE;
            }

            @Override
            public java.nio.file.FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                if (isExcludedFile(file)) {
                    return java.nio.file.FileVisitResult.CONTINUE;
                }
                String rel = normalizePath(sourceDir.relativize(file).toString());
                String full = (prefix == null || prefix.isEmpty()) ? rel : prefix + "/" + rel;
                putFile(manifest, full, file, full.endsWith(".sh"));
                return java.nio.file.FileVisitResult.CONTINUE;
            }
        });
    }

    private void putFile(Map<String, ProjectEntry> manifest, String relPath, Path file, boolean executable) {
        String key = normalizePath(relPath);
        manifest.put(key, new FileEntry(key, file, executable));
    }

    private void putText(Map<String, ProjectEntry> manifest, String relPath, String content, boolean executable) {
        String key = normalizePath(relPath);
        manifest.put(key, new TextEntry(key, content, executable));
    }

    private void writeEntriesToDirectory(List<ProjectEntry> entries, Path rootDir) throws IOException {
        Files.createDirectories(rootDir);
        for (ProjectEntry entry : entries) {
            Path dest = rootDir.resolve(entry.relativePath()).normalize();
            if (!dest.startsWith(rootDir)) {
                throw new SecurityException("非法导出路径: " + entry.relativePath());
            }
            Files.createDirectories(dest.getParent());
            if (entry instanceof FileEntry fe) {
                Files.copy(fe.sourceFile(), dest, StandardCopyOption.REPLACE_EXISTING);
            } else if (entry instanceof TextEntry te) {
                Files.writeString(dest, te.content(), StandardCharsets.UTF_8);
            }
            if (entry.executable()) {
                markExecutableIfPosix(dest);
            }
        }
    }

    private void atomicReplaceWithBackupRollback(Path stagingDir, Path targetDir) throws IOException {
        Path backupDir = null;
        if (Files.exists(targetDir)) {
            backupDir = targetDir.resolveSibling(
                    ".backup-" + targetDir.getFileName() + "-" + UUID.randomUUID().toString().substring(0, 8));
            moveWithFallback(targetDir, backupDir);
        }
        try {
            moveWithFallback(stagingDir, targetDir);
            if (backupDir != null && Files.exists(backupDir)) {
                deleteRecursively(backupDir);
            }
        } catch (IOException ex) {
            if (backupDir != null && Files.exists(backupDir) && !Files.exists(targetDir)) {
                try {
                    moveWithFallback(backupDir, targetDir);
                } catch (IOException rollbackEx) {
                    ex.addSuppressed(rollbackEx);
                }
            }
            throw ex;
        }
    }

    private void moveWithFallback(Path src, Path dst) throws IOException {
        try {
            Files.move(src, dst, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException ignored) {
            Files.move(src, dst, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    /**
     * 增量同步源码树但跳过任何层级下的 target/.idea/.vscode 目录，且仅在字节内容不一致时覆写；
     * 并清理目标侧已被上游删除的陈旧源码文件（严格保护 target/ 与 IDE 配置目录不碰）。
     */
    private void writeTextIfChanged(Path target, String content, boolean executable) throws IOException {
        byte[] desired = content.getBytes(StandardCharsets.UTF_8);
        if (Files.isRegularFile(target) && Arrays.equals(Files.readAllBytes(target), desired)) {
            return;
        }
        Files.createDirectories(target.getParent());
        Files.write(target, desired);
        if (executable) {
            markExecutableIfPosix(target);
        }
    }

    private static void deleteRecursively(Path dir) throws IOException {
        if (!Files.exists(dir)) {
            return;
        }
        try (Stream<Path> walk = Files.walk(dir)) {
            for (Path p : walk.sorted(Comparator.reverseOrder()).toList()) {
                Files.deleteIfExists(p);
            }
        }
    }

    /** 从工作区向上定位仓库根（含根 pom 与 groma-base 的目录；groma.repo.root 显式配置优先） */
    private static Path resolveRepoRoot(String configured) {
        if (configured != null && !configured.isBlank()) {
            return Paths.get(configured).toAbsolutePath().normalize();
        }
        Path cur = Paths.get("").toAbsolutePath().normalize();
        for (Path p = cur; p != null; p = p.getParent()) {
            if (Files.isRegularFile(p.resolve("pom.xml")) && Files.isDirectory(p.resolve("groma-base"))) {
                return p;
            }
        }
        return cur;
    }

    private static Path resolveWorkspaceRoot(String configured, Path repoRoot) {
        if (configured == null || configured.isBlank()) {
            return repoRoot.resolve("groma-workspace").normalize();
        }
        Path raw = Paths.get(configured);
        return raw.isAbsolute() ? raw.normalize() : repoRoot.resolve(raw).normalize();
    }
}
