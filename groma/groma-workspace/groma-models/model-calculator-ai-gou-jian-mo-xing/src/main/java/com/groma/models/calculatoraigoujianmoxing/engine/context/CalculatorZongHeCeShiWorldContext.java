package com.groma.models.calculatoraigoujianmoxing.engine.context;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorZongHeCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Map;

/**
 * 场景单写者推演沙盒：计算器综合测试（方圆场景原名：计算器综合测试）
 * <p>
 * 严格绑定单线程无锁推进：世界初始化按画布绑定构建命名实例对象图，
 * 随后由底座按事件接线表派发对象事件、逐拍推进耗时过程。成员的每次写入都会经底座发出标准事件码。
 * </p>
 */
@GromaMeta(
        id = "6ghDhaPWyvThzNYY1vI",
        zhName = "计算器综合测试",
        kind = "SCENE_CONTEXT"
)
public final class CalculatorZongHeCeShiWorldContext extends GromaWorldContext {
    private CalculatorZongHeCeShiEntity self;

    /**
     * @param initialOverrides 启动参数：{@code 实例ID.成员名} 定点覆盖；{@code 成员名} 覆盖场景根对象成员（初始化静默期内应用，不产生值变化事件）
     */
    public CalculatorZongHeCeShiWorldContext(GromaModuleRuntime runtime, String sessionId,
            long startEpochMs, long finalStepMs, long seed, Map<String, Object> initialOverrides) {
        super(runtime, sessionId, "calculatorZongHeCeShi", startEpochMs, finalStepMs, seed);
        setInitialOverrides(initialOverrides);
    }

    @Override
    protected BaseSimEntity sceneRootEntity() {
        return self;
    }

    @Override
    protected void buildInitialWorld() {
        this.self = new CalculatorZongHeCeShiEntity("scene:6ghDhaPWyvThzNYY1vI");
        // 计算器实例 = 未赋值
        CalculatorEntity initInstcalculatorShiLi = new CalculatorEntity(nextInstanceId("计算器实例"));
        this.self.setCalculatorShiLi(initInstcalculatorShiLi, this);
        register(initInstcalculatorShiLi);
        addRootMember("6f74a0a9e0ce4d50995a54d74d8e943a", this.self.getCalculatorShiLi());
        // 测试变量 = 未赋值
        YunSuanBianLiangEntity initInstceShiBianLiang = new YunSuanBianLiangEntity(nextInstanceId("测试变量"));
        this.self.setCeShiBianLiang(initInstceShiBianLiang, this);
        register(initInstceShiBianLiang);
        addRootMember("c899badc7a2a4bb690329bc92daeb9bf", this.self.getCeShiBianLiang());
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
