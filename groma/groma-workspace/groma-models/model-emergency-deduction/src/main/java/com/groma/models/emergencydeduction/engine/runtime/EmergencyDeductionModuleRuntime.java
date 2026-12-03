package com.groma.models.emergencydeduction.engine.runtime;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaModuleRuntime.ManualStartDescriptor;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.engine.context.ThreeStationTwoSectionWorldContext;
import com.groma.models.emergencydeduction.engine.context.ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanWorldContext;
import com.groma.models.emergencydeduction.engine.process.AreaRainfallCatchmentProcessTask;
import com.groma.models.emergencydeduction.engine.process.AreaSurfaceDrainProcessTask;
import com.groma.models.emergencydeduction.engine.process.AreaWaterloggingChangeProcessTask;
import com.groma.models.emergencydeduction.engine.process.DiTieNeiLaoYingJiTuiYanXiTongTrainForcedStopProcessTask;
import com.groma.models.emergencydeduction.engine.process.DiTieNeiLaoYingJiTuiYanXiTongTrainJinRuLineProcessTask;
import com.groma.models.emergencydeduction.engine.process.DiTieNeiLaoYingJiTuiYanXiTongTrainReturnBackProcessTask;
import com.groma.models.emergencydeduction.engine.process.DiTieNeiLaoYingJiTuiYanXiTongTrainRunProcessTask;
import com.groma.models.emergencydeduction.engine.process.FileServiceFileExistsProcessTask;
import com.groma.models.emergencydeduction.engine.process.FileServiceFileInitProcessTask;
import com.groma.models.emergencydeduction.engine.process.FileServiceIsFileEmptyProcessTask;
import com.groma.models.emergencydeduction.engine.process.FileServiceReadFileLineByLineProcessTask;
import com.groma.models.emergencydeduction.engine.process.FileServiceReadTextContentProcessTask;
import com.groma.models.emergencydeduction.engine.process.FileTypeFileExistsProcessTask;
import com.groma.models.emergencydeduction.engine.process.FileTypeFileInitProcessTask;
import com.groma.models.emergencydeduction.engine.process.FileTypeIsEmptyFileProcessTask;
import com.groma.models.emergencydeduction.engine.process.FileTypeReadTextContentProcessTask;
import com.groma.models.emergencydeduction.engine.process.MetroSectionSectionDrainProcessTask;
import com.groma.models.emergencydeduction.engine.process.MetroSectionStationSectionFlowExchangeProcessTask;
import com.groma.models.emergencydeduction.engine.process.MetroSectionWaterloggingChangeProcessTask;
import com.groma.models.emergencydeduction.engine.process.PlanExecutorExecutePlanProcessTask;
import com.groma.models.emergencydeduction.engine.process.PlanGeneratorComputeDisposalTimeProcessTask;
import com.groma.models.emergencydeduction.engine.process.PlanGeneratorFormCandidateResponsePlanProcessTask;
import com.groma.models.emergencydeduction.engine.process.ProcessCatalog;
import com.groma.models.emergencydeduction.engine.process.RainfallRainfallProcessTask;
import com.groma.models.emergencydeduction.engine.process.ShiJianQiangZhuanHuanJsonProcessTask;
import com.groma.models.emergencydeduction.engine.process.ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask;
import com.groma.models.emergencydeduction.engine.process.ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiStationProcessTask;
import com.groma.models.emergencydeduction.engine.process.ShuiBengDiaoYunAnPaiXuanZeTargetSectionProcessTask;
import com.groma.models.emergencydeduction.engine.process.ShuiBengDiaoYunAnPaiXuanZeTargetStationProcessTask;
import com.groma.models.emergencydeduction.engine.process.StationAreaStationFlowExchangeProcessTask;
import com.groma.models.emergencydeduction.engine.process.StationStationDrainProcessTask;
import com.groma.models.emergencydeduction.engine.process.StationStationShiJianQiangBoBaoProcessTask;
import com.groma.models.emergencydeduction.engine.process.StationWaterloggingChangeProcessTask;
import com.groma.models.emergencydeduction.engine.process.ThreeStationFlowTrainProcessTask;
import com.groma.models.emergencydeduction.engine.process.ThreeStationTwoTrainProcessTask;
import com.groma.models.emergencydeduction.engine.process.ThreeStationTwoTrainProcessTask2;
import com.groma.models.emergencydeduction.engine.process.ThreeStationTwoTrainProcessTask3;
import com.groma.models.emergencydeduction.engine.process.TrainDepartProcessTask;
import com.groma.models.emergencydeduction.engine.process.TrainEnterStationProcessTask;
import com.groma.models.emergencydeduction.engine.process.TrainFaCheZhunBeiProcessTask;
import com.groma.models.emergencydeduction.engine.process.TrainForcedStopProcessTask;
import com.groma.models.emergencydeduction.engine.process.TrainSectionRunProcessTask;
import com.groma.models.emergencydeduction.engine.process.TrainStoppedAtStationProcessTask;
import com.groma.models.emergencydeduction.engine.process.TrainTwoSectionProcessTask;
import com.groma.models.emergencydeduction.engine.process.TrainWithPassengerFlowProcessTask;
import com.groma.models.emergencydeduction.model.entity.AreaEntity;
import com.groma.models.emergencydeduction.model.entity.AreaWithStationEntity;
import com.groma.models.emergencydeduction.model.entity.DiTieNeiLaoYingJiTuiYanXiTongEntity;
import com.groma.models.emergencydeduction.model.entity.DisposalPlanEntity;
import com.groma.models.emergencydeduction.model.entity.FileInfoEntity;
import com.groma.models.emergencydeduction.model.entity.FileServiceEntity;
import com.groma.models.emergencydeduction.model.entity.FileTypeEntity;
import com.groma.models.emergencydeduction.model.entity.GeoPointEntity;
import com.groma.models.emergencydeduction.model.entity.GeoRegionEntity;
import com.groma.models.emergencydeduction.model.entity.GeoRouteEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithSectionEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithStationEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.PlanExecutorEntity;
import com.groma.models.emergencydeduction.model.entity.PlanGeneratorEntity;
import com.groma.models.emergencydeduction.model.entity.RainfallAffectedAreaEntity;
import com.groma.models.emergencydeduction.model.entity.RainfallEntity;
import com.groma.models.emergencydeduction.model.entity.SectionWithTrain2Entity;
import com.groma.models.emergencydeduction.model.entity.SectionWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.SectionYuYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianQiangEntity;
import com.groma.models.emergencydeduction.model.entity.ShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;
import com.groma.models.emergencydeduction.model.entity.StationYuYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.ThreeStationTwoSectionEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.entity.YiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity;
import com.groma.models.emergencydeduction.model.entity.api.SectionWithTrain2ReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly;
import com.groma.models.emergencydeduction.model.enums.TrainStateEnum;
import com.groma.models.emergencydeduction.utils.ConditionJudgeUtil;
import java.lang.Double;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;

