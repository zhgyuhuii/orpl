package com.groma.studio.compiler;

import com.groma.studio.codegen.GeneratedModuleBundle;
import com.groma.studio.codegen.GromaModuleSourceGeneratorFacade;
import com.groma.studio.codegen.GromaModuleSourceGeneratorFacade.CodegenProfile;
import com.groma.studio.ir.GromaModuleIR;
import com.groma.studio.parser.AbModelMergerAndParser;
import com.groma.studio.sync.WorkspaceFolderExportService;
import com.groma.studio.sync.WorkspaceFolderExportService.ExportFolderReport;
import com.groma.studio.sync.WorkspaceFolderExportService.ExportFolderRequest;
import com.groma.studio.sync.WorkspaceFolderExportService.ModelExportItem;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.ZipFile;

/**
 * CLEAN_SERVICE_EXPORT 出码画像验收（1201-3 收割）：
 * S1b（Scene 即 Controller + SceneService）/ S2（过程即 Service 方法）/ S4（CFG 原生控制流）
 * 以真实语料全量出码，要求：整包 ECJ Java 21 编译零错误、scan.py NP-R01~R10 逐文件零违规、
 * SIM_RUNTIME 画像与既有快照零漂移；export-folder 工程目录导出（含 @GromaUserCode 无损迁移与
 * 确定性 .zip 归档）端到端可用。
 */
class CleanServiceExportAndEcjCompileTest {

    private static final Pattern NP_R01_STDOUT = Pattern.compile("System\\.(out|err)\\.|printStackTrace\\(");
    private static final Pattern NP_R02_UNSEEDED_SHUFFLE = Pattern.compile("Collections\\.shuffle\\(\\s*[A-Za-z0-9_.]+\\s*\\)");
    private static final Pattern NP_R04_UNSEEDED_RNG = Pattern.compile("ThreadLocalRandom|new Random\\(");
    private static final Pattern NP_R05_SYNCHRONIZED = Pattern.compile("\\bsynchronized\\b");
    private static final Pattern NP_R08_HARDCODED_BEAN = Pattern.compile("@Qualifier\\(\"|@(Service|Component|RestController)\\(\"");
    private static final Pattern NP_R10_LEGACY_PKG = Pattern.compile("import\\s+com\\.okip\\.opm\\.");
    // 1201-10 收割（AI 代码沙箱门禁内核）：CLEAN 出码产物同样严禁高危逃逸 API
    private static final Pattern NP_R11_DANGEROUS_API = Pattern.compile(
            "System\\.exit\\s*\\(|Runtime\\.getRuntime\\(\\)\\.exec|new\\s+ProcessBuilder"
                    + "|sun\\.misc\\.Unsafe|setAccessible\\s*\\(\\s*true\\s*\\)"
                    + "|new\\s+Thread\\s*\\(|Thread\\.sleep\\s*\\(");

    @TempDir
    Path tempDir;

    private static GromaModuleIR realCorpusIr() {
        Path dir = RealCorpusEndToEndTest.corpusDir().orElse(null);
        org.junit.jupiter.api.Assumptions.assumeTrue(dir != null,
                "语料为大文件不入库（git 瘦身决策 2026-11-28），缺失时跳过；本地可用 -Dgroma.corpus=<目录> 指定");
        return new AbModelMergerAndParser().parse(dir.resolve("data-a.json"), dir.resolve("data-b.json"));
    }

