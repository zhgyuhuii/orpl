package com.groma.models.duojichengmoxing.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.duojichengmoxing.model.entity.api.FuLei3ReadOnly;
import com.groma.models.duojichengmoxing.model.entity.api.IFuLei3Entity;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 父类3实体（方圆对象类型原名：父类3）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>父类3成员（fuLei3Member，BASE）</li>
 * </ul>
 */
@Schema(
        title = "父类3",
        description = "方圆对象类型：父类3"
)
@GromaMeta(
        id = "xBRkF1VRdb44rODzYD8",
        zhName = "父类3",
        kind = "TYPE"
)
public class FuLei3Entity extends BaseSimEntity implements FuLei3ReadOnly, IFuLei3Entity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("reZCerteNbCJOPOLfr7", "父类3成员", "fuLei3Member", "BASE", "java.lang.String", ""));

    /**
     * 父类3成员（方圆属性成员原名：父类3成员）
     */
    @Schema(
            title = "父类3成员",
            description = "父类3成员",
            example = "fuLei3Member"
    )
    @GromaMeta(
            id = "reZCerteNbCJOPOLfr7",
            zhName = "父类3成员",
            kind = "FIELD"
    )
    private String fuLei3Member = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public FuLei3Entity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "FuLei3";
    }

    @Override
    public String getTypeZhName() {
        return "父类3";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getFuLei3Member() {
        return this.fuLei3Member;
    }

    /**
     * 写入父类3成员并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setFuLei3Member(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.fuLei3Member, value)) {
            return;
        }
        String before = this.fuLei3Member;
        this.fuLei3Member = value;
        markDirty(0);
        ctx.onMemberChanged(this, "reZCerteNbCJOPOLfr7", before, value);
    }

    /**
     * 直接写入父类3成员（不发事件；仅用于初始化与对象创建期）
     */
    public void setFuLei3Member(String value) {
        this.fuLei3Member = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "reZCerteNbCJOPOLfr7" -> {
                return this.fuLei3Member;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "reZCerteNbCJOPOLfr7" -> {
                this.setFuLei3Member(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public FuLei3Entity copy(GromaWorldContext ctx) {
        FuLei3Entity copy = new FuLei3Entity(ctx.nextInstanceId("FuLei3"));
        copy.openCreation();
        copy.setFuLei3Member(this.getFuLei3Member());
        ctx.register(copy);
        return copy;
    }
}
