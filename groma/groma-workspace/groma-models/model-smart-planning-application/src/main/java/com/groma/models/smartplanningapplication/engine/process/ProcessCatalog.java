package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.AgentfwEntity;
import com.groma.models.smartplanningapplication.model.entity.AgentlbEntity;
import com.groma.models.smartplanningapplication.model.entity.CombatIntentAnalyzeAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.DiTuZhanShiObjectEntity;
import com.groma.models.smartplanningapplication.model.entity.FileInfoEntity;
import com.groma.models.smartplanningapplication.model.entity.FileServiceEntity;
import com.groma.models.smartplanningapplication.model.entity.FileTypeEntity;
import com.groma.models.smartplanningapplication.model.entity.GisDiTuServiceEntity;
import com.groma.models.smartplanningapplication.model.entity.ScenarioConfigGenerateAgentEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionlbEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningAppSceneEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import com.groma.models.smartplanningapplication.model.entity.api.DiTuZhanShiObjectReadOnly;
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
        return List.of(new GromaModuleRuntime.ProcessDescriptor("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3", "ae6ce890734549a29aa10b5b358bab99", "判断文件是否存在", "FileType", "文件类型", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_098e0e35b31149b1bef22e1542d5e836", "c1cd44f6445740bf98e7d5e528e62bc3", "获取作战意图及情报信息", "SmartPlanningAppScene", "智能筹划应用场景", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_218a29d6cd004955b234ad6b1bafc7b6", "4da6a71b5a2943d887fd9249ef48d05c", "判断是否为空文件", "FileType", "文件类型", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_25ccd121ed1c42a7a52713bd7b2444a6", "9980b64197834cdc9df48233c2d08d7c", "展示作战计划", "SmartPlanningSituationMap", "智能筹划态势地图", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_47ebdb7717294585af1ddde5d1f06a23", "c75fabb235f646dabd40b0161e54438f", "初始化作战计划", "SmartPlanningSituationMap", "智能筹划态势地图", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_49130369d486494e80d32e493a7fec18", "1c4a8f0fdc0d45d3830022092e4894f7", "进入会话生成状态", "SessionRecordManager", "会话记录管理", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_4a83da89361a47bd80c375671992e3a9", "1519c5a6cbe7440fb8d85d351506fec5", "更新会话过程内容", "SessionRecordManager", "会话记录管理", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_5c8cf405133443d59650df66e7411300", "cba0ec0d3c094d57814ce6d258d3188a", "根据计划标识查询时刻", "SmartPlanningSituationMap", "智能筹划态势地图", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_659efee68fd74a0a86fa968e044a59aa", "bf6717304c85425eb4e697d24ab6d95a", "文件初始化", "FileType", "文件类型", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_80233ba35326427aa7886a6ec6051604", "615b216a7eba490a90e986eeae52eea9", "读取文本内容", "FileType", "文件类型", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_99f1c9152d144fc29680623f4a9928ad", "b78c46f2cc964d1ebcfcf4ba9d25f8af", "完成会话记录", "SessionRecordManager", "会话记录管理", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_9ce650d93ced4e4cb87135a46b3b0135", "e0e0a1b5ead840a9a0b3442468bbc4a8", "保存作战计划数据", "", "独立过程", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_QpMddt64lf9nq5ocW8e", "3KzRbQVjm5pJADHZbue", "发起智能筹划会话", "SmartPlanningAppScene", "智能筹划应用场景", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_SQ1zjnPyPr9sSJUi3Jo", "GFrbZ5S88IaxcXiB7iw", "生成作战计划", "CombatPlanGenerateAgent", "作战计划生成智能体", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_bf75a7f6b5cd44458e48783b2f41de66", "f1126840f313409f97e57c85cf3ea5ba", "初始化地图", "SmartPlanningSituationMap", "智能筹划态势地图", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_c6c98d45064d47f5b186fc0b5724569c", "269d375072c6425bac37ccfbdf62e29a", "根据计划标识查询航线", "SmartPlanningSituationMap", "智能筹划态势地图", "瞬时算子", false, ""));
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard1() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("dv:designView_d7aad8c1512b4d44ac1ac2134f6d5bdd", "890d8497b7514b23ac97960308f72d79", "保存作战数据", "CombatPlanGenerateAgent", "作战计划生成智能体", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_f3cea3408673443a82ccb55a198dc375", "53ec3166e3364456ae0d829e17171745", "作战计划上图", "SmartPlanningSituationMap", "智能筹划态势地图", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_fb878ed350e7446d8b1c61f3085adc5d", "97168cec377e44a09bb3a13402c8e441", "创建会话记录", "SessionRecordManager", "会话记录管理", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_l3jOsN5UyZboKvv4CEn", "YzjlbNNR3MJuuOext8I", "智能生成想定配置", "ScenarioConfigGenerateAgent", "想定配置生成智能体", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_sStKqPkGbf4cJ21HM2Y", "CtlGDPMSyLoYo7ljKpc", "分析作战意图", "CombatIntentAnalyzeAgent", "作战意图分析智能体", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:269dca64d8b04b2daa6597bf50d478b2", "269dca64d8b04b2daa6597bf50d478b2", "过滤数据类型", "ScenarioConfigGenerateAgent", "想定配置生成智能体", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:3UULlXsUgqgKXOiinlG", "3UULlXsUgqgKXOiinlG", "读取文本内容", "FileService", "文件服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:5f20d7e186a1495ba9e88b22798a60bb", "5f20d7e186a1495ba9e88b22798a60bb", "创建一个会话记录", "SessionRecordManager", "会话记录管理", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:6hAPQC0t1vsWD9ejqeV", "6hAPQC0t1vsWD9ejqeV", "更新要素面板", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:7181cfbba0994e38b1aae0e2b329eeba", "7181cfbba0994e38b1aae0e2b329eeba", "非空判断", "CombatPlanGenerateAgent", "作战计划生成智能体", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:7C0bxcDfdgUwxNIYDtT", "7C0bxcDfdgUwxNIYDtT", "初始化地图场景", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:Et6agC23COkJj06kUMt", "Et6agC23COkJj06kUMt", "过滤数据类型", "CombatIntentAnalyzeAgent", "作战意图分析智能体", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:GLP6T2qCmkI1SGEAIyd", "GLP6T2qCmkI1SGEAIyd", "结束会话", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:IeK32FL7HMYxvSd4PnP", "IeK32FL7HMYxvSd4PnP", "判断文件是否为空", "FileService", "文件服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:JQk3dCcQqbbCbtFG74s", "JQk3dCcQqbbCbtFG74s", "列出活跃会话", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:KgcFJsXXKA7d9PJ52hq", "KgcFJsXXKA7d9PJ52hq", "更新地图对象位置JSON", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""));
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard2() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("ent:Ly7TliEA6etBwHGJs2F", "Ly7TliEA6etBwHGJs2F", "停止要素移动", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:Ne04mUfbnKpBEjTlARK", "Ne04mUfbnKpBEjTlARK", "文件初始化", "FileService", "文件服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:OVrUDhb8B63U2R7pAHc", "OVrUDhb8B63U2R7pAHc", "设置要素闪烁效果", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:PMH0PRDS5GljpsOF6fj", "PMH0PRDS5GljpsOF6fj", "清空场景", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:QJsYCzHU5eiWKjxYiqr", "QJsYCzHU5eiWKjxYiqr", "列出可用agent", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:QQS0PWO1q0NBAZDEg6b", "QQS0PWO1q0NBAZDEg6b", "地图动画控制", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:R4yssk5cauVoZXGtqkM", "R4yssk5cauVoZXGtqkM", "逐行读取文件内容", "FileService", "文件服务", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:T1AeolPYr3x0aly1Bx0", "T1AeolPYr3x0aly1Bx0", "控制图层树", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:U5LBQc1EkEarJ9G0Ax1", "U5LBQc1EkEarJ9G0Ax1", "创建会话", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:UIldc3bQC7D4w3VRGda", "UIldc3bQC7D4w3VRGda", "移除图层和对象", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:UWZHPC5VngSnMdV3mRz", "UWZHPC5VngSnMdV3mRz", "获取会话详情", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:VBueTjXkPFZsI9kyxvN", "VBueTjXkPFZsI9kyxvN", "地图上移除对象", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:VQqMpq3XBQ6jtkxZR47", "VQqMpq3XBQ6jtkxZR47", "响应权限请求", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:Vr9Fc18cQwCWaDaCHfH", "Vr9Fc18cQwCWaDaCHfH", "更新要素样式", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:Xd9HNb3GDD6iHzBnyyr", "Xd9HNb3GDD6iHzBnyyr", "初始化时间轴", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:ZeCj00JtrYEsei04BFW", "ZeCj00JtrYEsei04BFW", "发送消息", "Agentfw", "agent服务", "耗时过程", true, ""));
    }

    /**
     * 过程描述符分片（14 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard3() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("ent:b094d31f83d44a2886a714bd999e414e", "b094d31f83d44a2886a714bd999e414e", "航路规划与同步到达算法", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:b2ebdc49f50d405c9f7eb7fabc64425a", "b2ebdc49f50d405c9f7eb7fabc64425a", "生成会话数据", "SessionRecordManager", "会话记录管理", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:bIk0sJhqlVDRdOdjGGT", "bIk0sJhqlVDRdOdjGGT", "过滤数据类型", "CombatPlanGenerateAgent", "作战计划生成智能体", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:bd0iFaB2smnrylwXXeZ", "bd0iFaB2smnrylwXXeZ", "单个对象上图", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:bd5cff1ad4844665baacf62e59c5d4b4", "bd5cff1ad4844665baacf62e59c5d4b4", "非空判断", "ScenarioConfigGenerateAgent", "想定配置生成智能体", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:d8vwUXZE4jxdD6hzWoT", "d8vwUXZE4jxdD6hzWoT", "多对象上图", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:e1ba4f783dc042a0b11c8731a1b67cc4", "e1ba4f783dc042a0b11c8731a1b67cc4", "非空判断", "CombatIntentAnalyzeAgent", "作战意图分析智能体", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:ewCDQksodRRI02RURSE", "ewCDQksodRRI02RURSE", "添加单个要素到地图上", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:jKcxdyhDaxyJkn3hu9n", "jKcxdyhDaxyJkn3hu9n", "地图呈现", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:ngFBq8qkGGHEivVx96u", "ngFBq8qkGGHEivVx96u", "中止当前消息", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:rJaDutEkN44oYKuki55", "rJaDutEkN44oYKuki55", "更新要素弹出面板Html", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:rxdnGDCWlbpOGBwd3RG", "rxdnGDCWlbpOGBwd3RG", "判断文件是否存在", "FileService", "文件服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:ubmhhAoQVtHwWA4gM1h", "ubmhhAoQVtHwWA4gM1h", "健康检查", "Agentfw", "agent服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:xfOgJxPRy8mUxortBwW", "xfOgJxPRy8mUxortBwW", "设置要素爆炸效果", "GisDiTuService", "GIS地图服务", "瞬时算子", false, ""));
    }

    /**
     * 类型描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> typeDescriptorShard0() {
        return List.of(new GromaModuleRuntime.TypeDescriptor("SessionRecordManager", "会话记录管理", "0effeb2c4c6743fab5ddc2c605e99bd8", List.of(new GromaMemberMeta("1afcce5747e0485f870bfb3241023b5a", "会话记录列表", "sessionRecordList", "LIST", "java.util.List<com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity>", ""), new GromaMemberMeta("288f6b8cbc684a5991a6c3572bc5c6d4", "会话数据", "huiHuaShuJu", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("CombatPlanGenerateAgent", "作战计划生成智能体", "1vdnTrvC00DtCevXlXo", List.of()), new GromaModuleRuntime.TypeDescriptor("GeoRoute", "地理路线", "3e8a3fd5eea84ed5a3a97e97cfbf8b21", List.of(new GromaMemberMeta("d8c2a35176844ee2b88e141d1630fdc2", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.smartplanningapplication.model.entity.GeoPointEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("AreaYangShi", "区域样式", "4WJEjNAt95ny43H5Awm", List.of(new GromaMemberMeta("0lo8Sk0xWvsdPOkb1DG", "是否填充", "tianChong", "BASE", "boolean", ""), new GromaMemberMeta("Ioa6NTq67GuBwvcbQnh", "填充颜色", "tianChongYanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("HYZhhGdNnjsRZKGWakA", "填充透明度", "tianChongTouMingDu", "BASE", "double", ""), new GromaMemberMeta("7vh9NkOofPkvy5Vzfx1", "材质类型", "caiZhiType", "BASE", "java.lang.String", ""), new GromaMemberMeta("aRHAYgQ7QyHI4n5NVWJ", "是否显示边框", "xianShiBianKuang", "BASE", "boolean", ""), new GromaMemberMeta("mhWn5MnYGzTixznJJFC", "边框颜色", "bianKuangYanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("r8hz4iGTF8g5NAKoSMY", "边框宽度", "bianKuangWidth", "BASE", "double", ""), new GromaMemberMeta("LiyYaN9tdOTBYReawsp", "边框透明度", "bianKuangTouMingDu", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("AreaDian", "区域点", "4ajtHVEE0Fmo8J0H3sp", List.of(new GromaMemberMeta("BJaGl6JXifaNz8n6wPO", "区域名称", "areaName", "BASE", "java.lang.String", ""), new GromaMemberMeta("0QJoX4Ll2aQM2ggHRkC", "区域点名称", "areaDianName", "BASE", "java.lang.String", ""), new GromaMemberMeta("vm9gVZIMwzKWPhBx2oH", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("loF99iUeyFJi3A28nku", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("XJLpvC6kJWQs1rYvJch", "高度", "height", "BASE", "java.lang.String", ""), new GromaMemberMeta("j4EEZaYEldP31J6qO8o", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("fRSwIofF5pJruIAUv2K", "所属航线标识", "suoShuHangXianIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("ADciYsiFTrZBYBOz0vE", "所属单元标识", "suoShuDanYuanIdentifier", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("FileType", "文件类型", "53fc8e5ecfa54f1ba763324fcc8ff234", List.of(new GromaMemberMeta("abc7c313392342d8bb2f1a44ef593248", "路径", "path", "BASE", "java.lang.String", ""), new GromaMemberMeta("f4b4b5db6ed34dab888b16dd765d6e1d", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("cac814e0b36746918e3fc1417d61a2b9", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("bda2971e273d43348520736daa19043f", "大小", "size", "BASE", "double", ""), new GromaMemberMeta("8bf20fa960b54e8c9fd6447f3b56a3aa", "创建时间", "createTime", "BASE", "long", ""), new GromaMemberMeta("a866e42f8fda44218b66fd816ea74285", "修改时间", "modifyTime", "BASE", "long", ""), new GromaMemberMeta("60d738e97a4e475ca0fac8ded93eb673", "哈希值", "hashValue", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("GeoRegion", "地理区域", "6a9f3429d638424c85ed1b7eb01d81b8", List.of(new GromaMemberMeta("9a2ff5616c184ce68b0c3c5eb5480da5", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.smartplanningapplication.model.entity.GeoPointEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("DiTuZhanShiObject", "地图展示对象", "8ESQFyP8tH40MToOBkp", List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("HangXianDian", "航线点", "8cnxRJYoAqrnZuCsBZ2", List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("GWpyFGdhF1JhYxocGQp", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("cQ90F2dmWp2ZP6efLd9", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("7VWxkQW6oHsOc9kAxWd", "高度", "height", "BASE", "java.lang.String", ""), new GromaMemberMeta("ng1w2Gtk3slsIO9Sdf5", "所属单元标识", "suoShuDanYuanIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("Oyvi198FTspu3ZuWoeT", "所属航线标识", "suoShuHangXianIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("zeIDlz5NfCJkSIi6A9f", "序号", "index", "BASE", "java.lang.String", ""), new GromaMemberMeta("mtz6TPkgFGb0frRQbLA", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("BWkQN4MQ4HaLDvGAj4J", "阵营标识", "zhenYingIdentifier", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("SmartPlanningSituationMap", "智能筹划态势地图", "901fc6ae6e2d4316bef91d3b9a72e364", List.of(new GromaMemberMeta("dd82c87b63ae4aecb64471cb4c08bda6", "筹划地图", "chouHuaDiTu", "REF", "com.groma.models.smartplanningapplication.model.entity.GisDiTuServiceEntity", ""), new GromaMemberMeta("66d45af3eea34f698f4fcc5b873dabc8", "态势设施单元", "taiShiSheShiDanYuan", "LIST", "java.util.List<com.groma.models.smartplanningapplication.model.entity.SheShiDanYuanEntity>", ""), new GromaMemberMeta("d8926dad81ce475c878e3efb0beff420", "作战时刻", "zuoZhanTime", "LIST", "java.util.List<com.groma.models.smartplanningapplication.model.entity.ZuoZhanTimeEntity>", ""), new GromaMemberMeta("db30fecf275d41118279c12b75e0c1b3", "航线点", "hangXianDian", "LIST", "java.util.List<com.groma.models.smartplanningapplication.model.entity.HangXianDianEntity>", ""), new GromaMemberMeta("84b81a3952c44a39ae2c856b75a97c3c", "作战计划", "combatPlan", "LIST", "java.util.List<com.groma.models.smartplanningapplication.model.entity.CombatPlanEntity>", ""), new GromaMemberMeta("1252ac5bffbe4e3b906206ca36906542", "指定作战计划标识", "zhiDingCombatPlanIdentifier", "BASE", "long", ""))), new GromaModuleRuntime.TypeDescriptor("TargetDian", "目标点", "AlLxo3iAVVKLlmyj5Uu", List.of(new GromaMemberMeta("2PADqXsYajzYeQSMPet", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("Zyrwdb0mjFTs5mSjV9m", "阵营", "zhenYing", "BASE", "java.lang.String", ""), new GromaMemberMeta("euoaxIcc4gGL5Itbknr", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("NiaWXdS0Dv2mNbHgxgz", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("LtkY7mnMZU4jBmFJItc", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("GSSVcSbQQbAF3lICSm2", "高度", "height", "BASE", "java.lang.String", ""), new GromaMemberMeta("UfoKYwBdiABMmgxliel", "速度", "speed", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("ScenarioConfigGenerateAgent", "想定配置生成智能体", "DU2rsnXC44GZfqegJXF", List.of()), new GromaModuleRuntime.TypeDescriptor("FileService", "文件服务", "GtRoliXRxTpIg4tV7le", List.of()), new GromaModuleRuntime.TypeDescriptor("ZuoZhanTime", "作战时刻", "HUrlZaOGZ1AtGYAZwxJ", List.of(new GromaMemberMeta("NAyLSEs2efooM3POmbs", "阶段", "stage", "BASE", "java.lang.String", ""), new GromaMemberMeta("bmS11jAONfOWEqhA1VU", "开始时间", "startTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("0Mo58oED3p6w3z1aemc", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("2YYNRFjsSn1lZ9LMl3H", "结束时间", "endTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("iPrSU1uY4t7FqYFUhRv", "时间单位", "timeDanWei", "BASE", "java.lang.String", ""), new GromaMemberMeta("3uSOiQbf3pCLxpXypN6", "地域", "diYu", "BASE", "java.lang.String", ""), new GromaMemberMeta("K0wIuTyLIErrIMoVHeZ", "任务名称", "taskName", "BASE", "java.lang.String", ""), new GromaMemberMeta("4w6x536iGu6r3uDPlNd", "完成标志", "wanChengBiaoZhi", "BASE", "java.lang.String", ""), new GromaMemberMeta("kfeiELeEjgbRoFFe1C1", "阵营标识", "zhenYingIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("h42lEWhTk6AXVAB2dbi", "任务执行主体", "taskExecuteZhuTi", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("BanSuiInfo", "伴随信息", "JicY7CLCDewuo4rpTlx", List.of(new GromaMemberMeta("Rff8uTJbTuLa6NNZSy7", "HTML页面", "htmlYeMian", "BASE", "java.lang.String", ""), new GromaMemberMeta("rrLm6SMrmMtnd42Ct7D", "X偏移量", "xPianYiLiang", "BASE", "double", ""), new GromaMemberMeta("9DJeZPtBjA1whuYy6AF", "Y偏移量", "yPianYiLiang", "BASE", "double", ""), new GromaMemberMeta("h3bA41cmlGhrp9ag0Pf", "是否显示关闭按钮", "xianShiGuanBiAnNiu", "BASE", "boolean", ""), new GromaMemberMeta("QJCYMXi7AHiOVwukndU", "是否自动关闭", "ziDongGuanBi", "BASE", "boolean", ""), new GromaMemberMeta("9nbA6lNKXgpAKKaLbCt", "自动关闭时间", "ziDongGuanBiTime", "BASE", "long", ""), new GromaMemberMeta("7ltiSLRFIkzxtW0uzTQ", "是否失去焦点时关闭", "shiQuJiaoDianShiGuanBi", "BASE", "boolean", ""), new GromaMemberMeta("84Eok0ks1VnnchWUVoR", "是否切换显示", "qieHuanXianShi", "BASE", "boolean", ""))), new GromaModuleRuntime.TypeDescriptor("SheShiDanYuan", "设施单元", "Jlo689wO8eB4aboS9p7", List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("aGR2BzvpbGdtvDsXjvG", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("iPKFNPKjpODekwR0Q6o", "阵营", "zhenYing", "BASE", "java.lang.String", ""), new GromaMemberMeta("rCWaWzLVWEh9pezCMOn", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("mxbxPbgflTM1xhEtKDZ", "数量", "count", "BASE", "java.lang.String", ""), new GromaMemberMeta("hriWGVJxnHOcZjll88i", "所属单元信息", "suoShuDanYuanInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("fX1fkFcpqG1ahcCaUJG", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("O3S9ob0mwxsrmgYD8ID", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("4JO2aM0J0MGuMnV5yBu", "实例名称", "shiLiName", "BASE", "java.lang.String", ""))));
    }

    /**
     * 类型描述符分片（15 条）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> typeDescriptorShard1() {
        return List.of(new GromaModuleRuntime.TypeDescriptor("GisDiTuService", "GIS地图服务", "MIz9UPSuCSv4TwQIcN0", List.of()), new GromaModuleRuntime.TypeDescriptor("Agentfw", "agent服务", "MRYfaT6FHy262qpKXk0", List.of()), new GromaModuleRuntime.TypeDescriptor("FeiJiDanYuan", "飞机单元", "S7R4xhNIoKVyaSZKvBt", List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("m5XQYxmqAN6zB2iiLhW", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("hv3Tp5L7teTmUbum6Wn", "阵营", "zhenYing", "BASE", "java.lang.String", ""), new GromaMemberMeta("2LlzvYQKDB8jnJt7oCd", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("cTu2TONJ7U0ipvIrFWd", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("yPzUwpRQWMEZpRvEuHd", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("PEsekpQLLJ6a0RfJ1rF", "数量", "count", "BASE", "java.lang.String", ""), new GromaMemberMeta("pTbLOJSIDvMbGW3NEnK", "所属单元信息", "suoShuDanYuanInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("gAchWxilvuoZ5Vki5fR", "实例名称", "shiLiName", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("DiTuDanYuan", "地图单元", "UId7wExu7X7PbDtUHps", List.of(new GromaMemberMeta("xMGVFoy1BgRxMxeaERD", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("9EgJ6KAIUE7jtZ8vBKM", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("cnrpSYomJoHxAmLxXbc", "高度", "height", "BASE", "java.lang.String", ""), new GromaMemberMeta("brIVjSVVzHvqIOEu05e", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("CQ6tEpp51ConA9NDspe", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("42D09V6uMLimxnxpZAV", "标识", "identifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("gQagAu8eJnWSQpc2sW7", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("jtPf4rr2IhMQLX48wAA", "阵营标识", "zhenYingIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("0bzskQROQK6prSPomkW", "数量", "count", "BASE", "java.lang.String", ""), new GromaMemberMeta("90T3coY91ARegM8GmRe", "所属编组", "suoShuBianGroup", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("SessionRecord", "会话记录", "c30d6bb0ae134452a4091c039b77d66f", List.of(new GromaMemberMeta("6db8d39d7dba435db58c30a0efa5d795", "会话标识", "huiHuaIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("35c882f630934184b757c07ee58bf831", "提交内容", "tiJiaoContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("55516bf05e8543f59c5f4015527bc109", "会话状态", "huiHuaState", "BASE", "java.lang.String", ""), new GromaMemberMeta("4c77be6cedca4322a0ce839509947928", "生成过程内容", "generateProcedureContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("331e9f03b5f047b9beb582e0348c7e7e", "生成结果内容", "generateResultContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("54aa4afdd2e34ff5b15fcb0a47ed16e5", "错误信息", "errorMessage", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("GeoPoint", "地理点位", "c4998ee1638a4a9ca0029f21d57850d4", List.of(new GromaMemberMeta("c66c8d5f512d410c8667aea645329f8a", "经度", "longitude", "BASE", "double", ""), new GromaMemberMeta("c345363c20924664b8e94fe5188df806", "纬度", "latitude", "BASE", "double", ""), new GromaMemberMeta("138cb6dd6b224361b9fe2a08f0beca74", "高度", "height", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("CombatIntentAnalyzeAgent", "作战意图分析智能体", "dLimNZxy9VdqhZERI3L", List.of()), new GromaModuleRuntime.TypeDescriptor("Sessionlb", "session列表", "e70qSAzrCT8lG80psWy", List.of(new GromaMemberMeta("jwS8zkOjGCZ8DmGWjgO", "创建时间", "createTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("uEcYPALNcnTDbgX5vJV", "会话状态", "huiHuaState", "BASE", "java.lang.String", ""), new GromaMemberMeta("MznqQyTdq529klwlz3l", "agent名称", "agentName", "BASE", "java.lang.String", ""), new GromaMemberMeta("DRfT80TaYkI2GxsvNur", "会话id", "huiHuaId", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("CombatPlan", "作战计划", "gxji978rCb6sjxoMu7n", List.of(new GromaMemberMeta("vPHEHaGB6X8flT00eEm", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("gCrzFZwsdobz3X0BL09", "描述", "miaoShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("DIxoKNDps5skxscQGA4", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("AM0ysODEftJvWAnRvmC", "创建时间", "createTime", "BASE", "long", ""))), new GromaModuleRuntime.TypeDescriptor("FileInfo", "文件信息", "kBqMrvjfh8tkTrIKWEk", List.of(new GromaMemberMeta("Qw90Ju01RwLt1yd5L4G", "创建时间", "createTime", "BASE", "long", ""), new GromaMemberMeta("ULUgi4WDxQKuBMJXuen", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("KAdhc4M6XrYJ6Qwf5Gr", "哈希值", "hashValue", "BASE", "java.lang.String", ""), new GromaMemberMeta("fW746fHkt66FWhN4YM1", "大小", "size", "BASE", "double", ""), new GromaMemberMeta("JxS0RFjhdtbYQPcgLkA", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("qeT9LBbjlW9XrzCmI6S", "修改时间", "modifyTime", "BASE", "long", ""))), new GromaModuleRuntime.TypeDescriptor("RouteYangShi", "路线样式", "lAWMqNLhvAKEta1FT7a", List.of(new GromaMemberMeta("OHRPcHsB2LqZuOWFUn9", "线条类型", "xianTiaoType", "ENUM", "com.groma.models.smartplanningapplication.model.enums.XianTiaoTypeEnum", ""), new GromaMemberMeta("avKPJNci1MsaeEUw9Hg", "颜色", "yanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("kovptnVohBl4NjUsgnD", "间隔颜色", "jianGeYanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("dc0h04kJ7P5cttjjwce", "线条宽度", "xianTiaoWidth", "BASE", "double", ""), new GromaMemberMeta("ESMtRvnUEgZ6ryBKVu5", "透明度", "touMingDu", "BASE", "double", ""), new GromaMemberMeta("sfhHqH9LLo2y5UnD6Yv", "间隔长度", "jianGeLength", "BASE", "double", ""), new GromaMemberMeta("qdQUJdVlBzidQYGgAmO", "模式", "moShi", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("PointYangShi", "点位样式", "pN4v5d1fDqNiVyQAU7D", List.of(new GromaMemberMeta("X3B6gQl3sHZwsEYc1Yi", "图片地址", "tuPianDiZhi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6Gqr5kHAxMgGBCpyuQc", "外观名称", "waiGuanName", "BASE", "java.lang.String", ""), new GromaMemberMeta("4lgY4NLknqkwSZRCZZp", "是否根据图片生成名称", "genJuTuPianGenerateName", "BASE", "boolean", ""), new GromaMemberMeta("hIMYFtnQ5ordpI2uQfl", "颜色", "yanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("RXLoW8WJqstjHvgcmuc", "缩放比例", "suoFangBiLi", "BASE", "double", ""), new GromaMemberMeta("1xMatLwnbSiwLlr6Jvr", "方向角", "directionJiao", "BASE", "double", ""), new GromaMemberMeta("CILJumKXKnPfm6KObRx", "透明度", "touMingDu", "BASE", "double", ""), new GromaMemberMeta("thUgFRvWfflKpt1lUQ7", "是否随距离缩放", "suiDistanceSuoFang", "BASE", "boolean", ""))), new GromaModuleRuntime.TypeDescriptor("Agentlb", "agent列表", "xg9w8p2hlmUXgtWb7AM", List.of(new GromaMemberMeta("8Lg9JPXwKThyjsA3dpd", "支持能力", "zhiChiCapacity", "LIST", "java.util.List<java.lang.String>", ""), new GromaMemberMeta("aCtagUD5J2smjaaCpKU", "是否可用", "available", "BASE", "boolean", ""), new GromaMemberMeta("hn9bgpMRKMb876TO71D", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("b1Eyi0WcwHj2pUv0pY5", "显示名称", "xianShiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("mO7nhn7PW73cfk6ImGd", "默认模型", "moRenMoXing", "BASE", "java.lang.String", ""), new GromaMemberMeta("gPwkzQuIzkoxdmeTACI", "版本", "banBen", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("WaterSurfaceJianTingDanYuan", "水面舰艇单元", "yYq1PENQIneaP2PifXr", List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("q9iTon3aiaEjZDLczc4", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("ZUTAOswjDzArHDRRXQi", "阵营", "zhenYing", "BASE", "java.lang.String", ""), new GromaMemberMeta("WGqEkHFcRwED21e7CJa", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("HnAVwQx1DkOKYhbOz4R", "数量", "count", "BASE", "java.lang.String", ""), new GromaMemberMeta("SQ8qcVQBmNOfysSbt2z", "所属单元信息", "suoShuDanYuanInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("TdFx8jEa8AKjVXq8q1m", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("11P9orB5TBcryJCZAHY", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("ee0kxEJ2x3poTCG5ogC", "实例名称", "shiLiName", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("SmartPlanningAppScene", "智能筹划应用场景", "hC1vBfHTMO5wGNwivnD", List.of(new GromaMemberMeta("h7G2Y99o48YiqoNyHNT", "我方意图", "woFangYiTu", "BASE", "java.lang.String", ""), new GromaMemberMeta("9Nuxg3lgOfTyz26oUMB", "我方可用兵力", "woFangAvailableBingLi", "BASE", "java.lang.String", ""), new GromaMemberMeta("W1Y11iyvhMMwiIWyIzI", "约束", "yueShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("3msLTeQk1yxnrrUDVgQ", "作战意图及情报信息", "combatIntentJiQingBaoInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("JWcMTvljXFWhj19wYfz", "智能筹划会话", "smartPlanningHuiHua", "BASE", "java.lang.String", ""), new GromaMemberMeta("3Kgm6syuRxTdlWwIy4h", "分析作战意图智能体", "analyzeCombatIntentAgent", "REF", "com.groma.models.smartplanningapplication.model.entity.CombatIntentAnalyzeAgentEntity", ""), new GromaMemberMeta("9QIfHczl1M7UwwG1A2S", "想定配置生成过程", "scenarioConfigGenerateProcedure", "BASE", "java.lang.String", ""), new GromaMemberMeta("1aIY5v8TLn4v8QrWb8H", "生成作战计划智能体", "generateCombatPlanAgent", "REF", "com.groma.models.smartplanningapplication.model.entity.CombatPlanGenerateAgentEntity", ""), new GromaMemberMeta("fb59Eq0VfysDAyHx7pO", "生成想定配置智能体", "generateScenarioConfigAgent", "REF", "com.groma.models.smartplanningapplication.model.entity.ScenarioConfigGenerateAgentEntity", ""), new GromaMemberMeta("h5gvzwFOwOkJwSzOrbB", "作战意图分析过程", "combatIntentAnalyzeProcedure", "BASE", "java.lang.String", ""), new GromaMemberMeta("e6lkrm9M9OT9W2KnnxC", "作战计划生成过程", "combatPlanGenerateProcedure", "BASE", "java.lang.String", ""), new GromaMemberMeta("a7ZiSJ531qHP3tAIGGH", "作战意图分析结果", "combatIntentAnalyzeResult", "BASE", "java.lang.String", ""), new GromaMemberMeta("y7qVuehQ5QTOl7AdO6n", "作战计划生成结果", "combatPlanGenerateResult", "BASE", "java.lang.String", ""), new GromaMemberMeta("cGNbwfMx4v4tv141JLa", "想定配置结果", "scenarioConfigResult", "BASE", "java.lang.String", ""), new GromaMemberMeta("rPw2lM2l3GgmPBlScXF", "敌方情报", "diFangQingBao", "BASE", "java.lang.String", ""), new GromaMemberMeta("kvivtEcp3rUKp00mdh0", "作战意图补充内容", "combatIntentBuChongContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("zbSKbkp4NGI89U7w0b7", "作战计划补充内容", "combatPlanBuChongContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("c9371b9f9a2f4a78bb7df696856c7dfe", "想定生成补充内容", "xiangDingGenerateBuChongContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("13f26153bfb3432b88c312b4f1a66da9", "智能筹划态势地图", "smartPlanningSituationMap", "REF", "com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity", ""), new GromaMemberMeta("550b5a96027b4879a9725870c3318723", "会话记录管理", "sessionRecordManager", "REF", "com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity", ""))));
    }

    /**
     * 全量描述符聚合（4 片拼接）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> buildProcesses() {
        List<GromaModuleRuntime.ProcessDescriptor> all = new ArrayList<>();
        all.addAll(processDescriptorShard0());
        all.addAll(processDescriptorShard1());
        all.addAll(processDescriptorShard2());
        all.addAll(processDescriptorShard3());
        return List.copyOf(all);
    }

    /**
     * 全量描述符聚合（2 片拼接）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> buildTypes() {
        List<GromaModuleRuntime.TypeDescriptor> all = new ArrayList<>();
        all.addAll(typeDescriptorShard0());
        all.addAll(typeDescriptorShard1());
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
            case "dv:designView_098e0e35b31149b1bef22e1542d5e836" -> {
                return new SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoProcessTask(ctx, (SmartPlanningAppSceneEntity) host, s(args, "意图"), s(args, "请求文字"), s(args, "约束"), s(args, "兵力"), s(args, "敌方情报"));
            }
            case "dv:designView_218a29d6cd004955b234ad6b1bafc7b6" -> {
                return new FileTypeIsEmptyFileProcessTask(ctx, (FileTypeEntity) host, b(args, "是否为空"));
            }
            case "dv:designView_25ccd121ed1c42a7a52713bd7b2444a6" -> {
                return new SmartPlanningSituationMapZhanShiCombatPlanProcessTask(ctx, (SmartPlanningSituationMapEntity) host);
            }
            case "dv:designView_47ebdb7717294585af1ddde5d1f06a23" -> {
                return new SmartPlanningSituationMapChuShiHuaCombatPlanProcessTask(ctx, (SmartPlanningSituationMapEntity) host);
            }
            case "dv:designView_49130369d486494e80d32e493a7fec18" -> {
                return new SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask(ctx, (SessionRecordManagerEntity) host, (SessionRecordEntity) (args == null || args.get("当前会话记录") == null ? null : GromaValues.decode(args.get("当前会话记录"), ctx)));
            }
            case "dv:designView_4a83da89361a47bd80c375671992e3a9" -> {
                return new SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask(ctx, (SessionRecordManagerEntity) host, (SessionRecordEntity) (args == null || args.get("当前会话记录") == null ? null : GromaValues.decode(args.get("当前会话记录"), ctx)), s(args, "生成过程内容"));
            }
            case "dv:designView_5c8cf405133443d59650df66e7411300" -> {
                return new SmartPlanningSituationMapGenJuPlannedIdentifierChaXunTimeProcessTask(ctx, (SmartPlanningSituationMapEntity) host, s(args, "指定作战计划的计划标识"));
            }
            case "dv:designView_659efee68fd74a0a86fa968e044a59aa" -> {
                return new FileTypeFileInitProcessTask(ctx, (FileTypeEntity) host);
            }
            case "dv:designView_80233ba35326427aa7886a6ec6051604" -> {
                return new FileTypeReadTextContentProcessTask(ctx, (FileTypeEntity) host, s(args, "文件内容"));
            }
            case "dv:designView_99f1c9152d144fc29680623f4a9928ad" -> {
                return new SessionRecordManagerWanChengSessionRecordProcessTask(ctx, (SessionRecordManagerEntity) host, (SessionRecordEntity) (args == null || args.get("当前会话记录") == null ? null : GromaValues.decode(args.get("当前会话记录"), ctx)), s(args, "生成结果内容"));
            }
            case "dv:designView_9ce650d93ced4e4cb87135a46b3b0135" -> {
                return new SaveCombatPlanShuJuProcessTask(ctx, s(args, "会话id"));
            }
            case "dv:designView_QpMddt64lf9nq5ocW8e" -> {
                return new SmartPlanningAppSceneFaQiSmartPlanningHuiHuaProcessTask(ctx, (SmartPlanningAppSceneEntity) host, s(args, "会话"));
            }
            case "dv:designView_SQ1zjnPyPr9sSJUi3Jo" -> {
                return new CombatPlanGenerateAgentGenerateCombatPlanProcessTask(ctx, (CombatPlanGenerateAgentEntity) host, (SessionRecordManagerEntity) (args == null || args.get("会话记录管理") == null ? null : GromaValues.decode(args.get("会话记录管理"), ctx)), s(args, "作战命令结果"), s(args, "作战计划生成过程"), s(args, "会话id"), s(args, "作战计划"), s(args, "补充内容"), (SmartPlanningSituationMapEntity) (args == null || args.get("智能筹划态势地图") == null ? null : GromaValues.decode(args.get("智能筹划态势地图"), ctx)));
            }
            case "dv:designView_bf75a7f6b5cd44458e48783b2f41de66" -> {
                return new SmartPlanningSituationMapChuShiHuaDiTuProcessTask(ctx, (SmartPlanningSituationMapEntity) host);
            }
            case "dv:designView_c6c98d45064d47f5b186fc0b5724569c" -> {
                return new SmartPlanningSituationMapGenJuPlannedIdentifierChaXunHangXianProcessTask(ctx, (SmartPlanningSituationMapEntity) host, s(args, "指定作战计划的计划标识"));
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
            case "dv:designView_d7aad8c1512b4d44ac1ac2134f6d5bdd" -> {
                return new CombatPlanGenerateAgentSaveZuoZhanShuJuProcessTask(ctx, (CombatPlanGenerateAgentEntity) host, s(args, "会话id"));
            }
            case "dv:designView_f3cea3408673443a82ccb55a198dc375" -> {
                return new SmartPlanningSituationMapCombatPlanShangTuProcessTask(ctx, (SmartPlanningSituationMapEntity) host);
            }
            case "dv:designView_fb878ed350e7446d8b1c61f3085adc5d" -> {
                return new SessionRecordManagerCreateSessionRecordProcessTask(ctx, (SessionRecordManagerEntity) host, s(args, "问题"), (SessionRecordEntity) (args == null || args.get("当前会话记录") == null ? null : GromaValues.decode(args.get("当前会话记录"), ctx)));
            }
            case "dv:designView_l3jOsN5UyZboKvv4CEn" -> {
                return new ScenarioConfigGenerateAgentZhiNengGenerateScenarioConfigProcessTask(ctx, (ScenarioConfigGenerateAgentEntity) host, (SessionRecordManagerEntity) (args == null || args.get("会话记录管理") == null ? null : GromaValues.decode(args.get("会话记录管理"), ctx)), s(args, "作战计划"), s(args, "输出内容"), s(args, "会话id"), s(args, "想定配置结果"), s(args, "补充内容"));
            }
            case "dv:designView_sStKqPkGbf4cJ21HM2Y" -> {
                return new CombatIntentAnalyzeAgentAnalyzeCombatIntentProcessTask(ctx, (CombatIntentAnalyzeAgentEntity) host, (SessionRecordManagerEntity) (args == null || args.get("会话记录管理") == null ? null : GromaValues.decode(args.get("会话记录管理"), ctx)), s(args, "问题内容"), s(args, "补充内容"), s(args, "作战意图分析过程"), s(args, "会话id"), s(args, "作战意图结果"));
            }
            case "ent:269dca64d8b04b2daa6597bf50d478b2" -> {
                return new ScenarioConfigGenerateAgentGuoLvShuJuTypeProcessTask(ctx, (ScenarioConfigGenerateAgentEntity) host, s(args, "数据类型"), b(args, "是否过滤"));
            }
            case "ent:3UULlXsUgqgKXOiinlG" -> {
                return new FileServiceReadTextContentProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), s(args, "文件内容"));
            }
            case "ent:5f20d7e186a1495ba9e88b22798a60bb" -> {
                return new SessionRecordManagerCreateYiGeSessionRecordProcessTask(ctx, (SessionRecordManagerEntity) host);
            }
            case "ent:6hAPQC0t1vsWD9ejqeV" -> {
                return new GisDiTuServiceUpdateYaoSuMianBanProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "标识"), s(args, "主题"));
            }
            case "ent:7181cfbba0994e38b1aae0e2b329eeba" -> {
                return new CombatPlanGenerateAgentNonKongJudgeProcessTask(ctx, (CombatPlanGenerateAgentEntity) host, s(args, "文本值"), b(args, "判断结果"));
            }
            case "ent:7C0bxcDfdgUwxNIYDtT" -> {
                return new GisDiTuServiceChuShiHuaDiTuSceneProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "当前时间"), s(args, "主题"), s(args, "是否仅渲染3D模式"), s(args, "开始时间"), d(args, "俯仰角度值"), d(args, "当前动画速度"), d(args, "方向角度值"), s(args, "停止时间"), d(args, "翻滚角度值"), s(args, "标识"), d(args, "中心坐标纬度"), s(args, "是否开启时钟动画"), d(args, "中心坐标高度"), s(args, "是否显示太阳"), d(args, "中心坐标经度"), s(args, "是否显示月亮"));
            }
            case "ent:Et6agC23COkJj06kUMt" -> {
                return new CombatIntentAnalyzeAgentGuoLvShuJuTypeProcessTask(ctx, (CombatIntentAnalyzeAgentEntity) host, s(args, "数据类型"), b(args, "是否过滤"));
            }
            case "ent:GLP6T2qCmkI1SGEAIyd" -> {
                return new AgentServiceEndHuiHuaProcessTask(ctx, (AgentfwEntity) host, s(args, "会话id"));
            }
            case "ent:IeK32FL7HMYxvSd4PnP" -> {
                return new FileServiceIsFileEmptyProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), b(args, "是否为空"));
            }
            case "ent:JQk3dCcQqbbCbtFG74s" -> {
                return new AgentServiceLieChuHuoYueHuiHuaProcessTask(ctx, (AgentfwEntity) host, (List<SessionlbEntity>) (args == null || args.get("session列表") == null ? null : GromaValues.decode(args.get("session列表"), ctx)));
            }
            case "ent:KgcFJsXXKA7d9PJ52hq" -> {
                return new GisDiTuServiceUpdateDiTuObjectPositionJsonProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "标识"), s(args, "时间坐标"), s(args, "主题"));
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
            case "ent:Ly7TliEA6etBwHGJs2F" -> {
                return new GisDiTuServiceStopYaoSuYiDongProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "标识"));
            }
            case "ent:Ne04mUfbnKpBEjTlARK" -> {
                return new FileServiceFileInitProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), (FileInfoEntity) (args == null || args.get("文件信息") == null ? null : GromaValues.decode(args.get("文件信息"), ctx)), s(args, "错误信息"));
            }
            case "ent:OVrUDhb8B63U2R7pAHc" -> {
                return new GisDiTuServiceSheZhiYaoSuShanShuoXiaoGuoProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "标识"), s(args, "主题"), d(args, "步长"), d(args, "最大透明度"), s(args, "颜色"), d(args, "时间"));
            }
            case "ent:PMH0PRDS5GljpsOF6fj" -> {
                return new GisDiTuServiceQingKongSceneProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "主题"));
            }
            case "ent:QJsYCzHU5eiWKjxYiqr" -> {
                return new AgentServiceLieChuAvailableAgentProcessTask(ctx, (AgentfwEntity) host, (List<AgentlbEntity>) (args == null || args.get("agent列表") == null ? null : GromaValues.decode(args.get("agent列表"), ctx)));
            }
            case "ent:QQS0PWO1q0NBAZDEg6b" -> {
                return new GisDiTuServiceDiTuDongHuaKongZhiProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "控制类型"));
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
            case "ent:Vr9Fc18cQwCWaDaCHfH" -> {
                return new GisDiTuServiceUpdateYaoSuYangShiProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "是否贴地"), s(args, "图形类型"), d(args, "透明度"), s(args, "标识"), s(args, "主题"), s(args, "颜色"));
            }
            case "ent:Xd9HNb3GDD6iHzBnyyr" -> {
                return new GisDiTuServiceChuShiHuaTimeZhouProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "结束时间"), s(args, "开始时间"));
            }
            case "ent:ZeCj00JtrYEsei04BFW" -> {
                return new AgentServiceFaSongXiaoXiProcessTask(ctx, (AgentfwEntity) host, s(args, "请求文字"), s(args, "数据类型"), s(args, "工具输入"), s(args, "会话id"), s(args, "请求id"), s(args, "工具描述"), s(args, "停止原因"), l(args, "批次号"), s(args, "内容"), s(args, "工具"), s(args, "工具使用id"), b(args, "是否错误"));
            }
            default -> { return null; }
        }
    }

    /**
     * 过程任务构造分片 3（14 条）
     */
    private static GromaProcessTask newTaskShard3(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "ent:b094d31f83d44a2886a714bd999e414e" -> {
                return new RoutePlanningYuSyncArrivalAlgorithmProcessTask(ctx);
            }
            case "ent:b2ebdc49f50d405c9f7eb7fabc64425a" -> {
                return new SessionRecordManagerGenerateHuiHuaShuJuProcessTask(ctx, (SessionRecordManagerEntity) host, (List<SessionRecordEntity>) (args == null || args.get("会话记录列表") == null ? null : GromaValues.decode(args.get("会话记录列表"), ctx)), s(args, "会话数据"));
            }
            case "ent:bIk0sJhqlVDRdOdjGGT" -> {
                return new CombatPlanGenerateAgentGuoLvShuJuTypeProcessTask(ctx, (CombatPlanGenerateAgentEntity) host, s(args, "数据类型"), b(args, "是否过滤"));
            }
            case "ent:bd0iFaB2smnrylwXXeZ" -> {
                return new GisDiTuServiceDanGeObjectShangTuProcessTask(ctx, (GisDiTuServiceEntity) host, (DiTuZhanShiObjectReadOnly) (args == null || args.get("地图展示对象") == null ? null : GromaValues.decode(args.get("地图展示对象"), ctx)));
            }
            case "ent:bd5cff1ad4844665baacf62e59c5d4b4" -> {
                return new ScenarioConfigGenerateAgentNonKongJudgeProcessTask(ctx, (ScenarioConfigGenerateAgentEntity) host, s(args, "文本值"), b(args, "判断结果"));
            }
            case "ent:d8vwUXZE4jxdD6hzWoT" -> {
                return new GisDiTuServiceDuoObjectShangTuProcessTask(ctx, (GisDiTuServiceEntity) host, (List<DiTuZhanShiObjectEntity>) (args == null || args.get("地图展示对象") == null ? null : GromaValues.decode(args.get("地图展示对象"), ctx)));
            }
            case "ent:e1ba4f783dc042a0b11c8731a1b67cc4" -> {
                return new CombatIntentAnalyzeAgentNonKongJudgeProcessTask(ctx, (CombatIntentAnalyzeAgentEntity) host, s(args, "文本值"), b(args, "判断结果"));
            }
            case "ent:ewCDQksodRRI02RURSE" -> {
                return new GisDiTuServiceTianJiaDanGeYaoSuDaoDiTuShangProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "单个要素信息"));
            }
            case "ent:jKcxdyhDaxyJkn3hu9n" -> {
                return new GisDiTuServiceDiTuChengXianProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "地理信息"));
            }
            case "ent:ngFBq8qkGGHEivVx96u" -> {
                return new AgentServiceZhongZhiCurrentXiaoXiProcessTask(ctx, (AgentfwEntity) host, s(args, "会话id"), b(args, "是否成功"));
            }
            case "ent:rJaDutEkN44oYKuki55" -> {
                return new GisDiTuServiceUpdateYaoSuDanChuMianBanHtmlProcessTask(ctx, (GisDiTuServiceEntity) host, s(args, "标识"), s(args, "要素信息"), s(args, "主题"));
            }
            case "ent:rxdnGDCWlbpOGBwd3RG" -> {
                return new FileServiceFileExistsProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否存在"), b(args, "是否成功"));
            }
            case "ent:ubmhhAoQVtHwWA4gM1h" -> {
                return new AgentServiceJianKangJianChaProcessTask(ctx, (AgentfwEntity) host, s(args, "时间戳"), s(args, "状态"));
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