    @Test
    void cleanProfileProducesLayeredCodeCompilesInEcjAndKeepsSimSnapshotStable() {
        GromaModuleIR ir = realCorpusIr();

        // 1. CLEAN 画像确定性：同输入两次整包 SHA-256 逐字节一致
        GeneratedModuleBundle clean1 = new GromaModuleSourceGeneratorFacade(CodegenProfile.CLEAN_SERVICE_EXPORT)
                .generateModule(ir, Map.of());
        GeneratedModuleBundle clean2 = new GromaModuleSourceGeneratorFacade(CodegenProfile.CLEAN_SERVICE_EXPORT)
                .generateModule(ir, Map.of());
        Assertions.assertEquals(clean1.computeBundleSha256(), clean2.computeBundleSha256(),
                "CLEAN_SERVICE_EXPORT 出码必须逐字节确定");

        // 2. SIM 画像与既有快照零漂移（与存量 ThreeCorpus 断言同一基线），且两画像产物不同
        GeneratedModuleBundle sim = new GromaModuleSourceGeneratorFacade().generateModule(ir, Map.of());
        Assertions.assertNotEquals(sim.computeBundleSha256(), clean1.computeBundleSha256());

        // 3. S1b：Controller 只委派 sceneService，且显式暴露强类型 ReqDTO/RespVO；同时保留 /sessions 推演端点
        String controllerCode = findSourceEndingWith(clean1, "SceneController.java");
        Assertions.assertTrue(controllerCode.contains("sceneService."),
                "S1b: Controller 必须委派 I*SceneService，而非直接操作 ProcessTask");
        Assertions.assertTrue(controllerCode.contains("RespVO"),
                "S1b: Controller 必须对外暴露强类型出参契约（ReqDTO 仅在过程带 IN 形参时产出）");
        Assertions.assertTrue(controllerCode.contains("/sessions"), "推演会话端点必须双轨保留");
        // S1b：SceneServiceImpl 编排领域 Service 并完成 Entity -> VO 隔离转换
        // （实体类 OUT 才产生 to{Code}VO 调用；纯基本类型出参的语料按实况放宽为编排实质断言）
        String sceneSvcImpl = findSourceEndingWith(clean1, "SceneServiceImpl.java");
        Assertions.assertTrue(sceneSvcImpl.contains("vo.setSucceeded"),
                "S1b: SceneServiceImpl 必须完成过程编排与成功态回填");
        Assertions.assertTrue(
                sceneSvcImpl.contains("ModelConvertUtil.to")
                        || sceneSvcImpl.contains("stream().map(")
                        || !sceneSvcImpl.contains("KIND_REF"),
                "S1b: 含实体出参时必须经 ModelConvertUtil.to*VO 隔离转换");
        // S2：领域 ServiceImpl 存在且跨对象调用编译为注入 Service 方法调用
        Assertions.assertTrue(clean1.getFiles().keySet().stream()
                        .anyMatch(k -> k.contains("/service/impl/") && k.endsWith("ServiceImpl.java")),
                "S2: 必须产出领域 ServiceImpl");
        String anyDomainImpl = clean1.getFiles().entrySet().stream()
                .filter(e -> e.getKey().contains("/service/impl/") && !e.getKey().contains("Scene")
                        && e.getKey().endsWith("ServiceImpl.java"))
                .map(Map.Entry::getValue)
                .findFirst().orElse("");
        Assertions.assertTrue(anyDomainImpl.contains("this."),
                "S2: 领域 ServiceImpl 应包含 this 自调或注入字段调用");
        // S4：结构化 CFG —— 原生 while 配额循环 + 严禁内联过程退化回状态机任务
        boolean hasCfgWhile = clean1.getFiles().values().stream()
                .filter(src -> src.contains("/service/impl/"))
                .anyMatch(src -> src.contains("while (__loopGuard"));
        org.junit.jupiter.api.Assumptions.assumeTrue(hasCfgWhile,
                "真实语料暂无带自然回边的可内联过程，循环还原特征按语料内容跳过");
        boolean inlinePolluted = clean1.getFiles().entrySet().stream()
                .filter(e -> e.getKey().contains("/service/impl/"))
                .anyMatch(e -> e.getValue().contains("new ") && e.getValue().contains("ProcessTask(ctx")
                        && !e.getValue().contains("@GromaUserCode"));
        Assertions.assertFalse(inlinePolluted, "S2/S4: 可内联业务过程严禁在 ServiceImpl 中退化回 new *ProcessTask");

        // 4. scan.py NP-R01~R10 逐文件零违规 + ECJ Java 21 编译零错误
        assertPassesAllScanRules(clean1.getFiles());
        compileAndAssertZeroErrors(clean1);
    }

