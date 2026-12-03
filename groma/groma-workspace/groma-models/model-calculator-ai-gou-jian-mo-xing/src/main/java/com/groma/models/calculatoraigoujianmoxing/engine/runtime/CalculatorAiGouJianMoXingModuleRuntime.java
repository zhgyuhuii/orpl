package com.groma.models.calculatoraigoujianmoxing.engine.runtime;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaModuleRuntime.ManualStartDescriptor;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.engine.context.CalculatorZongHeCeShiWorldContext;
import com.groma.models.calculatoraigoujianmoxing.engine.context.ChengFaCeShiWorldContext;
import com.groma.models.calculatoraigoujianmoxing.engine.context.ChuFaCeShiWorldContext;
import com.groma.models.calculatoraigoujianmoxing.engine.context.JiaFaCeShiWorldContext;
import com.groma.models.calculatoraigoujianmoxing.engine.context.JianFaCeShiWorldContext;
import com.groma.models.calculatoraigoujianmoxing.engine.process.CalculatorChengFaProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.CalculatorChuFaProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.CalculatorJiaFaProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.CalculatorJianFaProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.FileServiceFileExistsProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.FileServiceFileInitProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.FileServiceIsFileEmptyProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.FileServiceReadFileLineByLineProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.FileServiceReadTextContentProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.FileTypeFileExistsProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.FileTypeFileInitProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.FileTypeIsEmptyFileProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.FileTypeReadTextContentProcessTask;
import com.groma.models.calculatoraigoujianmoxing.engine.process.ProcessCatalog;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorZongHeCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.ChengFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.ChuFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileInfoEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileServiceEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileTypeEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.GeoPointEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.GeoRegionEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.GeoRouteEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.JiaFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.JianFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;

/**
 * 模型「计算器AI构建模型」运行时入口（模型编码 calculator-ai-gou-jian-mo-xing，版本 14）：事件接线、默认启动、场景沙盒与过程工厂
 */
public final class CalculatorAiGouJianMoXingModuleRuntime implements GromaModuleRuntime {
    public static final String MODEL_CODE = "calculator-ai-gou-jian-mo-xing";

    public static final String MODEL_VERSION = "14";

    public static final String MODEL_LABEL = "计算器AI构建模型";

    public static final String MODEL_ID = "lit99re8W6oVj2Kaysd";

    private final GromaTriggerTable triggerTable = new GromaTriggerTable();

    public CalculatorAiGouJianMoXingModuleRuntime() {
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
        // 默认启动：计算器综合测试 创建后启动「加法」
        table.onDefaultStart("CalculatorZongHeCeShi", java.util.List.of("6f74a0a9e0ce4d50995a54d74d8e943a"), this::start2, "加法");
        // 默认启动：加法测试 创建后启动「加法」
        table.onDefaultStart("JiaFaCeShi", java.util.List.of("32a7dbcac6bf4f478423f89ec6ea22c1"), this::start3, "加法");
        // 默认启动：减法测试 创建后启动「减法」
        table.onDefaultStart("JianFaCeShi", java.util.List.of("465098b6fa7c428ba42b6e52056c0c50"), this::start4, "减法");
        // 默认启动：乘法测试 创建后启动「乘法」
        table.onDefaultStart("ChengFaCeShi", java.util.List.of("bb66d1254e944e34b6b0c66d685e43e5"), this::start5, "乘法");
        // 默认启动：除法测试 创建后启动「除法」
        table.onDefaultStart("ChuFaCeShi", java.util.List.of("663eb0d98390474392d5f16aed6b4095"), this::start6, "除法");
        // invocation 文件初始化：文件类型.路径 [v] →「文件初始化」
        table.onEvent("FileType", "abc7c313392342d8bb2f1a44ef593248", "v", "", null, java.util.List.of(), java.util.List.of(), this::start7, "文件初始化");
        // 手动启动点：「判断文件是否存在」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断是否为空文件」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「读取文本内容」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否存在」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「逐行读取文件内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否为空」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「文件初始化」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「读取文本内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「减法」（类型 计算器；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 1（11 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard1(GromaTriggerTable table) {
        // 手动启动点：「除法」（类型 计算器；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「乘法」（类型 计算器；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「加法」（类型 计算器；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「加法」（类型 计算器综合测试；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「减法」（类型 计算器综合测试；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「乘法」（类型 计算器综合测试；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「除法」（类型 计算器综合测试；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「加法」（类型 加法测试；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「减法」（类型 减法测试；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「乘法」（类型 乘法测试；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「除法」（类型 除法测试；无事件触发线与默认启动，供 startManually 外部干预）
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
     * 过程「加法」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after2(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            CalculatorJiaFaProcessTask task) {
        CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) context;
        // 输出影响回写：本对象.计算器实例.最新结果 ← 过程「加法」的输出 结果
        contextEntity.getCalculatorShiLi().setZuiNewResult(task.getResult(), c);
    }

