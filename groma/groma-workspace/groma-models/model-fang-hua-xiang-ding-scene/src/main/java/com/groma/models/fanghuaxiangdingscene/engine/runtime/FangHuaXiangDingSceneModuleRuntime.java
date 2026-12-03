package com.groma.models.fanghuaxiangdingscene.engine.runtime;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaModuleRuntime.ManualStartDescriptor;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.engine.context.Scene1WorldContext;
import com.groma.models.fanghuaxiangdingscene.engine.process.FileServiceFileExistsProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.FileServiceFileInitProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.FileServiceIsFileEmptyProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.FileServiceReadFileLineByLineProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.FileServiceReadTextContentProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.FileTypeFileExistsProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.FileTypeFileInitProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.FileTypeIsEmptyFileProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.FileTypeReadTextContentProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.ProcessCatalog;
import com.groma.models.fanghuaxiangdingscene.engine.process.Scene10FaBuZuoYeProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.Scene11ShouLiTaskProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.Scene12GenerateChuPingProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.Scene12GenerateQingKuangJudgeProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.Scene13GenerateBingDuiBiCandidatePlanProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.Scene13QueRenPingJiaProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.Scene14GenerateJueXinBaoGaoProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.SessionRecordManagerCreateSessionRecordProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.SessionRecordManagerGenerateHuiHuaShuJuProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask;
import com.groma.models.fanghuaxiangdingscene.engine.process.SessionRecordManagerWanChengSessionRecordProcessTask;
import com.groma.models.fanghuaxiangdingscene.model.entity.FileInfoEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.FileServiceEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.FileTypeEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.GeoPointEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.GeoRegionEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.GeoRouteEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.PlanEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.Scene1Entity;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordManagerEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.api.ZuoYeTaskReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;

/**
 * 模型「防化想定场景」运行时入口（模型编码 fang-hua-xiang-ding-scene，版本 11）：事件接线、默认启动、场景沙盒与过程工厂
 */
public final class FangHuaXiangDingSceneModuleRuntime implements GromaModuleRuntime {
    public static final String MODEL_CODE = "fang-hua-xiang-ding-scene";

    public static final String MODEL_VERSION = "11";

    public static final String MODEL_LABEL = "防化想定场景";

    public static final String MODEL_ID = "nXOcF2B10siHnXgNBkF";

    private final GromaTriggerTable triggerTable = new GromaTriggerTable();

    public FangHuaXiangDingSceneModuleRuntime() {
        GromaTriggerTable table = this.triggerTable;
        registerWiringShard0(table);
        registerWiringShard1(table);
    }

