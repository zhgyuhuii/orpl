package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.CombatPlanReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 作战计划实体（方圆对象类型原名：作战计划）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>名称（name，BASE）</li>
 * <li>描述（miaoShu，BASE）</li>
 * <li>计划标识（plannedIdentifier，BASE）</li>
 * <li>创建时间（createTime，BASE）</li>
 * </ul>
 */
@Schema(
        title = "作战计划",
        description = "方圆对象类型：作战计划"
)
@GromaMeta(
        id = "gxji978rCb6sjxoMu7n",
        zhName = "作战计划",
        kind = "TYPE"
)
public class CombatPlanEntity extends BaseSimEntity implements CombatPlanReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("vPHEHaGB6X8flT00eEm", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("gCrzFZwsdobz3X0BL09", "描述", "miaoShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("DIxoKNDps5skxscQGA4", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("AM0ysODEftJvWAnRvmC", "创建时间", "createTime", "BASE", "long", ""));

    /**
     * 名称（方圆属性成员原名：名称）
     */
    @Schema(
            title = "名称",
            description = "名称",
            example = "name"
    )
    @GromaMeta(
            id = "vPHEHaGB6X8flT00eEm",
            zhName = "名称",
            kind = "FIELD"
    )
    private String name = "";

    /**
     * 描述（方圆属性成员原名：描述）
     */
    @Schema(
            title = "描述",
            description = "描述",
            example = "miaoShu"
    )
    @GromaMeta(
            id = "gCrzFZwsdobz3X0BL09",
            zhName = "描述",
            kind = "FIELD"
    )
    private String miaoShu = "";

    /**
     * 计划标识（方圆属性成员原名：计划标识）
     */
    @Schema(
            title = "计划标识",
            description = "计划标识",
            example = "plannedIdentifier"
    )
    @GromaMeta(
            id = "DIxoKNDps5skxscQGA4",
            zhName = "计划标识",
            kind = "FIELD"
    )
    private String plannedIdentifier = "";

    /**
     * 创建时间（方圆属性成员原名：创建时间）
     */
    @Schema(
            title = "创建时间",
            description = "创建时间",
            example = "0"
    )
    @GromaMeta(
            id = "AM0ysODEftJvWAnRvmC",
            zhName = "创建时间",
            kind = "FIELD"
    )
    private long createTime = 0L;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public CombatPlanEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "CombatPlan";
    }

    @Override
    public String getTypeZhName() {
        return "作战计划";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getName() {
        return this.name;
    }

    /**
     * 写入名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.name, value)) {
            return;
        }
        String before = this.name;
        this.name = value;
        markDirty(0);
        ctx.onMemberChanged(this, "vPHEHaGB6X8flT00eEm", before, value);
    }

    /**
     * 直接写入名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setName(String value) {
        this.name = value;
    }

    @Override
    public String getMiaoShu() {
        return this.miaoShu;
    }

    /**
     * 写入描述并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setMiaoShu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.miaoShu, value)) {
            return;
        }
        String before = this.miaoShu;
        this.miaoShu = value;
        markDirty(1);
        ctx.onMemberChanged(this, "gCrzFZwsdobz3X0BL09", before, value);
    }

    /**
     * 直接写入描述（不发事件；仅用于初始化与对象创建期）
     */
    public void setMiaoShu(String value) {
        this.miaoShu = value;
    }

    @Override
    public String getPlannedIdentifier() {
        return this.plannedIdentifier;
    }

    /**
     * 写入计划标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setPlannedIdentifier(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.plannedIdentifier, value)) {
            return;
        }
        String before = this.plannedIdentifier;
        this.plannedIdentifier = value;
        markDirty(2);
        ctx.onMemberChanged(this, "DIxoKNDps5skxscQGA4", before, value);
    }

    /**
     * 直接写入计划标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setPlannedIdentifier(String value) {
        this.plannedIdentifier = value;
    }

    @Override
    public long getCreateTime() {
        return this.createTime;
    }

    /**
     * 写入创建时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCreateTime(long value, GromaWorldContext ctx) {
        if (this.createTime == value) {
            return;
        }
        long before = this.createTime;
        this.createTime = value;
        markDirty(3);
        ctx.onMemberChanged(this, "AM0ysODEftJvWAnRvmC", before, value);
    }

    /**
     * 直接写入创建时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setCreateTime(long value) {
        this.createTime = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "vPHEHaGB6X8flT00eEm" -> {
                return this.name;
            }
            case "gCrzFZwsdobz3X0BL09" -> {
                return this.miaoShu;
            }
            case "DIxoKNDps5skxscQGA4" -> {
                return this.plannedIdentifier;
            }
            case "AM0ysODEftJvWAnRvmC" -> {
                return this.createTime;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "vPHEHaGB6X8flT00eEm" -> {
                this.setName(GromaValues.toText(value), ctx);
            }
            case "gCrzFZwsdobz3X0BL09" -> {
                this.setMiaoShu(GromaValues.toText(value), ctx);
            }
            case "DIxoKNDps5skxscQGA4" -> {
                this.setPlannedIdentifier(GromaValues.toText(value), ctx);
            }
            case "AM0ysODEftJvWAnRvmC" -> {
                this.setCreateTime(GromaValues.toLong(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public CombatPlanEntity copy(GromaWorldContext ctx) {
        CombatPlanEntity copy = new CombatPlanEntity(ctx.nextInstanceId("CombatPlan"));
        copy.openCreation();
        copy.setName(this.getName());
        copy.setMiaoShu(this.getMiaoShu());
        copy.setPlannedIdentifier(this.getPlannedIdentifier());
        copy.setCreateTime(this.getCreateTime());
        ctx.register(copy);
        return copy;
    }
}
