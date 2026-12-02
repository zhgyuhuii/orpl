package com.groma.models.smartplanningapplication.engine.runtime;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaModuleRuntime.ManualStartDescriptor;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.engine.context.SmartPlanningAppSceneWorldContext;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceCreateHuiHuaProcessTask;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceEndHuiHuaProcessTask;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceFaSongXiaoXiProcessTask;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceFetchHuiHuaXiangQingProcessTask;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceJianKangJianChaProcessTask;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceLieChuAvailableAgentProcessTask;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceLieChuHuoYueHuiHuaProcessTask;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceResponseQuanXianQingQiuProcessTask;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceZhongZhiCurrentXiaoXiProcessTask;
import com.groma.models.smartplanningapplication.engine.process.CombatIntentAnalyzeAgentAnalyzeCombatIntentProcessTask;
import com.groma.models.smartplanningapplication.engine.process.CombatPlanGenerateAgentGenerateCombatPlanProcessTask;
import com.groma.models.smartplanningapplication.engine.process.CombatPlanGenerateAgentSaveZuoZhanShuJuProcessTask;
import com.groma.models.smartplanningapplication.engine.process.FileServiceFileExistsProcessTask;
import com.groma.models.smartplanningapplication.engine.process.FileServiceFileInitProcessTask;
import com.groma.models.smartplanningapplication.engine.process.FileServiceIsFileEmptyProcessTask;
import com.groma.models.smartplanningapplication.engine.process.FileServiceReadFileLineByLineProcessTask;
import com.groma.models.smartplanningapplication.engine.process.FileServiceReadTextContentProcessTask;
import com.groma.models.smartplanningapplication.engine.process.FileTypeFileExistsProcessTask;
import com.groma.models.smartplanningapplication.engine.process.FileTypeFileInitProcessTask;
import com.groma.models.smartplanningapplication.engine.process.FileTypeIsEmptyFileProcessTask;
import com.groma.models.smartplanningapplication.engine.process.FileTypeReadTextContentProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceChuShiHuaDiTuSceneProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceChuShiHuaTimeZhouProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceDanGeObjectShangTuProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceDiTuChengXianProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceDiTuDongHuaKongZhiProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceDiTuShangYiChuObjectProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceDuoObjectShangTuProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceKongZhiTuCengShuProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceQingKongSceneProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceSheZhiYaoSuBaoZhaXiaoGuoProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceSheZhiYaoSuShanShuoXiaoGuoProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceStopYaoSuYiDongProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceTianJiaDanGeYaoSuDaoDiTuShangProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceUpdateDiTuObjectPositionJsonProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceUpdateYaoSuDanChuMianBanHtmlProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceUpdateYaoSuMianBanProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceUpdateYaoSuYangShiProcessTask;
import com.groma.models.smartplanningapplication.engine.process.GisDiTuServiceYiChuTuCengHeObjectProcessTask;
import com.groma.models.smartplanningapplication.engine.process.ProcessCatalog;
import com.groma.models.smartplanningapplication.engine.process.ScenarioConfigGenerateAgentZhiNengGenerateScenarioConfigProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerCreateSessionRecordProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerGenerateHuiHuaShuJuProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerWanChengSessionRecordProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SmartPlanningAppSceneFaQiSmartPlanningHuiHuaProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SmartPlanningSituationMapChuShiHuaCombatPlanProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SmartPlanningSituationMapChuShiHuaDiTuProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SmartPlanningSituationMapCombatPlanShangTuProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SmartPlanningSituationMapGenJuPlannedIdentifierChaXunHangXianProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SmartPlanningSituationMapGenJuPlannedIdentifierChaXunTimeProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SmartPlanningSituationMapZhanShiCombatPlanProcessTask;
import com.groma.models.smartplanningapplication.model.entity.AgentfwEntity;
import com.groma.models.smartplanningapplication.model.entity.AgentlbEntity;
import com.groma.models.smartplanningapplication.model.entity.AreaDianEntity;
import com.groma.models.smartplanningapplication.model.entity.AreaYangShiEntity;
import com.groma.models.smartplanningapplication.model.entity.BanSuiInfoEntity;
import com.groma.models.smartplanningapplication.model.entity.CombatIntentAnalyzeAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanEntity;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.DiTuDanYuanEntity;
import com.groma.models.smartplanningapplication.model.entity.DiTuZhanShiObjectEntity;
import com.groma.models.smartplanningapplication.model.entity.FeiJiDanYuanEntity;
import com.groma.models.smartplanningapplication.model.entity.FileInfoEntity;
import com.groma.models.smartplanningapplication.model.entity.FileServiceEntity;
import com.groma.models.smartplanningapplication.model.entity.FileTypeEntity;
import com.groma.models.smartplanningapplication.model.entity.GeoPointEntity;
import com.groma.models.smartplanningapplication.model.entity.GeoRegionEntity;
import com.groma.models.smartplanningapplication.model.entity.GeoRouteEntity;
import com.groma.models.smartplanningapplication.model.entity.GisDiTuServiceEntity;
import com.groma.models.smartplanningapplication.model.entity.HangXianDianEntity;
import com.groma.models.smartplanningapplication.model.entity.PointYangShiEntity;
import com.groma.models.smartplanningapplication.model.entity.RouteYangShiEntity;
import com.groma.models.smartplanningapplication.model.entity.ScenarioConfigGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionlbEntity;
import com.groma.models.smartplanningapplication.model.entity.SheShiDanYuanEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningAppSceneEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import com.groma.models.smartplanningapplication.model.entity.TargetDianEntity;
import com.groma.models.smartplanningapplication.model.entity.WaterSurfaceJianTingDanYuanEntity;
import com.groma.models.smartplanningapplication.model.entity.ZuoZhanTimeEntity;
import com.groma.models.smartplanningapplication.model.entity.api.DiTuZhanShiObjectReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;

/**
 * 模型「智能筹划应用」运行时入口（模型编码 smart-planning-application，版本 845）：事件接线、默认启动、场景沙盒与过程工厂
 */
public final class SmartPlanningApplicationModuleRuntime implements GromaModuleRuntime {
    public static final String MODEL_CODE = "smart-planning-application";

    public static final String MODEL_VERSION = "845";

    public static final String MODEL_LABEL = "智能筹划应用";

    public static final String MODEL_ID = "YQVVXLuFmS6d0IjUYH6";

    private final GromaTriggerTable triggerTable = new GromaTriggerTable();

