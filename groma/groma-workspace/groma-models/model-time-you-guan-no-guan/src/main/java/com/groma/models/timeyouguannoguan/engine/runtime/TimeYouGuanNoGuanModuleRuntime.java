package com.groma.models.timeyouguannoguan.engine.runtime;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaModuleRuntime.ManualStartDescriptor;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.timeyouguannoguan.engine.context.DefaultSceneWorldContext;
import com.groma.models.timeyouguannoguan.engine.process.DefaultSceneSuanZiProcedureProcessTask;
import com.groma.models.timeyouguannoguan.engine.process.DefaultSceneTimeYouGuanProcedureProcessTask;
import com.groma.models.timeyouguannoguan.engine.process.FileServiceFileExistsProcessTask;
import com.groma.models.timeyouguannoguan.engine.process.FileServiceFileInitProcessTask;
import com.groma.models.timeyouguannoguan.engine.process.FileServiceIsFileEmptyProcessTask;
import com.groma.models.timeyouguannoguan.engine.process.FileServiceReadFileLineByLineProcessTask;
import com.groma.models.timeyouguannoguan.engine.process.FileServiceReadTextContentProcessTask;
import com.groma.models.timeyouguannoguan.engine.process.FileTypeFileExistsProcessTask;
import com.groma.models.timeyouguannoguan.engine.process.FileTypeFileInitProcessTask;
import com.groma.models.timeyouguannoguan.engine.process.FileTypeIsEmptyFileProcessTask;
import com.groma.models.timeyouguannoguan.engine.process.FileTypeReadTextContentProcessTask;
import com.groma.models.timeyouguannoguan.engine.process.ProcessCatalog;
import com.groma.models.timeyouguannoguan.model.entity.DefaultSceneEntity;
import com.groma.models.timeyouguannoguan.model.entity.FileInfoEntity;
import com.groma.models.timeyouguannoguan.model.entity.FileServiceEntity;
import com.groma.models.timeyouguannoguan.model.entity.FileTypeEntity;
import com.groma.models.timeyouguannoguan.model.entity.GeoPointEntity;
import com.groma.models.timeyouguannoguan.model.entity.GeoRegionEntity;
import com.groma.models.timeyouguannoguan.model.entity.GeoRouteEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;

/**
 * 模型「时间有关无关」运行时入口（模型编码 time-you-guan-no-guan，版本 3）：事件接线、默认启动、场景沙盒与过程工厂
 */
public final class TimeYouGuanNoGuanModuleRuntime implements GromaModuleRuntime {
    public static final String MODEL_CODE = "time-you-guan-no-guan";

    public static final String MODEL_VERSION = "3";

    public static final String MODEL_LABEL = "时间有关无关";

    public static final String MODEL_ID = "kJlg4YCtXvsESu1I9vj";

    private final GromaTriggerTable triggerTable = new GromaTriggerTable();

    public TimeYouGuanNoGuanModuleRuntime() {
        GromaTriggerTable table = this.triggerTable;
        registerWiringShard0(table);
    }

