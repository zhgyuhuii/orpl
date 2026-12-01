package com.groma.models.infohubv1bc37b778.engine.context;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.DefaultSceneEntity;
import com.groma.models.infohubv1bc37b778.model.entity.SessionRecordManagerEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Map;

/**
 * 场景单写者推演沙盒：默认场景（方圆场景原名：默认场景）
 * <p>
 * 严格绑定单线程无锁推进：世界初始化按画布绑定构建命名实例对象图，
 * 随后由底座按事件接线表派发对象事件、逐拍推进耗时过程。成员的每次写入都会经底座发出标准事件码。
 * </p>
 */
@GromaMeta(
        id = "pV6ugY9l7VwUV6U4dL3",
        zhName = "默认场景",
        kind = "SCENE_CONTEXT"
)
public final class DefaultSceneWorldContext extends GromaWorldContext {
    private DefaultSceneEntity self;

    /**
     * @param initialOverrides 启动参数：{@code 实例ID.成员名} 定点覆盖；{@code 成员名} 覆盖场景根对象成员（初始化静默期内应用，不产生值变化事件）
     */
    public DefaultSceneWorldContext(GromaModuleRuntime runtime, String sessionId, long startEpochMs,
            long finalStepMs, long seed, Map<String, Object> initialOverrides) {
        super(runtime, sessionId, "defaultScene", startEpochMs, finalStepMs, seed);
        setInitialOverrides(initialOverrides);
    }

    @Override
    protected BaseSimEntity sceneRootEntity() {
        return self;
    }

