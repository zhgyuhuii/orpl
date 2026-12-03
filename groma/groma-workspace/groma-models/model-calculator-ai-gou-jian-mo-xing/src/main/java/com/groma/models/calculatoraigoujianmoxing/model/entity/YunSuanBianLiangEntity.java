package com.groma.models.calculatoraigoujianmoxing.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.entity.api.IYunSuanBianLiangEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.api.YunSuanBianLiangReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 运算变量实体（方圆对象类型原名：运算变量）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>变量b（bianLiangB，BASE）</li>
 * <li>变量a（bianLiangA，BASE）</li>
 * </ul>
 */
@Schema(
        title = "运算变量",
        description = "方圆对象类型：运算变量"
)
@GromaMeta(
        id = "f23241b1a2e3411b8129c9136e435ad7",
        zhName = "运算变量",
        kind = "TYPE"
)
public class YunSuanBianLiangEntity extends BaseSimEntity implements YunSuanBianLiangReadOnly, IYunSuanBianLiangEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("bc0147bddf8f459483d69bdbfb4cc607", "变量b", "bianLiangB", "BASE", "double", ""), new GromaMemberMeta("0c2960f77bff4fc1aeada0496710b9d1", "变量a", "bianLiangA", "BASE", "double", ""));

    /**
     * 变量b（方圆属性成员原名：变量b）
     */
    @Schema(
            title = "变量b",
            description = "变量b",
            example = "0.0"
    )
    @GromaMeta(
            id = "bc0147bddf8f459483d69bdbfb4cc607",
            zhName = "变量b",
            kind = "FIELD"
    )
    private double bianLiangB = 0.0D;

    /**
     * 变量a（方圆属性成员原名：变量a）
     */
    @Schema(
            title = "变量a",
            description = "变量a",
            example = "0.0"
    )
    @GromaMeta(
            id = "0c2960f77bff4fc1aeada0496710b9d1",
            zhName = "变量a",
            kind = "FIELD"
    )
    private double bianLiangA = 0.0D;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public YunSuanBianLiangEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "YunSuanBianLiang";
    }

    @Override
    public String getTypeZhName() {
        return "运算变量";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public double getBianLiangB() {
        return this.bianLiangB;
    }

    /**
     * 写入变量b并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setBianLiangB(double value, GromaWorldContext ctx) {
        if (this.bianLiangB == value) {
            return;
        }
        double before = this.bianLiangB;
        this.bianLiangB = value;
        markDirty(0);
        ctx.onMemberChanged(this, "bc0147bddf8f459483d69bdbfb4cc607", before, value);
    }

    /**
     * 直接写入变量b（不发事件；仅用于初始化与对象创建期）
     */
    public void setBianLiangB(double value) {
        this.bianLiangB = value;
    }

    @Override
    public double getBianLiangA() {
        return this.bianLiangA;
    }

    /**
     * 写入变量a并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setBianLiangA(double value, GromaWorldContext ctx) {
        if (this.bianLiangA == value) {
            return;
        }
        double before = this.bianLiangA;
        this.bianLiangA = value;
        markDirty(1);
        ctx.onMemberChanged(this, "0c2960f77bff4fc1aeada0496710b9d1", before, value);
    }

    /**
     * 直接写入变量a（不发事件；仅用于初始化与对象创建期）
     */
    public void setBianLiangA(double value) {
        this.bianLiangA = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "bc0147bddf8f459483d69bdbfb4cc607" -> {
                return this.bianLiangB;
            }
            case "0c2960f77bff4fc1aeada0496710b9d1" -> {
                return this.bianLiangA;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "bc0147bddf8f459483d69bdbfb4cc607" -> {
                this.setBianLiangB(GromaValues.toDouble(value), ctx);
            }
            case "0c2960f77bff4fc1aeada0496710b9d1" -> {
                this.setBianLiangA(GromaValues.toDouble(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public YunSuanBianLiangEntity copy(GromaWorldContext ctx) {
        YunSuanBianLiangEntity copy = new YunSuanBianLiangEntity(ctx.nextInstanceId("YunSuanBianLiang"));
        copy.openCreation();
        copy.setBianLiangB(this.getBianLiangB());
        copy.setBianLiangA(this.getBianLiangA());
        ctx.register(copy);
        return copy;
    }
}
