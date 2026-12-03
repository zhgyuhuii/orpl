package com.groma.models.duojichengmoxing.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.duojichengmoxing.model.entity.api.FuLei1ReadOnly;
import com.groma.models.duojichengmoxing.model.entity.api.IFuLei1Entity;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 父类1实体（方圆对象类型原名：父类1）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>成员（member，BASE）</li>
 * </ul>
 */
@Schema(
        title = "父类1",
        description = "方圆对象类型：父类1"
)
@GromaMeta(
        id = "5OCcqxPlAu6W2xO7MuK",
        zhName = "父类1",
        kind = "TYPE"
)
public class FuLei1Entity extends BaseSimEntity implements FuLei1ReadOnly, IFuLei1Entity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("0VAPHVstGDVtAzDODMa", "成员", "member", "BASE", "java.lang.String", ""));

    /**
     * 成员（方圆属性成员原名：成员） 默认值：1
     */
    @Schema(
            title = "成员",
            description = "成员；默认值：1",
            example = "member"
    )
    @GromaMeta(
            id = "0VAPHVstGDVtAzDODMa",
            zhName = "成员",
            kind = "FIELD"
    )
    protected String member = "1";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public FuLei1Entity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "FuLei1";
    }

    @Override
    public String getTypeZhName() {
        return "父类1";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getMember() {
        return this.member;
    }

    /**
     * 写入成员并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setMember(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.member, value)) {
            return;
        }
        String before = this.member;
        this.member = value;
        markDirty(0);
        ctx.onMemberChanged(this, "0VAPHVstGDVtAzDODMa", before, value);
    }

    /**
     * 直接写入成员（不发事件；仅用于初始化与对象创建期）
     */
    public void setMember(String value) {
        this.member = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "0VAPHVstGDVtAzDODMa" -> {
                return this.member;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "0VAPHVstGDVtAzDODMa" -> {
                this.setMember(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public FuLei1Entity copy(GromaWorldContext ctx) {
        FuLei1Entity copy = new FuLei1Entity(ctx.nextInstanceId("FuLei1"));
        copy.openCreation();
        copy.setMember(this.getMember());
        ctx.register(copy);
        return copy;
    }
}
