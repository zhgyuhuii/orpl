package com.groma.models.fanghuaxiangdingscene.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.entity.api.IZuoYeEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.api.ZuoYeReadOnly;
import com.groma.models.fanghuaxiangdingscene.model.enums.ZuoYeStageEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 作业实体（方圆对象类型原名：作业）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>作业任务（zuoYeTask，REF）</li>
 * <li>情况判断（decisionJudge，BASE）</li>
 * <li>方案（plan，REF）</li>
 * <li>决心报告（jueXinBaoGao，BASE）</li>
 * <li>分数（peopleCount，BASE）</li>
 * <li>评语（pingYu，BASE）</li>
 * <li>当前阶段（currentStage，ENUM）</li>
 * </ul>
 */
@Schema(
        title = "作业",
        description = "方圆对象类型：作业"
)
@GromaMeta(
        id = "294df7141f2f4bed992cf17dae116637",
        zhName = "作业",
        kind = "TYPE"
)
public class ZuoYeEntity extends BaseSimEntity implements ZuoYeReadOnly, IZuoYeEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("fdb3adbad0fa4e12923372f0c1a775b0", "作业任务", "zuoYeTask", "REF", "com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity", ""), new GromaMemberMeta("3666981aba87424093f0f3b9aee757ef", "情况判断", "decisionJudge", "BASE", "java.lang.String", ""), new GromaMemberMeta("54191289138f4ec2b05e0c51acf08b16", "方案", "plan", "REF", "com.groma.models.fanghuaxiangdingscene.model.entity.PlanEntity", ""), new GromaMemberMeta("b2b1fcb9130641f1a1bc5f27a837d4f8", "决心报告", "jueXinBaoGao", "BASE", "java.lang.String", ""), new GromaMemberMeta("a28ff08078384261bc62f83792f190d5", "分数", "peopleCount", "BASE", "java.lang.String", ""), new GromaMemberMeta("f5755912ea664fc98f39b7d91eb6d145", "评语", "pingYu", "BASE", "java.lang.String", ""), new GromaMemberMeta("8fc629fac0474cb18e3b854aa506bde1", "当前阶段", "currentStage", "ENUM", "com.groma.models.fanghuaxiangdingscene.model.enums.ZuoYeStageEnum", ""));

    /**
     * 作业任务（方圆对象成员原名：作业任务）
     */
    @Schema(
            title = "作业任务",
            description = "作业任务",
            example = "zuoYeTask_01"
    )
    @GromaMeta(
            id = "fdb3adbad0fa4e12923372f0c1a775b0",
            zhName = "作业任务",
            kind = "FIELD"
    )
    private ZuoYeTaskEntity zuoYeTask = null;

    /**
     * 情况判断（方圆属性成员原名：情况判断）
     */
    @Schema(
            title = "情况判断",
            description = "情况判断",
            example = "decisionJudge"
    )
    @GromaMeta(
            id = "3666981aba87424093f0f3b9aee757ef",
            zhName = "情况判断",
            kind = "FIELD"
    )
    private String decisionJudge = "";

    /**
     * 方案（方圆对象成员原名：方案）
     */
    @Schema(
            title = "方案",
            description = "方案",
            example = "plan_01"
    )
    @GromaMeta(
            id = "54191289138f4ec2b05e0c51acf08b16",
            zhName = "方案",
            kind = "FIELD"
    )
    private PlanEntity plan = null;

    /**
     * 决心报告（方圆属性成员原名：决心报告）
     */
    @Schema(
            title = "决心报告",
            description = "决心报告",
            example = "jueXinBaoGao"
    )
    @GromaMeta(
            id = "b2b1fcb9130641f1a1bc5f27a837d4f8",
            zhName = "决心报告",
            kind = "FIELD"
    )
    private String jueXinBaoGao = "";

    /**
     * 分数（方圆属性成员原名：分数）
     */
    @Schema(
            title = "分数",
            description = "分数",
            example = "peopleCount"
    )
    @GromaMeta(
            id = "a28ff08078384261bc62f83792f190d5",
            zhName = "分数",
            kind = "FIELD"
    )
    private String peopleCount = "";

    /**
     * 评语（方圆属性成员原名：评语）
     */
    @Schema(
            title = "评语",
            description = "评语",
            example = "pingYu"
    )
    @GromaMeta(
            id = "f5755912ea664fc98f39b7d91eb6d145",
            zhName = "评语",
            kind = "FIELD"
    )
    private String pingYu = "";

    /**
     * 当前阶段（方圆状态成员原名：当前阶段）
     */
    @Schema(
            title = "当前阶段",
            description = "当前阶段"
    )
    @GromaMeta(
            id = "8fc629fac0474cb18e3b854aa506bde1",
            zhName = "当前阶段",
            kind = "FIELD"
    )
    private ZuoYeStageEnum currentStage = ZuoYeStageEnum.MEI_JU_VALUE_1;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ZuoYeEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ZuoYe";
    }

    @Override
    public String getTypeZhName() {
        return "作业";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public ZuoYeTaskEntity getZuoYeTask() {
        return this.zuoYeTask;
    }

    /**
     * 写入作业任务并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setZuoYeTask(ZuoYeTaskEntity value, GromaWorldContext ctx) {
        if (this.zuoYeTask == value) {
            return;
        }
        ZuoYeTaskEntity before = this.zuoYeTask;
        this.zuoYeTask = value;
        markDirty(0);
        ctx.onMemberChanged(this, "fdb3adbad0fa4e12923372f0c1a775b0", before, value);
    }

    @Override
    public String getDecisionJudge() {
        return this.decisionJudge;
    }

    /**
     * 写入情况判断并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setDecisionJudge(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.decisionJudge, value)) {
            return;
        }
        String before = this.decisionJudge;
        this.decisionJudge = value;
        markDirty(1);
        ctx.onMemberChanged(this, "3666981aba87424093f0f3b9aee757ef", before, value);
    }

    /**
     * 直接写入情况判断（不发事件；仅用于初始化与对象创建期）
     */
    public void setDecisionJudge(String value) {
        this.decisionJudge = value;
    }

    @Override
    public PlanEntity getPlan() {
        return this.plan;
    }

    /**
     * 写入方案并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setPlan(PlanEntity value, GromaWorldContext ctx) {
        if (this.plan == value) {
            return;
        }
        PlanEntity before = this.plan;
        this.plan = value;
        markDirty(2);
        ctx.onMemberChanged(this, "54191289138f4ec2b05e0c51acf08b16", before, value);
    }

    @Override
    public String getJueXinBaoGao() {
        return this.jueXinBaoGao;
    }

    /**
     * 写入决心报告并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setJueXinBaoGao(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.jueXinBaoGao, value)) {
            return;
        }
        String before = this.jueXinBaoGao;
        this.jueXinBaoGao = value;
        markDirty(3);
        ctx.onMemberChanged(this, "b2b1fcb9130641f1a1bc5f27a837d4f8", before, value);
    }

    /**
     * 直接写入决心报告（不发事件；仅用于初始化与对象创建期）
     */
    public void setJueXinBaoGao(String value) {
        this.jueXinBaoGao = value;
    }

    @Override
    public String getPeopleCount() {
        return this.peopleCount;
    }

    /**
     * 写入分数并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setPeopleCount(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.peopleCount, value)) {
            return;
        }
        String before = this.peopleCount;
        this.peopleCount = value;
        markDirty(4);
        ctx.onMemberChanged(this, "a28ff08078384261bc62f83792f190d5", before, value);
    }

    /**
     * 直接写入分数（不发事件；仅用于初始化与对象创建期）
     */
    public void setPeopleCount(String value) {
        this.peopleCount = value;
    }

    @Override
    public String getPingYu() {
        return this.pingYu;
    }

    /**
     * 写入评语并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setPingYu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.pingYu, value)) {
            return;
        }
        String before = this.pingYu;
        this.pingYu = value;
        markDirty(5);
        ctx.onMemberChanged(this, "f5755912ea664fc98f39b7d91eb6d145", before, value);
    }

    /**
     * 直接写入评语（不发事件；仅用于初始化与对象创建期）
     */
    public void setPingYu(String value) {
        this.pingYu = value;
    }

    @Override
    public ZuoYeStageEnum getCurrentStage() {
        return this.currentStage;
    }

    /**
     * 写入当前阶段并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCurrentStage(ZuoYeStageEnum value, GromaWorldContext ctx) {
        if (this.currentStage == value) {
            return;
        }
        ZuoYeStageEnum before = this.currentStage;
        this.currentStage = value;
        markDirty(6);
        ctx.onMemberChanged(this, "8fc629fac0474cb18e3b854aa506bde1", before, value);
    }

    /**
     * 直接写入当前阶段（不发事件；仅用于初始化与对象创建期）
     */
    public void setCurrentStage(ZuoYeStageEnum value) {
        this.currentStage = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "fdb3adbad0fa4e12923372f0c1a775b0" -> {
                return this.zuoYeTask;
            }
            case "3666981aba87424093f0f3b9aee757ef" -> {
                return this.decisionJudge;
            }
            case "54191289138f4ec2b05e0c51acf08b16" -> {
                return this.plan;
            }
            case "b2b1fcb9130641f1a1bc5f27a837d4f8" -> {
                return this.jueXinBaoGao;
            }
            case "a28ff08078384261bc62f83792f190d5" -> {
                return this.peopleCount;
            }
            case "f5755912ea664fc98f39b7d91eb6d145" -> {
                return this.pingYu;
            }
            case "8fc629fac0474cb18e3b854aa506bde1" -> {
                return this.currentStage;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "fdb3adbad0fa4e12923372f0c1a775b0" -> {
                this.setZuoYeTask((ZuoYeTaskEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "3666981aba87424093f0f3b9aee757ef" -> {
                this.setDecisionJudge(GromaValues.toText(value), ctx);
            }
            case "54191289138f4ec2b05e0c51acf08b16" -> {
                this.setPlan((PlanEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "b2b1fcb9130641f1a1bc5f27a837d4f8" -> {
                this.setJueXinBaoGao(GromaValues.toText(value), ctx);
            }
            case "a28ff08078384261bc62f83792f190d5" -> {
                this.setPeopleCount(GromaValues.toText(value), ctx);
            }
            case "f5755912ea664fc98f39b7d91eb6d145" -> {
                this.setPingYu(GromaValues.toText(value), ctx);
            }
            case "8fc629fac0474cb18e3b854aa506bde1" -> {
                this.setCurrentStage(value == null ? null : GromaValues.toEnum(ZuoYeStageEnum.class, value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ZuoYeEntity copy(GromaWorldContext ctx) {
        ZuoYeEntity copy = new ZuoYeEntity(ctx.nextInstanceId("ZuoYe"));
        copy.openCreation();
        copy.setZuoYeTask(this.getZuoYeTask(), ctx);
        copy.setDecisionJudge(this.getDecisionJudge());
        copy.setPlan(this.getPlan(), ctx);
        copy.setJueXinBaoGao(this.getJueXinBaoGao());
        copy.setPeopleCount(this.getPeopleCount());
        copy.setPingYu(this.getPingYu());
        copy.setCurrentStage(this.getCurrentStage());
        ctx.register(copy);
        return copy;
    }
}
