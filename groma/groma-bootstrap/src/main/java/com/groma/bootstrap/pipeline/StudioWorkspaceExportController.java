package com.groma.bootstrap.pipeline;

import com.groma.base.common.Result;
import com.groma.bootstrap.pipeline.StudioWorkspaceExportService.ExportFlavor;
import com.groma.bootstrap.pipeline.StudioWorkspaceExportService.ExportFolderResult;
import com.groma.bootstrap.pipeline.StudioWorkspaceExportService.ExportPlan;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;

/**
 * 源码工程导出与自包含同步接口（收割 1030-4 定稿）：
 * <ul>
 *   <li>GET /api/v1/studio/workspace/export-zip?models=a[,b]&amp;flavor=source|runtime|full[&amp;projectName=x]
 *       —— 流式 ZIP；flavor=source（默认）为与引擎隔离的纯源码独立工程；</li>
 *   <li>GET|POST /api/v1/studio/workspace/export-folder?models=..[&amp;targetDir=..]
 *       —— 物化纯源码工程到磁盘（默认 groma-workspace/.groma-data/exports/&lt;安全工程名&gt;/），返回 path 供 IDEA 打开；</li>
 *   <li>POST /api/v1/studio/workspace/sync-standalone —— 原地把 workspaceRoot 补齐为 IDEA 可直接
 *       打开的自包含 Maven 工程（buildFromCorpus 每次构建后亦自动触发，见 ModelPipelineService）。</li>
 * </ul>
 */
@RestController
@RequestMapping("/api/v1/studio/workspace")
public class StudioWorkspaceExportController {

    private final StudioWorkspaceExportService exportService;

    public StudioWorkspaceExportController(StudioWorkspaceExportService exportService) {
        this.exportService = exportService;
    }

    @GetMapping("/export-zip")
    public void exportZip(
            @RequestParam(value = "models", required = false) List<String> models,
            @RequestParam(value = "flavor", defaultValue = "source") String flavor,
            @RequestParam(value = "projectName", required = false) String projectName,
            HttpServletResponse response) throws IOException {
        ExportFlavor exportFlavor = ExportFlavor.parse(flavor);
        ExportPlan plan = exportService.createPlan(models, exportFlavor);
        String folderName = exportService.buildSafeProjectName(plan.modelModules(), projectName);
        String zipName = folderName + "-" + exportFlavor.name().toLowerCase(Locale.ROOT) + ".zip";
        response.setContentType("application/zip");
        response.setCharacterEncoding("UTF-8");
        String encoded = URLEncoder.encode(zipName, StandardCharsets.UTF_8).replace("+", "%20");
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=\"" + zipName + "\"; filename*=UTF-8''" + encoded);
        exportService.exportZip(plan, projectName, response.getOutputStream());
        response.flushBuffer();
    }

    @GetMapping("/export-folder")
    public Result<ExportFolderResult> exportFolderGet(
            @RequestParam(value = "models", required = false) List<String> models,
            @RequestParam(value = "targetDir", required = false) String targetDir) throws IOException {
        return handleExportFolder(models, targetDir);
    }

    @PostMapping("/export-folder")
    public Result<ExportFolderResult> exportFolderPost(
            @RequestParam(value = "models", required = false) List<String> models,
            @RequestParam(value = "targetDir", required = false) String targetDir) throws IOException {
        return handleExportFolder(models, targetDir);
    }

    @PostMapping("/sync-standalone")
    public Result<ExportFolderResult> syncStandalone() throws IOException {
        return Result.ok(exportService.syncWorkspaceAsStandaloneProject());
    }

    private Result<ExportFolderResult> handleExportFolder(List<String> models, String targetDir) throws IOException {
        ExportPlan plan = exportService.createPlan(models, ExportFlavor.SOURCE);
        Path customTarget = (targetDir != null && !targetDir.isBlank())
                ? Paths.get(targetDir).toAbsolutePath().normalize()
                : null;
        return Result.ok(exportService.materializeSourceProject(plan, customTarget));
    }
}
