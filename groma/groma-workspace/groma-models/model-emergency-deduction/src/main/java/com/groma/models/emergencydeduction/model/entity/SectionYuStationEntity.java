package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.ISectionYuStationEntity;
import com.groma.models.emergencydeduction.model.entity.api.SectionYuStationReadOnly;
import com.groma.models.emergencydeduction.model.enums.SectionXiangDuiStationDePositionEnum;
import com.groma.models.emergencydeduction.model.enums.StationXiangDuiSectionDePositionEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 区间与车站实体（方圆对象类型原名：区间与车站）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>区间（section，REF）</li>
 * <li>车站（station，REF）</li>
 * <li>区间相对车站的位置（sectionXiangDuiStationDePosition，ENUM）</li>
 * <li>车站相对区间的位置（stationXiangDuiSectionDePosition，ENUM）</li>
 * <li>本步过水量（stepFlowVolume，BASE，单位 m³）</li>
 * <li>连接处底高程（junctionFloorElevation，BASE，单位 m）</li>
 * <li>有效过水宽度（effectiveFlowWidth，BASE，单位 m）</li>
 * <li>当前过水流量（currentFlowRate，BASE，单位 m³/min）</li>
 * <li>水流系数（flowCoeff，BASE）</li>
 * </ul>
 */
