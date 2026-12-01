package com.groma.models.infohubv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：默认场景）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "默认场景",
        description = "方圆对象类型：默认场景"
)
public record DefaultSceneVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "报告ID", description = "报告ID", example = "baoGaoId") String baoGaoId,
        @Schema(title = "智能问答报告1", description = "智能问答报告1", example = "zhiNengWenDaBaoGao1_01") String zhiNengWenDaBaoGao1,
        @Schema(title = "用户提出问题", description = "用户提出问题", example = "yongHuTiChuWenTi") String yongHuTiChuWenTi,
        @Schema(title = "问答思考内容", description = "问答思考内容", example = "wenDaSiKaoContent") String wenDaSiKaoContent,
        @Schema(title = "专题名称", description = "专题名称", example = "zhuanTiName") String zhuanTiName,
        @Schema(title = "专题简介", description = "专题简介", example = "zhuanTiJianJie") String zhuanTiJianJie,
        @Schema(title = "专题列表", description = "专题列表", example = "[]") List<String> zhuanTiList,
        @Schema(title = "创建定时报告任务", description = "创建定时报告任务", example = "createDingShiBaoGaoTask_01") String createDingShiBaoGaoTask,
        @Schema(title = "定时报告任务列表", description = "定时报告任务列表", example = "[]") List<String> dingShiBaoGaoTaskList,
        @Schema(title = "热点事件列表", description = "热点事件列表", example = "[]") List<String> reDianShiJianList,
        @Schema(title = "创建事件推送规则", description = "创建事件推送规则", example = "createShiJianTuiSongGuiZe_01") String createShiJianTuiSongGuiZe,
        @Schema(title = "事件推送规则列表", description = "事件推送规则列表", example = "[]") List<String> shiJianTuiSongGuiZeList,
        @Schema(title = "每日报告列表数据", description = "每日报告列表数据", example = "[]") List<String> meiRiBaoGaoListShuJu,
        @Schema(title = "报告详情数据", description = "报告详情数据", example = "baoGaoXiangQingShuJu_01") String baoGaoXiangQingShuJu,
        @Schema(title = "会话记录管理1", description = "会话记录管理1", example = "sessionRecordManager1_01") String sessionRecordManager1,
        @Schema(title = "思考过程", description = "思考过程", example = "siKaoProcedure") String siKaoProcedure,
        @Schema(title = "当前会话ID", description = "当前会话ID", example = "currentHuiHuaId") String currentHuiHuaId,
        @Schema(title = "情报总览1", description = "情报总览1", example = "qingBaoTotalLan1_01") String qingBaoTotalLan1,
        @Schema(title = "热点事件推送数量", description = "热点事件推送数量", example = "reDianShiJianTuiSongCount") String reDianShiJianTuiSongCount,
        @Schema(title = "本月已生成报告书数量", description = "本月已生成报告书数量", example = "benYueAlreadyGenerateBaoGaoShuCount") String benYueAlreadyGenerateBaoGaoShuCount,
        @Schema(title = "监控专题数量", description = "监控专题数量", example = "jianKongZhuanTiCount") String jianKongZhuanTiCount,
        @Schema(title = "本日新增情报数量", description = "本日新增情报数量", example = "benRiNewZengQingBaoCount") String benRiNewZengQingBaoCount,
        @Schema(title = "专题配置1", description = "专题配置1", example = "zhuanTiPeiZhi1_01") String zhuanTiPeiZhi1,
        @Schema(title = "专题ID", description = "专题ID", example = "zhuanTiId") String zhuanTiId,
        @Schema(title = "修改专题ID", description = "修改专题ID", example = "xiuGaiZhuanTiId") String xiuGaiZhuanTiId,
        @Schema(title = "修改专题名称", description = "修改专题名称", example = "xiuGaiZhuanTiName") String xiuGaiZhuanTiName,
        @Schema(title = "修改专题要求", description = "修改专题要求", example = "xiuGaiZhuanTiYaoQiu") String xiuGaiZhuanTiYaoQiu,
        @Schema(title = "模板专题ID", description = "模板专题ID", example = "moBanZhuanTiId") String moBanZhuanTiId,
        @Schema(title = "专题详情", description = "专题详情", example = "zhuanTiXiangQing_01") String zhuanTiXiangQing,
        @Schema(title = "报告模板配置数据", description = "报告模板配置数据", example = "[]") List<String> baoGaoMoBanPeiZhiShuJu,
        @Schema(title = "新增报告模板配置", description = "新增报告模板配置", example = "newZengBaoGaoMoBanPeiZhi_01") String newZengBaoGaoMoBanPeiZhi,
        @Schema(title = "修改模板专题ID", description = "修改模板专题ID", example = "xiuGaiMoBanZhuanTiId") String xiuGaiMoBanZhuanTiId,
        @Schema(title = "修改报告模板配置", description = "修改报告模板配置", example = "xiuGaiBaoGaoMoBanPeiZhi_01") String xiuGaiBaoGaoMoBanPeiZhi,
        @Schema(title = "节点ID", description = "节点ID", example = "jieDianId") String jieDianId,
        @Schema(title = "模板配置所属专题ID", description = "模板配置所属专题ID", example = "moBanPeiZhiSuoShuZhuanTiId") String moBanPeiZhiSuoShuZhuanTiId,
        @Schema(title = "报告中心列表", description = "报告中心列表", example = "[]") List<String> baoGaoZhongXinList,
        @Schema(title = "热点舆情列表", description = "热点舆情列表", example = "[]") List<String> reDianYuQingList,
        @Schema(title = "报告生成配置1", description = "报告生成配置1", example = "baoGaoGeneratePeiZhi1_01") String baoGaoGeneratePeiZhi1,
        @Schema(title = "事件ID", description = "事件ID", example = "shiJianId") String shiJianId,
        @Schema(title = "事件状态", description = "事件状态", example = "shiJianState") String shiJianState,
        @Schema(title = "任务ID", description = "任务ID", example = "taskId") String taskId,
        @Schema(title = "任务状态", description = "任务状态", example = "taskState") String taskState,
        @Schema(title = "任务详情ID", description = "任务详情ID", example = "taskXiangQingId") String taskXiangQingId,
        @Schema(title = "定时报告任务详情", description = "定时报告任务详情", example = "dingShiBaoGaoTaskXiangQing_01") String dingShiBaoGaoTaskXiangQing,
        @Schema(title = "规则详情ID", description = "规则详情ID", example = "guiZeXiangQingId") String guiZeXiangQingId,
        @Schema(title = "事件推送规则详情", description = "事件推送规则详情", example = "shiJianTuiSongGuiZeXiangQing_01") String shiJianTuiSongGuiZeXiangQing,
        @Schema(title = "删除规则ID", description = "删除规则ID", example = "shanChuGuiZeId") String shanChuGuiZeId,
        @Schema(title = "删除任务ID", description = "删除任务ID", example = "shanChuTaskId") String shanChuTaskId,
        @Schema(title = "修改规则ID", description = "修改规则ID", example = "xiuGaiGuiZeId") String xiuGaiGuiZeId,
        @Schema(title = "事件修改内容", description = "事件修改内容", example = "shiJianXiuGaiContent") String shiJianXiuGaiContent,
        @Schema(title = "修改任务ID", description = "修改任务ID", example = "xiuGaiTaskId") String xiuGaiTaskId,
        @Schema(title = "修改定时报告任务", description = "修改定时报告任务", example = "xiuGaiDingShiBaoGaoTask_01") String xiuGaiDingShiBaoGaoTask,
        @Schema(title = "模板生成要求", description = "模板生成要求", example = "moBanGenerateYaoQiu") String moBanGenerateYaoQiu,
        @Schema(title = "AI修改配置专题ID", description = "AI修改配置专题ID", example = "aiXiuGaiPeiZhiZhuanTiId") String aiXiuGaiPeiZhiZhuanTiId,
        @Schema(title = "AI修改配置专题名称", description = "AI修改配置专题名称", example = "aiXiuGaiPeiZhiZhuanTiName") String aiXiuGaiPeiZhiZhuanTiName,
        @Schema(title = "AI修改配置描述", description = "AI修改配置描述", example = "aiXiuGaiPeiZhiMiaoShu") String aiXiuGaiPeiZhiMiaoShu,
        @Schema(title = "AI会话ID", description = "AI会话ID", example = "aiHuiHuaId") String aiHuiHuaId,
        @Schema(title = "AI思考过程", description = "AI思考过程", example = "aiSiKaoProcedure") String aiSiKaoProcedure,
        @Schema(title = "AI问答结果", description = "AI问答结果", example = "aiWenDaResult") String aiWenDaResult,
        @Schema(title = "AI会话记录管理", description = "AI会话记录管理", example = "aiSessionRecordManager_01") String aiSessionRecordManager,
        @Schema(title = "情报采集1", description = "情报采集1", example = "qingBaoCaiJi1_01") String qingBaoCaiJi1) {
}
