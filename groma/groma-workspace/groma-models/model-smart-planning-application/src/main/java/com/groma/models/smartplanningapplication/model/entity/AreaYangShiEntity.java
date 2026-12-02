package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.AreaYangShiReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 区域样式实体（方圆对象类型原名：区域样式）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>是否填充（tianChong，BASE）</li>
 * <li>填充颜色（tianChongYanSe，BASE）</li>
 * <li>填充透明度（tianChongTouMingDu，BASE）</li>
 * <li>材质类型（caiZhiType，BASE）</li>
 * <li>是否显示边框（xianShiBianKuang，BASE）</li>
 * <li>边框颜色（bianKuangYanSe，BASE）</li>
 * <li>边框宽度（bianKuangWidth，BASE）</li>
 * <li>边框透明度（bianKuangTouMingDu，BASE）</li>
 * </ul>
 */
@Schema(
        title = "区域样式",
        description = "方圆对象类型：区域样式"
)
@GromaMeta(
        id = "4WJEjNAt95ny43H5Awm",
        zhName = "区域样式",
        kind = "TYPE"
)
public class AreaYangShiEntity extends BaseSimEntity implements AreaYangShiReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("0lo8Sk0xWvsdPOkb1DG", "是否填充", "tianChong", "BASE", "boolean", ""), new GromaMemberMeta("Ioa6NTq67GuBwvcbQnh", "填充颜色", "tianChongYanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("HYZhhGdNnjsRZKGWakA", "填充透明度", "tianChongTouMingDu", "BASE", "double", ""), new GromaMemberMeta("7vh9NkOofPkvy5Vzfx1", "材质类型", "caiZhiType", "BASE", "java.lang.String", ""), new GromaMemberMeta("aRHAYgQ7QyHI4n5NVWJ", "是否显示边框", "xianShiBianKuang", "BASE", "boolean", ""), new GromaMemberMeta("mhWn5MnYGzTixznJJFC", "边框颜色", "bianKuangYanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("r8hz4iGTF8g5NAKoSMY", "边框宽度", "bianKuangWidth", "BASE", "double", ""), new GromaMemberMeta("LiyYaN9tdOTBYReawsp", "边框透明度", "bianKuangTouMingDu", "BASE", "double", ""));

    /**
     * 是否填充（方圆属性成员原名：是否填充） 默认值：true
     */
    @Schema(
            title = "是否填充",
            description = "是否填充；默认值：true",
            example = "false"
    )
    @GromaMeta(
            id = "0lo8Sk0xWvsdPOkb1DG",
            zhName = "是否填充",
            kind = "FIELD"
    )
    private boolean tianChong = true;

    /**
     * 填充颜色（方圆属性成员原名：填充颜色） 默认值：#2D7FF9
     */
    @Schema(
            title = "填充颜色",
            description = "填充颜色；默认值：#2D7FF9",
            example = "tianChongYanSe"
    )
    @GromaMeta(
            id = "Ioa6NTq67GuBwvcbQnh",
            zhName = "填充颜色",
            kind = "FIELD"
    )
    private String tianChongYanSe = "#2D7FF9";

    /**
     * 填充透明度（方圆属性成员原名：填充透明度） 默认值：0.25
     */
    @Schema(
            title = "填充透明度",
            description = "填充透明度；默认值：0.25",
            example = "0.0"
    )
    @GromaMeta(
            id = "HYZhhGdNnjsRZKGWakA",
            zhName = "填充透明度",
            kind = "FIELD"
    )
    private double tianChongTouMingDu = 0.25D;

    /**
     * 材质类型（方圆属性成员原名：材质类型）
     */
    @Schema(
            title = "材质类型",
            description = "材质类型",
            example = "caiZhiType"
    )
    @GromaMeta(
            id = "7vh9NkOofPkvy5Vzfx1",
            zhName = "材质类型",
            kind = "FIELD"
    )
    private String caiZhiType = "";

    /**
     * 是否显示边框（方圆属性成员原名：是否显示边框） 默认值：true
     */
    @Schema(
            title = "是否显示边框",
            description = "是否显示边框；默认值：true",
            example = "false"
    )
    @GromaMeta(
            id = "aRHAYgQ7QyHI4n5NVWJ",
            zhName = "是否显示边框",
            kind = "FIELD"
    )
    private boolean xianShiBianKuang = true;

    /**
     * 边框颜色（方圆属性成员原名：边框颜色） 默认值：#2D7FF9
     */
    @Schema(
            title = "边框颜色",
            description = "边框颜色；默认值：#2D7FF9",
            example = "bianKuangYanSe"
    )
    @GromaMeta(
            id = "mhWn5MnYGzTixznJJFC",
            zhName = "边框颜色",
            kind = "FIELD"
    )
    private String bianKuangYanSe = "#2D7FF9";

    /**
     * 边框宽度（方圆属性成员原名：边框宽度） 默认值：2
     */
    @Schema(
            title = "边框宽度",
            description = "边框宽度；默认值：2",
            example = "0.0"
    )
    @GromaMeta(
            id = "r8hz4iGTF8g5NAKoSMY",
            zhName = "边框宽度",
            kind = "FIELD"
    )
    private double bianKuangWidth = 2.0D;

    /**
     * 边框透明度（方圆属性成员原名：边框透明度） 默认值：1
     */
    @Schema(
            title = "边框透明度",
            description = "边框透明度；默认值：1",
            example = "0.0"
    )
    @GromaMeta(
            id = "LiyYaN9tdOTBYReawsp",
            zhName = "边框透明度",
            kind = "FIELD"
    )
    private double bianKuangTouMingDu = 1.0D;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public AreaYangShiEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "AreaYangShi";
    }

    @Override
    public String getTypeZhName() {
        return "区域样式";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public boolean isTianChong() {
        return this.tianChong;
    }

    /**
     * 写入是否填充并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTianChong(boolean value, GromaWorldContext ctx) {
        if (this.tianChong == value) {
            return;
        }
        boolean before = this.tianChong;
        this.tianChong = value;
        markDirty(0);
        ctx.onMemberChanged(this, "0lo8Sk0xWvsdPOkb1DG", before, value);
    }

    /**
     * 直接写入是否填充（不发事件；仅用于初始化与对象创建期）
     */
    public void setTianChong(boolean value) {
        this.tianChong = value;
    }

    @Override
    public String getTianChongYanSe() {
        return this.tianChongYanSe;
    }

    /**
     * 写入填充颜色并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTianChongYanSe(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.tianChongYanSe, value)) {
            return;
        }
        String before = this.tianChongYanSe;
        this.tianChongYanSe = value;
        markDirty(1);
        ctx.onMemberChanged(this, "Ioa6NTq67GuBwvcbQnh", before, value);
    }

    /**
     * 直接写入填充颜色（不发事件；仅用于初始化与对象创建期）
     */
    public void setTianChongYanSe(String value) {
        this.tianChongYanSe = value;
    }

    @Override
    public double getTianChongTouMingDu() {
        return this.tianChongTouMingDu;
    }

    /**
     * 写入填充透明度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTianChongTouMingDu(double value, GromaWorldContext ctx) {
        if (this.tianChongTouMingDu == value) {
            return;
        }
        double before = this.tianChongTouMingDu;
        this.tianChongTouMingDu = value;
        markDirty(2);
        ctx.onMemberChanged(this, "HYZhhGdNnjsRZKGWakA", before, value);
    }

    /**
     * 直接写入填充透明度（不发事件；仅用于初始化与对象创建期）
     */
    public void setTianChongTouMingDu(double value) {
        this.tianChongTouMingDu = value;
    }

    @Override
    public String getCaiZhiType() {
        return this.caiZhiType;
    }

    /**
     * 写入材质类型并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCaiZhiType(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.caiZhiType, value)) {
            return;
        }
        String before = this.caiZhiType;
        this.caiZhiType = value;
        markDirty(3);
        ctx.onMemberChanged(this, "7vh9NkOofPkvy5Vzfx1", before, value);
    }

    /**
     * 直接写入材质类型（不发事件；仅用于初始化与对象创建期）
     */
    public void setCaiZhiType(String value) {
        this.caiZhiType = value;
    }

    @Override
    public boolean isXianShiBianKuang() {
        return this.xianShiBianKuang;
    }

    /**
     * 写入是否显示边框并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXianShiBianKuang(boolean value, GromaWorldContext ctx) {
        if (this.xianShiBianKuang == value) {
            return;
        }
        boolean before = this.xianShiBianKuang;
        this.xianShiBianKuang = value;
        markDirty(4);
        ctx.onMemberChanged(this, "aRHAYgQ7QyHI4n5NVWJ", before, value);
    }

    /**
     * 直接写入是否显示边框（不发事件；仅用于初始化与对象创建期）
     */
    public void setXianShiBianKuang(boolean value) {
        this.xianShiBianKuang = value;
    }

    @Override
    public String getBianKuangYanSe() {
        return this.bianKuangYanSe;
    }

    /**
     * 写入边框颜色并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBianKuangYanSe(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.bianKuangYanSe, value)) {
            return;
        }
        String before = this.bianKuangYanSe;
        this.bianKuangYanSe = value;
        markDirty(5);
        ctx.onMemberChanged(this, "mhWn5MnYGzTixznJJFC", before, value);
    }

    /**
     * 直接写入边框颜色（不发事件；仅用于初始化与对象创建期）
     */
    public void setBianKuangYanSe(String value) {
        this.bianKuangYanSe = value;
    }

    @Override
    public double getBianKuangWidth() {
        return this.bianKuangWidth;
    }

    /**
     * 写入边框宽度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBianKuangWidth(double value, GromaWorldContext ctx) {
        if (this.bianKuangWidth == value) {
            return;
        }
        double before = this.bianKuangWidth;
        this.bianKuangWidth = value;
        markDirty(6);
        ctx.onMemberChanged(this, "r8hz4iGTF8g5NAKoSMY", before, value);
    }

    /**
     * 直接写入边框宽度（不发事件；仅用于初始化与对象创建期）
     */
    public void setBianKuangWidth(double value) {
        this.bianKuangWidth = value;
    }

    @Override
    public double getBianKuangTouMingDu() {
        return this.bianKuangTouMingDu;
    }

    /**
     * 写入边框透明度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBianKuangTouMingDu(double value, GromaWorldContext ctx) {
        if (this.bianKuangTouMingDu == value) {
            return;
        }
        double before = this.bianKuangTouMingDu;
        this.bianKuangTouMingDu = value;
        markDirty(7);
        ctx.onMemberChanged(this, "LiyYaN9tdOTBYReawsp", before, value);
    }

    /**
     * 直接写入边框透明度（不发事件；仅用于初始化与对象创建期）
     */
    public void setBianKuangTouMingDu(double value) {
        this.bianKuangTouMingDu = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "0lo8Sk0xWvsdPOkb1DG" -> {
                return this.tianChong;
            }
            case "Ioa6NTq67GuBwvcbQnh" -> {
                return this.tianChongYanSe;
            }
            case "HYZhhGdNnjsRZKGWakA" -> {
                return this.tianChongTouMingDu;
            }
            case "7vh9NkOofPkvy5Vzfx1" -> {
                return this.caiZhiType;
            }
            case "aRHAYgQ7QyHI4n5NVWJ" -> {
                return this.xianShiBianKuang;
            }
            case "mhWn5MnYGzTixznJJFC" -> {
                return this.bianKuangYanSe;
            }
            case "r8hz4iGTF8g5NAKoSMY" -> {
                return this.bianKuangWidth;
            }
            case "LiyYaN9tdOTBYReawsp" -> {
                return this.bianKuangTouMingDu;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "0lo8Sk0xWvsdPOkb1DG" -> {
                this.setTianChong(GromaValues.toBoolean(value), ctx);
            }
            case "Ioa6NTq67GuBwvcbQnh" -> {
                this.setTianChongYanSe(GromaValues.toText(value), ctx);
            }
            case "HYZhhGdNnjsRZKGWakA" -> {
                this.setTianChongTouMingDu(GromaValues.toDouble(value), ctx);
            }
            case "7vh9NkOofPkvy5Vzfx1" -> {
                this.setCaiZhiType(GromaValues.toText(value), ctx);
            }
            case "aRHAYgQ7QyHI4n5NVWJ" -> {
                this.setXianShiBianKuang(GromaValues.toBoolean(value), ctx);
            }
            case "mhWn5MnYGzTixznJJFC" -> {
                this.setBianKuangYanSe(GromaValues.toText(value), ctx);
            }
            case "r8hz4iGTF8g5NAKoSMY" -> {
                this.setBianKuangWidth(GromaValues.toDouble(value), ctx);
            }
            case "LiyYaN9tdOTBYReawsp" -> {
                this.setBianKuangTouMingDu(GromaValues.toDouble(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public AreaYangShiEntity copy(GromaWorldContext ctx) {
        AreaYangShiEntity copy = new AreaYangShiEntity(ctx.nextInstanceId("AreaYangShi"));
        copy.openCreation();
        copy.setTianChong(this.isTianChong());
        copy.setTianChongYanSe(this.getTianChongYanSe());
        copy.setTianChongTouMingDu(this.getTianChongTouMingDu());
        copy.setCaiZhiType(this.getCaiZhiType());
        copy.setXianShiBianKuang(this.isXianShiBianKuang());
        copy.setBianKuangYanSe(this.getBianKuangYanSe());
        copy.setBianKuangWidth(this.getBianKuangWidth());
        copy.setBianKuangTouMingDu(this.getBianKuangTouMingDu());
        ctx.register(copy);
        return copy;
    }
}
