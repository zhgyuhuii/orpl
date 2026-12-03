package com.groma.models.duojichengmoxing.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.duojichengmoxing.model.entity.api.FuLei2ReadOnly;
import com.groma.models.duojichengmoxing.model.entity.api.FuLei3ReadOnly;
import com.groma.models.duojichengmoxing.model.entity.api.IZiLeiEntity;
import com.groma.models.duojichengmoxing.model.entity.api.ZiLeiReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 子类实体（方圆对象类型原名：子类；继承自 父类1）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>成员（member，BASE）</li>
 * <li>成员（member，BASE）</li>
 * <li>父类3成员（fuLei3Member，BASE）</li>
 * </ul>
 */
@Schema(
        title = "子类",
        description = "方圆对象类型：子类"
)
@GromaMeta(
        id = "HcF2st0w4m9yfnKrTYG",
        zhName = "子类",
        kind = "TYPE"
)
public class ZiLeiEntity extends FuLei1Entity implements ZiLeiReadOnly, IZiLeiEntity, FuLei2ReadOnly, FuLei3ReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("0VAPHVstGDVtAzDODMa", "成员", "member", "BASE", "java.lang.String", ""), new GromaMemberMeta("TzpBpt24Bv6K31jWo2U", "成员", "member", "BASE", "java.lang.String", ""), new GromaMemberMeta("kvNUMgpDS4jjJPa4Fpc", "父类3成员", "fuLei3Member", "BASE", "long", ""), new GromaMemberMeta("EiuLMG1IQSCCIu13eO0", "成员", "member", "BASE", "java.lang.String", ""), new GromaMemberMeta("reZCerteNbCJOPOLfr7", "父类3成员", "fuLei3Member", "BASE", "java.lang.String", ""));

    /**
     * 成员（方圆属性成员原名：成员） 默认值：2
     */
    @Schema(
            title = "成员",
            description = "成员；默认值：2",
            example = "member"
    )
    @GromaMeta(
            id = "TzpBpt24Bv6K31jWo2U",
            zhName = "成员",
            kind = "FIELD"
    )
    private String member = "2";

    /**
     * 父类3成员（方圆属性成员原名：父类3成员） 默认值：5
     */
    @Schema(
            title = "父类3成员",
            description = "父类3成员；默认值：5",
            example = "0"
    )
    @GromaMeta(
            id = "kvNUMgpDS4jjJPa4Fpc",
            zhName = "父类3成员",
            kind = "FIELD"
    )
    private long fuLei3Member = 5L;

    /**
     * R01 副父类【父类2】组合委托实例（复用宿主实例标识）
     */
    private FuLei2Entity mixinFuLei2Entity;

    /**
     * R01 副父类【父类3】组合委托实例（复用宿主实例标识）
     */
    private FuLei3Entity mixinFuLei3Entity;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ZiLeiEntity(String instanceId) {
        super(instanceId);
        this.mixinFuLei2Entity = new FuLei2Entity(instanceId);
        this.mixinFuLei3Entity = new FuLei3Entity(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ZiLei";
    }

    @Override
    public String getTypeZhName() {
        return "子类";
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
        markDirty(1);
        ctx.onMemberChanged(this, "TzpBpt24Bv6K31jWo2U", before, value);
    }

    /**
     * 直接写入成员（不发事件；仅用于初始化与对象创建期）
     */
    public void setMember(String value) {
        this.member = value;
    }

    @Override
    public long getFuLei3Member() {
        return this.fuLei3Member;
    }

    /**
     * 写入父类3成员并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setFuLei3Member(long value, GromaWorldContext ctx) {
        if (this.fuLei3Member == value) {
            return;
        }
        long before = this.fuLei3Member;
        this.fuLei3Member = value;
        markDirty(2);
        ctx.onMemberChanged(this, "kvNUMgpDS4jjJPa4Fpc", before, value);
    }

    /**
     * 直接写入父类3成员（不发事件；仅用于初始化与对象创建期）
     */
    public void setFuLei3Member(long value) {
        this.fuLei3Member = value;
    }

    /**
     * R01 副父类成员：成员（委托至 父类2）
     */
    @Override
    public String getMember() {
        return this.mixinFuLei2Entity.getMember();
    }

    /**
     * R01 副父类成员写入：成员（委托至 父类2，事件经其带 ctx 写入发出）
     */
    public void setMember(String value, GromaWorldContext ctx) {
        this.mixinFuLei2Entity.setMember(value, ctx);
    }

    /**
     * R01 副父类成员：父类3成员（委托至 父类3）
     */
    @Override
    public String getFuLei3Member() {
        return this.mixinFuLei3Entity.getFuLei3Member();
    }

    /**
     * R01 副父类成员写入：父类3成员（委托至 父类3，事件经其带 ctx 写入发出）
     */
    public void setFuLei3Member(String value, GromaWorldContext ctx) {
        this.mixinFuLei3Entity.setFuLei3Member(value, ctx);
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "0VAPHVstGDVtAzDODMa" -> {
                return this.member;
            }
            case "TzpBpt24Bv6K31jWo2U" -> {
                return this.member;
            }
            case "kvNUMgpDS4jjJPa4Fpc" -> {
                return this.fuLei3Member;
            }
            case "EiuLMG1IQSCCIu13eO0" -> {
                return this.mixinFuLei2Entity.getMember();
            }
            case "reZCerteNbCJOPOLfr7" -> {
                return this.mixinFuLei3Entity.getFuLei3Member();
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
            case "TzpBpt24Bv6K31jWo2U" -> {
                this.setMember(GromaValues.toText(value), ctx);
            }
            case "kvNUMgpDS4jjJPa4Fpc" -> {
                this.setFuLei3Member(GromaValues.toLong(value), ctx);
            }
            case "EiuLMG1IQSCCIu13eO0" -> {
                this.mixinFuLei2Entity.setMember(GromaValues.toText(value), ctx);
            }
            case "reZCerteNbCJOPOLfr7" -> {
                this.mixinFuLei3Entity.setFuLei3Member(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ZiLeiEntity copy(GromaWorldContext ctx) {
        ZiLeiEntity copy = new ZiLeiEntity(ctx.nextInstanceId("ZiLei"));
        copy.openCreation();
        copy.setMember(this.getMember());
        copy.setMember(this.getMember());
        copy.setFuLei3Member(this.getFuLei3Member());
        ctx.register(copy);
        return copy;
    }
}