    public SmartPlanningApplicationModuleRuntime() {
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
        // 默认启动：会话记录管理 创建后启动「生成会话数据」
        table.onDefaultStart("SessionRecordManager", java.util.List.of(), this::start1, "生成会话数据");
        // 默认启动：文件类型 创建后启动「文件初始化」
        table.onDefaultStart("FileType", java.util.List.of(), this::start2, "文件初始化");
        // 默认启动：智能筹划态势地图 创建后启动「初始化地图」
        table.onDefaultStart("SmartPlanningSituationMap", java.util.List.of(), this::start3, "初始化地图");
        // 默认启动：智能筹划应用场景 创建后启动「发起智能筹划会话」
        table.onDefaultStart("SmartPlanningAppScene", java.util.List.of(), this::start4, "发起智能筹划会话");
        // invocation 生成会话数据：会话记录.生成过程内容 [v] →「生成会话数据」
        table.onEvent("SessionRecord", "4c77be6cedca4322a0ce839509947928", "v", "", null, java.util.List.of("5761242298be45a4885a8850c654711b"), java.util.List.of(), this::start5, "生成会话数据");
        // invocation 生成会话数据：会话记录管理.9cbb9a86f3f4404ab55a4462bbc7dd8f [v] →「生成会话数据」
        table.onEvent("SessionRecordManager", "9cbb9a86f3f4404ab55a4462bbc7dd8f", "v", "", null, java.util.List.of("1afcce5747e0485f870bfb3241023b5a"), java.util.List.of(), this::start6, "生成会话数据");
        // invocation 生成会话数据：会话记录.会话状态 [v] →「生成会话数据」
        table.onEvent("SessionRecord", "55516bf05e8543f59c5f4015527bc109", "v", "", null, java.util.List.of("5761242298be45a4885a8850c654711b"), java.util.List.of(), this::start7, "生成会话数据");
        // invocation 文件初始化：文件类型.路径 [v] →「文件初始化」
        table.onEvent("FileType", "abc7c313392342d8bb2f1a44ef593248", "v", "", null, java.util.List.of(), java.util.List.of(), this::start8, "文件初始化");
        // 手动启动点：「进入会话生成状态」（类型 会话记录管理；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「创建会话记录」（类型 会话记录管理；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「更新会话过程内容」（类型 会话记录管理；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「完成会话记录」（类型 会话记录管理；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「生成作战计划」（类型 作战计划生成智能体；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「保存作战数据」（类型 作战计划生成智能体；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否存在」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断是否为空文件」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 1（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard1(GromaTriggerTable table) {
        // 手动启动点：「读取文本内容」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「作战计划上图」（类型 智能筹划态势地图；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「展示作战计划」（类型 智能筹划态势地图；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「初始化作战计划」（类型 智能筹划态势地图；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「根据计划标识查询时刻」（类型 智能筹划态势地图；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「根据计划标识查询航线」（类型 智能筹划态势地图；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「智能生成想定配置」（类型 想定配置生成智能体；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否存在」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「逐行读取文件内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否为空」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「文件初始化」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「读取文本内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「清空场景」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「停止要素移动」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「设置要素爆炸效果」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「地图上移除对象」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 2（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard2(GromaTriggerTable table) {
        // 手动启动点：「添加单个要素到地图上」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「更新地图对象位置JSON」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「设置要素闪烁效果」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「初始化地图场景」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「初始化时间轴」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「地图呈现」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「更新要素样式」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「控制图层树」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「更新要素弹出面板Html」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「更新要素面板」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「地图动画控制」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「单个对象上图」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「多对象上图」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「移除图层和对象」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「响应权限请求」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「列出可用agent」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 3（13 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard3(GromaTriggerTable table) {
        // 手动启动点：「健康检查」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「中止当前消息」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「获取会话详情」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「创建会话」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「结束会话」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「列出活跃会话」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「发送消息」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「分析作战意图」（类型 作战意图分析智能体；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「分析作战意图」（类型 智能筹划应用场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「生成作战计划」（类型 智能筹划应用场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「智能生成想定配置」（类型 智能筹划应用场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「展示作战计划」（类型 智能筹划应用场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「获取作战意图及情报信息」（类型 智能筹划应用场景；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 过程「生成会话数据」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after1(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            SessionRecordManagerGenerateHuiHuaShuJuProcessTask task) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        // 输出影响回写：本对象.会话数据 ← 过程「生成会话数据」的输出 会话数据
        contextEntity.setHuiHuaShuJu(task.getHuiHuaShuJu(), c);
    }

    /**
     * 接线启动器：启动过程「生成会话数据」，成功后执行调用点上的后置动作
     */
    private void start1(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        SessionRecordManagerGenerateHuiHuaShuJuProcessTask task = new SessionRecordManagerGenerateHuiHuaShuJuProcessTask(c, hostEntity, contextEntity.getSessionRecordList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after1(c, context, host, task));
        c.launch(task);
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
     * 接线启动器：启动过程「初始化地图」
     */
    private void start3(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        SmartPlanningSituationMapEntity contextEntity = (SmartPlanningSituationMapEntity) context;
        SmartPlanningSituationMapEntity hostEntity = (SmartPlanningSituationMapEntity) host;
        c.launch(new SmartPlanningSituationMapChuShiHuaDiTuProcessTask(c, hostEntity));
    }

    /**
     * 过程「发起智能筹划会话」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after4(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            SmartPlanningAppSceneFaQiSmartPlanningHuiHuaProcessTask task) {
        SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) context;
        // 输出影响回写：本对象.智能筹划会话 ← 过程「发起智能筹划会话」的输出 会话
        contextEntity.setSmartPlanningHuiHua(task.getHuiHua(), c);
    }

    /**
     * 接线启动器：启动过程「发起智能筹划会话」，成功后执行调用点上的后置动作
     */
    private void start4(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) context;
        SmartPlanningAppSceneEntity hostEntity = (SmartPlanningAppSceneEntity) host;
        SmartPlanningAppSceneFaQiSmartPlanningHuiHuaProcessTask task = new SmartPlanningAppSceneFaQiSmartPlanningHuiHuaProcessTask(c, hostEntity, "");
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
     * 过程「生成会话数据」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after7(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            SessionRecordManagerGenerateHuiHuaShuJuProcessTask task) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        // 输出影响回写：本对象.会话数据 ← 过程「生成会话数据」的输出 会话数据
        contextEntity.setHuiHuaShuJu(task.getHuiHuaShuJu(), c);
    }

