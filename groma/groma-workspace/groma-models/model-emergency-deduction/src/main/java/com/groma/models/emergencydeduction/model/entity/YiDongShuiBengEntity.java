package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.IYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.api.YiDongShuiBengReadOnly;
import com.groma.models.emergencydeduction.model.enums.ShuiBengDiaoYunStateEnum;
import com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 移动水泵实体（方圆对象类型原名：移动水泵）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>运行状态（runningState，ENUM）</li>
 * <li>调运状态（suspensionState，ENUM）</li>
 * <li>名称（name，BASE）</li>
 * <li>额定排水能力（determineDrain，BASE，单位 m³/min）</li>
 * </ul>
 */
@Schema(
        title = "移动水泵",
        description = "方圆对象类型：移动水泵"
)
@GromaMeta(
        id = "b2895f11e30541b7a0d47bdeaac90403",
        zhName = "移动水泵",
        kind = "TYPE"
)
public class YiDongShuiBengEntity extends BaseSimEntity implements YiDongShuiBengReadOnly, IYiDongShuiBengEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("69188717a51140009906e90b0ec1f3c2", "运行状态", "runningState", "ENUM", "com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum", ""), new GromaMemberMeta("6129083a92004860b4a55a5e8105e63d", "调运状态", "suspensionState", "ENUM", "com.groma.models.emergencydeduction.model.enums.ShuiBengDiaoYunStateEnum", ""), new GromaMemberMeta("4b3c6bff426c49a8927810b6a3c83d1d", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("03b74bbb66b74b689f7c234713d83164", "额定排水能力", "determineDrain", "BASE", "double", "m³/min"));

    /**
     * 运行状态（方圆状态成员原名：运行状态） 默认值：关闭 初始状态：关闭
     */
    @Schema(
            title = "运行状态",
            description = "运行状态；默认值：关闭；初始状态：关闭",
            example = "关闭"
    )
    @GromaMeta(
            id = "69188717a51140009906e90b0ec1f3c2",
            zhName = "运行状态",
            kind = "FIELD",
            initState = "关闭"
    )
    private ShuiBengRunningStateEnum runningState = ShuiBengRunningStateEnum.GUAN_BI;

    /**
     * 调运状态（方圆状态成员原名：调运状态） 默认值：待命 初始状态：待命
     */
    @Schema(
            title = "调运状态",
            description = "调运状态；默认值：待命；初始状态：待命",
            example = "待命"
    )
    @GromaMeta(
            id = "6129083a92004860b4a55a5e8105e63d",
            zhName = "调运状态",
            kind = "FIELD",
            initState = "待命"
    )
    private ShuiBengDiaoYunStateEnum suspensionState = ShuiBengDiaoYunStateEnum.DAI_MING;

    /**
     * 名称（方圆属性成员原名：名称）
     */
    @Schema(
            title = "名称",
            description = "名称",
            example = "name"
    )
    @GromaMeta(
            id = "4b3c6bff426c49a8927810b6a3c83d1d",
            zhName = "名称",
            kind = "FIELD"
    )
    private String name = "";

    /**
     * 额定排水能力（方圆属性成员原名：额定排水能力） 单位：m³/min
     */
    @Schema(
            title = "额定排水能力",
            description = "额定排水能力；单位：m³/min",
            example = "0.0"
    )
    @GromaMeta(
            id = "03b74bbb66b74b689f7c234713d83164",
            zhName = "额定排水能力",
            kind = "FIELD",
            unit = "m³/min"
    )
    private double determineDrain = 0.0D;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public YiDongShuiBengEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "YiDongShuiBeng";
    }

    @Override
    public String getTypeZhName() {
        return "移动水泵";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public ShuiBengRunningStateEnum getRunningState() {
        return this.runningState;
    }

    /**
     * 写入运行状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setRunningState(ShuiBengRunningStateEnum value, GromaWorldContext ctx) {
        if (this.runningState == value) {
            return;
        }
        ShuiBengRunningStateEnum before = this.runningState;
        this.runningState = value;
        markDirty(0);
        ctx.onMemberChanged(this, "69188717a51140009906e90b0ec1f3c2", before, value);
    }

    /**
     * 直接写入运行状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setRunningState(ShuiBengRunningStateEnum value) {
        this.runningState = value;
    }

    @Override
    public ShuiBengDiaoYunStateEnum getSuspensionState() {
        return this.suspensionState;
    }

    /**
     * 写入调运状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setSuspensionState(ShuiBengDiaoYunStateEnum value, GromaWorldContext ctx) {
        if (this.suspensionState == value) {
            return;
        }
        ShuiBengDiaoYunStateEnum before = this.suspensionState;
        this.suspensionState = value;
        markDirty(1);
        ctx.onMemberChanged(this, "6129083a92004860b4a55a5e8105e63d", before, value);
    }

    /**
     * 直接写入调运状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuspensionState(ShuiBengDiaoYunStateEnum value) {
        this.suspensionState = value;
    }

    @Override
    public String getName() {
        return this.name;
    }

    /**
     * 写入名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.name, value)) {
            return;
        }
        String before = this.name;
        this.name = value;
        markDirty(2);
        ctx.onMemberChanged(this, "4b3c6bff426c49a8927810b6a3c83d1d", before, value);
    }

    /**
     * 直接写入名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setName(String value) {
        this.name = value;
    }

    @Override
    public double getDetermineDrain() {
        return this.determineDrain;
    }

    /**
     * 写入额定排水能力并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setDetermineDrain(double value, GromaWorldContext ctx) {
        if (this.determineDrain == value) {
            return;
        }
        double before = this.determineDrain;
        this.determineDrain = value;
        markDirty(3);
        ctx.onMemberChanged(this, "03b74bbb66b74b689f7c234713d83164", before, value);
    }

    /**
     * 直接写入额定排水能力（不发事件；仅用于初始化与对象创建期）
     */
    public void setDetermineDrain(double value) {
        this.determineDrain = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "69188717a51140009906e90b0ec1f3c2" -> {
                return this.runningState;
            }
            case "6129083a92004860b4a55a5e8105e63d" -> {
                return this.suspensionState;
            }
            case "4b3c6bff426c49a8927810b6a3c83d1d" -> {
                return this.name;
            }
            case "03b74bbb66b74b689f7c234713d83164" -> {
                return this.determineDrain;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "69188717a51140009906e90b0ec1f3c2" -> {
                this.setRunningState(value == null ? null : GromaValues.toEnum(ShuiBengRunningStateEnum.class, value), ctx);
            }
            case "6129083a92004860b4a55a5e8105e63d" -> {
                this.setSuspensionState(value == null ? null : GromaValues.toEnum(ShuiBengDiaoYunStateEnum.class, value), ctx);
            }
            case "4b3c6bff426c49a8927810b6a3c83d1d" -> {
                this.setName(GromaValues.toText(value), ctx);
            }
            case "03b74bbb66b74b689f7c234713d83164" -> {
                this.setDetermineDrain(GromaValues.toDouble(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public YiDongShuiBengEntity copy(GromaWorldContext ctx) {
        YiDongShuiBengEntity copy = new YiDongShuiBengEntity(ctx.nextInstanceId("YiDongShuiBeng"));
        copy.openCreation();
        copy.setRunningState(this.getRunningState());
        copy.setSuspensionState(this.getSuspensionState());
        copy.setName(this.getName());
        copy.setDetermineDrain(this.getDetermineDrain());
        ctx.register(copy);
        return copy;
    }
}