@Schema(
        title = "区间与车站",
        description = "方圆对象类型：区间与车站"
)
@GromaMeta(
        id = "10eb08be94324d159d7f239ac80c6b19",
        zhName = "区间与车站",
        kind = "TYPE"
)
public class SectionYuStationEntity extends BaseSimEntity implements SectionYuStationReadOnly, ISectionYuStationEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("1b5f52ae9f0f4748a3e9ffd40877aadb", "区间", "section", "REF", "com.groma.models.emergencydeduction.model.entity.MetroSectionEntity", ""), new GromaMemberMeta("dae40bab92624439a240e0821372ce39", "车站", "station", "REF", "com.groma.models.emergencydeduction.model.entity.StationEntity", ""), new GromaMemberMeta("0cb3199f360244e09816583a6dd11eb5", "区间相对车站的位置", "sectionXiangDuiStationDePosition", "ENUM", "com.groma.models.emergencydeduction.model.enums.SectionXiangDuiStationDePositionEnum", ""), new GromaMemberMeta("398ccc09d7b74a9cb579d7ae65ec5050", "车站相对区间的位置", "stationXiangDuiSectionDePosition", "ENUM", "com.groma.models.emergencydeduction.model.enums.StationXiangDuiSectionDePositionEnum", ""), new GromaMemberMeta("b5946d5951234902ab29b8cfc1a7ca76", "本步过水量", "stepFlowVolume", "BASE", "double", "m³"), new GromaMemberMeta("65adccbffa974c4eba32efdc77552ecf", "连接处底高程", "junctionFloorElevation", "BASE", "double", "m"), new GromaMemberMeta("3782f7eaf88e4da78e2a48c199908a53", "有效过水宽度", "effectiveFlowWidth", "BASE", "double", "m"), new GromaMemberMeta("89de1212043e4e4992a6ed71e4bba66f", "当前过水流量", "currentFlowRate", "BASE", "double", "m³/min"), new GromaMemberMeta("1e7a3ce7c02b42e6a412cf46c4f75fe6", "水流系数", "flowCoeff", "BASE", "double", ""));

    /**
     * 区间（方圆对象成员原名：区间）
     */
    @Schema(
            title = "区间",
            description = "区间",
            example = "section_01"
    )
    @GromaMeta(
            id = "1b5f52ae9f0f4748a3e9ffd40877aadb",
            zhName = "区间",
            kind = "FIELD"
    )
    private MetroSectionEntity section = null;

    /**
     * 车站（方圆对象成员原名：车站）
     */
    @Schema(
            title = "车站",
            description = "车站",
            example = "station_01"
    )
    @GromaMeta(
            id = "dae40bab92624439a240e0821372ce39",
            zhName = "车站",
            kind = "FIELD"
    )
    private StationEntity station = null;

    /**
     * 区间相对车站的位置（方圆状态成员原名：区间相对车站的位置）
     */
    @Schema(
            title = "区间相对车站的位置",
            description = "区间相对车站的位置"
    )
    @GromaMeta(
            id = "0cb3199f360244e09816583a6dd11eb5",
            zhName = "区间相对车站的位置",
            kind = "FIELD"
    )
    private SectionXiangDuiStationDePositionEnum sectionXiangDuiStationDePosition = SectionXiangDuiStationDePositionEnum.MILEAGE_INCREASE_CE;

    /**
     * 车站相对区间的位置（方圆状态成员原名：车站相对区间的位置）
     */
    @Schema(
            title = "车站相对区间的位置",
            description = "车站相对区间的位置"
    )
    @GromaMeta(
            id = "398ccc09d7b74a9cb579d7ae65ec5050",
            zhName = "车站相对区间的位置",
            kind = "FIELD"
    )
    private StationXiangDuiSectionDePositionEnum stationXiangDuiSectionDePosition = StationXiangDuiSectionDePositionEnum.XIAO_MILEAGE_DUAN;

    /**
     * 本步过水量（方圆属性成员原名：本步过水量） 单位：m³
     */
    @Schema(
            title = "本步过水量",
            description = "本步过水量；单位：m³",
            example = "0.0"
    )
    @GromaMeta(
            id = "b5946d5951234902ab29b8cfc1a7ca76",
            zhName = "本步过水量",
            kind = "FIELD",
            unit = "m³"
    )
    private double stepFlowVolume = 0.0D;

    /**
     * 连接处底高程（方圆属性成员原名：连接处底高程） 单位：m
     */
    @Schema(
            title = "连接处底高程",
            description = "连接处底高程；单位：m",
            example = "0.0"
    )
    @GromaMeta(
            id = "65adccbffa974c4eba32efdc77552ecf",
            zhName = "连接处底高程",
            kind = "FIELD",
            unit = "m"
    )
    private double junctionFloorElevation = 0.0D;

    /**
     * 有效过水宽度（方圆属性成员原名：有效过水宽度） 单位：m
     */
    @Schema(
            title = "有效过水宽度",
            description = "有效过水宽度；单位：m",
            example = "0.0"
    )
    @GromaMeta(
            id = "3782f7eaf88e4da78e2a48c199908a53",
            zhName = "有效过水宽度",
            kind = "FIELD",
            unit = "m"
    )
    private double effectiveFlowWidth = 0.0D;

    /**
     * 当前过水流量（方圆属性成员原名：当前过水流量） 单位：m³/min
     */
    @Schema(
            title = "当前过水流量",
            description = "当前过水流量；单位：m³/min",
            example = "0.0"
    )
    @GromaMeta(
            id = "89de1212043e4e4992a6ed71e4bba66f",
            zhName = "当前过水流量",
            kind = "FIELD",
            unit = "m³/min"
    )
    private double currentFlowRate = 0.0D;

    /**
     * 水流系数（方圆属性成员原名：水流系数）
     */
    @Schema(
            title = "水流系数",
            description = "水流系数",
            example = "0.0"
    )
    @GromaMeta(
            id = "1e7a3ce7c02b42e6a412cf46c4f75fe6",
            zhName = "水流系数",
            kind = "FIELD"
    )
    private double flowCoeff = 0.0D;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public SectionYuStationEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "SectionYuStation";
    }

    @Override
    public String getTypeZhName() {
        return "区间与车站";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public MetroSectionEntity getSection() {
        return this.section;
    }

    /**
     * 写入区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setSection(MetroSectionEntity value, GromaWorldContext ctx) {
        if (this.section == value) {
            return;
        }
        MetroSectionEntity before = this.section;
        this.section = value;
        markDirty(0);
        ctx.onMemberChanged(this, "1b5f52ae9f0f4748a3e9ffd40877aadb", before, value);
    }

    @Override
    public StationEntity getStation() {
        return this.station;
    }

    /**
     * 写入车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setStation(StationEntity value, GromaWorldContext ctx) {
        if (this.station == value) {
            return;
        }
        StationEntity before = this.station;
        this.station = value;
        markDirty(1);
        ctx.onMemberChanged(this, "dae40bab92624439a240e0821372ce39", before, value);
    }

    @Override
    public SectionXiangDuiStationDePositionEnum getSectionXiangDuiStationDePosition() {
        return this.sectionXiangDuiStationDePosition;
    }

    /**
     * 写入区间相对车站的位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setSectionXiangDuiStationDePosition(SectionXiangDuiStationDePositionEnum value,
            GromaWorldContext ctx) {
        if (this.sectionXiangDuiStationDePosition == value) {
            return;
        }
        SectionXiangDuiStationDePositionEnum before = this.sectionXiangDuiStationDePosition;
        this.sectionXiangDuiStationDePosition = value;
        markDirty(2);
        ctx.onMemberChanged(this, "0cb3199f360244e09816583a6dd11eb5", before, value);
    }

    /**
     * 直接写入区间相对车站的位置（不发事件；仅用于初始化与对象创建期）
     */
    public void setSectionXiangDuiStationDePosition(SectionXiangDuiStationDePositionEnum value) {
        this.sectionXiangDuiStationDePosition = value;
    }

    @Override
    public StationXiangDuiSectionDePositionEnum getStationXiangDuiSectionDePosition() {
        return this.stationXiangDuiSectionDePosition;
    }

    /**
     * 写入车站相对区间的位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setStationXiangDuiSectionDePosition(StationXiangDuiSectionDePositionEnum value,
            GromaWorldContext ctx) {
        if (this.stationXiangDuiSectionDePosition == value) {
            return;
        }
        StationXiangDuiSectionDePositionEnum before = this.stationXiangDuiSectionDePosition;
        this.stationXiangDuiSectionDePosition = value;
        markDirty(3);
        ctx.onMemberChanged(this, "398ccc09d7b74a9cb579d7ae65ec5050", before, value);
    }

    /**
     * 直接写入车站相对区间的位置（不发事件；仅用于初始化与对象创建期）
     */
    public void setStationXiangDuiSectionDePosition(StationXiangDuiSectionDePositionEnum value) {
        this.stationXiangDuiSectionDePosition = value;
    }

    @Override
    public double getStepFlowVolume() {
        return this.stepFlowVolume;
    }

    /**
     * 写入本步过水量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setStepFlowVolume(double value, GromaWorldContext ctx) {
        if (this.stepFlowVolume == value) {
            return;
        }
        double before = this.stepFlowVolume;
        this.stepFlowVolume = value;
        markDirty(4);
        ctx.onMemberChanged(this, "b5946d5951234902ab29b8cfc1a7ca76", before, value);
    }

    /**
     * 直接写入本步过水量（不发事件；仅用于初始化与对象创建期）
     */
    public void setStepFlowVolume(double value) {
        this.stepFlowVolume = value;
    }

    @Override
    public double getJunctionFloorElevation() {
        return this.junctionFloorElevation;
    }

    /**
     * 写入连接处底高程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setJunctionFloorElevation(double value, GromaWorldContext ctx) {
        if (this.junctionFloorElevation == value) {
            return;
        }
        double before = this.junctionFloorElevation;
        this.junctionFloorElevation = value;
        markDirty(5);
        ctx.onMemberChanged(this, "65adccbffa974c4eba32efdc77552ecf", before, value);
    }

    /**
     * 直接写入连接处底高程（不发事件；仅用于初始化与对象创建期）
     */
    public void setJunctionFloorElevation(double value) {
        this.junctionFloorElevation = value;
    }

    @Override
    public double getEffectiveFlowWidth() {
        return this.effectiveFlowWidth;
    }

    /**
     * 写入有效过水宽度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setEffectiveFlowWidth(double value, GromaWorldContext ctx) {
        if (this.effectiveFlowWidth == value) {
            return;
        }
        double before = this.effectiveFlowWidth;
        this.effectiveFlowWidth = value;
        markDirty(6);
        ctx.onMemberChanged(this, "3782f7eaf88e4da78e2a48c199908a53", before, value);
    }

    /**
     * 直接写入有效过水宽度（不发事件；仅用于初始化与对象创建期）
     */
    public void setEffectiveFlowWidth(double value) {
        this.effectiveFlowWidth = value;
    }

    @Override
    public double getCurrentFlowRate() {
        return this.currentFlowRate;
    }

    /**
     * 写入当前过水流量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCurrentFlowRate(double value, GromaWorldContext ctx) {
        if (this.currentFlowRate == value) {
            return;
        }
        double before = this.currentFlowRate;
        this.currentFlowRate = value;
        markDirty(7);
        ctx.onMemberChanged(this, "89de1212043e4e4992a6ed71e4bba66f", before, value);
    }

    /**
     * 直接写入当前过水流量（不发事件；仅用于初始化与对象创建期）
     */
    public void setCurrentFlowRate(double value) {
        this.currentFlowRate = value;
    }

    @Override
    public double getFlowCoeff() {
        return this.flowCoeff;
    }

    /**
     * 写入水流系数并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setFlowCoeff(double value, GromaWorldContext ctx) {
        if (this.flowCoeff == value) {
            return;
        }
        double before = this.flowCoeff;
        this.flowCoeff = value;
        markDirty(8);
        ctx.onMemberChanged(this, "1e7a3ce7c02b42e6a412cf46c4f75fe6", before, value);
    }

    /**
     * 直接写入水流系数（不发事件；仅用于初始化与对象创建期）
     */
    public void setFlowCoeff(double value) {
        this.flowCoeff = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "1b5f52ae9f0f4748a3e9ffd40877aadb" -> {
                return this.section;
            }
            case "dae40bab92624439a240e0821372ce39" -> {
                return this.station;
            }
            case "0cb3199f360244e09816583a6dd11eb5" -> {
                return this.sectionXiangDuiStationDePosition;
            }
            case "398ccc09d7b74a9cb579d7ae65ec5050" -> {
                return this.stationXiangDuiSectionDePosition;
            }
            case "b5946d5951234902ab29b8cfc1a7ca76" -> {
                return this.stepFlowVolume;
            }
            case "65adccbffa974c4eba32efdc77552ecf" -> {
                return this.junctionFloorElevation;
            }
            case "3782f7eaf88e4da78e2a48c199908a53" -> {
                return this.effectiveFlowWidth;
            }
            case "89de1212043e4e4992a6ed71e4bba66f" -> {
                return this.currentFlowRate;
            }
            case "1e7a3ce7c02b42e6a412cf46c4f75fe6" -> {
                return this.flowCoeff;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "1b5f52ae9f0f4748a3e9ffd40877aadb" -> {
                this.setSection((MetroSectionEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "dae40bab92624439a240e0821372ce39" -> {
                this.setStation((StationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "0cb3199f360244e09816583a6dd11eb5" -> {
                this.setSectionXiangDuiStationDePosition(value == null ? null : GromaValues.toEnum(SectionXiangDuiStationDePositionEnum.class, value), ctx);
            }
            case "398ccc09d7b74a9cb579d7ae65ec5050" -> {
                this.setStationXiangDuiSectionDePosition(value == null ? null : GromaValues.toEnum(StationXiangDuiSectionDePositionEnum.class, value), ctx);
            }
            case "b5946d5951234902ab29b8cfc1a7ca76" -> {
                this.setStepFlowVolume(GromaValues.toDouble(value), ctx);
            }
            case "65adccbffa974c4eba32efdc77552ecf" -> {
                this.setJunctionFloorElevation(GromaValues.toDouble(value), ctx);
            }
            case "3782f7eaf88e4da78e2a48c199908a53" -> {
                this.setEffectiveFlowWidth(GromaValues.toDouble(value), ctx);
            }
            case "89de1212043e4e4992a6ed71e4bba66f" -> {
                this.setCurrentFlowRate(GromaValues.toDouble(value), ctx);
            }
            case "1e7a3ce7c02b42e6a412cf46c4f75fe6" -> {
                this.setFlowCoeff(GromaValues.toDouble(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public SectionYuStationEntity copy(GromaWorldContext ctx) {
        SectionYuStationEntity copy = new SectionYuStationEntity(ctx.nextInstanceId("SectionYuStation"));
        copy.openCreation();
        copy.setSection(this.getSection(), ctx);
        copy.setStation(this.getStation(), ctx);
        copy.setSectionXiangDuiStationDePosition(this.getSectionXiangDuiStationDePosition());
        copy.setStationXiangDuiSectionDePosition(this.getStationXiangDuiSectionDePosition());
        copy.setStepFlowVolume(this.getStepFlowVolume());
        copy.setJunctionFloorElevation(this.getJunctionFloorElevation());
        copy.setEffectiveFlowWidth(this.getEffectiveFlowWidth());
        copy.setCurrentFlowRate(this.getCurrentFlowRate());
        copy.setFlowCoeff(this.getFlowCoeff());
        ctx.register(copy);
        return copy;
    }
}
