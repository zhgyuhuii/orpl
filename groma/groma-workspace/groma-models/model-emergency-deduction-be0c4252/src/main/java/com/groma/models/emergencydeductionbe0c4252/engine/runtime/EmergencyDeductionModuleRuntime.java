package com.groma.models.emergencydeductionbe0c4252.engine.runtime;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaModuleRuntime.ManualStartDescriptor;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.context.Scene1WorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.context.ThreeStationTwoSectionWaterloggingYuTrainRunningWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.AreaRainfallCatchmentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.AreaSurfaceDrainProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.AreaWaterloggingChangeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.DaYinDaYinProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.FileServiceFileExistsProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.FileServiceFileInitProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.FileServiceIsFileEmptyProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.FileServiceReadFileLineByLineProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.FileServiceReadTextContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.FileTypeFileExistsProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.FileTypeFileInitProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.FileTypeIsEmptyFileProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.FileTypeReadTextContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.MetroSectionSectionDrainProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.MetroSectionStationSectionFlowExchangeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.MetroSectionWaterloggingChangeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.PlanExecutorExecutePlanProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.PlanGeneratorComputeDisposalTimeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.PlanGeneratorFormCandidateResponsePlanProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ProcessCatalog;
import com.groma.models.emergencydeductionbe0c4252.engine.process.RainfallRainfallProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.Scene1ProcedureMember1ProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShiJianQiangZhuanHuanJsonProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiStationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShuiBengDiaoYunAnPaiXuanZeTargetSectionProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ShuiBengDiaoYunAnPaiXuanZeTargetStationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationAreaStationFlowExchangeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationStationDrainProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.StationWaterloggingChangeProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainArriveZhanDianProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainDepartProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainEnterStationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainFaCheZhunBeiProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainJinRuSectionProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainSectionRunProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainStoppedAtStationProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.AreaEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.AreaYuStationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.DaYinEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.DisposalPlanEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.FileInfoEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.FileServiceEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.FileTypeEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.GeoPointEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.GeoRegionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.GeoRouteEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithSectionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithStationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroLineEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.PlanExecutorEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.PlanGeneratorEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.RainfallEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.RainfallYuAreaEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.Scene1Entity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuStationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuYiDongShuiBengEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianQiangEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationYuYiDongShuiBengEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.YiDongShuiBengEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.SectionYuTrainReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.StationYuTrainReadOnly;
import com.groma.models.emergencydeductionbe0c4252.utils.ConditionJudgeUtil;
import java.lang.Double;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;

/**
 * 模型「应急决策推演-关联」运行时入口（模型编码 emergency-deduction-be0c4252，版本 20）：事件接线、默认启动、场景沙盒与过程工厂
 */
public final class EmergencyDeductionModuleRuntime implements GromaModuleRuntime {
    public static final String MODEL_CODE = "emergency-deduction-be0c4252";

    public static final String MODEL_VERSION = "20";

    public static final String MODEL_LABEL = "应急决策推演-关联";

    public static final String MODEL_ID = "gIh2MQtjW2me1gm9GZi";

    private final GromaTriggerTable triggerTable = new GromaTriggerTable();

    public EmergencyDeductionModuleRuntime() {
        GromaTriggerTable table = this.triggerTable;
        registerWiringShard0(table);
        registerWiringShard1(table);
        registerWiringShard2(table);
    }

