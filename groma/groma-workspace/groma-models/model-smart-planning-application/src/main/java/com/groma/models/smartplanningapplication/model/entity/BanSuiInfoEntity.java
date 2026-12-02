package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.BanSuiInfoReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 伴随信息实体（方圆对象类型原名：伴随信息）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>HTML页面（htmlYeMian，BASE）</li>
 * <li>X偏移量（xPianYiLiang，BASE）</li>
 * <li>Y偏移量（yPianYiLiang，BASE）</li>
 * <li>是否显示关闭按钮（xianShiGuanBiAnNiu，BASE）</li>
 * <li>是否自动关闭（ziDongGuanBi，BASE）</li>
 * <li>自动关闭时间（ziDongGuanBiTime，BASE）</li>
 * <li>是否失去焦点时关闭（shiQuJiaoDianShiGuanBi，BASE）</li>
 * <li>是否切换显示（qieHuanXianShi，BASE）</li>
 * </ul>
 */
@Schema(
        title = "伴随信息",
        description = "方圆对象类型：伴随信息"
)
@GromaMeta(
        id = "JicY7CLCDewuo4rpTlx",
        zhName = "伴随信息",
        kind = "TYPE"
)
public class BanSuiInfoEntity extends BaseSimEntity implements BanSuiInfoReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("Rff8uTJbTuLa6NNZSy7", "HTML页面", "htmlYeMian", "BASE", "java.lang.String", ""), new GromaMemberMeta("rrLm6SMrmMtnd42Ct7D", "X偏移量", "xPianYiLiang", "BASE", "double", ""), new GromaMemberMeta("9DJeZPtBjA1whuYy6AF", "Y偏移量", "yPianYiLiang", "BASE", "double", ""), new GromaMemberMeta("h3bA41cmlGhrp9ag0Pf", "是否显示关闭按钮", "xianShiGuanBiAnNiu", "BASE", "boolean", ""), new GromaMemberMeta("QJCYMXi7AHiOVwukndU", "是否自动关闭", "ziDongGuanBi", "BASE", "boolean", ""), new GromaMemberMeta("9nbA6lNKXgpAKKaLbCt", "自动关闭时间", "ziDongGuanBiTime", "BASE", "long", ""), new GromaMemberMeta("7ltiSLRFIkzxtW0uzTQ", "是否失去焦点时关闭", "shiQuJiaoDianShiGuanBi", "BASE", "boolean", ""), new GromaMemberMeta("84Eok0ks1VnnchWUVoR", "是否切换显示", "qieHuanXianShi", "BASE", "boolean", ""));

    /**
     * HTML页面（方圆属性成员原名：HTML页面）
     */
    @Schema(
            title = "HTML页面",
            description = "HTML页面",
            example = "htmlYeMian"
    )
    @GromaMeta(
            id = "Rff8uTJbTuLa6NNZSy7",
            zhName = "HTML页面",
            kind = "FIELD"
    )
    private String htmlYeMian = "";

    /**
     * X偏移量（方圆属性成员原名：X偏移量）
     */
    @Schema(
            title = "X偏移量",
            description = "X偏移量",
            example = "0.0"
    )
    @GromaMeta(
            id = "rrLm6SMrmMtnd42Ct7D",
            zhName = "X偏移量",
            kind = "FIELD"
    )
    private double xPianYiLiang = 0.0D;

    /**
     * Y偏移量（方圆属性成员原名：Y偏移量）
     */
    @Schema(
            title = "Y偏移量",
            description = "Y偏移量",
            example = "0.0"
    )
    @GromaMeta(
            id = "9DJeZPtBjA1whuYy6AF",
            zhName = "Y偏移量",
            kind = "FIELD"
    )
    private double yPianYiLiang = 0.0D;

    /**
     * 是否显示关闭按钮（方圆属性成员原名：是否显示关闭按钮） 默认值：true
     */
    @Schema(
            title = "是否显示关闭按钮",
            description = "是否显示关闭按钮；默认值：true",
            example = "false"
    )
    @GromaMeta(
            id = "h3bA41cmlGhrp9ag0Pf",
            zhName = "是否显示关闭按钮",
            kind = "FIELD"
    )
    private boolean xianShiGuanBiAnNiu = true;

    /**
     * 是否自动关闭（方圆属性成员原名：是否自动关闭） 默认值：true
     */
    @Schema(
            title = "是否自动关闭",
            description = "是否自动关闭；默认值：true",
            example = "false"
    )
    @GromaMeta(
            id = "QJCYMXi7AHiOVwukndU",
            zhName = "是否自动关闭",
            kind = "FIELD"
    )
    private boolean ziDongGuanBi = true;

    /**
     * 自动关闭时间（方圆属性成员原名：自动关闭时间） 默认值：0
     */
    @Schema(
            title = "自动关闭时间",
            description = "自动关闭时间；默认值：0",
            example = "0"
    )
    @GromaMeta(
            id = "9nbA6lNKXgpAKKaLbCt",
            zhName = "自动关闭时间",
            kind = "FIELD"
    )
    private long ziDongGuanBiTime = 0L;

    /**
     * 是否失去焦点时关闭（方圆属性成员原名：是否失去焦点时关闭） 默认值：false
     */
    @Schema(
            title = "是否失去焦点时关闭",
            description = "是否失去焦点时关闭；默认值：false",
            example = "false"
    )
    @GromaMeta(
            id = "7ltiSLRFIkzxtW0uzTQ",
            zhName = "是否失去焦点时关闭",
            kind = "FIELD"
    )
    private boolean shiQuJiaoDianShiGuanBi = false;

    /**
     * 是否切换显示（方圆属性成员原名：是否切换显示） 默认值：true
     */
    @Schema(
            title = "是否切换显示",
            description = "是否切换显示；默认值：true",
            example = "false"
    )
    @GromaMeta(
            id = "84Eok0ks1VnnchWUVoR",
            zhName = "是否切换显示",
            kind = "FIELD"
    )
    private boolean qieHuanXianShi = true;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public BanSuiInfoEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "BanSuiInfo";
    }

    @Override
    public String getTypeZhName() {
        return "伴随信息";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getHtmlYeMian() {
        return this.htmlYeMian;
    }

    /**
     * 写入HTML页面并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setHtmlYeMian(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.htmlYeMian, value)) {
            return;
        }
        String before = this.htmlYeMian;
        this.htmlYeMian = value;
        markDirty(0);
        ctx.onMemberChanged(this, "Rff8uTJbTuLa6NNZSy7", before, value);
    }

    /**
     * 直接写入HTML页面（不发事件；仅用于初始化与对象创建期）
     */
    public void setHtmlYeMian(String value) {
        this.htmlYeMian = value;
    }

    @Override
    public double getXPianYiLiang() {
        return this.xPianYiLiang;
    }

    /**
     * 写入X偏移量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXPianYiLiang(double value, GromaWorldContext ctx) {
        if (this.xPianYiLiang == value) {
            return;
        }
        double before = this.xPianYiLiang;
        this.xPianYiLiang = value;
        markDirty(1);
        ctx.onMemberChanged(this, "rrLm6SMrmMtnd42Ct7D", before, value);
    }

    /**
     * 直接写入X偏移量（不发事件；仅用于初始化与对象创建期）
     */
    public void setXPianYiLiang(double value) {
        this.xPianYiLiang = value;
    }

    @Override
    public double getYPianYiLiang() {
        return this.yPianYiLiang;
    }

    /**
     * 写入Y偏移量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setYPianYiLiang(double value, GromaWorldContext ctx) {
        if (this.yPianYiLiang == value) {
            return;
        }
        double before = this.yPianYiLiang;
        this.yPianYiLiang = value;
        markDirty(2);
        ctx.onMemberChanged(this, "9DJeZPtBjA1whuYy6AF", before, value);
    }

    /**
     * 直接写入Y偏移量（不发事件；仅用于初始化与对象创建期）
     */
    public void setYPianYiLiang(double value) {
        this.yPianYiLiang = value;
    }

    @Override
    public boolean isXianShiGuanBiAnNiu() {
        return this.xianShiGuanBiAnNiu;
    }

    /**
     * 写入是否显示关闭按钮并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXianShiGuanBiAnNiu(boolean value, GromaWorldContext ctx) {
        if (this.xianShiGuanBiAnNiu == value) {
            return;
        }
        boolean before = this.xianShiGuanBiAnNiu;
        this.xianShiGuanBiAnNiu = value;
        markDirty(3);
        ctx.onMemberChanged(this, "h3bA41cmlGhrp9ag0Pf", before, value);
    }

    /**
     * 直接写入是否显示关闭按钮（不发事件；仅用于初始化与对象创建期）
     */
    public void setXianShiGuanBiAnNiu(boolean value) {
        this.xianShiGuanBiAnNiu = value;
    }

    @Override
    public boolean isZiDongGuanBi() {
        return this.ziDongGuanBi;
    }

    /**
     * 写入是否自动关闭并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZiDongGuanBi(boolean value, GromaWorldContext ctx) {
        if (this.ziDongGuanBi == value) {
            return;
        }
        boolean before = this.ziDongGuanBi;
        this.ziDongGuanBi = value;
        markDirty(4);
        ctx.onMemberChanged(this, "QJCYMXi7AHiOVwukndU", before, value);
    }

    /**
     * 直接写入是否自动关闭（不发事件；仅用于初始化与对象创建期）
     */
    public void setZiDongGuanBi(boolean value) {
        this.ziDongGuanBi = value;
    }

    @Override
    public long getZiDongGuanBiTime() {
        return this.ziDongGuanBiTime;
    }

    /**
     * 写入自动关闭时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZiDongGuanBiTime(long value, GromaWorldContext ctx) {
        if (this.ziDongGuanBiTime == value) {
            return;
        }
        long before = this.ziDongGuanBiTime;
        this.ziDongGuanBiTime = value;
        markDirty(5);
        ctx.onMemberChanged(this, "9nbA6lNKXgpAKKaLbCt", before, value);
    }

    /**
     * 直接写入自动关闭时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setZiDongGuanBiTime(long value) {
        this.ziDongGuanBiTime = value;
    }

    @Override
    public boolean isShiQuJiaoDianShiGuanBi() {
        return this.shiQuJiaoDianShiGuanBi;
    }

    /**
     * 写入是否失去焦点时关闭并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShiQuJiaoDianShiGuanBi(boolean value, GromaWorldContext ctx) {
        if (this.shiQuJiaoDianShiGuanBi == value) {
            return;
        }
        boolean before = this.shiQuJiaoDianShiGuanBi;
        this.shiQuJiaoDianShiGuanBi = value;
        markDirty(6);
        ctx.onMemberChanged(this, "7ltiSLRFIkzxtW0uzTQ", before, value);
    }

    /**
     * 直接写入是否失去焦点时关闭（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiQuJiaoDianShiGuanBi(boolean value) {
        this.shiQuJiaoDianShiGuanBi = value;
    }

    @Override
    public boolean isQieHuanXianShi() {
        return this.qieHuanXianShi;
    }

    /**
     * 写入是否切换显示并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setQieHuanXianShi(boolean value, GromaWorldContext ctx) {
        if (this.qieHuanXianShi == value) {
            return;
        }
        boolean before = this.qieHuanXianShi;
        this.qieHuanXianShi = value;
        markDirty(7);
        ctx.onMemberChanged(this, "84Eok0ks1VnnchWUVoR", before, value);
    }

    /**
     * 直接写入是否切换显示（不发事件；仅用于初始化与对象创建期）
     */
    public void setQieHuanXianShi(boolean value) {
        this.qieHuanXianShi = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "Rff8uTJbTuLa6NNZSy7" -> {
                return this.htmlYeMian;
            }
            case "rrLm6SMrmMtnd42Ct7D" -> {
                return this.xPianYiLiang;
            }
            case "9DJeZPtBjA1whuYy6AF" -> {
                return this.yPianYiLiang;
            }
            case "h3bA41cmlGhrp9ag0Pf" -> {
                return this.xianShiGuanBiAnNiu;
            }
            case "QJCYMXi7AHiOVwukndU" -> {
                return this.ziDongGuanBi;
            }
            case "9nbA6lNKXgpAKKaLbCt" -> {
                return this.ziDongGuanBiTime;
            }
            case "7ltiSLRFIkzxtW0uzTQ" -> {
                return this.shiQuJiaoDianShiGuanBi;
            }
            case "84Eok0ks1VnnchWUVoR" -> {
                return this.qieHuanXianShi;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "Rff8uTJbTuLa6NNZSy7" -> {
                this.setHtmlYeMian(GromaValues.toText(value), ctx);
            }
            case "rrLm6SMrmMtnd42Ct7D" -> {
                this.setXPianYiLiang(GromaValues.toDouble(value), ctx);
            }
            case "9DJeZPtBjA1whuYy6AF" -> {
                this.setYPianYiLiang(GromaValues.toDouble(value), ctx);
            }
            case "h3bA41cmlGhrp9ag0Pf" -> {
                this.setXianShiGuanBiAnNiu(GromaValues.toBoolean(value), ctx);
            }
            case "QJCYMXi7AHiOVwukndU" -> {
                this.setZiDongGuanBi(GromaValues.toBoolean(value), ctx);
            }
            case "9nbA6lNKXgpAKKaLbCt" -> {
                this.setZiDongGuanBiTime(GromaValues.toLong(value), ctx);
            }
            case "7ltiSLRFIkzxtW0uzTQ" -> {
                this.setShiQuJiaoDianShiGuanBi(GromaValues.toBoolean(value), ctx);
            }
            case "84Eok0ks1VnnchWUVoR" -> {
                this.setQieHuanXianShi(GromaValues.toBoolean(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public BanSuiInfoEntity copy(GromaWorldContext ctx) {
        BanSuiInfoEntity copy = new BanSuiInfoEntity(ctx.nextInstanceId("BanSuiInfo"));
        copy.openCreation();
        copy.setHtmlYeMian(this.getHtmlYeMian());
        copy.setXPianYiLiang(this.getXPianYiLiang());
        copy.setYPianYiLiang(this.getYPianYiLiang());
        copy.setXianShiGuanBiAnNiu(this.isXianShiGuanBiAnNiu());
        copy.setZiDongGuanBi(this.isZiDongGuanBi());
        copy.setZiDongGuanBiTime(this.getZiDongGuanBiTime());
        copy.setShiQuJiaoDianShiGuanBi(this.isShiQuJiaoDianShiGuanBi());
        copy.setQieHuanXianShi(this.isQieHuanXianShi());
        ctx.register(copy);
        return copy;
    }
}