    /**
     * 接线启动器：启动过程「生成会话数据」，成功后执行调用点上的后置动作
     */
    private void start7(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        SessionRecordManagerGenerateHuiHuaShuJuProcessTask task = new SessionRecordManagerGenerateHuiHuaShuJuProcessTask(c, hostEntity, contextEntity.getSessionRecordList(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after7(c, context, host, task));
        c.launch(task);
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
     * 手动启动过程「进入会话生成状态」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual9(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        return new SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask(c, hostEntity, null);
    }

    /**
     * 手动启动过程「创建会话记录」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual10(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        return new SessionRecordManagerCreateSessionRecordProcessTask(c, hostEntity, overrides != null && overrides.get("问题") != null ? GromaValues.toText(overrides.get("问题")) : "", null);
    }

    /**
     * 手动启动过程「更新会话过程内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual11(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        return new SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask(c, hostEntity, null, overrides != null && overrides.get("生成过程内容") != null ? GromaValues.toText(overrides.get("生成过程内容")) : "");
    }

    /**
     * 手动启动过程「完成会话记录」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual12(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        return new SessionRecordManagerWanChengSessionRecordProcessTask(c, hostEntity, null, overrides != null && overrides.get("生成结果内容") != null ? GromaValues.toText(overrides.get("生成结果内容")) : "");
    }

    /**
     * 手动启动过程「生成作战计划」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual13(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        CombatPlanGenerateAgentEntity contextEntity = (CombatPlanGenerateAgentEntity) context;
        CombatPlanGenerateAgentEntity hostEntity = (CombatPlanGenerateAgentEntity) host;
        return new CombatPlanGenerateAgentGenerateCombatPlanProcessTask(c, hostEntity, overrides != null && overrides.get("会话记录管理") != null ? (SessionRecordManagerEntity) overrides.get("会话记录管理") : null, overrides != null && overrides.get("作战命令结果") != null ? GromaValues.toText(overrides.get("作战命令结果")) : "", "", overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", "", overrides != null && overrides.get("补充内容") != null ? GromaValues.toText(overrides.get("补充内容")) : "", null);
    }

    /**
     * 手动启动过程「保存作战数据」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual14(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        CombatPlanGenerateAgentEntity contextEntity = (CombatPlanGenerateAgentEntity) context;
        CombatPlanGenerateAgentEntity hostEntity = (CombatPlanGenerateAgentEntity) host;
        return new CombatPlanGenerateAgentSaveZuoZhanShuJuProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "");
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual15(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeFileExistsProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「判断是否为空文件」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual16(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeIsEmptyFileProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual17(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeReadTextContentProcessTask(c, hostEntity, "");
    }

    /**
     * 手动启动过程「作战计划上图」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual18(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SmartPlanningSituationMapEntity contextEntity = (SmartPlanningSituationMapEntity) context;
        SmartPlanningSituationMapEntity hostEntity = (SmartPlanningSituationMapEntity) host;
        return new SmartPlanningSituationMapCombatPlanShangTuProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「展示作战计划」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual19(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SmartPlanningSituationMapEntity contextEntity = (SmartPlanningSituationMapEntity) context;
        SmartPlanningSituationMapEntity hostEntity = (SmartPlanningSituationMapEntity) host;
        return new SmartPlanningSituationMapZhanShiCombatPlanProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「初始化作战计划」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual20(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SmartPlanningSituationMapEntity contextEntity = (SmartPlanningSituationMapEntity) context;
        SmartPlanningSituationMapEntity hostEntity = (SmartPlanningSituationMapEntity) host;
        return new SmartPlanningSituationMapChuShiHuaCombatPlanProcessTask(c, hostEntity);
    }

    /**
     * 手动启动过程「根据计划标识查询时刻」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual21(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SmartPlanningSituationMapEntity contextEntity = (SmartPlanningSituationMapEntity) context;
        SmartPlanningSituationMapEntity hostEntity = (SmartPlanningSituationMapEntity) host;
        return new SmartPlanningSituationMapGenJuPlannedIdentifierChaXunTimeProcessTask(c, hostEntity, overrides != null && overrides.get("指定作战计划的计划标识") != null ? GromaValues.toText(overrides.get("指定作战计划的计划标识")) : "");
    }

    /**
     * 手动启动过程「根据计划标识查询航线」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual22(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SmartPlanningSituationMapEntity contextEntity = (SmartPlanningSituationMapEntity) context;
        SmartPlanningSituationMapEntity hostEntity = (SmartPlanningSituationMapEntity) host;
        return new SmartPlanningSituationMapGenJuPlannedIdentifierChaXunHangXianProcessTask(c, hostEntity, overrides != null && overrides.get("指定作战计划的计划标识") != null ? GromaValues.toText(overrides.get("指定作战计划的计划标识")) : "");
    }

    /**
     * 手动启动过程「智能生成想定配置」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual23(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ScenarioConfigGenerateAgentEntity contextEntity = (ScenarioConfigGenerateAgentEntity) context;
        ScenarioConfigGenerateAgentEntity hostEntity = (ScenarioConfigGenerateAgentEntity) host;
        return new ScenarioConfigGenerateAgentZhiNengGenerateScenarioConfigProcessTask(c, hostEntity, overrides != null && overrides.get("会话记录管理") != null ? (SessionRecordManagerEntity) overrides.get("会话记录管理") : null, overrides != null && overrides.get("作战计划") != null ? GromaValues.toText(overrides.get("作战计划")) : "", "", overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", "", overrides != null && overrides.get("补充内容") != null ? GromaValues.toText(overrides.get("补充内容")) : "");
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual24(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileExistsProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「逐行读取文件内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual25(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadFileLineByLineProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", 0L, "");
    }

    /**
     * 手动启动过程「判断文件是否为空」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual26(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceIsFileEmptyProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「文件初始化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual27(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileInitProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, null, "");
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual28(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadTextContentProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, "");
    }

    /**
     * 手动启动过程「清空场景」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual29(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceQingKongSceneProcessTask(c, hostEntity, overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「停止要素移动」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual30(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceStopYaoSuYiDongProcessTask(c, hostEntity, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "");
    }

    /**
     * 手动启动过程「设置要素爆炸效果」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual31(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceSheZhiYaoSuBaoZhaXiaoGuoProcessTask(c, hostEntity, overrides != null && overrides.get("缩放") != null ? GromaValues.toDouble(overrides.get("缩放")) : 0.0D, overrides != null && overrides.get("图片") != null ? GromaValues.toText(overrides.get("图片")) : "", overrides != null && overrides.get("开始时间") != null ? GromaValues.toText(overrides.get("开始时间")) : "", overrides != null && overrides.get("持续时间") != null ? GromaValues.toDouble(overrides.get("持续时间")) : 0.0D, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「地图上移除对象」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual32(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceDiTuShangYiChuObjectProcessTask(c, hostEntity, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「添加单个要素到地图上」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual33(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceTianJiaDanGeYaoSuDaoDiTuShangProcessTask(c, hostEntity, overrides != null && overrides.get("单个要素信息") != null ? GromaValues.toText(overrides.get("单个要素信息")) : "");
    }

    /**
     * 手动启动过程「更新地图对象位置JSON」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual34(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceUpdateDiTuObjectPositionJsonProcessTask(c, hostEntity, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("时间坐标") != null ? GromaValues.toText(overrides.get("时间坐标")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「设置要素闪烁效果」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual35(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceSheZhiYaoSuShanShuoXiaoGuoProcessTask(c, hostEntity, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "", overrides != null && overrides.get("步长") != null ? GromaValues.toDouble(overrides.get("步长")) : 0.0D, overrides != null && overrides.get("最大透明度") != null ? GromaValues.toDouble(overrides.get("最大透明度")) : 0.0D, overrides != null && overrides.get("颜色") != null ? GromaValues.toText(overrides.get("颜色")) : "", overrides != null && overrides.get("时间") != null ? GromaValues.toDouble(overrides.get("时间")) : 0.0D);
    }

    /**
     * 手动启动过程「初始化地图场景」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual36(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceChuShiHuaDiTuSceneProcessTask(c, hostEntity, overrides != null && overrides.get("当前时间") != null ? GromaValues.toText(overrides.get("当前时间")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "", overrides != null && overrides.get("是否仅渲染3D模式") != null ? GromaValues.toText(overrides.get("是否仅渲染3D模式")) : "", overrides != null && overrides.get("开始时间") != null ? GromaValues.toText(overrides.get("开始时间")) : "", overrides != null && overrides.get("俯仰角度值") != null ? GromaValues.toDouble(overrides.get("俯仰角度值")) : 0.0D, overrides != null && overrides.get("当前动画速度") != null ? GromaValues.toDouble(overrides.get("当前动画速度")) : 0.0D, overrides != null && overrides.get("方向角度值") != null ? GromaValues.toDouble(overrides.get("方向角度值")) : 0.0D, overrides != null && overrides.get("停止时间") != null ? GromaValues.toText(overrides.get("停止时间")) : "", overrides != null && overrides.get("翻滚角度值") != null ? GromaValues.toDouble(overrides.get("翻滚角度值")) : 0.0D, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("中心坐标纬度") != null ? GromaValues.toDouble(overrides.get("中心坐标纬度")) : 0.0D, overrides != null && overrides.get("是否开启时钟动画") != null ? GromaValues.toText(overrides.get("是否开启时钟动画")) : "", overrides != null && overrides.get("中心坐标高度") != null ? GromaValues.toDouble(overrides.get("中心坐标高度")) : 0.0D, overrides != null && overrides.get("是否显示太阳") != null ? GromaValues.toText(overrides.get("是否显示太阳")) : "", overrides != null && overrides.get("中心坐标经度") != null ? GromaValues.toDouble(overrides.get("中心坐标经度")) : 0.0D, overrides != null && overrides.get("是否显示月亮") != null ? GromaValues.toText(overrides.get("是否显示月亮")) : "");
    }

    /**
     * 手动启动过程「初始化时间轴」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual37(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceChuShiHuaTimeZhouProcessTask(c, hostEntity, overrides != null && overrides.get("结束时间") != null ? GromaValues.toText(overrides.get("结束时间")) : "", overrides != null && overrides.get("开始时间") != null ? GromaValues.toText(overrides.get("开始时间")) : "");
    }

    /**
     * 手动启动过程「地图呈现」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual38(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceDiTuChengXianProcessTask(c, hostEntity, overrides != null && overrides.get("地理信息") != null ? GromaValues.toText(overrides.get("地理信息")) : "");
    }

    /**
     * 手动启动过程「更新要素样式」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual39(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceUpdateYaoSuYangShiProcessTask(c, hostEntity, overrides != null && overrides.get("是否贴地") != null ? GromaValues.toText(overrides.get("是否贴地")) : "", overrides != null && overrides.get("图形类型") != null ? GromaValues.toText(overrides.get("图形类型")) : "", overrides != null && overrides.get("透明度") != null ? GromaValues.toDouble(overrides.get("透明度")) : 0.0D, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "", overrides != null && overrides.get("颜色") != null ? GromaValues.toText(overrides.get("颜色")) : "");
    }

    /**
     * 手动启动过程「控制图层树」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual40(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceKongZhiTuCengShuProcessTask(c, hostEntity, overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "", overrides != null && overrides.get("是否显示") != null ? GromaValues.toText(overrides.get("是否显示")) : "");
    }

    /**
     * 手动启动过程「更新要素弹出面板Html」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual41(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceUpdateYaoSuDanChuMianBanHtmlProcessTask(c, hostEntity, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("要素信息") != null ? GromaValues.toText(overrides.get("要素信息")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「更新要素面板」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual42(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceUpdateYaoSuMianBanProcessTask(c, hostEntity, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「地图动画控制」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual43(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceDiTuDongHuaKongZhiProcessTask(c, hostEntity, overrides != null && overrides.get("控制类型") != null ? GromaValues.toText(overrides.get("控制类型")) : "");
    }

    /**
     * 手动启动过程「单个对象上图」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual44(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceDanGeObjectShangTuProcessTask(c, hostEntity, overrides != null && overrides.get("地图展示对象") != null ? (DiTuZhanShiObjectReadOnly) overrides.get("地图展示对象") : null);
    }

    /**
     * 手动启动过程「多对象上图」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual45(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceDuoObjectShangTuProcessTask(c, hostEntity, overrides != null && overrides.get("地图展示对象") != null ? (List<DiTuZhanShiObjectEntity>) overrides.get("地图展示对象") : new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「移除图层和对象」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual46(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceYiChuTuCengHeObjectProcessTask(c, hostEntity, overrides != null && overrides.get("图层") != null ? GromaValues.toText(overrides.get("图层")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「响应权限请求」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual47(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceResponseQuanXianQingQiuProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", overrides != null && overrides.get("决定(allow/deny)") != null ? GromaValues.toText(overrides.get("决定(allow/deny)")) : "", overrides != null && overrides.get("请求id") != null ? GromaValues.toText(overrides.get("请求id")) : "", overrides != null && overrides.get("原因") != null ? GromaValues.toText(overrides.get("原因")) : "", false);
    }

    /**
     * 手动启动过程「列出可用agent」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual48(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceLieChuAvailableAgentProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「健康检查」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual49(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceJianKangJianChaProcessTask(c, hostEntity, "", "");
    }

    /**
     * 手动启动过程「中止当前消息」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual50(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceZhongZhiCurrentXiaoXiProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", false);
    }

    /**
     * 手动启动过程「获取会话详情」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual51(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceFetchHuiHuaXiangQingProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", "", "", "", "");
    }

    /**
     * 手动启动过程「创建会话」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual52(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceCreateHuiHuaProcessTask(c, hostEntity, overrides != null && overrides.get("agent名称") != null ? GromaValues.toText(overrides.get("agent名称")) : "", "", overrides != null && overrides.get("工作路径") != null ? GromaValues.toText(overrides.get("工作路径")) : "", "", "");
    }

    /**
     * 手动启动过程「结束会话」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual53(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceEndHuiHuaProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "");
    }

    /**
     * 手动启动过程「列出活跃会话」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual54(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceLieChuHuoYueHuiHuaProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「发送消息」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual55(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceFaSongXiaoXiProcessTask(c, hostEntity, overrides != null && overrides.get("请求文字") != null ? GromaValues.toText(overrides.get("请求文字")) : "", "", "", overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", "", "", "", 0L, "", "", "", false);
    }

    /**
     * 手动启动过程「分析作战意图」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual56(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        CombatIntentAnalyzeAgentEntity contextEntity = (CombatIntentAnalyzeAgentEntity) context;
        CombatIntentAnalyzeAgentEntity hostEntity = (CombatIntentAnalyzeAgentEntity) host;
        return new CombatIntentAnalyzeAgentAnalyzeCombatIntentProcessTask(c, hostEntity, overrides != null && overrides.get("会话记录管理") != null ? (SessionRecordManagerEntity) overrides.get("会话记录管理") : null, overrides != null && overrides.get("问题内容") != null ? GromaValues.toText(overrides.get("问题内容")) : "", overrides != null && overrides.get("补充内容") != null ? GromaValues.toText(overrides.get("补充内容")) : "", "", overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", "");
    }

    /**
     * 手动启动「分析作战意图」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after57(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            CombatIntentAnalyzeAgentAnalyzeCombatIntentProcessTask task) {
        SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) context;
        // 输出影响回写：本对象.作战意图分析过程 ← 过程「分析作战意图」的输出 作战意图分析过程
        contextEntity.setCombatIntentAnalyzeProcedure(task.getCombatIntentAnalyzeProcedure(), c);
        // 输出影响回写：本对象.作战意图分析结果 ← 过程「分析作战意图」的输出 作战意图结果
        contextEntity.setCombatIntentAnalyzeResult(task.getCombatIntentResult(), c);
    }

    /**
     * 手动启动过程「分析作战意图」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual57(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) context;
        CombatIntentAnalyzeAgentEntity hostEntity = (CombatIntentAnalyzeAgentEntity) host;
        CombatIntentAnalyzeAgentAnalyzeCombatIntentProcessTask task = new CombatIntentAnalyzeAgentAnalyzeCombatIntentProcessTask(c, hostEntity, overrides != null && overrides.get("会话记录管理") != null ? (SessionRecordManagerEntity) overrides.get("会话记录管理") : contextEntity.getSessionRecordManager(), overrides != null && overrides.get("问题内容") != null ? GromaValues.toText(overrides.get("问题内容")) : contextEntity.getCombatIntentJiQingBaoInfo(), overrides != null && overrides.get("补充内容") != null ? GromaValues.toText(overrides.get("补充内容")) : contextEntity.getCombatIntentBuChongContent(), "", overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : contextEntity.getSmartPlanningHuiHua(), "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after57(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「生成作战计划」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after58(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            CombatPlanGenerateAgentGenerateCombatPlanProcessTask task) {
        SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) context;
        // 输出影响回写：本对象.作战计划生成过程 ← 过程「生成作战计划」的输出 作战计划生成过程
        contextEntity.setCombatPlanGenerateProcedure(task.getCombatPlanGenerateProcedure(), c);
        // 输出影响回写：本对象.作战计划生成结果 ← 过程「生成作战计划」的输出 作战计划
        contextEntity.setCombatPlanGenerateResult(task.getCombatPlan(), c);
        // 输出影响回写：本对象.智能筹划态势地图 ← 过程「生成作战计划」的输出 智能筹划态势地图
        contextEntity.setSmartPlanningSituationMap(task.getSmartPlanningSituationMap(), c);
    }

    /**
     * 手动启动过程「生成作战计划」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual58(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) context;
        CombatPlanGenerateAgentEntity hostEntity = (CombatPlanGenerateAgentEntity) host;
        CombatPlanGenerateAgentGenerateCombatPlanProcessTask task = new CombatPlanGenerateAgentGenerateCombatPlanProcessTask(c, hostEntity, overrides != null && overrides.get("会话记录管理") != null ? (SessionRecordManagerEntity) overrides.get("会话记录管理") : contextEntity.getSessionRecordManager(), overrides != null && overrides.get("作战命令结果") != null ? GromaValues.toText(overrides.get("作战命令结果")) : contextEntity.getCombatIntentAnalyzeResult(), "", overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : contextEntity.getSmartPlanningHuiHua(), "", overrides != null && overrides.get("补充内容") != null ? GromaValues.toText(overrides.get("补充内容")) : contextEntity.getCombatPlanBuChongContent(), null);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after58(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「智能生成想定配置」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after59(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ScenarioConfigGenerateAgentZhiNengGenerateScenarioConfigProcessTask task) {
        SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) context;
        // 输出影响回写：本对象.想定配置生成过程 ← 过程「智能生成想定配置」的输出 输出内容
        contextEntity.setScenarioConfigGenerateProcedure(task.getShuChuContent(), c);
        // 输出影响回写：本对象.想定配置结果 ← 过程「智能生成想定配置」的输出 想定配置结果
        contextEntity.setScenarioConfigResult(task.getScenarioConfigResult(), c);
    }

    /**
     * 手动启动过程「智能生成想定配置」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual59(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) context;
        ScenarioConfigGenerateAgentEntity hostEntity = (ScenarioConfigGenerateAgentEntity) host;
        ScenarioConfigGenerateAgentZhiNengGenerateScenarioConfigProcessTask task = new ScenarioConfigGenerateAgentZhiNengGenerateScenarioConfigProcessTask(c, hostEntity, overrides != null && overrides.get("会话记录管理") != null ? (SessionRecordManagerEntity) overrides.get("会话记录管理") : contextEntity.getSessionRecordManager(), overrides != null && overrides.get("作战计划") != null ? GromaValues.toText(overrides.get("作战计划")) : contextEntity.getCombatPlanGenerateResult(), "", overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : contextEntity.getSmartPlanningHuiHua(), "", overrides != null && overrides.get("补充内容") != null ? GromaValues.toText(overrides.get("补充内容")) : contextEntity.getXiangDingGenerateBuChongContent());
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after59(c, context, host, task));
        return task;
    }

    /**
     * 手动启动过程「展示作战计划」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual60(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) context;
        SmartPlanningSituationMapEntity hostEntity = (SmartPlanningSituationMapEntity) host;
        return new SmartPlanningSituationMapZhanShiCombatPlanProcessTask(c, hostEntity);
    }

    /**
     * 手动启动「获取作战意图及情报信息」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after61(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoProcessTask task) {
        SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) context;
        // 输出影响回写：本对象.作战意图及情报信息 ← 过程「获取作战意图及情报信息」的输出 请求文字
        contextEntity.setCombatIntentJiQingBaoInfo(task.getQingQiuWenZi(), c);
    }

    /**
     * 手动启动过程「获取作战意图及情报信息」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual61(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) context;
        SmartPlanningAppSceneEntity hostEntity = (SmartPlanningAppSceneEntity) host;
        SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoProcessTask task = new SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoProcessTask(c, hostEntity, overrides != null && overrides.get("意图") != null ? GromaValues.toText(overrides.get("意图")) : contextEntity.getWoFangYiTu(), "", overrides != null && overrides.get("约束") != null ? GromaValues.toText(overrides.get("约束")) : contextEntity.getYueShu(), overrides != null && overrides.get("兵力") != null ? GromaValues.toText(overrides.get("兵力")) : contextEntity.getWoFangAvailableBingLi(), overrides != null && overrides.get("敌方情报") != null ? GromaValues.toText(overrides.get("敌方情报")) : contextEntity.getDiFangQingBao());
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after61(c, context, host, task));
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
        return List.of(new GromaModuleRuntime.SceneDescriptor("smartPlanningAppScene", "智能筹划应用场景", "方圆运行场景：智能筹划应用场景", "hC1vBfHTMO5wGNwivnD"));
    }

    @Override
    public GromaWorldContext createSession(String sceneCode, String sessionId, long startEpochMs,
            long finalStepMs, long seed, Map<String, Object> initialOverrides) {
        switch (sceneCode) {
            case "smartPlanningAppScene" -> {
                return new SmartPlanningAppSceneWorldContext(this, sessionId, startEpochMs, finalStepMs, seed, initialOverrides);
            }
            default -> throw new IllegalArgumentException("SCENE_NOT_FOUND: 场景不存在 " + sceneCode);
        }
    }

    @Override
    public BaseSimEntity newEntity(String typeCode, String instanceId) {
        switch (typeCode) {
            case "SessionRecordManager" -> {
                return new SessionRecordManagerEntity(instanceId);
            }
            case "CombatPlanGenerateAgent" -> {
                return new CombatPlanGenerateAgentEntity(instanceId);
            }
            case "GeoRoute" -> {
                return new GeoRouteEntity(instanceId);
            }
            case "AreaYangShi" -> {
                return new AreaYangShiEntity(instanceId);
            }
            case "AreaDian" -> {
                return new AreaDianEntity(instanceId);
            }
            case "FileType" -> {
                return new FileTypeEntity(instanceId);
            }
            case "GeoRegion" -> {
                return new GeoRegionEntity(instanceId);
            }
            case "DiTuZhanShiObject" -> {
                return new DiTuZhanShiObjectEntity(instanceId);
            }
            case "HangXianDian" -> {
                return new HangXianDianEntity(instanceId);
            }
            case "SmartPlanningSituationMap" -> {
                return new SmartPlanningSituationMapEntity(instanceId);
            }
            case "TargetDian" -> {
                return new TargetDianEntity(instanceId);
            }
            case "ScenarioConfigGenerateAgent" -> {
                return new ScenarioConfigGenerateAgentEntity(instanceId);
            }
            case "FileService" -> {
                return new FileServiceEntity(instanceId);
            }
            case "ZuoZhanTime" -> {
                return new ZuoZhanTimeEntity(instanceId);
            }
            case "BanSuiInfo" -> {
                return new BanSuiInfoEntity(instanceId);
            }
            case "SheShiDanYuan" -> {
                return new SheShiDanYuanEntity(instanceId);
            }
            case "GisDiTuService" -> {
                return new GisDiTuServiceEntity(instanceId);
            }
            case "Agentfw" -> {
                return new AgentfwEntity(instanceId);
            }
            case "FeiJiDanYuan" -> {
                return new FeiJiDanYuanEntity(instanceId);
            }
            case "DiTuDanYuan" -> {
                return new DiTuDanYuanEntity(instanceId);
            }
            case "SessionRecord" -> {
                return new SessionRecordEntity(instanceId);
            }
            case "GeoPoint" -> {
                return new GeoPointEntity(instanceId);
            }
            case "CombatIntentAnalyzeAgent" -> {
                return new CombatIntentAnalyzeAgentEntity(instanceId);
            }
            case "Sessionlb" -> {
                return new SessionlbEntity(instanceId);
            }
            case "CombatPlan" -> {
                return new CombatPlanEntity(instanceId);
            }
            case "FileInfo" -> {
                return new FileInfoEntity(instanceId);
            }
            case "RouteYangShi" -> {
                return new RouteYangShiEntity(instanceId);
            }
            case "PointYangShi" -> {
                return new PointYangShiEntity(instanceId);
            }
            case "Agentlb" -> {
                return new AgentlbEntity(instanceId);
            }
            case "WaterSurfaceJianTingDanYuan" -> {
                return new WaterSurfaceJianTingDanYuanEntity(instanceId);
            }
            case "SmartPlanningAppScene" -> {
                return new SmartPlanningAppSceneEntity(instanceId);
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
        if ("ent:b2ebdc49f50d405c9f7eb7fabc64425a".equals(defKey) && context instanceof SessionRecordManagerEntity) {
            task.setCompletionHook(() -> after1(ctx, context, host, (SessionRecordManagerGenerateHuiHuaShuJuProcessTask) task));
            return;
        }
        if ("dv:designView_QpMddt64lf9nq5ocW8e".equals(defKey) && context instanceof SmartPlanningAppSceneEntity) {
            task.setCompletionHook(() -> after4(ctx, context, host, (SmartPlanningAppSceneFaQiSmartPlanningHuiHuaProcessTask) task));
            return;
        }
        if ("dv:designView_sStKqPkGbf4cJ21HM2Y".equals(defKey) && context instanceof SmartPlanningAppSceneEntity) {
            task.setCompletionHook(() -> after57(ctx, context, host, (CombatIntentAnalyzeAgentAnalyzeCombatIntentProcessTask) task));
            return;
        }
        if ("dv:designView_SQ1zjnPyPr9sSJUi3Jo".equals(defKey) && context instanceof SmartPlanningAppSceneEntity) {
            task.setCompletionHook(() -> after58(ctx, context, host, (CombatPlanGenerateAgentGenerateCombatPlanProcessTask) task));
            return;
        }
        if ("dv:designView_l3jOsN5UyZboKvv4CEn".equals(defKey) && context instanceof SmartPlanningAppSceneEntity) {
            task.setCompletionHook(() -> after59(ctx, context, host, (ScenarioConfigGenerateAgentZhiNengGenerateScenarioConfigProcessTask) task));
            return;
        }
        if ("dv:designView_098e0e35b31149b1bef22e1542d5e836".equals(defKey) && context instanceof SmartPlanningAppSceneEntity) {
            task.setCompletionHook(() -> after61(ctx, context, host, (SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoProcessTask) task));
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
        return List.of(new GromaModuleRuntime.ManualStartDescriptor("dv:designView_49130369d486494e80d32e493a7fec18", "进入会话生成状态", "SessionRecordManager", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_fb878ed350e7446d8b1c61f3085adc5d", "创建会话记录", "SessionRecordManager", List.of("问题")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_4a83da89361a47bd80c375671992e3a9", "更新会话过程内容", "SessionRecordManager", List.of("生成过程内容")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_99f1c9152d144fc29680623f4a9928ad", "完成会话记录", "SessionRecordManager", List.of("生成结果内容")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_SQ1zjnPyPr9sSJUi3Jo", "生成作战计划", "CombatPlanGenerateAgent", List.of("会话记录管理", "作战命令结果", "会话id", "补充内容")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_d7aad8c1512b4d44ac1ac2134f6d5bdd", "保存作战数据", "CombatPlanGenerateAgent", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3", "判断文件是否存在", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_218a29d6cd004955b234ad6b1bafc7b6", "判断是否为空文件", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_80233ba35326427aa7886a6ec6051604", "读取文本内容", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_f3cea3408673443a82ccb55a198dc375", "作战计划上图", "SmartPlanningSituationMap", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_25ccd121ed1c42a7a52713bd7b2444a6", "展示作战计划", "SmartPlanningSituationMap", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_47ebdb7717294585af1ddde5d1f06a23", "初始化作战计划", "SmartPlanningSituationMap", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_5c8cf405133443d59650df66e7411300", "根据计划标识查询时刻", "SmartPlanningSituationMap", List.of("指定作战计划的计划标识")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_c6c98d45064d47f5b186fc0b5724569c", "根据计划标识查询航线", "SmartPlanningSituationMap", List.of("指定作战计划的计划标识")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_l3jOsN5UyZboKvv4CEn", "智能生成想定配置", "ScenarioConfigGenerateAgent", List.of("会话记录管理", "作战计划", "会话id", "补充内容")), new GromaModuleRuntime.ManualStartDescriptor("ent:rxdnGDCWlbpOGBwd3RG", "判断文件是否存在", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:R4yssk5cauVoZXGtqkM", "逐行读取文件内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:IeK32FL7HMYxvSd4PnP", "判断文件是否为空", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:Ne04mUfbnKpBEjTlARK", "文件初始化", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:3UULlXsUgqgKXOiinlG", "读取文本内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:PMH0PRDS5GljpsOF6fj", "清空场景", "GisDiTuService", List.of("主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:Ly7TliEA6etBwHGJs2F", "停止要素移动", "GisDiTuService", List.of("标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:xfOgJxPRy8mUxortBwW", "设置要素爆炸效果", "GisDiTuService", List.of("缩放", "图片", "开始时间", "持续时间", "标识", "主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:VBueTjXkPFZsI9kyxvN", "地图上移除对象", "GisDiTuService", List.of("标识", "主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:ewCDQksodRRI02RURSE", "添加单个要素到地图上", "GisDiTuService", List.of("单个要素信息")), new GromaModuleRuntime.ManualStartDescriptor("ent:KgcFJsXXKA7d9PJ52hq", "更新地图对象位置JSON", "GisDiTuService", List.of("标识", "时间坐标", "主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:OVrUDhb8B63U2R7pAHc", "设置要素闪烁效果", "GisDiTuService", List.of("标识", "主题", "步长", "最大透明度", "颜色", "时间")), new GromaModuleRuntime.ManualStartDescriptor("ent:7C0bxcDfdgUwxNIYDtT", "初始化地图场景", "GisDiTuService", List.of("当前时间", "主题", "是否仅渲染3D模式", "开始时间", "俯仰角度值", "当前动画速度", "方向角度值", "停止时间", "翻滚角度值", "标识", "中心坐标纬度", "是否开启时钟动画", "中心坐标高度", "是否显示太阳", "中心坐标经度", "是否显示月亮")), new GromaModuleRuntime.ManualStartDescriptor("ent:Xd9HNb3GDD6iHzBnyyr", "初始化时间轴", "GisDiTuService", List.of("结束时间", "开始时间")), new GromaModuleRuntime.ManualStartDescriptor("ent:jKcxdyhDaxyJkn3hu9n", "地图呈现", "GisDiTuService", List.of("地理信息")), new GromaModuleRuntime.ManualStartDescriptor("ent:Vr9Fc18cQwCWaDaCHfH", "更新要素样式", "GisDiTuService", List.of("是否贴地", "图形类型", "透明度", "标识", "主题", "颜色")), new GromaModuleRuntime.ManualStartDescriptor("ent:T1AeolPYr3x0aly1Bx0", "控制图层树", "GisDiTuService", List.of("主题", "是否显示")), new GromaModuleRuntime.ManualStartDescriptor("ent:rJaDutEkN44oYKuki55", "更新要素弹出面板Html", "GisDiTuService", List.of("标识", "要素信息", "主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:6hAPQC0t1vsWD9ejqeV", "更新要素面板", "GisDiTuService", List.of("标识", "主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:QQS0PWO1q0NBAZDEg6b", "地图动画控制", "GisDiTuService", List.of("控制类型")), new GromaModuleRuntime.ManualStartDescriptor("ent:bd0iFaB2smnrylwXXeZ", "单个对象上图", "GisDiTuService", List.of("地图展示对象")), new GromaModuleRuntime.ManualStartDescriptor("ent:d8vwUXZE4jxdD6hzWoT", "多对象上图", "GisDiTuService", List.of("地图展示对象")), new GromaModuleRuntime.ManualStartDescriptor("ent:UIldc3bQC7D4w3VRGda", "移除图层和对象", "GisDiTuService", List.of("图层", "主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:VQqMpq3XBQ6jtkxZR47", "响应权限请求", "Agentfw", List.of("会话id", "决定(allow/deny)", "请求id", "原因")), new GromaModuleRuntime.ManualStartDescriptor("ent:QJsYCzHU5eiWKjxYiqr", "列出可用agent", "Agentfw", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:ubmhhAoQVtHwWA4gM1h", "健康检查", "Agentfw", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:ngFBq8qkGGHEivVx96u", "中止当前消息", "Agentfw", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("ent:UWZHPC5VngSnMdV3mRz", "获取会话详情", "Agentfw", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("ent:U5LBQc1EkEarJ9G0Ax1", "创建会话", "Agentfw", List.of("agent名称", "工作路径")), new GromaModuleRuntime.ManualStartDescriptor("ent:GLP6T2qCmkI1SGEAIyd", "结束会话", "Agentfw", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("ent:JQk3dCcQqbbCbtFG74s", "列出活跃会话", "Agentfw", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:ZeCj00JtrYEsei04BFW", "发送消息", "Agentfw", List.of("请求文字", "会话id")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_sStKqPkGbf4cJ21HM2Y", "分析作战意图", "CombatIntentAnalyzeAgent", List.of("会话记录管理", "问题内容", "补充内容", "会话id")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_sStKqPkGbf4cJ21HM2Y", "分析作战意图", "SmartPlanningAppScene", List.of("会话记录管理", "问题内容", "补充内容", "会话id")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_SQ1zjnPyPr9sSJUi3Jo", "生成作战计划", "SmartPlanningAppScene", List.of("会话记录管理", "作战命令结果", "会话id", "补充内容")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_l3jOsN5UyZboKvv4CEn", "智能生成想定配置", "SmartPlanningAppScene", List.of("会话记录管理", "作战计划", "会话id", "补充内容")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_25ccd121ed1c42a7a52713bd7b2444a6", "展示作战计划", "SmartPlanningAppScene", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_098e0e35b31149b1bef22e1542d5e836", "获取作战意图及情报信息", "SmartPlanningAppScene", List.of("意图", "约束", "兵力", "敌方情报")));
    }

    /**
     * 手动启动过程：宿主按类型校验，成员路径经 resolveHost 解析；未注册的键返回 null
     */
    @Override
    public GromaProcessTask startManually(String defKey, GromaWorldContext ctx, BaseSimEntity host,
            Map<String, Object> argOverrides) {
        if ("dv:designView_49130369d486494e80d32e493a7fec18".equals(defKey) && host instanceof SessionRecordManagerEntity) {
            SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) host;
            return startManual9(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_fb878ed350e7446d8b1c61f3085adc5d".equals(defKey) && host instanceof SessionRecordManagerEntity) {
            SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) host;
            return startManual10(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_4a83da89361a47bd80c375671992e3a9".equals(defKey) && host instanceof SessionRecordManagerEntity) {
            SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) host;
            return startManual11(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_99f1c9152d144fc29680623f4a9928ad".equals(defKey) && host instanceof SessionRecordManagerEntity) {
            SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) host;
            return startManual12(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_SQ1zjnPyPr9sSJUi3Jo".equals(defKey) && host instanceof CombatPlanGenerateAgentEntity) {
            CombatPlanGenerateAgentEntity contextEntity = (CombatPlanGenerateAgentEntity) host;
            return startManual13(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_d7aad8c1512b4d44ac1ac2134f6d5bdd".equals(defKey) && host instanceof CombatPlanGenerateAgentEntity) {
            CombatPlanGenerateAgentEntity contextEntity = (CombatPlanGenerateAgentEntity) host;
            return startManual14(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual15(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_218a29d6cd004955b234ad6b1bafc7b6".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual16(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_80233ba35326427aa7886a6ec6051604".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual17(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_f3cea3408673443a82ccb55a198dc375".equals(defKey) && host instanceof SmartPlanningSituationMapEntity) {
            SmartPlanningSituationMapEntity contextEntity = (SmartPlanningSituationMapEntity) host;
            return startManual18(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_25ccd121ed1c42a7a52713bd7b2444a6".equals(defKey) && host instanceof SmartPlanningSituationMapEntity) {
            SmartPlanningSituationMapEntity contextEntity = (SmartPlanningSituationMapEntity) host;
            return startManual19(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_47ebdb7717294585af1ddde5d1f06a23".equals(defKey) && host instanceof SmartPlanningSituationMapEntity) {
            SmartPlanningSituationMapEntity contextEntity = (SmartPlanningSituationMapEntity) host;
            return startManual20(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_5c8cf405133443d59650df66e7411300".equals(defKey) && host instanceof SmartPlanningSituationMapEntity) {
            SmartPlanningSituationMapEntity contextEntity = (SmartPlanningSituationMapEntity) host;
            return startManual21(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_c6c98d45064d47f5b186fc0b5724569c".equals(defKey) && host instanceof SmartPlanningSituationMapEntity) {
            SmartPlanningSituationMapEntity contextEntity = (SmartPlanningSituationMapEntity) host;
            return startManual22(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_l3jOsN5UyZboKvv4CEn".equals(defKey) && host instanceof ScenarioConfigGenerateAgentEntity) {
            ScenarioConfigGenerateAgentEntity contextEntity = (ScenarioConfigGenerateAgentEntity) host;
            return startManual23(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:rxdnGDCWlbpOGBwd3RG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual24(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:R4yssk5cauVoZXGtqkM".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual25(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:IeK32FL7HMYxvSd4PnP".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual26(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Ne04mUfbnKpBEjTlARK".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual27(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:3UULlXsUgqgKXOiinlG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual28(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:PMH0PRDS5GljpsOF6fj".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual29(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Ly7TliEA6etBwHGJs2F".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual30(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:xfOgJxPRy8mUxortBwW".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual31(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:VBueTjXkPFZsI9kyxvN".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual32(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:ewCDQksodRRI02RURSE".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual33(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:KgcFJsXXKA7d9PJ52hq".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual34(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:OVrUDhb8B63U2R7pAHc".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual35(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:7C0bxcDfdgUwxNIYDtT".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual36(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Xd9HNb3GDD6iHzBnyyr".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual37(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:jKcxdyhDaxyJkn3hu9n".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual38(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Vr9Fc18cQwCWaDaCHfH".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual39(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:T1AeolPYr3x0aly1Bx0".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual40(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:rJaDutEkN44oYKuki55".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual41(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:6hAPQC0t1vsWD9ejqeV".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual42(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:QQS0PWO1q0NBAZDEg6b".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual43(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:bd0iFaB2smnrylwXXeZ".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual44(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:d8vwUXZE4jxdD6hzWoT".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual45(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:UIldc3bQC7D4w3VRGda".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual46(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:VQqMpq3XBQ6jtkxZR47".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual47(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:QJsYCzHU5eiWKjxYiqr".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual48(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:ubmhhAoQVtHwWA4gM1h".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual49(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:ngFBq8qkGGHEivVx96u".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual50(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:UWZHPC5VngSnMdV3mRz".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual51(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:U5LBQc1EkEarJ9G0Ax1".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual52(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:GLP6T2qCmkI1SGEAIyd".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual53(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:JQk3dCcQqbbCbtFG74s".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual54(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:ZeCj00JtrYEsei04BFW".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual55(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_sStKqPkGbf4cJ21HM2Y".equals(defKey) && host instanceof CombatIntentAnalyzeAgentEntity) {
            CombatIntentAnalyzeAgentEntity contextEntity = (CombatIntentAnalyzeAgentEntity) host;
            return startManual56(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_sStKqPkGbf4cJ21HM2Y".equals(defKey) && host instanceof SmartPlanningAppSceneEntity) {
            SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("3Kgm6syuRxTdlWwIy4h"));
            return hostEntity == null ? null : startManual57(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_SQ1zjnPyPr9sSJUi3Jo".equals(defKey) && host instanceof SmartPlanningAppSceneEntity) {
            SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("1aIY5v8TLn4v8QrWb8H"));
            return hostEntity == null ? null : startManual58(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_l3jOsN5UyZboKvv4CEn".equals(defKey) && host instanceof SmartPlanningAppSceneEntity) {
            SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("fb59Eq0VfysDAyHx7pO"));
            return hostEntity == null ? null : startManual59(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_25ccd121ed1c42a7a52713bd7b2444a6".equals(defKey) && host instanceof SmartPlanningAppSceneEntity) {
            SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("13f26153bfb3432b88c312b4f1a66da9"));
            return hostEntity == null ? null : startManual60(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_098e0e35b31149b1bef22e1542d5e836".equals(defKey) && host instanceof SmartPlanningAppSceneEntity) {
            SmartPlanningAppSceneEntity contextEntity = (SmartPlanningAppSceneEntity) host;
            return startManual61(ctx, contextEntity, contextEntity, argOverrides);
        }
        return null;
    }
}
