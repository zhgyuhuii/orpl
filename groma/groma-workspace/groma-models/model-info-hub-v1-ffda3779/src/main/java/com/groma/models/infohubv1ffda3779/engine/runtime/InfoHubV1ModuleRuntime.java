package com.groma.models.infohubv1ffda3779.engine.runtime;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaModuleRuntime.ManualStartDescriptor;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaTriggerTable;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.context.DefaultSceneWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.AgentServiceCreateHuiHuaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.AgentServiceEndHuiHuaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.AgentServiceFaSongXiaoXiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.AgentServiceFetchHuiHuaXiangQingProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.AgentServiceJianKangJianChaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.AgentServiceLieChuAvailableAgentProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.AgentServiceLieChuHuoYueHuiHuaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.AgentServiceResponseQuanXianQingQiuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.AgentServiceZhongZhiCurrentXiaoXiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiCreateDingQiBaoGaoTaskProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiCreateShiJianTuiSongGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiDingQiBaoGaoTaskProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiDingQiBaoGaoTaskXiangQingProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiQiYongHuoZheTingYongDingQiBaoGaoTaskProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiQiYongHuoZheTingYongShiJianTuiSongGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiShanChuDingQiBaoGaoTaskProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiShanChuDingShiJianTuiSongGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeXiangQingProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiXiuGaiDingQiBaoGaoTaskProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.BaoGaoGeneratePeiZhiXiuGaiShiJianTuiSongGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ChaXunMeiRiBaoGaoXiangQingProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.DaMoXingWenDaExecuteHuiDaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.DingShiBaoGaoTaskCaiJiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.FileServiceFileExistsProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.FileServiceFileInitProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.FileServiceIsFileEmptyProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.FileServiceReadFileLineByLineProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.FileServiceReadTextContentProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.FileTypeFileExistsProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.FileTypeFileInitProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.FileTypeIsEmptyFileProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.FileTypeReadTextContentProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceChuShiHuaDiTuSceneProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceChuShiHuaTimeZhouProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceDanGeObjectShangTuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceDiTuChengXianProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceDiTuDongHuaKongZhiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceDiTuShangYiChuObjectProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceDuoObjectShangTuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceKongZhiTuCengShuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceQingKongSceneProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceSheZhiYaoSuBaoZhaXiaoGuoProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceSheZhiYaoSuShanShuoXiaoGuoProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceStopYaoSuYiDongProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceTianJiaDanGeYaoSuDaoDiTuShangProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceUpdateDiTuObjectPositionJsonProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceUpdateYaoSuDanChuMianBanHtmlProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceUpdateYaoSuMianBanProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceUpdateYaoSuYangShiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.GisDiTuServiceYiChuTuCengHeObjectProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceCreateHuiHuaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceCreateHuiHuaProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceEndHuiHuaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceEndHuiHuaProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceFaSongXiaoXiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceFaSongXiaoXiProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceJianKangJianChaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceJianKangJianChaProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceLieChuAvailableAgentProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceLieChuAvailableAgentProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceLieChuHuoYueHuiHuaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceLieChuHuoYueHuiHuaProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceResponseQuanXianQingQiuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceResponseQuanXianQingQiuProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceZhongZhiCurrentXiaoXiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceZhongZhiCurrentXiaoXiProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.ProcessCatalog;
import com.groma.models.infohubv1ffda3779.engine.process.QingBaoTotalLanAlreadyGenerateBaoGaoProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.QingBaoTotalLanBaoGaoZhongXinListProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.QingBaoTotalLanChaXunDangDayDeBaoGaoListProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.QingBaoTotalLanChaXunDangDayDeReDianShiJianProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.QingBaoTotalLanJianKongZhuanTiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.QingBaoTotalLanNewZengQingBaoCountProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.QingBaoTotalLanReDianYuYuQingListProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.QingBaoTotalLanTuiSongShiJianProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerCreateSessionRecordProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerGenerateHuiHuaShuJuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.SessionRecordManagerWanChengSessionRecordProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ShiJianGuiZeProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.WaiWangDaMoXingServiceDaMoXingWenDaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ZhiNengWenDaBaoGaoWenDaProcedureProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ZhuanTiPeiZhiAiXiuGaiBaoGaoMoBanPeiZhiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ZhuanTiPeiZhiChaXunZhuanTiMoBanPeiZhiShuJuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ZhuanTiPeiZhiJiaZaiZhuanTiListProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ZhuanTiPeiZhiJiaZaiZhuanTiXiangQingProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ZhuanTiPeiZhiNewZengZhuanTiMoBanPeiZhiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ZhuanTiPeiZhiNewZengZhuanTiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ZhuanTiPeiZhiShanChuZhuanTiMoBanPeiZhiShuJuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ZhuanTiPeiZhiShanChuZhuanTiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ZhuanTiPeiZhiXiuGaiZhuanTiMoBanPeiZhiShuJuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.ZhuanTiPeiZhiXiuGaiZhuanTiProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.AgentfwEntity;
import com.groma.models.infohubv1ffda3779.model.entity.Agentlb2Entity;
import com.groma.models.infohubv1ffda3779.model.entity.Agentlb3Entity;
import com.groma.models.infohubv1ffda3779.model.entity.AgentlbEntity;
import com.groma.models.infohubv1ffda3779.model.entity.AreaDianEntity;
import com.groma.models.infohubv1ffda3779.model.entity.AreaYangShiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.BanSuiInfoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoGeneratePeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoMoBanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoMoBanPeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.CombatPlanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.DaMoXingWenDaEntity;
import com.groma.models.infohubv1ffda3779.model.entity.DefaultSceneEntity;
import com.groma.models.infohubv1ffda3779.model.entity.DiTuDanYuanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.DiTuZhanShiObjectEntity;
import com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity;
import com.groma.models.infohubv1ffda3779.model.entity.FanHuiResultEntity;
import com.groma.models.infohubv1ffda3779.model.entity.FeiJiDanYuanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.FileInfoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.FileServiceEntity;
import com.groma.models.infohubv1ffda3779.model.entity.FileTypeEntity;
import com.groma.models.infohubv1ffda3779.model.entity.GeoPointEntity;
import com.groma.models.infohubv1ffda3779.model.entity.GeoRegionEntity;
import com.groma.models.infohubv1ffda3779.model.entity.GeoRouteEntity;
import com.groma.models.infohubv1ffda3779.model.entity.GisDiTuServiceEntity;
import com.groma.models.infohubv1ffda3779.model.entity.GuanKeyCiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.HangXianDianEntity;
import com.groma.models.infohubv1ffda3779.model.entity.JianSuoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.PointYangShiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.QingBaoCaiJiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.QingBaoTotalLanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ResultInfoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ResultInfoQingDanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.RouteYangShiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.SessionRecordEntity;
import com.groma.models.infohubv1ffda3779.model.entity.SessionRecordManagerEntity;
import com.groma.models.infohubv1ffda3779.model.entity.Sessionlb2Entity;
import com.groma.models.infohubv1ffda3779.model.entity.Sessionlb3Entity;
import com.groma.models.infohubv1ffda3779.model.entity.SessionlbEntity;
import com.groma.models.infohubv1ffda3779.model.entity.SheShiDanYuanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ShiYongMoBanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ShuJuYuanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ShuYuDingShiTaskEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ShuYuTuiSongGuiZeEntity;
import com.groma.models.infohubv1ffda3779.model.entity.TargetDianEntity;
import com.groma.models.infohubv1ffda3779.model.entity.TongZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.WaiWangDaMoXingServiceEntity;
import com.groma.models.infohubv1ffda3779.model.entity.WaterSurfaceJianTingDanYuanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.WenTiListEntity;
import com.groma.models.infohubv1ffda3779.model.entity.Xhagentfw2Entity;
import com.groma.models.infohubv1ffda3779.model.entity.XhagentfwEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhengJuEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhiNengWenDaBaoGaoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhiNengWenDaHuiHuaEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiPeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZuoZhanTimeEntity;
import com.groma.models.infohubv1ffda3779.model.entity.api.BaoGaoMoBanPeiZhiReadOnly;
import com.groma.models.infohubv1ffda3779.model.entity.api.DiTuZhanShiObjectReadOnly;
import com.groma.models.infohubv1ffda3779.model.entity.api.DingShiBaoGaoTaskReadOnly;
import com.groma.models.infohubv1ffda3779.model.entity.api.ShiJianTuiSongGuiZeReadOnly;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;

/**
 * 模型「讯汇V1」运行时入口（模型编码 info-hub-v1-ffda3779，版本 553）：事件接线、默认启动、场景沙盒与过程工厂
 */
public final class InfoHubV1ModuleRuntime implements GromaModuleRuntime {
    public static final String MODEL_CODE = "info-hub-v1-ffda3779";

    public static final String MODEL_VERSION = "553";

    public static final String MODEL_LABEL = "讯汇V1";

    public static final String MODEL_ID = "kKMOxiROMbCv7Ov5QAH";

    private final GromaTriggerTable triggerTable = new GromaTriggerTable();

    public InfoHubV1ModuleRuntime() {
        GromaTriggerTable table = this.triggerTable;
        registerWiringShard0(table);
        registerWiringShard1(table);
        registerWiringShard2(table);
        registerWiringShard3(table);
        registerWiringShard4(table);
        registerWiringShard5(table);
        registerWiringShard6(table);
        registerWiringShard7(table);
        registerWiringShard8(table);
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
        table.onEvent("SessionRecord", "on6WsvvOdPos4qto1ym", "v", "", null, java.util.List.of("ntdJSdRc3etkIFEvtfI"), java.util.List.of(), this::start4, "生成会话数据");
        // invocation 生成会话数据：会话记录管理.Fbvcc9FnKAMaAg4Q858 [v] →「生成会话数据」
        table.onEvent("SessionRecordManager", "Fbvcc9FnKAMaAg4Q858", "v", "", null, java.util.List.of("jSzOc296QKlEBdMuTMM"), java.util.List.of(), this::start5, "生成会话数据");
        // invocation 生成会话数据：会话记录.生成过程内容 [v] →「生成会话数据」
        table.onEvent("SessionRecord", "Lf5Q7n18pt1mDjdsQeo", "v", "", null, java.util.List.of("ntdJSdRc3etkIFEvtfI"), java.util.List.of(), this::start6, "生成会话数据");
        // 手动启动点：「定期报告任务」（类型 报告生成配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「事件推送规则」（类型 报告生成配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「事件推送规则详情」（类型 报告生成配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「定期报告任务详情」（类型 报告生成配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「创建定期报告任务」（类型 报告生成配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「创建事件推送规则」（类型 报告生成配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「修改定期报告任务」（类型 报告生成配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「修改事件推送规则」（类型 报告生成配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「删除定期报告任务」（类型 报告生成配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「删除定事件推送规则」（类型 报告生成配置；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 1（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard1(GromaTriggerTable table) {
        // 手动启动点：「启用或者停用定期报告任务」（类型 报告生成配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「启用或者停用事件推送规则」（类型 报告生成配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「问答过程」（类型 智能问答报告；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「响应权限请求」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「中止当前消息」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「列出活跃会话」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「健康检查」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「创建会话」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「结束会话」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「获取会话详情」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「列出可用agent」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「发送消息」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否存在」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断是否为空文件」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「读取文本内容」（类型 文件类型；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「响应权限请求」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 2（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard2(GromaTriggerTable table) {
        // 手动启动点：「中止当前消息」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「列出活跃会话」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「健康检查」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「创建会话」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「结束会话」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「获取会话详情」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「列出可用agent」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「发送消息」（类型 讯汇agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「定时报告任务采集」（类型 情报采集；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「事件规则」（类型 情报采集；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否存在」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「逐行读取文件内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「判断文件是否为空」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「文件初始化」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「读取文本内容」（类型 文件服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「执行回答」（类型 大模型问答；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 3（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard3(GromaTriggerTable table) {
        // 手动启动点：「清空场景」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「停止要素移动」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「设置要素爆炸效果」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「地图上移除对象」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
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
    }

