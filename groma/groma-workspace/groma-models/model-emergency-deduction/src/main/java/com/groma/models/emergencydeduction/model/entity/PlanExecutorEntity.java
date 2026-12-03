package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.IPlanExecutorEntity;
import com.groma.models.emergencydeduction.model.entity.api.PlanExecutorReadOnly;
import com.groma.models.emergencydeduction.model.enums.TaskStateEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 方案执行器实体（方圆对象类型原名：方案执行器）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>在行方案（activePlan，REF）</li>
 * <li>当前方案阶段（currentPlanStage，ENUM）</li>
 * <li>实际下达时刻（actualIssueTime，BASE）</li>
 * <li>实际生效时刻（actualEffectiveTime，BASE）</li>
 * </ul>
 */
@Schema(
        title = "方案执行器",
        description = "方圆对象类型：方案执行器"
)
@GromaMeta(
        id = "UrnMgdozR6U0RD16t7e",
        zhName = "方案执行器",
        kind = "TYPE"
)
public class PlanExecutorEntity extends BaseSimEntity implements PlanExecutorReadOnly, IPlanExecutorEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("HB7zpDC3Io6LenM9r40", "在行方案", "activePlan", "REF", "com.groma.models.emergencydeduction.model.entity.DisposalPlanEntity", ""), new GromaMemberMeta("Kv3sm5mmHP0jqffYvyj", "当前方案阶段", "currentPlanStage", "ENUM", "com.groma.models.emergencydeduction.model.enums.TaskStateEnum", ""), new GromaMemberMeta("1KkOErFnwMazQcD9PJ5", "实际下达时刻", "actualIssueTime", "BASE", "double", ""), new GromaMemberMeta("goZAX8DLcpWijUPELNo", "实际生效时刻", "actualEffectiveTime", "BASE", "double", ""));

    /**
     * 在行方案（方圆对象成员原名：在行方案）
     */
    @Schema(
            title = "在行方案",
            description = "在行方案",
            example = "activePlan_01"
    )
    @GromaMeta(
            id = "HB7zpDC3Io6LenM9r40",
            zhName = "在行方案",
            kind = "FIELD"
    )
    private DisposalPlanEntity activePlan = null;

    /**
     * 当前方案阶段（方圆状态成员原名：当前方案阶段） 初始状态：待下达
     */
    @Schema(
            title = "当前方案阶段",
            description = "当前方案阶段；初始状态：待下达",
            example = "待下达"
    )
    @GromaMeta(
            id = "Kv3sm5mmHP0jqffYvyj",
            zhName = "当前方案阶段",
            kind = "FIELD",
            initState = "待下达"
    )
    private TaskStateEnum currentPlanStage = TaskStateEnum.PENDING_ISSUE;

    /**
     * 实际下达时刻（方圆属性成员原名：实际下达时刻）
     */
    @Schema(
            title = "实际下达时刻",
            description = "实际下达时刻",
            example = "0.0"
    )
    @GromaMeta(
            id = "1KkOErFnwMazQcD9PJ5",
            zhName = "实际下达时刻",
            kind = "FIELD"
    )
    private double actualIssueTime = 0.0D;

    /**
     * 实际生效时刻（方圆属性成员原名：实际生效时刻）
     */
    @Schema(
            title = "实际生效时刻",
            description = "实际生效时刻",
            example = "0.0"
    )
    @GromaMeta(
            id = "goZAX8DLcpWijUPELNo",
            zhName = "实际生效时刻",
            kind = "FIELD"
    )
    private double actualEffectiveTime = 0.0D;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public PlanExecutorEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "PlanExecutor";
    }

    @Override
    public String getTypeZhName() {
        return "方案执行器";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public DisposalPlanEntity getActivePlan() {
        return this.activePlan;
    }

    /**
     * 写入在行方案并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setActivePlan(DisposalPlanEntity value, GromaWorldContext ctx) {
        if (this.activePlan == value) {
            return;
        }
        DisposalPlanEntity before = this.activePlan;
        this.activePlan = value;
        markDirty(0);
        ctx.onMemberChanged(this, "HB7zpDC3Io6LenM9r40", before, value);
    }

    @Override
    public TaskStateEnum getCurrentPlanStage() {
        return this.currentPlanStage;
    }

    /**
     * 写入当前方案阶段并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCurrentPlanStage(TaskStateEnum value, GromaWorldContext ctx) {
        if (this.currentPlanStage == value) {
            return;
        }
        TaskStateEnum before = this.currentPlanStage;
        this.currentPlanStage = value;
        markDirty(1);
        ctx.onMemberChanged(this, "Kv3sm5mmHP0jqffYvyj", before, value);
    }

    /**
     * 直接写入当前方案阶段（不发事件；仅用于初始化与对象创建期）
     */
    public void setCurrentPlanStage(TaskStateEnum value) {
        this.currentPlanStage = value;
    }

    @Override
    public double getActualIssueTime() {
        return this.actualIssueTime;
    }

    /**
     * 写入实际下达时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setActualIssueTime(double value, GromaWorldContext ctx) {
        if (this.actualIssueTime == value) {
            return;
        }
        double before = this.actualIssueTime;
        this.actualIssueTime = value;
        markDirty(2);
        ctx.onMemberChanged(this, "1KkOErFnwMazQcD9PJ5", before, value);
    }

    /**
     * 直接写入实际下达时刻（不发事件；仅用于初始化与对象创建期）
     */
    public void setActualIssueTime(double value) {
        this.actualIssueTime = value;
    }

    @Override
    public double getActualEffectiveTime() {
        return this.actualEffectiveTime;
    }

    /**
     * 写入实际生效时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setActualEffectiveTime(double value, GromaWorldContext ctx) {
        if (this.actualEffectiveTime == value) {
            return;
        }
        double before = this.actualEffectiveTime;
        this.actualEffectiveTime = value;
        markDirty(3);
        ctx.onMemberChanged(this, "goZAX8DLcpWijUPELNo", before, value);
    }

    /**
     * 直接写入实际生效时刻（不发事件；仅用于初始化与对象创建期）
     */
    public void setActualEffectiveTime(double value) {
        this.actualEffectiveTime = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "HB7zpDC3Io6LenM9r40" -> {
                return this.activePlan;
            }
            case "Kv3sm5mmHP0jqffYvyj" -> {
                return this.currentPlanStage;
            }
            case "1KkOErFnwMazQcD9PJ5" -> {
                return this.actualIssueTime;
            }
            case "goZAX8DLcpWijUPELNo" -> {
                return this.actualEffectiveTime;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "HB7zpDC3Io6LenM9r40" -> {
                this.setActivePlan((DisposalPlanEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "Kv3sm5mmHP0jqffYvyj" -> {
                this.setCurrentPlanStage(value == null ? null : GromaValues.toEnum(TaskStateEnum.class, value), ctx);
            }
            case "1KkOErFnwMazQcD9PJ5" -> {
                this.setActualIssueTime(GromaValues.toDouble(value), ctx);
            }
            case "goZAX8DLcpWijUPELNo" -> {
                this.setActualEffectiveTime(GromaValues.toDouble(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public PlanExecutorEntity copy(GromaWorldContext ctx) {
        PlanExecutorEntity copy = new PlanExecutorEntity(ctx.nextInstanceId("PlanExecutor"));
        copy.openCreation();
        copy.setActivePlan(this.getActivePlan(), ctx);
        copy.setCurrentPlanStage(this.getCurrentPlanStage());
        copy.setActualIssueTime(this.getActualIssueTime());
        copy.setActualEffectiveTime(this.getActualEffectiveTime());
        ctx.register(copy);
        return copy;
    }
}
