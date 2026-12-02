package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.PointYangShiReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 点位样式实体（方圆对象类型原名：点位样式）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>图片地址（tuPianDiZhi，BASE）</li>
 * <li>外观名称（waiGuanName，BASE）</li>
 * <li>是否根据图片生成名称（genJuTuPianGenerateName，BASE）</li>
 * <li>颜色（yanSe，BASE）</li>
 * <li>缩放比例（suoFangBiLi，BASE）</li>
 * <li>方向角（directionJiao，BASE）</li>
 * <li>透明度（touMingDu，BASE）</li>
 * <li>是否随距离缩放（suiDistanceSuoFang，BASE）</li>
 * </ul>
 */
@Schema(
        title = "点位样式",
        description = "方圆对象类型：点位样式"
)
@GromaMeta(
        id = "pN4v5d1fDqNiVyQAU7D",
        zhName = "点位样式",
        kind = "TYPE"
)
public class PointYangShiEntity extends BaseSimEntity implements PointYangShiReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("X3B6gQl3sHZwsEYc1Yi", "图片地址", "tuPianDiZhi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6Gqr5kHAxMgGBCpyuQc", "外观名称", "waiGuanName", "BASE", "java.lang.String", ""), new GromaMemberMeta("4lgY4NLknqkwSZRCZZp", "是否根据图片生成名称", "genJuTuPianGenerateName", "BASE", "boolean", ""), new GromaMemberMeta("hIMYFtnQ5ordpI2uQfl", "颜色", "yanSe", "BASE", "java.lang.String", ""), new GromaMemberMeta("RXLoW8WJqstjHvgcmuc", "缩放比例", "suoFangBiLi", "BASE", "double", ""), new GromaMemberMeta("1xMatLwnbSiwLlr6Jvr", "方向角", "directionJiao", "BASE", "double", ""), new GromaMemberMeta("CILJumKXKnPfm6KObRx", "透明度", "touMingDu", "BASE", "double", ""), new GromaMemberMeta("thUgFRvWfflKpt1lUQ7", "是否随距离缩放", "suiDistanceSuoFang", "BASE", "boolean", ""));

    /**
     * 图片地址（方圆属性成员原名：图片地址）
     */
    @Schema(
            title = "图片地址",
            description = "图片地址",
            example = "tuPianDiZhi"
    )
    @GromaMeta(
            id = "X3B6gQl3sHZwsEYc1Yi",
            zhName = "图片地址",
            kind = "FIELD"
    )
    private String tuPianDiZhi = "";

    /**
     * 外观名称（方圆属性成员原名：外观名称）
     */
    @Schema(
            title = "外观名称",
            description = "外观名称",
            example = "waiGuanName"
    )
    @GromaMeta(
            id = "6Gqr5kHAxMgGBCpyuQc",
            zhName = "外观名称",
            kind = "FIELD"
    )
    private String waiGuanName = "";

    /**
     * 是否根据图片生成名称（方圆属性成员原名：是否根据图片生成名称） 默认值：true
     */
    @Schema(
            title = "是否根据图片生成名称",
            description = "是否根据图片生成名称；默认值：true",
            example = "false"
    )
    @GromaMeta(
            id = "4lgY4NLknqkwSZRCZZp",
            zhName = "是否根据图片生成名称",
            kind = "FIELD"
    )
    private boolean genJuTuPianGenerateName = true;

    /**
     * 颜色（方圆属性成员原名：颜色） 默认值：#2D7FF9
     */
    @Schema(
            title = "颜色",
            description = "颜色；默认值：#2D7FF9",
            example = "yanSe"
    )
    @GromaMeta(
            id = "hIMYFtnQ5ordpI2uQfl",
            zhName = "颜色",
            kind = "FIELD"
    )
    private String yanSe = "#2D7FF9";

    /**
     * 缩放比例（方圆属性成员原名：缩放比例） 默认值：1
     */
    @Schema(
            title = "缩放比例",
            description = "缩放比例；默认值：1",
            example = "0.0"
    )
    @GromaMeta(
            id = "RXLoW8WJqstjHvgcmuc",
            zhName = "缩放比例",
            kind = "FIELD"
    )
    private double suoFangBiLi = 1.0D;

    /**
     * 方向角（方圆属性成员原名：方向角） 默认值：0
     */
    @Schema(
            title = "方向角",
            description = "方向角；默认值：0",
            example = "0.0"
    )
    @GromaMeta(
            id = "1xMatLwnbSiwLlr6Jvr",
            zhName = "方向角",
            kind = "FIELD"
    )
    private double directionJiao = 0.0D;

    /**
     * 透明度（方圆属性成员原名：透明度） 默认值：1
     */
    @Schema(
            title = "透明度",
            description = "透明度；默认值：1",
            example = "0.0"
    )
    @GromaMeta(
            id = "CILJumKXKnPfm6KObRx",
            zhName = "透明度",
            kind = "FIELD"
    )
    private double touMingDu = 1.0D;

    /**
     * 是否随距离缩放（方圆属性成员原名：是否随距离缩放） 默认值：false
     */
    @Schema(
            title = "是否随距离缩放",
            description = "是否随距离缩放；默认值：false",
            example = "false"
    )
    @GromaMeta(
            id = "thUgFRvWfflKpt1lUQ7",
            zhName = "是否随距离缩放",
            kind = "FIELD"
    )
    private boolean suiDistanceSuoFang = false;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public PointYangShiEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "PointYangShi";
    }

    @Override
    public String getTypeZhName() {
        return "点位样式";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getTuPianDiZhi() {
        return this.tuPianDiZhi;
    }

    /**
     * 写入图片地址并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTuPianDiZhi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.tuPianDiZhi, value)) {
            return;
        }
        String before = this.tuPianDiZhi;
        this.tuPianDiZhi = value;
        markDirty(0);
        ctx.onMemberChanged(this, "X3B6gQl3sHZwsEYc1Yi", before, value);
    }

    /**
     * 直接写入图片地址（不发事件；仅用于初始化与对象创建期）
     */
    public void setTuPianDiZhi(String value) {
        this.tuPianDiZhi = value;
    }

    @Override
    public String getWaiGuanName() {
        return this.waiGuanName;
    }

    /**
     * 写入外观名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setWaiGuanName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.waiGuanName, value)) {
            return;
        }
        String before = this.waiGuanName;
        this.waiGuanName = value;
        markDirty(1);
        ctx.onMemberChanged(this, "6Gqr5kHAxMgGBCpyuQc", before, value);
    }

    /**
     * 直接写入外观名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setWaiGuanName(String value) {
        this.waiGuanName = value;
    }

    @Override
    public boolean isGenJuTuPianGenerateName() {
        return this.genJuTuPianGenerateName;
    }

    /**
     * 写入是否根据图片生成名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGenJuTuPianGenerateName(boolean value, GromaWorldContext ctx) {
        if (this.genJuTuPianGenerateName == value) {
            return;
        }
        boolean before = this.genJuTuPianGenerateName;
        this.genJuTuPianGenerateName = value;
        markDirty(2);
        ctx.onMemberChanged(this, "4lgY4NLknqkwSZRCZZp", before, value);
    }

    /**
     * 直接写入是否根据图片生成名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setGenJuTuPianGenerateName(boolean value) {
        this.genJuTuPianGenerateName = value;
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
        markDirty(3);
        ctx.onMemberChanged(this, "hIMYFtnQ5ordpI2uQfl", before, value);
    }

    /**
     * 直接写入颜色（不发事件；仅用于初始化与对象创建期）
     */
    public void setYanSe(String value) {
        this.yanSe = value;
    }

    @Override
    public double getSuoFangBiLi() {
        return this.suoFangBiLi;
    }

    /**
     * 写入缩放比例并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuoFangBiLi(double value, GromaWorldContext ctx) {
        if (this.suoFangBiLi == value) {
            return;
        }
        double before = this.suoFangBiLi;
        this.suoFangBiLi = value;
        markDirty(4);
        ctx.onMemberChanged(this, "RXLoW8WJqstjHvgcmuc", before, value);
    }

    /**
     * 直接写入缩放比例（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoFangBiLi(double value) {
        this.suoFangBiLi = value;
    }

    @Override
    public double getDirectionJiao() {
        return this.directionJiao;
    }

    /**
     * 写入方向角并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setDirectionJiao(double value, GromaWorldContext ctx) {
        if (this.directionJiao == value) {
            return;
        }
        double before = this.directionJiao;
        this.directionJiao = value;
        markDirty(5);
        ctx.onMemberChanged(this, "1xMatLwnbSiwLlr6Jvr", before, value);
    }

    /**
     * 直接写入方向角（不发事件；仅用于初始化与对象创建期）
     */
    public void setDirectionJiao(double value) {
        this.directionJiao = value;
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
        markDirty(6);
        ctx.onMemberChanged(this, "CILJumKXKnPfm6KObRx", before, value);
    }

    /**
     * 直接写入透明度（不发事件；仅用于初始化与对象创建期）
     */
    public void setTouMingDu(double value) {
        this.touMingDu = value;
    }

    @Override
    public boolean isSuiDistanceSuoFang() {
        return this.suiDistanceSuoFang;
    }

    /**
     * 写入是否随距离缩放并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuiDistanceSuoFang(boolean value, GromaWorldContext ctx) {
        if (this.suiDistanceSuoFang == value) {
            return;
        }
        boolean before = this.suiDistanceSuoFang;
        this.suiDistanceSuoFang = value;
        markDirty(7);
        ctx.onMemberChanged(this, "thUgFRvWfflKpt1lUQ7", before, value);
    }

    /**
     * 直接写入是否随距离缩放（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuiDistanceSuoFang(boolean value) {
        this.suiDistanceSuoFang = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "X3B6gQl3sHZwsEYc1Yi" -> {
                return this.tuPianDiZhi;
            }
            case "6Gqr5kHAxMgGBCpyuQc" -> {
                return this.waiGuanName;
            }
            case "4lgY4NLknqkwSZRCZZp" -> {
                return this.genJuTuPianGenerateName;
            }
            case "hIMYFtnQ5ordpI2uQfl" -> {
                return this.yanSe;
            }
            case "RXLoW8WJqstjHvgcmuc" -> {
                return this.suoFangBiLi;
            }
            case "1xMatLwnbSiwLlr6Jvr" -> {
                return this.directionJiao;
            }
            case "CILJumKXKnPfm6KObRx" -> {
                return this.touMingDu;
            }
            case "thUgFRvWfflKpt1lUQ7" -> {
                return this.suiDistanceSuoFang;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "X3B6gQl3sHZwsEYc1Yi" -> {
                this.setTuPianDiZhi(GromaValues.toText(value), ctx);
            }
            case "6Gqr5kHAxMgGBCpyuQc" -> {
                this.setWaiGuanName(GromaValues.toText(value), ctx);
            }
            case "4lgY4NLknqkwSZRCZZp" -> {
                this.setGenJuTuPianGenerateName(GromaValues.toBoolean(value), ctx);
            }
            case "hIMYFtnQ5ordpI2uQfl" -> {
                this.setYanSe(GromaValues.toText(value), ctx);
            }
            case "RXLoW8WJqstjHvgcmuc" -> {
                this.setSuoFangBiLi(GromaValues.toDouble(value), ctx);
            }
            case "1xMatLwnbSiwLlr6Jvr" -> {
                this.setDirectionJiao(GromaValues.toDouble(value), ctx);
            }
            case "CILJumKXKnPfm6KObRx" -> {
                this.setTouMingDu(GromaValues.toDouble(value), ctx);
            }
            case "thUgFRvWfflKpt1lUQ7" -> {
                this.setSuiDistanceSuoFang(GromaValues.toBoolean(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public PointYangShiEntity copy(GromaWorldContext ctx) {
        PointYangShiEntity copy = new PointYangShiEntity(ctx.nextInstanceId("PointYangShi"));
        copy.openCreation();
        copy.setTuPianDiZhi(this.getTuPianDiZhi());
        copy.setWaiGuanName(this.getWaiGuanName());
        copy.setGenJuTuPianGenerateName(this.isGenJuTuPianGenerateName());
        copy.setYanSe(this.getYanSe());
        copy.setSuoFangBiLi(this.getSuoFangBiLi());
        copy.setDirectionJiao(this.getDirectionJiao());
        copy.setTouMingDu(this.getTouMingDu());
        copy.setSuiDistanceSuoFang(this.isSuiDistanceSuoFang());
        ctx.register(copy);
        return copy;
    }
}
