package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.AgentfwEntity;
import com.groma.models.infohubv1ffda3779.model.entity.Agentlb2Entity;
import com.groma.models.infohubv1ffda3779.model.entity.Agentlb3Entity;
import com.groma.models.infohubv1ffda3779.model.entity.AgentlbEntity;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoGeneratePeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoMoBanPeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.DaMoXingWenDaEntity;
import com.groma.models.infohubv1ffda3779.model.entity.DiTuZhanShiObjectEntity;
import com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity;
import com.groma.models.infohubv1ffda3779.model.entity.FileInfoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.FileServiceEntity;
import com.groma.models.infohubv1ffda3779.model.entity.FileTypeEntity;
import com.groma.models.infohubv1ffda3779.model.entity.GisDiTuServiceEntity;
import com.groma.models.infohubv1ffda3779.model.entity.QingBaoTotalLanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ResultInfoQingDanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.SessionRecordEntity;
import com.groma.models.infohubv1ffda3779.model.entity.SessionRecordManagerEntity;
import com.groma.models.infohubv1ffda3779.model.entity.Sessionlb2Entity;
import com.groma.models.infohubv1ffda3779.model.entity.Sessionlb3Entity;
import com.groma.models.infohubv1ffda3779.model.entity.SessionlbEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity;
import com.groma.models.infohubv1ffda3779.model.entity.WaiWangDaMoXingServiceEntity;
import com.groma.models.infohubv1ffda3779.model.entity.WenTiListEntity;
import com.groma.models.infohubv1ffda3779.model.entity.Xhagentfw2Entity;
import com.groma.models.infohubv1ffda3779.model.entity.XhagentfwEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhiNengWenDaBaoGaoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiPeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.api.BaoGaoMoBanPeiZhiReadOnly;
import com.groma.models.infohubv1ffda3779.model.entity.api.DiTuZhanShiObjectReadOnly;
import com.groma.models.infohubv1ffda3779.model.entity.api.DingShiBaoGaoTaskReadOnly;
import com.groma.models.infohubv1ffda3779.model.entity.api.ShiJianTuiSongGuiZeReadOnly;
import java.lang.Object;
import java.lang.String;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 过程目录：按过程定义键新建过程任务；形参以中文原名传值（外部干预、MCP 无会话执行、存档续跑共用）
 */
public final class ProcessCatalog {
    public static final List<GromaModuleRuntime.ProcessDescriptor> PROCESSES = buildProcesses();

    public static final List<GromaModuleRuntime.TypeDescriptor> TYPES = buildTypes();