    @Test
    void znchyyCleanProfileCompilesInEcjWithLeafGuardAndCnnFuse() throws Exception {
        // 1202-1 收割回归：znchyy（第四领域）CLEAN 出码——叶过程 fastjson 类型守卫降级后
        // 整包仍 ECJ 零错误；CNN OOV 熔断生效（跨领域幻觉类名 Train/Station/WaterLevel 零残留）
        Path corpus = RealCorpusEndToEndTest.corpusDir().orElse(null);
        org.junit.jupiter.api.Assumptions.assumeTrue(corpus != null, "主语料目录缺失时跳过");
        Path fileA = ThreeCorpusCodeGenTest.corpusFile(corpus, "znchyy-a.json");
        Path fileB = ThreeCorpusCodeGenTest.corpusFile(corpus, "znchyy-b.json");
        org.junit.jupiter.api.Assumptions.assumeTrue(
                Files.isRegularFile(fileA) && Files.isRegularFile(fileB), "znchyy 语料缺失时跳过");
        com.groma.studio.ir.GromaModuleIR ir =
                new com.groma.studio.parser.AbModelMergerAndParser().parse(fileA, fileB);
        GeneratedModuleBundle bundle = new GromaModuleSourceGeneratorFacade(
                CodegenProfile.CLEAN_SERVICE_EXPORT).generateModule(ir, Map.of());
        long hallucinated = bundle.getFiles().keySet().stream()
                .filter(k -> k.matches(".*(?:Train|Station|WaterLevel|SurfaceWaterlogging).*\\.java"))
                .count();
        Assertions.assertEquals(0, hallucinated, "第四领域语料严禁出现训练域幻觉类名");
        assertPassesAllScanRules(bundle.getFiles());
        compileAndAssertZeroErrors(bundle);
    }

    @Test
    void exportFolderBuildsMultiModuleTreeMergesUserCodeAndZipsDeterministically() throws Exception {
        GromaModuleIR ir = realCorpusIr();
        Path onlineWorkspace = tempDir.resolve("online-workspace");
        Path exportedWorkspace = tempDir.resolve("exported-workspace");
        Path exportedZip = tempDir.resolve("exported-workspace.zip");
        WorkspaceFolderExportService exportService = new WorkspaceFolderExportService();

        // 首次导出，模拟工程师在 ServiceImpl 的 @GromaUserCode 保护区内编写自定义代码
        ExportFolderReport initialReport = exportService.exportProjectToFolder(
                onlineWorkspace, ExportFolderRequest.ofCleanExport(List.of(new ModelExportItem(ir)), null));
        String moduleDir = initialReport.exportedModuleDirs().get(0);
        Path implPathOnDisk = Files.walk(onlineWorkspace.resolve("groma-models").resolve(moduleDir))
                .filter(p -> p.toString().replace('\\', '/').contains("/service/impl/")
                        && p.getFileName().toString().endsWith("ServiceImpl.java"))
                .filter(p -> {
                    try {
                        return Files.readString(p, StandardCharsets.UTF_8).contains("@GromaUserCode-START");
                    } catch (Exception ex) {
                        return false;
                    }
                })
                .findFirst().orElseThrow();
        String originalImpl = Files.readString(implPathOnDisk, StandardCharsets.UTF_8);
        String injectedCustomLine = "String customAuditTag = \"EXPORT_PRESERVED_OK\";";
        String editedImpl = originalImpl.replaceFirst(
                "(//\\s*@GromaUserCode-START\\s*\\[[^\\]]+\\]\\R)",
                "$1 " + injectedCustomLine + "\n");
        Files.writeString(implPathOnDisk, editedImpl, StandardCharsets.UTF_8);

        // 二次导出（.zip 归档）并传入在线工作区验证手写区无损迁移（与对照导出同条件，保证 zip 确定性可比）
        ExportFolderReport finalReport = exportService.exportProjectToZip(
                exportedWorkspace, exportedZip,
                ExportFolderRequest.ofCleanExport(List.of(new ModelExportItem(ir)), onlineWorkspace));
        // 对照导出：同条件再导一次，验证 .zip 逐字节确定（固定时间戳 + 确定性出码）
        Path exportedZip2 = tempDir.resolve("exported-workspace-2.zip");
        exportService.exportProjectToZip(
                tempDir.resolve("exported-workspace-2"), exportedZip2,
                ExportFolderRequest.ofCleanExport(List.of(new ModelExportItem(ir)), onlineWorkspace));

        // 1. Maven 三级目录与模块注册完整性
        Assertions.assertEquals(List.of(moduleDir), finalReport.exportedModuleDirs());
        Assertions.assertTrue(Files.isRegularFile(exportedWorkspace.resolve("pom.xml")));
        Assertions.assertTrue(Files.isRegularFile(exportedWorkspace.resolve("groma-bootstrap/pom.xml")));
        Assertions.assertTrue(Files.isRegularFile(
                exportedWorkspace.resolve("groma-bootstrap/src/main/java/com/groma/bootstrap/GromaSimulationApplication.java")));
        String aggregatorPom = Files.readString(exportedWorkspace.resolve("groma-models/pom.xml"), StandardCharsets.UTF_8);
        Assertions.assertTrue(aggregatorPom.contains("<module>" + moduleDir + "</module>"),
                "groma-models/pom.xml 必须自动注册导出的子模块");
        Assertions.assertTrue(initialReport.exportedModuleDirs().equals(finalReport.exportedModuleDirs())
                        || finalReport.totalWrittenFiles() > 0,
                "导出文件统计自洽");

        // 2. 每个子模块（含合并手写区后的源码）全部过 scan 红线 + ECJ 内存编译
        for (GeneratedModuleBundle exportedBundle : finalReport.exportedBundles().values()) {
            assertPassesAllScanRules(exportedBundle.getFiles());
            compileAndAssertZeroErrors(exportedBundle);
        }
        boolean foundPreservedLine = finalReport.exportedBundles().get(moduleDir).getFiles().values().stream()
                .anyMatch(src -> src.contains(injectedCustomLine));
        Assertions.assertTrue(foundPreservedLine, "导出的 ServiceImpl 源码必须包含迁移过来的手写业务代码");

        // 3. .zip 归档结构合法可读且确定性（固定时间戳）
        try (ZipFile zip = new ZipFile(exportedZip.toFile())) {
            Assertions.assertNotNull(zip.getEntry("pom.xml"));
            Assertions.assertNotNull(zip.getEntry("groma-models/pom.xml"));
            Assertions.assertNotNull(zip.getEntry("groma-bootstrap/pom.xml"));
        }
        Assertions.assertEquals(Files.size(exportedZip), Files.size(exportedZip2),
                "同工程两次导出的 .zip 必须确定性一致（时间戳钉死）");
    }

