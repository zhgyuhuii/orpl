package com.groma.models.calculatoraigoujianmoxing.engine.context;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.JianFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Map;

/**
 * 场景单写者推演沙盒：减法测试（方圆场景原名：减法测试）
 * <p>
 * 严格绑定单线程无锁推进：世界初始化按画布绑定构建命名实例对象图，
 * 随后由底座按事件接线表派发对象事件、逐拍推进耗时过程。成员的每次写入都会经底座发出标准事件码。
 * </p>
 */
@GromaMeta(
        id = "5406f05de0d145c4b3fb07f5c2ebd623",
        zhName = "减法测试",
        kind = "SCENE_CONTEXT"
)
public final class JianFaCeShiWorldContext extends GromaWorldContext {
    private JianFaCeShiEntity self;

    /**
     * @param initialOverrides 启动参数：{@code 实例ID.成员名} 定点覆盖；{@code 成员名} 覆盖场景根对象成员（初始化静默期内应用，不产生值变化事件）
     */
    public JianFaCeShiWorldContext(GromaModuleRuntime runtime, String sessionId, long startEpochMs,
            long finalStepMs, long seed, Map<String, Object> initialOverrides) {
        super(runtime, sessionId, "jianFaCeShi", startEpochMs, finalStepMs, seed);
        setInitialOverrides(initialOverrides);
    }

    @Override
    protected BaseSimEntity sceneRootEntity() {
        return self;
    }

    @Override
    protected void buildInitialWorld() {
        this.self = new JianFaCeShiEntity("scene:5406f05de0d145c4b3fb07f5c2ebd623");
        // 计算器实例 = 未赋值
        CalculatorEntity initInstcalculatorShiLi = new CalculatorEntity(nextInstanceId("计算器实例"));
        this.self.setCalculatorShiLi(initInstcalculatorShiLi, this);
        register(initInstcalculatorShiLi);
        addRootMember("465098b6fa7c428ba42b6e52056c0c50", this.self.getCalculatorShiLi());
        // 测试变量 = 未赋值
        YunSuanBianLiangEntity initInstceShiBianLiang = new YunSuanBianLiangEntity(nextInstanceId("测试变量"));
        this.self.setCeShiBianLiang(initInstceShiBianLiang, this);
        register(initInstceShiBianLiang);
        addRootMember("3b27656cca77445ab30e5c308ff393f7", this.self.getCeShiBianLiang());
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