/**
 * 模型「应急决策推演-关联」运行时入口（模型编码 emergency-deduction，版本 43）：事件接线、默认启动、场景沙盒与过程工厂
 */
public final class EmergencyDeductionModuleRuntime implements GromaModuleRuntime {
    public static final String MODEL_CODE = "emergency-deduction";

    public static final String MODEL_VERSION = "43";

    public static final String MODEL_LABEL = "应急决策推演-关联";

    public static final String MODEL_ID = "gIh2MQtjW2me1gm9GZi";

    private final GromaTriggerTable triggerTable = new GromaTriggerTable();

    public EmergencyDeductionModuleRuntime() {
        GromaTriggerTable table = this.triggerTable;
        registerWiringShard0(table);
        registerWiringShard1(table);
        registerWiringShard2(table);
        registerWiringShard3(table);
    }

    /**
     * 接线登记分片 0（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard0(GromaTriggerTable table) {
        // 默认启动：文件类型 创建后启动「文件初始化」
        table.onDefaultStart("FileType", java.util.List.of(), this::start1, "文件初始化");
        // 默认启动：地铁内涝应急推演系统 创建后启动「列车进入线路」
        table.onDefaultStart("DiTieNeiLaoYingJiTuiYanXiTong", java.util.List.of(), this::start2, "列车进入线路");
        // 默认启动：三站两区间积水与列车运行 创建后启动「列车进入线路」
        table.onDefaultStart("ThreeStationTwoSection", java.util.List.of(), this::start3, "列车进入线路");
        // invocation 选择目标车站：水泵调运安排.车站标识 [v] →「选择目标车站」
        table.onEvent("ShuiBengDiaoYunAnPai", "f07ba6dd833845e2aa4b8fed154ddc7e", "v", "", null, java.util.List.of(), java.util.List.of(), this::start4, "选择目标车站");
        // invocation 调运水泵至车站：水泵调运安排.目标车站 [ra] →「调运水泵至车站」
        table.onEvent("ShuiBengDiaoYunAnPai", "05a5af6230d6496cae649fba4f80594b", "ra", "", null, java.util.List.of(), java.util.List.of(), this::start5, "调运水泵至车站");
        // invocation 调运水泵至车站：水泵调运安排.目标车站 [rv] →「调运水泵至车站」
        table.onEvent("ShuiBengDiaoYunAnPai", "05a5af6230d6496cae649fba4f80594b", "rv", "", null, java.util.List.of(), java.util.List.of(), this::start6, "调运水泵至车站");
        // invocation 选择目标区间：水泵调运安排.区间标识 [v] →「选择目标区间」
        table.onEvent("ShuiBengDiaoYunAnPai", "fb8155adb3ec4bd9984654692b396313", "v", "", null, java.util.List.of(), java.util.List.of(), this::start7, "选择目标区间");
        // invocation 调运水泵至区间：水泵调运安排.目标区间 [ra] →「调运水泵至区间」
        table.onEvent("ShuiBengDiaoYunAnPai", "3a938a0b4dc748e4af6847adce0785e7", "ra", "", null, java.util.List.of(), java.util.List.of(), this::start8, "调运水泵至区间");
        // invocation 调运水泵至区间：水泵调运安排.目标区间 [rv] →「调运水泵至区间」
        table.onEvent("ShuiBengDiaoYunAnPai", "3a938a0b4dc748e4af6847adce0785e7", "rv", "", null, java.util.List.of(), java.util.List.of(), this::start9, "调运水泵至区间");
        // invocation 文件初始化：文件类型.路径 [v] →「文件初始化」
        table.onEvent("FileType", "abc7c313392342d8bb2f1a44ef593248", "v", "", null, java.util.List.of(), java.util.List.of(), this::start10, "文件初始化");
        // condition 地表排水：区域.积水状态 [sa] →「地表排水」
        table.onEvent("Area", "2MnZtKLl7hv7vWobgOq", "sa", "积水", null, java.util.List.of(), java.util.List.of(), this::start11, "地表排水");
        // invocation 列车折返：线路与列车.是否到达终点站 [v] →「列车折返」
        table.onEvent("LineWithTrain", "e9548241557e44f3902139d38efa5578", "v", "", ConditionJudgeUtil::judge12, java.util.List.of("9ed94b8d09014e8b8fe7c414fcadbc17"), java.util.List.of(), this::start12, "列车折返");
        // condition 区间排水：地铁区间.区间水泵状态 [sa] →「区间排水」
        table.onEvent("MetroSection", "e551c890312141bbb17001a0a2f059d9", "sa", "开启", null, java.util.List.of(), java.util.List.of(), this::start13, "区间排水");
        // invocation 车站事件墙播报：车站.积水状态 [v] →「车站事件墙播报」
        table.onEvent("Station", "1ffcf85d6d27497a8f6c3d930cf17902", "v", "", null, java.util.List.of(), java.util.List.of(), this::start14, "车站事件墙播报");
        // condition 车站排水：车站.车站水泵状态 [sa] →「车站排水」
        table.onEvent("Station", "526466e85a624dd1b73ed27ea3faadf4", "sa", "开启", null, java.util.List.of(), java.util.List.of(), this::start15, "车站排水");
        // invocation 转换JSON：事件.事件链接 [v] →「转换JSON」
        table.onEvent("ShiJian", "rh15oM5LYVPZeGoW9Wa", "v", "", null, java.util.List.of("kQGUVyRtJNNkZCKKTSe"), java.util.List.of(), this::start16, "转换JSON");
    }

    /**
     * 接线登记分片 1（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard1(GromaTriggerTable table) {
        // invocation 转换JSON：事件墙.e04a0fbcd596498d8718a15e1469eca4 [a] →「转换JSON」
        table.onEvent("ShiJianQiang", "e04a0fbcd596498d8718a15e1469eca4", "a", "", null, java.util.List.of(), java.util.List.of(), this::start17, "转换JSON");
        // invocation 转换JSON：事件.时间 [v] →「转换JSON」
        table.onEvent("ShiJian", "WehqsYqK7ROuCh9WPg2", "v", "", null, java.util.List.of("kQGUVyRtJNNkZCKKTSe"), java.util.List.of(), this::start18, "转换JSON");
        // invocation 转换JSON：事件.事件级别 [v] →「转换JSON」
        table.onEvent("ShiJian", "e36IPqDgafCsXGZCn4I", "v", "", null, java.util.List.of("kQGUVyRtJNNkZCKKTSe"), java.util.List.of(), this::start19, "转换JSON");
        // invocation 转换JSON：事件.事件内容 [v] →「转换JSON」
        table.onEvent("ShiJian", "DE0tPmPlGlspbgbSDOq", "v", "", null, java.util.List.of("kQGUVyRtJNNkZCKKTSe"), java.util.List.of(), this::start20, "转换JSON");
        // invocation 转换JSON：事件.事件图片 [v] →「转换JSON」
        table.onEvent("ShiJian", "UvnKkHK4lFZ87MEyxIs", "v", "", null, java.util.List.of("kQGUVyRtJNNkZCKKTSe"), java.util.List.of(), this::start21, "转换JSON");
        // invocation 转换JSON：事件墙.W8GfNYyUBXxynzsX7p6 [v] →「转换JSON」
        table.onEvent("ShiJianQiang", "W8GfNYyUBXxynzsX7p6", "v", "", null, java.util.List.of(), java.util.List.of(), this::start22, "转换JSON");
        // invocation 列车折返：线路与列车.是否到达终点站 [v] →「列车折返」
        table.onEvent("LineWithTrain", "e9548241557e44f3902139d38efa5578", "v", "", ConditionJudgeUtil::judge23, java.util.List.of("83b3540b562748a4abd500a56c2cb1ef"), java.util.List.of(), this::start23, "列车折返");
        // 手动启动点：「降雨」（类型 降雨；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否存在」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断是否为空文件」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「读取文本内容」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「积水变化」（类型 区域；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「降雨汇水」（类型 区域；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否存在」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「逐行读取文件内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否为空」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 2（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard2(GromaTriggerTable table) {
        // 手动启动点：「文件初始化」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「读取文本内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「计算处置时间」（类型 方案生成器；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「形成备选响应方案」（类型 方案生成器；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「执行方案」（类型 方案执行器；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「列车行驶」（类型 地铁内涝应急推演系统；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「列车迫停」（类型 地铁内涝应急推演系统；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「停站」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「离站」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「进站」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「发车准备」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「迫停」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「区间行驶」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「到达站点」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「进入区间」（类型 列车；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「车站与区间水流交换」（类型 地铁区间；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 3（5 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard3(GromaTriggerTable table) {
        // 手动启动点：「积水变化」（类型 地铁区间；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「积水变化」（类型 车站；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「区域与站内水流交换」（类型 车站；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「列车迫停」（类型 三站两区间积水与列车运行；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「列车行驶」（类型 三站两区间积水与列车运行；无事件触发线与默认启动，供 startManually 外部干预）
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
     * 接线启动器：启动过程「列车进入线路」
     */
    private void start2(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        DiTieNeiLaoYingJiTuiYanXiTongEntity contextEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) context;
        DiTieNeiLaoYingJiTuiYanXiTongEntity hostEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) host;
        c.launch(new DiTieNeiLaoYingJiTuiYanXiTongTrainJinRuLineProcessTask(c, hostEntity, null));
    }

    /**
     * 过程「列车进入线路」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after3(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ThreeStationTwoTrainProcessTask task) {
        ThreeStationTwoSectionEntity contextEntity = (ThreeStationTwoSectionEntity) context;
        // 输出影响回写：本对象.线路与列车 ← 过程「列车进入线路」的输出 线路与列车
        contextEntity.setLineWithTrain(task.getLineWithTrain(), c);
    }

    /**
     * 接线启动器：启动过程「列车进入线路」，成功后执行调用点上的后置动作
     */
    private void start3(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ThreeStationTwoSectionEntity contextEntity = (ThreeStationTwoSectionEntity) context;
        ThreeStationTwoSectionEntity hostEntity = (ThreeStationTwoSectionEntity) host;
        ThreeStationTwoTrainProcessTask task = new ThreeStationTwoTrainProcessTask(c, hostEntity, null);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after3(c, context, host, task));
        c.launch(task);
    }

    /**
     * 接线启动器：启动过程「选择目标车站」
     */
    private void start4(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) context;
        ShuiBengDiaoYunAnPaiEntity hostEntity = (ShuiBengDiaoYunAnPaiEntity) host;
        c.launch(new ShuiBengDiaoYunAnPaiXuanZeTargetStationProcessTask(c, hostEntity));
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
     * 接线启动器：启动过程「调运水泵至车站」
     */
    private void start6(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) context;
        ShuiBengDiaoYunAnPaiEntity hostEntity = (ShuiBengDiaoYunAnPaiEntity) host;
        c.launch(new ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiStationProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「选择目标区间」
     */
    private void start7(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) context;
        ShuiBengDiaoYunAnPaiEntity hostEntity = (ShuiBengDiaoYunAnPaiEntity) host;
        c.launch(new ShuiBengDiaoYunAnPaiXuanZeTargetSectionProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「调运水泵至区间」
     */
    private void start8(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) context;
        ShuiBengDiaoYunAnPaiEntity hostEntity = (ShuiBengDiaoYunAnPaiEntity) host;
        c.launch(new ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「调运水泵至区间」
     */
    private void start9(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShuiBengDiaoYunAnPaiEntity contextEntity = (ShuiBengDiaoYunAnPaiEntity) context;
        ShuiBengDiaoYunAnPaiEntity hostEntity = (ShuiBengDiaoYunAnPaiEntity) host;
        c.launch(new ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「文件初始化」
     */
    private void start10(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        c.launch(new FileTypeFileInitProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「地表排水」
     */
    private void start11(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        AreaEntity contextEntity = (AreaEntity) context;
        AreaEntity hostEntity = (AreaEntity) host;
        c.launch(new AreaSurfaceDrainProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「列车折返」
     */
    private void start12(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        DiTieNeiLaoYingJiTuiYanXiTongEntity contextEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) context;
        DiTieNeiLaoYingJiTuiYanXiTongEntity hostEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) host;
        c.launch(new DiTieNeiLaoYingJiTuiYanXiTongTrainReturnBackProcessTask(c, hostEntity, null));
    }

    /**
     * 接线启动器：启动过程「区间排水」
     */
    private void start13(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        MetroSectionEntity contextEntity = (MetroSectionEntity) context;
        MetroSectionEntity hostEntity = (MetroSectionEntity) host;
        c.launch(new MetroSectionSectionDrainProcessTask(c, hostEntity, contextEntity.getRatedDrainCapacity()));
    }

    /**
     * 接线启动器：启动过程「车站事件墙播报」
     */
    private void start14(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        StationEntity contextEntity = (StationEntity) context;
        StationEntity hostEntity = (StationEntity) host;
        c.launch(new StationStationShiJianQiangBoBaoProcessTask(c, hostEntity));
    }

    /**
     * 接线启动器：启动过程「车站排水」
     */
    private void start15(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        StationEntity contextEntity = (StationEntity) context;
        StationEntity hostEntity = (StationEntity) host;
        c.launch(new StationStationDrainProcessTask(c, hostEntity, contextEntity.getRatedDrainCapacity()));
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
     * 过程「转换JSON」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after19(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ShiJianQiangZhuanHuanJsonProcessTask task) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        // 输出影响回写：本对象.事件墙信息 ← 过程「转换JSON」的输出 文本
        contextEntity.setShiJianQiangInfo(task.getText(), c);
    }

    /**
     * 接线启动器：启动过程「转换JSON」，成功后执行调用点上的后置动作
     */
    private void start19(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        ShiJianQiangEntity hostEntity = (ShiJianQiangEntity) host;
        ShiJianQiangZhuanHuanJsonProcessTask task = new ShiJianQiangZhuanHuanJsonProcessTask(c, hostEntity, contextEntity.getShiJianList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after19(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「转换JSON」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after20(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ShiJianQiangZhuanHuanJsonProcessTask task) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        // 输出影响回写：本对象.事件墙信息 ← 过程「转换JSON」的输出 文本
        contextEntity.setShiJianQiangInfo(task.getText(), c);
    }

    /**
     * 接线启动器：启动过程「转换JSON」，成功后执行调用点上的后置动作
     */
    private void start20(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        ShiJianQiangEntity hostEntity = (ShiJianQiangEntity) host;
        ShiJianQiangZhuanHuanJsonProcessTask task = new ShiJianQiangZhuanHuanJsonProcessTask(c, hostEntity, contextEntity.getShiJianList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after20(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「转换JSON」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after21(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ShiJianQiangZhuanHuanJsonProcessTask task) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        // 输出影响回写：本对象.事件墙信息 ← 过程「转换JSON」的输出 文本
        contextEntity.setShiJianQiangInfo(task.getText(), c);
    }

    /**
     * 接线启动器：启动过程「转换JSON」，成功后执行调用点上的后置动作
     */
    private void start21(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        ShiJianQiangEntity hostEntity = (ShiJianQiangEntity) host;
        ShiJianQiangZhuanHuanJsonProcessTask task = new ShiJianQiangZhuanHuanJsonProcessTask(c, hostEntity, contextEntity.getShiJianList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after21(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「转换JSON」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after22(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ShiJianQiangZhuanHuanJsonProcessTask task) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        // 输出影响回写：本对象.事件墙信息 ← 过程「转换JSON」的输出 文本
        contextEntity.setShiJianQiangInfo(task.getText(), c);
    }

    /**
     * 接线启动器：启动过程「转换JSON」，成功后执行调用点上的后置动作
     */
    private void start22(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ShiJianQiangEntity contextEntity = (ShiJianQiangEntity) context;
        ShiJianQiangEntity hostEntity = (ShiJianQiangEntity) host;
        ShiJianQiangZhuanHuanJsonProcessTask task = new ShiJianQiangZhuanHuanJsonProcessTask(c, hostEntity, contextEntity.getShiJianList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after22(c, context, host, task));
        c.launch(task);
    }

    /**
     * 过程「列车折返」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after23(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ThreeStationTwoTrainProcessTask2 task) {
        ThreeStationTwoSectionEntity contextEntity = (ThreeStationTwoSectionEntity) context;
        // 输出影响回写：本对象.线路与列车 ← 过程「列车折返」的输出 当前运行关联
        contextEntity.setLineWithTrain(task.getCurrentRunningRelation(), c);
    }

    /**
     * 接线启动器：启动过程「列车折返」，成功后执行调用点上的后置动作
     */
    private void start23(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        ThreeStationTwoSectionEntity contextEntity = (ThreeStationTwoSectionEntity) context;
        ThreeStationTwoSectionEntity hostEntity = (ThreeStationTwoSectionEntity) host;
        ThreeStationTwoTrainProcessTask2 task = new ThreeStationTwoTrainProcessTask2(c, hostEntity, contextEntity.getLineWithTrain());
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after23(c, context, host, task));
        c.launch(task);
    }

    /**
     * 手动启动过程「降雨」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual24(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        RainfallEntity contextEntity = (RainfallEntity) context;
        RainfallEntity hostEntity = (RainfallEntity) host;
        return new RainfallRainfallProcessTask(c, hostEntity, overrides != null && overrides.get("雨量序列") != null ? (Map<Long, Double>) overrides.get("雨量序列") : new java.util.LinkedHashMap<>(16), 0.0D, 0.0D);
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual25(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeFileExistsProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「判断是否为空文件」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual26(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeIsEmptyFileProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual27(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeReadTextContentProcessTask(c, hostEntity, "");
    }

    /**
     * 手动启动过程「积水变化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual28(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AreaEntity contextEntity = (AreaEntity) context;
        AreaEntity hostEntity = (AreaEntity) host;
        return new AreaWaterloggingChangeProcessTask(c, hostEntity, overrides != null && overrides.get("水量变化值") != null ? GromaValues.toDouble(overrides.get("水量变化值")) : 0.0D);
    }

    /**
     * 手动启动过程「降雨汇水」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual29(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AreaEntity contextEntity = (AreaEntity) context;
        AreaEntity hostEntity = (AreaEntity) host;
        return new AreaRainfallCatchmentProcessTask(c, hostEntity, overrides != null && overrides.get("当前雨强") != null ? GromaValues.toDouble(overrides.get("当前雨强")) : 0.0D, 0.0D, 0.0D);
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual30(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileExistsProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「逐行读取文件内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual31(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadFileLineByLineProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", 0L, "");
    }

    /**
     * 手动启动过程「判断文件是否为空」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual32(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceIsFileEmptyProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「文件初始化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual33(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileInitProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, null, "");
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual34(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadTextContentProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, "");
    }

    /**
     * 手动启动过程「计算处置时间」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual35(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        PlanGeneratorEntity contextEntity = (PlanGeneratorEntity) context;
        PlanGeneratorEntity hostEntity = (PlanGeneratorEntity) host;
        return new PlanGeneratorComputeDisposalTimeProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「形成备选响应方案」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual36(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        PlanGeneratorEntity contextEntity = (PlanGeneratorEntity) context;
        PlanGeneratorEntity hostEntity = (PlanGeneratorEntity) host;
        return new PlanGeneratorFormCandidateResponsePlanProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「执行方案」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual37(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        PlanExecutorEntity contextEntity = (PlanExecutorEntity) context;
        PlanExecutorEntity hostEntity = (PlanExecutorEntity) host;
        return new PlanExecutorExecutePlanProcessTask(c, hostEntity);
    }

    /**
     * 手动启动「列车行驶」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after38(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            DiTieNeiLaoYingJiTuiYanXiTongTrainRunProcessTask task) {
        DiTieNeiLaoYingJiTuiYanXiTongEntity contextEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) context;
        // 输出转换：本对象.线路与列车.列车.列车状态 → 行驶
        contextEntity.getLineWithTrain().getTrain().setTrainState(TrainStateEnum.RUN, c);
    }

    /**
     * 手动启动过程「列车行驶」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual38(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DiTieNeiLaoYingJiTuiYanXiTongEntity contextEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) context;
        DiTieNeiLaoYingJiTuiYanXiTongEntity hostEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) host;
        DiTieNeiLaoYingJiTuiYanXiTongTrainRunProcessTask task = new DiTieNeiLaoYingJiTuiYanXiTongTrainRunProcessTask(c, hostEntity);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after38(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「列车迫停」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after39(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            DiTieNeiLaoYingJiTuiYanXiTongTrainForcedStopProcessTask task) {
        DiTieNeiLaoYingJiTuiYanXiTongEntity contextEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) context;
        // 输出转换：本对象.线路与列车.列车.列车状态 → 迫停
        contextEntity.getLineWithTrain().getTrain().setTrainState(TrainStateEnum.FORCED_STOP, c);
    }

    /**
     * 手动启动过程「列车迫停」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual39(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DiTieNeiLaoYingJiTuiYanXiTongEntity contextEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) context;
        DiTieNeiLaoYingJiTuiYanXiTongEntity hostEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) host;
        DiTieNeiLaoYingJiTuiYanXiTongTrainForcedStopProcessTask task = new DiTieNeiLaoYingJiTuiYanXiTongTrainForcedStopProcessTask(c, hostEntity);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after39(c, context, host, task));
        return task;
    }

    /**
     * 手动启动过程「停站」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual40(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainStoppedAtStationProcessTask(c, hostEntity, overrides != null && overrides.get("当前停靠关联") != null ? (StationWithParkedTrainEntity) overrides.get("当前停靠关联") : null);
    }

    /**
     * 手动启动过程「离站」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual41(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainDepartProcessTask(c, hostEntity, overrides != null && overrides.get("当前停靠关联") != null ? (StationWithParkedTrainEntity) overrides.get("当前停靠关联") : null);
    }

    /**
     * 手动启动过程「进站」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual42(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainEnterStationProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「发车准备」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual43(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainFaCheZhunBeiProcessTask(c, hostEntity, false, overrides != null && overrides.get("当前停靠关联") != null ? (StationWithParkedTrainReadOnly) overrides.get("当前停靠关联") : null, false);
    }

    /**
     * 手动启动过程「迫停」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual44(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainForcedStopProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「区间行驶」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual45(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainSectionRunProcessTask(c, hostEntity, overrides != null && overrides.get("当前行驶关联") != null ? (SectionWithTrain2Entity) overrides.get("当前行驶关联") : null, overrides != null && overrides.get("当前线路里程") != null ? GromaValues.toDouble(overrides.get("当前线路里程")) : 0.0D, overrides != null && overrides.get("是否沿里程增大方向") != null ? GromaValues.toBoolean(overrides.get("是否沿里程增大方向")) : false);
    }

    /**
     * 手动启动过程「到达站点」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual46(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainWithPassengerFlowProcessTask(c, hostEntity, overrides != null && overrides.get("当前行驶关系") != null ? (SectionWithTrain2ReadOnly) overrides.get("当前行驶关系") : null, null);
    }

    /**
     * 手动启动过程「进入区间」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual47(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        TrainEntity contextEntity = (TrainEntity) context;
        TrainEntity hostEntity = (TrainEntity) host;
        return new TrainTwoSectionProcessTask(c, hostEntity, overrides != null && overrides.get("当前停靠关系") != null ? (StationWithParkedTrainReadOnly) overrides.get("当前停靠关系") : null, null);
    }

    /**
     * 手动启动过程「车站与区间水流交换」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual48(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        MetroSectionEntity contextEntity = (MetroSectionEntity) context;
        MetroSectionEntity hostEntity = (MetroSectionEntity) host;
        return new MetroSectionStationSectionFlowExchangeProcessTask(c, hostEntity, overrides != null && overrides.get("水流系数") != null ? GromaValues.toDouble(overrides.get("水流系数")) : 0.0D, overrides != null && overrides.get("连接处底高程") != null ? GromaValues.toDouble(overrides.get("连接处底高程")) : 0.0D, 0.0D, overrides != null && overrides.get("端点车站") != null ? (StationEntity) overrides.get("端点车站") : null, 0.0D, overrides != null && overrides.get("有效过水宽度") != null ? GromaValues.toDouble(overrides.get("有效过水宽度")) : 0.0D);
    }

    /**
     * 手动启动过程「积水变化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual49(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        MetroSectionEntity contextEntity = (MetroSectionEntity) context;
        MetroSectionEntity hostEntity = (MetroSectionEntity) host;
        return new MetroSectionWaterloggingChangeProcessTask(c, hostEntity, overrides != null && overrides.get("水量变化") != null ? GromaValues.toDouble(overrides.get("水量变化")) : 0.0D);
    }

    /**
     * 手动启动过程「积水变化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual50(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        StationEntity contextEntity = (StationEntity) context;
        StationEntity hostEntity = (StationEntity) host;
        return new StationWaterloggingChangeProcessTask(c, hostEntity, overrides != null && overrides.get("水量变化值") != null ? GromaValues.toDouble(overrides.get("水量变化值")) : 0.0D);
    }

    /**
     * 手动启动过程「区域与站内水流交换」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual51(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        StationEntity contextEntity = (StationEntity) context;
        StationEntity hostEntity = (StationEntity) host;
        return new StationAreaStationFlowExchangeProcessTask(c, hostEntity, 0.0D, 0.0D, overrides != null && overrides.get("区域") != null ? (AreaEntity) overrides.get("区域") : null);
    }

    /**
     * 手动启动「列车迫停」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after52(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ThreeStationFlowTrainProcessTask task) {
        ThreeStationTwoSectionEntity contextEntity = (ThreeStationTwoSectionEntity) context;
        // 输出转换：本对象.线路与列车.列车.列车状态 → 迫停
        contextEntity.getLineWithTrain().getTrain().setTrainState(TrainStateEnum.FORCED_STOP, c);
    }

    /**
     * 手动启动过程「列车迫停」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual52(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ThreeStationTwoSectionEntity contextEntity = (ThreeStationTwoSectionEntity) context;
        ThreeStationTwoSectionEntity hostEntity = (ThreeStationTwoSectionEntity) host;
        ThreeStationFlowTrainProcessTask task = new ThreeStationFlowTrainProcessTask(c, hostEntity);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after52(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「列车行驶」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after53(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ThreeStationTwoTrainProcessTask3 task) {
        ThreeStationTwoSectionEntity contextEntity = (ThreeStationTwoSectionEntity) context;
        // 输出转换：本对象.线路与列车.列车.列车状态 → 行驶
        contextEntity.getLineWithTrain().getTrain().setTrainState(TrainStateEnum.RUN, c);
    }

    /**
     * 手动启动过程「列车行驶」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual53(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ThreeStationTwoSectionEntity contextEntity = (ThreeStationTwoSectionEntity) context;
        ThreeStationTwoSectionEntity hostEntity = (ThreeStationTwoSectionEntity) host;
        ThreeStationTwoTrainProcessTask3 task = new ThreeStationTwoTrainProcessTask3(c, hostEntity);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after53(c, context, host, task));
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
        return List.of(new GromaModuleRuntime.SceneDescriptor("threeStationTwoSection", "三站两区间积水与列车运行", "方圆运行场景：三站两区间积水与列车运行", "d1bcde361aa04509be8878d5de798984"), new GromaModuleRuntime.SceneDescriptor("zhengzhouDiTieRainstormNeiLaoYingJiTuiYan", "郑州地铁暴雨内涝应急推演", "方圆运行场景：郑州地铁暴雨内涝应急推演", "8008e59963fe4686a45ecbd3a2258495"));
    }

    @Override
    public GromaWorldContext createSession(String sceneCode, String sessionId, long startEpochMs,
            long finalStepMs, long seed, Map<String, Object> initialOverrides) {
        switch (sceneCode) {
            case "threeStationTwoSection" -> {
                return new ThreeStationTwoSectionWorldContext(this, sessionId, startEpochMs, finalStepMs, seed, initialOverrides);
            }
            case "zhengzhouDiTieRainstormNeiLaoYingJiTuiYan" -> {
                return new ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanWorldContext(this, sessionId, startEpochMs, finalStepMs, seed, initialOverrides);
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
            case "DiTieNeiLaoYingJiTuiYanXiTong" -> {
                return new DiTieNeiLaoYingJiTuiYanXiTongEntity(instanceId);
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
            case "ThreeStationTwoSection" -> {
                return new ThreeStationTwoSectionEntity(instanceId);
            }
            case "ZhengzhouDiTieRainstormNeiLaoYingJiTuiYan" -> {
                return new ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity(instanceId);
            }
            case "LineWithTrain" -> {
                return new LineWithTrainEntity(instanceId);
            }
            case "SectionWithTrain" -> {
                return new SectionWithTrainEntity(instanceId);
            }
            case "SectionWithTrain2" -> {
                return new SectionWithTrain2Entity(instanceId);
            }
            case "RainfallAffectedArea" -> {
                return new RainfallAffectedAreaEntity(instanceId);
            }
            case "AreaWithStation" -> {
                return new AreaWithStationEntity(instanceId);
            }
            case "StationYuYiDongShuiBeng" -> {
                return new StationYuYiDongShuiBengEntity(instanceId);
            }
            case "LineWithStation" -> {
                return new LineWithStationEntity(instanceId);
            }
            case "StationWithParkedTrain" -> {
                return new StationWithParkedTrainEntity(instanceId);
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
        if ("dv:designView_056f3493d04945fa903f05ed8168d569".equals(defKey) && context instanceof ThreeStationTwoSectionEntity) {
            task.setCompletionHook(() -> after3(ctx, context, host, (ThreeStationTwoTrainProcessTask) task));
            return;
        }
        if ("ent:WgK8PvOdlWTIEGBJmhY".equals(defKey) && context instanceof ShiJianQiangEntity) {
            task.setCompletionHook(() -> after16(ctx, context, host, (ShiJianQiangZhuanHuanJsonProcessTask) task));
            return;
        }
        if ("dv:designView_604fee110de149528658fca26b9bc1be".equals(defKey) && context instanceof ThreeStationTwoSectionEntity) {
            task.setCompletionHook(() -> after23(ctx, context, host, (ThreeStationTwoTrainProcessTask2) task));
            return;
        }
        if ("ent:c5516e54061349418d8d441cd99205fc".equals(defKey) && context instanceof DiTieNeiLaoYingJiTuiYanXiTongEntity) {
            task.setCompletionHook(() -> after38(ctx, context, host, (DiTieNeiLaoYingJiTuiYanXiTongTrainRunProcessTask) task));
            return;
        }
        if ("ent:d913a06eb7e04c14ba9c41839eafe57d".equals(defKey) && context instanceof DiTieNeiLaoYingJiTuiYanXiTongEntity) {
            task.setCompletionHook(() -> after39(ctx, context, host, (DiTieNeiLaoYingJiTuiYanXiTongTrainForcedStopProcessTask) task));
            return;
        }
        if ("ent:183962ea54cc481aae85b45b98f18595".equals(defKey) && context instanceof ThreeStationTwoSectionEntity) {
            task.setCompletionHook(() -> after52(ctx, context, host, (ThreeStationFlowTrainProcessTask) task));
            return;
        }
        if ("ent:47b21f9ca16d4a94a1fff1740d9d7388".equals(defKey) && context instanceof ThreeStationTwoSectionEntity) {
            task.setCompletionHook(() -> after53(ctx, context, host, (ThreeStationTwoTrainProcessTask3) task));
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
        return List.of(new GromaModuleRuntime.ManualStartDescriptor("dv:designView_OOXqh0GmgsYvH1ib5VE", "降雨", "Rainfall", List.of("雨量序列")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3", "判断文件是否存在", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_218a29d6cd004955b234ad6b1bafc7b6", "判断是否为空文件", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_80233ba35326427aa7886a6ec6051604", "读取文本内容", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_dwEzwNgYLQ58ogyHUC3", "积水变化", "Area", List.of("水量变化值")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_d12b2dde86bf4788848bf1c7a0f38d09", "降雨汇水", "Area", List.of("当前雨强")), new GromaModuleRuntime.ManualStartDescriptor("ent:rxdnGDCWlbpOGBwd3RG", "判断文件是否存在", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:R4yssk5cauVoZXGtqkM", "逐行读取文件内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:IeK32FL7HMYxvSd4PnP", "判断文件是否为空", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:Ne04mUfbnKpBEjTlARK", "文件初始化", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:3UULlXsUgqgKXOiinlG", "读取文本内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_MvvyGi0LcX9iR69WM8I", "计算处置时间", "PlanGenerator", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:v9LJkTS4EvrkKheijfw", "形成备选响应方案", "PlanGenerator", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_w4boWQZLsykjPvg7DUu", "执行方案", "PlanExecutor", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:c5516e54061349418d8d441cd99205fc", "列车行驶", "DiTieNeiLaoYingJiTuiYanXiTong", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:d913a06eb7e04c14ba9c41839eafe57d", "列车迫停", "DiTieNeiLaoYingJiTuiYanXiTong", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_0a49a92c3611407694eaa35026ca0977", "停站", "Train", List.of("当前停靠关联")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_e8e26cda1c2f4b209ab2652be10091b7", "离站", "Train", List.of("当前停靠关联")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_1c59dce00cd34a20a9fdd4cd86cb8a68", "进站", "Train", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_5ea06a7eec4e42ef90c092ca8a2e40d6", "发车准备", "Train", List.of("当前停靠关联")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_1f4da85ae43143a5b2b07e9993ec650a", "迫停", "Train", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_DcjVkhPcGhRgegcUyRW", "区间行驶", "Train", List.of("当前行驶关联", "当前线路里程", "是否沿里程增大方向")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_8fb4f5d581f048299e16111bb3a905c3", "到达站点", "Train", List.of("当前行驶关系")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_93b5c2afe97f4f76a72e6b7ea320098f", "进入区间", "Train", List.of("当前停靠关系")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_cJDNo2vlnmlm63IXjzL", "车站与区间水流交换", "MetroSection", List.of("水流系数", "连接处底高程", "端点车站", "有效过水宽度")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_1bcaab56b04f47f9962e39f06be31530", "积水变化", "MetroSection", List.of("水量变化")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_01bf4908738a4597bfd802be4ea3af89", "积水变化", "Station", List.of("水量变化值")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_482a71540fef436f89877d8122f645f6", "区域与站内水流交换", "Station", List.of("区域")), new GromaModuleRuntime.ManualStartDescriptor("ent:183962ea54cc481aae85b45b98f18595", "列车迫停", "ThreeStationTwoSection", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:47b21f9ca16d4a94a1fff1740d9d7388", "列车行驶", "ThreeStationTwoSection", List.of()));
    }

    /**
     * 手动启动过程：宿主按类型校验，成员路径经 resolveHost 解析；未注册的键返回 null
     */
    @Override
    public GromaProcessTask startManually(String defKey, GromaWorldContext ctx, BaseSimEntity host,
            Map<String, Object> argOverrides) {
        if ("dv:designView_OOXqh0GmgsYvH1ib5VE".equals(defKey) && host instanceof RainfallEntity) {
            RainfallEntity contextEntity = (RainfallEntity) host;
            return startManual24(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual25(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_218a29d6cd004955b234ad6b1bafc7b6".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual26(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_80233ba35326427aa7886a6ec6051604".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual27(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_dwEzwNgYLQ58ogyHUC3".equals(defKey) && host instanceof AreaEntity) {
            AreaEntity contextEntity = (AreaEntity) host;
            return startManual28(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_d12b2dde86bf4788848bf1c7a0f38d09".equals(defKey) && host instanceof AreaEntity) {
            AreaEntity contextEntity = (AreaEntity) host;
            return startManual29(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:rxdnGDCWlbpOGBwd3RG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual30(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:R4yssk5cauVoZXGtqkM".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual31(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:IeK32FL7HMYxvSd4PnP".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual32(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Ne04mUfbnKpBEjTlARK".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual33(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:3UULlXsUgqgKXOiinlG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual34(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_MvvyGi0LcX9iR69WM8I".equals(defKey) && host instanceof PlanGeneratorEntity) {
            PlanGeneratorEntity contextEntity = (PlanGeneratorEntity) host;
            return startManual35(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:v9LJkTS4EvrkKheijfw".equals(defKey) && host instanceof PlanGeneratorEntity) {
            PlanGeneratorEntity contextEntity = (PlanGeneratorEntity) host;
            return startManual36(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_w4boWQZLsykjPvg7DUu".equals(defKey) && host instanceof PlanExecutorEntity) {
            PlanExecutorEntity contextEntity = (PlanExecutorEntity) host;
            return startManual37(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:c5516e54061349418d8d441cd99205fc".equals(defKey) && host instanceof DiTieNeiLaoYingJiTuiYanXiTongEntity) {
            DiTieNeiLaoYingJiTuiYanXiTongEntity contextEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) host;
            return startManual38(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:d913a06eb7e04c14ba9c41839eafe57d".equals(defKey) && host instanceof DiTieNeiLaoYingJiTuiYanXiTongEntity) {
            DiTieNeiLaoYingJiTuiYanXiTongEntity contextEntity = (DiTieNeiLaoYingJiTuiYanXiTongEntity) host;
            return startManual39(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_0a49a92c3611407694eaa35026ca0977".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual40(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_e8e26cda1c2f4b209ab2652be10091b7".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual41(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_1c59dce00cd34a20a9fdd4cd86cb8a68".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual42(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_5ea06a7eec4e42ef90c092ca8a2e40d6".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual43(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_1f4da85ae43143a5b2b07e9993ec650a".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual44(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_DcjVkhPcGhRgegcUyRW".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual45(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_8fb4f5d581f048299e16111bb3a905c3".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual46(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_93b5c2afe97f4f76a72e6b7ea320098f".equals(defKey) && host instanceof TrainEntity) {
            TrainEntity contextEntity = (TrainEntity) host;
            return startManual47(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_cJDNo2vlnmlm63IXjzL".equals(defKey) && host instanceof MetroSectionEntity) {
            MetroSectionEntity contextEntity = (MetroSectionEntity) host;
            return startManual48(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_1bcaab56b04f47f9962e39f06be31530".equals(defKey) && host instanceof MetroSectionEntity) {
            MetroSectionEntity contextEntity = (MetroSectionEntity) host;
            return startManual49(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_01bf4908738a4597bfd802be4ea3af89".equals(defKey) && host instanceof StationEntity) {
            StationEntity contextEntity = (StationEntity) host;
            return startManual50(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_482a71540fef436f89877d8122f645f6".equals(defKey) && host instanceof StationEntity) {
            StationEntity contextEntity = (StationEntity) host;
            return startManual51(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:183962ea54cc481aae85b45b98f18595".equals(defKey) && host instanceof ThreeStationTwoSectionEntity) {
            ThreeStationTwoSectionEntity contextEntity = (ThreeStationTwoSectionEntity) host;
            return startManual52(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:47b21f9ca16d4a94a1fff1740d9d7388".equals(defKey) && host instanceof ThreeStationTwoSectionEntity) {
            ThreeStationTwoSectionEntity contextEntity = (ThreeStationTwoSectionEntity) host;
            return startManual53(ctx, contextEntity, contextEntity, argOverrides);
        }
        return null;
    }
}