    @Override
    protected void buildInitialWorld() {
        this.self = new DefaultSceneEntity("scene:pV6ugY9l7VwUV6U4dL3");
        // 报告ID = 未赋值
        this.self.setBaoGaoId("", this);
        // 智能问答报告1 = 未赋值
        this.self.setZhiNengWenDaBaoGao1(null, this);
        // 用户提出问题 = 未赋值
        this.self.setYongHuTiChuWenTi("", this);
        // 问答思考内容 = 未赋值
        this.self.setWenDaSiKaoContent("", this);
        // 专题名称 = 未赋值
        this.self.setZhuanTiName("", this);
        // 专题简介 = 未赋值
        this.self.setZhuanTiJianJie("", this);
        // 专题列表 = 未赋值
        this.self.setZhuanTiList(new java.util.ArrayList<>(16), this);
        // 创建定时报告任务 = 未赋值
        this.self.setCreateDingShiBaoGaoTask(null, this);
        // 定时报告任务列表 = 未赋值
        this.self.setDingShiBaoGaoTaskList(new java.util.ArrayList<>(16), this);
        // 热点事件列表 = 未赋值
        this.self.setReDianShiJianList(new java.util.ArrayList<>(16), this);
        // 创建事件推送规则 = 未赋值
        this.self.setCreateShiJianTuiSongGuiZe(null, this);
        // 事件推送规则列表 = 未赋值
        this.self.setShiJianTuiSongGuiZeList(new java.util.ArrayList<>(16), this);
        // 每日报告列表数据 = 未赋值
        this.self.setMeiRiBaoGaoListShuJu(new java.util.ArrayList<>(16), this);
        // 报告详情数据 = 未赋值
        this.self.setBaoGaoXiangQingShuJu(null, this);
        // 会话记录管理1 = 未赋值
        this.self.setSessionRecordManager1(null, this);
        // 思考过程 = 未赋值
        this.self.setSiKaoProcedure("", this);
        // 当前会话ID = 未赋值
        this.self.setCurrentHuiHuaId("", this);
        // 情报总览1 = 未赋值
        this.self.setQingBaoTotalLan1(null, this);
        // 热点事件推送数量 = 未赋值
        this.self.setReDianShiJianTuiSongCount("", this);
        // 本月已生成报告书数量 = 未赋值
        this.self.setBenYueAlreadyGenerateBaoGaoShuCount("", this);
        // 监控专题数量 = 未赋值
        this.self.setJianKongZhuanTiCount("", this);
        // 本日新增情报数量 = 未赋值
        this.self.setBenRiNewZengQingBaoCount("", this);
        // 专题配置1 = 未赋值
        this.self.setZhuanTiPeiZhi1(null, this);
        // 专题ID = 未赋值
        this.self.setZhuanTiId("", this);
        // 修改专题ID = 未赋值
        this.self.setXiuGaiZhuanTiId("", this);
        // 修改专题名称 = 未赋值
        this.self.setXiuGaiZhuanTiName("", this);
        // 修改专题要求 = 未赋值
        this.self.setXiuGaiZhuanTiYaoQiu("", this);
        // 模板专题ID = 未赋值
        this.self.setMoBanZhuanTiId("", this);
        // 专题详情 = 未赋值
        this.self.setZhuanTiXiangQing(null, this);
        // 报告模板配置数据 = 未赋值
        this.self.setBaoGaoMoBanPeiZhiShuJu(new java.util.ArrayList<>(16), this);
        // 新增报告模板配置 = 未赋值
        this.self.setNewZengBaoGaoMoBanPeiZhi(null, this);
        // 修改模板专题ID = 未赋值
        this.self.setXiuGaiMoBanZhuanTiId("", this);
        // 修改报告模板配置 = 未赋值
        this.self.setXiuGaiBaoGaoMoBanPeiZhi(null, this);
        // 节点ID = 未赋值
        this.self.setJieDianId("", this);
        // 模板配置所属专题ID = 未赋值
        this.self.setMoBanPeiZhiSuoShuZhuanTiId("", this);
        // 报告中心列表 = 未赋值
        this.self.setBaoGaoZhongXinList(new java.util.ArrayList<>(16), this);
        // 热点舆情列表 = 未赋值
        this.self.setReDianYuQingList(new java.util.ArrayList<>(16), this);
        // 报告生成配置1 = 未赋值
        this.self.setBaoGaoGeneratePeiZhi1(null, this);
        // 事件ID = 未赋值
        this.self.setShiJianId("", this);
        // 事件状态 = 未赋值
        this.self.setShiJianState("", this);
        // 任务ID = 未赋值
        this.self.setTaskId("", this);
        // 任务状态 = 未赋值
        this.self.setTaskState("", this);
        // 任务详情ID = 未赋值
        this.self.setTaskXiangQingId("", this);
        // 定时报告任务详情 = 未赋值
        this.self.setDingShiBaoGaoTaskXiangQing(null, this);
        // 规则详情ID = 未赋值
        this.self.setGuiZeXiangQingId("", this);
        // 事件推送规则详情 = 未赋值
        this.self.setShiJianTuiSongGuiZeXiangQing(null, this);
        // 删除规则ID = 未赋值
        this.self.setShanChuGuiZeId("", this);
        // 删除任务ID = 未赋值
        this.self.setShanChuTaskId("", this);
        // 修改规则ID = 未赋值
        this.self.setXiuGaiGuiZeId("", this);
        // 事件修改内容 = 未赋值
        this.self.setShiJianXiuGaiContent("", this);
        // 修改任务ID = 未赋值
        this.self.setXiuGaiTaskId("", this);
        // 修改定时报告任务 = 未赋值
        this.self.setXiuGaiDingShiBaoGaoTask(null, this);
        // 模板生成要求 = 未赋值
        this.self.setMoBanGenerateYaoQiu("", this);
        // AI修改配置专题ID = 未赋值
        this.self.setAiXiuGaiPeiZhiZhuanTiId("", this);
        // AI修改配置专题名称 = 未赋值
        this.self.setAiXiuGaiPeiZhiZhuanTiName("", this);
        // AI修改配置描述 = 未赋值
        this.self.setAiXiuGaiPeiZhiMiaoShu("", this);
        // AI会话ID = 未赋值
        this.self.setAiHuiHuaId("", this);
        // AI思考过程 = 未赋值
        this.self.setAiSiKaoProcedure("", this);
        // AI问答结果 = 未赋值
        this.self.setAiWenDaResult("", this);
        // AI会话记录管理 = 内联对象
        this.self.setAiSessionRecordManager(newInline0(), this);
        // 情报采集1 = 未赋值
        this.self.setQingBaoCaiJi1(null, this);
        register(this.self);
    }

    @Override
    protected BaseSimEntity newNamedInstance(String instanceId) {
        return null;
    }

    @Override
    protected Object newNamedCollection(String instanceId) {
        return null;
    }

    private SessionRecordManagerEntity newInline0() {
        SessionRecordManagerEntity value = new SessionRecordManagerEntity(nextInstanceId("SessionRecordManager"));
        register(value);
        return value;
    }
}
