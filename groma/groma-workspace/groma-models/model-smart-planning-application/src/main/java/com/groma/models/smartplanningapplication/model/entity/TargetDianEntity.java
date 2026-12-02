package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.TargetDianReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 目标点实体（方圆对象类型原名：目标点）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>名称（name，BASE）</li>
 * <li>阵营（zhenYing，BASE）</li>
 * <li>经度（longitude，BASE）</li>
 * <li>类型（type，BASE）</li>
 * <li>纬度（latitude，BASE）</li>
 * <li>高度（height，BASE）</li>
 * <li>速度（speed，BASE）</li>
 * </ul>
 */
@Schema(
        title = "目标点",
        description = "方圆对象类型：目标点"
)
@GromaMeta(
        id = "AlLxo3iAVVKLlmyj5Uu",
        zhName = "目标点",
        kind = "TYPE"
)
public class TargetDianEntity extends BaseSimEntity implements TargetDianReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("2PADqXsYajzYeQSMPet", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("Zyrwdb0mjFTs5mSjV9m", "阵营", "zhenYing", "BASE", "java.lang.String", ""), new GromaMemberMeta("euoaxIcc4gGL5Itbknr", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("NiaWXdS0Dv2mNbHgxgz", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("LtkY7mnMZU4jBmFJItc", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("GSSVcSbQQbAF3lICSm2", "高度", "height", "BASE", "java.lang.String", ""), new GromaMemberMeta("UfoKYwBdiABMmgxliel", "速度", "speed", "BASE", "java.lang.String", ""));

    /**
     * 名称（方圆属性成员原名：名称）
     */
    @Schema(
            title = "名称",
            description = "名称",
            example = "name"
    )
    @GromaMeta(
            id = "2PADqXsYajzYeQSMPet",
            zhName = "名称",
            kind = "FIELD"
    )
    private String name = "";

    /**
     * 阵营（方圆属性成员原名：阵营）
     */
    @Schema(
            title = "阵营",
            description = "阵营",
            example = "zhenYing"
    )
    @GromaMeta(
            id = "Zyrwdb0mjFTs5mSjV9m",
            zhName = "阵营",
            kind = "FIELD"
    )
    private String zhenYing = "";

    /**
     * 经度（方圆属性成员原名：经度）
     */
    @Schema(
            title = "经度",
            description = "经度",
            example = "longitude"
    )
    @GromaMeta(
            id = "euoaxIcc4gGL5Itbknr",
            zhName = "经度",
            kind = "FIELD"
    )
    private String longitude = "";

    /**
     * 类型（方圆属性成员原名：类型）
     */
    @Schema(
            title = "类型",
            description = "类型",
            example = "type"
    )
    @GromaMeta(
            id = "NiaWXdS0Dv2mNbHgxgz",
            zhName = "类型",
            kind = "FIELD"
    )
    private String type = "";

    /**
     * 纬度（方圆属性成员原名：纬度）
     */
    @Schema(
            title = "纬度",
            description = "纬度",
            example = "latitude"
    )
    @GromaMeta(
            id = "LtkY7mnMZU4jBmFJItc",
            zhName = "纬度",
            kind = "FIELD"
    )
    private String latitude = "";

    /**
     * 高度（方圆属性成员原名：高度）
     */
    @Schema(
            title = "高度",
            description = "高度",
            example = "height"
    )
    @GromaMeta(
            id = "GSSVcSbQQbAF3lICSm2",
            zhName = "高度",
            kind = "FIELD"
    )
    private String height = "";

    /**
     * 速度（方圆属性成员原名：速度）
     */
    @Schema(
            title = "速度",
            description = "速度",
            example = "speed"
    )
    @GromaMeta(
            id = "UfoKYwBdiABMmgxliel",
            zhName = "速度",
            kind = "FIELD"
    )
    private String speed = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public TargetDianEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "TargetDian";
    }

    @Override
    public String getTypeZhName() {
        return "目标点";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getName() {
        return this.name;
    }

    /**
     * 写入名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.name, value)) {
            return;
        }
        String before = this.name;
        this.name = value;
        markDirty(0);
        ctx.onMemberChanged(this, "2PADqXsYajzYeQSMPet", before, value);
    }

    /**
     * 直接写入名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setName(String value) {
        this.name = value;
    }

    @Override
    public String getZhenYing() {
        return this.zhenYing;
    }

    /**
     * 写入阵营并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhenYing(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhenYing, value)) {
            return;
        }
        String before = this.zhenYing;
        this.zhenYing = value;
        markDirty(1);
        ctx.onMemberChanged(this, "Zyrwdb0mjFTs5mSjV9m", before, value);
    }

    /**
     * 直接写入阵营（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhenYing(String value) {
        this.zhenYing = value;
    }

    @Override
    public String getLongitude() {
        return this.longitude;
    }

    /**
     * 写入经度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setLongitude(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.longitude, value)) {
            return;
        }
        String before = this.longitude;
        this.longitude = value;
        markDirty(2);
        ctx.onMemberChanged(this, "euoaxIcc4gGL5Itbknr", before, value);
    }

    /**
     * 直接写入经度（不发事件；仅用于初始化与对象创建期）
     */
    public void setLongitude(String value) {
        this.longitude = value;
    }

    @Override
    public String getType() {
        return this.type;
    }

    /**
     * 写入类型并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setType(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.type, value)) {
            return;
        }
        String before = this.type;
        this.type = value;
        markDirty(3);
        ctx.onMemberChanged(this, "NiaWXdS0Dv2mNbHgxgz", before, value);
    }

    /**
     * 直接写入类型（不发事件；仅用于初始化与对象创建期）
     */
    public void setType(String value) {
        this.type = value;
    }

    @Override
    public String getLatitude() {
        return this.latitude;
    }

    /**
     * 写入纬度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setLatitude(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.latitude, value)) {
            return;
        }
        String before = this.latitude;
        this.latitude = value;
        markDirty(4);
        ctx.onMemberChanged(this, "LtkY7mnMZU4jBmFJItc", before, value);
    }

    /**
     * 直接写入纬度（不发事件；仅用于初始化与对象创建期）
     */
    public void setLatitude(String value) {
        this.latitude = value;
    }

    @Override
    public String getHeight() {
        return this.height;
    }

    /**
     * 写入高度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setHeight(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.height, value)) {
            return;
        }
        String before = this.height;
        this.height = value;
        markDirty(5);
        ctx.onMemberChanged(this, "GSSVcSbQQbAF3lICSm2", before, value);
    }

    /**
     * 直接写入高度（不发事件；仅用于初始化与对象创建期）
     */
    public void setHeight(String value) {
        this.height = value;
    }

    @Override
    public String getSpeed() {
        return this.speed;
    }

    /**
     * 写入速度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSpeed(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.speed, value)) {
            return;
        }
        String before = this.speed;
        this.speed = value;
        markDirty(6);
        ctx.onMemberChanged(this, "UfoKYwBdiABMmgxliel", before, value);
    }

    /**
     * 直接写入速度（不发事件；仅用于初始化与对象创建期）
     */
    public void setSpeed(String value) {
        this.speed = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "2PADqXsYajzYeQSMPet" -> {
                return this.name;
            }
            case "Zyrwdb0mjFTs5mSjV9m" -> {
                return this.zhenYing;
            }
            case "euoaxIcc4gGL5Itbknr" -> {
                return this.longitude;
            }
            case "NiaWXdS0Dv2mNbHgxgz" -> {
                return this.type;
            }
            case "LtkY7mnMZU4jBmFJItc" -> {
                return this.latitude;
            }
            case "GSSVcSbQQbAF3lICSm2" -> {
                return this.height;
            }
            case "UfoKYwBdiABMmgxliel" -> {
                return this.speed;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "2PADqXsYajzYeQSMPet" -> {
                this.setName(GromaValues.toText(value), ctx);
            }
            case "Zyrwdb0mjFTs5mSjV9m" -> {
                this.setZhenYing(GromaValues.toText(value), ctx);
            }
            case "euoaxIcc4gGL5Itbknr" -> {
                this.setLongitude(GromaValues.toText(value), ctx);
            }
            case "NiaWXdS0Dv2mNbHgxgz" -> {
                this.setType(GromaValues.toText(value), ctx);
            }
            case "LtkY7mnMZU4jBmFJItc" -> {
                this.setLatitude(GromaValues.toText(value), ctx);
            }
            case "GSSVcSbQQbAF3lICSm2" -> {
                this.setHeight(GromaValues.toText(value), ctx);
            }
            case "UfoKYwBdiABMmgxliel" -> {
                this.setSpeed(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public TargetDianEntity copy(GromaWorldContext ctx) {
        TargetDianEntity copy = new TargetDianEntity(ctx.nextInstanceId("TargetDian"));
        copy.openCreation();
        copy.setName(this.getName());
        copy.setZhenYing(this.getZhenYing());
        copy.setLongitude(this.getLongitude());
        copy.setType(this.getType());
        copy.setLatitude(this.getLatitude());
        copy.setHeight(this.getHeight());
        copy.setSpeed(this.getSpeed());
        ctx.register(copy);
        return copy;
    }
}
