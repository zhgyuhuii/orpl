package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.IMetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.api.MetroSectionReadOnly;
import com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum;
import com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 地铁区间实体（方圆对象类型原名：地铁区间）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>长度（length，BASE，单位 m）</li>
 * <li>等效储水宽度（equivalentStorageWidth，BASE，单位 m）</li>
 * <li>危险水深（dangerDepth，BASE，单位 m）</li>
 * <li>迫停水深（forcedStopDepth，BASE，单位 m）</li>
 * <li>积水量（waterVolume，BASE，单位 m³）</li>
 * <li>代表性水深（representativeDepth，BASE，单位 m）</li>
 * <li>是否放行（releaseAllowed，BASE）</li>
 * <li>名称（name，BASE）</li>
 * <li>位置（position，REF）</li>
 * <li>代表底高程（representativeFloorElevation，BASE，单位 m）</li>
 * <li>积水状态（waterloggingState，ENUM）</li>
 * <li>区间水泵状态（sectionShuiBengState，ENUM）</li>
 * <li>排水额定能力（ratedDrainCapacity，BASE，单位 m³/min）</li>
 * </ul>
 * 事件接线（类型设计视图）：
 * <ul>
 * <li>当区间水泵状态 进入状态「开启」 发生【状态进入(sa)】 时，启动过程「区间排水」</li>
 * </ul>
 */
