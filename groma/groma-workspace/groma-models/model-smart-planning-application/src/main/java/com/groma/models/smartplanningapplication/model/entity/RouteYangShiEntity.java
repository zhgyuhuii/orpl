package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.RouteYangShiReadOnly;
import com.groma.models.smartplanningapplication.model.enums.XianTiaoTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 路线样式实体（方圆对象类型原名：路线样式）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>线条类型（xianTiaoType，ENUM）</li>
 * <li>颜色（yanSe，BASE）</li>
 * <li>间隔颜色（jianGeYanSe，BASE）</li>
 * <li>线条宽度（xianTiaoWidth，BASE）</li>
 * <li>透明度（touMingDu，BASE）</li>
 * <li>间隔长度（jianGeLength，BASE）</li>
 * <li>模式（moShi，BASE）</li>
 * </ul>
 */
@Schema(
        title = "路线样式",
        description = "方圆对象类型：路线样式"
)
@GromaMeta(
        id = "lAWMqNLhvAKEta1FT7a",
        zhName = "路线样式",
        kind = "TYPE"
)
public class RouteYangShiEntity extends BaseSimEntity implements RouteYangShiReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("OHRPcHsB2LqZuOWFUn9", "线条类型", "xianTiaoType", "ENUM", "com.groma.models.smartplanningapplication.model.enums.XianTiaoTypeEnum", ""), new GromaMemberMeta("avKPJNci1MsaeEUw9Hg", "颜色", "yanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("kovptnVohBl4NjUsgnD", "间隔颜色", "jianGeYanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("dc0h04kJ7P5cttjjwce", "线条宽度", "xianTiaoWidth", "BASE", "double", ""), new GromaMemberMeta("ESMtRvnUEgZ6ryBKVu5", "透明度", "touMingDu", "BASE", "double", ""), new GromaMemberMeta("sfhHqH9LLo2y5UnD6Yv", "间隔长度", "jianGeLength", "BASE", "double", ""), new GromaMemberMeta("qdQUJdVlBzidQYGgAmO", "模式", "moShi", "BASE", "double", ""));

    /**
     * 线条类型（方圆状态成员原名：线条类型） 默认值：实线 初始状态：实线
     */
    @Schema(
            title = "线条类型",
            description = "线条类型；默认值：实线；初始状态：实线",
            example = "实线"
    )
    @GromaMeta(
            id = "OHRPcHsB2LqZuOWFUn9",
            zhName = "线条类型",
            kind = "FIELD",
            initState = "实线"
    )
    private XianTiaoTypeEnum xianTiaoType = XianTiaoTypeEnum.SHI_XIAN;

    /**
     * 颜色（方圆属性成员原名：颜色） 默认值：#2D7FF9
     */
    @Schema(
            title = "颜色",
            description = "颜色；默认值：#2D7FF9",
            example = "yanSe"
    )
    @GromaMeta(
            id = "avKPJNci1MsaeEUw9Hg",
            zhName = "颜色",
            kind = "FIELD"
    )
    private String yanSe = "#2D7FF9";

    /**
     * 间隔颜色（方圆属性成员原名：间隔颜色）
     */
    @Schema(
            title = "间隔颜色",
            description = "间隔颜色",
            example = "jianGeYanSe"
    )
    @GromaMeta(
            id = "kovptnVohBl4NjUsgnD",
            zhName = "间隔颜色",
            kind = "FIELD"
    )
    private String jianGeYanSe = "";

    /**
     * 线条宽度（方圆属性成员原名：线条宽度） 默认值：3
     */
    @Schema(
            title = "线条宽度",
            description = "线条宽度；默认值：3",
            example = "0.0"
    )
    @GromaMeta(
            id = "dc0h04kJ7P5cttjjwce",
            zhName = "线条宽度",
            kind = "FIELD"
    )
    private double xianTiaoWidth = 3.0D;

    /**
     * 透明度（方圆属性成员原名：透明度） 默认值：1
     */
    @Schema(
            title = "透明度",
            description = "透明度；默认值：1",
            example = "0.0"
    )
    @GromaMeta(
            id = "ESMtRvnUEgZ6ryBKVu5",
            zhName = "透明度",
            kind = "FIELD"
    )
    private double touMingDu = 1.0D;

    /**
     * 间隔长度（方圆属性成员原名：间隔长度） 默认值：16
     */
    @Schema(
            title = "间隔长度",
            description = "间隔长度；默认值：16",
            example = "0.0"
    )
    @GromaMeta(
            id = "sfhHqH9LLo2y5UnD6Yv",
            zhName = "间隔长度",
            kind = "FIELD"
    )
    private double jianGeLength = 16.0D;

    /**
     * 模式（方圆属性成员原名：模式） 默认值：255
     */
    @Schema(
            title = "模式",
            description = "模式；默认值：255",
            example = "0.0"
    )
    @GromaMeta(
            id = "qdQUJdVlBzidQYGgAmO",
            zhName = "模式",
            kind = "FIELD"
    )
    private double moShi = 255.0D;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public RouteYangShiEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "RouteYangShi";
    }

    @Override
    public String getTypeZhName() {
        return "路线样式";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public XianTiaoTypeEnum getXianTiaoType() {
        return this.xianTiaoType;
    }

    /**
     * 写入线条类型并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXianTiaoType(XianTiaoTypeEnum value, GromaWorldContext ctx) {
        if (this.xianTiaoType == value) {
            return;
        }
        XianTiaoTypeEnum before = this.xianTiaoType;
        this.xianTiaoType = value;
        markDirty(0);
        ctx.onMemberChanged(this, "OHRPcHsB2LqZuOWFUn9", before, value);
    }

    /**
     * 直接写入线条类型（不发事件；仅用于初始化与对象创建期）
     */
    public void setXianTiaoType(XianTiaoTypeEnum value) {
        this.xianTiaoType = value;
    }

    @Override
    public String getYanSe() {
        return this.yanSe;
    }

    /**
     * 写入颜色并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setYanSe(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.yanSe, value)) {
            return;
        }
        String before = this.yanSe;
        this.yanSe = value;
        markDirty(1);
        ctx.onMemberChanged(this, "avKPJNci1MsaeEUw9Hg", before, value);
    }

    /**
     * 直接写入颜色（不发事件；仅用于初始化与对象创建期）
     */
    public void setYanSe(String value) {
        this.yanSe = value;
    }

    @Override
    public String getJianGeYanSe() {
        return this.jianGeYanSe;
    }

    /**
     * 写入间隔颜色并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setJianGeYanSe(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.jianGeYanSe, value)) {
            return;
        }
        String before = this.jianGeYanSe;
        this.jianGeYanSe = value;
        markDirty(2);
        ctx.onMemberChanged(this, "kovptnVohBl4NjUsgnD", before, value);
    }

    /**
     * 直接写入间隔颜色（不发事件；仅用于初始化与对象创建期）
     */
    public void setJianGeYanSe(String value) {
        this.jianGeYanSe = value;
    }

    @Override
    public double getXianTiaoWidth() {
        return this.xianTiaoWidth;
    }

    /**
     * 写入线条宽度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXianTiaoWidth(double value, GromaWorldContext ctx) {
        if (this.xianTiaoWidth == value) {
            return;
        }
        double before = this.xianTiaoWidth;
        this.xianTiaoWidth = value;
        markDirty(3);
        ctx.onMemberChanged(this, "dc0h04kJ7P5cttjjwce", before, value);
    }

    /**
     * 直接写入线条宽度（不发事件；仅用于初始化与对象创建期）
     */
    public void setXianTiaoWidth(double value) {
        this.xianTiaoWidth = value;
    }

    @Override
    public double getTouMingDu() {
        return this.touMingDu;
    }

    /**
     * 写入透明度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTouMingDu(double value, GromaWorldContext ctx) {
        if (this.touMingDu == value) {
            return;
        }
        double before = this.touMingDu;
        this.touMingDu = value;
        markDirty(4);
        ctx.onMemberChanged(this, "ESMtRvnUEgZ6ryBKVu5", before, value);
    }

    /**
     * 直接写入透明度（不发事件；仅用于初始化与对象创建期）
     */
    public void setTouMingDu(double value) {
        this.touMingDu = value;
    }

    @Override
    public double getJianGeLength() {
        return this.jianGeLength;
    }

    /**
     * 写入间隔长度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setJianGeLength(double value, GromaWorldContext ctx) {
        if (this.jianGeLength == value) {
            return;
        }
        double before = this.jianGeLength;
        this.jianGeLength = value;
        markDirty(5);
        ctx.onMemberChanged(this, "sfhHqH9LLo2y5UnD6Yv", before, value);
    }

    /**
     * 直接写入间隔长度（不发事件；仅用于初始化与对象创建期）
     */
    public void setJianGeLength(double value) {
        this.jianGeLength = value;
    }

    @Override
    public double getMoShi() {
        return this.moShi;
    }

    /**
     * 写入模式并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setMoShi(double value, GromaWorldContext ctx) {
        if (this.moShi == value) {
            return;
        }
        double before = this.moShi;
        this.moShi = value;
        markDirty(6);
        ctx.onMemberChanged(this, "qdQUJdVlBzidQYGgAmO", before, value);
    }

    /**
     * 直接写入模式（不发事件；仅用于初始化与对象创建期）
     */
    public void setMoShi(double value) {
        this.moShi = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "OHRPcHsB2LqZuOWFUn9" -> {
                return this.xianTiaoType;
            }
            case "avKPJNci1MsaeEUw9Hg" -> {
                return this.yanSe;
            }
            case "kovptnVohBl4NjUsgnD" -> {
                return this.jianGeYanSe;
            }
            case "dc0h04kJ7P5cttjjwce" -> {
                return this.xianTiaoWidth;
            }
            case "ESMtRvnUEgZ6ryBKVu5" -> {
                return this.touMingDu;
            }
            case "sfhHqH9LLo2y5UnD6Yv" -> {
                return this.jianGeLength;
            }
            case "qdQUJdVlBzidQYGgAmO" -> {
                return this.moShi;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "OHRPcHsB2LqZuOWFUn9" -> {
                this.setXianTiaoType(value == null ? null : GromaValues.toEnum(XianTiaoTypeEnum.class, value), ctx);
            }
            case "avKPJNci1MsaeEUw9Hg" -> {
                this.setYanSe(GromaValues.toText(value), ctx);
            }
            case "kovptnVohBl4NjUsgnD" -> {
                this.setJianGeYanSe(GromaValues.toText(value), ctx);
            }
            case "dc0h04kJ7P5cttjjwce" -> {
                this.setXianTiaoWidth(GromaValues.toDouble(value), ctx);
            }
            case "ESMtRvnUEgZ6ryBKVu5" -> {
                this.setTouMingDu(GromaValues.toDouble(value), ctx);
            }
            case "sfhHqH9LLo2y5UnD6Yv" -> {
                this.setJianGeLength(GromaValues.toDouble(value), ctx);
            }
            case "qdQUJdVlBzidQYGgAmO" -> {
                this.setMoShi(GromaValues.toDouble(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public RouteYangShiEntity copy(GromaWorldContext ctx) {
        RouteYangShiEntity copy = new RouteYangShiEntity(ctx.nextInstanceId("RouteYangShi"));
        copy.openCreation();
        copy.setXianTiaoType(this.getXianTiaoType());
        copy.setYanSe(this.getYanSe());
        copy.setJianGeYanSe(this.getJianGeYanSe());
        copy.setXianTiaoWidth(this.getXianTiaoWidth());
        copy.setTouMingDu(this.getTouMingDu());
        copy.setJianGeLength(this.getJianGeLength());
        copy.setMoShi(this.getMoShi());
        ctx.register(copy);
        return copy;
    }
}