    private ProcessCatalog() {
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard0() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3", "ae6ce890734549a29aa10b5b358bab99", "判断文件是否存在", "FileType", "文件类型", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_08349d60b09a41adb4b1f07b264f7fe4", "334d91c1ede04edab2bbaba876c1764d", "删除专题", "ZhuanTiPeiZhi", "专题配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_14d5383dca544327bd3c181b42964e82", "26edf8c5ed88493aa06124d7cc609daa", "查询当天的报告列表", "QingBaoTotalLan", "情报总览", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_1b7a7bad0c024749899a7ef087d56fad", "ae8fd14bdefe4073a5fa609271a215dc", "删除专题模板配置数据", "ZhuanTiPeiZhi", "专题配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_1c6c2191dd4246c38bceec76674b1084", "0473e4bc29574d39afb1cd909404d2ad", "查询每日报告详情", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_205c575e6ae04ba1928fdaf1b1b29215", "7cdfbd174b2b48d5830e0522ac5ee554", "删除定期报告任务", "BaoGaoGeneratePeiZhi", "报告生成配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_218a29d6cd004955b234ad6b1bafc7b6", "4da6a71b5a2943d887fd9249ef48d05c", "判断是否为空文件", "FileType", "文件类型", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_218c7e12da014df1b74b888c3b57fff5", "02856f88dd2e423a8abddab0da623027", "定期报告任务", "BaoGaoGeneratePeiZhi", "报告生成配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_27e799615c734ed3ac5eb00d777929e1", "653504ddded84becba7b54191b775f06", "定期报告任务详情", "BaoGaoGeneratePeiZhi", "报告生成配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_2ecff70404cc4a3fa171a5bcb43ec2c1", "71690944184346d6956d030a247fdcaa", "报告中心列表", "QingBaoTotalLan", "情报总览", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_324e112ec6064dda88ad4a51a7727fc9", "10244e848d024a4c890231ec16497fb1", "加载专题列表", "ZhuanTiPeiZhi", "专题配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_327a10734c424683bf9a81249881e3f0", "4086ccc066e347348b2399843991f29f", "修改专题模板配置数据", "ZhuanTiPeiZhi", "专题配置", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_32fa616e2ea64d0a9340712b36715e6d", "b38b06c3f98147ee83de0ac1cbb27662", "查询事件推送规则", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_357bc5115e4a42d9b0ed2a294bb422ac", "53c80ba586574cf3a7e3f0a34a7d0d66", "问答过程", "ZhiNengWenDaBaoGao", "智能问答报告", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_36456c26d565409aa5ba942c8643c95c", "624047be96ef465990b67a25b2a70fbe", "查询定期报告任务", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_36f42e74e9394838a10c59764f8c639f", "518193d3440f4e7dad2d79ea20e4ac8f", "启用或者停用定期报告任务", "BaoGaoGeneratePeiZhi", "报告生成配置", "瞬时算子", false, ""));
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard1() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("dv:designView_37ed9b0b749140a6934ed475a8ba2aee", "04ee905fb760445db7b2f79b7b28f9bf", "启用或者停用事件推送规则", "BaoGaoGeneratePeiZhi", "报告生成配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_3fc5d35f3eae41449ded033f5cf5fd1f", "d95a29a5efc84ad2a09f4a8834b44c93", "事件规则", "", "独立过程", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_59c9179889c0453ca82c2717e771ed74", "6b8d943526874a52921b7fefb174d44f", "监控专题", "QingBaoTotalLan", "情报总览", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_612452a078974aca8bccdd0217cf200f", "abfbede2ac0c45aca690233d7b2ecd30", "事件推送规则详情", "BaoGaoGeneratePeiZhi", "报告生成配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_659efee68fd74a0a86fa968e044a59aa", "bf6717304c85425eb4e697d24ab6d95a", "文件初始化", "FileType", "文件类型", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_6785b5ad226f4145b4ad1beda82c1d7a", "89239b5ad30343b6b852aaf17b670f03", "定时报告任务采集", "", "独立过程", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_6FZMGx5A32BN2xGhLjX", "E0iQk2TWTy2rAOl87jm", "进入会话生成状态", "SessionRecordManager", "会话记录管理", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_75545d7b554e4cca9ec5493c513f9d67", "472936f4182b4a5cbde7380b7db292b9", "AI修改报告模板配置", "ZhuanTiPeiZhi", "专题配置", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_7588ba69fe1846638b96cbf117a9667b", "1864bd2fa23442809272b56b559861ca", "新增情报数量", "QingBaoTotalLan", "情报总览", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_80233ba35326427aa7886a6ec6051604", "615b216a7eba490a90e986eeae52eea9", "读取文本内容", "FileType", "文件类型", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_81b8a922066c41d7a033eab0db8ac521", "6bccbff9da274f5d8b32907131f5025c", "加载专题详情", "ZhuanTiPeiZhi", "专题配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_9cOJiiuj3MZoi49o2fq", "fhyeoioag1qS8IMEE63", "创建会话记录", "SessionRecordManager", "会话记录管理", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_KmXC1dmzA6RiIoa59iO", "jQCbnNXVmn6qpYiexFQ", "更新会话过程内容", "SessionRecordManager", "会话记录管理", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_O0AQTnda9NdcVpLWBwt", "392FI5a2LDiwE2ER32N", "完成会话记录", "SessionRecordManager", "会话记录管理", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_a2b201160186449b8af73dfac81e2f04", "c2378cdb6ddb4dff8c709ac244fb65ad", "新增专题", "ZhuanTiPeiZhi", "专题配置", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_ab6b01e289984e0588b4c2def5ff2c97", "723bcc00a52e46558f9b90232eb3fcab", "生成每日报告", "", "独立过程", "耗时过程", true, ""));
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard2() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("dv:designView_adacf0266e9b4d01a50bc98cff36ff20", "f02ad323c9cd469fa1528b2e274f0b85", "推送事件", "QingBaoTotalLan", "情报总览", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_b0090d566ece417d87c01b55fe6e747b", "802ea047e5934d8b847bd8ef039e8cd0", "修改定期报告任务", "BaoGaoGeneratePeiZhi", "报告生成配置", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_c823730aff9344cfa1b3d30a6d6a50e3", "3bc67df407074076a9549a6736348dcd", "查询当天的热点事件", "QingBaoTotalLan", "情报总览", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_d4abe54560d844519f08b050873baf69", "765f060525c54229a3c06216171b8d00", "新增专题模板配置", "ZhuanTiPeiZhi", "专题配置", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_dae6aa89c0ce445380ff8dba9cf5cc4a", "a988fb67ff474368b4fa613eee1b3e12", "修改专题", "ZhuanTiPeiZhi", "专题配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_dbe6ae6eb8cd49b8a03feb1257641db5", "908acb92bf5c4bc48429ef2705543934", "已生成报告", "QingBaoTotalLan", "情报总览", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_dc872c767362452abc1908fb770d20ea", "bb4e575078b54dddb13e5a846cc767b2", "删除定事件推送规则", "BaoGaoGeneratePeiZhi", "报告生成配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_e3969442e5c14ba49d0c7f8443422580", "f9a9aca81cef486b86bd8e8fb9e80302", "创建事件推送规则", "BaoGaoGeneratePeiZhi", "报告生成配置", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_e54facab06da4482a235fa724b332e0a", "64639c69544c4f2389c6ce0457854f3a", "事件推送规则", "BaoGaoGeneratePeiZhi", "报告生成配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_e5ee2dcab4cd4f95a6f06c0a87a2160a", "daa3fae02ad742d5a06e09e984d15425", "热点与舆情列表", "QingBaoTotalLan", "情报总览", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_e86f9688b36e4a54b748ccc4588e1e1f", "3e8536126f864f8e8c6974e1b361a8de", "查询专题模板配置数据", "ZhuanTiPeiZhi", "专题配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_ed53a35f78244cc2b4027aa83b4331f1", "9af866d0a8e642d2ad6647e22b12f600", "修改事件推送规则", "BaoGaoGeneratePeiZhi", "报告生成配置", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_fbf668d0c1244dc693e429083dcb7876", "e5e0d0ad2be44b2c898e8fdd06bd4c54", "创建定期报告任务", "BaoGaoGeneratePeiZhi", "报告生成配置", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_qEyziWAETSeY6GU8gHL", "Xl1Y1baM4dWqqn2Co5y", "执行回答", "DaMoXingWenDa", "大模型问答", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:0i7PLLDz05UpuFXNTNO", "0i7PLLDz05UpuFXNTNO", "获取会话详情", "Xhagentfw", "讯汇agent服务", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:0nBwKG8O24twmOZv4rH", "0nBwKG8O24twmOZv4rH", "中止当前消息", "Xhagentfw2", "讯汇agent服务", "瞬时算子", false, ""));
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard3() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("ent:1gCAvcELpm2qTJKro2E", "1gCAvcELpm2qTJKro2E", "创建一个会话记录", "SessionRecordManager", "会话记录管理", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:3UULlXsUgqgKXOiinlG", "3UULlXsUgqgKXOiinlG", "读取文本内容", "FileService", "文件服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:4HaTt0uMb22kCqmWbX3", "4HaTt0uMb22kCqmWbX3", "响应权限请求", "Xhagentfw", "讯汇agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:6hAPQC0t1vsWD9ejqeV", "6hAPQC0t1vsWD9ejqeV", "更新要素面板", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:7C0bxcDfdgUwxNIYDtT", "7C0bxcDfdgUwxNIYDtT", "初始化地图场景", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:AzgtjxBmCpnpDITuPMy", "AzgtjxBmCpnpDITuPMy", "健康检查", "Xhagentfw2", "讯汇agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:BCLFNaJE4L7nMojsZXr", "BCLFNaJE4L7nMojsZXr", "列出活跃会话", "Xhagentfw", "讯汇agent服务", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:E71Irx528Ioqu9boTTG", "E71Irx528Ioqu9boTTG", "列出可用agent", "Xhagentfw2", "讯汇agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:GLP6T2qCmkI1SGEAIyd", "GLP6T2qCmkI1SGEAIyd", "结束会话", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:IeK32FL7HMYxvSd4PnP", "IeK32FL7HMYxvSd4PnP", "判断文件是否为空", "FileService", "文件服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:JQk3dCcQqbbCbtFG74s", "JQk3dCcQqbbCbtFG74s", "列出活跃会话", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:KgcFJsXXKA7d9PJ52hq", "KgcFJsXXKA7d9PJ52hq", "更新地图对象位置JSON", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:Ly7TliEA6etBwHGJs2F", "Ly7TliEA6etBwHGJs2F", "停止要素移动", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:N5MwwKhPIhTUllHbjRE", "N5MwwKhPIhTUllHbjRE", "生成会话数据", "SessionRecordManager", "会话记录管理", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:Ne04mUfbnKpBEjTlARK", "Ne04mUfbnKpBEjTlARK", "文件初始化", "FileService", "文件服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:OVrUDhb8B63U2R7pAHc", "OVrUDhb8B63U2R7pAHc", "设置要素闪烁效果", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""));
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard4() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("ent:PMH0PRDS5GljpsOF6fj", "PMH0PRDS5GljpsOF6fj", "清空场景", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:QJsYCzHU5eiWKjxYiqr", "QJsYCzHU5eiWKjxYiqr", "列出可用agent", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:QQS0PWO1q0NBAZDEg6b", "QQS0PWO1q0NBAZDEg6b", "地图动画控制", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:QXZ1EWiH1Xamwgh1hEA", "QXZ1EWiH1Xamwgh1hEA", "创建会话", "Xhagentfw", "讯汇agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:Qh4KzNCU3iZgEbZQG6p", "Qh4KzNCU3iZgEbZQG6p", "创建会话", "Xhagentfw2", "讯汇agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:R4yssk5cauVoZXGtqkM", "R4yssk5cauVoZXGtqkM", "逐行读取文件内容", "FileService", "文件服务", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:T1AeolPYr3x0aly1Bx0", "T1AeolPYr3x0aly1Bx0", "控制图层树", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:U5LBQc1EkEarJ9G0Ax1", "U5LBQc1EkEarJ9G0Ax1", "创建会话", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:UIldc3bQC7D4w3VRGda", "UIldc3bQC7D4w3VRGda", "移除图层和对象", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:UWZHPC5VngSnMdV3mRz", "UWZHPC5VngSnMdV3mRz", "获取会话详情", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:VBueTjXkPFZsI9kyxvN", "VBueTjXkPFZsI9kyxvN", "地图上移除对象", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:VQqMpq3XBQ6jtkxZR47", "VQqMpq3XBQ6jtkxZR47", "响应权限请求", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:VRI8LuKclLkz5wsmKka", "VRI8LuKclLkz5wsmKka", "响应权限请求", "Xhagentfw2", "讯汇agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:VfsS67OpTZqqqvik1yP", "VfsS67OpTZqqqvik1yP", "中止当前消息", "Xhagentfw", "讯汇agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:Vr9Fc18cQwCWaDaCHfH", "Vr9Fc18cQwCWaDaCHfH", "更新要素样式", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:Xd9HNb3GDD6iHzBnyyr", "Xd9HNb3GDD6iHzBnyyr", "初始化时间轴", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""));
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard5() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("ent:ZeCj00JtrYEsei04BFW", "ZeCj00JtrYEsei04BFW", "发送消息", "Agentfw", "agent服务", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:bWzvL4FCsCHoM1uPSvF", "bWzvL4FCsCHoM1uPSvF", "发送消息", "Xhagentfw2", "讯汇agent服务", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:bd0iFaB2smnrylwXXeZ", "bd0iFaB2smnrylwXXeZ", "单个对象上图", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:c0a7cc15e6a24260bb279d544e828854", "c0a7cc15e6a24260bb279d544e828854", "解析结果获取数量", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:d8vwUXZE4jxdD6hzWoT", "d8vwUXZE4jxdD6hzWoT", "多对象上图", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:ewCDQksodRRI02RURSE", "ewCDQksodRRI02RURSE", "添加单个要素到地图上", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:gBPVZldR074eRLxD61W", "gBPVZldR074eRLxD61W", "获取会话详情", "Xhagentfw2", "讯汇agent服务", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:gzjhBwbg80OOwIjFPWt", "gzjhBwbg80OOwIjFPWt", "大模型问答", "WaiWangDaMoXingService", "外网大模型服务", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:i1MYyx6mcDo1y6VAQJS", "i1MYyx6mcDo1y6VAQJS", "列出活跃会话", "Xhagentfw2", "讯汇agent服务", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:jKcxdyhDaxyJkn3hu9n", "jKcxdyhDaxyJkn3hu9n", "地图呈现", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:ngFBq8qkGGHEivVx96u", "ngFBq8qkGGHEivVx96u", "中止当前消息", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:nnaBLCjBhB00ixxnWVT", "nnaBLCjBhB00ixxnWVT", "结束会话", "Xhagentfw", "讯汇agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:pupDfGYUz1cVAGwR98y", "pupDfGYUz1cVAGwR98y", "列出可用agent", "Xhagentfw", "讯汇agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:rJaDutEkN44oYKuki55", "rJaDutEkN44oYKuki55", "更新要素弹出面板Html", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:rxdnGDCWlbpOGBwd3RG", "rxdnGDCWlbpOGBwd3RG", "判断文件是否存在", "FileService", "文件服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:s3LpgyQo3WWIgNGqriq", "s3LpgyQo3WWIgNGqriq", "结束会话", "Xhagentfw2", "讯汇agent服务", "瞬时算子", false, ""));
    }

    /**
     * 过程描述符分片（4 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard6() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("ent:ttwm5mPpqtRbggbO12j", "ttwm5mPpqtRbggbO12j", "健康检查", "Xhagentfw", "讯汇agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:ubmhhAoQVtHwWA4gM1h", "ubmhhAoQVtHwWA4gM1h", "健康检查", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:wFrF49J9jH9mlSxAZAL", "wFrF49J9jH9mlSxAZAL", "发送消息", "Xhagentfw", "讯汇agent服务", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:xfOgJxPRy8mUxortBwW", "xfOgJxPRy8mUxortBwW", "设置要素爆炸效果", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""));
    }

    /**
     * 类型描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> typeDescriptorShard0() {
        return List.of(new GromaModuleRuntime.TypeDescriptor("WenTiList", "问题列表", "0qUCMFSWKvZjP97JFfb", List.of(new GromaMemberMeta("wG4XbonRfc4kgShWOAa", "问题内容", "wenTiContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("boo3YQZ12bD3RKvGyhZ", "用户角色", "yongHuJiaoSe", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("BaoGaoGeneratePeiZhi", "报告生成配置", "13ac3749fb8744b795dcc99aacea4324", List.of()), new GromaModuleRuntime.TypeDescriptor("ZhiNengWenDaBaoGao", "智能问答报告", "1b6a645eed0c4885a3ba7b5e549450eb", List.of()), new GromaModuleRuntime.TypeDescriptor("GeoRoute", "地理路线", "3e8a3fd5eea84ed5a3a97e97cfbf8b21", List.of(new GromaMemberMeta("d8c2a35176844ee2b88e141d1630fdc2", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.GeoPointEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("Xhagentfw", "讯汇agent服务", "3iZ9HUcOFbS2MC9LO0b", List.of()), new GromaModuleRuntime.TypeDescriptor("GuanKeyCi", "关键词", "4NtwF29PkKSTuNq9UtP", List.of(new GromaMemberMeta("Y8BSVvQgHRJJ6jWfVA3", "关键词ID", "guanKeyCiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("ztU1ccbiNgVSjZ23Z4S", "关键词内容", "guanKeyCiContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("uOInWoMSWR6wX49tagH", "所属报告", "suoShuBaoGao", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("AreaYangShi", "区域样式", "4WJEjNAt95ny43H5Awm", List.of(new GromaMemberMeta("0lo8Sk0xWvsdPOkb1DG", "是否填充", "tianChong", "BASE", "boolean", ""), new GromaMemberMeta("Ioa6NTq67GuBwvcbQnh", "填充颜色", "tianChongYanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("HYZhhGdNnjsRZKGWakA", "填充透明度", "tianChongTouMingDu", "BASE", "double", ""), new GromaMemberMeta("7vh9NkOofPkvy5Vzfx1", "材质类型", "caiZhiType", "BASE", "java.lang.String", ""), new GromaMemberMeta("aRHAYgQ7QyHI4n5NVWJ", "是否显示边框", "xianShiBianKuang", "BASE", "boolean", ""), new GromaMemberMeta("mhWn5MnYGzTixznJJFC", "边框颜色", "bianKuangYanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("r8hz4iGTF8g5NAKoSMY", "边框宽度", "bianKuangWidth", "BASE", "double", ""), new GromaMemberMeta("LiyYaN9tdOTBYReawsp", "边框透明度", "bianKuangTouMingDu", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("AreaDian", "区域点", "4ajtHVEE0Fmo8J0H3sp", List.of(new GromaMemberMeta("BJaGl6JXifaNz8n6wPO", "区域名称", "areaName", "BASE", "java.lang.String", ""), new GromaMemberMeta("0QJoX4Ll2aQM2ggHRkC", "区域点名称", "areaDianName", "BASE", "java.lang.String", ""), new GromaMemberMeta("vm9gVZIMwzKWPhBx2oH", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("loF99iUeyFJi3A28nku", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("XJLpvC6kJWQs1rYvJch", "高度", "height", "BASE", "java.lang.String", ""), new GromaMemberMeta("j4EEZaYEldP31J6qO8o", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("fRSwIofF5pJruIAUv2K", "所属航线标识", "suoShuHangXianIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("ADciYsiFTrZBYBOz0vE", "所属单元标识", "suoShuDanYuanIdentifier", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("FileType", "文件类型", "53fc8e5ecfa54f1ba763324fcc8ff234", List.of(new GromaMemberMeta("abc7c313392342d8bb2f1a44ef593248", "路径", "path", "BASE", "java.lang.String", ""), new GromaMemberMeta("f4b4b5db6ed34dab888b16dd765d6e1d", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("cac814e0b36746918e3fc1417d61a2b9", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("bda2971e273d43348520736daa19043f", "大小", "size", "BASE", "double", ""), new GromaMemberMeta("8bf20fa960b54e8c9fd6447f3b56a3aa", "创建时间", "createTime", "BASE", "long", ""), new GromaMemberMeta("a866e42f8fda44218b66fd816ea74285", "修改时间", "modifyTime", "BASE", "long", ""), new GromaMemberMeta("60d738e97a4e475ca0fac8ded93eb673", "哈希值", "hashValue", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("GeoRegion", "地理区域", "6a9f3429d638424c85ed1b7eb01d81b8", List.of(new GromaMemberMeta("9a2ff5616c184ce68b0c3c5eb5480da5", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.GeoPointEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("Xhagentfw2", "讯汇agent服务", "7G6sMkdk8jZ2UAJzj2B", List.of()), new GromaModuleRuntime.TypeDescriptor("DiTuZhanShiObject", "地图展示对象", "8ESQFyP8tH40MToOBkp", List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.infohubv1ffda3779.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("ResultInfoQingDan", "结果信息清单", "8VTsJAguVa7sOMiOf9S", List.of(new GromaMemberMeta("BPPan2He8WpikClQUkk", "结果信息", "resultInfo", "REF", "com.groma.models.infohubv1ffda3779.model.entity.ResultInfoEntity", ""), new GromaMemberMeta("XpfKDvaXw7Kk6FRixXx", "结束原因", "endOriginalYin", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("HangXianDian", "航线点", "8cnxRJYoAqrnZuCsBZ2", List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.infohubv1ffda3779.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("GWpyFGdhF1JhYxocGQp", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("cQ90F2dmWp2ZP6efLd9", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("7VWxkQW6oHsOc9kAxWd", "高度", "height", "BASE", "java.lang.String", ""), new GromaMemberMeta("ng1w2Gtk3slsIO9Sdf5", "所属单元标识", "suoShuDanYuanIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("Oyvi198FTspu3ZuWoeT", "所属航线标识", "suoShuHangXianIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("zeIDlz5NfCJkSIi6A9f", "序号", "index", "BASE", "java.lang.String", ""), new GromaMemberMeta("mtz6TPkgFGb0frRQbLA", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("BWkQN4MQ4HaLDvGAj4J", "阵营标识", "zhenYingIdentifier", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("BaoGaoMoBanPeiZhi", "报告模板配置", "9MO6udNBuPvlEsczhR9", List.of(new GromaMemberMeta("5C9EuxL7WHowmxiuR24", "节点ID", "jieDianId", "BASE", "java.lang.String", ""), new GromaMemberMeta("gsS6ZPqjFNboRv36CxX", "父节点ID", "fuJieDianId", "BASE", "java.lang.String", ""), new GromaMemberMeta("oljIqxRjSF8wBX9RfVv", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("XylYoCMfMdoIrdzbUEd", "所属专题ID", "suoShuZhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("LATXbJMgfVHPHK5BIn9", "顺序", "shunXu", "BASE", "long", ""), new GromaMemberMeta("8Ncptq5MAGzwJbe0l6e", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("w270CS3KJbPp4Wj4IoO", "列定义", "lieDingYi", "BASE", "java.lang.String", ""), new GromaMemberMeta("NbZrsfqGPzdj3UNIpTp", "生成要求", "generateYaoQiu", "BASE", "java.lang.String", ""), new GromaMemberMeta("NZmwNTRdxFHj4QnpUUj", "层级", "cengJi", "BASE", "java.lang.String", ""), new GromaMemberMeta("jd7XvHMPFWyw07OO815", "编码", "bianMa", "BASE", "java.lang.String", ""), new GromaMemberMeta("lZEPzfhtAhUVeF2CJ1v", "说明", "shuoMing", "BASE", "java.lang.String", ""), new GromaMemberMeta("vpVVVgsLqaFEw2fvh6D", "生成方式", "generateFangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("a2XKpfd143mgIEac8O2", "数据来源", "shuJuLaiYuan", "BASE", "java.lang.String", ""), new GromaMemberMeta("k8DhV54gtwwIOcx5B9a", "所属专题", "suoShuZhuanTi", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("QingBaoCaiJi", "情报采集", "9fb80133e8be4767ac508c358dd312d3", List.of()));
    }

    /**
     * 类型描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> typeDescriptorShard1() {
        return List.of(new GromaModuleRuntime.TypeDescriptor("TargetDian", "目标点", "AlLxo3iAVVKLlmyj5Uu", List.of(new GromaMemberMeta("2PADqXsYajzYeQSMPet", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("Zyrwdb0mjFTs5mSjV9m", "阵营", "zhenYing", "BASE", "java.lang.String", ""), new GromaMemberMeta("euoaxIcc4gGL5Itbknr", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("NiaWXdS0Dv2mNbHgxgz", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("LtkY7mnMZU4jBmFJItc", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("GSSVcSbQQbAF3lICSm2", "高度", "height", "BASE", "java.lang.String", ""), new GromaMemberMeta("UfoKYwBdiABMmgxliel", "速度", "speed", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("ZhengJu", "证据", "BDKh2zZ2wwOZnv67n3E", List.of(new GromaMemberMeta("d0ExK4jyRRgR1k6cUGz", "所属报告", "suoShuBaoGao", "BASE", "java.lang.String", ""), new GromaMemberMeta("WwHzStSaGlOuWHiPeMd", "采集时间", "caiJiTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("9VAcIL4aVud3uu0nHAE", "发布时间", "faBuTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("axtMgAvlLMpDdkXeFIm", "证据描述", "zhengJuMiaoShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("GJ8F8sXjXyOtYV9t22o", "引用数据源", "yinYongShuJuYuan", "BASE", "java.lang.String", ""), new GromaMemberMeta("Qk3ReFMej2qi3oxbriP", "原文链接", "originalWenLianJie", "BASE", "java.lang.String", ""), new GromaMemberMeta("25nCsiwyLgn3GkBfFzO", "原文快照", "originalWenKuaiZhao", "BASE", "java.lang.String", ""), new GromaMemberMeta("FwulVurSuA3iwXbJ9vd", "证据ID", "zhengJuId", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("Sessionlb", "session列表", "F7mLYP9MpNPAcxVbaLi", List.of(new GromaMemberMeta("CBrnfJi80mb1Cfu6oVD", "agent名称", "agentName", "BASE", "java.lang.String", ""), new GromaMemberMeta("rcmxaDQ3HG6vLgSYYbB", "创建时间", "createTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("sEM5mdJDnszieTrTfHo", "会话状态", "huiHuaState", "BASE", "java.lang.String", ""), new GromaMemberMeta("O6PAcAyTW8uvfDQPZ7J", "会话id", "huiHuaId", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("Sessionlb2", "session列表", "GCq13O0rBzDALSPqjyd", List.of(new GromaMemberMeta("PSyJJqEDdov3rlrsUs7", "agent名称", "agentName", "BASE", "java.lang.String", ""), new GromaMemberMeta("6XA8TwDC2GSqp3eaGRv", "创建时间", "createTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("U1E0sjaNCigfeBvBv2i", "会话状态", "huiHuaState", "BASE", "java.lang.String", ""), new GromaMemberMeta("N9sIjSGA2LBxjOAXz0j", "会话id", "huiHuaId", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("FileService", "文件服务", "GtRoliXRxTpIg4tV7le", List.of()), new GromaModuleRuntime.TypeDescriptor("ZuoZhanTime", "作战时刻", "HUrlZaOGZ1AtGYAZwxJ", List.of(new GromaMemberMeta("NAyLSEs2efooM3POmbs", "阶段", "stage", "BASE", "java.lang.String", ""), new GromaMemberMeta("bmS11jAONfOWEqhA1VU", "开始时间", "startTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("0Mo58oED3p6w3z1aemc", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("2YYNRFjsSn1lZ9LMl3H", "结束时间", "endTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("iPrSU1uY4t7FqYFUhRv", "时间单位", "timeDanWei", "BASE", "java.lang.String", ""), new GromaMemberMeta("3uSOiQbf3pCLxpXypN6", "地域", "diYu", "BASE", "java.lang.String", ""), new GromaMemberMeta("K0wIuTyLIErrIMoVHeZ", "任务名称", "taskName", "BASE", "java.lang.String", ""), new GromaMemberMeta("4w6x536iGu6r3uDPlNd", "完成标志", "wanChengBiaoZhi", "BASE", "java.lang.String", ""), new GromaMemberMeta("kfeiELeEjgbRoFFe1C1", "阵营标识", "zhenYingIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("h42lEWhTk6AXVAB2dbi", "任务执行主体", "taskExecuteZhuTi", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("DaMoXingWenDa", "大模型问答", "J5ZApkzq7gqnl4oJap1", List.of()), new GromaModuleRuntime.TypeDescriptor("BanSuiInfo", "伴随信息", "JicY7CLCDewuo4rpTlx", List.of(new GromaMemberMeta("Rff8uTJbTuLa6NNZSy7", "HTML页面", "htmlYeMian", "BASE", "java.lang.String", ""), new GromaMemberMeta("rrLm6SMrmMtnd42Ct7D", "X偏移量", "xPianYiLiang", "BASE", "double", ""), new GromaMemberMeta("9DJeZPtBjA1whuYy6AF", "Y偏移量", "yPianYiLiang", "BASE", "double", ""), new GromaMemberMeta("h3bA41cmlGhrp9ag0Pf", "是否显示关闭按钮", "xianShiGuanBiAnNiu", "BASE", "boolean", ""), new GromaMemberMeta("QJCYMXi7AHiOVwukndU", "是否自动关闭", "ziDongGuanBi", "BASE", "boolean", ""), new GromaMemberMeta("9nbA6lNKXgpAKKaLbCt", "自动关闭时间", "ziDongGuanBiTime", "BASE", "long", ""), new GromaMemberMeta("7ltiSLRFIkzxtW0uzTQ", "是否失去焦点时关闭", "shiQuJiaoDianShiGuanBi", "BASE", "boolean", ""), new GromaMemberMeta("84Eok0ks1VnnchWUVoR", "是否切换显示", "qieHuanXianShi", "BASE", "boolean", ""))), new GromaModuleRuntime.TypeDescriptor("SheShiDanYuan", "设施单元", "Jlo689wO8eB4aboS9p7", List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.infohubv1ffda3779.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("aGR2BzvpbGdtvDsXjvG", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("iPKFNPKjpODekwR0Q6o", "阵营", "zhenYing", "BASE", "java.lang.String", ""), new GromaMemberMeta("rCWaWzLVWEh9pezCMOn", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("mxbxPbgflTM1xhEtKDZ", "数量", "count", "BASE", "java.lang.String", ""), new GromaMemberMeta("hriWGVJxnHOcZjll88i", "所属单元信息", "suoShuDanYuanInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("fX1fkFcpqG1ahcCaUJG", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("O3S9ob0mwxsrmgYD8ID", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("4JO2aM0J0MGuMnV5yBu", "实例名称", "shiLiName", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("ShuJuYuan", "数据源", "LwIB7rTW2p7x7pIHsqa", List.of(new GromaMemberMeta("ACO4d1WDDIbE9GWOer4", "数据源ID", "shuJuYuanId", "BASE", "java.lang.String", ""), new GromaMemberMeta("6csTw0MB0JoYTF1j1RP", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("JuIPu0Cu6s0lLhupRoO", "域名链接", "yuMingLianJie", "BASE", "java.lang.String", ""), new GromaMemberMeta("hsIPwoLoMUKPfGnwJeH", "采集频率限制", "caiJiPinLvXianZhi", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("ShiJianTuiSongGuiZe", "事件推送规则", "MHr2WQRx64qSlGUcMn2", List.of(new GromaMemberMeta("IqFHx2Cg1bOogUnnQsT", "事件推送规则ID", "shiJianTuiSongGuiZeId", "BASE", "java.lang.String", ""), new GromaMemberMeta("psau2EmofM80F0lVzUG", "规则名称", "guiZeName", "BASE", "java.lang.String", ""), new GromaMemberMeta("UEtal3iVaJUvvKaWKhD", "所属专题", "suoShuZhuanTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("aDROP0QiSIommwCGCJM", "事件描述", "shiJianMiaoShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("W7uirVqAMllMCG94ouJ", "上次执行日期", "shangCiExecuteRiQi", "BASE", "long", ""), new GromaMemberMeta("YLGWhAHfhHWjut1J32b", "所属专题ID", "suoShuZhuanTiId", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("GisDiTuService", "GIS地图服务", "MIz9UPSuCSv4TwQIcN0", List.of()), new GromaModuleRuntime.TypeDescriptor("Agentfw", "agent服务", "MRYfaT6FHy262qpKXk0", List.of()), new GromaModuleRuntime.TypeDescriptor("DingShiBaoGaoTask", "定时报告任务", "NQSxDKO8ykbjecnwxbV", List.of(new GromaMemberMeta("gDOGvf0QuJKqN6DUoeh", "定时报告任务ID", "dingShiBaoGaoTaskId", "BASE", "java.lang.String", ""), new GromaMemberMeta("qxlMEgSQXCC7U5hQKCs", "任务名称", "taskName", "BASE", "java.lang.String", ""), new GromaMemberMeta("MOCJxs4w0ZbqOGcE5Ee", "所属专题", "suoShuZhuanTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("hjCMYJTtruLXviGrcCI", "执行日期", "executeRiQi", "BASE", "java.lang.String", ""), new GromaMemberMeta("DFOC4tIqam356ANCzEW", "执行时间", "executeTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("iFaJSnBWmqMQVxCNg4e", "补充要求", "buChongYaoQiu", "BASE", "java.lang.String", ""), new GromaMemberMeta("WtEvfBhI4vowkLjDciI", "接收范围", "jieShouFanWei", "BASE", "java.lang.String", ""), new GromaMemberMeta("k6ghsZzHasfaJl2FXWt", "创建人", "createRen", "BASE", "java.lang.String", ""), new GromaMemberMeta("9tsnf4hni4GI9v8rKTZ", "上次执行日期", "shangCiExecuteRiQi", "BASE", "long", ""), new GromaMemberMeta("rqR0ktwnczFl3f9EQBW", "启用状态", "qiYongState", "BASE", "java.lang.String", ""), new GromaMemberMeta("bWGM7KnSAfgjrsqHR7S", "所属专题ID", "suoShuZhuanTiId", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("TongZhi", "通知", "PjYwiVYowjZL3YWQM6c", List.of(new GromaMemberMeta("SJmYghDAXov4U8LP39e", "通知ID", "tongZhiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("roTmSGBGfSm2F1aJ0BH", "接收人", "jieShouRen", "BASE", "java.lang.String", ""), new GromaMemberMeta("aF6fhVJMZUEJSirubts", "关联对象", "relationObject", "BASE", "java.lang.String", ""), new GromaMemberMeta("JBmAQhlc9AAQ7SbJhev", "内容", "content", "BASE", "java.lang.String", ""), new GromaMemberMeta("mW7tBU8QAHh4tpCG80f", "发送时间", "faSongTime", "BASE", "long", ""))), new GromaModuleRuntime.TypeDescriptor("FeiJiDanYuan", "飞机单元", "S7R4xhNIoKVyaSZKvBt", List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.infohubv1ffda3779.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("m5XQYxmqAN6zB2iiLhW", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("hv3Tp5L7teTmUbum6Wn", "阵营", "zhenYing", "BASE", "java.lang.String", ""), new GromaMemberMeta("2LlzvYQKDB8jnJt7oCd", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("cTu2TONJ7U0ipvIrFWd", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("yPzUwpRQWMEZpRvEuHd", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("PEsekpQLLJ6a0RfJ1rF", "数量", "count", "BASE", "java.lang.String", ""), new GromaMemberMeta("pTbLOJSIDvMbGW3NEnK", "所属单元信息", "suoShuDanYuanInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("gAchWxilvuoZ5Vki5fR", "实例名称", "shiLiName", "BASE", "java.lang.String", ""))));
    }

    /**
     * 类型描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> typeDescriptorShard2() {
        return List.of(new GromaModuleRuntime.TypeDescriptor("ZhuanTi", "专题", "TafdlnfrhNrXo4UhgqX", List.of(new GromaMemberMeta("cdQ2V2YWJG9wkcTpBSB", "专题ID", "zhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("kg49bPWAE4juenHIODK", "专题名称", "zhuanTiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("FlOtYPkDg14NsWq0RD6", "描述", "miaoShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("v6Gxq0BZK73xO1iLDk5", "创建人", "createRen", "BASE", "java.lang.String", ""), new GromaMemberMeta("BOpngaVhOP7naRsreZZ", "报告模板要求", "baoGaoMoBanYaoQiu", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("DiTuDanYuan", "地图单元", "UId7wExu7X7PbDtUHps", List.of(new GromaMemberMeta("xMGVFoy1BgRxMxeaERD", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("9EgJ6KAIUE7jtZ8vBKM", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("cnrpSYomJoHxAmLxXbc", "高度", "height", "BASE", "java.lang.String", ""), new GromaMemberMeta("brIVjSVVzHvqIOEu05e", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("CQ6tEpp51ConA9NDspe", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("42D09V6uMLimxnxpZAV", "标识", "identifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("gQagAu8eJnWSQpc2sW7", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("jtPf4rr2IhMQLX48wAA", "阵营标识", "zhenYingIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("0bzskQROQK6prSPomkW", "数量", "count", "BASE", "java.lang.String", ""), new GromaMemberMeta("90T3coY91ARegM8GmRe", "所属编组", "suoShuBianGroup", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("SessionRecord", "会话记录", "Uwc3j3oObZGuuOWexRr", List.of(new GromaMemberMeta("OHTTXgzOCRWbZSFcARv", "会话标识", "huiHuaIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("yys30RMxhdh8w0Ov56b", "提交内容", "tiJiaoContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("on6WsvvOdPos4qto1ym", "会话状态", "huiHuaState", "BASE", "java.lang.String", ""), new GromaMemberMeta("Lf5Q7n18pt1mDjdsQeo", "生成过程内容", "generateProcedureContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("9c8COPDBEH0hZfEmfsE", "生成结果内容", "generateResultContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("BEYUITrlaYuz4oWKyEt", "错误信息", "errorMessage", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("SessionRecordManager", "会话记录管理", "VBeAPnXV7204bMZuBj4", List.of(new GromaMemberMeta("jSzOc296QKlEBdMuTMM", "会话记录列表", "sessionRecordList", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.SessionRecordEntity>", ""), new GromaMemberMeta("UvA9p3l7alhstxwJ7Qe", "会话数据", "huiHuaShuJu", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("ResultInfo", "结果信息", "VP7VAzfjiwNzLgz1avg", List.of(new GromaMemberMeta("eppKIebfnhVmDLExpoQ", "回答内容", "huiDaContent", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("FanHuiResult", "返回结果", "VjHUqatAazMUEx87JCI", List.of(new GromaMemberMeta("TM1JUXgjXJyJVlCoPLF", "结果信息清单", "resultInfoQingDan", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.ResultInfoQingDanEntity>", ""), new GromaMemberMeta("OXBy7F26VN48An47DWf", "批次号", "batchNo", "BASE", "long", ""))), new GromaModuleRuntime.TypeDescriptor("Agentlb", "agent列表", "WconoCLMMwxzgPWzlgB", List.of(new GromaMemberMeta("FCzoqwcU0yHHCDILKfK", "版本", "banBen", "BASE", "java.lang.String", ""), new GromaMemberMeta("1nO6X8pHuxPQy8OhhJE", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("NJwDyWsHYIiTIF2LOmO", "是否可用", "available", "BASE", "boolean", ""), new GromaMemberMeta("tpIh2EUA0yrElM3CdVR", "默认模型", "moRenMoXing", "BASE", "java.lang.String", ""), new GromaMemberMeta("PL0n0fxNUo0I9WOmP4M", "显示名称", "xianShiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("qiKhS7Nx7X0aINOzrcr", "支持能力", "zhiChiCapacity", "LIST", "java.util.List<java.lang.String>", ""))), new GromaModuleRuntime.TypeDescriptor("Agentlb2", "agent列表", "YCn1FGY3FkdoowMR9LE", List.of(new GromaMemberMeta("99C3SyujnODacOi1NLn", "版本", "banBen", "BASE", "java.lang.String", ""), new GromaMemberMeta("Joj3emnTpJ96rgDuWqm", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("jbSFuSKbyopTESNHkwu", "是否可用", "available", "BASE", "boolean", ""), new GromaMemberMeta("uGWVpd8D1TkWpB2xQ4D", "默认模型", "moRenMoXing", "BASE", "java.lang.String", ""), new GromaMemberMeta("1M7mVSsUMvMuoRdqwOB", "显示名称", "xianShiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("A7ZMpAzaHn2awfdeaww", "支持能力", "zhiChiCapacity", "LIST", "java.util.List<java.lang.String>", ""))), new GromaModuleRuntime.TypeDescriptor("QingBaoTotalLan", "情报总览", "a390d8c27d4e4ea7a2703baa1b4cfb72", List.of()), new GromaModuleRuntime.TypeDescriptor("BaoGaoMoBan", "报告模板", "amUwQCMizyoK1Gn3D1K", List.of(new GromaMemberMeta("Fn2sJ9VYJaPe7hl43WL", "模板ID", "moBanId", "BASE", "java.lang.String", ""), new GromaMemberMeta("YGmbubdlB9CiN1l6gDH", "结构名称", "jieGouName", "BASE", "java.lang.String", ""), new GromaMemberMeta("3zLY3wxHGD8vVdnTy7a", "章节顺序", "zhangJieShunXu", "BASE", "double", ""), new GromaMemberMeta("9ysKawWmbcKhs7RdEaH", "所属专题", "suoShuZhuanTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("7tQ0hB91MpOy0XOOPmf", "是否可配置", "shiFouKePeiZhi", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("ZhuanTiPeiZhi", "专题配置", "ba67f1704e544b498a1e68e78bd331d8", List.of()), new GromaModuleRuntime.TypeDescriptor("GeoPoint", "地理点位", "c4998ee1638a4a9ca0029f21d57850d4", List.of(new GromaMemberMeta("c66c8d5f512d410c8667aea645329f8a", "经度", "longitude", "BASE", "double", ""), new GromaMemberMeta("c345363c20924664b8e94fe5188df806", "纬度", "latitude", "BASE", "double", ""), new GromaMemberMeta("138cb6dd6b224361b9fe2a08f0beca74", "高度", "height", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("Sessionlb3", "session列表", "e70qSAzrCT8lG80psWy", List.of(new GromaMemberMeta("jwS8zkOjGCZ8DmGWjgO", "创建时间", "createTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("uEcYPALNcnTDbgX5vJV", "会话状态", "huiHuaState", "BASE", "java.lang.String", ""), new GromaMemberMeta("MznqQyTdq529klwlz3l", "agent名称", "agentName", "BASE", "java.lang.String", ""), new GromaMemberMeta("DRfT80TaYkI2GxsvNur", "会话id", "huiHuaId", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("ZhiNengWenDaHuiHua", "智能问答会话", "fX5L6LaNuaEzcA6LMaS", List.of(new GromaMemberMeta("dV4KAV5BlL4BWjaPsRS", "会话ID", "huiHuaId", "BASE", "java.lang.String", ""), new GromaMemberMeta("xYNvo3ssgPcXOZTSvGu", "提问人", "tiWenRen", "BASE", "java.lang.String", ""), new GromaMemberMeta("QTfBDPbRZ3Z9wXx6C07", "问题", "wenTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("j2FFv92xnNFzMLW5ZjQ", "选择专题", "xuanZeZhuanTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("rbBJ1VTNAvy30QG6m7n", "生成报告", "generateBaoGao", "BASE", "java.lang.String", ""), new GromaMemberMeta("qlNGhOYVvcct2OKvZP8", "提问时间", "tiWenTime", "BASE", "long", ""))), new GromaModuleRuntime.TypeDescriptor("CombatPlan", "作战计划", "gxji978rCb6sjxoMu7n", List.of(new GromaMemberMeta("vPHEHaGB6X8flT00eEm", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("gCrzFZwsdobz3X0BL09", "描述", "miaoShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("DIxoKNDps5skxscQGA4", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("AM0ysODEftJvWAnRvmC", "创建时间", "createTime", "BASE", "long", ""))), new GromaModuleRuntime.TypeDescriptor("FileInfo", "文件信息", "kBqMrvjfh8tkTrIKWEk", List.of(new GromaMemberMeta("Qw90Ju01RwLt1yd5L4G", "创建时间", "createTime", "BASE", "long", ""), new GromaMemberMeta("ULUgi4WDxQKuBMJXuen", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("KAdhc4M6XrYJ6Qwf5Gr", "哈希值", "hashValue", "BASE", "java.lang.String", ""), new GromaMemberMeta("JxS0RFjhdtbYQPcgLkA", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("fW746fHkt66FWhN4YM1", "大小", "size", "BASE", "double", ""), new GromaMemberMeta("qeT9LBbjlW9XrzCmI6S", "修改时间", "modifyTime", "BASE", "long", ""))));
    }

    /**
     * 类型描述符分片（11 条）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> typeDescriptorShard3() {
        return List.of(new GromaModuleRuntime.TypeDescriptor("RouteYangShi", "路线样式", "lAWMqNLhvAKEta1FT7a", List.of(new GromaMemberMeta("OHRPcHsB2LqZuOWFUn9", "线条类型", "xianTiaoType", "ENUM", "com.groma.models.infohubv1ffda3779.model.enums.XianTiaoTypeEnum", ""), new GromaMemberMeta("avKPJNci1MsaeEUw9Hg", "颜色", "yanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("kovptnVohBl4NjUsgnD", "间隔颜色", "jianGeYanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("dc0h04kJ7P5cttjjwce", "线条宽度", "xianTiaoWidth", "BASE", "double", ""), new GromaMemberMeta("ESMtRvnUEgZ6ryBKVu5", "透明度", "touMingDu", "BASE", "double", ""), new GromaMemberMeta("sfhHqH9LLo2y5UnD6Yv", "间隔长度", "jianGeLength", "BASE", "double", ""), new GromaMemberMeta("qdQUJdVlBzidQYGgAmO", "模式", "moShi", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("BaoGao", "报告", "nOG5TJI5TJVvR208Qbp", List.of(new GromaMemberMeta("fMQgmDc1BCGiBjajklu", "报告ID", "baoGaoId", "BASE", "java.lang.String", ""), new GromaMemberMeta("70m1d6xHdY0Jqonpy6Z", "标题", "biaoTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("KDePs1j6TysbcWjJZmp", "正文", "zhengWen", "BASE", "java.lang.String", ""), new GromaMemberMeta("jTiCx9J4X4Bi7VhbCFo", "摘要", "zhaiYao", "BASE", "java.lang.String", ""), new GromaMemberMeta("Jw1PTgTy40mB3cEmlXj", "生成时间", "generateTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("PcJ1OR9pG51EGswUZbZ", "所属时间", "suoShuTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("9Bl9Yw5wihetRnK7bN8", "创建人", "createRen", "BASE", "java.lang.String", ""), new GromaMemberMeta("P1ZDWJkVg7mgkztbPKs", "所属专题", "suoShuZhuanTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("7rEci29dIU0LAoL1KeR", "报告任务ID", "baoGaoTaskId", "BASE", "java.lang.String", ""), new GromaMemberMeta("06fS6XbBAoGpiXr7dO7", "任务类型", "taskType", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("PointYangShi", "点位样式", "pN4v5d1fDqNiVyQAU7D", List.of(new GromaMemberMeta("X3B6gQl3sHZwsEYc1Yi", "图片地址", "tuPianDiZhi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6Gqr5kHAxMgGBCpyuQc", "外观名称", "waiGuanName", "BASE", "java.lang.String", ""), new GromaMemberMeta("4lgY4NLknqkwSZRCZZp", "是否根据图片生成名称", "genJuTuPianGenerateName", "BASE", "boolean", ""), new GromaMemberMeta("hIMYFtnQ5ordpI2uQfl", "颜色", "yanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("RXLoW8WJqstjHvgcmuc", "缩放比例", "suoFangBiLi", "BASE", "double", ""), new GromaMemberMeta("1xMatLwnbSiwLlr6Jvr", "方向角", "directionJiao", "BASE", "double", ""), new GromaMemberMeta("CILJumKXKnPfm6KObRx", "透明度", "touMingDu", "BASE", "double", ""), new GromaMemberMeta("thUgFRvWfflKpt1lUQ7", "是否随距离缩放", "suiDistanceSuoFang", "BASE", "boolean", ""))), new GromaModuleRuntime.TypeDescriptor("JianSuo", "检索", "tRJdGqYmnfwAy85MANi", List.of(new GromaMemberMeta("vQ9Q61lNpo0qgqeqyAq", "检索ID", "jianSuoId", "BASE", "java.lang.String", ""), new GromaMemberMeta("QYHRJCNOotiZ2pEsp5q", "检索人", "jianSuoRen", "BASE", "java.lang.String", ""), new GromaMemberMeta("OsbATAREwaUznXMr3KX", "检索词", "jianSuoCi", "BASE", "java.lang.String", ""), new GromaMemberMeta("wMr1Z6Qn7Djurud2Ie9", "所属专题", "suoShuZhuanTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("QAbh7lGj2bomwFJNNmy", "检索时间", "jianSuoTime", "BASE", "long", ""), new GromaMemberMeta("yeOhLO9e7YK5OFw0eVW", "结果数量", "resultCount", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("WaiWangDaMoXingService", "外网大模型服务", "vQJuO4Gk0IQiPcqUhVn", List.of()), new GromaModuleRuntime.TypeDescriptor("Agentlb3", "agent列表", "xg9w8p2hlmUXgtWb7AM", List.of(new GromaMemberMeta("8Lg9JPXwKThyjsA3dpd", "支持能力", "zhiChiCapacity", "LIST", "java.util.List<java.lang.String>", ""), new GromaMemberMeta("aCtagUD5J2smjaaCpKU", "是否可用", "available", "BASE", "boolean", ""), new GromaMemberMeta("hn9bgpMRKMb876TO71D", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("b1Eyi0WcwHj2pUv0pY5", "显示名称", "xianShiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("mO7nhn7PW73cfk6ImGd", "默认模型", "moRenMoXing", "BASE", "java.lang.String", ""), new GromaMemberMeta("gPwkzQuIzkoxdmeTACI", "版本", "banBen", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("WaterSurfaceJianTingDanYuan", "水面舰艇单元", "yYq1PENQIneaP2PifXr", List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.infohubv1ffda3779.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("q9iTon3aiaEjZDLczc4", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("ZUTAOswjDzArHDRRXQi", "阵营", "zhenYing", "BASE", "java.lang.String", ""), new GromaMemberMeta("WGqEkHFcRwED21e7CJa", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("HnAVwQx1DkOKYhbOz4R", "数量", "count", "BASE", "java.lang.String", ""), new GromaMemberMeta("SQ8qcVQBmNOfysSbt2z", "所属单元信息", "suoShuDanYuanInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("TdFx8jEa8AKjVXq8q1m", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("11P9orB5TBcryJCZAHY", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("ee0kxEJ2x3poTCG5ogC", "实例名称", "shiLiName", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("DefaultScene", "默认场景", "pV6ugY9l7VwUV6U4dL3", List.of(new GromaMemberMeta("39c57a30005c4866a61500ec83362323", "报告ID", "baoGaoId", "BASE", "java.lang.String", ""), new GromaMemberMeta("2a61a2fe750041cd80b24b6e13c6aea0", "智能问答报告1", "zhiNengWenDaBaoGao1", "REF", "com.groma.models.infohubv1ffda3779.model.entity.ZhiNengWenDaBaoGaoEntity", ""), new GromaMemberMeta("3faf108393ab481288b87b6c0b2b763f", "用户提出问题", "yongHuTiChuWenTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("51eb222a9cd84fc9964720595273a43b", "问答思考内容", "wenDaSiKaoContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("3ef8f536eac04f9aaca4654caac5371d", "专题名称", "zhuanTiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("e265793dcd5743138551c9636ba75b72", "专题简介", "zhuanTiJianJie", "BASE", "java.lang.String", ""), new GromaMemberMeta("5c90a609ee374a6ea42e1a90ab117c1d", "专题列表", "zhuanTiList", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity>", ""), new GromaMemberMeta("1c3325eb6bfb494a9f380fb0416bd5fa", "创建定时报告任务", "createDingShiBaoGaoTask", "REF", "com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity", ""), new GromaMemberMeta("bc4ec9f3065645ebb445d55641119f74", "定时报告任务列表", "dingShiBaoGaoTaskList", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity>", ""), new GromaMemberMeta("fc91da8c861b4bd9af81356b2c5e9d4c", "热点事件列表", "reDianShiJianList", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity>", ""), new GromaMemberMeta("8284f4355a1c4056805ce7ca94c3c426", "创建事件推送规则", "createShiJianTuiSongGuiZe", "REF", "com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity", ""), new GromaMemberMeta("b0354446bc4c4b82a75d069a60dea559", "事件推送规则列表", "shiJianTuiSongGuiZeList", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity>", ""), new GromaMemberMeta("2d8cd1371e9a4bcbaf046c815abf5415", "每日报告列表数据", "meiRiBaoGaoListShuJu", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity>", ""), new GromaMemberMeta("3896778a139b4866a9129ef3062ec125", "报告详情数据", "baoGaoXiangQingShuJu", "REF", "com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity", ""), new GromaMemberMeta("849eee70289146d9a03e245ffeaedc44", "会话记录管理1", "sessionRecordManager1", "REF", "com.groma.models.infohubv1ffda3779.model.entity.SessionRecordManagerEntity", ""), new GromaMemberMeta("1ad79a1a73c94e1d8d50a1e73937affa", "思考过程", "siKaoProcedure", "BASE", "java.lang.String", ""), new GromaMemberMeta("e5163ace1c444d7e9642a59b73d9b9b5", "当前会话ID", "currentHuiHuaId", "BASE", "java.lang.String", ""), new GromaMemberMeta("e29fbf71923e443d841dbd1e3e7e9e7b", "情报总览1", "qingBaoTotalLan1", "REF", "com.groma.models.infohubv1ffda3779.model.entity.QingBaoTotalLanEntity", ""), new GromaMemberMeta("04944c3223c3463280fc0f44c68b0a3f", "热点事件推送数量", "reDianShiJianTuiSongCount", "BASE", "java.lang.String", ""), new GromaMemberMeta("5cf9d96823e14042b454b4603f67c167", "本月已生成报告书数量", "benYueAlreadyGenerateBaoGaoShuCount", "BASE", "java.lang.String", ""), new GromaMemberMeta("1e52e37fa6cc4f3ca6b83eaaf4027bfc", "监控专题数量", "jianKongZhuanTiCount", "BASE", "java.lang.String", ""), new GromaMemberMeta("febbb5de6af54d819b811a135c30c2b9", "本日新增情报数量", "benRiNewZengQingBaoCount", "BASE", "java.lang.String", ""), new GromaMemberMeta("27bf77b7bed54df2a09c3bcdc2b6f85b", "专题配置1", "zhuanTiPeiZhi1", "REF", "com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiPeiZhiEntity", ""), new GromaMemberMeta("99affb716f4c4f36a55784f3169ea4d0", "专题ID", "zhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("b60e3cc488804ed99245b73c5e0de3e2", "修改专题ID", "xiuGaiZhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("644c72998e874ec6b943d857f63b047c", "修改专题名称", "xiuGaiZhuanTiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("8555f725257e4cb0b5bd174bb183c224", "修改专题要求", "xiuGaiZhuanTiYaoQiu", "BASE", "java.lang.String", ""), new GromaMemberMeta("35f525995d5f4a65ba5900d3147ce4c4", "模板专题ID", "moBanZhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("c1ba9751fb09404bbf39f9c35efe11ae", "专题详情", "zhuanTiXiangQing", "REF", "com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity", ""), new GromaMemberMeta("f7469bff66494683ba2ae79f60b3b1b2", "报告模板配置数据", "baoGaoMoBanPeiZhiShuJu", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.BaoGaoMoBanPeiZhiEntity>", ""), new GromaMemberMeta("18d338083f3b45cf8dbde87d28406411", "新增报告模板配置", "newZengBaoGaoMoBanPeiZhi", "REF", "com.groma.models.infohubv1ffda3779.model.entity.BaoGaoMoBanPeiZhiEntity", ""), new GromaMemberMeta("abccc6d62c2a464f81dda08401fad9ca", "修改模板专题ID", "xiuGaiMoBanZhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("aab329166c8244c8bc81737aafa12a20", "修改报告模板配置", "xiuGaiBaoGaoMoBanPeiZhi", "REF", "com.groma.models.infohubv1ffda3779.model.entity.BaoGaoMoBanPeiZhiEntity", ""), new GromaMemberMeta("f7064e8fb45c46a2a953088fe25445c3", "节点ID", "jieDianId", "BASE", "java.lang.String", ""), new GromaMemberMeta("05deb49bbbea47969f53884bfb96639e", "模板配置所属专题ID", "moBanPeiZhiSuoShuZhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("3769cef76c514bdd9f1bfd84f011b4e6", "报告中心列表", "baoGaoZhongXinList", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity>", ""), new GromaMemberMeta("25c75d6683574108b65666e3fd5c46a5", "热点舆情列表", "reDianYuQingList", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity>", ""), new GromaMemberMeta("88ca224fca8f460c9dda43f6298529db", "报告生成配置1", "baoGaoGeneratePeiZhi1", "REF", "com.groma.models.infohubv1ffda3779.model.entity.BaoGaoGeneratePeiZhiEntity", ""), new GromaMemberMeta("169f3d542f1241bfa8175839bab843f0", "事件ID", "shiJianId", "BASE", "java.lang.String", ""), new GromaMemberMeta("0769a1c67b0a4aabbf3dfdfd5be2a3a6", "事件状态", "shiJianState", "BASE", "java.lang.String", ""), new GromaMemberMeta("ba8751c90c654a2aa0543ef8659d6e59", "任务ID", "taskId", "BASE", "java.lang.String", ""), new GromaMemberMeta("5abfcee8bd7d49048bc2e2e0a22931ed", "任务状态", "taskState", "BASE", "java.lang.String", ""), new GromaMemberMeta("8fc66a238ea74a78a3ba25b2a22bb1b6", "任务详情ID", "taskXiangQingId", "BASE", "java.lang.String", ""), new GromaMemberMeta("de26077c48514602b9f5e2ddf8b842ca", "定时报告任务详情", "dingShiBaoGaoTaskXiangQing", "REF", "com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity", ""), new GromaMemberMeta("3a279d0ebfc148ef80291ea73ff327dd", "规则详情ID", "guiZeXiangQingId", "BASE", "java.lang.String", ""), new GromaMemberMeta("5004009a4a2b4c92bc0cc0120918becd", "事件推送规则详情", "shiJianTuiSongGuiZeXiangQing", "REF", "com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity", ""), new GromaMemberMeta("c535e97a143f4894bf702857a84c2339", "删除规则ID", "shanChuGuiZeId", "BASE", "java.lang.String", ""), new GromaMemberMeta("a3213b8bf2004e2396e364287676ffb6", "删除任务ID", "shanChuTaskId", "BASE", "java.lang.String", ""), new GromaMemberMeta("438fb82feed747bab55280a3f9fcdc36", "修改规则ID", "xiuGaiGuiZeId", "BASE", "java.lang.String", ""), new GromaMemberMeta("1e89e5139e6e4ae2beb14f3832dd515f", "事件修改内容", "shiJianXiuGaiContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("68ee1bdbe1624819a890d661735e45d5", "修改任务ID", "xiuGaiTaskId", "BASE", "java.lang.String", ""), new GromaMemberMeta("58df91fb73bc4bcda1ccc0388a7c0395", "修改定时报告任务", "xiuGaiDingShiBaoGaoTask", "REF", "com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity", ""), new GromaMemberMeta("23bb27ae630144389fa2ae05aa65e888", "模板生成要求", "moBanGenerateYaoQiu", "BASE", "java.lang.String", ""), new GromaMemberMeta("12379accb9754aab91121488c44d37f9", "AI修改配置专题ID", "aiXiuGaiPeiZhiZhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("4e21526d0c0541b6ba5beef28585ad06", "AI修改配置专题名称", "aiXiuGaiPeiZhiZhuanTiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("1390b0abdb8d4322a6cfee55e6274490", "AI修改配置描述", "aiXiuGaiPeiZhiMiaoShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("65a14319052c4c808359b7dbbdd524e1", "AI会话ID", "aiHuiHuaId", "BASE", "java.lang.String", ""), new GromaMemberMeta("7ec2b014030043f6ad10f6fb0a48126d", "AI思考过程", "aiSiKaoProcedure", "BASE", "java.lang.String", ""), new GromaMemberMeta("a3aa719cdfb842a3ad893c341c530885", "AI问答结果", "aiWenDaResult", "BASE", "java.lang.String", ""), new GromaMemberMeta("9cd5acf3a75842078b51c8542e737fa4", "AI会话记录管理", "aiSessionRecordManager", "REF", "com.groma.models.infohubv1ffda3779.model.entity.SessionRecordManagerEntity", ""), new GromaMemberMeta("3e4b1fa6008a462ca3d5b3cb1b3265a1", "情报采集1", "qingBaoCaiJi1", "REF", "com.groma.models.infohubv1ffda3779.model.entity.QingBaoCaiJiEntity", ""))), new GromaModuleRuntime.TypeDescriptor("ShiYongMoBan", "使用模板", "WjtTacKz3mASWzorkTt", List.of(new GromaMemberMeta("Yfa61Ahd4PpjlsLFbK0", "专题", "zhuanTi", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity>", ""), new GromaMemberMeta("pVtMOuUCuIdEOjXeci2", "报告模板", "baoGaoMoBan", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.BaoGaoMoBanEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("ShuYuTuiSongGuiZe", "属于推送规则", "X8ZhEJkTFzXaPpmdGCr", List.of(new GromaMemberMeta("8nnvKM0BuG1luuGmCZK", "事件推送规则", "shiJianTuiSongGuiZe", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity>", ""), new GromaMemberMeta("dIctW70mZQ6vVENqtyn", "专题", "zhuanTi", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("ShuYuDingShiTask", "属于定时任务", "eycBF6jxFlQrSKECBUL", List.of(new GromaMemberMeta("4FNFd3y4JP0uvYRh5ek", "定时报告任务", "dingShiBaoGaoTask", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity>", ""), new GromaMemberMeta("Xwdpkhjlt6I9oFbFy7P", "专题", "zhuanTi", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity>", ""))));
    }

    /**
     * 全量描述符聚合（7 片拼接）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> buildProcesses() {
        List<GromaModuleRuntime.ProcessDescriptor> all = new ArrayList<>();
        all.addAll(processDescriptorShard0());
        all.addAll(processDescriptorShard1());
        all.addAll(processDescriptorShard2());
        all.addAll(processDescriptorShard3());
        all.addAll(processDescriptorShard4());
        all.addAll(processDescriptorShard5());
        all.addAll(processDescriptorShard6());
        return List.copyOf(all);
    }

    /**
     * 全量描述符聚合（4 片拼接）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> buildTypes() {
        List<GromaModuleRuntime.TypeDescriptor> all = new ArrayList<>();
        all.addAll(typeDescriptorShard0());
        all.addAll(typeDescriptorShard1());
        all.addAll(typeDescriptorShard2());
        all.addAll(typeDescriptorShard3());
        return List.copyOf(all);
    }

    /**
     * 过程任务构造分片 0（16 条）
     */
    private static GromaProcessTask newTaskShard0(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "dv:designView_04fb48efd78444e3bfc948e0fa91c1f3" -> {
                return new FileTypeFileExistsProcessTask(ctx, (FileTypeEntity) host, b(args, "是否存在"));
            }
            case "dv:designView_08349d60b09a41adb4b1f07b264f7fe4" -> {
                return new ZhuanTiPeiZhiShanChuZhuanTiProcessTask(ctx, (ZhuanTiPeiZhiEntity) host, s(args, "专题ID"));
            }
            case "dv:designView_14d5383dca544327bd3c181b42964e82" -> {
                return new QingBaoTotalLanChaXunDangDayDeBaoGaoListProcessTask(ctx, (QingBaoTotalLanEntity) host, (List<BaoGaoEntity>) (args == null || args.get("报告1") == null ? null : GromaValues.decode(args.get("报告1"), ctx)));
            }
            case "dv:designView_1b7a7bad0c024749899a7ef087d56fad" -> {
                return new ZhuanTiPeiZhiShanChuZhuanTiMoBanPeiZhiShuJuProcessTask(ctx, (ZhuanTiPeiZhiEntity) host, s(args, "节点ID"));
            }
            case "dv:designView_1c6c2191dd4246c38bceec76674b1084" -> {
                return new ChaXunMeiRiBaoGaoXiangQingProcessTask(ctx, s(args, "报告ID"), (BaoGaoEntity) (args == null || args.get("报告1") == null ? null : GromaValues.decode(args.get("报告1"), ctx)));
            }
            case "dv:designView_205c575e6ae04ba1928fdaf1b1b29215" -> {
                return new BaoGaoGeneratePeiZhiShanChuDingQiBaoGaoTaskProcessTask(ctx, (BaoGaoGeneratePeiZhiEntity) host, s(args, "任务ID"));
            }
            case "dv:designView_218a29d6cd004955b234ad6b1bafc7b6" -> {
                return new FileTypeIsEmptyFileProcessTask(ctx, (FileTypeEntity) host, b(args, "是否为空"));
            }
            case "dv:designView_218c7e12da014df1b74b888c3b57fff5" -> {
                return new BaoGaoGeneratePeiZhiDingQiBaoGaoTaskProcessTask(ctx, (BaoGaoGeneratePeiZhiEntity) host, (List<DingShiBaoGaoTaskEntity>) (args == null || args.get("定时报告任务1") == null ? null : GromaValues.decode(args.get("定时报告任务1"), ctx)));
            }
            case "dv:designView_27e799615c734ed3ac5eb00d777929e1" -> {
                return new BaoGaoGeneratePeiZhiDingQiBaoGaoTaskXiangQingProcessTask(ctx, (BaoGaoGeneratePeiZhiEntity) host, s(args, "任务ID"), (DingShiBaoGaoTaskEntity) (args == null || args.get("定时报告任务1") == null ? null : GromaValues.decode(args.get("定时报告任务1"), ctx)));
            }
            case "dv:designView_2ecff70404cc4a3fa171a5bcb43ec2c1" -> {
                return new QingBaoTotalLanBaoGaoZhongXinListProcessTask(ctx, (QingBaoTotalLanEntity) host, (List<BaoGaoEntity>) (args == null || args.get("报告1") == null ? null : GromaValues.decode(args.get("报告1"), ctx)));
            }
            case "dv:designView_324e112ec6064dda88ad4a51a7727fc9" -> {
                return new ZhuanTiPeiZhiJiaZaiZhuanTiListProcessTask(ctx, (ZhuanTiPeiZhiEntity) host, (List<ZhuanTiEntity>) (args == null || args.get("专题1") == null ? null : GromaValues.decode(args.get("专题1"), ctx)));
            }
            case "dv:designView_327a10734c424683bf9a81249881e3f0" -> {
                return new ZhuanTiPeiZhiXiuGaiZhuanTiMoBanPeiZhiShuJuProcessTask(ctx, (ZhuanTiPeiZhiEntity) host, (BaoGaoMoBanPeiZhiReadOnly) (args == null || args.get("报告模板配置1") == null ? null : GromaValues.decode(args.get("报告模板配置1"), ctx)), s(args, "专题ID"));
            }
            case "dv:designView_32fa616e2ea64d0a9340712b36715e6d" -> {
                return new ChaXunShiJianTuiSongGuiZeProcessTask(ctx, (List<ShiJianTuiSongGuiZeEntity>) (args == null || args.get("事件推送规则1") == null ? null : GromaValues.decode(args.get("事件推送规则1"), ctx)));
            }
            case "dv:designView_357bc5115e4a42d9b0ed2a294bb422ac" -> {
                return new ZhiNengWenDaBaoGaoWenDaProcedureProcessTask(ctx, (ZhiNengWenDaBaoGaoEntity) host, (SessionRecordManagerEntity) (args == null || args.get("会话记录管理1") == null ? null : GromaValues.decode(args.get("会话记录管理1"), ctx)), s(args, "会话ID"), s(args, "用户问题"), s(args, "提示词"), s(args, "思考过程"), s(args, "问答结果"));
            }
            case "dv:designView_36456c26d565409aa5ba942c8643c95c" -> {
                return new ChaXunDingQiBaoGaoTaskProcessTask(ctx, (List<DingShiBaoGaoTaskEntity>) (args == null || args.get("定时报告任务1") == null ? null : GromaValues.decode(args.get("定时报告任务1"), ctx)));
            }
            case "dv:designView_36f42e74e9394838a10c59764f8c639f" -> {
                return new BaoGaoGeneratePeiZhiQiYongHuoZheTingYongDingQiBaoGaoTaskProcessTask(ctx, (BaoGaoGeneratePeiZhiEntity) host, s(args, "任务ID"), s(args, "状态"));
            }
            default -> { return null; }
        }
    }

    /**
     * 过程任务构造分片 1（16 条）
     */
    private static GromaProcessTask newTaskShard1(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "dv:designView_37ed9b0b749140a6934ed475a8ba2aee" -> {
                return new BaoGaoGeneratePeiZhiQiYongHuoZheTingYongShiJianTuiSongGuiZeProcessTask(ctx, (BaoGaoGeneratePeiZhiEntity) host, s(args, "事件ID"), s(args, "状态"));
            }
            case "dv:designView_3fc5d35f3eae41449ded033f5cf5fd1f" -> {
                return new ShiJianGuiZeProcessTask(ctx, s(args, "专题和对应的模板文本"));
            }
            case "dv:designView_59c9179889c0453ca82c2717e771ed74" -> {
                return new QingBaoTotalLanJianKongZhuanTiProcessTask(ctx, (QingBaoTotalLanEntity) host, s(args, "专题数量"));
            }
            case "dv:designView_612452a078974aca8bccdd0217cf200f" -> {
                return new BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeXiangQingProcessTask(ctx, (BaoGaoGeneratePeiZhiEntity) host, s(args, "规则ID"), (ShiJianTuiSongGuiZeEntity) (args == null || args.get("事件推送规则1") == null ? null : GromaValues.decode(args.get("事件推送规则1"), ctx)));
            }
            case "dv:designView_659efee68fd74a0a86fa968e044a59aa" -> {
                return new FileTypeFileInitProcessTask(ctx, (FileTypeEntity) host);
            }
            case "dv:designView_6785b5ad226f4145b4ad1beda82c1d7a" -> {
                return new DingShiBaoGaoTaskCaiJiProcessTask(ctx, s(args, "专题和对应的模板文本"));
            }
            case "dv:designView_6FZMGx5A32BN2xGhLjX" -> {
                return new SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask(ctx, (SessionRecordManagerEntity) host, (SessionRecordEntity) (args == null || args.get("当前会话记录") == null ? null : GromaValues.decode(args.get("当前会话记录"), ctx)));
            }
            case "dv:designView_75545d7b554e4cca9ec5493c513f9d67" -> {
                return new ZhuanTiPeiZhiAiXiuGaiBaoGaoMoBanPeiZhiProcessTask(ctx, (ZhuanTiPeiZhiEntity) host, s(args, "问答结果"), s(args, "专题ID"), s(args, "思考过程"), s(args, "专题名称"), s(args, "会话ID"), s(args, "修改报告模板描述"), (SessionRecordManagerEntity) (args == null || args.get("会话记录管理1") == null ? null : GromaValues.decode(args.get("会话记录管理1"), ctx)));
            }
            case "dv:designView_7588ba69fe1846638b96cbf117a9667b" -> {
                return new QingBaoTotalLanNewZengQingBaoCountProcessTask(ctx, (QingBaoTotalLanEntity) host, s(args, "新增情报"));
            }
            case "dv:designView_80233ba35326427aa7886a6ec6051604" -> {
                return new FileTypeReadTextContentProcessTask(ctx, (FileTypeEntity) host, s(args, "文件内容"));
            }
            case "dv:designView_81b8a922066c41d7a033eab0db8ac521" -> {
                return new ZhuanTiPeiZhiJiaZaiZhuanTiXiangQingProcessTask(ctx, (ZhuanTiPeiZhiEntity) host, s(args, "专题ID"), (ZhuanTiEntity) (args == null || args.get("专题1") == null ? null : GromaValues.decode(args.get("专题1"), ctx)));
            }
            case "dv:designView_9cOJiiuj3MZoi49o2fq" -> {
                return new SessionRecordManagerCreateSessionRecordProcessTask(ctx, (SessionRecordManagerEntity) host, s(args, "问题"), (SessionRecordEntity) (args == null || args.get("当前会话记录") == null ? null : GromaValues.decode(args.get("当前会话记录"), ctx)));
            }
            case "dv:designView_KmXC1dmzA6RiIoa59iO" -> {
                return new SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask(ctx, (SessionRecordManagerEntity) host, (SessionRecordEntity) (args == null || args.get("当前会话记录") == null ? null : GromaValues.decode(args.get("当前会话记录"), ctx)), s(args, "生成过程内容"));
            }
            case "dv:designView_O0AQTnda9NdcVpLWBwt" -> {
                return new SessionRecordManagerWanChengSessionRecordProcessTask(ctx, (SessionRecordManagerEntity) host, (SessionRecordEntity) (args == null || args.get("当前会话记录") == null ? null : GromaValues.decode(args.get("当前会话记录"), ctx)), s(args, "生成结果内容"));
            }
            case "dv:designView_a2b201160186449b8af73dfac81e2f04" -> {
                return new ZhuanTiPeiZhiNewZengZhuanTiProcessTask(ctx, (ZhuanTiPeiZhiEntity) host, s(args, "专题名称"), s(args, "专题要求"), s(args, "模板生成要求"));
            }
            case "dv:designView_ab6b01e289984e0588b4c2def5ff2c97" -> {
                return new GenerateMeiRiBaoGaoProcessTask(ctx);
            }
            default -> { return null; }
        }
    }

    /**
     * 过程任务构造分片 2（16 条）
     */
    private static GromaProcessTask newTaskShard2(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "dv:designView_adacf0266e9b4d01a50bc98cff36ff20" -> {
                return new QingBaoTotalLanTuiSongShiJianProcessTask(ctx, (QingBaoTotalLanEntity) host, s(args, "事件数量"));
            }
            case "dv:designView_b0090d566ece417d87c01b55fe6e747b" -> {
                return new BaoGaoGeneratePeiZhiXiuGaiDingQiBaoGaoTaskProcessTask(ctx, (BaoGaoGeneratePeiZhiEntity) host, s(args, "任务ID"), (DingShiBaoGaoTaskReadOnly) (args == null || args.get("定时报告任务1") == null ? null : GromaValues.decode(args.get("定时报告任务1"), ctx)));
            }
            case "dv:designView_c823730aff9344cfa1b3d30a6d6a50e3" -> {
                return new QingBaoTotalLanChaXunDangDayDeReDianShiJianProcessTask(ctx, (QingBaoTotalLanEntity) host, (List<BaoGaoEntity>) (args == null || args.get("报告1") == null ? null : GromaValues.decode(args.get("报告1"), ctx)));
            }
            case "dv:designView_d4abe54560d844519f08b050873baf69" -> {
                return new ZhuanTiPeiZhiNewZengZhuanTiMoBanPeiZhiProcessTask(ctx, (ZhuanTiPeiZhiEntity) host, (BaoGaoMoBanPeiZhiReadOnly) (args == null || args.get("报告模板配置1") == null ? null : GromaValues.decode(args.get("报告模板配置1"), ctx)), s(args, "模板ID"));
            }
            case "dv:designView_dae6aa89c0ce445380ff8dba9cf5cc4a" -> {
                return new ZhuanTiPeiZhiXiuGaiZhuanTiProcessTask(ctx, (ZhuanTiPeiZhiEntity) host, s(args, "专题ID"), s(args, "专题名称"), s(args, "专题要求"));
            }
            case "dv:designView_dbe6ae6eb8cd49b8a03feb1257641db5" -> {
                return new QingBaoTotalLanAlreadyGenerateBaoGaoProcessTask(ctx, (QingBaoTotalLanEntity) host, s(args, "本月报告数量"));
            }
            case "dv:designView_dc872c767362452abc1908fb770d20ea" -> {
                return new BaoGaoGeneratePeiZhiShanChuDingShiJianTuiSongGuiZeProcessTask(ctx, (BaoGaoGeneratePeiZhiEntity) host, s(args, "事件ID"));
            }
            case "dv:designView_e3969442e5c14ba49d0c7f8443422580" -> {
                return new BaoGaoGeneratePeiZhiCreateShiJianTuiSongGuiZeProcessTask(ctx, (BaoGaoGeneratePeiZhiEntity) host, (ShiJianTuiSongGuiZeReadOnly) (args == null || args.get("事件推送规则1") == null ? null : GromaValues.decode(args.get("事件推送规则1"), ctx)));
            }
            case "dv:designView_e54facab06da4482a235fa724b332e0a" -> {
                return new BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeProcessTask(ctx, (BaoGaoGeneratePeiZhiEntity) host, (List<ShiJianTuiSongGuiZeEntity>) (args == null || args.get("事件推送规则1") == null ? null : GromaValues.decode(args.get("事件推送规则1"), ctx)));
            }
            case "dv:designView_e5ee2dcab4cd4f95a6f06c0a87a2160a" -> {
                return new QingBaoTotalLanReDianYuYuQingListProcessTask(ctx, (QingBaoTotalLanEntity) host, (List<BaoGaoEntity>) (args == null || args.get("报告1") == null ? null : GromaValues.decode(args.get("报告1"), ctx)));
            }
            case "dv:designView_e86f9688b36e4a54b748ccc4588e1e1f" -> {
                return new ZhuanTiPeiZhiChaXunZhuanTiMoBanPeiZhiShuJuProcessTask(ctx, (ZhuanTiPeiZhiEntity) host, s(args, "所属专题ID"), (List<BaoGaoMoBanPeiZhiEntity>) (args == null || args.get("报告模板配置1") == null ? null : GromaValues.decode(args.get("报告模板配置1"), ctx)));
            }
            case "dv:designView_ed53a35f78244cc2b4027aa83b4331f1" -> {
                return new BaoGaoGeneratePeiZhiXiuGaiShiJianTuiSongGuiZeProcessTask(ctx, (BaoGaoGeneratePeiZhiEntity) host, s(args, "事件ID"), s(args, "事件修改内容"));
            }
            case "dv:designView_fbf668d0c1244dc693e429083dcb7876" -> {
                return new BaoGaoGeneratePeiZhiCreateDingQiBaoGaoTaskProcessTask(ctx, (BaoGaoGeneratePeiZhiEntity) host, (DingShiBaoGaoTaskReadOnly) (args == null || args.get("定时报告任务1") == null ? null : GromaValues.decode(args.get("定时报告任务1"), ctx)));
            }
            case "dv:designView_qEyziWAETSeY6GU8gHL" -> {
                return new DaMoXingWenDaExecuteHuiDaProcessTask(ctx, (DaMoXingWenDaEntity) host, s(args, "模型"), s(args, "答案"), s(args, "问题"));
            }
            case "ent:0i7PLLDz05UpuFXNTNO" -> {
                return new InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask(ctx, (XhagentfwEntity) host, s(args, "会话id"), s(args, "创建时间"), s(args, "工作路径"), s(args, "agent名称"), s(args, "上次活跃时间"));
            }
            case "ent:0nBwKG8O24twmOZv4rH" -> {
                return new InfoHubAgentServiceZhongZhiCurrentXiaoXiProcessTask(ctx, (Xhagentfw2Entity) host, s(args, "会话id"), b(args, "是否成功"));
            }
            default -> { return null; }
        }
    }

    /**
     * 过程任务构造分片 3（16 条）
     */
    private static GromaProcessTask newTaskShard3(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "ent:1gCAvcELpm2qTJKro2E" -> {
                return new SessionRecordManagerCreateYiGeSessionRecordProcessTask(ctx, (SessionRecordManagerEntity) host);
            }
            case "ent:3UULlXsUgqgKXOiinlG" -> {
                return new FileServiceReadTextContentProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), s(args, "文件内容"));
            }
            case "ent:4HaTt0uMb22kCqmWbX3" -> {
                return new InfoHubAgentServiceResponseQuanXianQingQiuProcessTask(ctx, (XhagentfwEntity) host, s(args, "会话id"), s(args, "请求id"), s(args, "原因"), s(args, "决定(allow/deny)"), b(args, "结果"));
            }
            case "ent:6hAPQC0t1vsWD9ejqeV" -> {
                return new GisDiTuServiceUpdateYaoSuMianBanProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "标识"), s(args, "主题"));
            }
            case "ent:7C0bxcDfdgUwxNIYDtT" -> {
                return new GisDiTuServiceChuShiHuaDiTuSceneProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "当前时间"), s(args, "主题"), s(args, "是否仅渲染3D模式"), s(args, "开始时间"), d(args, "俯仰角度值"), d(args, "当前动画速度"), d(args, "方向角度值"), s(args, "停止时间"), d(args, "翻滚角度值"), s(args, "标识"), d(args, "中心坐标纬度"), s(args, "是否开启时钟动画"), d(args, "中心坐标高度"), s(args, "是否显示太阳"), d(args, "中心坐标经度"), s(args, "是否显示月亮"));
            }
            case "ent:AzgtjxBmCpnpDITuPMy" -> {
                return new InfoHubAgentServiceJianKangJianChaProcessTask(ctx, (Xhagentfw2Entity) host, s(args, "时间戳"), s(args, "状态"), s(args, "状态"));
            }
            case "ent:BCLFNaJE4L7nMojsZXr" -> {
                return new InfoHubAgentServiceLieChuHuoYueHuiHuaProcessTask(ctx, (XhagentfwEntity) host, (List<SessionlbEntity>) (args == null || args.get("session列表") == null ? null : GromaValues.decode(args.get("session列表"), ctx)));
            }
            case "ent:E71Irx528Ioqu9boTTG" -> {
                return new InfoHubAgentServiceLieChuAvailableAgentProcessTask(ctx, (Xhagentfw2Entity) host, (List<Agentlb2Entity>) (args == null || args.get("agent列表") == null ? null : GromaValues.decode(args.get("agent列表"), ctx)));
            }
            case "ent:GLP6T2qCmkI1SGEAIyd" -> {
                return new AgentServiceEndHuiHuaProcessTask(ctx, (AgentfwEntity) host, s(args, "会话id"));
            }
            case "ent:IeK32FL7HMYxvSd4PnP" -> {
                return new FileServiceIsFileEmptyProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), b(args, "是否为空"));
            }
            case "ent:JQk3dCcQqbbCbtFG74s" -> {
                return new AgentServiceLieChuHuoYueHuiHuaProcessTask(ctx, (AgentfwEntity) host, (List<Sessionlb3Entity>) (args == null || args.get("session列表") == null ? null : GromaValues.decode(args.get("session列表"), ctx)));
            }
            case "ent:KgcFJsXXKA7d9PJ52hq" -> {
                return new GisDiTuServiceUpdateDiTuObjectPositionJsonProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "标识"), s(args, "时间坐标"), s(args, "主题"));
            }
            case "ent:Ly7TliEA6etBwHGJs2F" -> {
                return new GisDiTuServiceStopYaoSuYiDongProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "标识"));
            }
            case "ent:N5MwwKhPIhTUllHbjRE" -> {
                return new SessionRecordManagerGenerateHuiHuaShuJuProcessTask(ctx, (SessionRecordManagerEntity) host, (List<SessionRecordEntity>) (args == null || args.get("会话记录列表") == null ? null : GromaValues.decode(args.get("会话记录列表"), ctx)), s(args, "会话数据"));
            }
            case "ent:Ne04mUfbnKpBEjTlARK" -> {
                return new FileServiceFileInitProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), (FileInfoEntity) (args == null || args.get("文件信息") == null ? null : GromaValues.decode(args.get("文件信息"), ctx)), s(args, "错误信息"));
            }
            case "ent:OVrUDhb8B63U2R7pAHc" -> {
                return new GisDiTuServiceSheZhiYaoSuShanShuoXiaoGuoProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "标识"), s(args, "主题"), d(args, "步长"), d(args, "最大透明度"), s(args, "颜色"), d(args, "时间"));
            }
            default -> { return null; }
        }
    }

    /**
     * 过程任务构造分片 4（16 条）
     */
    private static GromaProcessTask newTaskShard4(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "ent:PMH0PRDS5GljpsOF6fj" -> {
                return new GisDiTuServiceQingKongSceneProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "主题"));
            }
            case "ent:QJsYCzHU5eiWKjxYiqr" -> {
                return new AgentServiceLieChuAvailableAgentProcessTask(ctx, (AgentfwEntity) host, (List<Agentlb3Entity>) (args == null || args.get("agent列表") == null ? null : GromaValues.decode(args.get("agent列表"), ctx)));
            }
            case "ent:QQS0PWO1q0NBAZDEg6b" -> {
                return new GisDiTuServiceDiTuDongHuaKongZhiProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "控制类型"));
            }
            case "ent:QXZ1EWiH1Xamwgh1hEA" -> {
                return new InfoHubAgentServiceCreateHuiHuaProcessTask(ctx, (XhagentfwEntity) host, s(args, "agent名称"), s(args, "工作路径"), s(args, "sessionId"), s(args, "状态"), s(args, "时间戳"));
            }
            case "ent:Qh4KzNCU3iZgEbZQG6p" -> {
                return new InfoHubAgentServiceCreateHuiHuaProcessTask2(ctx, (Xhagentfw2Entity) host, s(args, "agent名称"), s(args, "工作路径"), s(args, "sessionId"), s(args, "状态"), s(args, "时间戳"));
            }
            case "ent:R4yssk5cauVoZXGtqkM" -> {
                return new FileServiceReadFileLineByLineProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), l(args, "批次号"), s(args, "文件内容"));
            }
            case "ent:T1AeolPYr3x0aly1Bx0" -> {
                return new GisDiTuServiceKongZhiTuCengShuProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "主题"), s(args, "是否显示"));
            }
            case "ent:U5LBQc1EkEarJ9G0Ax1" -> {
                return new AgentServiceCreateHuiHuaProcessTask(ctx, (AgentfwEntity) host, s(args, "agent名称"), s(args, "sessionId"), s(args, "工作路径"), s(args, "状态"), s(args, "时间戳"));
            }
            case "ent:UIldc3bQC7D4w3VRGda" -> {
                return new GisDiTuServiceYiChuTuCengHeObjectProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "图层"), s(args, "主题"));
            }
            case "ent:UWZHPC5VngSnMdV3mRz" -> {
                return new AgentServiceFetchHuiHuaXiangQingProcessTask(ctx, (AgentfwEntity) host, s(args, "会话id"), s(args, "工作路径"), s(args, "上次活跃时间"), s(args, "agent名称"), s(args, "创建时间"));
            }
            case "ent:VBueTjXkPFZsI9kyxvN" -> {
                return new GisDiTuServiceDiTuShangYiChuObjectProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "标识"), s(args, "主题"));
            }
            case "ent:VQqMpq3XBQ6jtkxZR47" -> {
                return new AgentServiceResponseQuanXianQingQiuProcessTask(ctx, (AgentfwEntity) host, s(args, "会话id"), s(args, "决定(allow/deny)"), s(args, "请求id"), s(args, "原因"), b(args, "结果"));
            }
            case "ent:VRI8LuKclLkz5wsmKka" -> {
                return new InfoHubAgentServiceResponseQuanXianQingQiuProcessTask2(ctx, (Xhagentfw2Entity) host, s(args, "会话id"), s(args, "请求id"), s(args, "原因"), s(args, "决定(allow/deny)"), b(args, "结果"));
            }
            case "ent:VfsS67OpTZqqqvik1yP" -> {
                return new InfoHubAgentServiceZhongZhiCurrentXiaoXiProcessTask2(ctx, (XhagentfwEntity) host, s(args, "会话id"), b(args, "是否成功"));
            }
            case "ent:Vr9Fc18cQwCWaDaCHfH" -> {
                return new GisDiTuServiceUpdateYaoSuYangShiProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "是否贴地"), s(args, "图形类型"), d(args, "透明度"), s(args, "标识"), s(args, "主题"), s(args, "颜色"));
            }
            case "ent:Xd9HNb3GDD6iHzBnyyr" -> {
                return new GisDiTuServiceChuShiHuaTimeZhouProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "结束时间"), s(args, "开始时间"));
            }
            default -> { return null; }
        }
    }

    /**
     * 过程任务构造分片 5（16 条）
     */
    private static GromaProcessTask newTaskShard5(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "ent:ZeCj00JtrYEsei04BFW" -> {
                return new AgentServiceFaSongXiaoXiProcessTask(ctx, (AgentfwEntity) host, s(args, "请求文字"), s(args, "数据类型"), s(args, "工具输入"), s(args, "会话id"), s(args, "请求id"), s(args, "工具描述"), s(args, "停止原因"), l(args, "批次号"), s(args, "内容"), s(args, "工具"), s(args, "工具使用id"), b(args, "是否错误"));
            }
            case "ent:bWzvL4FCsCHoM1uPSvF" -> {
                return new InfoHubAgentServiceFaSongXiaoXiProcessTask(ctx, (Xhagentfw2Entity) host, s(args, "请求文字"), s(args, "会话id"), s(args, "工具描述"), s(args, "数据类型"), b(args, "是否错误"), s(args, "请求id"), s(args, "内容"), l(args, "批次号"), s(args, "停止原因"), s(args, "工具使用id"), s(args, "工具输入"), s(args, "工具"));
            }
            case "ent:bd0iFaB2smnrylwXXeZ" -> {
                return new GisDiTuServiceDanGeObjectShangTuProcessTask(ctx, (GisDiTuServiceEntity) host, (DiTuZhanShiObjectReadOnly) (args == null || args.get("地图展示对象") == null ? null : GromaValues.decode(args.get("地图展示对象"), ctx)));
            }
            case "ent:c0a7cc15e6a24260bb279d544e828854" -> {
                return new JieXiResultFetchCountProcessTask(ctx, s(args, "查询结果"), s(args, "数量"));
            }
            case "ent:d8vwUXZE4jxdD6hzWoT" -> {
                return new GisDiTuServiceDuoObjectShangTuProcessTask(ctx, (GisDiTuServiceEntity) host, (List<DiTuZhanShiObjectEntity>) (args == null || args.get("地图展示对象") == null ? null : GromaValues.decode(args.get("地图展示对象"), ctx)));
            }
            case "ent:ewCDQksodRRI02RURSE" -> {
                return new GisDiTuServiceTianJiaDanGeYaoSuDaoDiTuShangProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "单个要素信息"));
            }
            case "ent:gBPVZldR074eRLxD61W" -> {
                return new InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask2(ctx, (Xhagentfw2Entity) host, s(args, "会话id"), s(args, "创建时间"), s(args, "工作路径"), s(args, "agent名称"), s(args, "上次活跃时间"));
            }
            case "ent:gzjhBwbg80OOwIjFPWt" -> {
                return new WaiWangDaMoXingServiceDaMoXingWenDaProcessTask(ctx, (WaiWangDaMoXingServiceEntity) host, s(args, "使用模型"), l(args, "批次号"), s(args, "使用流返回数据"), (List<WenTiListEntity>) (args == null || args.get("问题列表") == null ? null : GromaValues.decode(args.get("问题列表"), ctx)), (List<ResultInfoQingDanEntity>) (args == null || args.get("结果信息清单") == null ? null : GromaValues.decode(args.get("结果信息清单"), ctx)));
            }
            case "ent:i1MYyx6mcDo1y6VAQJS" -> {
                return new InfoHubAgentServiceLieChuHuoYueHuiHuaProcessTask2(ctx, (Xhagentfw2Entity) host, (List<Sessionlb2Entity>) (args == null || args.get("session列表") == null ? null : GromaValues.decode(args.get("session列表"), ctx)));
            }
            case "ent:jKcxdyhDaxyJkn3hu9n" -> {
                return new GisDiTuServiceDiTuChengXianProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "地理信息"));
            }
            case "ent:ngFBq8qkGGHEivVx96u" -> {
                return new AgentServiceZhongZhiCurrentXiaoXiProcessTask(ctx, (AgentfwEntity) host, s(args, "会话id"), b(args, "是否成功"));
            }
            case "ent:nnaBLCjBhB00ixxnWVT" -> {
                return new InfoHubAgentServiceEndHuiHuaProcessTask(ctx, (XhagentfwEntity) host, s(args, "会话id"));
            }
            case "ent:pupDfGYUz1cVAGwR98y" -> {
                return new InfoHubAgentServiceLieChuAvailableAgentProcessTask2(ctx, (XhagentfwEntity) host, (List<AgentlbEntity>) (args == null || args.get("agent列表") == null ? null : GromaValues.decode(args.get("agent列表"), ctx)));
            }
            case "ent:rJaDutEkN44oYKuki55" -> {
                return new GisDiTuServiceUpdateYaoSuDanChuMianBanHtmlProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "标识"), s(args, "要素信息"), s(args, "主题"));
            }
            case "ent:rxdnGDCWlbpOGBwd3RG" -> {
                return new FileServiceFileExistsProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否存在"), b(args, "是否成功"));
            }
            case "ent:s3LpgyQo3WWIgNGqriq" -> {
                return new InfoHubAgentServiceEndHuiHuaProcessTask2(ctx, (Xhagentfw2Entity) host, s(args, "会话id"));
            }
            default -> { return null; }
        }
    }

    /**
     * 过程任务构造分片 6（4 条）
     */
    private static GromaProcessTask newTaskShard6(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "ent:ttwm5mPpqtRbggbO12j" -> {
                return new InfoHubAgentServiceJianKangJianChaProcessTask2(ctx, (XhagentfwEntity) host, s(args, "时间戳"), s(args, "状态"), s(args, "状态"));
            }
            case "ent:ubmhhAoQVtHwWA4gM1h" -> {
                return new AgentServiceJianKangJianChaProcessTask(ctx, (AgentfwEntity) host, s(args, "时间戳"), s(args, "状态"));
            }
            case "ent:wFrF49J9jH9mlSxAZAL" -> {
                return new InfoHubAgentServiceFaSongXiaoXiProcessTask2(ctx, (XhagentfwEntity) host, s(args, "请求文字"), s(args, "会话id"), s(args, "工具描述"), s(args, "数据类型"), b(args, "是否错误"), s(args, "请求id"), s(args, "内容"), l(args, "批次号"), s(args, "停止原因"), s(args, "工具使用id"), s(args, "工具输入"), s(args, "工具"));
            }
            case "ent:xfOgJxPRy8mUxortBwW" -> {
                return new GisDiTuServiceSheZhiYaoSuBaoZhaXiaoGuoProcessTask(ctx, (GisDiTuServiceEntity) host, d(args, "缩放"), s(args, "图片"), s(args, "开始时间"), d(args, "持续时间"), s(args, "标识"), s(args, "主题"));
            }
            default -> { return null; }
        }
    }

    /**
     * 按过程定义键新建过程任务（未注册的键返回 null）
     */
    public static GromaProcessTask newTask(String defKey, GromaWorldContext ctx, BaseSimEntity host,
            Map<String, Object> args) {
        GromaProcessTask t0 = newTaskShard0(defKey, ctx, host, args);
        if (t0 != null) {
            return t0;
        }
        GromaProcessTask t1 = newTaskShard1(defKey, ctx, host, args);
        if (t1 != null) {
            return t1;
        }
        GromaProcessTask t2 = newTaskShard2(defKey, ctx, host, args);
        if (t2 != null) {
            return t2;
        }
        GromaProcessTask t3 = newTaskShard3(defKey, ctx, host, args);
        if (t3 != null) {
            return t3;
        }
        GromaProcessTask t4 = newTaskShard4(defKey, ctx, host, args);
        if (t4 != null) {
            return t4;
        }
        GromaProcessTask t5 = newTaskShard5(defKey, ctx, host, args);
        if (t5 != null) {
            return t5;
        }
        GromaProcessTask t6 = newTaskShard6(defKey, ctx, host, args);
        if (t6 != null) {
            return t6;
        }
        return null;
    }

    private static double d(Map<String, Object> args, String zh) {
        return args == null || args.get(zh) == null ? 0.0D : GromaValues.toDouble(args.get(zh));
    }

    private static long l(Map<String, Object> args, String zh) {
        return args == null || args.get(zh) == null ? 0L : GromaValues.toLong(args.get(zh));
    }

    private static boolean b(Map<String, Object> args, String zh) {
        return args != null && args.get(zh) != null && GromaValues.toBoolean(args.get(zh));
    }

    private static String s(Map<String, Object> args, String zh) {
        return args == null ? null : GromaValues.toText(args.get(zh));
    }
}