    /**
     * 接线登记分片 0（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard0(GromaTriggerTable table) {
        // 默认启动：文件类型 创建后启动「文件初始化」
        table.onDefaultStart("FileType", java.util.List.of(), this::start1, "文件初始化");
        // 默认启动：会话记录管理 创建后启动「生成会话数据」
        table.onDefaultStart("SessionRecordManager", java.util.List.of(), this::start2, "生成会话数据");
        // invocation 文件初始化：文件类型.路径 [v] →「文件初始化」
        table.onEvent("FileType", "abc7c313392342d8bb2f1a44ef593248", "v", "", null, java.util.List.of(), java.util.List.of(), this::start3, "文件初始化");
        // invocation 生成会话数据：会话记录.会话状态 [v] →「生成会话数据」
        table.onEvent("SessionRecord", "APWoyq35X3ROHPp7gog", "v", "", null, java.util.List.of("HB4BxtwNKAQjMAbRUc6"), java.util.List.of(), this::start4, "生成会话数据");
        // invocation 生成会话数据：会话记录管理.HN1HfxHFTeWtf2DaAC9 [v] →「生成会话数据」
        table.onEvent("SessionRecordManager", "HN1HfxHFTeWtf2DaAC9", "v", "", null, java.util.List.of(), java.util.List.of(), this::start5, "生成会话数据");
        // invocation 生成会话数据：会话记录.生成过程内容 [v] →「生成会话数据」
        table.onEvent("SessionRecord", "GtVtGaYYRq1fhgudc5w", "v", "", null, java.util.List.of("HB4BxtwNKAQjMAbRUc6"), java.util.List.of(), this::start6, "生成会话数据");
        // 手动启动点：「判断文件是否存在」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断是否为空文件」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「读取文本内容」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「进入会话生成状态」（类型 会话记录管理；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「创建会话记录」（类型 会话记录管理；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「更新会话过程内容」（类型 会话记录管理；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「完成会话记录」（类型 会话记录管理；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否存在」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「逐行读取文件内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否为空」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 1（9 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard1(GromaTriggerTable table) {
        // 手动启动点：「文件初始化」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「读取文本内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「0-发布作业」（类型 场景1；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「1-受理任务」（类型 场景1；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「2-生成情况判断」（类型 场景1；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「3-生成并对比候选方案」（类型 场景1；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「4-生成决心报告」（类型 场景1；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「2-生成初评」（类型 场景1；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「3-确认评价」（类型 场景1；无事件触发线与默认启动，供 startManually 外部干预）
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
     * 过程「生成会话数据」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after2(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            SessionRecordManagerGenerateHuiHuaShuJuProcessTask task) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        // 输出影响回写：本对象.会话数据 ← 过程「生成会话数据」的输出 会话数据
        contextEntity.setHuiHuaShuJu(task.getHuiHuaShuJu(), c);
    }

    /**
     * 接线启动器：启动过程「生成会话数据」，成功后执行调用点上的后置动作
     */
    private void start2(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        SessionRecordManagerGenerateHuiHuaShuJuProcessTask task = new SessionRecordManagerGenerateHuiHuaShuJuProcessTask(c, hostEntity, contextEntity.getSessionRecordList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after2(c, context, host, task));
        c.launch(task);
    }

    /**
     * 接线启动器：启动过程「文件初始化」
     */
    private void start3(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        c.launch(new FileTypeFileInitProcessTask(c, hostEntity));
    }

