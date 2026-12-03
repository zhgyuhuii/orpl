package com.groma.models.calculatoraigoujianmoxing.engine.context;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.ChuFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Map;

/**
 * 场景单写者推演沙盒：除法测试（方圆场景原名：除法测试）
 * <p>
 * 严格绑定单线程无锁推进：世界初始化按画布绑定构建命名实例对象图，
 * 随后由底座按事件接线表派发对象事件、逐拍推进耗时过程。成员的每次写入都会经底座发出标准事件码。
 * </p>
 */
@GromaMeta(
        id = "9e8f6d62f88d4b3ab496b078913e7d78",
        zhName = "除法测试",
        kind = "SCENE_CONTEXT"
)
public final class ChuFaCeShiWorldContext extends GromaWorldContext {
    private ChuFaCeShiEntity self;

    /**
     * @param initialOverrides 启动参数：{@code 实例ID.成员名} 定点覆盖；{@code 成员名} 覆盖场景根对象成员（初始化静默期内应用，不产生值变化事件）
     */
    public ChuFaCeShiWorldContext(GromaModuleRuntime runtime, String sessionId, long startEpochMs,
            long finalStepMs, long seed, Map<String, Object> initialOverrides) {
        super(runtime, sessionId, "chuFaCeShi", startEpochMs, finalStepMs, seed);
        setInitialOverrides(initialOverrides);
    }

    @Override
    protected BaseSimEntity sceneRootEntity() {
        return self;
    }

    @Override
    protected void buildInitialWorld() {
        this.self = new ChuFaCeShiEntity("scene:9e8f6d62f88d4b3ab496b078913e7d78");
        // 计算器实例 = 未赋值
        CalculatorEntity initInstcalculatorShiLi = new CalculatorEntity(nextInstanceId("计算器实例"));
        this.self.setCalculatorShiLi(initInstcalculatorShiLi, this);
        register(initInstcalculatorShiLi);
        addRootMember("663eb0d98390474392d5f16aed6b4095", this.self.getCalculatorShiLi());
        // 测试变量 = 未赋值
        YunSuanBianLiangEntity initInstceShiBianLiang = new YunSuanBianLiangEntity(nextInstanceId("测试变量"));
        this.self.setCeShiBianLiang(initInstceShiBianLiang, this);
        register(initInstceShiBianLiang);
        addRootMember("19a9ba2553414af8abb6e041177403f9", this.self.getCeShiBianLiang());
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
}