    /**
     * 接线登记分片 4（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard4(GromaTriggerTable table) {
        // 手动启动点：「多对象上图」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「移除图层和对象」（类型 GIS地图服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「响应权限请求」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「列出可用agent」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「健康检查」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「中止当前消息」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「获取会话详情」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「创建会话」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「结束会话」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「列出活跃会话」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「发送消息」（类型 agent服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「进入会话生成状态」（类型 会话记录管理；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「创建会话记录」（类型 会话记录管理；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「更新会话过程内容」（类型 会话记录管理；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「完成会话记录」（类型 会话记录管理；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「报告中心列表」（类型 情报总览；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 5（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard5(GromaTriggerTable table) {
        // 手动启动点：「查询当天的热点事件」（类型 情报总览；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「热点与舆情列表」（类型 情报总览；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「查询当天的报告列表」（类型 情报总览；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「已生成报告」（类型 情报总览；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「推送事件」（类型 情报总览；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「新增情报数量」（类型 情报总览；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「监控专题」（类型 情报总览；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「AI修改报告模板配置」（类型 专题配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「加载专题详情」（类型 专题配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「新增专题」（类型 专题配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「修改专题」（类型 专题配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「删除专题」（类型 专题配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「修改专题模板配置数据」（类型 专题配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「新增专题模板配置」（类型 专题配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「查询专题模板配置数据」（类型 专题配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「删除专题模板配置数据」（类型 专题配置；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 6（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard6(GromaTriggerTable table) {
        // 手动启动点：「加载专题列表」（类型 专题配置；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「大模型问答」（类型 外网大模型服务；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「查询专题模板配置数据」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「新增专题模板配置」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「修改专题模板配置数据」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「新增专题」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「删除专题模板配置数据」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「问答过程」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「加载专题详情」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「AI修改报告模板配置」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「修改专题」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「加载专题列表」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「查询每日报告详情」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「启用或者停用事件推送规则」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「事件推送规则」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「新增情报数量」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 7（16 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard7(GromaTriggerTable table) {
        // 手动启动点：「定期报告任务」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「监控专题」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「启用或者停用定期报告任务」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「创建定期报告任务」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「已生成报告」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「定期报告任务详情」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「创建事件推送规则」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「推送事件」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「事件推送规则详情」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「查询当天的报告列表」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「修改定期报告任务」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「查询当天的热点事件」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「删除定事件推送规则」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「修改事件推送规则」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「报告中心列表」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
        // 手动启动点：「删除定期报告任务」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
    }

    /**
     * 接线登记分片 8（1 条；分片注册防单方法字节码超限）
     */
    private void registerWiringShard8(GromaTriggerTable table) {
        // 手动启动点：「热点与舆情列表」（类型 默认场景；无事件触发线与默认启动，供 startManually 外部干预）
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
     * 手动启动过程「定期报告任务」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual7(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiDingQiBaoGaoTaskProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「事件推送规则」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual8(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「事件推送规则详情」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual9(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeXiangQingProcessTask(c, hostEntity, overrides != null && overrides.get("规则ID") != null ? GromaValues.toText(overrides.get("规则ID")) : "", null);
    }

    /**
     * 手动启动过程「定期报告任务详情」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual10(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiDingQiBaoGaoTaskXiangQingProcessTask(c, hostEntity, overrides != null && overrides.get("任务ID") != null ? GromaValues.toText(overrides.get("任务ID")) : "", null);
    }

    /**
     * 手动启动过程「创建定期报告任务」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual11(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiCreateDingQiBaoGaoTaskProcessTask(c, hostEntity, overrides != null && overrides.get("定时报告任务1") != null ? (DingShiBaoGaoTaskReadOnly) overrides.get("定时报告任务1") : null);
    }

    /**
     * 手动启动过程「创建事件推送规则」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual12(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiCreateShiJianTuiSongGuiZeProcessTask(c, hostEntity, overrides != null && overrides.get("事件推送规则1") != null ? (ShiJianTuiSongGuiZeReadOnly) overrides.get("事件推送规则1") : null);
    }

    /**
     * 手动启动过程「修改定期报告任务」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual13(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiXiuGaiDingQiBaoGaoTaskProcessTask(c, hostEntity, overrides != null && overrides.get("任务ID") != null ? GromaValues.toText(overrides.get("任务ID")) : "", overrides != null && overrides.get("定时报告任务1") != null ? (DingShiBaoGaoTaskReadOnly) overrides.get("定时报告任务1") : null);
    }

    /**
     * 手动启动过程「修改事件推送规则」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual14(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiXiuGaiShiJianTuiSongGuiZeProcessTask(c, hostEntity, overrides != null && overrides.get("事件ID") != null ? GromaValues.toText(overrides.get("事件ID")) : "", overrides != null && overrides.get("事件修改内容") != null ? GromaValues.toText(overrides.get("事件修改内容")) : "");
    }

    /**
     * 手动启动过程「删除定期报告任务」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual15(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiShanChuDingQiBaoGaoTaskProcessTask(c, hostEntity, overrides != null && overrides.get("任务ID") != null ? GromaValues.toText(overrides.get("任务ID")) : "");
    }

    /**
     * 手动启动过程「删除定事件推送规则」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual16(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiShanChuDingShiJianTuiSongGuiZeProcessTask(c, hostEntity, overrides != null && overrides.get("事件ID") != null ? GromaValues.toText(overrides.get("事件ID")) : "");
    }

    /**
     * 手动启动过程「启用或者停用定期报告任务」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual17(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiQiYongHuoZheTingYongDingQiBaoGaoTaskProcessTask(c, hostEntity, overrides != null && overrides.get("任务ID") != null ? GromaValues.toText(overrides.get("任务ID")) : "", overrides != null && overrides.get("状态") != null ? GromaValues.toText(overrides.get("状态")) : "");
    }

    /**
     * 手动启动过程「启用或者停用事件推送规则」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual18(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiQiYongHuoZheTingYongShiJianTuiSongGuiZeProcessTask(c, hostEntity, overrides != null && overrides.get("事件ID") != null ? GromaValues.toText(overrides.get("事件ID")) : "", overrides != null && overrides.get("状态") != null ? GromaValues.toText(overrides.get("状态")) : "");
    }

    /**
     * 手动启动过程「问答过程」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual19(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ZhiNengWenDaBaoGaoEntity contextEntity = (ZhiNengWenDaBaoGaoEntity) context;
        ZhiNengWenDaBaoGaoEntity hostEntity = (ZhiNengWenDaBaoGaoEntity) host;
        return new ZhiNengWenDaBaoGaoWenDaProcedureProcessTask(c, hostEntity, overrides != null && overrides.get("会话记录管理1") != null ? (SessionRecordManagerEntity) overrides.get("会话记录管理1") : null, overrides != null && overrides.get("会话ID") != null ? GromaValues.toText(overrides.get("会话ID")) : "", overrides != null && overrides.get("用户问题") != null ? GromaValues.toText(overrides.get("用户问题")) : "", overrides != null && overrides.get("提示词") != null ? GromaValues.toText(overrides.get("提示词")) : "", "", "");
    }

    /**
     * 手动启动过程「响应权限请求」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual20(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        XhagentfwEntity contextEntity = (XhagentfwEntity) context;
        XhagentfwEntity hostEntity = (XhagentfwEntity) host;
        return new InfoHubAgentServiceResponseQuanXianQingQiuProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", overrides != null && overrides.get("请求id") != null ? GromaValues.toText(overrides.get("请求id")) : "", overrides != null && overrides.get("原因") != null ? GromaValues.toText(overrides.get("原因")) : "", overrides != null && overrides.get("决定(allow/deny)") != null ? GromaValues.toText(overrides.get("决定(allow/deny)")) : "", false);
    }

    /**
     * 手动启动过程「中止当前消息」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual21(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        XhagentfwEntity contextEntity = (XhagentfwEntity) context;
        XhagentfwEntity hostEntity = (XhagentfwEntity) host;
        return new InfoHubAgentServiceZhongZhiCurrentXiaoXiProcessTask2(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", false);
    }

    /**
     * 手动启动过程「列出活跃会话」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual22(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        XhagentfwEntity contextEntity = (XhagentfwEntity) context;
        XhagentfwEntity hostEntity = (XhagentfwEntity) host;
        return new InfoHubAgentServiceLieChuHuoYueHuiHuaProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「健康检查」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual23(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        XhagentfwEntity contextEntity = (XhagentfwEntity) context;
        XhagentfwEntity hostEntity = (XhagentfwEntity) host;
        return new InfoHubAgentServiceJianKangJianChaProcessTask2(c, hostEntity, "", "", overrides != null && overrides.get("状态") != null ? GromaValues.toText(overrides.get("状态")) : "");
    }

    /**
     * 手动启动过程「创建会话」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual24(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        XhagentfwEntity contextEntity = (XhagentfwEntity) context;
        XhagentfwEntity hostEntity = (XhagentfwEntity) host;
        return new InfoHubAgentServiceCreateHuiHuaProcessTask(c, hostEntity, overrides != null && overrides.get("agent名称") != null ? GromaValues.toText(overrides.get("agent名称")) : "", overrides != null && overrides.get("工作路径") != null ? GromaValues.toText(overrides.get("工作路径")) : "", "", "", "");
    }

    /**
     * 手动启动过程「结束会话」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual25(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        XhagentfwEntity contextEntity = (XhagentfwEntity) context;
        XhagentfwEntity hostEntity = (XhagentfwEntity) host;
        return new InfoHubAgentServiceEndHuiHuaProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "");
    }

    /**
     * 手动启动过程「获取会话详情」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual26(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        XhagentfwEntity contextEntity = (XhagentfwEntity) context;
        XhagentfwEntity hostEntity = (XhagentfwEntity) host;
        return new InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", "", "", "", "");
    }

    /**
     * 手动启动过程「列出可用agent」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual27(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        XhagentfwEntity contextEntity = (XhagentfwEntity) context;
        XhagentfwEntity hostEntity = (XhagentfwEntity) host;
        return new InfoHubAgentServiceLieChuAvailableAgentProcessTask2(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「发送消息」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual28(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        XhagentfwEntity contextEntity = (XhagentfwEntity) context;
        XhagentfwEntity hostEntity = (XhagentfwEntity) host;
        return new InfoHubAgentServiceFaSongXiaoXiProcessTask2(c, hostEntity, overrides != null && overrides.get("请求文字") != null ? GromaValues.toText(overrides.get("请求文字")) : "", overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", "", "", false, "", "", 0L, "", "", "", "");
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual29(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeFileExistsProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「判断是否为空文件」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual30(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeIsEmptyFileProcessTask(c, hostEntity, false);
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual31(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileTypeEntity contextEntity = (FileTypeEntity) context;
        FileTypeEntity hostEntity = (FileTypeEntity) host;
        return new FileTypeReadTextContentProcessTask(c, hostEntity, "");
    }

    /**
     * 手动启动过程「响应权限请求」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual32(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) context;
        Xhagentfw2Entity hostEntity = (Xhagentfw2Entity) host;
        return new InfoHubAgentServiceResponseQuanXianQingQiuProcessTask2(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", overrides != null && overrides.get("请求id") != null ? GromaValues.toText(overrides.get("请求id")) : "", overrides != null && overrides.get("原因") != null ? GromaValues.toText(overrides.get("原因")) : "", overrides != null && overrides.get("决定(allow/deny)") != null ? GromaValues.toText(overrides.get("决定(allow/deny)")) : "", false);
    }

    /**
     * 手动启动过程「中止当前消息」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual33(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) context;
        Xhagentfw2Entity hostEntity = (Xhagentfw2Entity) host;
        return new InfoHubAgentServiceZhongZhiCurrentXiaoXiProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", false);
    }

    /**
     * 手动启动过程「列出活跃会话」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual34(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) context;
        Xhagentfw2Entity hostEntity = (Xhagentfw2Entity) host;
        return new InfoHubAgentServiceLieChuHuoYueHuiHuaProcessTask2(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「健康检查」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual35(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) context;
        Xhagentfw2Entity hostEntity = (Xhagentfw2Entity) host;
        return new InfoHubAgentServiceJianKangJianChaProcessTask(c, hostEntity, "", "", overrides != null && overrides.get("状态") != null ? GromaValues.toText(overrides.get("状态")) : "");
    }

    /**
     * 手动启动过程「创建会话」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual36(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) context;
        Xhagentfw2Entity hostEntity = (Xhagentfw2Entity) host;
        return new InfoHubAgentServiceCreateHuiHuaProcessTask2(c, hostEntity, overrides != null && overrides.get("agent名称") != null ? GromaValues.toText(overrides.get("agent名称")) : "", overrides != null && overrides.get("工作路径") != null ? GromaValues.toText(overrides.get("工作路径")) : "", "", "", "");
    }

    /**
     * 手动启动过程「结束会话」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual37(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) context;
        Xhagentfw2Entity hostEntity = (Xhagentfw2Entity) host;
        return new InfoHubAgentServiceEndHuiHuaProcessTask2(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "");
    }

    /**
     * 手动启动过程「获取会话详情」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual38(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) context;
        Xhagentfw2Entity hostEntity = (Xhagentfw2Entity) host;
        return new InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask2(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", "", "", "", "");
    }

    /**
     * 手动启动过程「列出可用agent」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual39(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) context;
        Xhagentfw2Entity hostEntity = (Xhagentfw2Entity) host;
        return new InfoHubAgentServiceLieChuAvailableAgentProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「发送消息」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual40(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) context;
        Xhagentfw2Entity hostEntity = (Xhagentfw2Entity) host;
        return new InfoHubAgentServiceFaSongXiaoXiProcessTask(c, hostEntity, overrides != null && overrides.get("请求文字") != null ? GromaValues.toText(overrides.get("请求文字")) : "", overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", "", "", false, "", "", 0L, "", "", "", "");
    }

    /**
     * 手动启动过程「定时报告任务采集」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual41(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        QingBaoCaiJiEntity contextEntity = (QingBaoCaiJiEntity) context;
        return new DingShiBaoGaoTaskCaiJiProcessTask(c, overrides != null && overrides.get("专题和对应的模板文本") != null ? GromaValues.toText(overrides.get("专题和对应的模板文本")) : String.valueOf(null));
    }

    /**
     * 手动启动过程「事件规则」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual42(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        QingBaoCaiJiEntity contextEntity = (QingBaoCaiJiEntity) context;
        return new ShiJianGuiZeProcessTask(c, overrides != null && overrides.get("专题和对应的模板文本") != null ? GromaValues.toText(overrides.get("专题和对应的模板文本")) : String.valueOf(null));
    }

    /**
     * 手动启动过程「判断文件是否存在」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual43(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileExistsProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「逐行读取文件内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual44(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadFileLineByLineProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", 0L, "");
    }

    /**
     * 手动启动过程「判断文件是否为空」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual45(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceIsFileEmptyProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, false);
    }

    /**
     * 手动启动过程「文件初始化」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual46(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceFileInitProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, null, "");
    }

    /**
     * 手动启动过程「读取文本内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual47(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        FileServiceEntity contextEntity = (FileServiceEntity) context;
        FileServiceEntity hostEntity = (FileServiceEntity) host;
        return new FileServiceReadTextContentProcessTask(c, hostEntity, overrides != null && overrides.get("路径/标识") != null ? GromaValues.toText(overrides.get("路径/标识")) : "", false, "");
    }

    /**
     * 手动启动过程「执行回答」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual48(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DaMoXingWenDaEntity contextEntity = (DaMoXingWenDaEntity) context;
        DaMoXingWenDaEntity hostEntity = (DaMoXingWenDaEntity) host;
        return new DaMoXingWenDaExecuteHuiDaProcessTask(c, hostEntity, overrides != null && overrides.get("模型") != null ? GromaValues.toText(overrides.get("模型")) : "", "", overrides != null && overrides.get("问题") != null ? GromaValues.toText(overrides.get("问题")) : "");
    }

    /**
     * 手动启动过程「清空场景」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual49(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceQingKongSceneProcessTask(c, hostEntity, overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「停止要素移动」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual50(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceStopYaoSuYiDongProcessTask(c, hostEntity, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "");
    }

    /**
     * 手动启动过程「设置要素爆炸效果」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual51(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceSheZhiYaoSuBaoZhaXiaoGuoProcessTask(c, hostEntity, overrides != null && overrides.get("缩放") != null ? GromaValues.toDouble(overrides.get("缩放")) : 0.0D, overrides != null && overrides.get("图片") != null ? GromaValues.toText(overrides.get("图片")) : "", overrides != null && overrides.get("开始时间") != null ? GromaValues.toText(overrides.get("开始时间")) : "", overrides != null && overrides.get("持续时间") != null ? GromaValues.toDouble(overrides.get("持续时间")) : 0.0D, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「地图上移除对象」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual52(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceDiTuShangYiChuObjectProcessTask(c, hostEntity, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「添加单个要素到地图上」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual53(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceTianJiaDanGeYaoSuDaoDiTuShangProcessTask(c, hostEntity, overrides != null && overrides.get("单个要素信息") != null ? GromaValues.toText(overrides.get("单个要素信息")) : "");
    }

    /**
     * 手动启动过程「更新地图对象位置JSON」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual54(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceUpdateDiTuObjectPositionJsonProcessTask(c, hostEntity, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("时间坐标") != null ? GromaValues.toText(overrides.get("时间坐标")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「设置要素闪烁效果」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual55(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceSheZhiYaoSuShanShuoXiaoGuoProcessTask(c, hostEntity, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "", overrides != null && overrides.get("步长") != null ? GromaValues.toDouble(overrides.get("步长")) : 0.0D, overrides != null && overrides.get("最大透明度") != null ? GromaValues.toDouble(overrides.get("最大透明度")) : 0.0D, overrides != null && overrides.get("颜色") != null ? GromaValues.toText(overrides.get("颜色")) : "", overrides != null && overrides.get("时间") != null ? GromaValues.toDouble(overrides.get("时间")) : 0.0D);
    }

    /**
     * 手动启动过程「初始化地图场景」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual56(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceChuShiHuaDiTuSceneProcessTask(c, hostEntity, overrides != null && overrides.get("当前时间") != null ? GromaValues.toText(overrides.get("当前时间")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "", overrides != null && overrides.get("是否仅渲染3D模式") != null ? GromaValues.toText(overrides.get("是否仅渲染3D模式")) : "", overrides != null && overrides.get("开始时间") != null ? GromaValues.toText(overrides.get("开始时间")) : "", overrides != null && overrides.get("俯仰角度值") != null ? GromaValues.toDouble(overrides.get("俯仰角度值")) : 0.0D, overrides != null && overrides.get("当前动画速度") != null ? GromaValues.toDouble(overrides.get("当前动画速度")) : 0.0D, overrides != null && overrides.get("方向角度值") != null ? GromaValues.toDouble(overrides.get("方向角度值")) : 0.0D, overrides != null && overrides.get("停止时间") != null ? GromaValues.toText(overrides.get("停止时间")) : "", overrides != null && overrides.get("翻滚角度值") != null ? GromaValues.toDouble(overrides.get("翻滚角度值")) : 0.0D, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("中心坐标纬度") != null ? GromaValues.toDouble(overrides.get("中心坐标纬度")) : 0.0D, overrides != null && overrides.get("是否开启时钟动画") != null ? GromaValues.toText(overrides.get("是否开启时钟动画")) : "", overrides != null && overrides.get("中心坐标高度") != null ? GromaValues.toDouble(overrides.get("中心坐标高度")) : 0.0D, overrides != null && overrides.get("是否显示太阳") != null ? GromaValues.toText(overrides.get("是否显示太阳")) : "", overrides != null && overrides.get("中心坐标经度") != null ? GromaValues.toDouble(overrides.get("中心坐标经度")) : 0.0D, overrides != null && overrides.get("是否显示月亮") != null ? GromaValues.toText(overrides.get("是否显示月亮")) : "");
    }

    /**
     * 手动启动过程「初始化时间轴」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual57(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceChuShiHuaTimeZhouProcessTask(c, hostEntity, overrides != null && overrides.get("结束时间") != null ? GromaValues.toText(overrides.get("结束时间")) : "", overrides != null && overrides.get("开始时间") != null ? GromaValues.toText(overrides.get("开始时间")) : "");
    }

    /**
     * 手动启动过程「地图呈现」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual58(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceDiTuChengXianProcessTask(c, hostEntity, overrides != null && overrides.get("地理信息") != null ? GromaValues.toText(overrides.get("地理信息")) : "");
    }

    /**
     * 手动启动过程「更新要素样式」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual59(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceUpdateYaoSuYangShiProcessTask(c, hostEntity, overrides != null && overrides.get("是否贴地") != null ? GromaValues.toText(overrides.get("是否贴地")) : "", overrides != null && overrides.get("图形类型") != null ? GromaValues.toText(overrides.get("图形类型")) : "", overrides != null && overrides.get("透明度") != null ? GromaValues.toDouble(overrides.get("透明度")) : 0.0D, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "", overrides != null && overrides.get("颜色") != null ? GromaValues.toText(overrides.get("颜色")) : "");
    }

    /**
     * 手动启动过程「控制图层树」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual60(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceKongZhiTuCengShuProcessTask(c, hostEntity, overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "", overrides != null && overrides.get("是否显示") != null ? GromaValues.toText(overrides.get("是否显示")) : "");
    }

    /**
     * 手动启动过程「更新要素弹出面板Html」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual61(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceUpdateYaoSuDanChuMianBanHtmlProcessTask(c, hostEntity, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("要素信息") != null ? GromaValues.toText(overrides.get("要素信息")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「更新要素面板」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual62(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceUpdateYaoSuMianBanProcessTask(c, hostEntity, overrides != null && overrides.get("标识") != null ? GromaValues.toText(overrides.get("标识")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「地图动画控制」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual63(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceDiTuDongHuaKongZhiProcessTask(c, hostEntity, overrides != null && overrides.get("控制类型") != null ? GromaValues.toText(overrides.get("控制类型")) : "");
    }

    /**
     * 手动启动过程「单个对象上图」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual64(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceDanGeObjectShangTuProcessTask(c, hostEntity, overrides != null && overrides.get("地图展示对象") != null ? (DiTuZhanShiObjectReadOnly) overrides.get("地图展示对象") : null);
    }

    /**
     * 手动启动过程「多对象上图」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual65(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceDuoObjectShangTuProcessTask(c, hostEntity, overrides != null && overrides.get("地图展示对象") != null ? (List<DiTuZhanShiObjectEntity>) overrides.get("地图展示对象") : new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「移除图层和对象」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual66(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) context;
        GisDiTuServiceEntity hostEntity = (GisDiTuServiceEntity) host;
        return new GisDiTuServiceYiChuTuCengHeObjectProcessTask(c, hostEntity, overrides != null && overrides.get("图层") != null ? GromaValues.toText(overrides.get("图层")) : "", overrides != null && overrides.get("主题") != null ? GromaValues.toText(overrides.get("主题")) : "");
    }

    /**
     * 手动启动过程「响应权限请求」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual67(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceResponseQuanXianQingQiuProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", overrides != null && overrides.get("决定(allow/deny)") != null ? GromaValues.toText(overrides.get("决定(allow/deny)")) : "", overrides != null && overrides.get("请求id") != null ? GromaValues.toText(overrides.get("请求id")) : "", overrides != null && overrides.get("原因") != null ? GromaValues.toText(overrides.get("原因")) : "", false);
    }

    /**
     * 手动启动过程「列出可用agent」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual68(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceLieChuAvailableAgentProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「健康检查」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual69(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceJianKangJianChaProcessTask(c, hostEntity, "", "");
    }

    /**
     * 手动启动过程「中止当前消息」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual70(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceZhongZhiCurrentXiaoXiProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", false);
    }

    /**
     * 手动启动过程「获取会话详情」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual71(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceFetchHuiHuaXiangQingProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", "", "", "", "");
    }

    /**
     * 手动启动过程「创建会话」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual72(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceCreateHuiHuaProcessTask(c, hostEntity, overrides != null && overrides.get("agent名称") != null ? GromaValues.toText(overrides.get("agent名称")) : "", "", overrides != null && overrides.get("工作路径") != null ? GromaValues.toText(overrides.get("工作路径")) : "", "", "");
    }

    /**
     * 手动启动过程「结束会话」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual73(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceEndHuiHuaProcessTask(c, hostEntity, overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "");
    }

    /**
     * 手动启动过程「列出活跃会话」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual74(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceLieChuHuoYueHuiHuaProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「发送消息」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual75(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        AgentfwEntity contextEntity = (AgentfwEntity) context;
        AgentfwEntity hostEntity = (AgentfwEntity) host;
        return new AgentServiceFaSongXiaoXiProcessTask(c, hostEntity, overrides != null && overrides.get("请求文字") != null ? GromaValues.toText(overrides.get("请求文字")) : "", "", "", overrides != null && overrides.get("会话id") != null ? GromaValues.toText(overrides.get("会话id")) : "", "", "", "", 0L, "", "", "", false);
    }

    /**
     * 手动启动过程「进入会话生成状态」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual76(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        return new SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask(c, hostEntity, null);
    }

    /**
     * 手动启动过程「创建会话记录」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual77(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        return new SessionRecordManagerCreateSessionRecordProcessTask(c, hostEntity, overrides != null && overrides.get("问题") != null ? GromaValues.toText(overrides.get("问题")) : "", null);
    }

    /**
     * 手动启动过程「更新会话过程内容」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual78(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        return new SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask(c, hostEntity, null, overrides != null && overrides.get("生成过程内容") != null ? GromaValues.toText(overrides.get("生成过程内容")) : "");
    }

    /**
     * 手动启动过程「完成会话记录」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual79(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) context;
        SessionRecordManagerEntity hostEntity = (SessionRecordManagerEntity) host;
        return new SessionRecordManagerWanChengSessionRecordProcessTask(c, hostEntity, null, overrides != null && overrides.get("生成结果内容") != null ? GromaValues.toText(overrides.get("生成结果内容")) : "");
    }

    /**
     * 手动启动过程「报告中心列表」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual80(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        return new QingBaoTotalLanBaoGaoZhongXinListProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「查询当天的热点事件」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual81(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        return new QingBaoTotalLanChaXunDangDayDeReDianShiJianProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「热点与舆情列表」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual82(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        return new QingBaoTotalLanReDianYuYuQingListProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「查询当天的报告列表」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual83(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        return new QingBaoTotalLanChaXunDangDayDeBaoGaoListProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「已生成报告」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual84(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        return new QingBaoTotalLanAlreadyGenerateBaoGaoProcessTask(c, hostEntity, "");
    }

    /**
     * 手动启动过程「推送事件」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual85(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        return new QingBaoTotalLanTuiSongShiJianProcessTask(c, hostEntity, "");
    }

    /**
     * 手动启动过程「新增情报数量」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual86(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        return new QingBaoTotalLanNewZengQingBaoCountProcessTask(c, hostEntity, "");
    }

    /**
     * 手动启动过程「监控专题」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual87(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        return new QingBaoTotalLanJianKongZhuanTiProcessTask(c, hostEntity, "");
    }

    /**
     * 手动启动过程「AI修改报告模板配置」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual88(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiAiXiuGaiBaoGaoMoBanPeiZhiProcessTask(c, hostEntity, "", overrides != null && overrides.get("专题ID") != null ? GromaValues.toText(overrides.get("专题ID")) : "", "", overrides != null && overrides.get("专题名称") != null ? GromaValues.toText(overrides.get("专题名称")) : "", overrides != null && overrides.get("会话ID") != null ? GromaValues.toText(overrides.get("会话ID")) : "", overrides != null && overrides.get("修改报告模板描述") != null ? GromaValues.toText(overrides.get("修改报告模板描述")) : "", overrides != null && overrides.get("会话记录管理1") != null ? (SessionRecordManagerEntity) overrides.get("会话记录管理1") : null);
    }

    /**
     * 手动启动过程「加载专题详情」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual89(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiJiaZaiZhuanTiXiangQingProcessTask(c, hostEntity, overrides != null && overrides.get("专题ID") != null ? GromaValues.toText(overrides.get("专题ID")) : "", null);
    }

    /**
     * 手动启动过程「新增专题」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual90(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiNewZengZhuanTiProcessTask(c, hostEntity, overrides != null && overrides.get("专题名称") != null ? GromaValues.toText(overrides.get("专题名称")) : "", overrides != null && overrides.get("专题要求") != null ? GromaValues.toText(overrides.get("专题要求")) : "", overrides != null && overrides.get("模板生成要求") != null ? GromaValues.toText(overrides.get("模板生成要求")) : "");
    }

    /**
     * 手动启动过程「修改专题」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual91(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiXiuGaiZhuanTiProcessTask(c, hostEntity, overrides != null && overrides.get("专题ID") != null ? GromaValues.toText(overrides.get("专题ID")) : "", overrides != null && overrides.get("专题名称") != null ? GromaValues.toText(overrides.get("专题名称")) : "", overrides != null && overrides.get("专题要求") != null ? GromaValues.toText(overrides.get("专题要求")) : "");
    }

    /**
     * 手动启动过程「删除专题」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual92(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiShanChuZhuanTiProcessTask(c, hostEntity, overrides != null && overrides.get("专题ID") != null ? GromaValues.toText(overrides.get("专题ID")) : "");
    }

    /**
     * 手动启动过程「修改专题模板配置数据」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual93(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiXiuGaiZhuanTiMoBanPeiZhiShuJuProcessTask(c, hostEntity, overrides != null && overrides.get("报告模板配置1") != null ? (BaoGaoMoBanPeiZhiReadOnly) overrides.get("报告模板配置1") : null, overrides != null && overrides.get("专题ID") != null ? GromaValues.toText(overrides.get("专题ID")) : "");
    }

    /**
     * 手动启动过程「新增专题模板配置」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual94(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiNewZengZhuanTiMoBanPeiZhiProcessTask(c, hostEntity, overrides != null && overrides.get("报告模板配置1") != null ? (BaoGaoMoBanPeiZhiReadOnly) overrides.get("报告模板配置1") : null, overrides != null && overrides.get("模板ID") != null ? GromaValues.toText(overrides.get("模板ID")) : "");
    }

    /**
     * 手动启动过程「查询专题模板配置数据」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual95(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiChaXunZhuanTiMoBanPeiZhiShuJuProcessTask(c, hostEntity, overrides != null && overrides.get("所属专题ID") != null ? GromaValues.toText(overrides.get("所属专题ID")) : "", new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「删除专题模板配置数据」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual96(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiShanChuZhuanTiMoBanPeiZhiShuJuProcessTask(c, hostEntity, overrides != null && overrides.get("节点ID") != null ? GromaValues.toText(overrides.get("节点ID")) : "");
    }

    /**
     * 手动启动过程「加载专题列表」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual97(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiJiaZaiZhuanTiListProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动过程「大模型问答」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual98(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        WaiWangDaMoXingServiceEntity contextEntity = (WaiWangDaMoXingServiceEntity) context;
        WaiWangDaMoXingServiceEntity hostEntity = (WaiWangDaMoXingServiceEntity) host;
        return new WaiWangDaMoXingServiceDaMoXingWenDaProcessTask(c, hostEntity, overrides != null && overrides.get("使用模型") != null ? GromaValues.toText(overrides.get("使用模型")) : "", 0L, overrides != null && overrides.get("使用流返回数据") != null ? GromaValues.toText(overrides.get("使用流返回数据")) : "", overrides != null && overrides.get("问题列表") != null ? (List<WenTiListEntity>) overrides.get("问题列表") : new java.util.ArrayList<>(16), new java.util.ArrayList<>(16));
    }

    /**
     * 手动启动「查询专题模板配置数据」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after99(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ZhuanTiPeiZhiChaXunZhuanTiMoBanPeiZhiShuJuProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.报告模板配置数据 ← 过程「查询专题模板配置数据」的输出 报告模板配置1
        contextEntity.setBaoGaoMoBanPeiZhiShuJu(task.getBaoGaoMoBanPeiZhi1(), c);
    }

    /**
     * 手动启动过程「查询专题模板配置数据」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual99(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        ZhuanTiPeiZhiChaXunZhuanTiMoBanPeiZhiShuJuProcessTask task = new ZhuanTiPeiZhiChaXunZhuanTiMoBanPeiZhiShuJuProcessTask(c, hostEntity, overrides != null && overrides.get("所属专题ID") != null ? GromaValues.toText(overrides.get("所属专题ID")) : contextEntity.getMoBanPeiZhiSuoShuZhuanTiId(), new java.util.ArrayList<>(16));
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after99(c, context, host, task));
        return task;
    }

    /**
     * 手动启动过程「新增专题模板配置」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual100(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiNewZengZhuanTiMoBanPeiZhiProcessTask(c, hostEntity, overrides != null && overrides.get("报告模板配置1") != null ? (BaoGaoMoBanPeiZhiReadOnly) overrides.get("报告模板配置1") : contextEntity.getNewZengBaoGaoMoBanPeiZhi(), overrides != null && overrides.get("模板ID") != null ? GromaValues.toText(overrides.get("模板ID")) : contextEntity.getMoBanZhuanTiId());
    }

    /**
     * 手动启动过程「修改专题模板配置数据」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual101(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiXiuGaiZhuanTiMoBanPeiZhiShuJuProcessTask(c, hostEntity, overrides != null && overrides.get("报告模板配置1") != null ? (BaoGaoMoBanPeiZhiReadOnly) overrides.get("报告模板配置1") : contextEntity.getXiuGaiBaoGaoMoBanPeiZhi(), overrides != null && overrides.get("专题ID") != null ? GromaValues.toText(overrides.get("专题ID")) : contextEntity.getXiuGaiMoBanZhuanTiId());
    }

    /**
     * 手动启动过程「新增专题」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual102(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiNewZengZhuanTiProcessTask(c, hostEntity, overrides != null && overrides.get("专题名称") != null ? GromaValues.toText(overrides.get("专题名称")) : contextEntity.getZhuanTiName(), overrides != null && overrides.get("专题要求") != null ? GromaValues.toText(overrides.get("专题要求")) : contextEntity.getZhuanTiJianJie(), overrides != null && overrides.get("模板生成要求") != null ? GromaValues.toText(overrides.get("模板生成要求")) : contextEntity.getMoBanGenerateYaoQiu());
    }

    /**
     * 手动启动过程「删除专题模板配置数据」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual103(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiShanChuZhuanTiMoBanPeiZhiShuJuProcessTask(c, hostEntity, overrides != null && overrides.get("节点ID") != null ? GromaValues.toText(overrides.get("节点ID")) : contextEntity.getJieDianId());
    }

    /**
     * 手动启动「问答过程」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after104(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ZhiNengWenDaBaoGaoWenDaProcedureProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.问答思考内容 ← 过程「问答过程」的输出 问答结果
        contextEntity.setWenDaSiKaoContent(task.getWenDaResult(), c);
        // 输出影响回写：本对象.思考过程 ← 过程「问答过程」的输出 思考过程
        contextEntity.setSiKaoProcedure(task.getSiKaoProcedure(), c);
    }

    /**
     * 手动启动过程「问答过程」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual104(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        ZhiNengWenDaBaoGaoEntity hostEntity = (ZhiNengWenDaBaoGaoEntity) host;
        ZhiNengWenDaBaoGaoWenDaProcedureProcessTask task = new ZhiNengWenDaBaoGaoWenDaProcedureProcessTask(c, hostEntity, overrides != null && overrides.get("会话记录管理1") != null ? (SessionRecordManagerEntity) overrides.get("会话记录管理1") : contextEntity.getSessionRecordManager1(), overrides != null && overrides.get("会话ID") != null ? GromaValues.toText(overrides.get("会话ID")) : contextEntity.getCurrentHuiHuaId(), overrides != null && overrides.get("用户问题") != null ? GromaValues.toText(overrides.get("用户问题")) : contextEntity.getYongHuTiChuWenTi(), overrides != null && overrides.get("提示词") != null ? GromaValues.toText(overrides.get("提示词")) : "1.根据输入的用户问题，调用 dbhub 服务执行 从表 讯汇情报本体-1_0_7-证据获取到数据，过滤的范围根据用户的输入来确认。这个表中的所属报告就是某个专题范围、发布时间就是时间范围、原文快照包含了这条报告的数据、证据ID就是报告的ID。\n"
                        + "2、查询出数据后，分析这些数据，根据用户的问题生成一个报告。\n"
                        + "3、输出约束：只输出报告到对话框中", "", "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after104(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「加载专题详情」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after105(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ZhuanTiPeiZhiJiaZaiZhuanTiXiangQingProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.专题详情 ← 过程「加载专题详情」的输出 专题1
        contextEntity.setZhuanTiXiangQing(task.getZhuanTi1(), c);
    }

    /**
     * 手动启动过程「加载专题详情」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual105(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        ZhuanTiPeiZhiJiaZaiZhuanTiXiangQingProcessTask task = new ZhuanTiPeiZhiJiaZaiZhuanTiXiangQingProcessTask(c, hostEntity, overrides != null && overrides.get("专题ID") != null ? GromaValues.toText(overrides.get("专题ID")) : contextEntity.getZhuanTiId(), null);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after105(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「AI修改报告模板配置」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after106(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ZhuanTiPeiZhiAiXiuGaiBaoGaoMoBanPeiZhiProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.AI问答结果 ← 过程「AI修改报告模板配置」的输出 问答结果
        contextEntity.setAiWenDaResult(task.getWenDaResult(), c);
        // 输出影响回写：本对象.AI思考过程 ← 过程「AI修改报告模板配置」的输出 思考过程
        contextEntity.setAiSiKaoProcedure(task.getSiKaoProcedure(), c);
    }

    /**
     * 手动启动过程「AI修改报告模板配置」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual106(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        ZhuanTiPeiZhiAiXiuGaiBaoGaoMoBanPeiZhiProcessTask task = new ZhuanTiPeiZhiAiXiuGaiBaoGaoMoBanPeiZhiProcessTask(c, hostEntity, "", overrides != null && overrides.get("专题ID") != null ? GromaValues.toText(overrides.get("专题ID")) : contextEntity.getAiXiuGaiPeiZhiZhuanTiId(), "", overrides != null && overrides.get("专题名称") != null ? GromaValues.toText(overrides.get("专题名称")) : contextEntity.getAiXiuGaiPeiZhiZhuanTiName(), overrides != null && overrides.get("会话ID") != null ? GromaValues.toText(overrides.get("会话ID")) : contextEntity.getAiHuiHuaId(), overrides != null && overrides.get("修改报告模板描述") != null ? GromaValues.toText(overrides.get("修改报告模板描述")) : contextEntity.getAiXiuGaiPeiZhiMiaoShu(), overrides != null && overrides.get("会话记录管理1") != null ? (SessionRecordManagerEntity) overrides.get("会话记录管理1") : contextEntity.getAiSessionRecordManager());
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after106(c, context, host, task));
        return task;
    }

    /**
     * 手动启动过程「修改专题」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual107(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        return new ZhuanTiPeiZhiXiuGaiZhuanTiProcessTask(c, hostEntity, overrides != null && overrides.get("专题ID") != null ? GromaValues.toText(overrides.get("专题ID")) : contextEntity.getXiuGaiZhuanTiId(), overrides != null && overrides.get("专题名称") != null ? GromaValues.toText(overrides.get("专题名称")) : contextEntity.getXiuGaiZhuanTiName(), overrides != null && overrides.get("专题要求") != null ? GromaValues.toText(overrides.get("专题要求")) : contextEntity.getXiuGaiZhuanTiYaoQiu());
    }

    /**
     * 手动启动「加载专题列表」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after108(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ZhuanTiPeiZhiJiaZaiZhuanTiListProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.专题列表 ← 过程「加载专题列表」的输出 专题1
        contextEntity.setZhuanTiList(task.getZhuanTi1(), c);
    }

    /**
     * 手动启动过程「加载专题列表」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual108(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        ZhuanTiPeiZhiEntity hostEntity = (ZhuanTiPeiZhiEntity) host;
        ZhuanTiPeiZhiJiaZaiZhuanTiListProcessTask task = new ZhuanTiPeiZhiJiaZaiZhuanTiListProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after108(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「查询每日报告详情」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after109(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            ChaXunMeiRiBaoGaoXiangQingProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.报告详情数据 ← 过程「查询每日报告详情」的输出 报告1
        contextEntity.setBaoGaoXiangQingShuJu(task.getBaoGao1(), c);
    }

    /**
     * 手动启动过程「查询每日报告详情」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual109(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        ChaXunMeiRiBaoGaoXiangQingProcessTask task = new ChaXunMeiRiBaoGaoXiangQingProcessTask(c, overrides != null && overrides.get("报告ID") != null ? GromaValues.toText(overrides.get("报告ID")) : contextEntity.getBaoGaoId(), null);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after109(c, context, host, task));
        return task;
    }

    /**
     * 手动启动过程「启用或者停用事件推送规则」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual110(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiQiYongHuoZheTingYongShiJianTuiSongGuiZeProcessTask(c, hostEntity, overrides != null && overrides.get("事件ID") != null ? GromaValues.toText(overrides.get("事件ID")) : contextEntity.getShiJianId(), overrides != null && overrides.get("状态") != null ? GromaValues.toText(overrides.get("状态")) : contextEntity.getShiJianState());
    }

    /**
     * 手动启动「事件推送规则」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after111(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.事件推送规则列表 ← 过程「事件推送规则」的输出 事件推送规则1
        contextEntity.setShiJianTuiSongGuiZeList(task.getShiJianTuiSongGuiZe1(), c);
    }

    /**
     * 手动启动过程「事件推送规则」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual111(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeProcessTask task = new BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after111(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「新增情报数量」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after112(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            QingBaoTotalLanNewZengQingBaoCountProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.本日新增情报数量 ← 过程「新增情报数量」的输出 新增情报
        contextEntity.setBenRiNewZengQingBaoCount(task.getNewZengQingBao(), c);
    }

    /**
     * 手动启动过程「新增情报数量」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual112(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        QingBaoTotalLanNewZengQingBaoCountProcessTask task = new QingBaoTotalLanNewZengQingBaoCountProcessTask(c, hostEntity, "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after112(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「定期报告任务」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after113(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            BaoGaoGeneratePeiZhiDingQiBaoGaoTaskProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.定时报告任务列表 ← 过程「定期报告任务」的输出 定时报告任务1
        contextEntity.setDingShiBaoGaoTaskList(task.getDingShiBaoGaoTask1(), c);
    }

    /**
     * 手动启动过程「定期报告任务」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual113(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        BaoGaoGeneratePeiZhiDingQiBaoGaoTaskProcessTask task = new BaoGaoGeneratePeiZhiDingQiBaoGaoTaskProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after113(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「监控专题」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after114(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            QingBaoTotalLanJianKongZhuanTiProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.监控专题数量 ← 过程「监控专题」的输出 专题数量
        contextEntity.setJianKongZhuanTiCount(task.getZhuanTiCount(), c);
    }

    /**
     * 手动启动过程「监控专题」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual114(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        QingBaoTotalLanJianKongZhuanTiProcessTask task = new QingBaoTotalLanJianKongZhuanTiProcessTask(c, hostEntity, "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after114(c, context, host, task));
        return task;
    }

    /**
     * 手动启动过程「启用或者停用定期报告任务」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual115(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiQiYongHuoZheTingYongDingQiBaoGaoTaskProcessTask(c, hostEntity, overrides != null && overrides.get("任务ID") != null ? GromaValues.toText(overrides.get("任务ID")) : contextEntity.getTaskId(), overrides != null && overrides.get("状态") != null ? GromaValues.toText(overrides.get("状态")) : contextEntity.getTaskState());
    }

    /**
     * 手动启动过程「创建定期报告任务」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual116(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiCreateDingQiBaoGaoTaskProcessTask(c, hostEntity, overrides != null && overrides.get("定时报告任务1") != null ? (DingShiBaoGaoTaskReadOnly) overrides.get("定时报告任务1") : contextEntity.getCreateDingShiBaoGaoTask());
    }

    /**
     * 手动启动「已生成报告」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after117(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            QingBaoTotalLanAlreadyGenerateBaoGaoProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.本月已生成报告书数量 ← 过程「已生成报告」的输出 本月报告数量
        contextEntity.setBenYueAlreadyGenerateBaoGaoShuCount(task.getBenYueBaoGaoCount(), c);
    }

    /**
     * 手动启动过程「已生成报告」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual117(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        QingBaoTotalLanAlreadyGenerateBaoGaoProcessTask task = new QingBaoTotalLanAlreadyGenerateBaoGaoProcessTask(c, hostEntity, "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after117(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「定期报告任务详情」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after118(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            BaoGaoGeneratePeiZhiDingQiBaoGaoTaskXiangQingProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.定时报告任务详情 ← 过程「定期报告任务详情」的输出 定时报告任务1
        contextEntity.setDingShiBaoGaoTaskXiangQing(task.getDingShiBaoGaoTask1(), c);
    }

    /**
     * 手动启动过程「定期报告任务详情」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual118(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        BaoGaoGeneratePeiZhiDingQiBaoGaoTaskXiangQingProcessTask task = new BaoGaoGeneratePeiZhiDingQiBaoGaoTaskXiangQingProcessTask(c, hostEntity, overrides != null && overrides.get("任务ID") != null ? GromaValues.toText(overrides.get("任务ID")) : contextEntity.getTaskXiangQingId(), null);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after118(c, context, host, task));
        return task;
    }

    /**
     * 手动启动过程「创建事件推送规则」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual119(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiCreateShiJianTuiSongGuiZeProcessTask(c, hostEntity, overrides != null && overrides.get("事件推送规则1") != null ? (ShiJianTuiSongGuiZeReadOnly) overrides.get("事件推送规则1") : contextEntity.getCreateShiJianTuiSongGuiZe());
    }

    /**
     * 手动启动「推送事件」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after120(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            QingBaoTotalLanTuiSongShiJianProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.热点事件推送数量 ← 过程「推送事件」的输出 事件数量
        contextEntity.setReDianShiJianTuiSongCount(task.getShiJianCount(), c);
    }

    /**
     * 手动启动过程「推送事件」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual120(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        QingBaoTotalLanTuiSongShiJianProcessTask task = new QingBaoTotalLanTuiSongShiJianProcessTask(c, hostEntity, "");
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after120(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「事件推送规则详情」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after121(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeXiangQingProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.事件推送规则详情 ← 过程「事件推送规则详情」的输出 事件推送规则1
        contextEntity.setShiJianTuiSongGuiZeXiangQing(task.getShiJianTuiSongGuiZe1(), c);
    }

    /**
     * 手动启动过程「事件推送规则详情」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual121(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeXiangQingProcessTask task = new BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeXiangQingProcessTask(c, hostEntity, overrides != null && overrides.get("规则ID") != null ? GromaValues.toText(overrides.get("规则ID")) : contextEntity.getGuiZeXiangQingId(), null);
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after121(c, context, host, task));
        return task;
    }

    /**
     * 手动启动「查询当天的报告列表」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after122(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            QingBaoTotalLanChaXunDangDayDeBaoGaoListProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.每日报告列表数据 ← 过程「查询当天的报告列表」的输出 报告1
        contextEntity.setMeiRiBaoGaoListShuJu(task.getBaoGao1(), c);
    }

    /**
     * 手动启动过程「查询当天的报告列表」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual122(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        QingBaoTotalLanChaXunDangDayDeBaoGaoListProcessTask task = new QingBaoTotalLanChaXunDangDayDeBaoGaoListProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after122(c, context, host, task));
        return task;
    }

    /**
     * 手动启动过程「修改定期报告任务」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual123(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiXiuGaiDingQiBaoGaoTaskProcessTask(c, hostEntity, overrides != null && overrides.get("任务ID") != null ? GromaValues.toText(overrides.get("任务ID")) : contextEntity.getXiuGaiTaskId(), overrides != null && overrides.get("定时报告任务1") != null ? (DingShiBaoGaoTaskReadOnly) overrides.get("定时报告任务1") : contextEntity.getXiuGaiDingShiBaoGaoTask());
    }

    /**
     * 手动启动「查询当天的热点事件」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after124(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            QingBaoTotalLanChaXunDangDayDeReDianShiJianProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.热点事件列表 ← 过程「查询当天的热点事件」的输出 报告1
        contextEntity.setReDianShiJianList(task.getBaoGao1(), c);
    }

    /**
     * 手动启动过程「查询当天的热点事件」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual124(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        QingBaoTotalLanChaXunDangDayDeReDianShiJianProcessTask task = new QingBaoTotalLanChaXunDangDayDeReDianShiJianProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after124(c, context, host, task));
        return task;
    }

    /**
     * 手动启动过程「删除定事件推送规则」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual125(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiShanChuDingShiJianTuiSongGuiZeProcessTask(c, hostEntity, overrides != null && overrides.get("事件ID") != null ? GromaValues.toText(overrides.get("事件ID")) : contextEntity.getShanChuGuiZeId());
    }

    /**
     * 手动启动过程「修改事件推送规则」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual126(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiXiuGaiShiJianTuiSongGuiZeProcessTask(c, hostEntity, overrides != null && overrides.get("事件ID") != null ? GromaValues.toText(overrides.get("事件ID")) : contextEntity.getXiuGaiGuiZeId(), overrides != null && overrides.get("事件修改内容") != null ? GromaValues.toText(overrides.get("事件修改内容")) : contextEntity.getShiJianXiuGaiContent());
    }

    /**
     * 手动启动「报告中心列表」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after127(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            QingBaoTotalLanBaoGaoZhongXinListProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.报告中心列表 ← 过程「报告中心列表」的输出 报告1
        contextEntity.setBaoGaoZhongXinList(task.getBaoGao1(), c);
    }

    /**
     * 手动启动过程「报告中心列表」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual127(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        QingBaoTotalLanBaoGaoZhongXinListProcessTask task = new QingBaoTotalLanBaoGaoZhongXinListProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after127(c, context, host, task));
        return task;
    }

    /**
     * 手动启动过程「删除定期报告任务」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual128(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        BaoGaoGeneratePeiZhiEntity hostEntity = (BaoGaoGeneratePeiZhiEntity) host;
        return new BaoGaoGeneratePeiZhiShanChuDingQiBaoGaoTaskProcessTask(c, hostEntity, overrides != null && overrides.get("任务ID") != null ? GromaValues.toText(overrides.get("任务ID")) : contextEntity.getShanChuTaskId());
    }

    /**
     * 手动启动「热点与舆情列表」成功后的后置动作（输出影响回写读取 task 的形参终值）
     */
    private void after129(GromaWorldContext c, BaseSimEntity context, BaseSimEntity host,
            QingBaoTotalLanReDianYuYuQingListProcessTask task) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        // 输出影响回写：本对象.热点舆情列表 ← 过程「热点与舆情列表」的输出 报告1
        contextEntity.setReDianYuQingList(task.getBaoGao1(), c);
    }

    /**
     * 手动启动过程「热点与舆情列表」：overrides 按中文形参名覆盖画布默认实参；调用方负责 c.launch
     */
    private GromaProcessTask startManual129(GromaWorldContext c, BaseSimEntity context,
            BaseSimEntity host, Map<String, Object> overrides) {
        DefaultSceneEntity contextEntity = (DefaultSceneEntity) context;
        QingBaoTotalLanEntity hostEntity = (QingBaoTotalLanEntity) host;
        QingBaoTotalLanReDianYuYuQingListProcessTask task = new QingBaoTotalLanReDianYuYuQingListProcessTask(c, hostEntity, new java.util.ArrayList<>(16));
        task.setWiringContext(contextEntity);
        task.setCompletionHook(() -> after129(c, context, host, task));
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
        return List.of(new GromaModuleRuntime.SceneDescriptor("defaultScene", "默认场景", "方圆运行场景：默认场景", "pV6ugY9l7VwUV6U4dL3"));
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
            case "WenTiList" -> {
                return new WenTiListEntity(instanceId);
            }
            case "BaoGaoGeneratePeiZhi" -> {
                return new BaoGaoGeneratePeiZhiEntity(instanceId);
            }
            case "ZhiNengWenDaBaoGao" -> {
                return new ZhiNengWenDaBaoGaoEntity(instanceId);
            }
            case "GeoRoute" -> {
                return new GeoRouteEntity(instanceId);
            }
            case "Xhagentfw" -> {
                return new XhagentfwEntity(instanceId);
            }
            case "GuanKeyCi" -> {
                return new GuanKeyCiEntity(instanceId);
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
            case "Xhagentfw2" -> {
                return new Xhagentfw2Entity(instanceId);
            }
            case "DiTuZhanShiObject" -> {
                return new DiTuZhanShiObjectEntity(instanceId);
            }
            case "ResultInfoQingDan" -> {
                return new ResultInfoQingDanEntity(instanceId);
            }
            case "HangXianDian" -> {
                return new HangXianDianEntity(instanceId);
            }
            case "BaoGaoMoBanPeiZhi" -> {
                return new BaoGaoMoBanPeiZhiEntity(instanceId);
            }
            case "QingBaoCaiJi" -> {
                return new QingBaoCaiJiEntity(instanceId);
            }
            case "TargetDian" -> {
                return new TargetDianEntity(instanceId);
            }
            case "ZhengJu" -> {
                return new ZhengJuEntity(instanceId);
            }
            case "Sessionlb" -> {
                return new SessionlbEntity(instanceId);
            }
            case "Sessionlb2" -> {
                return new Sessionlb2Entity(instanceId);
            }
            case "FileService" -> {
                return new FileServiceEntity(instanceId);
            }
            case "ZuoZhanTime" -> {
                return new ZuoZhanTimeEntity(instanceId);
            }
            case "DaMoXingWenDa" -> {
                return new DaMoXingWenDaEntity(instanceId);
            }
            case "BanSuiInfo" -> {
                return new BanSuiInfoEntity(instanceId);
            }
            case "SheShiDanYuan" -> {
                return new SheShiDanYuanEntity(instanceId);
            }
            case "ShuJuYuan" -> {
                return new ShuJuYuanEntity(instanceId);
            }
            case "ShiJianTuiSongGuiZe" -> {
                return new ShiJianTuiSongGuiZeEntity(instanceId);
            }
            case "GisDiTuService" -> {
                return new GisDiTuServiceEntity(instanceId);
            }
            case "Agentfw" -> {
                return new AgentfwEntity(instanceId);
            }
            case "DingShiBaoGaoTask" -> {
                return new DingShiBaoGaoTaskEntity(instanceId);
            }
            case "TongZhi" -> {
                return new TongZhiEntity(instanceId);
            }
            case "FeiJiDanYuan" -> {
                return new FeiJiDanYuanEntity(instanceId);
            }
            case "ZhuanTi" -> {
                return new ZhuanTiEntity(instanceId);
            }
            case "DiTuDanYuan" -> {
                return new DiTuDanYuanEntity(instanceId);
            }
            case "SessionRecord" -> {
                return new SessionRecordEntity(instanceId);
            }
            case "SessionRecordManager" -> {
                return new SessionRecordManagerEntity(instanceId);
            }
            case "ResultInfo" -> {
                return new ResultInfoEntity(instanceId);
            }
            case "FanHuiResult" -> {
                return new FanHuiResultEntity(instanceId);
            }
            case "Agentlb" -> {
                return new AgentlbEntity(instanceId);
            }
            case "Agentlb2" -> {
                return new Agentlb2Entity(instanceId);
            }
            case "QingBaoTotalLan" -> {
                return new QingBaoTotalLanEntity(instanceId);
            }
            case "BaoGaoMoBan" -> {
                return new BaoGaoMoBanEntity(instanceId);
            }
            case "ZhuanTiPeiZhi" -> {
                return new ZhuanTiPeiZhiEntity(instanceId);
            }
            case "GeoPoint" -> {
                return new GeoPointEntity(instanceId);
            }
            case "Sessionlb3" -> {
                return new Sessionlb3Entity(instanceId);
            }
            case "ZhiNengWenDaHuiHua" -> {
                return new ZhiNengWenDaHuiHuaEntity(instanceId);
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
            case "BaoGao" -> {
                return new BaoGaoEntity(instanceId);
            }
            case "PointYangShi" -> {
                return new PointYangShiEntity(instanceId);
            }
            case "JianSuo" -> {
                return new JianSuoEntity(instanceId);
            }
            case "WaiWangDaMoXingService" -> {
                return new WaiWangDaMoXingServiceEntity(instanceId);
            }
            case "Agentlb3" -> {
                return new Agentlb3Entity(instanceId);
            }
            case "WaterSurfaceJianTingDanYuan" -> {
                return new WaterSurfaceJianTingDanYuanEntity(instanceId);
            }
            case "DefaultScene" -> {
                return new DefaultSceneEntity(instanceId);
            }
            case "ShiYongMoBan" -> {
                return new ShiYongMoBanEntity(instanceId);
            }
            case "ShuYuTuiSongGuiZe" -> {
                return new ShuYuTuiSongGuiZeEntity(instanceId);
            }
            case "ShuYuDingShiTask" -> {
                return new ShuYuDingShiTaskEntity(instanceId);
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
        if ("ent:N5MwwKhPIhTUllHbjRE".equals(defKey) && context instanceof SessionRecordManagerEntity) {
            task.setCompletionHook(() -> after2(ctx, context, host, (SessionRecordManagerGenerateHuiHuaShuJuProcessTask) task));
            return;
        }
        if ("dv:designView_e86f9688b36e4a54b748ccc4588e1e1f".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after99(ctx, context, host, (ZhuanTiPeiZhiChaXunZhuanTiMoBanPeiZhiShuJuProcessTask) task));
            return;
        }
        if ("dv:designView_357bc5115e4a42d9b0ed2a294bb422ac".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after104(ctx, context, host, (ZhiNengWenDaBaoGaoWenDaProcedureProcessTask) task));
            return;
        }
        if ("dv:designView_81b8a922066c41d7a033eab0db8ac521".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after105(ctx, context, host, (ZhuanTiPeiZhiJiaZaiZhuanTiXiangQingProcessTask) task));
            return;
        }
        if ("dv:designView_75545d7b554e4cca9ec5493c513f9d67".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after106(ctx, context, host, (ZhuanTiPeiZhiAiXiuGaiBaoGaoMoBanPeiZhiProcessTask) task));
            return;
        }
        if ("dv:designView_324e112ec6064dda88ad4a51a7727fc9".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after108(ctx, context, host, (ZhuanTiPeiZhiJiaZaiZhuanTiListProcessTask) task));
            return;
        }
        if ("dv:designView_1c6c2191dd4246c38bceec76674b1084".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after109(ctx, context, host, (ChaXunMeiRiBaoGaoXiangQingProcessTask) task));
            return;
        }
        if ("dv:designView_e54facab06da4482a235fa724b332e0a".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after111(ctx, context, host, (BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeProcessTask) task));
            return;
        }
        if ("dv:designView_7588ba69fe1846638b96cbf117a9667b".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after112(ctx, context, host, (QingBaoTotalLanNewZengQingBaoCountProcessTask) task));
            return;
        }
        if ("dv:designView_218c7e12da014df1b74b888c3b57fff5".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after113(ctx, context, host, (BaoGaoGeneratePeiZhiDingQiBaoGaoTaskProcessTask) task));
            return;
        }
        if ("dv:designView_59c9179889c0453ca82c2717e771ed74".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after114(ctx, context, host, (QingBaoTotalLanJianKongZhuanTiProcessTask) task));
            return;
        }
        if ("dv:designView_dbe6ae6eb8cd49b8a03feb1257641db5".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after117(ctx, context, host, (QingBaoTotalLanAlreadyGenerateBaoGaoProcessTask) task));
            return;
        }
        if ("dv:designView_27e799615c734ed3ac5eb00d777929e1".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after118(ctx, context, host, (BaoGaoGeneratePeiZhiDingQiBaoGaoTaskXiangQingProcessTask) task));
            return;
        }
        if ("dv:designView_adacf0266e9b4d01a50bc98cff36ff20".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after120(ctx, context, host, (QingBaoTotalLanTuiSongShiJianProcessTask) task));
            return;
        }
        if ("dv:designView_612452a078974aca8bccdd0217cf200f".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after121(ctx, context, host, (BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeXiangQingProcessTask) task));
            return;
        }
        if ("dv:designView_14d5383dca544327bd3c181b42964e82".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after122(ctx, context, host, (QingBaoTotalLanChaXunDangDayDeBaoGaoListProcessTask) task));
            return;
        }
        if ("dv:designView_c823730aff9344cfa1b3d30a6d6a50e3".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after124(ctx, context, host, (QingBaoTotalLanChaXunDangDayDeReDianShiJianProcessTask) task));
            return;
        }
        if ("dv:designView_2ecff70404cc4a3fa171a5bcb43ec2c1".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after127(ctx, context, host, (QingBaoTotalLanBaoGaoZhongXinListProcessTask) task));
            return;
        }
        if ("dv:designView_e5ee2dcab4cd4f95a6f06c0a87a2160a".equals(defKey) && context instanceof DefaultSceneEntity) {
            task.setCompletionHook(() -> after129(ctx, context, host, (QingBaoTotalLanReDianYuYuQingListProcessTask) task));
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
        return List.of(new GromaModuleRuntime.ManualStartDescriptor("dv:designView_218c7e12da014df1b74b888c3b57fff5", "定期报告任务", "BaoGaoGeneratePeiZhi", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_e54facab06da4482a235fa724b332e0a", "事件推送规则", "BaoGaoGeneratePeiZhi", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_612452a078974aca8bccdd0217cf200f", "事件推送规则详情", "BaoGaoGeneratePeiZhi", List.of("规则ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_27e799615c734ed3ac5eb00d777929e1", "定期报告任务详情", "BaoGaoGeneratePeiZhi", List.of("任务ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_fbf668d0c1244dc693e429083dcb7876", "创建定期报告任务", "BaoGaoGeneratePeiZhi", List.of("定时报告任务1")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_e3969442e5c14ba49d0c7f8443422580", "创建事件推送规则", "BaoGaoGeneratePeiZhi", List.of("事件推送规则1")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_b0090d566ece417d87c01b55fe6e747b", "修改定期报告任务", "BaoGaoGeneratePeiZhi", List.of("任务ID", "定时报告任务1")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_ed53a35f78244cc2b4027aa83b4331f1", "修改事件推送规则", "BaoGaoGeneratePeiZhi", List.of("事件ID", "事件修改内容")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_205c575e6ae04ba1928fdaf1b1b29215", "删除定期报告任务", "BaoGaoGeneratePeiZhi", List.of("任务ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_dc872c767362452abc1908fb770d20ea", "删除定事件推送规则", "BaoGaoGeneratePeiZhi", List.of("事件ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_36f42e74e9394838a10c59764f8c639f", "启用或者停用定期报告任务", "BaoGaoGeneratePeiZhi", List.of("任务ID", "状态")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_37ed9b0b749140a6934ed475a8ba2aee", "启用或者停用事件推送规则", "BaoGaoGeneratePeiZhi", List.of("事件ID", "状态")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_357bc5115e4a42d9b0ed2a294bb422ac", "问答过程", "ZhiNengWenDaBaoGao", List.of("会话记录管理1", "会话ID", "用户问题", "提示词")), new GromaModuleRuntime.ManualStartDescriptor("ent:4HaTt0uMb22kCqmWbX3", "响应权限请求", "Xhagentfw", List.of("会话id", "请求id", "原因", "决定(allow/deny)")), new GromaModuleRuntime.ManualStartDescriptor("ent:VfsS67OpTZqqqvik1yP", "中止当前消息", "Xhagentfw", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("ent:BCLFNaJE4L7nMojsZXr", "列出活跃会话", "Xhagentfw", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:ttwm5mPpqtRbggbO12j", "健康检查", "Xhagentfw", List.of("状态")), new GromaModuleRuntime.ManualStartDescriptor("ent:QXZ1EWiH1Xamwgh1hEA", "创建会话", "Xhagentfw", List.of("agent名称", "工作路径")), new GromaModuleRuntime.ManualStartDescriptor("ent:nnaBLCjBhB00ixxnWVT", "结束会话", "Xhagentfw", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("ent:0i7PLLDz05UpuFXNTNO", "获取会话详情", "Xhagentfw", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("ent:pupDfGYUz1cVAGwR98y", "列出可用agent", "Xhagentfw", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:wFrF49J9jH9mlSxAZAL", "发送消息", "Xhagentfw", List.of("请求文字", "会话id")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3", "判断文件是否存在", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_218a29d6cd004955b234ad6b1bafc7b6", "判断是否为空文件", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_80233ba35326427aa7886a6ec6051604", "读取文本内容", "FileType", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:VRI8LuKclLkz5wsmKka", "响应权限请求", "Xhagentfw2", List.of("会话id", "请求id", "原因", "决定(allow/deny)")), new GromaModuleRuntime.ManualStartDescriptor("ent:0nBwKG8O24twmOZv4rH", "中止当前消息", "Xhagentfw2", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("ent:i1MYyx6mcDo1y6VAQJS", "列出活跃会话", "Xhagentfw2", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:AzgtjxBmCpnpDITuPMy", "健康检查", "Xhagentfw2", List.of("状态")), new GromaModuleRuntime.ManualStartDescriptor("ent:Qh4KzNCU3iZgEbZQG6p", "创建会话", "Xhagentfw2", List.of("agent名称", "工作路径")), new GromaModuleRuntime.ManualStartDescriptor("ent:s3LpgyQo3WWIgNGqriq", "结束会话", "Xhagentfw2", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("ent:gBPVZldR074eRLxD61W", "获取会话详情", "Xhagentfw2", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("ent:E71Irx528Ioqu9boTTG", "列出可用agent", "Xhagentfw2", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:bWzvL4FCsCHoM1uPSvF", "发送消息", "Xhagentfw2", List.of("请求文字", "会话id")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_6785b5ad226f4145b4ad1beda82c1d7a", "定时报告任务采集", "QingBaoCaiJi", List.of("专题和对应的模板文本")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_3fc5d35f3eae41449ded033f5cf5fd1f", "事件规则", "QingBaoCaiJi", List.of("专题和对应的模板文本")), new GromaModuleRuntime.ManualStartDescriptor("ent:rxdnGDCWlbpOGBwd3RG", "判断文件是否存在", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:R4yssk5cauVoZXGtqkM", "逐行读取文件内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:IeK32FL7HMYxvSd4PnP", "判断文件是否为空", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:Ne04mUfbnKpBEjTlARK", "文件初始化", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:3UULlXsUgqgKXOiinlG", "读取文本内容", "FileService", List.of("路径/标识")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_qEyziWAETSeY6GU8gHL", "执行回答", "DaMoXingWenDa", List.of("模型", "问题")), new GromaModuleRuntime.ManualStartDescriptor("ent:PMH0PRDS5GljpsOF6fj", "清空场景", "GisDiTuService", List.of("主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:Ly7TliEA6etBwHGJs2F", "停止要素移动", "GisDiTuService", List.of("标识")), new GromaModuleRuntime.ManualStartDescriptor("ent:xfOgJxPRy8mUxortBwW", "设置要素爆炸效果", "GisDiTuService", List.of("缩放", "图片", "开始时间", "持续时间", "标识", "主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:VBueTjXkPFZsI9kyxvN", "地图上移除对象", "GisDiTuService", List.of("标识", "主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:ewCDQksodRRI02RURSE", "添加单个要素到地图上", "GisDiTuService", List.of("单个要素信息")), new GromaModuleRuntime.ManualStartDescriptor("ent:KgcFJsXXKA7d9PJ52hq", "更新地图对象位置JSON", "GisDiTuService", List.of("标识", "时间坐标", "主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:OVrUDhb8B63U2R7pAHc", "设置要素闪烁效果", "GisDiTuService", List.of("标识", "主题", "步长", "最大透明度", "颜色", "时间")), new GromaModuleRuntime.ManualStartDescriptor("ent:7C0bxcDfdgUwxNIYDtT", "初始化地图场景", "GisDiTuService", List.of("当前时间", "主题", "是否仅渲染3D模式", "开始时间", "俯仰角度值", "当前动画速度", "方向角度值", "停止时间", "翻滚角度值", "标识", "中心坐标纬度", "是否开启时钟动画", "中心坐标高度", "是否显示太阳", "中心坐标经度", "是否显示月亮")), new GromaModuleRuntime.ManualStartDescriptor("ent:Xd9HNb3GDD6iHzBnyyr", "初始化时间轴", "GisDiTuService", List.of("结束时间", "开始时间")), new GromaModuleRuntime.ManualStartDescriptor("ent:jKcxdyhDaxyJkn3hu9n", "地图呈现", "GisDiTuService", List.of("地理信息")), new GromaModuleRuntime.ManualStartDescriptor("ent:Vr9Fc18cQwCWaDaCHfH", "更新要素样式", "GisDiTuService", List.of("是否贴地", "图形类型", "透明度", "标识", "主题", "颜色")), new GromaModuleRuntime.ManualStartDescriptor("ent:T1AeolPYr3x0aly1Bx0", "控制图层树", "GisDiTuService", List.of("主题", "是否显示")), new GromaModuleRuntime.ManualStartDescriptor("ent:rJaDutEkN44oYKuki55", "更新要素弹出面板Html", "GisDiTuService", List.of("标识", "要素信息", "主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:6hAPQC0t1vsWD9ejqeV", "更新要素面板", "GisDiTuService", List.of("标识", "主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:QQS0PWO1q0NBAZDEg6b", "地图动画控制", "GisDiTuService", List.of("控制类型")), new GromaModuleRuntime.ManualStartDescriptor("ent:bd0iFaB2smnrylwXXeZ", "单个对象上图", "GisDiTuService", List.of("地图展示对象")), new GromaModuleRuntime.ManualStartDescriptor("ent:d8vwUXZE4jxdD6hzWoT", "多对象上图", "GisDiTuService", List.of("地图展示对象")), new GromaModuleRuntime.ManualStartDescriptor("ent:UIldc3bQC7D4w3VRGda", "移除图层和对象", "GisDiTuService", List.of("图层", "主题")), new GromaModuleRuntime.ManualStartDescriptor("ent:VQqMpq3XBQ6jtkxZR47", "响应权限请求", "Agentfw", List.of("会话id", "决定(allow/deny)", "请求id", "原因")), new GromaModuleRuntime.ManualStartDescriptor("ent:QJsYCzHU5eiWKjxYiqr", "列出可用agent", "Agentfw", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:ubmhhAoQVtHwWA4gM1h", "健康检查", "Agentfw", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:ngFBq8qkGGHEivVx96u", "中止当前消息", "Agentfw", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("ent:UWZHPC5VngSnMdV3mRz", "获取会话详情", "Agentfw", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("ent:U5LBQc1EkEarJ9G0Ax1", "创建会话", "Agentfw", List.of("agent名称", "工作路径")), new GromaModuleRuntime.ManualStartDescriptor("ent:GLP6T2qCmkI1SGEAIyd", "结束会话", "Agentfw", List.of("会话id")), new GromaModuleRuntime.ManualStartDescriptor("ent:JQk3dCcQqbbCbtFG74s", "列出活跃会话", "Agentfw", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:ZeCj00JtrYEsei04BFW", "发送消息", "Agentfw", List.of("请求文字", "会话id")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_6FZMGx5A32BN2xGhLjX", "进入会话生成状态", "SessionRecordManager", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_9cOJiiuj3MZoi49o2fq", "创建会话记录", "SessionRecordManager", List.of("问题")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_KmXC1dmzA6RiIoa59iO", "更新会话过程内容", "SessionRecordManager", List.of("生成过程内容")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_O0AQTnda9NdcVpLWBwt", "完成会话记录", "SessionRecordManager", List.of("生成结果内容")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_2ecff70404cc4a3fa171a5bcb43ec2c1", "报告中心列表", "QingBaoTotalLan", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_c823730aff9344cfa1b3d30a6d6a50e3", "查询当天的热点事件", "QingBaoTotalLan", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_e5ee2dcab4cd4f95a6f06c0a87a2160a", "热点与舆情列表", "QingBaoTotalLan", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_14d5383dca544327bd3c181b42964e82", "查询当天的报告列表", "QingBaoTotalLan", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_dbe6ae6eb8cd49b8a03feb1257641db5", "已生成报告", "QingBaoTotalLan", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_adacf0266e9b4d01a50bc98cff36ff20", "推送事件", "QingBaoTotalLan", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_7588ba69fe1846638b96cbf117a9667b", "新增情报数量", "QingBaoTotalLan", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_59c9179889c0453ca82c2717e771ed74", "监控专题", "QingBaoTotalLan", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_75545d7b554e4cca9ec5493c513f9d67", "AI修改报告模板配置", "ZhuanTiPeiZhi", List.of("专题ID", "专题名称", "会话ID", "修改报告模板描述", "会话记录管理1")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_81b8a922066c41d7a033eab0db8ac521", "加载专题详情", "ZhuanTiPeiZhi", List.of("专题ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_a2b201160186449b8af73dfac81e2f04", "新增专题", "ZhuanTiPeiZhi", List.of("专题名称", "专题要求", "模板生成要求")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_dae6aa89c0ce445380ff8dba9cf5cc4a", "修改专题", "ZhuanTiPeiZhi", List.of("专题ID", "专题名称", "专题要求")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_08349d60b09a41adb4b1f07b264f7fe4", "删除专题", "ZhuanTiPeiZhi", List.of("专题ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_327a10734c424683bf9a81249881e3f0", "修改专题模板配置数据", "ZhuanTiPeiZhi", List.of("报告模板配置1", "专题ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_d4abe54560d844519f08b050873baf69", "新增专题模板配置", "ZhuanTiPeiZhi", List.of("报告模板配置1", "模板ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_e86f9688b36e4a54b748ccc4588e1e1f", "查询专题模板配置数据", "ZhuanTiPeiZhi", List.of("所属专题ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_1b7a7bad0c024749899a7ef087d56fad", "删除专题模板配置数据", "ZhuanTiPeiZhi", List.of("节点ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_324e112ec6064dda88ad4a51a7727fc9", "加载专题列表", "ZhuanTiPeiZhi", List.of()), new GromaModuleRuntime.ManualStartDescriptor("ent:gzjhBwbg80OOwIjFPWt", "大模型问答", "WaiWangDaMoXingService", List.of("使用模型", "使用流返回数据", "问题列表")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_e86f9688b36e4a54b748ccc4588e1e1f", "查询专题模板配置数据", "DefaultScene", List.of("所属专题ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_d4abe54560d844519f08b050873baf69", "新增专题模板配置", "DefaultScene", List.of("报告模板配置1", "模板ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_327a10734c424683bf9a81249881e3f0", "修改专题模板配置数据", "DefaultScene", List.of("报告模板配置1", "专题ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_a2b201160186449b8af73dfac81e2f04", "新增专题", "DefaultScene", List.of("专题名称", "专题要求", "模板生成要求")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_1b7a7bad0c024749899a7ef087d56fad", "删除专题模板配置数据", "DefaultScene", List.of("节点ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_357bc5115e4a42d9b0ed2a294bb422ac", "问答过程", "DefaultScene", List.of("会话记录管理1", "会话ID", "用户问题", "提示词")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_81b8a922066c41d7a033eab0db8ac521", "加载专题详情", "DefaultScene", List.of("专题ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_75545d7b554e4cca9ec5493c513f9d67", "AI修改报告模板配置", "DefaultScene", List.of("专题ID", "专题名称", "会话ID", "修改报告模板描述", "会话记录管理1")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_dae6aa89c0ce445380ff8dba9cf5cc4a", "修改专题", "DefaultScene", List.of("专题ID", "专题名称", "专题要求")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_324e112ec6064dda88ad4a51a7727fc9", "加载专题列表", "DefaultScene", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_1c6c2191dd4246c38bceec76674b1084", "查询每日报告详情", "DefaultScene", List.of("报告ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_37ed9b0b749140a6934ed475a8ba2aee", "启用或者停用事件推送规则", "DefaultScene", List.of("事件ID", "状态")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_e54facab06da4482a235fa724b332e0a", "事件推送规则", "DefaultScene", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_7588ba69fe1846638b96cbf117a9667b", "新增情报数量", "DefaultScene", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_218c7e12da014df1b74b888c3b57fff5", "定期报告任务", "DefaultScene", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_59c9179889c0453ca82c2717e771ed74", "监控专题", "DefaultScene", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_36f42e74e9394838a10c59764f8c639f", "启用或者停用定期报告任务", "DefaultScene", List.of("任务ID", "状态")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_fbf668d0c1244dc693e429083dcb7876", "创建定期报告任务", "DefaultScene", List.of("定时报告任务1")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_dbe6ae6eb8cd49b8a03feb1257641db5", "已生成报告", "DefaultScene", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_27e799615c734ed3ac5eb00d777929e1", "定期报告任务详情", "DefaultScene", List.of("任务ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_e3969442e5c14ba49d0c7f8443422580", "创建事件推送规则", "DefaultScene", List.of("事件推送规则1")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_adacf0266e9b4d01a50bc98cff36ff20", "推送事件", "DefaultScene", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_612452a078974aca8bccdd0217cf200f", "事件推送规则详情", "DefaultScene", List.of("规则ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_14d5383dca544327bd3c181b42964e82", "查询当天的报告列表", "DefaultScene", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_b0090d566ece417d87c01b55fe6e747b", "修改定期报告任务", "DefaultScene", List.of("任务ID", "定时报告任务1")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_c823730aff9344cfa1b3d30a6d6a50e3", "查询当天的热点事件", "DefaultScene", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_dc872c767362452abc1908fb770d20ea", "删除定事件推送规则", "DefaultScene", List.of("事件ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_ed53a35f78244cc2b4027aa83b4331f1", "修改事件推送规则", "DefaultScene", List.of("事件ID", "事件修改内容")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_2ecff70404cc4a3fa171a5bcb43ec2c1", "报告中心列表", "DefaultScene", List.of()), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_205c575e6ae04ba1928fdaf1b1b29215", "删除定期报告任务", "DefaultScene", List.of("任务ID")), new GromaModuleRuntime.ManualStartDescriptor("dv:designView_e5ee2dcab4cd4f95a6f06c0a87a2160a", "热点与舆情列表", "DefaultScene", List.of()));
    }

    /**
     * 手动启动过程：宿主按类型校验，成员路径经 resolveHost 解析；未注册的键返回 null
     */
    @Override
    public GromaProcessTask startManually(String defKey, GromaWorldContext ctx, BaseSimEntity host,
            Map<String, Object> argOverrides) {
        if ("dv:designView_218c7e12da014df1b74b888c3b57fff5".equals(defKey) && host instanceof BaoGaoGeneratePeiZhiEntity) {
            BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) host;
            return startManual7(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_e54facab06da4482a235fa724b332e0a".equals(defKey) && host instanceof BaoGaoGeneratePeiZhiEntity) {
            BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) host;
            return startManual8(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_612452a078974aca8bccdd0217cf200f".equals(defKey) && host instanceof BaoGaoGeneratePeiZhiEntity) {
            BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) host;
            return startManual9(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_27e799615c734ed3ac5eb00d777929e1".equals(defKey) && host instanceof BaoGaoGeneratePeiZhiEntity) {
            BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) host;
            return startManual10(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_fbf668d0c1244dc693e429083dcb7876".equals(defKey) && host instanceof BaoGaoGeneratePeiZhiEntity) {
            BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) host;
            return startManual11(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_e3969442e5c14ba49d0c7f8443422580".equals(defKey) && host instanceof BaoGaoGeneratePeiZhiEntity) {
            BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) host;
            return startManual12(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_b0090d566ece417d87c01b55fe6e747b".equals(defKey) && host instanceof BaoGaoGeneratePeiZhiEntity) {
            BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) host;
            return startManual13(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_ed53a35f78244cc2b4027aa83b4331f1".equals(defKey) && host instanceof BaoGaoGeneratePeiZhiEntity) {
            BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) host;
            return startManual14(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_205c575e6ae04ba1928fdaf1b1b29215".equals(defKey) && host instanceof BaoGaoGeneratePeiZhiEntity) {
            BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) host;
            return startManual15(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_dc872c767362452abc1908fb770d20ea".equals(defKey) && host instanceof BaoGaoGeneratePeiZhiEntity) {
            BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) host;
            return startManual16(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_36f42e74e9394838a10c59764f8c639f".equals(defKey) && host instanceof BaoGaoGeneratePeiZhiEntity) {
            BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) host;
            return startManual17(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_37ed9b0b749140a6934ed475a8ba2aee".equals(defKey) && host instanceof BaoGaoGeneratePeiZhiEntity) {
            BaoGaoGeneratePeiZhiEntity contextEntity = (BaoGaoGeneratePeiZhiEntity) host;
            return startManual18(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_357bc5115e4a42d9b0ed2a294bb422ac".equals(defKey) && host instanceof ZhiNengWenDaBaoGaoEntity) {
            ZhiNengWenDaBaoGaoEntity contextEntity = (ZhiNengWenDaBaoGaoEntity) host;
            return startManual19(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:4HaTt0uMb22kCqmWbX3".equals(defKey) && host instanceof XhagentfwEntity) {
            XhagentfwEntity contextEntity = (XhagentfwEntity) host;
            return startManual20(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:VfsS67OpTZqqqvik1yP".equals(defKey) && host instanceof XhagentfwEntity) {
            XhagentfwEntity contextEntity = (XhagentfwEntity) host;
            return startManual21(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:BCLFNaJE4L7nMojsZXr".equals(defKey) && host instanceof XhagentfwEntity) {
            XhagentfwEntity contextEntity = (XhagentfwEntity) host;
            return startManual22(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:ttwm5mPpqtRbggbO12j".equals(defKey) && host instanceof XhagentfwEntity) {
            XhagentfwEntity contextEntity = (XhagentfwEntity) host;
            return startManual23(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:QXZ1EWiH1Xamwgh1hEA".equals(defKey) && host instanceof XhagentfwEntity) {
            XhagentfwEntity contextEntity = (XhagentfwEntity) host;
            return startManual24(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:nnaBLCjBhB00ixxnWVT".equals(defKey) && host instanceof XhagentfwEntity) {
            XhagentfwEntity contextEntity = (XhagentfwEntity) host;
            return startManual25(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:0i7PLLDz05UpuFXNTNO".equals(defKey) && host instanceof XhagentfwEntity) {
            XhagentfwEntity contextEntity = (XhagentfwEntity) host;
            return startManual26(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:pupDfGYUz1cVAGwR98y".equals(defKey) && host instanceof XhagentfwEntity) {
            XhagentfwEntity contextEntity = (XhagentfwEntity) host;
            return startManual27(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:wFrF49J9jH9mlSxAZAL".equals(defKey) && host instanceof XhagentfwEntity) {
            XhagentfwEntity contextEntity = (XhagentfwEntity) host;
            return startManual28(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual29(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_218a29d6cd004955b234ad6b1bafc7b6".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual30(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_80233ba35326427aa7886a6ec6051604".equals(defKey) && host instanceof FileTypeEntity) {
            FileTypeEntity contextEntity = (FileTypeEntity) host;
            return startManual31(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:VRI8LuKclLkz5wsmKka".equals(defKey) && host instanceof Xhagentfw2Entity) {
            Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) host;
            return startManual32(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:0nBwKG8O24twmOZv4rH".equals(defKey) && host instanceof Xhagentfw2Entity) {
            Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) host;
            return startManual33(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:i1MYyx6mcDo1y6VAQJS".equals(defKey) && host instanceof Xhagentfw2Entity) {
            Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) host;
            return startManual34(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:AzgtjxBmCpnpDITuPMy".equals(defKey) && host instanceof Xhagentfw2Entity) {
            Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) host;
            return startManual35(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Qh4KzNCU3iZgEbZQG6p".equals(defKey) && host instanceof Xhagentfw2Entity) {
            Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) host;
            return startManual36(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:s3LpgyQo3WWIgNGqriq".equals(defKey) && host instanceof Xhagentfw2Entity) {
            Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) host;
            return startManual37(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:gBPVZldR074eRLxD61W".equals(defKey) && host instanceof Xhagentfw2Entity) {
            Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) host;
            return startManual38(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:E71Irx528Ioqu9boTTG".equals(defKey) && host instanceof Xhagentfw2Entity) {
            Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) host;
            return startManual39(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:bWzvL4FCsCHoM1uPSvF".equals(defKey) && host instanceof Xhagentfw2Entity) {
            Xhagentfw2Entity contextEntity = (Xhagentfw2Entity) host;
            return startManual40(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_6785b5ad226f4145b4ad1beda82c1d7a".equals(defKey) && host instanceof QingBaoCaiJiEntity) {
            QingBaoCaiJiEntity contextEntity = (QingBaoCaiJiEntity) host;
            return startManual41(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_3fc5d35f3eae41449ded033f5cf5fd1f".equals(defKey) && host instanceof QingBaoCaiJiEntity) {
            QingBaoCaiJiEntity contextEntity = (QingBaoCaiJiEntity) host;
            return startManual42(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:rxdnGDCWlbpOGBwd3RG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual43(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:R4yssk5cauVoZXGtqkM".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual44(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:IeK32FL7HMYxvSd4PnP".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual45(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Ne04mUfbnKpBEjTlARK".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual46(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:3UULlXsUgqgKXOiinlG".equals(defKey) && host instanceof FileServiceEntity) {
            FileServiceEntity contextEntity = (FileServiceEntity) host;
            return startManual47(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_qEyziWAETSeY6GU8gHL".equals(defKey) && host instanceof DaMoXingWenDaEntity) {
            DaMoXingWenDaEntity contextEntity = (DaMoXingWenDaEntity) host;
            return startManual48(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:PMH0PRDS5GljpsOF6fj".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual49(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Ly7TliEA6etBwHGJs2F".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual50(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:xfOgJxPRy8mUxortBwW".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual51(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:VBueTjXkPFZsI9kyxvN".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual52(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:ewCDQksodRRI02RURSE".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual53(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:KgcFJsXXKA7d9PJ52hq".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual54(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:OVrUDhb8B63U2R7pAHc".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual55(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:7C0bxcDfdgUwxNIYDtT".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual56(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Xd9HNb3GDD6iHzBnyyr".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual57(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:jKcxdyhDaxyJkn3hu9n".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual58(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:Vr9Fc18cQwCWaDaCHfH".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual59(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:T1AeolPYr3x0aly1Bx0".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual60(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:rJaDutEkN44oYKuki55".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual61(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:6hAPQC0t1vsWD9ejqeV".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual62(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:QQS0PWO1q0NBAZDEg6b".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual63(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:bd0iFaB2smnrylwXXeZ".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual64(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:d8vwUXZE4jxdD6hzWoT".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual65(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:UIldc3bQC7D4w3VRGda".equals(defKey) && host instanceof GisDiTuServiceEntity) {
            GisDiTuServiceEntity contextEntity = (GisDiTuServiceEntity) host;
            return startManual66(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:VQqMpq3XBQ6jtkxZR47".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual67(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:QJsYCzHU5eiWKjxYiqr".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual68(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:ubmhhAoQVtHwWA4gM1h".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual69(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:ngFBq8qkGGHEivVx96u".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual70(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:UWZHPC5VngSnMdV3mRz".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual71(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:U5LBQc1EkEarJ9G0Ax1".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual72(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:GLP6T2qCmkI1SGEAIyd".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual73(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:JQk3dCcQqbbCbtFG74s".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual74(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:ZeCj00JtrYEsei04BFW".equals(defKey) && host instanceof AgentfwEntity) {
            AgentfwEntity contextEntity = (AgentfwEntity) host;
            return startManual75(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_6FZMGx5A32BN2xGhLjX".equals(defKey) && host instanceof SessionRecordManagerEntity) {
            SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) host;
            return startManual76(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_9cOJiiuj3MZoi49o2fq".equals(defKey) && host instanceof SessionRecordManagerEntity) {
            SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) host;
            return startManual77(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_KmXC1dmzA6RiIoa59iO".equals(defKey) && host instanceof SessionRecordManagerEntity) {
            SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) host;
            return startManual78(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_O0AQTnda9NdcVpLWBwt".equals(defKey) && host instanceof SessionRecordManagerEntity) {
            SessionRecordManagerEntity contextEntity = (SessionRecordManagerEntity) host;
            return startManual79(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_2ecff70404cc4a3fa171a5bcb43ec2c1".equals(defKey) && host instanceof QingBaoTotalLanEntity) {
            QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) host;
            return startManual80(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_c823730aff9344cfa1b3d30a6d6a50e3".equals(defKey) && host instanceof QingBaoTotalLanEntity) {
            QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) host;
            return startManual81(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_e5ee2dcab4cd4f95a6f06c0a87a2160a".equals(defKey) && host instanceof QingBaoTotalLanEntity) {
            QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) host;
            return startManual82(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_14d5383dca544327bd3c181b42964e82".equals(defKey) && host instanceof QingBaoTotalLanEntity) {
            QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) host;
            return startManual83(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_dbe6ae6eb8cd49b8a03feb1257641db5".equals(defKey) && host instanceof QingBaoTotalLanEntity) {
            QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) host;
            return startManual84(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_adacf0266e9b4d01a50bc98cff36ff20".equals(defKey) && host instanceof QingBaoTotalLanEntity) {
            QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) host;
            return startManual85(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_7588ba69fe1846638b96cbf117a9667b".equals(defKey) && host instanceof QingBaoTotalLanEntity) {
            QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) host;
            return startManual86(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_59c9179889c0453ca82c2717e771ed74".equals(defKey) && host instanceof QingBaoTotalLanEntity) {
            QingBaoTotalLanEntity contextEntity = (QingBaoTotalLanEntity) host;
            return startManual87(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_75545d7b554e4cca9ec5493c513f9d67".equals(defKey) && host instanceof ZhuanTiPeiZhiEntity) {
            ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) host;
            return startManual88(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_81b8a922066c41d7a033eab0db8ac521".equals(defKey) && host instanceof ZhuanTiPeiZhiEntity) {
            ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) host;
            return startManual89(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_a2b201160186449b8af73dfac81e2f04".equals(defKey) && host instanceof ZhuanTiPeiZhiEntity) {
            ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) host;
            return startManual90(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_dae6aa89c0ce445380ff8dba9cf5cc4a".equals(defKey) && host instanceof ZhuanTiPeiZhiEntity) {
            ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) host;
            return startManual91(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_08349d60b09a41adb4b1f07b264f7fe4".equals(defKey) && host instanceof ZhuanTiPeiZhiEntity) {
            ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) host;
            return startManual92(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_327a10734c424683bf9a81249881e3f0".equals(defKey) && host instanceof ZhuanTiPeiZhiEntity) {
            ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) host;
            return startManual93(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_d4abe54560d844519f08b050873baf69".equals(defKey) && host instanceof ZhuanTiPeiZhiEntity) {
            ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) host;
            return startManual94(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_e86f9688b36e4a54b748ccc4588e1e1f".equals(defKey) && host instanceof ZhuanTiPeiZhiEntity) {
            ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) host;
            return startManual95(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_1b7a7bad0c024749899a7ef087d56fad".equals(defKey) && host instanceof ZhuanTiPeiZhiEntity) {
            ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) host;
            return startManual96(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_324e112ec6064dda88ad4a51a7727fc9".equals(defKey) && host instanceof ZhuanTiPeiZhiEntity) {
            ZhuanTiPeiZhiEntity contextEntity = (ZhuanTiPeiZhiEntity) host;
            return startManual97(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("ent:gzjhBwbg80OOwIjFPWt".equals(defKey) && host instanceof WaiWangDaMoXingServiceEntity) {
            WaiWangDaMoXingServiceEntity contextEntity = (WaiWangDaMoXingServiceEntity) host;
            return startManual98(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_e86f9688b36e4a54b748ccc4588e1e1f".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("27bf77b7bed54df2a09c3bcdc2b6f85b"));
            return hostEntity == null ? null : startManual99(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_d4abe54560d844519f08b050873baf69".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("27bf77b7bed54df2a09c3bcdc2b6f85b"));
            return hostEntity == null ? null : startManual100(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_327a10734c424683bf9a81249881e3f0".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("27bf77b7bed54df2a09c3bcdc2b6f85b"));
            return hostEntity == null ? null : startManual101(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_a2b201160186449b8af73dfac81e2f04".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("27bf77b7bed54df2a09c3bcdc2b6f85b"));
            return hostEntity == null ? null : startManual102(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_1b7a7bad0c024749899a7ef087d56fad".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("27bf77b7bed54df2a09c3bcdc2b6f85b"));
            return hostEntity == null ? null : startManual103(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_357bc5115e4a42d9b0ed2a294bb422ac".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("2a61a2fe750041cd80b24b6e13c6aea0"));
            return hostEntity == null ? null : startManual104(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_81b8a922066c41d7a033eab0db8ac521".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("27bf77b7bed54df2a09c3bcdc2b6f85b"));
            return hostEntity == null ? null : startManual105(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_75545d7b554e4cca9ec5493c513f9d67".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("27bf77b7bed54df2a09c3bcdc2b6f85b"));
            return hostEntity == null ? null : startManual106(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_dae6aa89c0ce445380ff8dba9cf5cc4a".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("27bf77b7bed54df2a09c3bcdc2b6f85b"));
            return hostEntity == null ? null : startManual107(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_324e112ec6064dda88ad4a51a7727fc9".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("27bf77b7bed54df2a09c3bcdc2b6f85b"));
            return hostEntity == null ? null : startManual108(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_1c6c2191dd4246c38bceec76674b1084".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            return startManual109(ctx, contextEntity, contextEntity, argOverrides);
        }
        if ("dv:designView_37ed9b0b749140a6934ed475a8ba2aee".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("88ca224fca8f460c9dda43f6298529db"));
            return hostEntity == null ? null : startManual110(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_e54facab06da4482a235fa724b332e0a".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("88ca224fca8f460c9dda43f6298529db"));
            return hostEntity == null ? null : startManual111(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_7588ba69fe1846638b96cbf117a9667b".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("e29fbf71923e443d841dbd1e3e7e9e7b"));
            return hostEntity == null ? null : startManual112(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_218c7e12da014df1b74b888c3b57fff5".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("88ca224fca8f460c9dda43f6298529db"));
            return hostEntity == null ? null : startManual113(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_59c9179889c0453ca82c2717e771ed74".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("e29fbf71923e443d841dbd1e3e7e9e7b"));
            return hostEntity == null ? null : startManual114(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_36f42e74e9394838a10c59764f8c639f".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("88ca224fca8f460c9dda43f6298529db"));
            return hostEntity == null ? null : startManual115(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_fbf668d0c1244dc693e429083dcb7876".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("88ca224fca8f460c9dda43f6298529db"));
            return hostEntity == null ? null : startManual116(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_dbe6ae6eb8cd49b8a03feb1257641db5".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("e29fbf71923e443d841dbd1e3e7e9e7b"));
            return hostEntity == null ? null : startManual117(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_27e799615c734ed3ac5eb00d777929e1".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("88ca224fca8f460c9dda43f6298529db"));
            return hostEntity == null ? null : startManual118(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_e3969442e5c14ba49d0c7f8443422580".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("88ca224fca8f460c9dda43f6298529db"));
            return hostEntity == null ? null : startManual119(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_adacf0266e9b4d01a50bc98cff36ff20".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("e29fbf71923e443d841dbd1e3e7e9e7b"));
            return hostEntity == null ? null : startManual120(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_612452a078974aca8bccdd0217cf200f".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("88ca224fca8f460c9dda43f6298529db"));
            return hostEntity == null ? null : startManual121(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_14d5383dca544327bd3c181b42964e82".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("e29fbf71923e443d841dbd1e3e7e9e7b"));
            return hostEntity == null ? null : startManual122(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_b0090d566ece417d87c01b55fe6e747b".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("88ca224fca8f460c9dda43f6298529db"));
            return hostEntity == null ? null : startManual123(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_c823730aff9344cfa1b3d30a6d6a50e3".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("e29fbf71923e443d841dbd1e3e7e9e7b"));
            return hostEntity == null ? null : startManual124(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_dc872c767362452abc1908fb770d20ea".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("88ca224fca8f460c9dda43f6298529db"));
            return hostEntity == null ? null : startManual125(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_ed53a35f78244cc2b4027aa83b4331f1".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("88ca224fca8f460c9dda43f6298529db"));
            return hostEntity == null ? null : startManual126(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_2ecff70404cc4a3fa171a5bcb43ec2c1".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("e29fbf71923e443d841dbd1e3e7e9e7b"));
            return hostEntity == null ? null : startManual127(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_205c575e6ae04ba1928fdaf1b1b29215".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("88ca224fca8f460c9dda43f6298529db"));
            return hostEntity == null ? null : startManual128(ctx, contextEntity, hostEntity, argOverrides);
        }
        if ("dv:designView_e5ee2dcab4cd4f95a6f06c0a87a2160a".equals(defKey) && host instanceof DefaultSceneEntity) {
            DefaultSceneEntity contextEntity = (DefaultSceneEntity) host;
            BaseSimEntity hostEntity = GromaTriggerTable.resolveHost(ctx, contextEntity, List.of("e29fbf71923e443d841dbd1e3e7e9e7b"));
            return hostEntity == null ? null : startManual129(ctx, contextEntity, hostEntity, argOverrides);
        }
        return null;
    }
}