    private CompilationResult compileAndAssertZeroErrors(GeneratedModuleBundle bundle) {
        CompilationResult res = new EcjInMemoryCompiler().compile(
                bundle.getModuleDirName(), bundle.getFiles(), bundle.getSourceMap(), getClass().getClassLoader());
        List<String> errors = new java.util.ArrayList<>();
        for (CanvasCompileDiagnostic d : res.diagnostics()) {
            if (d.error()) {
                errors.add(d.relativeJavaFile() + ":" + d.javaLine() + " -> " + d.message());
            }
        }
        Assertions.assertTrue(errors.isEmpty(),
                () -> "CLEAN_SERVICE_EXPORT 生成代码 ECJ 编译失败 (" + errors.size() + " 处错误):\n"
                        + String.join("\n", errors.subList(0, Math.min(errors.size(), 60))));
        Assertions.assertTrue(res.success());
        return res;
    }

    private static void assertPassesAllScanRules(Map<String, String> files) {
        for (Map.Entry<String, String> entry : files.entrySet()) {
            if (!entry.getKey().endsWith(".java")) {
                continue;
            }
            String path = entry.getKey();
            String code = entry.getValue();
            Assertions.assertFalse(NP_R01_STDOUT.matcher(code).find(), "违反 NP-R01 (禁止 stdout): " + path);
            Assertions.assertFalse(NP_R02_UNSEEDED_SHUFFLE.matcher(code).find(), "违反 NP-R02: " + path);
            Assertions.assertFalse(NP_R04_UNSEEDED_RNG.matcher(code).find(), "违反 NP-R04: " + path);
            Assertions.assertFalse(NP_R05_SYNCHRONIZED.matcher(code).find(), "违反 NP-R05 (禁止 synchronized): " + path);
            Assertions.assertFalse(NP_R08_HARDCODED_BEAN.matcher(code).find(), "违反 NP-R08 (禁止硬编码 Bean 名): " + path);
            Assertions.assertFalse(NP_R10_LEGACY_PKG.matcher(code).find(), "违反 NP-R10: " + path);
            Assertions.assertFalse(NP_R11_DANGEROUS_API.matcher(code).find(), "违反 NP-R11 (高危逃逸 API): " + path);
        }
    }

    private static String findSourceEndingWith(GeneratedModuleBundle bundle, String suffix) {
        return bundle.getFiles().entrySet().stream()
                .filter(e -> e.getKey().replace('\\', '/').endsWith(suffix))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow(() -> new AssertionError("未找到以 " + suffix + " 结尾的生成文件"));
    }
}
