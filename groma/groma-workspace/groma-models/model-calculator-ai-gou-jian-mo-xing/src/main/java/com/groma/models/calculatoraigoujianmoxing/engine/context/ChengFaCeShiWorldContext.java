package com.groma.models.calculatoraigoujianmoxing.engine.context;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.ChengFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Map;

/**
 * 场景单写者推演沙盒：乘法测试（方圆场景原名：乘法测试）
 * <p>
 * 严格绑定单线程无锁推进：世界初始化按画布绑定构建命名实例对象图，
 * 随后由底座按事件接线表派发对象事件、逐拍推进耗时过程。成员的每次写入都会经底座发出标准事件码。
 * </p>
 */
@GromaMeta(
        id = "b9d1e90c419240e382f989f4b0ebed10",
        zhName = "乘法测试",
        kind = "SCENE_CONTEXT"
)
public final class ChengFaCeShiWorldContext extends GromaWorldContext {
    private ChengFaCeShiEntity self;

    /**
     * @param initialOverrides 启动参数：{@code 实例ID.成员名} 定点覆盖；{@code 成员名} 覆盖场景根对象成员（初始化静默期内应用，不产生值变化事件）
     */
    public ChengFaCeShiWorldContext(GromaModuleRuntime runtime, String sessionId, long startEpochMs,
            long finalStepMs, long seed, Map<String, Object> initialOverrides) {
        super(runtime, sessionId, "chengFaCeShi", startEpochMs, finalStepMs, seed);
        setInitialOverrides(initialOverrides);
    }

    @Override
    protected BaseSimEntity sceneRootEntity() {
        return self;
    }

    @Override
    protected void buildInitialWorld() {
        this.self = new ChengFaCeShiEntity("scene:b9d1e90c419240e382f989f4b0ebed10");
        // 计算器实例 = 未赋值
        CalculatorEntity initInstcalculatorShiLi = new CalculatorEntity(nextInstanceId("计算器实例"));
        this.self.setCalculatorShiLi(initInstcalculatorShiLi, this);
        register(initInstcalculatorShiLi);
        addRootMember("bb66d1254e944e34b6b0c66d685e43e5", this.self.getCalculatorShiLi());
        // 测试变量 = 未赋值
        YunSuanBianLiangEntity initInstceShiBianLiang = new YunSuanBianLiangEntity(nextInstanceId("测试变量"));
        this.self.setCeShiBianLiang(initInstceShiBianLiang, this);
        register(initInstceShiBianLiang);
        addRootMember("027c8bdbcfe04f0591e14332e8a262d2", this.self.getCeShiBianLiang());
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