    /**
     * 过程「生成会话数据」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after4(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            SessionRecordManagerGenerateHuiHuaShuJuProcessTask task) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        // 输出影响回写：本对象.会话数据 ← 过程「生成会话数据」的输出 会话数据
        contextEntity.setHuiHuaShuJu(task.getHuiHuaShuJu(), c);
    }

    /**
     * 接线启动器：启动过程「生成会话数据」，成功后执行调用点上的后置动作
     */
    private void start4(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        SessionRecordManagerGenerateHuiHuaShuJuProcessTask task = new SessionRecordManagerGenerateHuiHuaShuJuProcessTask(c, hostEntity, contextEntity.getSessionRecordList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after4(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「生成会话数据」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after5(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            SessionRecordManagerGenerateHuiHuaShuJuProcessTask task) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        // 输出影响回写：本对象.会话数据 ← 过程「生成会话数据」的输出 会话数据
        contextEntity.setHuiHuaShuJu(task.getHuiHuaShuJu(), c);
    }

    /**
     * 接线启动器：启动过程「生成会话数据」，成功后执行调用点上的后置动作
     */
    private void start5(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        SessionRecordManagerGenerateHuiHuaShuJuProcessTask task = new SessionRecordManagerGenerateHuiHuaShuJuProcessTask(c, hostEntity, contextEntity.getSessionRecordList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after5(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「生成会话数据」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after6(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            SessionRecordManagerGenerateHuiHuaShuJuProcessTask task) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        // 输出影响回写：本对象.会话数据 ← 过程「生成会话数据」的输出 会话数据
        contextEntity.setHuiHuaShuJu(task.getHuiHuaShuJu(), c);
    }

    /**
     * 接线启动器：启动过程「生成会话数据」，成功后执行调用点上的后置动作
     */
    private void start6(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        SessionRecordManagerGenerateHuiHuaShuJuProcessTask task = new SessionRecordManagerGenerateHuiHuaShuJuProcessTask(c, hostEntity, contextEntity.getSessionRecordList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after6(c, context, host, task));
        c.launch(task);
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual7(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeFileExistsProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「判断是否为空文件」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual8(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeIsEmptyFileProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual9(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeReadTextContentProcessTask(c, hostEntity, "");
    }

    /**
     * 手动启动过程「进入会话生成状态」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual10(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        return new SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask(c, hostEntity, null);
    }

    /**
     * 手动启动过程「创建会话记录」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual11(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        return new SessionRecordManagerCreateSessionRecordProcessTask(c, hostEntity, overrides != null && overrides.get("问题") != null ? GromaValues.toText(overrides.get("问题")) : "", null);
    }

    /**
     * 手动启动过程「更新会话过程内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual12(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        return new SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask(c, hostEntity, null, overrides != null && overrides.get("生成过程内容") != null ? GromaValues.toText(overrides.get("生成过程内容")) : "");
    }

    /**
     * 手动启动过程「完成会话记录」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual13(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        return new SessionRecordManagerWanChengSessionRecordProcessTask(c, hostEntity, null, overrides != null && overrides.get("生成结果内容") != null ? GromaValues.toText(overrides.get("生成结果内容")) : "");
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual14(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileExistsProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「逐行读取文件内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual15(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadFileLineByLineProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", 0L, "");
    }

    /**
     * 手动启动过程「判断文件是否为空」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual16(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceIsFileEmptyProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「文件初始化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual17(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileInitProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, null, "");
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual18(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadTextContentProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, "");
    }

    /**
     * 手动启动「0-发布作业」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after19(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            Scene10FaBuZuoYeProcessTask task) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        // 输出影响回写：实例作业任务 ← 过程「0-发布作业」的输出 作业任务
        ;
    }

    /**
     * 手动启动过程「0-发布作业」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual19(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        Scene1Entity hostEntity = (Scene1Entity) host;
        Scene10FaBuZuoYeProcessTask task = new Scene10FaBuZuoYeProcessTask(c, hostEntity, null);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after19(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「1-受理任务」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after20(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            Scene11ShouLiTaskProcessTask task) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        // 生成：本对象.作业
        contextEntity.setZuoYe(c.spawn(new ZuoYeEntity(c.nextInstanceId("ZuoYe"))), c);
    }

    /**
     * 手动启动过程「1-受理任务」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual20(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        Scene1Entity hostEntity = (Scene1Entity) host;
        Scene11ShouLiTaskProcessTask task = new Scene11ShouLiTaskProcessTask(c, hostEntity, overrides != null && overrides.get("作业任务") != null ? (ZuoYeTaskReadOnly) overrides.get("作业任务") : ((ZuoYeTaskEntity) c.namedInstance("d914ee3376304d19bba33ebf87b83d3e")));
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after20(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「2-生成情况判断」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after21(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            Scene12GenerateQingKuangJudgeProcessTask task) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        // 输出影响回写：本对象.作业 ← 过程「2-生成情况判断」的输出 作业
        contextEntity.setZuoYe(task.getZuoYe(), c);
        // 输出影响回写：本对象.分析过程 ← 过程「2-生成情况判断」的输出 分析结果
        contextEntity.setAnalyzeProcedure(task.getAnalyzeResult(), c);
    }

    /**
     * 手动启动过程「2-生成情况判断」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual21(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        Scene1Entity hostEntity = (Scene1Entity) host;
        Scene12GenerateQingKuangJudgeProcessTask task = new Scene12GenerateQingKuangJudgeProcessTask(c, hostEntity, overrides != null && overrides.get("作业") != null ? (ZuoYeEntity) overrides.get("作业") : contextEntity.getZuoYe(), overrides != null && overrides.get("学生补充") != null ? GromaValues.toText(overrides.get("学生补充")) : contextEntity.getXueShengBuChong(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after21(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「3-生成并对比候选方案」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after22(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            Scene13GenerateBingDuiBiCandidatePlanProcessTask task) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        // 输出影响回写：本对象.作业 ← 过程「3-生成并对比候选方案」的输出 作业
        contextEntity.setZuoYe(task.getZuoYe(), c);
        // 输出影响回写：本对象.分析过程2 ← 过程「3-生成并对比候选方案」的输出 分析过程
        contextEntity.setAnalyzeProcedure2(task.getAnalyzeProcedure(), c);
    }

    /**
     * 手动启动过程「3-生成并对比候选方案」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual22(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        Scene1Entity hostEntity = (Scene1Entity) host;
        Scene13GenerateBingDuiBiCandidatePlanProcessTask task = new Scene13GenerateBingDuiBiCandidatePlanProcessTask(c, hostEntity, overrides != null && overrides.get("作业") != null ? (ZuoYeEntity) overrides.get("作业") : contextEntity.getZuoYe(), "", overrides != null && overrides.get("学生补充") != null ? GromaValues.toText(overrides.get("学生补充")) : contextEntity.getXueShengBuChong2());
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after22(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「4-生成决心报告」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after23(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            Scene14GenerateJueXinBaoGaoProcessTask task) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        // 输出影响回写：本对象.作业 ← 过程「4-生成决心报告」的输出 作业
        contextEntity.setZuoYe(task.getZuoYe(), c);
        // 输出影响回写：本对象.分析过程3 ← 过程「4-生成决心报告」的输出 分析过程
        contextEntity.setAnalyzeProcedure3(task.getAnalyzeProcedure(), c);
    }

    /**
     * 手动启动过程「4-生成决心报告」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual23(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        Scene1Entity hostEntity = (Scene1Entity) host;
        Scene14GenerateJueXinBaoGaoProcessTask task = new Scene14GenerateJueXinBaoGaoProcessTask(c, hostEntity, overrides != null && overrides.get("作业") != null ? (ZuoYeEntity) overrides.get("作业") : contextEntity.getZuoYe(), "", overrides != null && overrides.get("学生补充") != null ? GromaValues.toText(overrides.get("学生补充")) : contextEntity.getXueShengBuChong3());
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after23(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「2-生成初评」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after24(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            Scene12GenerateChuPingProcessTask task) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        // 输出影响回写：本对象.本次批改作业 ← 过程「2-生成初评」的输出 作业
        contextEntity.setThisTimePiGaiZuoYe(task.getZuoYe(), c);
    }

    /**
     * 手动启动过程「2-生成初评」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual24(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        Scene1Entity hostEntity = (Scene1Entity) host;
        Scene12GenerateChuPingProcessTask task = new Scene12GenerateChuPingProcessTask(c, hostEntity, overrides != null && overrides.get("作业") != null ? (ZuoYeEntity) overrides.get("作业") : contextEntity.getThisTimePiGaiZuoYe());
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after24(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「3-确认评价」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after25(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            Scene13QueRenPingJiaProcessTask task) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        // 输出影响回写：本对象.本次批改作业 ← 过程「3-确认评价」的输出 作业
        contextEntity.setThisTimePiGaiZuoYe(task.getZuoYe(), c);
    }

    /**
     * 手动启动过程「3-确认评价」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual25(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        Scene1Entity hostEntity = (Scene1Entity) host;
        Scene13QueRenPingJiaProcessTask task = new Scene13QueRenPingJiaProcessTask(c, hostEntity, overrides != null && overrides.get("作业") != null ? (ZuoYeEntity) overrides.get("作业") : contextEntity.getThisTimePiGaiZuoYe());
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after25(c, context, host, task));
        return task;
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
        return List.of(new GromaModuleRuntime.SceneDescriptor("scene1", "场景1", "方圆运行场景：场景1", "f7b78c9d420c4e6e8bd6d9341cce68d6"));
    }

    @Override
    public GromaWorldContext createSession(String sceneCode, String sessionId, long startEpochMs,
            long finalStepMs, long seed, Map<String, Object> initialOverrides) {
        switch (sceneCode) {
            case "scene1" -> {
                return new Scene1WorldContext(this, sessionId, startEpochMs, finalStepMs, seed, initialOverrides);
            }
            default -> throw new IllegalArgumentException("SCENE_NOT_FOUND: 场景不存在 " + sceneCode);
        }
    }

    @Override
    public BaseSimEntity newEntity(String typeCode, String instanceId) {
        switch (typeCode) {
            case "ZuoYe" -> {
                return new ZuoYeEntity(instanceId);
            }
            case "GeoRoute" -> {
                return new GeoRouteEntity(instanceId);
            }
            case "Plan" -> {
                return new PlanEntity(instanceId);
            }
            case "FileType" -> {
                return new FileTypeEntity(instanceId);
            }
            case "SessionRecordManager" -> {
                return new SessionRecordManagerEntity(instanceId);
            }
            case "GeoRegion" -> {
                return new GeoRegionEntity(instanceId);
            }
            case "FileService" -> {
                return new FileServiceEntity(instanceId);
            }
            case "SessionRecord" -> {
                return new SessionRecordEntity(instanceId);
            }
            case "GeoPoint" -> {
                return new GeoPointEntity(instanceId);
            }
            case "ZuoYeTask" -> {
                return new ZuoYeTaskEntity(instanceId);
            }
            case "FileInfo" -> {
                return new FileInfoEntity(instanceId);
            }
            case "Scene1" -> {
                return new Scene1Entity(instanceId);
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
        if ("ent:EFeyXDvj4puZt8LdOy7".equals(defKey) && context instanceof SessionRecordManagerEntity) {
            task.setCompletionHook(() -> after2(ctx, context, host, (SessionRecordManagerGenerateHuiHuaShuJuProcessTask) task));
            return;
        }
        if ("ent:1c50e8f7b5f84ec69425dba97135c393".equals(defKey) && context instanceof Scene1Entity) {
            task.setCompletionHook(() -> after19(ctx, context, host, (Scene10FaBuZuoYeProcessTask) task));
            return;
        }
        if ("ent:7721b25cc12e4977aae4d5249bfeb6b5".equals(defKey) && context instanceof Scene1Entity) {
            task.setCompletionHook(() -> after20(ctx, context, host, (Scene11ShouLiTaskProcessTask) task));
            return;
        }
        if ("dv:designView_7654c06056f0458bad2bd4f609c9f963".equals(defKey) && context instanceof Scene1Entity) {
            task.setCompletionHook(() -> after21(ctx, context, host, (Scene12GenerateQingKuangJudgeProcessTask) task));
            return;
        }
        if ("dv:designView_bca94bbd0d8f4c628696b8690d808545".equals(defKey) && context instanceof Scene1Entity) {
            task.setCompletionHook(() -> after22(ctx, context, host, (Scene13GenerateBingDuiBiCandidatePlanProcessTask) task));
            return;
        }
        if ("dv:designView_199a63cdb99d4480bb3d41e79367ab3b".equals(defKey) && context instanceof Scene1Entity) {
            task.setCompletionHook(() -> after23(ctx, context, host, (Scene14GenerateJueXinBaoGaoProcessTask) task));
            return;
        }
        if ("dv:designView_83fcb2979ade449c9e00ea75b1747092".equals(defKey) && context instanceof Scene1Entity) {
            task.setCompletionHook(() -> after24(ctx, context, host, (Scene12GenerateChuPingProcessTask) task));
            return;
        }
        if ("ent:8b5b74cb07d347c885c4431091b6f286".equals(defKey) && context instanceof Scene1Entity) {
            task.setCompletionHook(() -> after25(ctx, context, host, (Scene13QueRenPingJiaProcessTask) task));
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
        return List.of(new GromaModuleRuntime.ManualStartDescriptor("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3", "判断文件是否存在", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_218a29d6cd004955b234ad6b1bafc7b6", "判断是否为空文件", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_80233ba35326427aa7886a6ec6051604", "读取文本内容", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_M7PYtPA5TuUnQiganWc", "进入会话生成状态", "SessionRecordManager", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_dMG548nZJSfTse7clhb", "创建会话记录", "SessionRecordManager", List.of("问题")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_2RVCCtB2TWy5LlOxdhf", "更新会话过程内容", "SessionRecordManager", List.of("生成过程内容")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_KXaQVB1TuGnUL8K6QjW", "完成会话记录", "SessionRecordManager", List.of("生成结果内容")), new GromaModuleRuntime.ManualStartDescriptor("ent:rxdnGDCWlbpOGBwd3RG", "判断文件是否存在", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:R4yssk5cauVoZXGtqkM", "逐行读取文件内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:IeK32FL7HMYxvSd4PnP", "判断文件是否为空", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:Ne04mUfbnKpBEjTlARK", "文件初始化", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:3UULlXsUgqgKXOiinlG", "读取文本内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:1c50e8f7b5f84ec69425dba97135c393", "0-发布作业", "Scene1", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:7721b25cc12e4977aae4d5249bfeb6b5", "1-受理任务", "Scene1", List.of("作业任务")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_7654c06056f0458bad2bd4f609c9f963", "2-生成情况判断", "Scene1", List.of("作业", "学生补充")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_bca94bbd0d8f4c628696b8690d808545", "3-生成并对比候选方案", "Scene1", List.of("作业", "学生补充")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_199a63cdb99d4480bb3d41e79367ab3b", "4-生成决心报告", "Scene1", List.of("作业", "学生补充")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_83fcb2979ade449c9e00ea75b1747092", "2-生成初评", "Scene1", List.of("作业")), new GromaModuleRuntime.ManualStartDescriptor("ent:8b5b74cb07d347c885c4431091b6f286", "3-确认评价", "Scene1", List.of("作业")));
    }

    /**
     * 手动启动过程：宿主按类型校验，成员路径经 resolveHost 解析；未注册的键返回 null
     */
    @Override
    public GromaProcessTask startManually(String defKey, GromaWorldContext ctx, BaseSimEntity host,
            Map<String, Object> argOverrides) {
        if ("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual7(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_218a29d6cd004955b234ad6b1bafc7b6".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual8(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_80233ba35326427aa7886a6ec6051604".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual9(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_M7PYtPA5TuUnQiganWc".equals(defKey) && host instanceof SessionRecordManagerEntity) {
            SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) host;
            return startManual10(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_dMG548nZJSfTse7clhb".equals(defKey) && host instanceof SessionRecordManagerEntity) {
            SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) host;
            return startManual11(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_2RVCCtB2TWy5LlOxdhf".equals(defKey) && host instanceof SessionRecordManagerEntity) {
            SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) host;
            return startManual12(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_KXaQVB1TuGnUL8K6QjW".equals(defKey) && host instanceof SessionRecordManagerEntity) {
            SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) host;
            return startManual13(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:rxdnGDCWlbpOGBwd3RG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual14(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:R4yssk5cauVoZXGtqkM".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual15(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:IeK32FL7HMYxvSd4PnP".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual16(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Ne04mUfbnKpBEjTlARK".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual17(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:3UULlXsUgqgKXOiinlG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual18(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:1c50e8f7b5f84ec69425dba97135c393".equals(defKey) && host instanceof Scene1Entity) {
            Scene1Entity contextEntity = (Scene1Entity) host;
            return startManual19(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:7721b25cc12e4977aae4d5249bfeb6b5".equals(defKey) && host instanceof Scene1Entity) {
            Scene1Entity contextEntity = (Scene1Entity) host;
            return startManual20(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_7654c06056f0458bad2bd4f609c9f963".equals(defKey) && host instanceof Scene1Entity) {
            Scene1Entity contextEntity = (Scene1Entity) host;
            return startManual21(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_bca94bbd0d8f4c628696b8690d808545".equals(defKey) && host instanceof Scene1Entity) {
            Scene1Entity contextEntity = (Scene1Entity) host;
            return startManual22(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_199a63cdb99d4480bb3d41e79367ab3b".equals(defKey) && host instanceof Scene1Entity) {
            Scene1Entity contextEntity = (Scene1Entity) host;
            return startManual23(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_83fcb2979ade449c9e00ea75b1747092".equals(defKey) && host instanceof Scene1Entity) {
            Scene1Entity contextEntity = (Scene1Entity) host;
            return startManual24(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:8b5b74cb07d347c885c4431091b6f286".equals(defKey) && host instanceof Scene1Entity) {
            Scene1Entity contextEntity = (Scene1Entity) host;
            return startManual25(ctx, contextEntity, contextEntity, argOverrides);
        }
        return null;
    }
}
