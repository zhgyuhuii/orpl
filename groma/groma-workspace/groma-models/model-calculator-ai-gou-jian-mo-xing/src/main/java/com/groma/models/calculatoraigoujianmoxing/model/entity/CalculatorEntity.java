package com.groma.models.calculatoraigoujianmoxing.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.entity.api.CalculatorReadOnly;
import com.groma.models.calculatoraigoujianmoxing.model.entity.api.ICalculatorEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 计算器实体（方圆对象类型原名：计算器）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>最新结果（zuiNewResult，BASE）</li>
 * </ul>
 */
@Schema(
        title = "计算器",
        description = "方圆对象类型：计算器"
)
@GromaMeta(
        id = "e76a3690b67a4524a9af87dec110d7ed",
        zhName = "计算器",
        kind = "TYPE"
)
public class CalculatorEntity extends BaseSimEntity implements CalculatorReadOnly, ICalculatorEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("669c030a56f44049bb5fb77979c974da", "最新结果", "zuiNewResult", "BASE", "double", ""));

    /**
     * 最新结果（方圆属性成员原名：最新结果）
     */
    @Schema(
            title = "最新结果",
            description = "最新结果",
            example = "0.0"
    )
    @GromaMeta(
            id = "669c030a56f44049bb5fb77979c974da",
            zhName = "最新结果",
            kind = "FIELD"
    )
    private double zuiNewResult = 0.0D;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public CalculatorEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "Calculator";
    }

    @Override
    public String getTypeZhName() {
        return "计算器";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public double getZuiNewResult() {
        return this.zuiNewResult;
    }

    /**
     * 写入最新结果并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setZuiNewResult(double value, GromaWorldContext ctx) {
        if (this.zuiNewResult == value) {
            return;
        }
        double before = this.zuiNewResult;
        this.zuiNewResult = value;
        markDirty(0);
        ctx.onMemberChanged(this, "669c030a56f44049bb5fb77979c974da", before, value);
    }

    /**
     * 直接写入最新结果（不发事件；仅用于初始化与对象创建期）
     */
    public void setZuiNewResult(double value) {
        this.zuiNewResult = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "669c030a56f44049bb5fb77979c974da" -> {
                return this.zuiNewResult;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "669c030a56f44049bb5fb77979c974da" -> {
                this.setZuiNewResult(GromaValues.toDouble(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public CalculatorEntity copy(GromaWorldContext ctx) {
        CalculatorEntity copy = new CalculatorEntity(ctx.nextInstanceId("Calculator"));
        copy.openCreation();
        copy.setZuiNewResult(this.getZuiNewResult());
        ctx.register(copy);
        return copy;
    }
}
