package com.groma.models.infohubv1bc37b778.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.container.ObservableEntityList;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.api.DefaultSceneReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * 默认场景实体（方圆对象类型原名：默认场景）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>报告ID（baoGaoId，BASE）</li>
 * <li>智能问答报告1（zhiNengWenDaBaoGao1，REF）</li>
 * <li>用户提出问题（yongHuTiChuWenTi，BASE）</li>
 * <li>问答思考内容（wenDaSiKaoContent，BASE）</li>
 * <li>专题名称（zhuanTiName，BASE）</li>
 * <li>专题简介（zhuanTiJianJie，BASE）</li>
 * <li>专题列表（zhuanTiList，LIST）</li>
 * <li>创建定时报告任务（createDingShiBaoGaoTask，REF）</li>
 * <li>定时报告任务列表（dingShiBaoGaoTaskList，LIST）</li>
 * <li>热点事件列表（reDianShiJianList，LIST）</li>
 * <li>创建事件推送规则（createShiJianTuiSongGuiZe，REF）</li>
 * <li>事件推送规则列表（shiJianTuiSongGuiZeList，LIST）</li>
 * <li>每日报告列表数据（meiRiBaoGaoListShuJu，LIST）</li>
 * <li>报告详情数据（baoGaoXiangQingShuJu，REF）</li>
 * <li>会话记录管理1（sessionRecordManager1，REF）</li>
 * <li>思考过程（siKaoProcedure，BASE）</li>
 * <li>当前会话ID（currentHuiHuaId，BASE）</li>
 * <li>情报总览1（qingBaoTotalLan1，REF）</li>
 * <li>热点事件推送数量（reDianShiJianTuiSongCount，BASE）</li>
 * <li>本月已生成报告书数量（benYueAlreadyGenerateBaoGaoShuCount，BASE）</li>
 * <li>监控专题数量（jianKongZhuanTiCount，BASE）</li>
 * <li>本日新增情报数量（benRiNewZengQingBaoCount，BASE）</li>
 * <li>专题配置1（zhuanTiPeiZhi1，REF）</li>
 * <li>专题ID（zhuanTiId，BASE）</li>
 * <li>修改专题ID（xiuGaiZhuanTiId，BASE）</li>
 * <li>修改专题名称（xiuGaiZhuanTiName，BASE）</li>
 * <li>修改专题要求（xiuGaiZhuanTiYaoQiu，BASE）</li>
 * <li>模板专题ID（moBanZhuanTiId，BASE）</li>
 * <li>专题详情（zhuanTiXiangQing，REF）</li>
 * <li>报告模板配置数据（baoGaoMoBanPeiZhiShuJu，LIST）</li>
 * <li>新增报告模板配置（newZengBaoGaoMoBanPeiZhi，REF）</li>
 * <li>修改模板专题ID（xiuGaiMoBanZhuanTiId，BASE）</li>
 * <li>修改报告模板配置（xiuGaiBaoGaoMoBanPeiZhi，REF）</li>
 * <li>节点ID（jieDianId，BASE）</li>
 * <li>模板配置所属专题ID（moBanPeiZhiSuoShuZhuanTiId，BASE）</li>
 * <li>报告中心列表（baoGaoZhongXinList，LIST）</li>
 * <li>热点舆情列表（reDianYuQingList，LIST）</li>
 * <li>报告生成配置1（baoGaoGeneratePeiZhi1，REF）</li>
 * <li>事件ID（shiJianId，BASE）</li>
 * <li>事件状态（shiJianState，BASE）</li>
 * <li>任务ID（taskId，BASE）</li>
 * <li>任务状态（taskState，BASE）</li>
 * <li>任务详情ID（taskXiangQingId，BASE）</li>
 * <li>定时报告任务详情（dingShiBaoGaoTaskXiangQing，REF）</li>
 * <li>规则详情ID（guiZeXiangQingId，BASE）</li>
 * <li>事件推送规则详情（shiJianTuiSongGuiZeXiangQing，REF）</li>
 * <li>删除规则ID（shanChuGuiZeId，BASE）</li>
 * <li>删除任务ID（shanChuTaskId，BASE）</li>
 * <li>修改规则ID（xiuGaiGuiZeId，BASE）</li>
 * <li>事件修改内容（shiJianXiuGaiContent，BASE）</li>
 * <li>修改任务ID（xiuGaiTaskId，BASE）</li>
 * <li>修改定时报告任务（xiuGaiDingShiBaoGaoTask，REF）</li>
 * <li>模板生成要求（moBanGenerateYaoQiu，BASE）</li>
 * <li>AI修改配置专题ID（aiXiuGaiPeiZhiZhuanTiId，BASE）</li>
 * <li>AI修改配置专题名称（aiXiuGaiPeiZhiZhuanTiName，BASE）</li>
 * <li>AI修改配置描述（aiXiuGaiPeiZhiMiaoShu，BASE）</li>
 * <li>AI会话ID（aiHuiHuaId，BASE）</li>
 * <li>AI思考过程（aiSiKaoProcedure，BASE）</li>
 * <li>AI问答结果（aiWenDaResult，BASE）</li>
 * <li>AI会话记录管理（aiSessionRecordManager，REF）</li>
 * <li>情报采集1（qingBaoCaiJi1，REF）</li>
 * </ul>
 */
