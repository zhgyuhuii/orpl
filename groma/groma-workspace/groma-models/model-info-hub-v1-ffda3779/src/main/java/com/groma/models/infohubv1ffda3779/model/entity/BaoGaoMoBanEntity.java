package com.groma.models.infohubv1ffda3779.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.api.BaoGaoMoBanReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 报告模板实体（方圆对象类型原名：报告模板）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>模板ID（moBanId，BASE）</li>
 * <li>结构名称（jieGouName，BASE）</li>
 * <li>章节顺序（zhangJieShunXu，BASE）</li>
 * <li>所属专题（suoShuZhuanTi，BASE）</li>
 * <li>是否可配置（shiFouKePeiZhi，BASE）</li>
 * </ul>
 */
@Schema(
        title = "报告模板",
        description = "方圆对象类型：报告模板"
)
@GromaMeta(
        id = "amUwQCMizyoK1Gn3D1K",
        zhName = "报告模板",
        kind = "TYPE"
)
public class BaoGaoMoBanEntity extends BaseSimEntity implements BaoGaoMoBanReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("Fn2sJ9VYJaPe7hl43WL", "模板ID", "moBanId", "BASE", "java.lang.String", ""), new GromaMemberMeta("YGmbubdlB9CiN1l6gDH", "结构名称", "jieGouName", "BASE", "java.lang.String", ""), new GromaMemberMeta("3zLY3wxHGD8vVdnTy7a", "章节顺序", "zhangJieShunXu", "BASE", "double", ""), new GromaMemberMeta("9ysKawWmbcKhs7RdEaH", "所属专题", "suoShuZhuanTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("7tQ0hB91MpOy0XOOPmf", "是否可配置", "shiFouKePeiZhi", "BASE", "java.lang.String", ""));

    /**
     * 模板ID（方圆属性成员原名：模板ID）
     */
    @Schema(
            title = "模板ID",
            description = "模板ID",
            example = "moBanId"
    )
    @GromaMeta(
            id = "Fn2sJ9VYJaPe7hl43WL",
            zhName = "模板ID",
            kind = "FIELD"
    )
    private String moBanId = "";

    /**
     * 结构名称（方圆属性成员原名：结构名称）
     */
    @Schema(
            title = "结构名称",
            description = "结构名称",
            example = "jieGouName"
    )
    @GromaMeta(
            id = "YGmbubdlB9CiN1l6gDH",
            zhName = "结构名称",
            kind = "FIELD"
    )
    private String jieGouName = "";

    /**
     * 章节顺序（方圆属性成员原名：章节顺序）
     */
    @Schema(
            title = "章节顺序",
            description = "章节顺序",
            example = "0.0"
    )
    @GromaMeta(
            id = "3zLY3wxHGD8vVdnTy7a",
            zhName = "章节顺序",
            kind = "FIELD"
    )
    private double zhangJieShunXu = 0.0D;

    /**
     * 所属专题（方圆属性成员原名：所属专题）
     */
    @Schema(
            title = "所属专题",
            description = "所属专题",
            example = "suoShuZhuanTi"
    )
    @GromaMeta(
            id = "9ysKawWmbcKhs7RdEaH",
            zhName = "所属专题",
            kind = "FIELD"
    )
    private String suoShuZhuanTi = "";

    /**
     * 是否可配置（方圆属性成员原名：是否可配置）
     */
    @Schema(
            title = "是否可配置",
            description = "是否可配置",
            example = "shiFouKePeiZhi"
    )
    @GromaMeta(
            id = "7tQ0hB91MpOy0XOOPmf",
            zhName = "是否可配置",
            kind = "FIELD"
    )
    private String shiFouKePeiZhi = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public BaoGaoMoBanEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "BaoGaoMoBan";
    }

    @Override
    public String getTypeZhName() {
        return "报告模板";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getMoBanId() {
        return this.moBanId;
    }

    /**
     * 写入模板ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setMoBanId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.moBanId, value)) {
            return;
        }
        String before = this.moBanId;
        this.moBanId = value;
        markDirty(0);
        ctx.onMemberChanged(this, "Fn2sJ9VYJaPe7hl43WL", before, value);
    }

    /**
     * 直接写入模板ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setMoBanId(String value) {
        this.moBanId = value;
    }

    @Override
    public String getJieGouName() {
        return this.jieGouName;
    }

    /**
     * 写入结构名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setJieGouName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.jieGouName, value)) {
            return;
        }
        String before = this.jieGouName;
        this.jieGouName = value;
        markDirty(1);
        ctx.onMemberChanged(this, "YGmbubdlB9CiN1l6gDH", before, value);
    }

    /**
     * 直接写入结构名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setJieGouName(String value) {
        this.jieGouName = value;
    }

    @Override
    public double getZhangJieShunXu() {
        return this.zhangJieShunXu;
    }

    /**
     * 写入章节顺序并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhangJieShunXu(double value, GromaWorldContext ctx) {
        if (this.zhangJieShunXu == value) {
            return;
        }
        double before = this.zhangJieShunXu;
        this.zhangJieShunXu = value;
        markDirty(2);
        ctx.onMemberChanged(this, "3zLY3wxHGD8vVdnTy7a", before, value);
    }

    /**
     * 直接写入章节顺序（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhangJieShunXu(double value) {
        this.zhangJieShunXu = value;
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
        markDirty(3);
        ctx.onMemberChanged(this, "9ysKawWmbcKhs7RdEaH", before, value);
    }

    /**
     * 直接写入所属专题（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuZhuanTi(String value) {
        this.suoShuZhuanTi = value;
    }

    @Override
    public String getShiFouKePeiZhi() {
        return this.shiFouKePeiZhi;
    }

    /**
     * 写入是否可配置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShiFouKePeiZhi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shiFouKePeiZhi, value)) {
            return;
        }
        String before = this.shiFouKePeiZhi;
        this.shiFouKePeiZhi = value;
        markDirty(4);
        ctx.onMemberChanged(this, "7tQ0hB91MpOy0XOOPmf", before, value);
    }

    /**
     * 直接写入是否可配置（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiFouKePeiZhi(String value) {
        this.shiFouKePeiZhi = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "Fn2sJ9VYJaPe7hl43WL" -> {
                return this.moBanId;
            }
            case "YGmbubdlB9CiN1l6gDH" -> {
                return this.jieGouName;
            }
            case "3zLY3wxHGD8vVdnTy7a" -> {
                return this.zhangJieShunXu;
            }
            case "9ysKawWmbcKhs7RdEaH" -> {
                return this.suoShuZhuanTi;
            }
            case "7tQ0hB91MpOy0XOOPmf" -> {
                return this.shiFouKePeiZhi;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "Fn2sJ9VYJaPe7hl43WL" -> {
                this.setMoBanId(GromaValues.toText(value), ctx);
            }
            case "YGmbubdlB9CiN1l6gDH" -> {
                this.setJieGouName(GromaValues.toText(value), ctx);
            }
            case "3zLY3wxHGD8vVdnTy7a" -> {
                this.setZhangJieShunXu(GromaValues.toDouble(value), ctx);
            }
            case "9ysKawWmbcKhs7RdEaH" -> {
                this.setSuoShuZhuanTi(GromaValues.toText(value), ctx);
            }
            case "7tQ0hB91MpOy0XOOPmf" -> {
                this.setShiFouKePeiZhi(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public BaoGaoMoBanEntity copy(GromaWorldContext ctx) {
        BaoGaoMoBanEntity copy = new BaoGaoMoBanEntity(ctx.nextInstanceId("BaoGaoMoBan"));
        copy.openCreation();
        copy.setMoBanId(this.getMoBanId());
        copy.setJieGouName(this.getJieGouName());
        copy.setZhangJieShunXu(this.getZhangJieShunXu());
        copy.setSuoShuZhuanTi(this.getSuoShuZhuanTi());
        copy.setShiFouKePeiZhi(this.getShiFouKePeiZhi());
        ctx.register(copy);
        return copy;
    }
}