    /**
     * 接线登记分片 0（12 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard0(GromaTriggerTable table) {
        // 默认启动：文件类型 创建后启动「文件初始化」
        table.onDefaultStart("FileType", java.util.List.of(), this::start1, "文件初始化");
        // invocation 文件初始化：文件类型.路径 [v] →「文件初始化」
        table.onEvent("FileType", "abc7c313392342d8bb2f1a44ef593248", "v", "", null, java.util.List.of(), java.util.List.of(), this::start2, "文件初始化");
        // consumption 时间有关过程：默认场景.文本1 [a] →「时间有关过程」
        table.onEvent("DefaultScene", "c4020ffa71cd4207af33e1546e5f1ad1", "a", "", null, java.util.List.of(), java.util.List.of(), this::start3, "时间有关过程");
        // consumption 算子过程：默认场景.文本1 [v] →「算子过程」
        table.onEvent("DefaultScene", "c4020ffa71cd4207af33e1546e5f1ad1", "v", "", null, java.util.List.of(), java.util.List.of(), this::start4, "算子过程");
        // 手动启动点：「判断文件是否存在」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断是否为空文件」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「读取文本内容」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否存在」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「逐行读取文件内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否为空」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「文件初始化」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「读取文本内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线启动器：启动过程「文件初始化」
     */
    private void start1(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        c.launch(new FileTypeFileInitProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「文件初始化」
     */
    private void start2(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        c.launch(new FileTypeFileInitProcessTask(c, hostEntity));
    }

    /**
     * 过程「时间有关过程」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after3(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            DefaultSceneTimeYouGuanProcedureProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 消耗：本对象.文本1
        contextEntity.setText1("", c);
    }

    /**
     * 接线启动器：启动过程「时间有关过程」，成功后执行调用点上的后置动作
     */
    private void start3(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        DefaultSceneEntity hostEntity = (DefaultSceneEntity) host;
        DefaultSceneTimeYouGuanProcedureProcessTask task = new DefaultSceneTimeYouGuanProcedureProcessTask(c, hostEntity);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after3(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「算子过程」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after4(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            DefaultSceneSuanZiProcedureProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 消耗：本对象.文本1
        contextEntity.setText1("", c);
    }

    /**
     * 接线启动器：启动过程「算子过程」，成功后执行调用点上的后置动作
     */
    private void start4(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        DefaultSceneEntity hostEntity = (DefaultSceneEntity) host;
        DefaultSceneSuanZiProcedureProcessTask task = new DefaultSceneSuanZiProcedureProcessTask(c, hostEntity);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after4(c, context, host, task));
        c.launch(task);
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual5(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeFileExistsProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「判断是否为空文件」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual6(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeIsEmptyFileProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual7(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeReadTextContentProcessTask(c, hostEntity, "");
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual8(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileExistsProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「逐行读取文件内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual9(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadFileLineByLineProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", 0L, "");
    }

    /**
     * 手动启动过程「判断文件是否为空」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual10(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceIsFileEmptyProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「文件初始化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual11(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileInitProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, null, "");
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual12(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadTextContentProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, "");
    }

    @Override
    public String modelCode() {
        return MODEL_CODE;
    }

    @Override
    public String modelVersion() {
        return MODEL_VERSION;
    }

    @Override
    public String modelLabel() {
        return MODEL_LABEL;
    }

    @Override
    public String modelId() {
        return MODEL_ID;
    }

    @Override
    public long defaultStepMs() {
        return 1000L;
    }

    @Override
    public GromaTriggerTable triggerTable() {
        return this.triggerTable;
    }

    @Override
    public List<GromaModuleRuntime.SceneDescriptor> scenes() {
        return List.of(new GromaModuleRuntime.SceneDescriptor("defaultScene", "默认场景", "方圆运行场景：默认场景", "JERevRDeQAIXE5xb41k"));
    }

    @Override
    public GromaWorldContext createSession(String sceneCode, String sessionId, long startEpochMs,
            long finalStepMs, long seed, Map<String, Object> initialOverrides) {
        switch (sceneCode) {
            case "defaultScene" -> {
                return new DefaultSceneWorldContext(this, sessionId, startEpochMs, finalStepMs, seed, initialOverrides);
            }
            default -> throw new IllegalArgumentException("SCENE_NOT_FOUND: 场景不存在 " + sceneCode);
        }
    }

    @Override
    public BaseSimEntity newEntity(String typeCode, String instanceId) {
        switch (typeCode) {
            case "GeoRoute" -> {
                return new GeoRouteEntity(instanceId);
            }
            case "FileType" -> {
                return new FileTypeEntity(instanceId);
            }
            case "GeoRegion" -> {
                return new GeoRegionEntity(instanceId);
            }
            case "FileService" -> {
                return new FileServiceEntity(instanceId);
            }
            case "GeoPoint" -> {
                return new GeoPointEntity(instanceId);
            }
            case "FileInfo" -> {
                return new FileInfoEntity(instanceId);
            }
            case "DefaultScene" -> {
                return new DefaultSceneEntity(instanceId);
            }
            default -> { return null; }
        }
    }

    @Override
    public GromaProcessTask newProcess(String defKey, GromaWorldContext ctx, BaseSimEntity host,
            Map<String, Object> args) {
        return ProcessCatalog.newTask(defKey, ctx, host, args);
    }

    /**
     * 按定义键与接线上下文类型重挂输出影响回写钩子（存档续跑专用）
     */
    @Override
    public void reattachWiringHook(String defKey, GromaWorldContext ctx, BaseSimEntity context,
            BaseSimEntity host, GromaProcessTask task) {
        if ("ent:16ecb89b42db4243a0a4bf6e5b66bb01".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after3(ctx, context, host, (DefaultSceneTimeYouGuanProcedureProcessTask) task));
            return;
        }
        if ("ent:84b91ffcbdcf4cbc982b2e384d52872e".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after4(ctx, context, host, (DefaultSceneSuanZiProcedureProcessTask) task));
            return;
        }
        // 无输出影响接线或非接线启动（手动/子过程）的过程不需要回写钩子

    }

    @Override
    public List<GromaModuleRuntime.TypeDescriptor> types() {
        return ProcessCatalog.TYPES;
    }

    @Override
    public List<GromaModuleRuntime.ProcessDescriptor> processes() {
        return ProcessCatalog.PROCESSES;
    }

    @Override
    public String indexMarkdown() {
        try (java.io.InputStream in = com.groma.base.engine.GromaModuleRuntime.class
                .getResourceAsStream("/META-INF/groma/GROMA_MODEL_INDEX.md")) {
            return in == null ? "" : new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
        } catch (java.io.IOException ex) {
            return "";
        }
    }

    /**
     * 全部手动启动点（供宿主 / MCP 发现与校验）
     */
    @Override
    public List<GromaModuleRuntime.ManualStartDescriptor> manualStarts() {
        return List.of(new GromaModuleRuntime.ManualStartDescriptor("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3", "判断文件是否存在", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_218a29d6cd004955b234ad6b1bafc7b6", "判断是否为空文件", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_80233ba35326427aa7886a6ec6051604", "读取文本内容", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:rxdnGDCWlbpOGBwd3RG", "判断文件是否存在", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:R4yssk5cauVoZXGtqkM", "逐行读取文件内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:IeK32FL7HMYxvSd4PnP", "判断文件是否为空", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:Ne04mUfbnKpBEjTlARK", "文件初始化", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:3UULlXsUgqgKXOiinlG", "读取文本内容", "FileService", List.of("路径/标识")));
    }

    /**
     * 手动启动过程：宿主按类型校验，成员路径经 resolveHost 解析；未注册的键返回 null
     */
    @Override
    public GromaProcessTask startManually(String defKey, GromaWorldContext ctx, BaseSimEntity host,
            Map<String, Object> argOverrides) {
        if ("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual5(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_218a29d6cd004955b234ad6b1bafc7b6".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual6(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_80233ba35326427aa7886a6ec6051604".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual7(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:rxdnGDCWlbpOGBwd3RG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual8(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:R4yssk5cauVoZXGtqkM".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual9(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:IeK32FL7HMYxvSd4PnP".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual10(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Ne04mUfbnKpBEjTlARK".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual11(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:3UULlXsUgqgKXOiinlG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual12(ctx, contextEntity, contextEntity, argOverrides);
        }
        return null;
    }
}
