package com.groma.models.infohubv1bc37b778.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.api.BaoGaoReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 报告实体（方圆对象类型原名：报告）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>报告ID（baoGaoId，BASE）</li>
 * <li>标题（biaoTi，BASE）</li>
 * <li>正文（zhengWen，BASE）</li>
 * <li>摘要（zhaiYao，BASE）</li>
 * <li>生成时间（generateTime，BASE）</li>
 * <li>所属时间（suoShuTime，BASE）</li>
 * <li>创建人（createRen，BASE）</li>
 * <li>所属专题（suoShuZhuanTi，BASE）</li>
 * <li>报告任务ID（baoGaoTaskId，BASE）</li>
 * <li>任务类型（taskType，BASE）</li>
 * </ul>
 */
@Schema(
        title = "报告",
        description = "方圆对象类型：报告"
)
@GromaMeta(
        id = "nOG5TJI5TJVvR208Qbp",
        zhName = "报告",
        kind = "TYPE"
)
public class BaoGaoEntity extends BaseSimEntity implements BaoGaoReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("fMQgmDc1BCGiBjajklu", "报告ID", "baoGaoId", "BASE", "java.lang.String", ""), new GromaMemberMeta("70m1d6xHdY0Jqonpy6Z", "标题", "biaoTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("KDePs1j6TysbcWjJZmp", "正文", "zhengWen", "BASE", "java.lang.String", ""), new GromaMemberMeta("jTiCx9J4X4Bi7VhbCFo", "摘要", "zhaiYao", "BASE", "java.lang.String", ""), new GromaMemberMeta("Jw1PTgTy40mB3cEmlXj", "生成时间", "generateTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("PcJ1OR9pG51EGswUZbZ", "所属时间", "suoShuTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("9Bl9Yw5wihetRnK7bN8", "创建人", "createRen", "BASE", "java.lang.String", ""), new GromaMemberMeta("P1ZDWJkVg7mgkztbPKs", "所属专题", "suoShuZhuanTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("7rEci29dIU0LAoL1KeR", "报告任务ID", "baoGaoTaskId", "BASE", "java.lang.String", ""), new GromaMemberMeta("06fS6XbBAoGpiXr7dO7", "任务类型", "taskType", "BASE", "java.lang.String", ""));

    /**
     * 报告ID（方圆属性成员原名：报告ID）
     */
    @Schema(
            title = "报告ID",
            description = "报告ID",
            example = "baoGaoId"
    )
    @GromaMeta(
            id = "fMQgmDc1BCGiBjajklu",
            zhName = "报告ID",
            kind = "FIELD"
    )
    private String baoGaoId = "";

    /**
     * 标题（方圆属性成员原名：标题）
     */
    @Schema(
            title = "标题",
            description = "标题",
            example = "biaoTi"
    )
    @GromaMeta(
            id = "70m1d6xHdY0Jqonpy6Z",
            zhName = "标题",
            kind = "FIELD"
    )
    private String biaoTi = "";

    /**
     * 正文（方圆属性成员原名：正文）
     */
    @Schema(
            title = "正文",
            description = "正文",
            example = "zhengWen"
    )
    @GromaMeta(
            id = "KDePs1j6TysbcWjJZmp",
            zhName = "正文",
            kind = "FIELD"
    )
    private String zhengWen = "";

    /**
     * 摘要（方圆属性成员原名：摘要）
     */
    @Schema(
            title = "摘要",
            description = "摘要",
            example = "zhaiYao"
    )
    @GromaMeta(
            id = "jTiCx9J4X4Bi7VhbCFo",
            zhName = "摘要",
            kind = "FIELD"
    )
    private String zhaiYao = "";

    /**
     * 生成时间（方圆属性成员原名：生成时间）
     */
    @Schema(
            title = "生成时间",
            description = "生成时间",
            example = "generateTime"
    )
    @GromaMeta(
            id = "Jw1PTgTy40mB3cEmlXj",
            zhName = "生成时间",
            kind = "FIELD"
    )
    private String generateTime = "";

    /**
     * 所属时间（方圆属性成员原名：所属时间）
     */
    @Schema(
            title = "所属时间",
            description = "所属时间",
            example = "suoShuTime"
    )
    @GromaMeta(
            id = "PcJ1OR9pG51EGswUZbZ",
            zhName = "所属时间",
            kind = "FIELD"
    )
    private String suoShuTime = "";

    /**
     * 创建人（方圆属性成员原名：创建人）
     */
    @Schema(
            title = "创建人",
            description = "创建人",
            example = "createRen"
    )
    @GromaMeta(
            id = "9Bl9Yw5wihetRnK7bN8",
            zhName = "创建人",
            kind = "FIELD"
    )
    private String createRen = "";

    /**
     * 所属专题（方圆属性成员原名：所属专题）
     */
    @Schema(
            title = "所属专题",
            description = "所属专题",
            example = "suoShuZhuanTi"
    )
    @GromaMeta(
            id = "P1ZDWJkVg7mgkztbPKs",
            zhName = "所属专题",
            kind = "FIELD"
    )
    private String suoShuZhuanTi = "";

    /**
     * 报告任务ID（方圆属性成员原名：报告任务ID）
     */
    @Schema(
            title = "报告任务ID",
            description = "报告任务ID",
            example = "baoGaoTaskId"
    )
    @GromaMeta(
            id = "7rEci29dIU0LAoL1KeR",
            zhName = "报告任务ID",
            kind = "FIELD"
    )
    private String baoGaoTaskId = "";

    /**
     * 任务类型（方圆属性成员原名：任务类型）
     */
    @Schema(
            title = "任务类型",
            description = "任务类型",
            example = "taskType"
    )
    @GromaMeta(
            id = "06fS6XbBAoGpiXr7dO7",
            zhName = "任务类型",
            kind = "FIELD"
    )
    private String taskType = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public BaoGaoEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "BaoGao";
    }

    @Override
    public String getTypeZhName() {
        return "报告";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getBaoGaoId() {
        return this.baoGaoId;
    }

    /**
     * 写入报告ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBaoGaoId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.baoGaoId, value)) {
            return;
        }
        String before = this.baoGaoId;
        this.baoGaoId = value;
        markDirty(0);
        ctx.onMemberChanged(this, "fMQgmDc1BCGiBjajklu", before, value);
    }

    /**
     * 直接写入报告ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setBaoGaoId(String value) {
        this.baoGaoId = value;
    }

    @Override
    public String getBiaoTi() {
        return this.biaoTi;
    }

    /**
     * 写入标题并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBiaoTi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.biaoTi, value)) {
            return;
        }
        String before = this.biaoTi;
        this.biaoTi = value;
        markDirty(1);
        ctx.onMemberChanged(this, "70m1d6xHdY0Jqonpy6Z", before, value);
    }

    /**
     * 直接写入标题（不发事件；仅用于初始化与对象创建期）
     */
    public void setBiaoTi(String value) {
        this.biaoTi = value;
    }

    @Override
    public String getZhengWen() {
        return this.zhengWen;
    }

    /**
     * 写入正文并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhengWen(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhengWen, value)) {
            return;
        }
        String before = this.zhengWen;
        this.zhengWen = value;
        markDirty(2);
        ctx.onMemberChanged(this, "KDePs1j6TysbcWjJZmp", before, value);
    }

    /**
     * 直接写入正文（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhengWen(String value) {
        this.zhengWen = value;
    }

    @Override
    public String getZhaiYao() {
        return this.zhaiYao;
    }

    /**
     * 写入摘要并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhaiYao(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhaiYao, value)) {
            return;
        }
        String before = this.zhaiYao;
        this.zhaiYao = value;
        markDirty(3);
        ctx.onMemberChanged(this, "jTiCx9J4X4Bi7VhbCFo", before, value);
    }

    /**
     * 直接写入摘要（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhaiYao(String value) {
        this.zhaiYao = value;
    }

    @Override
    public String getGenerateTime() {
        return this.generateTime;
    }

    /**
     * 写入生成时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGenerateTime(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.generateTime, value)) {
            return;
        }
        String before = this.generateTime;
        this.generateTime = value;
        markDirty(4);
        ctx.onMemberChanged(this, "Jw1PTgTy40mB3cEmlXj", before, value);
    }

    /**
     * 直接写入生成时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setGenerateTime(String value) {
        this.generateTime = value;
    }

    @Override
    public String getSuoShuTime() {
        return this.suoShuTime;
    }

    /**
     * 写入所属时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuoShuTime(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.suoShuTime, value)) {
            return;
        }
        String before = this.suoShuTime;
        this.suoShuTime = value;
        markDirty(5);
        ctx.onMemberChanged(this, "PcJ1OR9pG51EGswUZbZ", before, value);
    }

    /**
     * 直接写入所属时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuTime(String value) {
        this.suoShuTime = value;
    }

    @Override
    public String getCreateRen() {
        return this.createRen;
    }

    /**
     * 写入创建人并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCreateRen(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.createRen, value)) {
            return;
        }
        String before = this.createRen;
        this.createRen = value;
        markDirty(6);
        ctx.onMemberChanged(this, "9Bl9Yw5wihetRnK7bN8", before, value);
    }

    /**
     * 直接写入创建人（不发事件；仅用于初始化与对象创建期）
     */
    public void setCreateRen(String value) {
        this.createRen = value;
    }

    @Override
    public String getSuoShuZhuanTi() {
        return this.suoShuZhuanTi;
    }

    /**
     * 写入所属专题并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuoShuZhuanTi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.suoShuZhuanTi, value)) {
            return;
        }
        String before = this.suoShuZhuanTi;
        this.suoShuZhuanTi = value;
        markDirty(7);
        ctx.onMemberChanged(this, "P1ZDWJkVg7mgkztbPKs", before, value);
    }

    /**
     * 直接写入所属专题（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuZhuanTi(String value) {
        this.suoShuZhuanTi = value;
    }

    @Override
    public String getBaoGaoTaskId() {
        return this.baoGaoTaskId;
    }

    /**
     * 写入报告任务ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBaoGaoTaskId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.baoGaoTaskId, value)) {
            return;
        }
        String before = this.baoGaoTaskId;
        this.baoGaoTaskId = value;
        markDirty(8);
        ctx.onMemberChanged(this, "7rEci29dIU0LAoL1KeR", before, value);
    }

    /**
     * 直接写入报告任务ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setBaoGaoTaskId(String value) {
        this.baoGaoTaskId = value;
    }

    @Override
    public String getTaskType() {
        return this.taskType;
    }

    /**
     * 写入任务类型并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTaskType(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.taskType, value)) {
            return;
        }
        String before = this.taskType;
        this.taskType = value;
        markDirty(9);
        ctx.onMemberChanged(this, "06fS6XbBAoGpiXr7dO7", before, value);
    }

    /**
     * 直接写入任务类型（不发事件；仅用于初始化与对象创建期）
     */
    public void setTaskType(String value) {
        this.taskType = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "fMQgmDc1BCGiBjajklu" -> {
                return this.baoGaoId;
            }
            case "70m1d6xHdY0Jqonpy6Z" -> {
                return this.biaoTi;
            }
            case "KDePs1j6TysbcWjJZmp" -> {
                return this.zhengWen;
            }
            case "jTiCx9J4X4Bi7VhbCFo" -> {
                return this.zhaiYao;
            }
            case "Jw1PTgTy40mB3cEmlXj" -> {
                return this.generateTime;
            }
            case "PcJ1OR9pG51EGswUZbZ" -> {
                return this.suoShuTime;
            }
            case "9Bl9Yw5wihetRnK7bN8" -> {
                return this.createRen;
            }
            case "P1ZDWJkVg7mgkztbPKs" -> {
                return this.suoShuZhuanTi;
            }
            case "7rEci29dIU0LAoL1KeR" -> {
                return this.baoGaoTaskId;
            }
            case "06fS6XbBAoGpiXr7dO7" -> {
                return this.taskType;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "fMQgmDc1BCGiBjajklu" -> {
                this.setBaoGaoId(GromaValues.toText(value), ctx);
            }
            case "70m1d6xHdY0Jqonpy6Z" -> {
                this.setBiaoTi(GromaValues.toText(value), ctx);
            }
            case "KDePs1j6TysbcWjJZmp" -> {
                this.setZhengWen(GromaValues.toText(value), ctx);
            }
            case "jTiCx9J4X4Bi7VhbCFo" -> {
                this.setZhaiYao(GromaValues.toText(value), ctx);
            }
            case "Jw1PTgTy40mB3cEmlXj" -> {
                this.setGenerateTime(GromaValues.toText(value), ctx);
            }
            case "PcJ1OR9pG51EGswUZbZ" -> {
                this.setSuoShuTime(GromaValues.toText(value), ctx);
            }
            case "9Bl9Yw5wihetRnK7bN8" -> {
                this.setCreateRen(GromaValues.toText(value), ctx);
            }
            case "P1ZDWJkVg7mgkztbPKs" -> {
                this.setSuoShuZhuanTi(GromaValues.toText(value), ctx);
            }
            case "7rEci29dIU0LAoL1KeR" -> {
                this.setBaoGaoTaskId(GromaValues.toText(value), ctx);
            }
            case "06fS6XbBAoGpiXr7dO7" -> {
                this.setTaskType(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public BaoGaoEntity copy(GromaWorldContext ctx) {
        BaoGaoEntity copy = new BaoGaoEntity(ctx.nextInstanceId("BaoGao"));
        copy.openCreation();
        copy.setBaoGaoId(this.getBaoGaoId());
        copy.setBiaoTi(this.getBiaoTi());
        copy.setZhengWen(this.getZhengWen());
        copy.setZhaiYao(this.getZhaiYao());
        copy.setGenerateTime(this.getGenerateTime());
        copy.setSuoShuTime(this.getSuoShuTime());
        copy.setCreateRen(this.getCreateRen());
        copy.setSuoShuZhuanTi(this.getSuoShuZhuanTi());
        copy.setBaoGaoTaskId(this.getBaoGaoTaskId());
        copy.setTaskType(this.getTaskType());
        ctx.register(copy);
        return copy;
    }
}
