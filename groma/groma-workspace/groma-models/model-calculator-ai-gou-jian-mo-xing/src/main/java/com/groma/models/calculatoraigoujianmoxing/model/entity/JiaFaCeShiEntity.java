package com.groma.models.calculatoraigoujianmoxing.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.entity.api.IJiaFaCeShiEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.api.JiaFaCeShiReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 加法测试实体（方圆对象类型原名：加法测试）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>计算器实例（calculatorShiLi，REF）</li>
 * <li>测试变量（ceShiBianLiang，REF）</li>
 * </ul>
 */
@Schema(
        title = "加法测试",
        description = "方圆对象类型：加法测试"
)
@GromaMeta(
        id = "cf53997833864da090fd4fb004ae4bb1",
        zhName = "加法测试",
        kind = "TYPE"
)
public class JiaFaCeShiEntity extends BaseSimEntity implements JiaFaCeShiReadOnly, IJiaFaCeShiEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("32a7dbcac6bf4f478423f89ec6ea22c1", "计算器实例", "calculatorShiLi", "REF", "com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity", ""), new GromaMemberMeta("a6fa16961a0c477baf540b0c8b066fb7", "测试变量", "ceShiBianLiang", "REF", "com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity", ""));

    /**
     * 计算器实例（方圆对象成员原名：计算器实例）
     */
    @Schema(
            title = "计算器实例",
            description = "计算器实例",
            example = "calculatorShiLi_01"
    )
    @GromaMeta(
            id = "32a7dbcac6bf4f478423f89ec6ea22c1",
            zhName = "计算器实例",
            kind = "FIELD"
    )
    private CalculatorEntity calculatorShiLi = null;

    /**
     * 测试变量（方圆对象成员原名：测试变量）
     */
    @Schema(
            title = "测试变量",
            description = "测试变量",
            example = "ceShiBianLiang_01"
    )
    @GromaMeta(
            id = "a6fa16961a0c477baf540b0c8b066fb7",
            zhName = "测试变量",
            kind = "FIELD"
    )
    private YunSuanBianLiangEntity ceShiBianLiang = null;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public JiaFaCeShiEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "JiaFaCeShi";
    }

    @Override
    public String getTypeZhName() {
        return "加法测试";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public CalculatorEntity getCalculatorShiLi() {
        return this.calculatorShiLi;
    }

    /**
     * 写入计算器实例并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCalculatorShiLi(CalculatorEntity value, GromaWorldContext ctx) {
        if (this.calculatorShiLi == value) {
            return;
        }
        CalculatorEntity before = this.calculatorShiLi;
        this.calculatorShiLi = value;
        markDirty(0);
        ctx.onMemberChanged(this, "32a7dbcac6bf4f478423f89ec6ea22c1", before, value);
    }

    @Override
    public YunSuanBianLiangEntity getCeShiBianLiang() {
        return this.ceShiBianLiang;
    }

    /**
     * 写入测试变量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCeShiBianLiang(YunSuanBianLiangEntity value, GromaWorldContext ctx) {
        if (this.ceShiBianLiang == value) {
            return;
        }
        YunSuanBianLiangEntity before = this.ceShiBianLiang;
        this.ceShiBianLiang = value;
        markDirty(1);
        ctx.onMemberChanged(this, "a6fa16961a0c477baf540b0c8b066fb7", before, value);
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "32a7dbcac6bf4f478423f89ec6ea22c1" -> {
                return this.calculatorShiLi;
            }
            case "a6fa16961a0c477baf540b0c8b066fb7" -> {
                return this.ceShiBianLiang;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "32a7dbcac6bf4f478423f89ec6ea22c1" -> {
                this.setCalculatorShiLi((CalculatorEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "a6fa16961a0c477baf540b0c8b066fb7" -> {
                this.setCeShiBianLiang((YunSuanBianLiangEntity) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public JiaFaCeShiEntity copy(GromaWorldContext ctx) {
        JiaFaCeShiEntity copy = new JiaFaCeShiEntity(ctx.nextInstanceId("JiaFaCeShi"));
        copy.openCreation();
        copy.setCalculatorShiLi(this.getCalculatorShiLi(), ctx);
        copy.setCeShiBianLiang(this.getCeShiBianLiang(), ctx);
        ctx.register(copy);
        return copy;
    }
}
