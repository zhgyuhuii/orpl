package com.groma.models.fanghuaxiangdingscene.engine.context;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.entity.Scene1Entity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Map;

/**
 * 场景单写者推演沙盒：场景1（方圆场景原名：场景1）
 * <p>
 * 严格绑定单线程无锁推进：世界初始化按画布绑定构建命名实例对象图，
 * 随后由底座按事件接线表派发对象事件、逐拍推进耗时过程。成员的每次写入都会经底座发出标准事件码。
 * </p>
 */
@GromaMeta(
        id = "f7b78c9d420c4e6e8bd6d9341cce68d6",
        zhName = "场景1",
        kind = "SCENE_CONTEXT"
)
public final class Scene1WorldContext extends GromaWorldContext {
    private Scene1Entity self;

    /**
     * @param initialOverrides 启动参数：{@code 实例ID.成员名} 定点覆盖；{@code 成员名} 覆盖场景根对象成员（初始化静默期内应用，不产生值变化事件）
     */
    public Scene1WorldContext(GromaModuleRuntime runtime, String sessionId, long startEpochMs,
            long finalStepMs, long seed, Map<String, Object> initialOverrides) {
        super(runtime, sessionId, "scene1", startEpochMs, finalStepMs, seed);
        setInitialOverrides(initialOverrides);
    }

    @Override
    protected BaseSimEntity sceneRootEntity() {
        return self;
    }

    @Override
    protected void buildInitialWorld() {
        this.self = new Scene1Entity("scene:f7b78c9d420c4e6e8bd6d9341cce68d6");
        // 作业 = 未赋值
        this.self.setZuoYe(null, this);
        // 学生补充 = 未赋值
        this.self.setXueShengBuChong("", this);
        // 分析过程 = 未赋值
        this.self.setAnalyzeProcedure("", this);
        // 已提交作业集合 = 未赋值
        this.self.setAlreadyTiJiaoZuoYeSet(new java.util.ArrayList<>(16), this);
        // 本次批改作业 = 未赋值
        this.self.setThisTimePiGaiZuoYe(null, this);
        // 学生补充2 = 未赋值
        this.self.setXueShengBuChong2("", this);
        // 分析过程2 = 未赋值
        this.self.setAnalyzeProcedure2("", this);
        // 学生补充3 = 未赋值
        this.self.setXueShengBuChong3("", this);
        // 分析过程3 = 未赋值
        this.self.setAnalyzeProcedure3("", this);
        register(this.self);
    }

    @Override
    protected BaseSimEntity newNamedInstance(String instanceId) {
        switch (instanceId) {
            case "d914ee3376304d19bba33ebf87b83d3e" -> {
                return buildZuoYeTask();
            }
            default -> { return null; }
        }
    }

    @Override
    protected Object newNamedCollection(String instanceId) {
        return null;
    }

    /**
     * 命名实例：作业任务（方圆对象实体原名：作业任务；实例标识 d914ee3376304d19bba33ebf87b83d3e）
     */
    private ZuoYeTaskEntity buildZuoYeTask() {
        ZuoYeTaskEntity entity = new ZuoYeTaskEntity("d914ee3376304d19bba33ebf87b83d3e");
        return entity;
    }
}