    /**
     * 接线登记分片 0（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard0(GromaTriggerTable table) {
        // 默认启动：文件类型 创建后启动「文件初始化」
        table.onDefaultStart("FileType", java.util.List.of(), this::start1, "文件初始化");
        // 默认启动：三站两区间积水与列车运行 创建后启动「列车进入线路」
        table.onDefaultStart("ThreeStationTwoSectionWaterloggingYuTrainRunning", java.util.List.of(), this::start2, "列车进入线路");
        // 默认启动：场景1 创建后启动「过程成员1」
        table.onDefaultStart("Scene1", java.util.List.of(), this::start3, "过程成员1");
        // invocation 调运水泵至车站：水泵调运安排.目标车站 [ra] →「调运水泵至车站」
        table.onEvent("ShuiBengDiaoYunAnPai", "05a5af6230d6496cae649fba4f80594b", "ra", "", null, java.util.List.of(), java.util.List.of(), this::start4, "调运水泵至车站");
        // invocation 调运水泵至车站：水泵调运安排.目标车站 [rv] →「调运水泵至车站」
        table.onEvent("ShuiBengDiaoYunAnPai", "05a5af6230d6496cae649fba4f80594b", "rv", "", null, java.util.List.of(), java.util.List.of(), this::start5, "调运水泵至车站");
        // invocation 调运水泵至区间：水泵调运安排.目标区间 [ra] →「调运水泵至区间」
        table.onEvent("ShuiBengDiaoYunAnPai", "3a938a0b4dc748e4af6847adce0785e7", "ra", "", null, java.util.List.of(), java.util.List.of(), this::start6, "调运水泵至区间");
        // invocation 调运水泵至区间：水泵调运安排.目标区间 [rv] →「调运水泵至区间」
        table.onEvent("ShuiBengDiaoYunAnPai", "3a938a0b4dc748e4af6847adce0785e7", "rv", "", null, java.util.List.of(), java.util.List.of(), this::start7, "调运水泵至区间");
        // invocation 文件初始化：文件类型.路径 [v] →「文件初始化」
        table.onEvent("FileType", "abc7c313392342d8bb2f1a44ef593248", "v", "", null, java.util.List.of(), java.util.List.of(), this::start8, "文件初始化");
        // condition 地表排水：区域.积水状态 [sa] →「地表排水」
        table.onEvent("Area", "2MnZtKLl7hv7vWobgOq", "sa", "积水", null, java.util.List.of(), java.util.List.of(), this::start9, "地表排水");
        // condition 区间排水：地铁区间.区间水泵状态 [sa] →「区间排水」
        table.onEvent("MetroSection", "e551c890312141bbb17001a0a2f059d9", "sa", "开启", null, java.util.List.of(), java.util.List.of(), this::start10, "区间排水");
        // condition 车站排水：车站.车站水泵状态 [sa] →「车站排水」
        table.onEvent("Station", "526466e85a624dd1b73ed27ea3faadf4", "sa", "开启", null, java.util.List.of(), java.util.List.of(), this::start11, "车站排水");
        // invocation 转换JSON：事件.事件链接 [v] →「转换JSON」
        table.onEvent("ShiJian", "rh15oM5LYVPZeGoW9Wa", "v", "", null, java.util.List.of("2lUpWEmvVKNwLdXIW0y"), java.util.List.of(), this::start12, "转换JSON");
        // invocation 转换JSON：事件墙.e04a0fbcd596498d8718a15e1469eca4 [a] →「转换JSON」
        table.onEvent("ShiJianQiang", "e04a0fbcd596498d8718a15e1469eca4", "a", "", null, java.util.List.of(), java.util.List.of(), this::start13, "转换JSON");
        // invocation 转换JSON：事件.时间 [v] →「转换JSON」
        table.onEvent("ShiJian", "WehqsYqK7ROuCh9WPg2", "v", "", null, java.util.List.of("2lUpWEmvVKNwLdXIW0y"), java.util.List.of(), this::start14, "转换JSON");
        // invocation 转换JSON：事件.事件级别 [v] →「转换JSON」
        table.onEvent("ShiJian", "e36IPqDgafCsXGZCn4I", "v", "", null, java.util.List.of("2lUpWEmvVKNwLdXIW0y"), java.util.List.of(), this::start15, "转换JSON");
        // invocation 转换JSON：事件.事件内容 [v] →「转换JSON」
        table.onEvent("ShiJian", "DE0tPmPlGlspbgbSDOq", "v", "", null, java.util.List.of("2lUpWEmvVKNwLdXIW0y"), java.util.List.of(), this::start16, "转换JSON");
    }

    /**
     * 接线登记分片 1（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard1(GromaTriggerTable table) {
        // invocation 转换JSON：事件.事件图片 [v] →「转换JSON」
        table.onEvent("ShiJian", "UvnKkHK4lFZ87MEyxIs", "v", "", null, java.util.List.of("2lUpWEmvVKNwLdXIW0y"), java.util.List.of(), this::start17, "转换JSON");
        // invocation 转换JSON：事件墙.W8GfNYyUBXxynzsX7p6 [v] →「转换JSON」
        table.onEvent("ShiJianQiang", "W8GfNYyUBXxynzsX7p6", "v", "", null, java.util.List.of("kQGUVyRtJNNkZCKKTSe"), java.util.List.of(), this::start18, "转换JSON");
        // invocation 列车折返：线路与列车.是否到达终点站 [v] →「列车折返」
        table.onEvent("LineWithTrain", "e9548241557e44f3902139d38efa5578", "v", "", ConditionJudgeUtil::judge19, java.util.List.of("83b3540b562748a4abd500a56c2cb1ef"), java.util.List.of(), this::start19, "列车折返");
        // 手动启动点：「降雨」（类型 降雨；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「选择目标车站」（类型 水泵调运安排；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「选择目标区间」（类型 水泵调运安排；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「打印」（类型 打印；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否存在」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断是否为空文件」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「读取文本内容」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「积水变化」（类型 区域；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「降雨汇水」（类型 区域；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否存在」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「逐行读取文件内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否为空」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「文件初始化」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 2（15 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard2(GromaTriggerTable table) {
        // 手动启动点：「读取文本内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「计算处置时间」（类型 方案生成器；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「形成备选响应方案」（类型 方案生成器；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「执行方案」（类型 方案执行器；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「停站」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「离站」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「进站」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「发车准备」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「区间行驶」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「到达站点」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「进入区间」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「车站与区间水流交换」（类型 地铁区间；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「积水变化」（类型 地铁区间；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「积水变化」（类型 车站；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「区域与站内水流交换」（类型 车站；无事件触发线与默认启动，供 startManually 外部干预）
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
     * 过程「列车进入线路」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after2(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineProcessTask task) {
        ThreeStationTwoSectionWaterloggingYuTrainRunningEntity contextEntity = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) context;
        // 输出影响回写：本对象.线路与列车 ← 过程「列车进入线路」的输出 线路与列车
        contextEntity.setLineWithTrain(task.getLineWithTrain(), c);
    }

    /**
     * 接线启动器：启动过程「列车进入线路」，成功后执行调用点上的后置动作
     */
    private void start2(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ThreeStationTwoSectionWaterloggingYuTrainRunningEntity contextEntity = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) context;
        ThreeStationTwoSectionWaterloggingYuTrainRunningEntity hostEntity = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) host;
        ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineProcessTask task = new ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineProcessTask(c, hostEntity, null);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after2(c, context, host, task));
        c.launch(task);
    }

    /**
     * 接线启动器：启动过程「过程成员1」
     */
    private void start3(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        Scene1Entity contextEntity = (Scene1Entity) context;
        Scene1Entity hostEntity = (Scene1Entity) host;
        c.launch(new Scene1ProcedureMember1ProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「调运水泵至车站」
     */
    private void start4(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) context;
        ShuiBengDiaoYunAnPaiEntity hostEntity = (ShuiBengDiaoYunAnPaiEntity) host;
        c.launch(new ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiStationProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「调运水泵至车站」
     */
    private void start5(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) context;
        ShuiBengDiaoYunAnPaiEntity hostEntity = (ShuiBengDiaoYunAnPaiEntity) host;
        c.launch(new ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiStationProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「调运水泵至区间」
     */
    private void start6(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) context;
        ShuiBengDiaoYunAnPaiEntity hostEntity = (ShuiBengDiaoYunAnPaiEntity) host;
        c.launch(new ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「调运水泵至区间」
     */
    private void start7(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) context;
        ShuiBengDiaoYunAnPaiEntity hostEntity = (ShuiBengDiaoYunAnPaiEntity) host;
        c.launch(new ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「文件初始化」
     */
    private void start8(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        c.launch(new FileTypeFileInitProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「地表排水」
     */
    private void start9(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        AreaEntity contextEntity = (AreaEntity) context;
        AreaEntity hostEntity = (AreaEntity) host;
        c.launch(new AreaSurfaceDrainProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「区间排水」
     */
    private void start10(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        MetroSectionEntity contextEntity = (MetroSectionEntity) context;
        MetroSectionEntity hostEntity = (MetroSectionEntity) host;
        c.launch(new MetroSectionSectionDrainProcessTask(c, hostEntity, contextEntity.getRatedDrainCapacity()));
    }

    /**
     * 接线启动器：启动过程「车站排水」
     */
    private void start11(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        StationEntity contextEntity = (StationEntity) context;
        StationEntity hostEntity = (StationEntity) host;
        c.launch(new StationStationDrainProcessTask(c, hostEntity, contextEntity.getRatedDrainCapacity()));
    }

    /**
     * 过程「转换JSON」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after12(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ShiJianQiangZhuanHuanJsonProcessTask task) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        // 输出影响回写：本对象.事件墙信息 ← 过程「转换JSON」的输出 文本
        contextEntity.setShiJianQiangInfo(task.getText(), c);
    }

    /**
     * 接线启动器：启动过程「转换JSON」，成功后执行调用点上的后置动作
     */
    private void start12(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        ShiJianQiangEntity hostEntity = (ShiJianQiangEntity) host;
        ShiJianQiangZhuanHuanJsonProcessTask task = new ShiJianQiangZhuanHuanJsonProcessTask(c, hostEntity, contextEntity.getShiJianList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after12(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「转换JSON」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after13(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ShiJianQiangZhuanHuanJsonProcessTask task) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        // 输出影响回写：本对象.事件墙信息 ← 过程「转换JSON」的输出 文本
        contextEntity.setShiJianQiangInfo(task.getText(), c);
    }

    /**
     * 接线启动器：启动过程「转换JSON」，成功后执行调用点上的后置动作
     */
    private void start13(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        ShiJianQiangEntity hostEntity = (ShiJianQiangEntity) host;
        ShiJianQiangZhuanHuanJsonProcessTask task = new ShiJianQiangZhuanHuanJsonProcessTask(c, hostEntity, contextEntity.getShiJianList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after13(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「转换JSON」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after14(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ShiJianQiangZhuanHuanJsonProcessTask task) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        // 输出影响回写：本对象.事件墙信息 ← 过程「转换JSON」的输出 文本
        contextEntity.setShiJianQiangInfo(task.getText(), c);
    }

    /**
     * 接线启动器：启动过程「转换JSON」，成功后执行调用点上的后置动作
     */
    private void start14(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        ShiJianQiangEntity hostEntity = (ShiJianQiangEntity) host;
        ShiJianQiangZhuanHuanJsonProcessTask task = new ShiJianQiangZhuanHuanJsonProcessTask(c, hostEntity, contextEntity.getShiJianList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after14(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「转换JSON」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after15(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ShiJianQiangZhuanHuanJsonProcessTask task) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        // 输出影响回写：本对象.事件墙信息 ← 过程「转换JSON」的输出 文本
        contextEntity.setShiJianQiangInfo(task.getText(), c);
    }

    /**
     * 接线启动器：启动过程「转换JSON」，成功后执行调用点上的后置动作
     */
    private void start15(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        ShiJianQiangEntity hostEntity = (ShiJianQiangEntity) host;
        ShiJianQiangZhuanHuanJsonProcessTask task = new ShiJianQiangZhuanHuanJsonProcessTask(c, hostEntity, contextEntity.getShiJianList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after15(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「转换JSON」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after16(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ShiJianQiangZhuanHuanJsonProcessTask task) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        // 输出影响回写：本对象.事件墙信息 ← 过程「转换JSON」的输出 文本
        contextEntity.setShiJianQiangInfo(task.getText(), c);
    }

    /**
     * 接线启动器：启动过程「转换JSON」，成功后执行调用点上的后置动作
     */
    private void start16(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        ShiJianQiangEntity hostEntity = (ShiJianQiangEntity) host;
        ShiJianQiangZhuanHuanJsonProcessTask task = new ShiJianQiangZhuanHuanJsonProcessTask(c, hostEntity, contextEntity.getShiJianList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after16(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「转换JSON」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after17(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ShiJianQiangZhuanHuanJsonProcessTask task) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        // 输出影响回写：本对象.事件墙信息 ← 过程「转换JSON」的输出 文本
        contextEntity.setShiJianQiangInfo(task.getText(), c);
    }

    /**
     * 接线启动器：启动过程「转换JSON」，成功后执行调用点上的后置动作
     */
    private void start17(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        ShiJianQiangEntity hostEntity = (ShiJianQiangEntity) host;
        ShiJianQiangZhuanHuanJsonProcessTask task = new ShiJianQiangZhuanHuanJsonProcessTask(c, hostEntity, contextEntity.getShiJianList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after17(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「转换JSON」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after18(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ShiJianQiangZhuanHuanJsonProcessTask task) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        // 输出影响回写：本对象.事件墙信息 ← 过程「转换JSON」的输出 文本
        contextEntity.setShiJianQiangInfo(task.getText(), c);
    }

    /**
     * 接线启动器：启动过程「转换JSON」，成功后执行调用点上的后置动作
     */
    private void start18(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        ShiJianQiangEntity hostEntity = (ShiJianQiangEntity) host;
        ShiJianQiangZhuanHuanJsonProcessTask task = new ShiJianQiangZhuanHuanJsonProcessTask(c, hostEntity, contextEntity.getShiJianList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after18(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「列车折返」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after19(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackProcessTask task) {
        ThreeStationTwoSectionWaterloggingYuTrainRunningEntity contextEntity = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) context;
        // 输出影响回写：本对象.线路与列车 ← 过程「列车折返」的输出 当前运行关联
        contextEntity.setLineWithTrain(task.getCurrentRunningRelation(), c);
    }

    /**
     * 接线启动器：启动过程「列车折返」，成功后执行调用点上的后置动作
     */
    private void start19(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ThreeStationTwoSectionWaterloggingYuTrainRunningEntity contextEntity = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) context;
        ThreeStationTwoSectionWaterloggingYuTrainRunningEntity hostEntity = (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) host;
        ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackProcessTask task = new ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackProcessTask(c, hostEntity, contextEntity.getLineWithTrain());
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after19(c, context, host, task));
        c.launch(task);
    }

    /**
     * 手动启动过程「降雨」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual20(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        RainfallEntity contextEntity = (RainfallEntity) context;
        RainfallEntity hostEntity = (RainfallEntity) host;
        return new RainfallRainfallProcessTask(c, hostEntity, overrides != null && overrides.get("雨量序列") != null ? (Map<Long, Double>) overrides.get("雨量序列") : new java.util.LinkedHashMap<>(16), 0.0D, 0.0D);
    }

    /**
     * 手动启动过程「选择目标车站」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual21(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) context;
        ShuiBengDiaoYunAnPaiEntity hostEntity = (ShuiBengDiaoYunAnPaiEntity) host;
        return new ShuiBengDiaoYunAnPaiXuanZeTargetStationProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「选择目标区间」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual22(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) context;
        ShuiBengDiaoYunAnPaiEntity hostEntity = (ShuiBengDiaoYunAnPaiEntity) host;
        return new ShuiBengDiaoYunAnPaiXuanZeTargetSectionProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「打印」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual23(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DaYinEntity contextEntity = (DaYinEntity) context;
        DaYinEntity hostEntity = (DaYinEntity) host;
        return new DaYinDaYinProcessTask(c, hostEntity, overrides != null && overrides.get("输入内容") != null ? GromaValues.toText(overrides.get("输入内容")) : "");
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual24(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeFileExistsProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「判断是否为空文件」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual25(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeIsEmptyFileProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual26(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeReadTextContentProcessTask(c, hostEntity, "");
    }

    /**
     * 手动启动过程「积水变化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual27(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AreaEntity contextEntity = (AreaEntity) context;
        AreaEntity hostEntity = (AreaEntity) host;
        return new AreaWaterloggingChangeProcessTask(c, hostEntity, overrides != null && overrides.get("水量变化值") != null ? GromaValues.toDouble(overrides.get("水量变化值")) : 0.0D);
    }

    /**
     * 手动启动过程「降雨汇水」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual28(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AreaEntity contextEntity = (AreaEntity) context;
        AreaEntity hostEntity = (AreaEntity) host;
        return new AreaRainfallCatchmentProcessTask(c, hostEntity, overrides != null && overrides.get("当前雨强") != null ? GromaValues.toDouble(overrides.get("当前雨强")) : 0.0D, 0.0D, 0.0D);
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual29(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileExistsProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「逐行读取文件内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual30(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadFileLineByLineProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", 0L, "");
    }

    /**
     * 手动启动过程「判断文件是否为空」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual31(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceIsFileEmptyProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「文件初始化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual32(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileInitProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, null, "");
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual33(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadTextContentProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, "");
    }

    /**
     * 手动启动过程「计算处置时间」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual34(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        PlanGeneratorEntity contextEntity = (PlanGeneratorEntity) context;
        PlanGeneratorEntity hostEntity = (PlanGeneratorEntity) host;
        return new PlanGeneratorComputeDisposalTimeProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「形成备选响应方案」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual35(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        PlanGeneratorEntity contextEntity = (PlanGeneratorEntity) context;
        PlanGeneratorEntity hostEntity = (PlanGeneratorEntity) host;
        return new PlanGeneratorFormCandidateResponsePlanProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「执行方案」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual36(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        PlanExecutorEntity contextEntity = (PlanExecutorEntity) context;
        PlanExecutorEntity hostEntity = (PlanExecutorEntity) host;
        return new PlanExecutorExecutePlanProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「停站」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual37(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainStoppedAtStationProcessTask(c, hostEntity, overrides != null && overrides.get("当前停靠关联") != null ? (StationYuTrainEntity) overrides.get("当前停靠关联") : null);
    }

    /**
     * 手动启动过程「离站」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual38(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainDepartProcessTask(c, hostEntity, overrides != null && overrides.get("当前停靠关联") != null ? (StationYuTrainEntity) overrides.get("当前停靠关联") : null);
    }

    /**
     * 手动启动过程「进站」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual39(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainEnterStationProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「发车准备」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual40(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainFaCheZhunBeiProcessTask(c, hostEntity, false, overrides != null && overrides.get("当前停靠关联") != null ? (StationYuTrainReadOnly) overrides.get("当前停靠关联") : null, false);
    }

    /**
     * 手动启动过程「区间行驶」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual41(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainSectionRunProcessTask(c, hostEntity, overrides != null && overrides.get("当前行驶关联") != null ? (SectionYuTrainEntity) overrides.get("当前行驶关联") : null, overrides != null && overrides.get("当前线路里程") != null ? GromaValues.toDouble(overrides.get("当前线路里程")) : 0.0D, overrides != null && overrides.get("是否沿里程增大方向") != null ? GromaValues.toBoolean(overrides.get("是否沿里程增大方向")) : false);
    }

    /**
     * 手动启动过程「到达站点」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual42(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainArriveZhanDianProcessTask(c, hostEntity, overrides != null && overrides.get("当前行驶关系") != null ? (SectionYuTrainReadOnly) overrides.get("当前行驶关系") : null, null);
    }

    /**
     * 手动启动过程「进入区间」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual43(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainJinRuSectionProcessTask(c, hostEntity, overrides != null && overrides.get("当前停靠关系") != null ? (StationYuTrainReadOnly) overrides.get("当前停靠关系") : null, null);
    }

    /**
     * 手动启动过程「车站与区间水流交换」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual44(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        MetroSectionEntity contextEntity = (MetroSectionEntity) context;
        MetroSectionEntity hostEntity = (MetroSectionEntity) host;
        return new MetroSectionStationSectionFlowExchangeProcessTask(c, hostEntity, overrides != null && overrides.get("水流系数") != null ? GromaValues.toDouble(overrides.get("水流系数")) : 0.0D, overrides != null && overrides.get("连接处底高程") != null ? GromaValues.toDouble(overrides.get("连接处底高程")) : 0.0D, 0.0D, overrides != null && overrides.get("端点车站") != null ? (StationEntity) overrides.get("端点车站") : null, 0.0D, overrides != null && overrides.get("有效过水宽度") != null ? GromaValues.toDouble(overrides.get("有效过水宽度")) : 0.0D);
    }

    /**
     * 手动启动过程「积水变化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual45(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        MetroSectionEntity contextEntity = (MetroSectionEntity) context;
        MetroSectionEntity hostEntity = (MetroSectionEntity) host;
        return new MetroSectionWaterloggingChangeProcessTask(c, hostEntity, overrides != null && overrides.get("水量变化") != null ? GromaValues.toDouble(overrides.get("水量变化")) : 0.0D);
    }

    /**
     * 手动启动过程「积水变化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual46(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        StationEntity contextEntity = (StationEntity) context;
        StationEntity hostEntity = (StationEntity) host;
        return new StationWaterloggingChangeProcessTask(c, hostEntity, overrides != null && overrides.get("水量变化值") != null ? GromaValues.toDouble(overrides.get("水量变化值")) : 0.0D);
    }

    /**
     * 手动启动过程「区域与站内水流交换」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual47(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        StationEntity contextEntity = (StationEntity) context;
        StationEntity hostEntity = (StationEntity) host;
        return new StationAreaStationFlowExchangeProcessTask(c, hostEntity, 0.0D, 0.0D, overrides != null && overrides.get("区域") != null ? (AreaEntity) overrides.get("区域") : null);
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
        return List.of(new GromaModuleRuntime.SceneDescriptor("threeStationTwoSectionWaterloggingYuTrainRunning", "三站两区间积水与列车运行", "方圆运行场景：三站两区间积水与列车运行", "d1bcde361aa04509be8878d5de798984"), new GromaModuleRuntime.SceneDescriptor("scene1", "场景1", "方圆运行场景：场景1", "5448930ab2bd45d19f9ff12f8a20a60e"));
    }

    @Override
    public GromaWorldContext createSession(String sceneCode, String sessionId, long startEpochMs,
            long finalStepMs, long seed, Map<String, Object> initialOverrides) {
        switch (sceneCode) {
            case "threeStationTwoSectionWaterloggingYuTrainRunning" -> {
                return new ThreeStationTwoSectionWaterloggingYuTrainRunningWorldContext(this, sessionId, startEpochMs, finalStepMs, seed, initialOverrides);
            }
            case "scene1" -> {
                return new Scene1WorldContext(this, sessionId, startEpochMs, finalStepMs, seed, initialOverrides);
            }
            default -> throw new IllegalArgumentException("SCENE_NOT_FOUND: 场景不存在 " + sceneCode);
        }
    }

    @Override
    public BaseSimEntity newEntity(String typeCode, String instanceId) {
        switch (typeCode) {
            case "MetroLine" -> {
                return new MetroLineEntity(instanceId);
            }
            case "GeoRoute" -> {
                return new GeoRouteEntity(instanceId);
            }
            case "Rainfall" -> {
                return new RainfallEntity(instanceId);
            }
            case "ShuiBengDiaoYunAnPai" -> {
                return new ShuiBengDiaoYunAnPaiEntity(instanceId);
            }
            case "DaYin" -> {
                return new DaYinEntity(instanceId);
            }
            case "FileType" -> {
                return new FileTypeEntity(instanceId);
            }
            case "GeoRegion" -> {
                return new GeoRegionEntity(instanceId);
            }
            case "Area" -> {
                return new AreaEntity(instanceId);
            }
            case "ShiJian" -> {
                return new ShiJianEntity(instanceId);
            }
            case "FileService" -> {
                return new FileServiceEntity(instanceId);
            }
            case "PlanGenerator" -> {
                return new PlanGeneratorEntity(instanceId);
            }
            case "PlanExecutor" -> {
                return new PlanExecutorEntity(instanceId);
            }
            case "YiDongShuiBeng" -> {
                return new YiDongShuiBengEntity(instanceId);
            }
            case "Train" -> {
                return new TrainEntity(instanceId);
            }
            case "GeoPoint" -> {
                return new GeoPointEntity(instanceId);
            }
            case "MetroSection" -> {
                return new MetroSectionEntity(instanceId);
            }
            case "Station" -> {
                return new StationEntity(instanceId);
            }
            case "FileInfo" -> {
                return new FileInfoEntity(instanceId);
            }
            case "ShiJianQiang" -> {
                return new ShiJianQiangEntity(instanceId);
            }
            case "DisposalPlan" -> {
                return new DisposalPlanEntity(instanceId);
            }
            case "ThreeStationTwoSectionWaterloggingYuTrainRunning" -> {
                return new ThreeStationTwoSectionWaterloggingYuTrainRunningEntity(instanceId);
            }
            case "Scene1" -> {
                return new Scene1Entity(instanceId);
            }
            case "LineWithTrain" -> {
                return new LineWithTrainEntity(instanceId);
            }
            case "SectionYuStation" -> {
                return new SectionYuStationEntity(instanceId);
            }
            case "SectionYuTrain" -> {
                return new SectionYuTrainEntity(instanceId);
            }
            case "RainfallYuArea" -> {
                return new RainfallYuAreaEntity(instanceId);
            }
            case "AreaYuStation" -> {
                return new AreaYuStationEntity(instanceId);
            }
            case "StationYuYiDongShuiBeng" -> {
                return new StationYuYiDongShuiBengEntity(instanceId);
            }
            case "LineWithStation" -> {
                return new LineWithStationEntity(instanceId);
            }
            case "StationYuTrain" -> {
                return new StationYuTrainEntity(instanceId);
            }
            case "SectionYuYiDongShuiBeng" -> {
                return new SectionYuYiDongShuiBengEntity(instanceId);
            }
            case "LineWithSection" -> {
                return new LineWithSectionEntity(instanceId);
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
        if ("dv:designView_056f3493d04945fa903f05ed8168d569".equals(defKey) && context instanceof ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) {
            task.setCompletionHook(() -> after2(ctx, context, host, (ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineProcessTask) task));
            return;
        }
        if ("ent:WgK8PvOdlWTIEGBJmhY".equals(defKey) && context instanceof ShiJianQiangEntity) {
            task.setCompletionHook(() -> after12(ctx, context, host, (ShiJianQiangZhuanHuanJsonProcessTask) task));
            return;
        }
        if ("dv:designView_604fee110de149528658fca26b9bc1be".equals(defKey) && context instanceof ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) {
            task.setCompletionHook(() -> after19(ctx, context, host, (ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackProcessTask) task));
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
        return List.of(new GromaModuleRuntime.ManualStartDescriptor("dv:designView_OOXqh0GmgsYvH1ib5VE", "降雨", "Rainfall", List.of("雨量序列")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_20429edae09c4d11990ce491ad93bbe7", "选择目标车站", "ShuiBengDiaoYunAnPai", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_c4ac997e396a44ab9f5fc1b1e9fd3dad", "选择目标区间", "ShuiBengDiaoYunAnPai", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_a26db290b7ef4759a2d8022484785ea0", "打印", "DaYin", List.of("输入内容")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3", "判断文件是否存在", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_218a29d6cd004955b234ad6b1bafc7b6", "判断是否为空文件", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_80233ba35326427aa7886a6ec6051604", "读取文本内容", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_dwEzwNgYLQ58ogyHUC3", "积水变化", "Area", List.of("水量变化值")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_d12b2dde86bf4788848bf1c7a0f38d09", "降雨汇水", "Area", List.of("当前雨强")), new GromaModuleRuntime.ManualStartDescriptor("ent:rxdnGDCWlbpOGBwd3RG", "判断文件是否存在", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:R4yssk5cauVoZXGtqkM", "逐行读取文件内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:IeK32FL7HMYxvSd4PnP", "判断文件是否为空", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:Ne04mUfbnKpBEjTlARK", "文件初始化", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:3UULlXsUgqgKXOiinlG", "读取文本内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_MvvyGi0LcX9iR69WM8I", "计算处置时间", "PlanGenerator", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:v9LJkTS4EvrkKheijfw", "形成备选响应方案", "PlanGenerator", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_w4boWQZLsykjPvg7DUu", "执行方案", "PlanExecutor", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_0a49a92c3611407694eaa35026ca0977", "停站", "Train", List.of("当前停靠关联")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_e8e26cda1c2f4b209ab2652be10091b7", "离站", "Train", List.of("当前停靠关联")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_1c59dce00cd34a20a9fdd4cd86cb8a68", "进站", "Train", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_5ea06a7eec4e42ef90c092ca8a2e40d6", "发车准备", "Train", List.of("当前停靠关联")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_DcjVkhPcGhRgegcUyRW", "区间行驶", "Train", List.of("当前行驶关联", "当前线路里程", "是否沿里程增大方向")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_8fb4f5d581f048299e16111bb3a905c3", "到达站点", "Train", List.of("当前行驶关系")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_93b5c2afe97f4f76a72e6b7ea320098f", "进入区间", "Train", List.of("当前停靠关系")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_cJDNo2vlnmlm63IXjzL", "车站与区间水流交换", "MetroSection", List.of("水流系数", "连接处底高程", "端点车站", "有效过水宽度")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_1bcaab56b04f47f9962e39f06be31530", "积水变化", "MetroSection", List.of("水量变化")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_01bf4908738a4597bfd802be4ea3af89", "积水变化", "Station", List.of("水量变化值")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_482a71540fef436f89877d8122f645f6", "区域与站内水流交换", "Station", List.of("区域")));
    }

    /**
     * 手动启动过程：宿主按类型校验，成员路径经 resolveHost 解析；未注册的键返回 null
     */
    @Override
    public GromaProcessTask startManually(String defKey, GromaWorldContext ctx, BaseSimEntity host,
            Map<String, Object> argOverrides) {
        if ("dv:designView_OOXqh0GmgsYvH1ib5VE".equals(defKey) && host instanceof RainfallEntity) {
            RainfallEntity contextEntity = (RainfallEntity) host;
            return startManual20(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_20429edae09c4d11990ce491ad93bbe7".equals(defKey) && host instanceof ShuiBengDiaoYunAnPaiEntity) {
            ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) host;
            return startManual21(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_c4ac997e396a44ab9f5fc1b1e9fd3dad".equals(defKey) && host instanceof ShuiBengDiaoYunAnPaiEntity) {
            ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) host;
            return startManual22(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_a26db290b7ef4759a2d8022484785ea0".equals(defKey) && host instanceof DaYinEntity) {
            DaYinEntity contextEntity = (DaYinEntity) host;
            return startManual23(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual24(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_218a29d6cd004955b234ad6b1bafc7b6".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual25(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_80233ba35326427aa7886a6ec6051604".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual26(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_dwEzwNgYLQ58ogyHUC3".equals(defKey) && host instanceof AreaEntity) {
            AreaEntity contextEntity = (AreaEntity) host;
            return startManual27(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_d12b2dde86bf4788848bf1c7a0f38d09".equals(defKey) && host instanceof AreaEntity) {
            AreaEntity contextEntity = (AreaEntity) host;
            return startManual28(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:rxdnGDCWlbpOGBwd3RG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual29(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:R4yssk5cauVoZXGtqkM".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual30(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:IeK32FL7HMYxvSd4PnP".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual31(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Ne04mUfbnKpBEjTlARK".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual32(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:3UULlXsUgqgKXOiinlG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual33(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_MvvyGi0LcX9iR69WM8I".equals(defKey) && host instanceof PlanGeneratorEntity) {
            PlanGeneratorEntity contextEntity = (PlanGeneratorEntity) host;
            return startManual34(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:v9LJkTS4EvrkKheijfw".equals(defKey) && host instanceof PlanGeneratorEntity) {
            PlanGeneratorEntity contextEntity = (PlanGeneratorEntity) host;
            return startManual35(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_w4boWQZLsykjPvg7DUu".equals(defKey) && host instanceof PlanExecutorEntity) {
            PlanExecutorEntity contextEntity = (PlanExecutorEntity) host;
            return startManual36(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_0a49a92c3611407694eaa35026ca0977".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual37(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_e8e26cda1c2f4b209ab2652be10091b7".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual38(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_1c59dce00cd34a20a9fdd4cd86cb8a68".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual39(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_5ea06a7eec4e42ef90c092ca8a2e40d6".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual40(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_DcjVkhPcGhRgegcUyRW".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual41(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_8fb4f5d581f048299e16111bb3a905c3".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual42(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_93b5c2afe97f4f76a72e6b7ea320098f".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual43(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_cJDNo2vlnmlm63IXjzL".equals(defKey) && host instanceof MetroSectionEntity) {
            MetroSectionEntity contextEntity = (MetroSectionEntity) host;
            return startManual44(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_1bcaab56b04f47f9962e39f06be31530".equals(defKey) && host instanceof MetroSectionEntity) {
            MetroSectionEntity contextEntity = (MetroSectionEntity) host;
            return startManual45(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_01bf4908738a4597bfd802be4ea3af89".equals(defKey) && host instanceof StationEntity) {
            StationEntity contextEntity = (StationEntity) host;
            return startManual46(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_482a71540fef436f89877d8122f645f6".equals(defKey) && host instanceof StationEntity) {
            StationEntity contextEntity = (StationEntity) host;
            return startManual47(ctx, contextEntity, contextEntity, argOverrides);
        }
        return null;
    }
}