    /**
     * 接线启动器：启动过程「加法」，成功后执行调用点上的后置动作
     */
    private void start2(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        CalculatorJiaFaProcessTask task = new CalculatorJiaFaProcessTask(c, hostEntity, contextEntity.getCeShiBianLiang().getBianLiangA(), contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after2(c, context, host, task));
        c.launch(task);
    }

    /**
     * 接线启动器：启动过程「加法」
     */
    private void start3(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        JiaFaCeShiEntity contextEntity = (JiaFaCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        c.launch(new CalculatorJiaFaProcessTask(c, hostEntity, contextEntity.getCeShiBianLiang().getBianLiangA(), contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D));
    }

    /**
     * 接线启动器：启动过程「减法」
     */
    private void start4(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        JianFaCeShiEntity contextEntity = (JianFaCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        c.launch(new CalculatorJianFaProcessTask(c, hostEntity, contextEntity.getCeShiBianLiang().getBianLiangA(), contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D));
    }

    /**
     * 接线启动器：启动过程「乘法」
     */
    private void start5(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ChengFaCeShiEntity contextEntity = (ChengFaCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        c.launch(new CalculatorChengFaProcessTask(c, hostEntity, contextEntity.getCeShiBianLiang().getBianLiangA(), contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D));
    }

    /**
     * 接线启动器：启动过程「除法」
     */
    private void start6(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ChuFaCeShiEntity contextEntity = (ChuFaCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        c.launch(new CalculatorChuFaProcessTask(c, hostEntity, contextEntity.getCeShiBianLiang().getBianLiangA(), contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D));
    }

    /**
     * 接线启动器：启动过程「文件初始化」
     */
    private void start7(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        c.launch(new FileTypeFileInitProcessTask(c, hostEntity));
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual8(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeFileExistsProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「判断是否为空文件」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual9(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeIsEmptyFileProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual10(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeReadTextContentProcessTask(c, hostEntity, "");
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual11(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileExistsProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「逐行读取文件内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual12(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadFileLineByLineProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", 0L, "");
    }

    /**
     * 手动启动过程「判断文件是否为空」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual13(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceIsFileEmptyProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「文件初始化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual14(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileInitProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, null, "");
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual15(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadTextContentProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, "");
    }

    /**
     * 手动启动过程「减法」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual16(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        CalculatorEntity contextEntity = (CalculatorEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        return new CalculatorJianFaProcessTask(c, hostEntity, overrides != null && overrides.get("数a") != null ? GromaValues.toDouble(overrides.get("数a")) : 0.0D, overrides != null && overrides.get("数b") != null ? GromaValues.toDouble(overrides.get("数b")) : 0.0D, 0.0D);
    }

    /**
     * 手动启动过程「除法」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual17(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        CalculatorEntity contextEntity = (CalculatorEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        return new CalculatorChuFaProcessTask(c, hostEntity, overrides != null && overrides.get("数a") != null ? GromaValues.toDouble(overrides.get("数a")) : 0.0D, overrides != null && overrides.get("数b") != null ? GromaValues.toDouble(overrides.get("数b")) : 0.0D, 0.0D);
    }

    /**
     * 手动启动过程「乘法」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual18(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        CalculatorEntity contextEntity = (CalculatorEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        return new CalculatorChengFaProcessTask(c, hostEntity, overrides != null && overrides.get("数a") != null ? GromaValues.toDouble(overrides.get("数a")) : 0.0D, overrides != null && overrides.get("数b") != null ? GromaValues.toDouble(overrides.get("数b")) : 0.0D, 0.0D);
    }

    /**
     * 手动启动过程「加法」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual19(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        CalculatorEntity contextEntity = (CalculatorEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        return new CalculatorJiaFaProcessTask(c, hostEntity, overrides != null && overrides.get("数a") != null ? GromaValues.toDouble(overrides.get("数a")) : 0.0D, overrides != null && overrides.get("数b") != null ? GromaValues.toDouble(overrides.get("数b")) : 0.0D, 0.0D);
    }

    /**
     * 手动启动「加法」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after20(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            CalculatorJiaFaProcessTask task) {
        CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) context;
        // 输出影响回写：本对象.计算器实例.最新结果 ← 过程「加法」的输出 结果
        contextEntity.getCalculatorShiLi().setZuiNewResult(task.getResult(), c);
    }

    /**
     * 手动启动过程「加法」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual20(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        CalculatorJiaFaProcessTask task = new CalculatorJiaFaProcessTask(c, hostEntity, overrides != null && overrides.get("数a") != null ? GromaValues.toDouble(overrides.get("数a")) : contextEntity.getCeShiBianLiang().getBianLiangA(), overrides != null && overrides.get("数b") != null ? GromaValues.toDouble(overrides.get("数b")) : contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after20(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「减法」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after21(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            CalculatorJianFaProcessTask task) {
        CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) context;
        // 输出影响回写：本对象.计算器实例.最新结果 ← 过程「减法」的输出 结果
        contextEntity.getCalculatorShiLi().setZuiNewResult(task.getResult(), c);
    }

    /**
     * 手动启动过程「减法」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual21(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        CalculatorJianFaProcessTask task = new CalculatorJianFaProcessTask(c, hostEntity, overrides != null && overrides.get("数a") != null ? GromaValues.toDouble(overrides.get("数a")) : contextEntity.getCeShiBianLiang().getBianLiangA(), overrides != null && overrides.get("数b") != null ? GromaValues.toDouble(overrides.get("数b")) : contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after21(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「乘法」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after22(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            CalculatorChengFaProcessTask task) {
        CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) context;
        // 输出影响回写：本对象.计算器实例.最新结果 ← 过程「乘法」的输出 结果
        contextEntity.getCalculatorShiLi().setZuiNewResult(task.getResult(), c);
    }

    /**
     * 手动启动过程「乘法」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual22(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        CalculatorChengFaProcessTask task = new CalculatorChengFaProcessTask(c, hostEntity, overrides != null && overrides.get("数a") != null ? GromaValues.toDouble(overrides.get("数a")) : contextEntity.getCeShiBianLiang().getBianLiangA(), overrides != null && overrides.get("数b") != null ? GromaValues.toDouble(overrides.get("数b")) : contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after22(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「除法」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after23(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            CalculatorChuFaProcessTask task) {
        CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) context;
        // 输出影响回写：本对象.计算器实例.最新结果 ← 过程「除法」的输出 结果
        contextEntity.getCalculatorShiLi().setZuiNewResult(task.getResult(), c);
    }

    /**
     * 手动启动过程「除法」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual23(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        CalculatorChuFaProcessTask task = new CalculatorChuFaProcessTask(c, hostEntity, overrides != null && overrides.get("数a") != null ? GromaValues.toDouble(overrides.get("数a")) : contextEntity.getCeShiBianLiang().getBianLiangA(), overrides != null && overrides.get("数b") != null ? GromaValues.toDouble(overrides.get("数b")) : contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after23(c, context, host, task));
        return task;
    }

    /**
     * 手动启动过程「加法」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual24(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        JiaFaCeShiEntity contextEntity = (JiaFaCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        return new CalculatorJiaFaProcessTask(c, hostEntity, overrides != null && overrides.get("数a") != null ? GromaValues.toDouble(overrides.get("数a")) : contextEntity.getCeShiBianLiang().getBianLiangA(), overrides != null && overrides.get("数b") != null ? GromaValues.toDouble(overrides.get("数b")) : contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D);
    }

    /**
     * 手动启动过程「减法」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual25(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        JianFaCeShiEntity contextEntity = (JianFaCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        return new CalculatorJianFaProcessTask(c, hostEntity, overrides != null && overrides.get("数a") != null ? GromaValues.toDouble(overrides.get("数a")) : contextEntity.getCeShiBianLiang().getBianLiangA(), overrides != null && overrides.get("数b") != null ? GromaValues.toDouble(overrides.get("数b")) : contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D);
    }

    /**
     * 手动启动过程「乘法」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual26(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ChengFaCeShiEntity contextEntity = (ChengFaCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        return new CalculatorChengFaProcessTask(c, hostEntity, overrides != null && overrides.get("数a") != null ? GromaValues.toDouble(overrides.get("数a")) : contextEntity.getCeShiBianLiang().getBianLiangA(), overrides != null && overrides.get("数b") != null ? GromaValues.toDouble(overrides.get("数b")) : contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D);
    }

    /**
     * 手动启动过程「除法」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual27(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ChuFaCeShiEntity contextEntity = (ChuFaCeShiEntity) context;
        CalculatorEntity hostEntity = (CalculatorEntity) host;
        return new CalculatorChuFaProcessTask(c, hostEntity, overrides != null && overrides.get("数a") != null ? GromaValues.toDouble(overrides.get("数a")) : contextEntity.getCeShiBianLiang().getBianLiangA(), overrides != null && overrides.get("数b") != null ? GromaValues.toDouble(overrides.get("数b")) : contextEntity.getCeShiBianLiang().getBianLiangB(), 0.0D);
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
        return List.of(new GromaModuleRuntime.SceneDescriptor("calculatorZongHeCeShi", "计算器综合测试", "方圆运行场景：计算器综合测试", "6ghDhaPWyvThzNYY1vI"), new GromaModuleRuntime.SceneDescriptor("jiaFaCeShi", "加法测试", "方圆运行场景：加法测试", "cf53997833864da090fd4fb004ae4bb1"), new GromaModuleRuntime.SceneDescriptor("jianFaCeShi", "减法测试", "方圆运行场景：减法测试", "5406f05de0d145c4b3fb07f5c2ebd623"), new GromaModuleRuntime.SceneDescriptor("chengFaCeShi", "乘法测试", "方圆运行场景：乘法测试", "b9d1e90c419240e382f989f4b0ebed10"), new GromaModuleRuntime.SceneDescriptor("chuFaCeShi", "除法测试", "方圆运行场景：除法测试", "9e8f6d62f88d4b3ab496b078913e7d78"));
    }

    @Override
    public GromaWorldContext createSession(String sceneCode, String sessionId, long startEpochMs,
            long finalStepMs, long seed, Map<String, Object> initialOverrides) {
        switch (sceneCode) {
            case "calculatorZongHeCeShi" -> {
                return new CalculatorZongHeCeShiWorldContext(this, sessionId, startEpochMs, finalStepMs, seed, initialOverrides);
            }
            case "jiaFaCeShi" -> {
                return new JiaFaCeShiWorldContext(this, sessionId, startEpochMs, finalStepMs, seed, initialOverrides);
            }
            case "jianFaCeShi" -> {
                return new JianFaCeShiWorldContext(this, sessionId, startEpochMs, finalStepMs, seed, initialOverrides);
            }
            case "chengFaCeShi" -> {
                return new ChengFaCeShiWorldContext(this, sessionId, startEpochMs, finalStepMs, seed, initialOverrides);
            }
            case "chuFaCeShi" -> {
                return new ChuFaCeShiWorldContext(this, sessionId, startEpochMs, finalStepMs, seed, initialOverrides);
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
            case "Calculator" -> {
                return new CalculatorEntity(instanceId);
            }
            case "YunSuanBianLiang" -> {
                return new YunSuanBianLiangEntity(instanceId);
            }
            case "FileInfo" -> {
                return new FileInfoEntity(instanceId);
            }
            case "CalculatorZongHeCeShi" -> {
                return new CalculatorZongHeCeShiEntity(instanceId);
            }
            case "JiaFaCeShi" -> {
                return new JiaFaCeShiEntity(instanceId);
            }
            case "JianFaCeShi" -> {
                return new JianFaCeShiEntity(instanceId);
            }
            case "ChengFaCeShi" -> {
                return new ChengFaCeShiEntity(instanceId);
            }
            case "ChuFaCeShi" -> {
                return new ChuFaCeShiEntity(instanceId);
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
        if ("dv:designView_4c8bd1ad75294873b3113facd4b3c736".equals(defKey) && context instanceof CalculatorZongHeCeShiEntity) {
            task.setCompletionHook(() -> after2(ctx, context, host, (CalculatorJiaFaProcessTask) task));
            return;
        }
        if ("dv:designView_1c5812ff5f834a69833cd3ffea2a85b6".equals(defKey) && context instanceof CalculatorZongHeCeShiEntity) {
            task.setCompletionHook(() -> after21(ctx, context, host, (CalculatorJianFaProcessTask) task));
            return;
        }
        if ("dv:designView_a0de65429c74405688deaf04f9037add".equals(defKey) && context instanceof CalculatorZongHeCeShiEntity) {
            task.setCompletionHook(() -> after22(ctx, context, host, (CalculatorChengFaProcessTask) task));
            return;
        }
        if ("dv:designView_53369738b3f749809bc8a43f3db69b1a".equals(defKey) && context instanceof CalculatorZongHeCeShiEntity) {
            task.setCompletionHook(() -> after23(ctx, context, host, (CalculatorChuFaProcessTask) task));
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
        return List.of(new GromaModuleRuntime.ManualStartDescriptor("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3", "判断文件是否存在", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_218a29d6cd004955b234ad6b1bafc7b6", "判断是否为空文件", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_80233ba35326427aa7886a6ec6051604", "读取文本内容", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:rxdnGDCWlbpOGBwd3RG", "判断文件是否存在", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:R4yssk5cauVoZXGtqkM", "逐行读取文件内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:IeK32FL7HMYxvSd4PnP", "判断文件是否为空", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:Ne04mUfbnKpBEjTlARK", "文件初始化", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:3UULlXsUgqgKXOiinlG", "读取文本内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_1c5812ff5f834a69833cd3ffea2a85b6", "减法", "Calculator", List.of("数a", "数b")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_53369738b3f749809bc8a43f3db69b1a", "除法", "Calculator", List.of("数a", "数b")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_a0de65429c74405688deaf04f9037add", "乘法", "Calculator", List.of("数a", "数b")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_4c8bd1ad75294873b3113facd4b3c736", "加法", "Calculator", List.of("数a", "数b")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_4c8bd1ad75294873b3113facd4b3c736", "加法", "CalculatorZongHeCeShi", List.of("数a", "数b")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_1c5812ff5f834a69833cd3ffea2a85b6", "减法", "CalculatorZongHeCeShi", List.of("数a", "数b")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_a0de65429c74405688deaf04f9037add", "乘法", "CalculatorZongHeCeShi", List.of("数a", "数b")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_53369738b3f749809bc8a43f3db69b1a", "除法", "CalculatorZongHeCeShi", List.of("数a", "数b")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_4c8bd1ad75294873b3113facd4b3c736", "加法", "JiaFaCeShi", List.of("数a", "数b")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_1c5812ff5f834a69833cd3ffea2a85b6", "减法", "JianFaCeShi", List.of("数a", "数b")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_a0de65429c74405688deaf04f9037add", "乘法", "ChengFaCeShi", List.of("数a", "数b")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_53369738b3f749809bc8a43f3db69b1a", "除法", "ChuFaCeShi", List.of("数a", "数b")));
    }

    /**
     * 手动启动过程：宿主按类型校验，成员路径经 resolveHost 解析；未注册的键返回 null
     */
    @Override
    public GromaProcessTask startManually(String defKey, GromaWorldContext ctx, BaseSimEntity host,
            Map<String, Object> argOverrides) {
        if ("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual8(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_218a29d6cd004955b234ad6b1bafc7b6".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual9(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_80233ba35326427aa7886a6ec6051604".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual10(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:rxdnGDCWlbpOGBwd3RG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual11(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:R4yssk5cauVoZXGtqkM".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual12(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:IeK32FL7HMYxvSd4PnP".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual13(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Ne04mUfbnKpBEjTlARK".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual14(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:3UULlXsUgqgKXOiinlG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual15(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_1c5812ff5f834a69833cd3ffea2a85b6".equals(defKey) && host instanceof CalculatorEntity) {
            CalculatorEntity contextEntity = (CalculatorEntity) host;
            return startManual16(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_53369738b3f749809bc8a43f3db69b1a".equals(defKey) && host instanceof CalculatorEntity) {
            CalculatorEntity contextEntity = (CalculatorEntity) host;
            return startManual17(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_a0de65429c74405688deaf04f9037add".equals(defKey) && host instanceof CalculatorEntity) {
            CalculatorEntity contextEntity = (CalculatorEntity) host;
            return startManual18(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_4c8bd1ad75294873b3113facd4b3c736".equals(defKey) && host instanceof CalculatorEntity) {
            CalculatorEntity contextEntity = (CalculatorEntity) host;
            return startManual19(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_4c8bd1ad75294873b3113facd4b3c736".equals(defKey) && host instanceof CalculatorZongHeCeShiEntity) {
            CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("6f74a0a9e0ce4d50995a54d74d8e943a"));
            return hostEntity == null ? null : startManual20(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_1c5812ff5f834a69833cd3ffea2a85b6".equals(defKey) && host instanceof CalculatorZongHeCeShiEntity) {
            CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("6f74a0a9e0ce4d50995a54d74d8e943a"));
            return hostEntity == null ? null : startManual21(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_a0de65429c74405688deaf04f9037add".equals(defKey) && host instanceof CalculatorZongHeCeShiEntity) {
            CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("6f74a0a9e0ce4d50995a54d74d8e943a"));
            return hostEntity == null ? null : startManual22(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_53369738b3f749809bc8a43f3db69b1a".equals(defKey) && host instanceof CalculatorZongHeCeShiEntity) {
            CalculatorZongHeCeShiEntity contextEntity = (CalculatorZongHeCeShiEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("6f74a0a9e0ce4d50995a54d74d8e943a"));
            return hostEntity == null ? null : startManual23(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_4c8bd1ad75294873b3113facd4b3c736".equals(defKey) && host instanceof JiaFaCeShiEntity) {
            JiaFaCeShiEntity contextEntity = (JiaFaCeShiEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("32a7dbcac6bf4f478423f89ec6ea22c1"));
            return hostEntity == null ? null : startManual24(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_1c5812ff5f834a69833cd3ffea2a85b6".equals(defKey) && host instanceof JianFaCeShiEntity) {
            JianFaCeShiEntity contextEntity = (JianFaCeShiEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("465098b6fa7c428ba42b6e52056c0c50"));
            return hostEntity == null ? null : startManual25(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_a0de65429c74405688deaf04f9037add".equals(defKey) && host instanceof ChengFaCeShiEntity) {
            ChengFaCeShiEntity contextEntity = (ChengFaCeShiEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("bb66d1254e944e34b6b0c66d685e43e5"));
            return hostEntity == null ? null : startManual26(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_53369738b3f749809bc8a43f3db69b1a".equals(defKey) && host instanceof ChuFaCeShiEntity) {
            ChuFaCeShiEntity contextEntity = (ChuFaCeShiEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("663eb0d98390474392d5f16aed6b4095"));
            return hostEntity == null ? null : startManual27(ctx, contextEntity, hostEntity, argOverrides);
        }
        return null;
    }
}