@Schema(
        title = "默认场景",
        description = "方圆对象类型：默认场景"
)
@GromaMeta(
        id = "pV6ugY9l7VwUV6U4dL3",
        zhName = "默认场景",
        kind = "TYPE"
)
public class DefaultSceneEntity extends BaseSimEntity implements DefaultSceneReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("39c57a30005c4866a61500ec83362323", "报告ID", "baoGaoId", "BASE", "java.lang.String", ""), new GromaMemberMeta("2a61a2fe750041cd80b24b6e13c6aea0", "智能问答报告1", "zhiNengWenDaBaoGao1", "REF", "com.groma.models.infohubv1bc37b778.model.entity.ZhiNengWenDaBaoGaoEntity", ""), new GromaMemberMeta("3faf108393ab481288b87b6c0b2b763f", "用户提出问题", "yongHuTiChuWenTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("51eb222a9cd84fc9964720595273a43b", "问答思考内容", "wenDaSiKaoContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("3ef8f536eac04f9aaca4654caac5371d", "专题名称", "zhuanTiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("e265793dcd5743138551c9636ba75b72", "专题简介", "zhuanTiJianJie", "BASE", "java.lang.String", ""), new GromaMemberMeta("5c90a609ee374a6ea42e1a90ab117c1d", "专题列表", "zhuanTiList", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiEntity>", ""), new GromaMemberMeta("1c3325eb6bfb494a9f380fb0416bd5fa", "创建定时报告任务", "createDingShiBaoGaoTask", "REF", "com.groma.models.infohubv1bc37b778.model.entity.DingShiBaoGaoTaskEntity", ""), new GromaMemberMeta("bc4ec9f3065645ebb445d55641119f74", "定时报告任务列表", "dingShiBaoGaoTaskList", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.DingShiBaoGaoTaskEntity>", ""), new GromaMemberMeta("fc91da8c861b4bd9af81356b2c5e9d4c", "热点事件列表", "reDianShiJianList", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.BaoGaoEntity>", ""), new GromaMemberMeta("8284f4355a1c4056805ce7ca94c3c426", "创建事件推送规则", "createShiJianTuiSongGuiZe", "REF", "com.groma.models.infohubv1bc37b778.model.entity.ShiJianTuiSongGuiZeEntity", ""), new GromaMemberMeta("b0354446bc4c4b82a75d069a60dea559", "事件推送规则列表", "shiJianTuiSongGuiZeList", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.ShiJianTuiSongGuiZeEntity>", ""), new GromaMemberMeta("2d8cd1371e9a4bcbaf046c815abf5415", "每日报告列表数据", "meiRiBaoGaoListShuJu", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.BaoGaoEntity>", ""), new GromaMemberMeta("3896778a139b4866a9129ef3062ec125", "报告详情数据", "baoGaoXiangQingShuJu", "REF", "com.groma.models.infohubv1bc37b778.model.entity.BaoGaoEntity", ""), new GromaMemberMeta("849eee70289146d9a03e245ffeaedc44", "会话记录管理1", "sessionRecordManager1", "REF", "com.groma.models.infohubv1bc37b778.model.entity.SessionRecordManagerEntity", ""), new GromaMemberMeta("1ad79a1a73c94e1d8d50a1e73937affa", "思考过程", "siKaoProcedure", "BASE", "java.lang.String", ""), new GromaMemberMeta("e5163ace1c444d7e9642a59b73d9b9b5", "当前会话ID", "currentHuiHuaId", "BASE", "java.lang.String", ""), new GromaMemberMeta("e29fbf71923e443d841dbd1e3e7e9e7b", "情报总览1", "qingBaoTotalLan1", "REF", "com.groma.models.infohubv1bc37b778.model.entity.QingBaoTotalLanEntity", ""), new GromaMemberMeta("04944c3223c3463280fc0f44c68b0a3f", "热点事件推送数量", "reDianShiJianTuiSongCount", "BASE", "java.lang.String", ""), new GromaMemberMeta("5cf9d96823e14042b454b4603f67c167", "本月已生成报告书数量", "benYueAlreadyGenerateBaoGaoShuCount", "BASE", "java.lang.String", ""), new GromaMemberMeta("1e52e37fa6cc4f3ca6b83eaaf4027bfc", "监控专题数量", "jianKongZhuanTiCount", "BASE", "java.lang.String", ""), new GromaMemberMeta("febbb5de6af54d819b811a135c30c2b9", "本日新增情报数量", "benRiNewZengQingBaoCount", "BASE", "java.lang.String", ""), new GromaMemberMeta("27bf77b7bed54df2a09c3bcdc2b6f85b", "专题配置1", "zhuanTiPeiZhi1", "REF", "com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiPeiZhiEntity", ""), new GromaMemberMeta("99affb716f4c4f36a55784f3169ea4d0", "专题ID", "zhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("b60e3cc488804ed99245b73c5e0de3e2", "修改专题ID", "xiuGaiZhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("644c72998e874ec6b943d857f63b047c", "修改专题名称", "xiuGaiZhuanTiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("8555f725257e4cb0b5bd174bb183c224", "修改专题要求", "xiuGaiZhuanTiYaoQiu", "BASE", "java.lang.String", ""), new GromaMemberMeta("35f525995d5f4a65ba5900d3147ce4c4", "模板专题ID", "moBanZhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("c1ba9751fb09404bbf39f9c35efe11ae", "专题详情", "zhuanTiXiangQing", "REF", "com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiEntity", ""), new GromaMemberMeta("f7469bff66494683ba2ae79f60b3b1b2", "报告模板配置数据", "baoGaoMoBanPeiZhiShuJu", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.BaoGaoMoBanPeiZhiEntity>", ""), new GromaMemberMeta("18d338083f3b45cf8dbde87d28406411", "新增报告模板配置", "newZengBaoGaoMoBanPeiZhi", "REF", "com.groma.models.infohubv1bc37b778.model.entity.BaoGaoMoBanPeiZhiEntity", ""), new GromaMemberMeta("abccc6d62c2a464f81dda08401fad9ca", "修改模板专题ID", "xiuGaiMoBanZhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("aab329166c8244c8bc81737aafa12a20", "修改报告模板配置", "xiuGaiBaoGaoMoBanPeiZhi", "REF", "com.groma.models.infohubv1bc37b778.model.entity.BaoGaoMoBanPeiZhiEntity", ""), new GromaMemberMeta("f7064e8fb45c46a2a953088fe25445c3", "节点ID", "jieDianId", "BASE", "java.lang.String", ""), new GromaMemberMeta("05deb49bbbea47969f53884bfb96639e", "模板配置所属专题ID", "moBanPeiZhiSuoShuZhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("3769cef76c514bdd9f1bfd84f011b4e6", "报告中心列表", "baoGaoZhongXinList", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.BaoGaoEntity>", ""), new GromaMemberMeta("25c75d6683574108b65666e3fd5c46a5", "热点舆情列表", "reDianYuQingList", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.BaoGaoEntity>", ""), new GromaMemberMeta("88ca224fca8f460c9dda43f6298529db", "报告生成配置1", "baoGaoGeneratePeiZhi1", "REF", "com.groma.models.infohubv1bc37b778.model.entity.BaoGaoGeneratePeiZhiEntity", ""), new GromaMemberMeta("169f3d542f1241bfa8175839bab843f0", "事件ID", "shiJianId", "BASE", "java.lang.String", ""), new GromaMemberMeta("0769a1c67b0a4aabbf3dfdfd5be2a3a6", "事件状态", "shiJianState", "BASE", "java.lang.String", ""), new GromaMemberMeta("ba8751c90c654a2aa0543ef8659d6e59", "任务ID", "taskId", "BASE", "java.lang.String", ""), new GromaMemberMeta("5abfcee8bd7d49048bc2e2e0a22931ed", "任务状态", "taskState", "BASE", "java.lang.String", ""), new GromaMemberMeta("8fc66a238ea74a78a3ba25b2a22bb1b6", "任务详情ID", "taskXiangQingId", "BASE", "java.lang.String", ""), new GromaMemberMeta("de26077c48514602b9f5e2ddf8b842ca", "定时报告任务详情", "dingShiBaoGaoTaskXiangQing", "REF", "com.groma.models.infohubv1bc37b778.model.entity.DingShiBaoGaoTaskEntity", ""), new GromaMemberMeta("3a279d0ebfc148ef80291ea73ff327dd", "规则详情ID", "guiZeXiangQingId", "BASE", "java.lang.String", ""), new GromaMemberMeta("5004009a4a2b4c92bc0cc0120918becd", "事件推送规则详情", "shiJianTuiSongGuiZeXiangQing", "REF", "com.groma.models.infohubv1bc37b778.model.entity.ShiJianTuiSongGuiZeEntity", ""), new GromaMemberMeta("c535e97a143f4894bf702857a84c2339", "删除规则ID", "shanChuGuiZeId", "BASE", "java.lang.String", ""), new GromaMemberMeta("a3213b8bf2004e2396e364287676ffb6", "删除任务ID", "shanChuTaskId", "BASE", "java.lang.String", ""), new GromaMemberMeta("438fb82feed747bab55280a3f9fcdc36", "修改规则ID", "xiuGaiGuiZeId", "BASE", "java.lang.String", ""), new GromaMemberMeta("1e89e5139e6e4ae2beb14f3832dd515f", "事件修改内容", "shiJianXiuGaiContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("68ee1bdbe1624819a890d661735e45d5", "修改任务ID", "xiuGaiTaskId", "BASE", "java.lang.String", ""), new GromaMemberMeta("58df91fb73bc4bcda1ccc0388a7c0395", "修改定时报告任务", "xiuGaiDingShiBaoGaoTask", "REF", "com.groma.models.infohubv1bc37b778.model.entity.DingShiBaoGaoTaskEntity", ""), new GromaMemberMeta("23bb27ae630144389fa2ae05aa65e888", "模板生成要求", "moBanGenerateYaoQiu", "BASE", "java.lang.String", ""), new GromaMemberMeta("12379accb9754aab91121488c44d37f9", "AI修改配置专题ID", "aiXiuGaiPeiZhiZhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("4e21526d0c0541b6ba5beef28585ad06", "AI修改配置专题名称", "aiXiuGaiPeiZhiZhuanTiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("1390b0abdb8d4322a6cfee55e6274490", "AI修改配置描述", "aiXiuGaiPeiZhiMiaoShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("65a14319052c4c808359b7dbbdd524e1", "AI会话ID", "aiHuiHuaId", "BASE", "java.lang.String", ""), new GromaMemberMeta("7ec2b014030043f6ad10f6fb0a48126d", "AI思考过程", "aiSiKaoProcedure", "BASE", "java.lang.String", ""), new GromaMemberMeta("a3aa719cdfb842a3ad893c341c530885", "AI问答结果", "aiWenDaResult", "BASE", "java.lang.String", ""), new GromaMemberMeta("9cd5acf3a75842078b51c8542e737fa4", "AI会话记录管理", "aiSessionRecordManager", "REF", "com.groma.models.infohubv1bc37b778.model.entity.SessionRecordManagerEntity", ""), new GromaMemberMeta("3e4b1fa6008a462ca3d5b3cb1b3265a1", "情报采集1", "qingBaoCaiJi1", "REF", "com.groma.models.infohubv1bc37b778.model.entity.QingBaoCaiJiEntity", ""));

    /**
     * 报告ID（方圆属性成员原名：报告ID）
     */
    @Schema(
            title = "报告ID",
            description = "报告ID",
            example = "baoGaoId"
    )
    @GromaMeta(
            id = "39c57a30005c4866a61500ec83362323",
            zhName = "报告ID",
            kind = "FIELD"
    )
    private String baoGaoId = "";

    /**
     * 智能问答报告1（方圆对象成员原名：智能问答报告1）
     */
    @Schema(
            title = "智能问答报告1",
            description = "智能问答报告1",
            example = "zhiNengWenDaBaoGao1_01"
    )
    @GromaMeta(
            id = "2a61a2fe750041cd80b24b6e13c6aea0",
            zhName = "智能问答报告1",
            kind = "FIELD"
    )
    private ZhiNengWenDaBaoGaoEntity zhiNengWenDaBaoGao1 = null;

    /**
     * 用户提出问题（方圆属性成员原名：用户提出问题）
     */
    @Schema(
            title = "用户提出问题",
            description = "用户提出问题",
            example = "yongHuTiChuWenTi"
    )
    @GromaMeta(
            id = "3faf108393ab481288b87b6c0b2b763f",
            zhName = "用户提出问题",
            kind = "FIELD"
    )
    private String yongHuTiChuWenTi = "";

    /**
     * 问答思考内容（方圆属性成员原名：问答思考内容）
     */
    @Schema(
            title = "问答思考内容",
            description = "问答思考内容",
            example = "wenDaSiKaoContent"
    )
    @GromaMeta(
            id = "51eb222a9cd84fc9964720595273a43b",
            zhName = "问答思考内容",
            kind = "FIELD"
    )
    private String wenDaSiKaoContent = "";

    /**
     * 专题名称（方圆属性成员原名：专题名称）
     */
    @Schema(
            title = "专题名称",
            description = "专题名称",
            example = "zhuanTiName"
    )
    @GromaMeta(
            id = "3ef8f536eac04f9aaca4654caac5371d",
            zhName = "专题名称",
            kind = "FIELD"
    )
    private String zhuanTiName = "";

    /**
     * 专题简介（方圆属性成员原名：专题简介）
     */
    @Schema(
            title = "专题简介",
            description = "专题简介",
            example = "zhuanTiJianJie"
    )
    @GromaMeta(
            id = "e265793dcd5743138551c9636ba75b72",
            zhName = "专题简介",
            kind = "FIELD"
    )
    private String zhuanTiJianJie = "";

    /**
     * 专题列表（方圆属性成员原名：专题列表）
     */
    @Schema(
            title = "专题列表",
            description = "专题列表",
            example = "[]"
    )
    @GromaMeta(
            id = "5c90a609ee374a6ea42e1a90ab117c1d",
            zhName = "专题列表",
            kind = "FIELD"
    )
    private List<ZhuanTiEntity> zhuanTiList = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 创建定时报告任务（方圆对象成员原名：创建定时报告任务）
     */
    @Schema(
            title = "创建定时报告任务",
            description = "创建定时报告任务",
            example = "createDingShiBaoGaoTask_01"
    )
    @GromaMeta(
            id = "1c3325eb6bfb494a9f380fb0416bd5fa",
            zhName = "创建定时报告任务",
            kind = "FIELD"
    )
    private DingShiBaoGaoTaskEntity createDingShiBaoGaoTask = null;

    /**
     * 定时报告任务列表（方圆属性成员原名：定时报告任务列表）
     */
    @Schema(
            title = "定时报告任务列表",
            description = "定时报告任务列表",
            example = "[]"
    )
    @GromaMeta(
            id = "bc4ec9f3065645ebb445d55641119f74",
            zhName = "定时报告任务列表",
            kind = "FIELD"
    )
    private List<DingShiBaoGaoTaskEntity> dingShiBaoGaoTaskList = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 热点事件列表（方圆属性成员原名：热点事件列表）
     */
    @Schema(
            title = "热点事件列表",
            description = "热点事件列表",
            example = "[]"
    )
    @GromaMeta(
            id = "fc91da8c861b4bd9af81356b2c5e9d4c",
            zhName = "热点事件列表",
            kind = "FIELD"
    )
    private List<BaoGaoEntity> reDianShiJianList = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 创建事件推送规则（方圆对象成员原名：创建事件推送规则）
     */
    @Schema(
            title = "创建事件推送规则",
            description = "创建事件推送规则",
            example = "createShiJianTuiSongGuiZe_01"
    )
    @GromaMeta(
            id = "8284f4355a1c4056805ce7ca94c3c426",
            zhName = "创建事件推送规则",
            kind = "FIELD"
    )
    private ShiJianTuiSongGuiZeEntity createShiJianTuiSongGuiZe = null;

    /**
     * 事件推送规则列表（方圆属性成员原名：事件推送规则列表）
     */
    @Schema(
            title = "事件推送规则列表",
            description = "事件推送规则列表",
            example = "[]"
    )
    @GromaMeta(
            id = "b0354446bc4c4b82a75d069a60dea559",
            zhName = "事件推送规则列表",
            kind = "FIELD"
    )
    private List<ShiJianTuiSongGuiZeEntity> shiJianTuiSongGuiZeList = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 每日报告列表数据（方圆属性成员原名：每日报告列表数据）
     */
    @Schema(
            title = "每日报告列表数据",
            description = "每日报告列表数据",
            example = "[]"
    )
    @GromaMeta(
            id = "2d8cd1371e9a4bcbaf046c815abf5415",
            zhName = "每日报告列表数据",
            kind = "FIELD"
    )
    private List<BaoGaoEntity> meiRiBaoGaoListShuJu = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 报告详情数据（方圆对象成员原名：报告详情数据）
     */
    @Schema(
            title = "报告详情数据",
            description = "报告详情数据",
            example = "baoGaoXiangQingShuJu_01"
    )
    @GromaMeta(
            id = "3896778a139b4866a9129ef3062ec125",
            zhName = "报告详情数据",
            kind = "FIELD"
    )
    private BaoGaoEntity baoGaoXiangQingShuJu = null;

    /**
     * 会话记录管理1（方圆对象成员原名：会话记录管理1）
     */
    @Schema(
            title = "会话记录管理1",
            description = "会话记录管理1",
            example = "sessionRecordManager1_01"
    )
    @GromaMeta(
            id = "849eee70289146d9a03e245ffeaedc44",
            zhName = "会话记录管理1",
            kind = "FIELD"
    )
    private SessionRecordManagerEntity sessionRecordManager1 = null;

    /**
     * 思考过程（方圆属性成员原名：思考过程）
     */
    @Schema(
            title = "思考过程",
            description = "思考过程",
            example = "siKaoProcedure"
    )
    @GromaMeta(
            id = "1ad79a1a73c94e1d8d50a1e73937affa",
            zhName = "思考过程",
            kind = "FIELD"
    )
    private String siKaoProcedure = "";

    /**
     * 当前会话ID（方圆属性成员原名：当前会话ID）
     */
    @Schema(
            title = "当前会话ID",
            description = "当前会话ID",
            example = "currentHuiHuaId"
    )
    @GromaMeta(
            id = "e5163ace1c444d7e9642a59b73d9b9b5",
            zhName = "当前会话ID",
            kind = "FIELD"
    )
    private String currentHuiHuaId = "";

    /**
     * 情报总览1（方圆对象成员原名：情报总览1）
     */
    @Schema(
            title = "情报总览1",
            description = "情报总览1",
            example = "qingBaoTotalLan1_01"
    )
    @GromaMeta(
            id = "e29fbf71923e443d841dbd1e3e7e9e7b",
            zhName = "情报总览1",
            kind = "FIELD"
    )
    private QingBaoTotalLanEntity qingBaoTotalLan1 = null;

    /**
     * 热点事件推送数量（方圆属性成员原名：热点事件推送数量）
     */
    @Schema(
            title = "热点事件推送数量",
            description = "热点事件推送数量",
            example = "reDianShiJianTuiSongCount"
    )
    @GromaMeta(
            id = "04944c3223c3463280fc0f44c68b0a3f",
            zhName = "热点事件推送数量",
            kind = "FIELD"
    )
    private String reDianShiJianTuiSongCount = "";

    /**
     * 本月已生成报告书数量（方圆属性成员原名：本月已生成报告书数量）
     */
    @Schema(
            title = "本月已生成报告书数量",
            description = "本月已生成报告书数量",
            example = "benYueAlreadyGenerateBaoGaoShuCount"
    )
    @GromaMeta(
            id = "5cf9d96823e14042b454b4603f67c167",
            zhName = "本月已生成报告书数量",
            kind = "FIELD"
    )
    private String benYueAlreadyGenerateBaoGaoShuCount = "";

    /**
     * 监控专题数量（方圆属性成员原名：监控专题数量）
     */
    @Schema(
            title = "监控专题数量",
            description = "监控专题数量",
            example = "jianKongZhuanTiCount"
    )
    @GromaMeta(
            id = "1e52e37fa6cc4f3ca6b83eaaf4027bfc",
            zhName = "监控专题数量",
            kind = "FIELD"
    )
    private String jianKongZhuanTiCount = "";

    /**
     * 本日新增情报数量（方圆属性成员原名：本日新增情报数量）
     */
    @Schema(
            title = "本日新增情报数量",
            description = "本日新增情报数量",
            example = "benRiNewZengQingBaoCount"
    )
    @GromaMeta(
            id = "febbb5de6af54d819b811a135c30c2b9",
            zhName = "本日新增情报数量",
            kind = "FIELD"
    )
    private String benRiNewZengQingBaoCount = "";

    /**
     * 专题配置1（方圆对象成员原名：专题配置1）
     */
    @Schema(
            title = "专题配置1",
            description = "专题配置1",
            example = "zhuanTiPeiZhi1_01"
    )
    @GromaMeta(
            id = "27bf77b7bed54df2a09c3bcdc2b6f85b",
            zhName = "专题配置1",
            kind = "FIELD"
    )
    private ZhuanTiPeiZhiEntity zhuanTiPeiZhi1 = null;

    /**
     * 专题ID（方圆属性成员原名：专题ID）
     */
    @Schema(
            title = "专题ID",
            description = "专题ID",
            example = "zhuanTiId"
    )
    @GromaMeta(
            id = "99affb716f4c4f36a55784f3169ea4d0",
            zhName = "专题ID",
            kind = "FIELD"
    )
    private String zhuanTiId = "";

    /**
     * 修改专题ID（方圆属性成员原名：修改专题ID）
     */
    @Schema(
            title = "修改专题ID",
            description = "修改专题ID",
            example = "xiuGaiZhuanTiId"
    )
    @GromaMeta(
            id = "b60e3cc488804ed99245b73c5e0de3e2",
            zhName = "修改专题ID",
            kind = "FIELD"
    )
    private String xiuGaiZhuanTiId = "";

    /**
     * 修改专题名称（方圆属性成员原名：修改专题名称）
     */
    @Schema(
            title = "修改专题名称",
            description = "修改专题名称",
            example = "xiuGaiZhuanTiName"
    )
    @GromaMeta(
            id = "644c72998e874ec6b943d857f63b047c",
            zhName = "修改专题名称",
            kind = "FIELD"
    )
    private String xiuGaiZhuanTiName = "";

    /**
     * 修改专题要求（方圆属性成员原名：修改专题要求）
     */
    @Schema(
            title = "修改专题要求",
            description = "修改专题要求",
            example = "xiuGaiZhuanTiYaoQiu"
    )
    @GromaMeta(
            id = "8555f725257e4cb0b5bd174bb183c224",
            zhName = "修改专题要求",
            kind = "FIELD"
    )
    private String xiuGaiZhuanTiYaoQiu = "";

    /**
     * 模板专题ID（方圆属性成员原名：模板专题ID）
     */
    @Schema(
            title = "模板专题ID",
            description = "模板专题ID",
            example = "moBanZhuanTiId"
    )
    @GromaMeta(
            id = "35f525995d5f4a65ba5900d3147ce4c4",
            zhName = "模板专题ID",
            kind = "FIELD"
    )
    private String moBanZhuanTiId = "";

    /**
     * 专题详情（方圆对象成员原名：专题详情）
     */
    @Schema(
            title = "专题详情",
            description = "专题详情",
            example = "zhuanTiXiangQing_01"
    )
    @GromaMeta(
            id = "c1ba9751fb09404bbf39f9c35efe11ae",
            zhName = "专题详情",
            kind = "FIELD"
    )
    private ZhuanTiEntity zhuanTiXiangQing = null;

    /**
     * 报告模板配置数据（方圆属性成员原名：报告模板配置数据）
     */
    @Schema(
            title = "报告模板配置数据",
            description = "报告模板配置数据",
            example = "[]"
    )
    @GromaMeta(
            id = "f7469bff66494683ba2ae79f60b3b1b2",
            zhName = "报告模板配置数据",
            kind = "FIELD"
    )
    private List<BaoGaoMoBanPeiZhiEntity> baoGaoMoBanPeiZhiShuJu = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 新增报告模板配置（方圆对象成员原名：新增报告模板配置）
     */
    @Schema(
            title = "新增报告模板配置",
            description = "新增报告模板配置",
            example = "newZengBaoGaoMoBanPeiZhi_01"
    )
    @GromaMeta(
            id = "18d338083f3b45cf8dbde87d28406411",
            zhName = "新增报告模板配置",
            kind = "FIELD"
    )
    private BaoGaoMoBanPeiZhiEntity newZengBaoGaoMoBanPeiZhi = null;

    /**
     * 修改模板专题ID（方圆属性成员原名：修改模板专题ID）
     */
    @Schema(
            title = "修改模板专题ID",
            description = "修改模板专题ID",
            example = "xiuGaiMoBanZhuanTiId"
    )
    @GromaMeta(
            id = "abccc6d62c2a464f81dda08401fad9ca",
            zhName = "修改模板专题ID",
            kind = "FIELD"
    )
    private String xiuGaiMoBanZhuanTiId = "";

    /**
     * 修改报告模板配置（方圆对象成员原名：修改报告模板配置）
     */
    @Schema(
            title = "修改报告模板配置",
            description = "修改报告模板配置",
            example = "xiuGaiBaoGaoMoBanPeiZhi_01"
    )
    @GromaMeta(
            id = "aab329166c8244c8bc81737aafa12a20",
            zhName = "修改报告模板配置",
            kind = "FIELD"
    )
    private BaoGaoMoBanPeiZhiEntity xiuGaiBaoGaoMoBanPeiZhi = null;

    /**
     * 节点ID（方圆属性成员原名：节点ID）
     */
    @Schema(
            title = "节点ID",
            description = "节点ID",
            example = "jieDianId"
    )
    @GromaMeta(
            id = "f7064e8fb45c46a2a953088fe25445c3",
            zhName = "节点ID",
            kind = "FIELD"
    )
    private String jieDianId = "";

    /**
     * 模板配置所属专题ID（方圆属性成员原名：模板配置所属专题ID）
     */
    @Schema(
            title = "模板配置所属专题ID",
            description = "模板配置所属专题ID",
            example = "moBanPeiZhiSuoShuZhuanTiId"
    )
    @GromaMeta(
            id = "05deb49bbbea47969f53884bfb96639e",
            zhName = "模板配置所属专题ID",
            kind = "FIELD"
    )
    private String moBanPeiZhiSuoShuZhuanTiId = "";

    /**
     * 报告中心列表（方圆属性成员原名：报告中心列表）
     */
    @Schema(
            title = "报告中心列表",
            description = "报告中心列表",
            example = "[]"
    )
    @GromaMeta(
            id = "3769cef76c514bdd9f1bfd84f011b4e6",
            zhName = "报告中心列表",
            kind = "FIELD"
    )
    private List<BaoGaoEntity> baoGaoZhongXinList = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 热点舆情列表（方圆属性成员原名：热点舆情列表）
     */
    @Schema(
            title = "热点舆情列表",
            description = "热点舆情列表",
            example = "[]"
    )
    @GromaMeta(
            id = "25c75d6683574108b65666e3fd5c46a5",
            zhName = "热点舆情列表",
            kind = "FIELD"
    )
    private List<BaoGaoEntity> reDianYuQingList = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 报告生成配置1（方圆对象成员原名：报告生成配置1）
     */
    @Schema(
            title = "报告生成配置1",
            description = "报告生成配置1",
            example = "baoGaoGeneratePeiZhi1_01"
    )
    @GromaMeta(
            id = "88ca224fca8f460c9dda43f6298529db",
            zhName = "报告生成配置1",
            kind = "FIELD"
    )
    private BaoGaoGeneratePeiZhiEntity baoGaoGeneratePeiZhi1 = null;

    /**
     * 事件ID（方圆属性成员原名：事件ID）
     */
    @Schema(
            title = "事件ID",
            description = "事件ID",
            example = "shiJianId"
    )
    @GromaMeta(
            id = "169f3d542f1241bfa8175839bab843f0",
            zhName = "事件ID",
            kind = "FIELD"
    )
    private String shiJianId = "";

    /**
     * 事件状态（方圆属性成员原名：事件状态）
     */
    @Schema(
            title = "事件状态",
            description = "事件状态",
            example = "shiJianState"
    )
    @GromaMeta(
            id = "0769a1c67b0a4aabbf3dfdfd5be2a3a6",
            zhName = "事件状态",
            kind = "FIELD"
    )
    private String shiJianState = "";

    /**
     * 任务ID（方圆属性成员原名：任务ID）
     */
    @Schema(
            title = "任务ID",
            description = "任务ID",
            example = "taskId"
    )
    @GromaMeta(
            id = "ba8751c90c654a2aa0543ef8659d6e59",
            zhName = "任务ID",
            kind = "FIELD"
    )
    private String taskId = "";

    /**
     * 任务状态（方圆属性成员原名：任务状态）
     */
    @Schema(
            title = "任务状态",
            description = "任务状态",
            example = "taskState"
    )
    @GromaMeta(
            id = "5abfcee8bd7d49048bc2e2e0a22931ed",
            zhName = "任务状态",
            kind = "FIELD"
    )
    private String taskState = "";

    /**
     * 任务详情ID（方圆属性成员原名：任务详情ID）
     */
    @Schema(
            title = "任务详情ID",
            description = "任务详情ID",
            example = "taskXiangQingId"
    )
    @GromaMeta(
            id = "8fc66a238ea74a78a3ba25b2a22bb1b6",
            zhName = "任务详情ID",
            kind = "FIELD"
    )
    private String taskXiangQingId = "";

    /**
     * 定时报告任务详情（方圆对象成员原名：定时报告任务详情）
     */
    @Schema(
            title = "定时报告任务详情",
            description = "定时报告任务详情",
            example = "dingShiBaoGaoTaskXiangQing_01"
    )
    @GromaMeta(
            id = "de26077c48514602b9f5e2ddf8b842ca",
            zhName = "定时报告任务详情",
            kind = "FIELD"
    )
    private DingShiBaoGaoTaskEntity dingShiBaoGaoTaskXiangQing = null;

    /**
     * 规则详情ID（方圆属性成员原名：规则详情ID）
     */
    @Schema(
            title = "规则详情ID",
            description = "规则详情ID",
            example = "guiZeXiangQingId"
    )
    @GromaMeta(
            id = "3a279d0ebfc148ef80291ea73ff327dd",
            zhName = "规则详情ID",
            kind = "FIELD"
    )
    private String guiZeXiangQingId = "";

    /**
     * 事件推送规则详情（方圆对象成员原名：事件推送规则详情）
     */
    @Schema(
            title = "事件推送规则详情",
            description = "事件推送规则详情",
            example = "shiJianTuiSongGuiZeXiangQing_01"
    )
    @GromaMeta(
            id = "5004009a4a2b4c92bc0cc0120918becd",
            zhName = "事件推送规则详情",
            kind = "FIELD"
    )
    private ShiJianTuiSongGuiZeEntity shiJianTuiSongGuiZeXiangQing = null;

    /**
     * 删除规则ID（方圆属性成员原名：删除规则ID）
     */
    @Schema(
            title = "删除规则ID",
            description = "删除规则ID",
            example = "shanChuGuiZeId"
    )
    @GromaMeta(
            id = "c535e97a143f4894bf702857a84c2339",
            zhName = "删除规则ID",
            kind = "FIELD"
    )
    private String shanChuGuiZeId = "";

    /**
     * 删除任务ID（方圆属性成员原名：删除任务ID）
     */
    @Schema(
            title = "删除任务ID",
            description = "删除任务ID",
            example = "shanChuTaskId"
    )
    @GromaMeta(
            id = "a3213b8bf2004e2396e364287676ffb6",
            zhName = "删除任务ID",
            kind = "FIELD"
    )
    private String shanChuTaskId = "";

    /**
     * 修改规则ID（方圆属性成员原名：修改规则ID）
     */
    @Schema(
            title = "修改规则ID",
            description = "修改规则ID",
            example = "xiuGaiGuiZeId"
    )
    @GromaMeta(
            id = "438fb82feed747bab55280a3f9fcdc36",
            zhName = "修改规则ID",
            kind = "FIELD"
    )
    private String xiuGaiGuiZeId = "";

    /**
     * 事件修改内容（方圆属性成员原名：事件修改内容）
     */
    @Schema(
            title = "事件修改内容",
            description = "事件修改内容",
            example = "shiJianXiuGaiContent"
    )
    @GromaMeta(
            id = "1e89e5139e6e4ae2beb14f3832dd515f",
            zhName = "事件修改内容",
            kind = "FIELD"
    )
    private String shiJianXiuGaiContent = "";

    /**
     * 修改任务ID（方圆属性成员原名：修改任务ID）
     */
    @Schema(
            title = "修改任务ID",
            description = "修改任务ID",
            example = "xiuGaiTaskId"
    )
    @GromaMeta(
            id = "68ee1bdbe1624819a890d661735e45d5",
            zhName = "修改任务ID",
            kind = "FIELD"
    )
    private String xiuGaiTaskId = "";

    /**
     * 修改定时报告任务（方圆对象成员原名：修改定时报告任务）
     */
    @Schema(
            title = "修改定时报告任务",
            description = "修改定时报告任务",
            example = "xiuGaiDingShiBaoGaoTask_01"
    )
    @GromaMeta(
            id = "58df91fb73bc4bcda1ccc0388a7c0395",
            zhName = "修改定时报告任务",
            kind = "FIELD"
    )
    private DingShiBaoGaoTaskEntity xiuGaiDingShiBaoGaoTask = null;

    /**
     * 模板生成要求（方圆属性成员原名：模板生成要求）
     */
    @Schema(
            title = "模板生成要求",
            description = "模板生成要求",
            example = "moBanGenerateYaoQiu"
    )
    @GromaMeta(
            id = "23bb27ae630144389fa2ae05aa65e888",
            zhName = "模板生成要求",
            kind = "FIELD"
    )
    private String moBanGenerateYaoQiu = "";

    /**
     * AI修改配置专题ID（方圆属性成员原名：AI修改配置专题ID）
     */
    @Schema(
            title = "AI修改配置专题ID",
            description = "AI修改配置专题ID",
            example = "aiXiuGaiPeiZhiZhuanTiId"
    )
    @GromaMeta(
            id = "12379accb9754aab91121488c44d37f9",
            zhName = "AI修改配置专题ID",
            kind = "FIELD"
    )
    private String aiXiuGaiPeiZhiZhuanTiId = "";

    /**
     * AI修改配置专题名称（方圆属性成员原名：AI修改配置专题名称）
     */
    @Schema(
            title = "AI修改配置专题名称",
            description = "AI修改配置专题名称",
            example = "aiXiuGaiPeiZhiZhuanTiName"
    )
    @GromaMeta(
            id = "4e21526d0c0541b6ba5beef28585ad06",
            zhName = "AI修改配置专题名称",
            kind = "FIELD"
    )
    private String aiXiuGaiPeiZhiZhuanTiName = "";

    /**
     * AI修改配置描述（方圆属性成员原名：AI修改配置描述）
     */
    @Schema(
            title = "AI修改配置描述",
            description = "AI修改配置描述",
            example = "aiXiuGaiPeiZhiMiaoShu"
    )
    @GromaMeta(
            id = "1390b0abdb8d4322a6cfee55e6274490",
            zhName = "AI修改配置描述",
            kind = "FIELD"
    )
    private String aiXiuGaiPeiZhiMiaoShu = "";

    /**
     * AI会话ID（方圆属性成员原名：AI会话ID）
     */
    @Schema(
            title = "AI会话ID",
            description = "AI会话ID",
            example = "aiHuiHuaId"
    )
    @GromaMeta(
            id = "65a14319052c4c808359b7dbbdd524e1",
            zhName = "AI会话ID",
            kind = "FIELD"
    )
    private String aiHuiHuaId = "";

    /**
     * AI思考过程（方圆属性成员原名：AI思考过程）
     */
    @Schema(
            title = "AI思考过程",
            description = "AI思考过程",
            example = "aiSiKaoProcedure"
    )
    @GromaMeta(
            id = "7ec2b014030043f6ad10f6fb0a48126d",
            zhName = "AI思考过程",
            kind = "FIELD"
    )
    private String aiSiKaoProcedure = "";

    /**
     * AI问答结果（方圆属性成员原名：AI问答结果）
     */
    @Schema(
            title = "AI问答结果",
            description = "AI问答结果",
            example = "aiWenDaResult"
    )
    @GromaMeta(
            id = "a3aa719cdfb842a3ad893c341c530885",
            zhName = "AI问答结果",
            kind = "FIELD"
    )
    private String aiWenDaResult = "";

    /**
     * AI会话记录管理（方圆对象成员原名：AI会话记录管理）
     */
    @Schema(
            title = "AI会话记录管理",
            description = "AI会话记录管理",
            example = "aiSessionRecordManager_01"
    )
    @GromaMeta(
            id = "9cd5acf3a75842078b51c8542e737fa4",
            zhName = "AI会话记录管理",
            kind = "FIELD"
    )
    private SessionRecordManagerEntity aiSessionRecordManager = null;

    /**
     * 情报采集1（方圆对象成员原名：情报采集1）
     */
    @Schema(
            title = "情报采集1",
            description = "情报采集1",
            example = "qingBaoCaiJi1_01"
    )
    @GromaMeta(
            id = "3e4b1fa6008a462ca3d5b3cb1b3265a1",
            zhName = "情报采集1",
            kind = "FIELD"
    )
    private QingBaoCaiJiEntity qingBaoCaiJi1 = null;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public DefaultSceneEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "DefaultScene";
    }

    @Override
    public String getTypeZhName() {
        return "默认场景";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getBaoGaoId() {
        return this.baoGaoId;
    }

    /**
     * 写入报告ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBaoGaoId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.baoGaoId, value)) {
            return;
        }
        String before = this.baoGaoId;
        this.baoGaoId = value;
        markDirty(0);
        ctx.onMemberChanged(this, "39c57a30005c4866a61500ec83362323", before, value);
    }

    /**
     * 直接写入报告ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setBaoGaoId(String value) {
        this.baoGaoId = value;
    }

    @Override
    public ZhiNengWenDaBaoGaoEntity getZhiNengWenDaBaoGao1() {
        return this.zhiNengWenDaBaoGao1;
    }

    /**
     * 写入智能问答报告1并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhiNengWenDaBaoGao1(ZhiNengWenDaBaoGaoEntity value, GromaWorldContext ctx) {
        if (this.zhiNengWenDaBaoGao1 == value) {
            return;
        }
        ZhiNengWenDaBaoGaoEntity before = this.zhiNengWenDaBaoGao1;
        this.zhiNengWenDaBaoGao1 = value;
        markDirty(1);
        ctx.onMemberChanged(this, "2a61a2fe750041cd80b24b6e13c6aea0", before, value);
    }

    @Override
    public String getYongHuTiChuWenTi() {
        return this.yongHuTiChuWenTi;
    }

    /**
     * 写入用户提出问题并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setYongHuTiChuWenTi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.yongHuTiChuWenTi, value)) {
            return;
        }
        String before = this.yongHuTiChuWenTi;
        this.yongHuTiChuWenTi = value;
        markDirty(2);
        ctx.onMemberChanged(this, "3faf108393ab481288b87b6c0b2b763f", before, value);
    }

    /**
     * 直接写入用户提出问题（不发事件；仅用于初始化与对象创建期）
     */
    public void setYongHuTiChuWenTi(String value) {
        this.yongHuTiChuWenTi = value;
    }

    @Override
    public String getWenDaSiKaoContent() {
        return this.wenDaSiKaoContent;
    }

    /**
     * 写入问答思考内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setWenDaSiKaoContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.wenDaSiKaoContent, value)) {
            return;
        }
        String before = this.wenDaSiKaoContent;
        this.wenDaSiKaoContent = value;
        markDirty(3);
        ctx.onMemberChanged(this, "51eb222a9cd84fc9964720595273a43b", before, value);
    }

    /**
     * 直接写入问答思考内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setWenDaSiKaoContent(String value) {
        this.wenDaSiKaoContent = value;
    }

    @Override
    public String getZhuanTiName() {
        return this.zhuanTiName;
    }

    /**
     * 写入专题名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhuanTiName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhuanTiName, value)) {
            return;
        }
        String before = this.zhuanTiName;
        this.zhuanTiName = value;
        markDirty(4);
        ctx.onMemberChanged(this, "3ef8f536eac04f9aaca4654caac5371d", before, value);
    }

    /**
     * 直接写入专题名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhuanTiName(String value) {
        this.zhuanTiName = value;
    }

    @Override
    public String getZhuanTiJianJie() {
        return this.zhuanTiJianJie;
    }

    /**
     * 写入专题简介并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhuanTiJianJie(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhuanTiJianJie, value)) {
            return;
        }
        String before = this.zhuanTiJianJie;
        this.zhuanTiJianJie = value;
        markDirty(5);
        ctx.onMemberChanged(this, "e265793dcd5743138551c9636ba75b72", before, value);
    }

    /**
     * 直接写入专题简介（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhuanTiJianJie(String value) {
        this.zhuanTiJianJie = value;
    }

    @Override
    public List<ZhuanTiEntity> getZhuanTiList() {
        return this.zhuanTiList;
    }

    /**
     * 写入专题列表并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhuanTiList(List<ZhuanTiEntity> value, GromaWorldContext ctx) {
        if (this.zhuanTiList == value) {
            return;
        }
        List<ZhuanTiEntity> before = this.zhuanTiList;
        this.zhuanTiList = ObservableEntityList.observed(value, ctx.collectionSink(this, "5c90a609ee374a6ea42e1a90ab117c1d"));
        markDirty(6);
        ctx.onMemberChanged(this, "5c90a609ee374a6ea42e1a90ab117c1d", before, value);
    }

    /**
     * 直接写入专题列表（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhuanTiList(List<ZhuanTiEntity> value) {
        this.zhuanTiList = value;
    }

    @Override
    public DingShiBaoGaoTaskEntity getCreateDingShiBaoGaoTask() {
        return this.createDingShiBaoGaoTask;
    }

    /**
     * 写入创建定时报告任务并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCreateDingShiBaoGaoTask(DingShiBaoGaoTaskEntity value, GromaWorldContext ctx) {
        if (this.createDingShiBaoGaoTask == value) {
            return;
        }
        DingShiBaoGaoTaskEntity before = this.createDingShiBaoGaoTask;
        this.createDingShiBaoGaoTask = value;
        markDirty(7);
        ctx.onMemberChanged(this, "1c3325eb6bfb494a9f380fb0416bd5fa", before, value);
    }

    @Override
    public List<DingShiBaoGaoTaskEntity> getDingShiBaoGaoTaskList() {
        return this.dingShiBaoGaoTaskList;
    }

    /**
     * 写入定时报告任务列表并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setDingShiBaoGaoTaskList(List<DingShiBaoGaoTaskEntity> value,
            GromaWorldContext ctx) {
        if (this.dingShiBaoGaoTaskList == value) {
            return;
        }
        List<DingShiBaoGaoTaskEntity> before = this.dingShiBaoGaoTaskList;
        this.dingShiBaoGaoTaskList = ObservableEntityList.observed(value, ctx.collectionSink(this, "bc4ec9f3065645ebb445d55641119f74"));
        markDirty(8);
        ctx.onMemberChanged(this, "bc4ec9f3065645ebb445d55641119f74", before, value);
    }

    /**
     * 直接写入定时报告任务列表（不发事件；仅用于初始化与对象创建期）
     */
    public void setDingShiBaoGaoTaskList(List<DingShiBaoGaoTaskEntity> value) {
        this.dingShiBaoGaoTaskList = value;
    }

    @Override
    public List<BaoGaoEntity> getReDianShiJianList() {
        return this.reDianShiJianList;
    }

    /**
     * 写入热点事件列表并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setReDianShiJianList(List<BaoGaoEntity> value, GromaWorldContext ctx) {
        if (this.reDianShiJianList == value) {
            return;
        }
        List<BaoGaoEntity> before = this.reDianShiJianList;
        this.reDianShiJianList = ObservableEntityList.observed(value, ctx.collectionSink(this, "fc91da8c861b4bd9af81356b2c5e9d4c"));
        markDirty(9);
        ctx.onMemberChanged(this, "fc91da8c861b4bd9af81356b2c5e9d4c", before, value);
    }

    /**
     * 直接写入热点事件列表（不发事件；仅用于初始化与对象创建期）
     */
    public void setReDianShiJianList(List<BaoGaoEntity> value) {
        this.reDianShiJianList = value;
    }

    @Override
    public ShiJianTuiSongGuiZeEntity getCreateShiJianTuiSongGuiZe() {
        return this.createShiJianTuiSongGuiZe;
    }

    /**
     * 写入创建事件推送规则并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCreateShiJianTuiSongGuiZe(ShiJianTuiSongGuiZeEntity value,
            GromaWorldContext ctx) {
        if (this.createShiJianTuiSongGuiZe == value) {
            return;
        }
        ShiJianTuiSongGuiZeEntity before = this.createShiJianTuiSongGuiZe;
        this.createShiJianTuiSongGuiZe = value;
        markDirty(10);
        ctx.onMemberChanged(this, "8284f4355a1c4056805ce7ca94c3c426", before, value);
    }

    @Override
    public List<ShiJianTuiSongGuiZeEntity> getShiJianTuiSongGuiZeList() {
        return this.shiJianTuiSongGuiZeList;
    }

    /**
     * 写入事件推送规则列表并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShiJianTuiSongGuiZeList(List<ShiJianTuiSongGuiZeEntity> value,
            GromaWorldContext ctx) {
        if (this.shiJianTuiSongGuiZeList == value) {
            return;
        }
        List<ShiJianTuiSongGuiZeEntity> before = this.shiJianTuiSongGuiZeList;
        this.shiJianTuiSongGuiZeList = ObservableEntityList.observed(value, ctx.collectionSink(this, "b0354446bc4c4b82a75d069a60dea559"));
        markDirty(11);
        ctx.onMemberChanged(this, "b0354446bc4c4b82a75d069a60dea559", before, value);
    }

    /**
     * 直接写入事件推送规则列表（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiJianTuiSongGuiZeList(List<ShiJianTuiSongGuiZeEntity> value) {
        this.shiJianTuiSongGuiZeList = value;
    }

    @Override
    public List<BaoGaoEntity> getMeiRiBaoGaoListShuJu() {
        return this.meiRiBaoGaoListShuJu;
    }

    /**
     * 写入每日报告列表数据并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setMeiRiBaoGaoListShuJu(List<BaoGaoEntity> value, GromaWorldContext ctx) {
        if (this.meiRiBaoGaoListShuJu == value) {
            return;
        }
        List<BaoGaoEntity> before = this.meiRiBaoGaoListShuJu;
        this.meiRiBaoGaoListShuJu = ObservableEntityList.observed(value, ctx.collectionSink(this, "2d8cd1371e9a4bcbaf046c815abf5415"));
        markDirty(12);
        ctx.onMemberChanged(this, "2d8cd1371e9a4bcbaf046c815abf5415", before, value);
    }

    /**
     * 直接写入每日报告列表数据（不发事件；仅用于初始化与对象创建期）
     */
    public void setMeiRiBaoGaoListShuJu(List<BaoGaoEntity> value) {
        this.meiRiBaoGaoListShuJu = value;
    }

    @Override
    public BaoGaoEntity getBaoGaoXiangQingShuJu() {
        return this.baoGaoXiangQingShuJu;
    }

    /**
     * 写入报告详情数据并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBaoGaoXiangQingShuJu(BaoGaoEntity value, GromaWorldContext ctx) {
        if (this.baoGaoXiangQingShuJu == value) {
            return;
        }
        BaoGaoEntity before = this.baoGaoXiangQingShuJu;
        this.baoGaoXiangQingShuJu = value;
        markDirty(13);
        ctx.onMemberChanged(this, "3896778a139b4866a9129ef3062ec125", before, value);
    }

    @Override
    public SessionRecordManagerEntity getSessionRecordManager1() {
        return this.sessionRecordManager1;
    }

    /**
     * 写入会话记录管理1并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSessionRecordManager1(SessionRecordManagerEntity value, GromaWorldContext ctx) {
        if (this.sessionRecordManager1 == value) {
            return;
        }
        SessionRecordManagerEntity before = this.sessionRecordManager1;
        this.sessionRecordManager1 = value;
        markDirty(14);
        ctx.onMemberChanged(this, "849eee70289146d9a03e245ffeaedc44", before, value);
    }

    @Override
    public String getSiKaoProcedure() {
        return this.siKaoProcedure;
    }

    /**
     * 写入思考过程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSiKaoProcedure(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.siKaoProcedure, value)) {
            return;
        }
        String before = this.siKaoProcedure;
        this.siKaoProcedure = value;
        markDirty(15);
        ctx.onMemberChanged(this, "1ad79a1a73c94e1d8d50a1e73937affa", before, value);
    }

    /**
     * 直接写入思考过程（不发事件；仅用于初始化与对象创建期）
     */
    public void setSiKaoProcedure(String value) {
        this.siKaoProcedure = value;
    }

    @Override
    public String getCurrentHuiHuaId() {
        return this.currentHuiHuaId;
    }

    /**
     * 写入当前会话ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCurrentHuiHuaId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.currentHuiHuaId, value)) {
            return;
        }
        String before = this.currentHuiHuaId;
        this.currentHuiHuaId = value;
        markDirty(16);
        ctx.onMemberChanged(this, "e5163ace1c444d7e9642a59b73d9b9b5", before, value);
    }

    /**
     * 直接写入当前会话ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setCurrentHuiHuaId(String value) {
        this.currentHuiHuaId = value;
    }

    @Override
    public QingBaoTotalLanEntity getQingBaoTotalLan1() {
        return this.qingBaoTotalLan1;
    }

    /**
     * 写入情报总览1并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setQingBaoTotalLan1(QingBaoTotalLanEntity value, GromaWorldContext ctx) {
        if (this.qingBaoTotalLan1 == value) {
            return;
        }
        QingBaoTotalLanEntity before = this.qingBaoTotalLan1;
        this.qingBaoTotalLan1 = value;
        markDirty(17);
        ctx.onMemberChanged(this, "e29fbf71923e443d841dbd1e3e7e9e7b", before, value);
    }

    @Override
    public String getReDianShiJianTuiSongCount() {
        return this.reDianShiJianTuiSongCount;
    }

    /**
     * 写入热点事件推送数量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setReDianShiJianTuiSongCount(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.reDianShiJianTuiSongCount, value)) {
            return;
        }
        String before = this.reDianShiJianTuiSongCount;
        this.reDianShiJianTuiSongCount = value;
        markDirty(18);
        ctx.onMemberChanged(this, "04944c3223c3463280fc0f44c68b0a3f", before, value);
    }

    /**
     * 直接写入热点事件推送数量（不发事件；仅用于初始化与对象创建期）
     */
    public void setReDianShiJianTuiSongCount(String value) {
        this.reDianShiJianTuiSongCount = value;
    }

    @Override
    public String getBenYueAlreadyGenerateBaoGaoShuCount() {
        return this.benYueAlreadyGenerateBaoGaoShuCount;
    }

    /**
     * 写入本月已生成报告书数量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBenYueAlreadyGenerateBaoGaoShuCount(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.benYueAlreadyGenerateBaoGaoShuCount, value)) {
            return;
        }
        String before = this.benYueAlreadyGenerateBaoGaoShuCount;
        this.benYueAlreadyGenerateBaoGaoShuCount = value;
        markDirty(19);
        ctx.onMemberChanged(this, "5cf9d96823e14042b454b4603f67c167", before, value);
    }

    /**
     * 直接写入本月已生成报告书数量（不发事件；仅用于初始化与对象创建期）
     */
    public void setBenYueAlreadyGenerateBaoGaoShuCount(String value) {
        this.benYueAlreadyGenerateBaoGaoShuCount = value;
    }

    @Override
    public String getJianKongZhuanTiCount() {
        return this.jianKongZhuanTiCount;
    }

    /**
     * 写入监控专题数量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setJianKongZhuanTiCount(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.jianKongZhuanTiCount, value)) {
            return;
        }
        String before = this.jianKongZhuanTiCount;
        this.jianKongZhuanTiCount = value;
        markDirty(20);
        ctx.onMemberChanged(this, "1e52e37fa6cc4f3ca6b83eaaf4027bfc", before, value);
    }

    /**
     * 直接写入监控专题数量（不发事件；仅用于初始化与对象创建期）
     */
    public void setJianKongZhuanTiCount(String value) {
        this.jianKongZhuanTiCount = value;
    }

    @Override
    public String getBenRiNewZengQingBaoCount() {
        return this.benRiNewZengQingBaoCount;
    }

    /**
     * 写入本日新增情报数量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBenRiNewZengQingBaoCount(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.benRiNewZengQingBaoCount, value)) {
            return;
        }
        String before = this.benRiNewZengQingBaoCount;
        this.benRiNewZengQingBaoCount = value;
        markDirty(21);
        ctx.onMemberChanged(this, "febbb5de6af54d819b811a135c30c2b9", before, value);
    }

    /**
     * 直接写入本日新增情报数量（不发事件；仅用于初始化与对象创建期）
     */
    public void setBenRiNewZengQingBaoCount(String value) {
        this.benRiNewZengQingBaoCount = value;
    }

    @Override
    public ZhuanTiPeiZhiEntity getZhuanTiPeiZhi1() {
        return this.zhuanTiPeiZhi1;
    }

    /**
     * 写入专题配置1并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhuanTiPeiZhi1(ZhuanTiPeiZhiEntity value, GromaWorldContext ctx) {
        if (this.zhuanTiPeiZhi1 == value) {
            return;
        }
        ZhuanTiPeiZhiEntity before = this.zhuanTiPeiZhi1;
        this.zhuanTiPeiZhi1 = value;
        markDirty(22);
        ctx.onMemberChanged(this, "27bf77b7bed54df2a09c3bcdc2b6f85b", before, value);
    }

    @Override
    public String getZhuanTiId() {
        return this.zhuanTiId;
    }

    /**
     * 写入专题ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhuanTiId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhuanTiId, value)) {
            return;
        }
        String before = this.zhuanTiId;
        this.zhuanTiId = value;
        markDirty(23);
        ctx.onMemberChanged(this, "99affb716f4c4f36a55784f3169ea4d0", before, value);
    }

    /**
     * 直接写入专题ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhuanTiId(String value) {
        this.zhuanTiId = value;
    }

    @Override
    public String getXiuGaiZhuanTiId() {
        return this.xiuGaiZhuanTiId;
    }

    /**
     * 写入修改专题ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXiuGaiZhuanTiId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.xiuGaiZhuanTiId, value)) {
            return;
        }
        String before = this.xiuGaiZhuanTiId;
        this.xiuGaiZhuanTiId = value;
        markDirty(24);
        ctx.onMemberChanged(this, "b60e3cc488804ed99245b73c5e0de3e2", before, value);
    }

    /**
     * 直接写入修改专题ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setXiuGaiZhuanTiId(String value) {
        this.xiuGaiZhuanTiId = value;
    }

    @Override
    public String getXiuGaiZhuanTiName() {
        return this.xiuGaiZhuanTiName;
    }

    /**
     * 写入修改专题名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXiuGaiZhuanTiName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.xiuGaiZhuanTiName, value)) {
            return;
        }
        String before = this.xiuGaiZhuanTiName;
        this.xiuGaiZhuanTiName = value;
        markDirty(25);
        ctx.onMemberChanged(this, "644c72998e874ec6b943d857f63b047c", before, value);
    }

    /**
     * 直接写入修改专题名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setXiuGaiZhuanTiName(String value) {
        this.xiuGaiZhuanTiName = value;
    }

    @Override
    public String getXiuGaiZhuanTiYaoQiu() {
        return this.xiuGaiZhuanTiYaoQiu;
    }

    /**
     * 写入修改专题要求并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXiuGaiZhuanTiYaoQiu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.xiuGaiZhuanTiYaoQiu, value)) {
            return;
        }
        String before = this.xiuGaiZhuanTiYaoQiu;
        this.xiuGaiZhuanTiYaoQiu = value;
        markDirty(26);
        ctx.onMemberChanged(this, "8555f725257e4cb0b5bd174bb183c224", before, value);
    }

    /**
     * 直接写入修改专题要求（不发事件；仅用于初始化与对象创建期）
     */
    public void setXiuGaiZhuanTiYaoQiu(String value) {
        this.xiuGaiZhuanTiYaoQiu = value;
    }

    @Override
    public String getMoBanZhuanTiId() {
        return this.moBanZhuanTiId;
    }

    /**
     * 写入模板专题ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setMoBanZhuanTiId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.moBanZhuanTiId, value)) {
            return;
        }
        String before = this.moBanZhuanTiId;
        this.moBanZhuanTiId = value;
        markDirty(27);
        ctx.onMemberChanged(this, "35f525995d5f4a65ba5900d3147ce4c4", before, value);
    }

    /**
     * 直接写入模板专题ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setMoBanZhuanTiId(String value) {
        this.moBanZhuanTiId = value;
    }

    @Override
    public ZhuanTiEntity getZhuanTiXiangQing() {
        return this.zhuanTiXiangQing;
    }

    /**
     * 写入专题详情并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhuanTiXiangQing(ZhuanTiEntity value, GromaWorldContext ctx) {
        if (this.zhuanTiXiangQing == value) {
            return;
        }
        ZhuanTiEntity before = this.zhuanTiXiangQing;
        this.zhuanTiXiangQing = value;
        markDirty(28);
        ctx.onMemberChanged(this, "c1ba9751fb09404bbf39f9c35efe11ae", before, value);
    }

    @Override
    public List<BaoGaoMoBanPeiZhiEntity> getBaoGaoMoBanPeiZhiShuJu() {
        return this.baoGaoMoBanPeiZhiShuJu;
    }

    /**
     * 写入报告模板配置数据并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBaoGaoMoBanPeiZhiShuJu(List<BaoGaoMoBanPeiZhiEntity> value,
            GromaWorldContext ctx) {
        if (this.baoGaoMoBanPeiZhiShuJu == value) {
            return;
        }
        List<BaoGaoMoBanPeiZhiEntity> before = this.baoGaoMoBanPeiZhiShuJu;
        this.baoGaoMoBanPeiZhiShuJu = ObservableEntityList.observed(value, ctx.collectionSink(this, "f7469bff66494683ba2ae79f60b3b1b2"));
        markDirty(29);
        ctx.onMemberChanged(this, "f7469bff66494683ba2ae79f60b3b1b2", before, value);
    }

    /**
     * 直接写入报告模板配置数据（不发事件；仅用于初始化与对象创建期）
     */
    public void setBaoGaoMoBanPeiZhiShuJu(List<BaoGaoMoBanPeiZhiEntity> value) {
        this.baoGaoMoBanPeiZhiShuJu = value;
    }

    @Override
    public BaoGaoMoBanPeiZhiEntity getNewZengBaoGaoMoBanPeiZhi() {
        return this.newZengBaoGaoMoBanPeiZhi;
    }

    /**
     * 写入新增报告模板配置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setNewZengBaoGaoMoBanPeiZhi(BaoGaoMoBanPeiZhiEntity value, GromaWorldContext ctx) {
        if (this.newZengBaoGaoMoBanPeiZhi == value) {
            return;
        }
        BaoGaoMoBanPeiZhiEntity before = this.newZengBaoGaoMoBanPeiZhi;
        this.newZengBaoGaoMoBanPeiZhi = value;
        markDirty(30);
        ctx.onMemberChanged(this, "18d338083f3b45cf8dbde87d28406411", before, value);
    }

    @Override
    public String getXiuGaiMoBanZhuanTiId() {
        return this.xiuGaiMoBanZhuanTiId;
    }

    /**
     * 写入修改模板专题ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXiuGaiMoBanZhuanTiId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.xiuGaiMoBanZhuanTiId, value)) {
            return;
        }
        String before = this.xiuGaiMoBanZhuanTiId;
        this.xiuGaiMoBanZhuanTiId = value;
        markDirty(31);
        ctx.onMemberChanged(this, "abccc6d62c2a464f81dda08401fad9ca", before, value);
    }

    /**
     * 直接写入修改模板专题ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setXiuGaiMoBanZhuanTiId(String value) {
        this.xiuGaiMoBanZhuanTiId = value;
    }

    @Override
    public BaoGaoMoBanPeiZhiEntity getXiuGaiBaoGaoMoBanPeiZhi() {
        return this.xiuGaiBaoGaoMoBanPeiZhi;
    }

    /**
     * 写入修改报告模板配置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXiuGaiBaoGaoMoBanPeiZhi(BaoGaoMoBanPeiZhiEntity value, GromaWorldContext ctx) {
        if (this.xiuGaiBaoGaoMoBanPeiZhi == value) {
            return;
        }
        BaoGaoMoBanPeiZhiEntity before = this.xiuGaiBaoGaoMoBanPeiZhi;
        this.xiuGaiBaoGaoMoBanPeiZhi = value;
        markDirty(32);
        ctx.onMemberChanged(this, "aab329166c8244c8bc81737aafa12a20", before, value);
    }

    @Override
    public String getJieDianId() {
        return this.jieDianId;
    }

    /**
     * 写入节点ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setJieDianId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.jieDianId, value)) {
            return;
        }
        String before = this.jieDianId;
        this.jieDianId = value;
        markDirty(33);
        ctx.onMemberChanged(this, "f7064e8fb45c46a2a953088fe25445c3", before, value);
    }

    /**
     * 直接写入节点ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setJieDianId(String value) {
        this.jieDianId = value;
    }

    @Override
    public String getMoBanPeiZhiSuoShuZhuanTiId() {
        return this.moBanPeiZhiSuoShuZhuanTiId;
    }

    /**
     * 写入模板配置所属专题ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setMoBanPeiZhiSuoShuZhuanTiId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.moBanPeiZhiSuoShuZhuanTiId, value)) {
            return;
        }
        String before = this.moBanPeiZhiSuoShuZhuanTiId;
        this.moBanPeiZhiSuoShuZhuanTiId = value;
        markDirty(34);
        ctx.onMemberChanged(this, "05deb49bbbea47969f53884bfb96639e", before, value);
    }

    /**
     * 直接写入模板配置所属专题ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setMoBanPeiZhiSuoShuZhuanTiId(String value) {
        this.moBanPeiZhiSuoShuZhuanTiId = value;
    }

    @Override
    public List<BaoGaoEntity> getBaoGaoZhongXinList() {
        return this.baoGaoZhongXinList;
    }

    /**
     * 写入报告中心列表并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBaoGaoZhongXinList(List<BaoGaoEntity> value, GromaWorldContext ctx) {
        if (this.baoGaoZhongXinList == value) {
            return;
        }
        List<BaoGaoEntity> before = this.baoGaoZhongXinList;
        this.baoGaoZhongXinList = ObservableEntityList.observed(value, ctx.collectionSink(this, "3769cef76c514bdd9f1bfd84f011b4e6"));
        markDirty(35);
        ctx.onMemberChanged(this, "3769cef76c514bdd9f1bfd84f011b4e6", before, value);
    }

    /**
     * 直接写入报告中心列表（不发事件；仅用于初始化与对象创建期）
     */
    public void setBaoGaoZhongXinList(List<BaoGaoEntity> value) {
        this.baoGaoZhongXinList = value;
    }

    @Override
    public List<BaoGaoEntity> getReDianYuQingList() {
        return this.reDianYuQingList;
    }

    /**
     * 写入热点舆情列表并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setReDianYuQingList(List<BaoGaoEntity> value, GromaWorldContext ctx) {
        if (this.reDianYuQingList == value) {
            return;
        }
        List<BaoGaoEntity> before = this.reDianYuQingList;
        this.reDianYuQingList = ObservableEntityList.observed(value, ctx.collectionSink(this, "25c75d6683574108b65666e3fd5c46a5"));
        markDirty(36);
        ctx.onMemberChanged(this, "25c75d6683574108b65666e3fd5c46a5", before, value);
    }

    /**
     * 直接写入热点舆情列表（不发事件；仅用于初始化与对象创建期）
     */
    public void setReDianYuQingList(List<BaoGaoEntity> value) {
        this.reDianYuQingList = value;
    }

    @Override
    public BaoGaoGeneratePeiZhiEntity getBaoGaoGeneratePeiZhi1() {
        return this.baoGaoGeneratePeiZhi1;
    }

    /**
     * 写入报告生成配置1并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBaoGaoGeneratePeiZhi1(BaoGaoGeneratePeiZhiEntity value, GromaWorldContext ctx) {
        if (this.baoGaoGeneratePeiZhi1 == value) {
            return;
        }
        BaoGaoGeneratePeiZhiEntity before = this.baoGaoGeneratePeiZhi1;
        this.baoGaoGeneratePeiZhi1 = value;
        markDirty(37);
        ctx.onMemberChanged(this, "88ca224fca8f460c9dda43f6298529db", before, value);
    }

    @Override
    public String getShiJianId() {
        return this.shiJianId;
    }

    /**
     * 写入事件ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShiJianId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shiJianId, value)) {
            return;
        }
        String before = this.shiJianId;
        this.shiJianId = value;
        markDirty(38);
        ctx.onMemberChanged(this, "169f3d542f1241bfa8175839bab843f0", before, value);
    }

    /**
     * 直接写入事件ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiJianId(String value) {
        this.shiJianId = value;
    }

    @Override
    public String getShiJianState() {
        return this.shiJianState;
    }

    /**
     * 写入事件状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShiJianState(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shiJianState, value)) {
            return;
        }
        String before = this.shiJianState;
        this.shiJianState = value;
        markDirty(39);
        ctx.onMemberChanged(this, "0769a1c67b0a4aabbf3dfdfd5be2a3a6", before, value);
    }

    /**
     * 直接写入事件状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiJianState(String value) {
        this.shiJianState = value;
    }

    @Override
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * 写入任务ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTaskId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.taskId, value)) {
            return;
        }
        String before = this.taskId;
        this.taskId = value;
        markDirty(40);
        ctx.onMemberChanged(this, "ba8751c90c654a2aa0543ef8659d6e59", before, value);
    }

    /**
     * 直接写入任务ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setTaskId(String value) {
        this.taskId = value;
    }

    @Override
    public String getTaskState() {
        return this.taskState;
    }

    /**
     * 写入任务状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTaskState(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.taskState, value)) {
            return;
        }
        String before = this.taskState;
        this.taskState = value;
        markDirty(41);
        ctx.onMemberChanged(this, "5abfcee8bd7d49048bc2e2e0a22931ed", before, value);
    }

    /**
     * 直接写入任务状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setTaskState(String value) {
        this.taskState = value;
    }

    @Override
    public String getTaskXiangQingId() {
        return this.taskXiangQingId;
    }

    /**
     * 写入任务详情ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTaskXiangQingId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.taskXiangQingId, value)) {
            return;
        }
        String before = this.taskXiangQingId;
        this.taskXiangQingId = value;
        markDirty(42);
        ctx.onMemberChanged(this, "8fc66a238ea74a78a3ba25b2a22bb1b6", before, value);
    }

    /**
     * 直接写入任务详情ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setTaskXiangQingId(String value) {
        this.taskXiangQingId = value;
    }

    @Override
    public DingShiBaoGaoTaskEntity getDingShiBaoGaoTaskXiangQing() {
        return this.dingShiBaoGaoTaskXiangQing;
    }

    /**
     * 写入定时报告任务详情并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setDingShiBaoGaoTaskXiangQing(DingShiBaoGaoTaskEntity value,
            GromaWorldContext ctx) {
        if (this.dingShiBaoGaoTaskXiangQing == value) {
            return;
        }
        DingShiBaoGaoTaskEntity before = this.dingShiBaoGaoTaskXiangQing;
        this.dingShiBaoGaoTaskXiangQing = value;
        markDirty(43);
        ctx.onMemberChanged(this, "de26077c48514602b9f5e2ddf8b842ca", before, value);
    }

    @Override
    public String getGuiZeXiangQingId() {
        return this.guiZeXiangQingId;
    }

    /**
     * 写入规则详情ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGuiZeXiangQingId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.guiZeXiangQingId, value)) {
            return;
        }
        String before = this.guiZeXiangQingId;
        this.guiZeXiangQingId = value;
        markDirty(44);
        ctx.onMemberChanged(this, "3a279d0ebfc148ef80291ea73ff327dd", before, value);
    }

    /**
     * 直接写入规则详情ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setGuiZeXiangQingId(String value) {
        this.guiZeXiangQingId = value;
    }

    @Override
    public ShiJianTuiSongGuiZeEntity getShiJianTuiSongGuiZeXiangQing() {
        return this.shiJianTuiSongGuiZeXiangQing;
    }

    /**
     * 写入事件推送规则详情并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShiJianTuiSongGuiZeXiangQing(ShiJianTuiSongGuiZeEntity value,
            GromaWorldContext ctx) {
        if (this.shiJianTuiSongGuiZeXiangQing == value) {
            return;
        }
        ShiJianTuiSongGuiZeEntity before = this.shiJianTuiSongGuiZeXiangQing;
        this.shiJianTuiSongGuiZeXiangQing = value;
        markDirty(45);
        ctx.onMemberChanged(this, "5004009a4a2b4c92bc0cc0120918becd", before, value);
    }

    @Override
    public String getShanChuGuiZeId() {
        return this.shanChuGuiZeId;
    }

    /**
     * 写入删除规则ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShanChuGuiZeId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shanChuGuiZeId, value)) {
            return;
        }
        String before = this.shanChuGuiZeId;
        this.shanChuGuiZeId = value;
        markDirty(46);
        ctx.onMemberChanged(this, "c535e97a143f4894bf702857a84c2339", before, value);
    }

    /**
     * 直接写入删除规则ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setShanChuGuiZeId(String value) {
        this.shanChuGuiZeId = value;
    }

    @Override
    public String getShanChuTaskId() {
        return this.shanChuTaskId;
    }

    /**
     * 写入删除任务ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShanChuTaskId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shanChuTaskId, value)) {
            return;
        }
        String before = this.shanChuTaskId;
        this.shanChuTaskId = value;
        markDirty(47);
        ctx.onMemberChanged(this, "a3213b8bf2004e2396e364287676ffb6", before, value);
    }

    /**
     * 直接写入删除任务ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setShanChuTaskId(String value) {
        this.shanChuTaskId = value;
    }

    @Override
    public String getXiuGaiGuiZeId() {
        return this.xiuGaiGuiZeId;
    }

    /**
     * 写入修改规则ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXiuGaiGuiZeId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.xiuGaiGuiZeId, value)) {
            return;
        }
        String before = this.xiuGaiGuiZeId;
        this.xiuGaiGuiZeId = value;
        markDirty(48);
        ctx.onMemberChanged(this, "438fb82feed747bab55280a3f9fcdc36", before, value);
    }

    /**
     * 直接写入修改规则ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setXiuGaiGuiZeId(String value) {
        this.xiuGaiGuiZeId = value;
    }

    @Override
    public String getShiJianXiuGaiContent() {
        return this.shiJianXiuGaiContent;
    }

    /**
     * 写入事件修改内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShiJianXiuGaiContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shiJianXiuGaiContent, value)) {
            return;
        }
        String before = this.shiJianXiuGaiContent;
        this.shiJianXiuGaiContent = value;
        markDirty(49);
        ctx.onMemberChanged(this, "1e89e5139e6e4ae2beb14f3832dd515f", before, value);
    }

    /**
     * 直接写入事件修改内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiJianXiuGaiContent(String value) {
        this.shiJianXiuGaiContent = value;
    }

    @Override
    public String getXiuGaiTaskId() {
        return this.xiuGaiTaskId;
    }

    /**
     * 写入修改任务ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXiuGaiTaskId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.xiuGaiTaskId, value)) {
            return;
        }
        String before = this.xiuGaiTaskId;
        this.xiuGaiTaskId = value;
        markDirty(50);
        ctx.onMemberChanged(this, "68ee1bdbe1624819a890d661735e45d5", before, value);
    }

    /**
     * 直接写入修改任务ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setXiuGaiTaskId(String value) {
        this.xiuGaiTaskId = value;
    }

    @Override
    public DingShiBaoGaoTaskEntity getXiuGaiDingShiBaoGaoTask() {
        return this.xiuGaiDingShiBaoGaoTask;
    }

    /**
     * 写入修改定时报告任务并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXiuGaiDingShiBaoGaoTask(DingShiBaoGaoTaskEntity value, GromaWorldContext ctx) {
        if (this.xiuGaiDingShiBaoGaoTask == value) {
            return;
        }
        DingShiBaoGaoTaskEntity before = this.xiuGaiDingShiBaoGaoTask;
        this.xiuGaiDingShiBaoGaoTask = value;
        markDirty(51);
        ctx.onMemberChanged(this, "58df91fb73bc4bcda1ccc0388a7c0395", before, value);
    }

    @Override
    public String getMoBanGenerateYaoQiu() {
        return this.moBanGenerateYaoQiu;
    }

    /**
     * 写入模板生成要求并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setMoBanGenerateYaoQiu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.moBanGenerateYaoQiu, value)) {
            return;
        }
        String before = this.moBanGenerateYaoQiu;
        this.moBanGenerateYaoQiu = value;
        markDirty(52);
        ctx.onMemberChanged(this, "23bb27ae630144389fa2ae05aa65e888", before, value);
    }

    /**
     * 直接写入模板生成要求（不发事件；仅用于初始化与对象创建期）
     */
    public void setMoBanGenerateYaoQiu(String value) {
        this.moBanGenerateYaoQiu = value;
    }

    @Override
    public String getAiXiuGaiPeiZhiZhuanTiId() {
        return this.aiXiuGaiPeiZhiZhuanTiId;
    }

    /**
     * 写入AI修改配置专题ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAiXiuGaiPeiZhiZhuanTiId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.aiXiuGaiPeiZhiZhuanTiId, value)) {
            return;
        }
        String before = this.aiXiuGaiPeiZhiZhuanTiId;
        this.aiXiuGaiPeiZhiZhuanTiId = value;
        markDirty(53);
        ctx.onMemberChanged(this, "12379accb9754aab91121488c44d37f9", before, value);
    }

    /**
     * 直接写入AI修改配置专题ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setAiXiuGaiPeiZhiZhuanTiId(String value) {
        this.aiXiuGaiPeiZhiZhuanTiId = value;
    }

    @Override
    public String getAiXiuGaiPeiZhiZhuanTiName() {
        return this.aiXiuGaiPeiZhiZhuanTiName;
    }

    /**
     * 写入AI修改配置专题名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAiXiuGaiPeiZhiZhuanTiName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.aiXiuGaiPeiZhiZhuanTiName, value)) {
            return;
        }
        String before = this.aiXiuGaiPeiZhiZhuanTiName;
        this.aiXiuGaiPeiZhiZhuanTiName = value;
        markDirty(54);
        ctx.onMemberChanged(this, "4e21526d0c0541b6ba5beef28585ad06", before, value);
    }

    /**
     * 直接写入AI修改配置专题名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setAiXiuGaiPeiZhiZhuanTiName(String value) {
        this.aiXiuGaiPeiZhiZhuanTiName = value;
    }

    @Override
    public String getAiXiuGaiPeiZhiMiaoShu() {
        return this.aiXiuGaiPeiZhiMiaoShu;
    }

    /**
     * 写入AI修改配置描述并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAiXiuGaiPeiZhiMiaoShu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.aiXiuGaiPeiZhiMiaoShu, value)) {
            return;
        }
        String before = this.aiXiuGaiPeiZhiMiaoShu;
        this.aiXiuGaiPeiZhiMiaoShu = value;
        markDirty(55);
        ctx.onMemberChanged(this, "1390b0abdb8d4322a6cfee55e6274490", before, value);
    }

    /**
     * 直接写入AI修改配置描述（不发事件；仅用于初始化与对象创建期）
     */
    public void setAiXiuGaiPeiZhiMiaoShu(String value) {
        this.aiXiuGaiPeiZhiMiaoShu = value;
    }

    @Override
    public String getAiHuiHuaId() {
        return this.aiHuiHuaId;
    }

    /**
     * 写入AI会话ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAiHuiHuaId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.aiHuiHuaId, value)) {
            return;
        }
        String before = this.aiHuiHuaId;
        this.aiHuiHuaId = value;
        markDirty(56);
        ctx.onMemberChanged(this, "65a14319052c4c808359b7dbbdd524e1", before, value);
    }

    /**
     * 直接写入AI会话ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setAiHuiHuaId(String value) {
        this.aiHuiHuaId = value;
    }

    @Override
    public String getAiSiKaoProcedure() {
        return this.aiSiKaoProcedure;
    }

    /**
     * 写入AI思考过程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAiSiKaoProcedure(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.aiSiKaoProcedure, value)) {
            return;
        }
        String before = this.aiSiKaoProcedure;
        this.aiSiKaoProcedure = value;
        markDirty(57);
        ctx.onMemberChanged(this, "7ec2b014030043f6ad10f6fb0a48126d", before, value);
    }

    /**
     * 直接写入AI思考过程（不发事件；仅用于初始化与对象创建期）
     */
    public void setAiSiKaoProcedure(String value) {
        this.aiSiKaoProcedure = value;
    }

    @Override
    public String getAiWenDaResult() {
        return this.aiWenDaResult;
    }

    /**
     * 写入AI问答结果并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAiWenDaResult(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.aiWenDaResult, value)) {
            return;
        }
        String before = this.aiWenDaResult;
        this.aiWenDaResult = value;
        markDirty(58);
        ctx.onMemberChanged(this, "a3aa719cdfb842a3ad893c341c530885", before, value);
    }

    /**
     * 直接写入AI问答结果（不发事件；仅用于初始化与对象创建期）
     */
    public void setAiWenDaResult(String value) {
        this.aiWenDaResult = value;
    }

    @Override
    public SessionRecordManagerEntity getAiSessionRecordManager() {
        return this.aiSessionRecordManager;
    }

    /**
     * 写入AI会话记录管理并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAiSessionRecordManager(SessionRecordManagerEntity value, GromaWorldContext ctx) {
        if (this.aiSessionRecordManager == value) {
            return;
        }
        SessionRecordManagerEntity before = this.aiSessionRecordManager;
        this.aiSessionRecordManager = value;
        markDirty(59);
        ctx.onMemberChanged(this, "9cd5acf3a75842078b51c8542e737fa4", before, value);
    }

    @Override
    public QingBaoCaiJiEntity getQingBaoCaiJi1() {
        return this.qingBaoCaiJi1;
    }

    /**
     * 写入情报采集1并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setQingBaoCaiJi1(QingBaoCaiJiEntity value, GromaWorldContext ctx) {
        if (this.qingBaoCaiJi1 == value) {
            return;
        }
        QingBaoCaiJiEntity before = this.qingBaoCaiJi1;
        this.qingBaoCaiJi1 = value;
        markDirty(60);
        ctx.onMemberChanged(this, "3e4b1fa6008a462ca3d5b3cb1b3265a1", before, value);
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "39c57a30005c4866a61500ec83362323" -> {
                return this.baoGaoId;
            }
            case "2a61a2fe750041cd80b24b6e13c6aea0" -> {
                return this.zhiNengWenDaBaoGao1;
            }
            case "3faf108393ab481288b87b6c0b2b763f" -> {
                return this.yongHuTiChuWenTi;
            }
            case "51eb222a9cd84fc9964720595273a43b" -> {
                return this.wenDaSiKaoContent;
            }
            case "3ef8f536eac04f9aaca4654caac5371d" -> {
                return this.zhuanTiName;
            }
            case "e265793dcd5743138551c9636ba75b72" -> {
                return this.zhuanTiJianJie;
            }
            case "5c90a609ee374a6ea42e1a90ab117c1d" -> {
                return this.zhuanTiList;
            }
            case "1c3325eb6bfb494a9f380fb0416bd5fa" -> {
                return this.createDingShiBaoGaoTask;
            }
            case "bc4ec9f3065645ebb445d55641119f74" -> {
                return this.dingShiBaoGaoTaskList;
            }
            case "fc91da8c861b4bd9af81356b2c5e9d4c" -> {
                return this.reDianShiJianList;
            }
            case "8284f4355a1c4056805ce7ca94c3c426" -> {
                return this.createShiJianTuiSongGuiZe;
            }
            case "b0354446bc4c4b82a75d069a60dea559" -> {
                return this.shiJianTuiSongGuiZeList;
            }
            case "2d8cd1371e9a4bcbaf046c815abf5415" -> {
                return this.meiRiBaoGaoListShuJu;
            }
            case "3896778a139b4866a9129ef3062ec125" -> {
                return this.baoGaoXiangQingShuJu;
            }
            case "849eee70289146d9a03e245ffeaedc44" -> {
                return this.sessionRecordManager1;
            }
            case "1ad79a1a73c94e1d8d50a1e73937affa" -> {
                return this.siKaoProcedure;
            }
            case "e5163ace1c444d7e9642a59b73d9b9b5" -> {
                return this.currentHuiHuaId;
            }
            case "e29fbf71923e443d841dbd1e3e7e9e7b" -> {
                return this.qingBaoTotalLan1;
            }
            case "04944c3223c3463280fc0f44c68b0a3f" -> {
                return this.reDianShiJianTuiSongCount;
            }
            case "5cf9d96823e14042b454b4603f67c167" -> {
                return this.benYueAlreadyGenerateBaoGaoShuCount;
            }
            case "1e52e37fa6cc4f3ca6b83eaaf4027bfc" -> {
                return this.jianKongZhuanTiCount;
            }
            case "febbb5de6af54d819b811a135c30c2b9" -> {
                return this.benRiNewZengQingBaoCount;
            }
            case "27bf77b7bed54df2a09c3bcdc2b6f85b" -> {
                return this.zhuanTiPeiZhi1;
            }
            case "99affb716f4c4f36a55784f3169ea4d0" -> {
                return this.zhuanTiId;
            }
            case "b60e3cc488804ed99245b73c5e0de3e2" -> {
                return this.xiuGaiZhuanTiId;
            }
            case "644c72998e874ec6b943d857f63b047c" -> {
                return this.xiuGaiZhuanTiName;
            }
            case "8555f725257e4cb0b5bd174bb183c224" -> {
                return this.xiuGaiZhuanTiYaoQiu;
            }
            case "35f525995d5f4a65ba5900d3147ce4c4" -> {
                return this.moBanZhuanTiId;
            }
            case "c1ba9751fb09404bbf39f9c35efe11ae" -> {
                return this.zhuanTiXiangQing;
            }
            case "f7469bff66494683ba2ae79f60b3b1b2" -> {
                return this.baoGaoMoBanPeiZhiShuJu;
            }
            case "18d338083f3b45cf8dbde87d28406411" -> {
                return this.newZengBaoGaoMoBanPeiZhi;
            }
            case "abccc6d62c2a464f81dda08401fad9ca" -> {
                return this.xiuGaiMoBanZhuanTiId;
            }
            case "aab329166c8244c8bc81737aafa12a20" -> {
                return this.xiuGaiBaoGaoMoBanPeiZhi;
            }
            case "f7064e8fb45c46a2a953088fe25445c3" -> {
                return this.jieDianId;
            }
            case "05deb49bbbea47969f53884bfb96639e" -> {
                return this.moBanPeiZhiSuoShuZhuanTiId;
            }
            case "3769cef76c514bdd9f1bfd84f011b4e6" -> {
                return this.baoGaoZhongXinList;
            }
            case "25c75d6683574108b65666e3fd5c46a5" -> {
                return this.reDianYuQingList;
            }
            case "88ca224fca8f460c9dda43f6298529db" -> {
                return this.baoGaoGeneratePeiZhi1;
            }
            case "169f3d542f1241bfa8175839bab843f0" -> {
                return this.shiJianId;
            }
            case "0769a1c67b0a4aabbf3dfdfd5be2a3a6" -> {
                return this.shiJianState;
            }
            case "ba8751c90c654a2aa0543ef8659d6e59" -> {
                return this.taskId;
            }
            case "5abfcee8bd7d49048bc2e2e0a22931ed" -> {
                return this.taskState;
            }
            case "8fc66a238ea74a78a3ba25b2a22bb1b6" -> {
                return this.taskXiangQingId;
            }
            case "de26077c48514602b9f5e2ddf8b842ca" -> {
                return this.dingShiBaoGaoTaskXiangQing;
            }
            case "3a279d0ebfc148ef80291ea73ff327dd" -> {
                return this.guiZeXiangQingId;
            }
            case "5004009a4a2b4c92bc0cc0120918becd" -> {
                return this.shiJianTuiSongGuiZeXiangQing;
            }
            case "c535e97a143f4894bf702857a84c2339" -> {
                return this.shanChuGuiZeId;
            }
            case "a3213b8bf2004e2396e364287676ffb6" -> {
                return this.shanChuTaskId;
            }
            case "438fb82feed747bab55280a3f9fcdc36" -> {
                return this.xiuGaiGuiZeId;
            }
            case "1e89e5139e6e4ae2beb14f3832dd515f" -> {
                return this.shiJianXiuGaiContent;
            }
            case "68ee1bdbe1624819a890d661735e45d5" -> {
                return this.xiuGaiTaskId;
            }
            case "58df91fb73bc4bcda1ccc0388a7c0395" -> {
                return this.xiuGaiDingShiBaoGaoTask;
            }
            case "23bb27ae630144389fa2ae05aa65e888" -> {
                return this.moBanGenerateYaoQiu;
            }
            case "12379accb9754aab91121488c44d37f9" -> {
                return this.aiXiuGaiPeiZhiZhuanTiId;
            }
            case "4e21526d0c0541b6ba5beef28585ad06" -> {
                return this.aiXiuGaiPeiZhiZhuanTiName;
            }
            case "1390b0abdb8d4322a6cfee55e6274490" -> {
                return this.aiXiuGaiPeiZhiMiaoShu;
            }
            case "65a14319052c4c808359b7dbbdd524e1" -> {
                return this.aiHuiHuaId;
            }
            case "7ec2b014030043f6ad10f6fb0a48126d" -> {
                return this.aiSiKaoProcedure;
            }
            case "a3aa719cdfb842a3ad893c341c530885" -> {
                return this.aiWenDaResult;
            }
            case "9cd5acf3a75842078b51c8542e737fa4" -> {
                return this.aiSessionRecordManager;
            }
            case "3e4b1fa6008a462ca3d5b3cb1b3265a1" -> {
                return this.qingBaoCaiJi1;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "39c57a30005c4866a61500ec83362323" -> {
                this.setBaoGaoId(GromaValues.toText(value), ctx);
            }
            case "2a61a2fe750041cd80b24b6e13c6aea0" -> {
                this.setZhiNengWenDaBaoGao1((ZhiNengWenDaBaoGaoEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "3faf108393ab481288b87b6c0b2b763f" -> {
                this.setYongHuTiChuWenTi(GromaValues.toText(value), ctx);
            }
            case "51eb222a9cd84fc9964720595273a43b" -> {
                this.setWenDaSiKaoContent(GromaValues.toText(value), ctx);
            }
            case "3ef8f536eac04f9aaca4654caac5371d" -> {
                this.setZhuanTiName(GromaValues.toText(value), ctx);
            }
            case "e265793dcd5743138551c9636ba75b72" -> {
                this.setZhuanTiJianJie(GromaValues.toText(value), ctx);
            }
            case "5c90a609ee374a6ea42e1a90ab117c1d" -> {
                this.setZhuanTiList((List<ZhuanTiEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "1c3325eb6bfb494a9f380fb0416bd5fa" -> {
                this.setCreateDingShiBaoGaoTask((DingShiBaoGaoTaskEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "bc4ec9f3065645ebb445d55641119f74" -> {
                this.setDingShiBaoGaoTaskList((List<DingShiBaoGaoTaskEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "fc91da8c861b4bd9af81356b2c5e9d4c" -> {
                this.setReDianShiJianList((List<BaoGaoEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "8284f4355a1c4056805ce7ca94c3c426" -> {
                this.setCreateShiJianTuiSongGuiZe((ShiJianTuiSongGuiZeEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "b0354446bc4c4b82a75d069a60dea559" -> {
                this.setShiJianTuiSongGuiZeList((List<ShiJianTuiSongGuiZeEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "2d8cd1371e9a4bcbaf046c815abf5415" -> {
                this.setMeiRiBaoGaoListShuJu((List<BaoGaoEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "3896778a139b4866a9129ef3062ec125" -> {
                this.setBaoGaoXiangQingShuJu((BaoGaoEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "849eee70289146d9a03e245ffeaedc44" -> {
                this.setSessionRecordManager1((SessionRecordManagerEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "1ad79a1a73c94e1d8d50a1e73937affa" -> {
                this.setSiKaoProcedure(GromaValues.toText(value), ctx);
            }
            case "e5163ace1c444d7e9642a59b73d9b9b5" -> {
                this.setCurrentHuiHuaId(GromaValues.toText(value), ctx);
            }
            case "e29fbf71923e443d841dbd1e3e7e9e7b" -> {
                this.setQingBaoTotalLan1((QingBaoTotalLanEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "04944c3223c3463280fc0f44c68b0a3f" -> {
                this.setReDianShiJianTuiSongCount(GromaValues.toText(value), ctx);
            }
            case "5cf9d96823e14042b454b4603f67c167" -> {
                this.setBenYueAlreadyGenerateBaoGaoShuCount(GromaValues.toText(value), ctx);
            }
            case "1e52e37fa6cc4f3ca6b83eaaf4027bfc" -> {
                this.setJianKongZhuanTiCount(GromaValues.toText(value), ctx);
            }
            case "febbb5de6af54d819b811a135c30c2b9" -> {
                this.setBenRiNewZengQingBaoCount(GromaValues.toText(value), ctx);
            }
            case "27bf77b7bed54df2a09c3bcdc2b6f85b" -> {
                this.setZhuanTiPeiZhi1((ZhuanTiPeiZhiEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "99affb716f4c4f36a55784f3169ea4d0" -> {
                this.setZhuanTiId(GromaValues.toText(value), ctx);
            }
            case "b60e3cc488804ed99245b73c5e0de3e2" -> {
                this.setXiuGaiZhuanTiId(GromaValues.toText(value), ctx);
            }
            case "644c72998e874ec6b943d857f63b047c" -> {
                this.setXiuGaiZhuanTiName(GromaValues.toText(value), ctx);
            }
            case "8555f725257e4cb0b5bd174bb183c224" -> {
                this.setXiuGaiZhuanTiYaoQiu(GromaValues.toText(value), ctx);
            }
            case "35f525995d5f4a65ba5900d3147ce4c4" -> {
                this.setMoBanZhuanTiId(GromaValues.toText(value), ctx);
            }
            case "c1ba9751fb09404bbf39f9c35efe11ae" -> {
                this.setZhuanTiXiangQing((ZhuanTiEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "f7469bff66494683ba2ae79f60b3b1b2" -> {
                this.setBaoGaoMoBanPeiZhiShuJu((List<BaoGaoMoBanPeiZhiEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "18d338083f3b45cf8dbde87d28406411" -> {
                this.setNewZengBaoGaoMoBanPeiZhi((BaoGaoMoBanPeiZhiEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "abccc6d62c2a464f81dda08401fad9ca" -> {
                this.setXiuGaiMoBanZhuanTiId(GromaValues.toText(value), ctx);
            }
            case "aab329166c8244c8bc81737aafa12a20" -> {
                this.setXiuGaiBaoGaoMoBanPeiZhi((BaoGaoMoBanPeiZhiEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "f7064e8fb45c46a2a953088fe25445c3" -> {
                this.setJieDianId(GromaValues.toText(value), ctx);
            }
            case "05deb49bbbea47969f53884bfb96639e" -> {
                this.setMoBanPeiZhiSuoShuZhuanTiId(GromaValues.toText(value), ctx);
            }
            case "3769cef76c514bdd9f1bfd84f011b4e6" -> {
                this.setBaoGaoZhongXinList((List<BaoGaoEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "25c75d6683574108b65666e3fd5c46a5" -> {
                this.setReDianYuQingList((List<BaoGaoEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "88ca224fca8f460c9dda43f6298529db" -> {
                this.setBaoGaoGeneratePeiZhi1((BaoGaoGeneratePeiZhiEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "169f3d542f1241bfa8175839bab843f0" -> {
                this.setShiJianId(GromaValues.toText(value), ctx);
            }
            case "0769a1c67b0a4aabbf3dfdfd5be2a3a6" -> {
                this.setShiJianState(GromaValues.toText(value), ctx);
            }
            case "ba8751c90c654a2aa0543ef8659d6e59" -> {
                this.setTaskId(GromaValues.toText(value), ctx);
            }
            case "5abfcee8bd7d49048bc2e2e0a22931ed" -> {
                this.setTaskState(GromaValues.toText(value), ctx);
            }
            case "8fc66a238ea74a78a3ba25b2a22bb1b6" -> {
                this.setTaskXiangQingId(GromaValues.toText(value), ctx);
            }
            case "de26077c48514602b9f5e2ddf8b842ca" -> {
                this.setDingShiBaoGaoTaskXiangQing((DingShiBaoGaoTaskEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "3a279d0ebfc148ef80291ea73ff327dd" -> {
                this.setGuiZeXiangQingId(GromaValues.toText(value), ctx);
            }
            case "5004009a4a2b4c92bc0cc0120918becd" -> {
                this.setShiJianTuiSongGuiZeXiangQing((ShiJianTuiSongGuiZeEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "c535e97a143f4894bf702857a84c2339" -> {
                this.setShanChuGuiZeId(GromaValues.toText(value), ctx);
            }
            case "a3213b8bf2004e2396e364287676ffb6" -> {
                this.setShanChuTaskId(GromaValues.toText(value), ctx);
            }
            case "438fb82feed747bab55280a3f9fcdc36" -> {
                this.setXiuGaiGuiZeId(GromaValues.toText(value), ctx);
            }
            case "1e89e5139e6e4ae2beb14f3832dd515f" -> {
                this.setShiJianXiuGaiContent(GromaValues.toText(value), ctx);
            }
            case "68ee1bdbe1624819a890d661735e45d5" -> {
                this.setXiuGaiTaskId(GromaValues.toText(value), ctx);
            }
            case "58df91fb73bc4bcda1ccc0388a7c0395" -> {
                this.setXiuGaiDingShiBaoGaoTask((DingShiBaoGaoTaskEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "23bb27ae630144389fa2ae05aa65e888" -> {
                this.setMoBanGenerateYaoQiu(GromaValues.toText(value), ctx);
            }
            case "12379accb9754aab91121488c44d37f9" -> {
                this.setAiXiuGaiPeiZhiZhuanTiId(GromaValues.toText(value), ctx);
            }
            case "4e21526d0c0541b6ba5beef28585ad06" -> {
                this.setAiXiuGaiPeiZhiZhuanTiName(GromaValues.toText(value), ctx);
            }
            case "1390b0abdb8d4322a6cfee55e6274490" -> {
                this.setAiXiuGaiPeiZhiMiaoShu(GromaValues.toText(value), ctx);
            }
            case "65a14319052c4c808359b7dbbdd524e1" -> {
                this.setAiHuiHuaId(GromaValues.toText(value), ctx);
            }
            case "7ec2b014030043f6ad10f6fb0a48126d" -> {
                this.setAiSiKaoProcedure(GromaValues.toText(value), ctx);
            }
            case "a3aa719cdfb842a3ad893c341c530885" -> {
                this.setAiWenDaResult(GromaValues.toText(value), ctx);
            }
            case "9cd5acf3a75842078b51c8542e737fa4" -> {
                this.setAiSessionRecordManager((SessionRecordManagerEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "3e4b1fa6008a462ca3d5b3cb1b3265a1" -> {
                this.setQingBaoCaiJi1((QingBaoCaiJiEntity) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public DefaultSceneEntity copy(GromaWorldContext ctx) {
        DefaultSceneEntity copy = new DefaultSceneEntity(ctx.nextInstanceId("DefaultScene"));
        copy.openCreation();
        copy.setBaoGaoId(this.getBaoGaoId());
        copy.setZhiNengWenDaBaoGao1(this.getZhiNengWenDaBaoGao1(), ctx);
        copy.setYongHuTiChuWenTi(this.getYongHuTiChuWenTi());
        copy.setWenDaSiKaoContent(this.getWenDaSiKaoContent());
        copy.setZhuanTiName(this.getZhuanTiName());
        copy.setZhuanTiJianJie(this.getZhuanTiJianJie());
        copy.setZhuanTiList(this.getZhuanTiList());
        copy.setCreateDingShiBaoGaoTask(this.getCreateDingShiBaoGaoTask(), ctx);
        copy.setDingShiBaoGaoTaskList(this.getDingShiBaoGaoTaskList());
        copy.setReDianShiJianList(this.getReDianShiJianList());
        copy.setCreateShiJianTuiSongGuiZe(this.getCreateShiJianTuiSongGuiZe(), ctx);
        copy.setShiJianTuiSongGuiZeList(this.getShiJianTuiSongGuiZeList());
        copy.setMeiRiBaoGaoListShuJu(this.getMeiRiBaoGaoListShuJu());
        copy.setBaoGaoXiangQingShuJu(this.getBaoGaoXiangQingShuJu(), ctx);
        copy.setSessionRecordManager1(this.getSessionRecordManager1(), ctx);
        copy.setSiKaoProcedure(this.getSiKaoProcedure());
        copy.setCurrentHuiHuaId(this.getCurrentHuiHuaId());
        copy.setQingBaoTotalLan1(this.getQingBaoTotalLan1(), ctx);
        copy.setReDianShiJianTuiSongCount(this.getReDianShiJianTuiSongCount());
        copy.setBenYueAlreadyGenerateBaoGaoShuCount(this.getBenYueAlreadyGenerateBaoGaoShuCount());
        copy.setJianKongZhuanTiCount(this.getJianKongZhuanTiCount());
        copy.setBenRiNewZengQingBaoCount(this.getBenRiNewZengQingBaoCount());
        copy.setZhuanTiPeiZhi1(this.getZhuanTiPeiZhi1(), ctx);
        copy.setZhuanTiId(this.getZhuanTiId());
        copy.setXiuGaiZhuanTiId(this.getXiuGaiZhuanTiId());
        copy.setXiuGaiZhuanTiName(this.getXiuGaiZhuanTiName());
        copy.setXiuGaiZhuanTiYaoQiu(this.getXiuGaiZhuanTiYaoQiu());
        copy.setMoBanZhuanTiId(this.getMoBanZhuanTiId());
        copy.setZhuanTiXiangQing(this.getZhuanTiXiangQing(), ctx);
        copy.setBaoGaoMoBanPeiZhiShuJu(this.getBaoGaoMoBanPeiZhiShuJu());
        copy.setNewZengBaoGaoMoBanPeiZhi(this.getNewZengBaoGaoMoBanPeiZhi(), ctx);
        copy.setXiuGaiMoBanZhuanTiId(this.getXiuGaiMoBanZhuanTiId());
        copy.setXiuGaiBaoGaoMoBanPeiZhi(this.getXiuGaiBaoGaoMoBanPeiZhi(), ctx);
        copy.setJieDianId(this.getJieDianId());
        copy.setMoBanPeiZhiSuoShuZhuanTiId(this.getMoBanPeiZhiSuoShuZhuanTiId());
        copy.setBaoGaoZhongXinList(this.getBaoGaoZhongXinList());
        copy.setReDianYuQingList(this.getReDianYuQingList());
        copy.setBaoGaoGeneratePeiZhi1(this.getBaoGaoGeneratePeiZhi1(), ctx);
        copy.setShiJianId(this.getShiJianId());
        copy.setShiJianState(this.getShiJianState());
        copy.setTaskId(this.getTaskId());
        copy.setTaskState(this.getTaskState());
        copy.setTaskXiangQingId(this.getTaskXiangQingId());
        copy.setDingShiBaoGaoTaskXiangQing(this.getDingShiBaoGaoTaskXiangQing(), ctx);
        copy.setGuiZeXiangQingId(this.getGuiZeXiangQingId());
        copy.setShiJianTuiSongGuiZeXiangQing(this.getShiJianTuiSongGuiZeXiangQing(), ctx);
        copy.setShanChuGuiZeId(this.getShanChuGuiZeId());
        copy.setShanChuTaskId(this.getShanChuTaskId());
        copy.setXiuGaiGuiZeId(this.getXiuGaiGuiZeId());
        copy.setShiJianXiuGaiContent(this.getShiJianXiuGaiContent());
        copy.setXiuGaiTaskId(this.getXiuGaiTaskId());
        copy.setXiuGaiDingShiBaoGaoTask(this.getXiuGaiDingShiBaoGaoTask(), ctx);
        copy.setMoBanGenerateYaoQiu(this.getMoBanGenerateYaoQiu());
        copy.setAiXiuGaiPeiZhiZhuanTiId(this.getAiXiuGaiPeiZhiZhuanTiId());
        copy.setAiXiuGaiPeiZhiZhuanTiName(this.getAiXiuGaiPeiZhiZhuanTiName());
        copy.setAiXiuGaiPeiZhiMiaoShu(this.getAiXiuGaiPeiZhiMiaoShu());
        copy.setAiHuiHuaId(this.getAiHuiHuaId());
        copy.setAiSiKaoProcedure(this.getAiSiKaoProcedure());
        copy.setAiWenDaResult(this.getAiWenDaResult());
        copy.setAiSessionRecordManager(this.getAiSessionRecordManager(), ctx);
        copy.setQingBaoCaiJi1(this.getQingBaoCaiJi1(), ctx);
        ctx.register(copy);
        return copy;
    }
}
