package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.DisposalPlanReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.IDisposalPlanEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 处置方案实体（方圆对象类型原名：处置方案）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>方案编号（planCode，BASE）</li>
 * <li>方案名称（planName，BASE）</li>
 * <li>关联列车（associatedTrain，REF）</li>
 * <li>列车通过所需时间（trainPassTime，BASE）</li>
 * <li>停运下达时刻（suspensionIssueTime，BASE）</li>
 * <li>停止放行时刻（releaseStopTime，BASE）</li>
 * </ul>
 */
@Schema(
        title = "处置方案",
        description = "方圆对象类型：处置方案"
)
@GromaMeta(
        id = "tC68Fd9LVtosk0k99dh",
        zhName = "处置方案",
        kind = "TYPE"
)
public class DisposalPlanEntity extends BaseSimEntity implements DisposalPlanReadOnly, IDisposalPlanEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("OBTCAgC5Tmcl43i2mm1", "方案编号", "planCode", "BASE", "java.lang.String", ""), new GromaMemberMeta("7Bp66DgYb2V8fETM9cn", "方案名称", "planName", "BASE", "java.lang.String", ""), new GromaMemberMeta("TF4mXyd1s1042tC59RF", "关联列车", "associatedTrain", "REF", "com.groma.models.emergencydeduction.model.entity.TrainEntity", ""), new GromaMemberMeta("19q3SfYLRhqA88iUJql", "列车通过所需时间", "trainPassTime", "BASE", "double", ""), new GromaMemberMeta("3BwNyfwN6fQG8BpIWNY", "停运下达时刻", "suspensionIssueTime", "BASE", "double", ""), new GromaMemberMeta("3RbbmH5C4WtrSAB9WnB", "停止放行时刻", "releaseStopTime", "BASE", "double", ""));

    /**
     * 方案编号（方圆属性成员原名：方案编号）
     */
    @Schema(
            title = "方案编号",
            description = "方案编号",
            example = "planCode"
    )
    @GromaMeta(
            id = "OBTCAgC5Tmcl43i2mm1",
            zhName = "方案编号",
            kind = "FIELD"
    )
    private String planCode = "";

    /**
     * 方案名称（方圆属性成员原名：方案名称）
     */
    @Schema(
            title = "方案名称",
            description = "方案名称",
            example = "planName"
    )
    @GromaMeta(
            id = "7Bp66DgYb2V8fETM9cn",
            zhName = "方案名称",
            kind = "FIELD"
    )
    private String planName = "";

    /**
     * 关联列车（方圆对象成员原名：关联列车）
     */
    @Schema(
            title = "关联列车",
            description = "关联列车",
            example = "associatedTrain_01"
    )
    @GromaMeta(
            id = "TF4mXyd1s1042tC59RF",
            zhName = "关联列车",
            kind = "FIELD"
    )
    private TrainEntity associatedTrain = null;

    /**
     * 列车通过所需时间（方圆属性成员原名：列车通过所需时间）
     */
    @Schema(
            title = "列车通过所需时间",
            description = "列车通过所需时间",
            example = "0.0"
    )
    @GromaMeta(
            id = "19q3SfYLRhqA88iUJql",
            zhName = "列车通过所需时间",
            kind = "FIELD"
    )
    private double trainPassTime = 0.0D;

    /**
     * 停运下达时刻（方圆属性成员原名：停运下达时刻）
     */
    @Schema(
            title = "停运下达时刻",
            description = "停运下达时刻",
            example = "0.0"
    )
    @GromaMeta(
            id = "3BwNyfwN6fQG8BpIWNY",
            zhName = "停运下达时刻",
            kind = "FIELD"
    )
    private double suspensionIssueTime = 0.0D;

    /**
     * 停止放行时刻（方圆属性成员原名：停止放行时刻）
     */
    @Schema(
            title = "停止放行时刻",
            description = "停止放行时刻",
            example = "0.0"
    )
    @GromaMeta(
            id = "3RbbmH5C4WtrSAB9WnB",
            zhName = "停止放行时刻",
            kind = "FIELD"
    )
    private double releaseStopTime = 0.0D;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public DisposalPlanEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "DisposalPlan";
    }

    @Override
    public String getTypeZhName() {
        return "处置方案";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getPlanCode() {
        return this.planCode;
    }

    /**
     * 写入方案编号并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setPlanCode(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.planCode, value)) {
            return;
        }
        String before = this.planCode;
        this.planCode = value;
        markDirty(0);
        ctx.onMemberChanged(this, "OBTCAgC5Tmcl43i2mm1", before, value);
    }

    /**
     * 直接写入方案编号（不发事件；仅用于初始化与对象创建期）
     */
    public void setPlanCode(String value) {
        this.planCode = value;
    }

    @Override
    public String getPlanName() {
        return this.planName;
    }

    /**
     * 写入方案名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setPlanName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.planName, value)) {
            return;
        }
        String before = this.planName;
        this.planName = value;
        markDirty(1);
        ctx.onMemberChanged(this, "7Bp66DgYb2V8fETM9cn", before, value);
    }

    /**
     * 直接写入方案名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setPlanName(String value) {
        this.planName = value;
    }

    @Override
    public TrainEntity getAssociatedTrain() {
        return this.associatedTrain;
    }

    /**
     * 写入关联列车并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setAssociatedTrain(TrainEntity value, GromaWorldContext ctx) {
        if (this.associatedTrain == value) {
            return;
        }
        TrainEntity before = this.associatedTrain;
        this.associatedTrain = value;
        markDirty(2);
        ctx.onMemberChanged(this, "TF4mXyd1s1042tC59RF", before, value);
    }

    @Override
    public double getTrainPassTime() {
        return this.trainPassTime;
    }

    /**
     * 写入列车通过所需时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setTrainPassTime(double value, GromaWorldContext ctx) {
        if (this.trainPassTime == value) {
            return;
        }
        double before = this.trainPassTime;
        this.trainPassTime = value;
        markDirty(3);
        ctx.onMemberChanged(this, "19q3SfYLRhqA88iUJql", before, value);
    }

    /**
     * 直接写入列车通过所需时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setTrainPassTime(double value) {
        this.trainPassTime = value;
    }

    @Override
    public double getSuspensionIssueTime() {
        return this.suspensionIssueTime;
    }

    /**
     * 写入停运下达时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setSuspensionIssueTime(double value, GromaWorldContext ctx) {
        if (this.suspensionIssueTime == value) {
            return;
        }
        double before = this.suspensionIssueTime;
        this.suspensionIssueTime = value;
        markDirty(4);
        ctx.onMemberChanged(this, "3BwNyfwN6fQG8BpIWNY", before, value);
    }

    /**
     * 直接写入停运下达时刻（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuspensionIssueTime(double value) {
        this.suspensionIssueTime = value;
    }

    @Override
    public double getReleaseStopTime() {
        return this.releaseStopTime;
    }

    /**
     * 写入停止放行时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setReleaseStopTime(double value, GromaWorldContext ctx) {
        if (this.releaseStopTime == value) {
            return;
        }
        double before = this.releaseStopTime;
        this.releaseStopTime = value;
        markDirty(5);
        ctx.onMemberChanged(this, "3RbbmH5C4WtrSAB9WnB", before, value);
    }

    /**
     * 直接写入停止放行时刻（不发事件；仅用于初始化与对象创建期）
     */
    public void setReleaseStopTime(double value) {
        this.releaseStopTime = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "OBTCAgC5Tmcl43i2mm1" -> {
                return this.planCode;
            }
            case "7Bp66DgYb2V8fETM9cn" -> {
                return this.planName;
            }
            case "TF4mXyd1s1042tC59RF" -> {
                return this.associatedTrain;
            }
            case "19q3SfYLRhqA88iUJql" -> {
                return this.trainPassTime;
            }
            case "3BwNyfwN6fQG8BpIWNY" -> {
                return this.suspensionIssueTime;
            }
            case "3RbbmH5C4WtrSAB9WnB" -> {
                return this.releaseStopTime;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "OBTCAgC5Tmcl43i2mm1" -> {
                this.setPlanCode(GromaValues.toText(value), ctx);
            }
            case "7Bp66DgYb2V8fETM9cn" -> {
                this.setPlanName(GromaValues.toText(value), ctx);
            }
            case "TF4mXyd1s1042tC59RF" -> {
                this.setAssociatedTrain((TrainEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "19q3SfYLRhqA88iUJql" -> {
                this.setTrainPassTime(GromaValues.toDouble(value), ctx);
            }
            case "3BwNyfwN6fQG8BpIWNY" -> {
                this.setSuspensionIssueTime(GromaValues.toDouble(value), ctx);
            }
            case "3RbbmH5C4WtrSAB9WnB" -> {
                this.setReleaseStopTime(GromaValues.toDouble(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public DisposalPlanEntity copy(GromaWorldContext ctx) {
        DisposalPlanEntity copy = new DisposalPlanEntity(ctx.nextInstanceId("DisposalPlan"));
        copy.openCreation();
        copy.setPlanCode(this.getPlanCode());
        copy.setPlanName(this.getPlanName());
        copy.setAssociatedTrain(this.getAssociatedTrain(), ctx);
        copy.setTrainPassTime(this.getTrainPassTime());
        copy.setSuspensionIssueTime(this.getSuspensionIssueTime());
        copy.setReleaseStopTime(this.getReleaseStopTime());
        ctx.register(copy);
        return copy;
    }
}