@Schema(
        title = "地铁区间",
        description = "方圆对象类型：地铁区间"
)
@GromaMeta(
        id = "ePti21Ff4NoXX0BEFnG",
        zhName = "地铁区间",
        kind = "TYPE"
)
public class MetroSectionEntity extends BaseSimEntity implements MetroSectionReadOnly, IMetroSectionEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("3STjshNmiNY3YWdlgDq", "长度", "length", "BASE", "double", "m"), new GromaMemberMeta("Rh6nc1j8tAcdUCnuKQX", "等效储水宽度", "equivalentStorageWidth", "BASE", "double", "m"), new GromaMemberMeta("LMD74Tg9qcp5ruhs4R1", "危险水深", "dangerDepth", "BASE", "double", "m"), new GromaMemberMeta("2xuPiiQeGMWtrC8SnKI", "迫停水深", "forcedStopDepth", "BASE", "double", "m"), new GromaMemberMeta("fRFDbWrlzgCtjnnHJTz", "积水量", "waterVolume", "BASE", "double", "m³"), new GromaMemberMeta("qY81o29keui0h4H9NUq", "代表性水深", "representativeDepth", "BASE", "double", "m"), new GromaMemberMeta("HP53Bw7kWGKvO0CbKWd", "是否放行", "releaseAllowed", "BASE", "boolean", ""), new GromaMemberMeta("Rtfmfcw4bGtzvJsX3V2", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("48bc67258fd1487f8e8dd59c6f8bbbee", "位置", "position", "REF", "com.groma.models.emergencydeduction.model.entity.GeoRouteEntity", ""), new GromaMemberMeta("7ccfb463b2094938bf1d0b242d5eccbe", "代表底高程", "representativeFloorElevation", "BASE", "double", "m"), new GromaMemberMeta("4e1b90a370ff4da29e932281d0e7a439", "积水状态", "waterloggingState", "ENUM", "com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum", ""), new GromaMemberMeta("e551c890312141bbb17001a0a2f059d9", "区间水泵状态", "sectionShuiBengState", "ENUM", "com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum", ""), new GromaMemberMeta("cb75f9b4c0c249b0b0549880851bb6df", "排水额定能力", "ratedDrainCapacity", "BASE", "double", "m³/min"));

    /**
     * 长度（方圆属性成员原名：长度） 单位：m
     */
    @Schema(
            title = "长度",
            description = "长度；单位：m",
            example = "0.0"
    )
    @GromaMeta(
            id = "3STjshNmiNY3YWdlgDq",
            zhName = "长度",
            kind = "FIELD",
            unit = "m"
    )
    private double length = 0.0D;

    /**
     * 等效储水宽度（方圆属性成员原名：等效储水宽度） 单位：m 默认值：3
     */
    @Schema(
            title = "等效储水宽度",
            description = "等效储水宽度；单位：m；默认值：3",
            example = "0.0"
    )
    @GromaMeta(
            id = "Rh6nc1j8tAcdUCnuKQX",
            zhName = "等效储水宽度",
            kind = "FIELD",
            unit = "m"
    )
    private double equivalentStorageWidth = 3.0D;

    /**
     * 危险水深（方圆属性成员原名：危险水深） 单位：m 默认值：0.1
     */
    @Schema(
            title = "危险水深",
            description = "危险水深；单位：m；默认值：0.1",
            example = "0.0"
    )
    @GromaMeta(
            id = "LMD74Tg9qcp5ruhs4R1",
            zhName = "危险水深",
            kind = "FIELD",
            unit = "m"
    )
    private double dangerDepth = 0.1D;

    /**
     * 迫停水深（方圆属性成员原名：迫停水深） 单位：m 默认值：0.15
     */
    @Schema(
            title = "迫停水深",
            description = "迫停水深；单位：m；默认值：0.15",
            example = "0.0"
    )
    @GromaMeta(
            id = "2xuPiiQeGMWtrC8SnKI",
            zhName = "迫停水深",
            kind = "FIELD",
            unit = "m"
    )
    private double forcedStopDepth = 0.15D;

    /**
     * 积水量（方圆属性成员原名：积水量） 单位：m³
     */
    @Schema(
            title = "积水量",
            description = "积水量；单位：m³",
            example = "0.0"
    )
    @GromaMeta(
            id = "fRFDbWrlzgCtjnnHJTz",
            zhName = "积水量",
            kind = "FIELD",
            unit = "m³"
    )
    private double waterVolume = 0.0D;

    /**
     * 代表性水深（方圆属性成员原名：代表性水深） 单位：m
     */
    @Schema(
            title = "代表性水深",
            description = "代表性水深；单位：m",
            example = "0.0"
    )
    @GromaMeta(
            id = "qY81o29keui0h4H9NUq",
            zhName = "代表性水深",
            kind = "FIELD",
            unit = "m"
    )
    private double representativeDepth = 0.0D;

    /**
     * 是否放行（方圆属性成员原名：是否放行） 默认值：true
     */
    @Schema(
            title = "是否放行",
            description = "是否放行；默认值：true",
            example = "false"
    )
    @GromaMeta(
            id = "HP53Bw7kWGKvO0CbKWd",
            zhName = "是否放行",
            kind = "FIELD"
    )
    private boolean releaseAllowed = true;

    /**
     * 名称（方圆属性成员原名：名称）
     */
    @Schema(
            title = "名称",
            description = "名称",
            example = "name"
    )
    @GromaMeta(
            id = "Rtfmfcw4bGtzvJsX3V2",
            zhName = "名称",
            kind = "FIELD"
    )
    private String name = "";

    /**
     * 位置（方圆对象成员原名：位置）
     */
    @Schema(
            title = "位置",
            description = "位置",
            example = "position_01"
    )
    @GromaMeta(
            id = "48bc67258fd1487f8e8dd59c6f8bbbee",
            zhName = "位置",
            kind = "FIELD"
    )
    private GeoRouteEntity position = null;

    /**
     * 代表底高程（方圆属性成员原名：代表底高程） 单位：m
     */
    @Schema(
            title = "代表底高程",
            description = "代表底高程；单位：m",
            example = "0.0"
    )
    @GromaMeta(
            id = "7ccfb463b2094938bf1d0b242d5eccbe",
            zhName = "代表底高程",
            kind = "FIELD",
            unit = "m"
    )
    private double representativeFloorElevation = 0.0D;

    /**
     * 积水状态（方圆状态成员原名：积水状态）
     */
    @Schema(
            title = "积水状态",
            description = "积水状态"
    )
    @GromaMeta(
            id = "4e1b90a370ff4da29e932281d0e7a439",
            zhName = "积水状态",
            kind = "FIELD"
    )
    private WaterloggingStateEnum waterloggingState = WaterloggingStateEnum.NO_WATERLOGGING;

    /**
     * 区间水泵状态（方圆状态成员原名：区间水泵状态） 默认值：关闭 初始状态：关闭
     * 事件触发关系：当区间水泵状态 进入状态「开启」 发生【状态进入(sa)】 时，启动过程「区间排水」
     */
    @Schema(
            title = "区间水泵状态",
            description = "区间水泵状态；默认值：关闭；初始状态：关闭",
            example = "关闭"
    )
    @GromaMeta(
            id = "e551c890312141bbb17001a0a2f059d9",
            zhName = "区间水泵状态",
            kind = "FIELD",
            initState = "关闭"
    )
    private ShuiBengRunningStateEnum sectionShuiBengState = ShuiBengRunningStateEnum.GUAN_BI;

    /**
     * 排水额定能力（方圆属性成员原名：排水额定能力） 单位：m³/min 默认值：20
     */
    @Schema(
            title = "排水额定能力",
            description = "排水额定能力；单位：m³/min；默认值：20",
            example = "0.0"
    )
    @GromaMeta(
            id = "cb75f9b4c0c249b0b0549880851bb6df",
            zhName = "排水额定能力",
            kind = "FIELD",
            unit = "m³/min"
    )
    private double ratedDrainCapacity = 20.0D;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public MetroSectionEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "MetroSection";
    }

    @Override
    public String getTypeZhName() {
        return "地铁区间";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public double getLength() {
        return this.length;
    }

    /**
     * 写入长度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setLength(double value, GromaWorldContext ctx) {
        if (this.length == value) {
            return;
        }
        double before = this.length;
        this.length = value;
        markDirty(0);
        ctx.onMemberChanged(this, "3STjshNmiNY3YWdlgDq", before, value);
    }

    /**
     * 直接写入长度（不发事件；仅用于初始化与对象创建期）
     */
    public void setLength(double value) {
        this.length = value;
    }

    @Override
    public double getEquivalentStorageWidth() {
        return this.equivalentStorageWidth;
    }

    /**
     * 写入等效储水宽度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setEquivalentStorageWidth(double value, GromaWorldContext ctx) {
        if (this.equivalentStorageWidth == value) {
            return;
        }
        double before = this.equivalentStorageWidth;
        this.equivalentStorageWidth = value;
        markDirty(1);
        ctx.onMemberChanged(this, "Rh6nc1j8tAcdUCnuKQX", before, value);
    }

    /**
     * 直接写入等效储水宽度（不发事件；仅用于初始化与对象创建期）
     */
    public void setEquivalentStorageWidth(double value) {
        this.equivalentStorageWidth = value;
    }

    @Override
    public double getDangerDepth() {
        return this.dangerDepth;
    }

    /**
     * 写入危险水深并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setDangerDepth(double value, GromaWorldContext ctx) {
        if (this.dangerDepth == value) {
            return;
        }
        double before = this.dangerDepth;
        this.dangerDepth = value;
        markDirty(2);
        ctx.onMemberChanged(this, "LMD74Tg9qcp5ruhs4R1", before, value);
    }

    /**
     * 直接写入危险水深（不发事件；仅用于初始化与对象创建期）
     */
    public void setDangerDepth(double value) {
        this.dangerDepth = value;
    }

    @Override
    public double getForcedStopDepth() {
        return this.forcedStopDepth;
    }

    /**
     * 写入迫停水深并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setForcedStopDepth(double value, GromaWorldContext ctx) {
        if (this.forcedStopDepth == value) {
            return;
        }
        double before = this.forcedStopDepth;
        this.forcedStopDepth = value;
        markDirty(3);
        ctx.onMemberChanged(this, "2xuPiiQeGMWtrC8SnKI", before, value);
    }

    /**
     * 直接写入迫停水深（不发事件；仅用于初始化与对象创建期）
     */
    public void setForcedStopDepth(double value) {
        this.forcedStopDepth = value;
    }

    @Override
    public double getWaterVolume() {
        return this.waterVolume;
    }

    /**
     * 写入积水量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setWaterVolume(double value, GromaWorldContext ctx) {
        if (this.waterVolume == value) {
            return;
        }
        double before = this.waterVolume;
        this.waterVolume = value;
        markDirty(4);
        ctx.onMemberChanged(this, "fRFDbWrlzgCtjnnHJTz", before, value);
    }

    /**
     * 直接写入积水量（不发事件；仅用于初始化与对象创建期）
     */
    public void setWaterVolume(double value) {
        this.waterVolume = value;
    }

    @Override
    public double getRepresentativeDepth() {
        return this.representativeDepth;
    }

    /**
     * 写入代表性水深并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setRepresentativeDepth(double value, GromaWorldContext ctx) {
        if (this.representativeDepth == value) {
            return;
        }
        double before = this.representativeDepth;
        this.representativeDepth = value;
        markDirty(5);
        ctx.onMemberChanged(this, "qY81o29keui0h4H9NUq", before, value);
    }

    /**
     * 直接写入代表性水深（不发事件；仅用于初始化与对象创建期）
     */
    public void setRepresentativeDepth(double value) {
        this.representativeDepth = value;
    }

    @Override
    public boolean isReleaseAllowed() {
        return this.releaseAllowed;
    }

    /**
     * 写入是否放行并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setReleaseAllowed(boolean value, GromaWorldContext ctx) {
        if (this.releaseAllowed == value) {
            return;
        }
        boolean before = this.releaseAllowed;
        this.releaseAllowed = value;
        markDirty(6);
        ctx.onMemberChanged(this, "HP53Bw7kWGKvO0CbKWd", before, value);
    }

    /**
     * 直接写入是否放行（不发事件；仅用于初始化与对象创建期）
     */
    public void setReleaseAllowed(boolean value) {
        this.releaseAllowed = value;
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
        markDirty(7);
        ctx.onMemberChanged(this, "Rtfmfcw4bGtzvJsX3V2", before, value);
    }

    /**
     * 直接写入名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setName(String value) {
        this.name = value;
    }

    @Override
    public GeoRouteEntity getPosition() {
        return this.position;
    }

    /**
     * 写入位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setPosition(GeoRouteEntity value, GromaWorldContext ctx) {
        if (this.position == value) {
            return;
        }
        GeoRouteEntity before = this.position;
        this.position = value;
        markDirty(8);
        ctx.onMemberChanged(this, "48bc67258fd1487f8e8dd59c6f8bbbee", before, value);
    }

    @Override
    public double getRepresentativeFloorElevation() {
        return this.representativeFloorElevation;
    }

    /**
     * 写入代表底高程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setRepresentativeFloorElevation(double value, GromaWorldContext ctx) {
        if (this.representativeFloorElevation == value) {
            return;
        }
        double before = this.representativeFloorElevation;
        this.representativeFloorElevation = value;
        markDirty(9);
        ctx.onMemberChanged(this, "7ccfb463b2094938bf1d0b242d5eccbe", before, value);
    }

    /**
     * 直接写入代表底高程（不发事件；仅用于初始化与对象创建期）
     */
    public void setRepresentativeFloorElevation(double value) {
        this.representativeFloorElevation = value;
    }

    @Override
    public WaterloggingStateEnum getWaterloggingState() {
        return this.waterloggingState;
    }

    /**
     * 写入积水状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setWaterloggingState(WaterloggingStateEnum value, GromaWorldContext ctx) {
        if (this.waterloggingState == value) {
            return;
        }
        WaterloggingStateEnum before = this.waterloggingState;
        this.waterloggingState = value;
        markDirty(10);
        ctx.onMemberChanged(this, "4e1b90a370ff4da29e932281d0e7a439", before, value);
    }

    /**
     * 直接写入积水状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setWaterloggingState(WaterloggingStateEnum value) {
        this.waterloggingState = value;
    }

    @Override
    public ShuiBengRunningStateEnum getSectionShuiBengState() {
        return this.sectionShuiBengState;
    }

    /**
     * 写入区间水泵状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setSectionShuiBengState(ShuiBengRunningStateEnum value, GromaWorldContext ctx) {
        if (this.sectionShuiBengState == value) {
            return;
        }
        ShuiBengRunningStateEnum before = this.sectionShuiBengState;
        this.sectionShuiBengState = value;
        markDirty(11);
        ctx.onMemberChanged(this, "e551c890312141bbb17001a0a2f059d9", before, value);
    }

    /**
     * 直接写入区间水泵状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setSectionShuiBengState(ShuiBengRunningStateEnum value) {
        this.sectionShuiBengState = value;
    }

    @Override
    public double getRatedDrainCapacity() {
        return this.ratedDrainCapacity;
    }

    /**
     * 写入排水额定能力并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setRatedDrainCapacity(double value, GromaWorldContext ctx) {
        if (this.ratedDrainCapacity == value) {
            return;
        }
        double before = this.ratedDrainCapacity;
        this.ratedDrainCapacity = value;
        markDirty(12);
        ctx.onMemberChanged(this, "cb75f9b4c0c249b0b0549880851bb6df", before, value);
    }

    /**
     * 直接写入排水额定能力（不发事件；仅用于初始化与对象创建期）
     */
    public void setRatedDrainCapacity(double value) {
        this.ratedDrainCapacity = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "3STjshNmiNY3YWdlgDq" -> {
                return this.length;
            }
            case "Rh6nc1j8tAcdUCnuKQX" -> {
                return this.equivalentStorageWidth;
            }
            case "LMD74Tg9qcp5ruhs4R1" -> {
                return this.dangerDepth;
            }
            case "2xuPiiQeGMWtrC8SnKI" -> {
                return this.forcedStopDepth;
            }
            case "fRFDbWrlzgCtjnnHJTz" -> {
                return this.waterVolume;
            }
            case "qY81o29keui0h4H9NUq" -> {
                return this.representativeDepth;
            }
            case "HP53Bw7kWGKvO0CbKWd" -> {
                return this.releaseAllowed;
            }
            case "Rtfmfcw4bGtzvJsX3V2" -> {
                return this.name;
            }
            case "48bc67258fd1487f8e8dd59c6f8bbbee" -> {
                return this.position;
            }
            case "7ccfb463b2094938bf1d0b242d5eccbe" -> {
                return this.representativeFloorElevation;
            }
            case "4e1b90a370ff4da29e932281d0e7a439" -> {
                return this.waterloggingState;
            }
            case "e551c890312141bbb17001a0a2f059d9" -> {
                return this.sectionShuiBengState;
            }
            case "cb75f9b4c0c249b0b0549880851bb6df" -> {
                return this.ratedDrainCapacity;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "3STjshNmiNY3YWdlgDq" -> {
                this.setLength(GromaValues.toDouble(value), ctx);
            }
            case "Rh6nc1j8tAcdUCnuKQX" -> {
                this.setEquivalentStorageWidth(GromaValues.toDouble(value), ctx);
            }
            case "LMD74Tg9qcp5ruhs4R1" -> {
                this.setDangerDepth(GromaValues.toDouble(value), ctx);
            }
            case "2xuPiiQeGMWtrC8SnKI" -> {
                this.setForcedStopDepth(GromaValues.toDouble(value), ctx);
            }
            case "fRFDbWrlzgCtjnnHJTz" -> {
                this.setWaterVolume(GromaValues.toDouble(value), ctx);
            }
            case "qY81o29keui0h4H9NUq" -> {
                this.setRepresentativeDepth(GromaValues.toDouble(value), ctx);
            }
            case "HP53Bw7kWGKvO0CbKWd" -> {
                this.setReleaseAllowed(GromaValues.toBoolean(value), ctx);
            }
            case "Rtfmfcw4bGtzvJsX3V2" -> {
                this.setName(GromaValues.toText(value), ctx);
            }
            case "48bc67258fd1487f8e8dd59c6f8bbbee" -> {
                this.setPosition((GeoRouteEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "7ccfb463b2094938bf1d0b242d5eccbe" -> {
                this.setRepresentativeFloorElevation(GromaValues.toDouble(value), ctx);
            }
            case "4e1b90a370ff4da29e932281d0e7a439" -> {
                this.setWaterloggingState(value == null ? null : GromaValues.toEnum(WaterloggingStateEnum.class, value), ctx);
            }
            case "e551c890312141bbb17001a0a2f059d9" -> {
                this.setSectionShuiBengState(value == null ? null : GromaValues.toEnum(ShuiBengRunningStateEnum.class, value), ctx);
            }
            case "cb75f9b4c0c249b0b0549880851bb6df" -> {
                this.setRatedDrainCapacity(GromaValues.toDouble(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public MetroSectionEntity copy(GromaWorldContext ctx) {
        MetroSectionEntity copy = new MetroSectionEntity(ctx.nextInstanceId("MetroSection"));
        copy.openCreation();
        copy.setLength(this.getLength());
        copy.setEquivalentStorageWidth(this.getEquivalentStorageWidth());
        copy.setDangerDepth(this.getDangerDepth());
        copy.setForcedStopDepth(this.getForcedStopDepth());
        copy.setWaterVolume(this.getWaterVolume());
        copy.setRepresentativeDepth(this.getRepresentativeDepth());
        copy.setReleaseAllowed(this.isReleaseAllowed());
        copy.setName(this.getName());
        copy.setPosition(this.getPosition(), ctx);
        copy.setRepresentativeFloorElevation(this.getRepresentativeFloorElevation());
        copy.setWaterloggingState(this.getWaterloggingState());
        copy.setSectionShuiBengState(this.getSectionShuiBengState());
        copy.setRatedDrainCapacity(this.getRatedDrainCapacity());
        ctx.register(copy);
        return copy;
    }
}
