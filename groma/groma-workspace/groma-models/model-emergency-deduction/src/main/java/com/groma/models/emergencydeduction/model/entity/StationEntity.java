package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.IStationEntity;
import com.groma.models.emergencydeduction.model.entity.api.StationReadOnly;
import com.groma.models.emergencydeduction.model.enums.FloodWallStateEnum;
import com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum;
import com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 车站实体（方圆对象类型原名：车站）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>站内积水量（stationWaterVolume，BASE，单位 m³）</li>
 * <li>失效超高阈值（failureThreshold，BASE，单位 m）</li>
 * <li>失效持续时间（failureDuration，BASE，单位 s）</li>
 * <li>挡水墙顶高程（floodWallTopElevation，BASE，单位 m）</li>
 * <li>名称（name，BASE）</li>
 * <li>排水额定能力（ratedDrainCapacity，BASE，单位 m³/min）</li>
 * <li>站内底高程（stationFloorElevation，BASE，单位 m）</li>
 * <li>等效蓄水面积（equivalentStorageArea，BASE，单位 m²）</li>
 * <li>站内水深（stationWaterDepth，BASE，单位 m）</li>
 * <li>疏散能力（evacuationCapacity，BASE，单位 人/min）</li>
 * <li>位置（position，REF）</li>
 * <li>积水状态（waterloggingState，ENUM）</li>
 * <li>挡水墙状态（floodWallState，ENUM）</li>
 * <li>完好时过水宽度（intactFlowWidth，BASE，单位 m）</li>
 * <li>失效后过水宽度（failedFlowWidth，BASE，单位 m）</li>
 * <li>入口底高程（inletFloorElevation，BASE，单位 m）</li>
 * <li>入口流量系数（inletFlowCoeff，BASE）</li>
 * <li>超限累计时间（overlimitDuration，BASE，单位 s）</li>
 * <li>车站水泵状态（stationShuiBengState，ENUM）</li>
 * </ul>
 * 事件接线（类型设计视图）：
 * <ul>
 * <li>当积水状态 发生【值变化(v)】 时，启动过程「车站事件墙播报」</li>
 * <li>当车站水泵状态 进入状态「开启」 发生【状态进入(sa)】 时，启动过程「车站排水」</li>
 * </ul>
 */
@Schema(
        title = "车站",
        description = "方圆对象类型：车站"
)
@GromaMeta(
        id = "evCR8qXNrJwtoje0FEf",
        zhName = "车站",
        kind = "TYPE"
)
public class StationEntity extends BaseSimEntity implements StationReadOnly, IStationEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("WmzMJSlPwaBlrlbTNmM", "站内积水量", "stationWaterVolume", "BASE", "double", "m³"), new GromaMemberMeta("5TfQuwdzAb3nzE0DeNj", "失效超高阈值", "failureThreshold", "BASE", "double", "m"), new GromaMemberMeta("7PKTRKRD3bFGouXQXE9", "失效持续时间", "failureDuration", "BASE", "double", "s"), new GromaMemberMeta("QnXPE31gAe7SNzdaqIA", "挡水墙顶高程", "floodWallTopElevation", "BASE", "double", "m"), new GromaMemberMeta("SN0b88PZFvmoZVdkUM8", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("47410dc74df1416ca41810ac1c5603b7", "排水额定能力", "ratedDrainCapacity", "BASE", "double", "m³/min"), new GromaMemberMeta("9b12ea8893b34299aed641602009fe2a", "站内底高程", "stationFloorElevation", "BASE", "double", "m"), new GromaMemberMeta("4d44800600034752b3396be841a3b499", "等效蓄水面积", "equivalentStorageArea", "BASE", "double", "m²"), new GromaMemberMeta("25ea95f2ff4844bf84b2a528f465f8d2", "站内水深", "stationWaterDepth", "BASE", "double", "m"), new GromaMemberMeta("a763f383167e4cfba4c8a6a31a51d93d", "疏散能力", "evacuationCapacity", "BASE", "double", "人/min"), new GromaMemberMeta("a1a79a748db848fc8e4bf96d2a85b696", "位置", "position", "REF", "com.groma.models.emergencydeduction.model.entity.GeoPointEntity", ""), new GromaMemberMeta("1ffcf85d6d27497a8f6c3d930cf17902", "积水状态", "waterloggingState", "ENUM", "com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum", ""), new GromaMemberMeta("e68ee8c394e2492f9ce67cdeb36800a1", "挡水墙状态", "floodWallState", "ENUM", "com.groma.models.emergencydeduction.model.enums.FloodWallStateEnum", ""), new GromaMemberMeta("d7f1b2362ddd431ca79b35ae0ca2975f", "完好时过水宽度", "intactFlowWidth", "BASE", "double", "m"), new GromaMemberMeta("b291a8c48af34222b917aefdb2bd6186", "失效后过水宽度", "failedFlowWidth", "BASE", "double", "m"), new GromaMemberMeta("6c5e657f59954542a2f88921a5dbc4ec", "入口底高程", "inletFloorElevation", "BASE", "double", "m"), new GromaMemberMeta("4552cc9855324150b1f4d31c241c2826", "入口流量系数", "inletFlowCoeff", "BASE", "double", ""), new GromaMemberMeta("dfb99e65d13246369e5bca687df0e7de", "超限累计时间", "overlimitDuration", "BASE", "double", "s"), new GromaMemberMeta("526466e85a624dd1b73ed27ea3faadf4", "车站水泵状态", "stationShuiBengState", "ENUM", "com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum", ""));

    /**
     * 站内积水量（方圆属性成员原名：站内积水量） 单位：m³
     */
    @Schema(
            title = "站内积水量",
            description = "站内积水量；单位：m³",
            example = "0.0"
    )
    @GromaMeta(
            id = "WmzMJSlPwaBlrlbTNmM",
            zhName = "站内积水量",
            kind = "FIELD",
            unit = "m³"
    )
    private double stationWaterVolume = 0.0D;

    /**
     * 失效超高阈值（方圆属性成员原名：失效超高阈值） 单位：m 默认值：0.02
     */
    @Schema(
            title = "失效超高阈值",
            description = "失效超高阈值；单位：m；默认值：0.02",
            example = "0.0"
    )
    @GromaMeta(
            id = "5TfQuwdzAb3nzE0DeNj",
            zhName = "失效超高阈值",
            kind = "FIELD",
            unit = "m"
    )
    private double failureThreshold = 0.02D;

    /**
     * 失效持续时间（方圆属性成员原名：失效持续时间） 单位：s 默认值：60
     */
    @Schema(
            title = "失效持续时间",
            description = "失效持续时间；单位：s；默认值：60",
            example = "0.0"
    )
    @GromaMeta(
            id = "7PKTRKRD3bFGouXQXE9",
            zhName = "失效持续时间",
            kind = "FIELD",
            unit = "s"
    )
    private double failureDuration = 60.0D;

    /**
     * 挡水墙顶高程（方圆属性成员原名：挡水墙顶高程） 单位：m 默认值：100.3
     */
    @Schema(
            title = "挡水墙顶高程",
            description = "挡水墙顶高程；单位：m；默认值：100.3",
            example = "0.0"
    )
    @GromaMeta(
            id = "QnXPE31gAe7SNzdaqIA",
            zhName = "挡水墙顶高程",
            kind = "FIELD",
            unit = "m"
    )
    private double floodWallTopElevation = 100.3D;

    /**
     * 名称（方圆属性成员原名：名称）
     */
    @Schema(
            title = "名称",
            description = "名称",
            example = "name"
    )
    @GromaMeta(
            id = "SN0b88PZFvmoZVdkUM8",
            zhName = "名称",
            kind = "FIELD"
    )
    private String name = "";

    /**
     * 排水额定能力（方圆属性成员原名：排水额定能力） 单位：m³/min 默认值：30
     */
    @Schema(
            title = "排水额定能力",
            description = "排水额定能力；单位：m³/min；默认值：30",
            example = "0.0"
    )
    @GromaMeta(
            id = "47410dc74df1416ca41810ac1c5603b7",
            zhName = "排水额定能力",
            kind = "FIELD",
            unit = "m³/min"
    )
    private double ratedDrainCapacity = 30.0D;

    /**
     * 站内底高程（方圆属性成员原名：站内底高程） 单位：m
     */
    @Schema(
            title = "站内底高程",
            description = "站内底高程；单位：m",
            example = "0.0"
    )
    @GromaMeta(
            id = "9b12ea8893b34299aed641602009fe2a",
            zhName = "站内底高程",
            kind = "FIELD",
            unit = "m"
    )
    private double stationFloorElevation = 0.0D;

    /**
     * 等效蓄水面积（方圆属性成员原名：等效蓄水面积） 单位：m²
     */
    @Schema(
            title = "等效蓄水面积",
            description = "等效蓄水面积；单位：m²",
            example = "0.0"
    )
    @GromaMeta(
            id = "4d44800600034752b3396be841a3b499",
            zhName = "等效蓄水面积",
            kind = "FIELD",
            unit = "m²"
    )
    private double equivalentStorageArea = 0.0D;

    /**
     * 站内水深（方圆属性成员原名：站内水深） 单位：m
     */
    @Schema(
            title = "站内水深",
            description = "站内水深；单位：m",
            example = "0.0"
    )
    @GromaMeta(
            id = "25ea95f2ff4844bf84b2a528f465f8d2",
            zhName = "站内水深",
            kind = "FIELD",
            unit = "m"
    )
    private double stationWaterDepth = 0.0D;

    /**
     * 疏散能力（方圆属性成员原名：疏散能力） 单位：人/min
     */
    @Schema(
            title = "疏散能力",
            description = "疏散能力；单位：人/min",
            example = "0.0"
    )
    @GromaMeta(
            id = "a763f383167e4cfba4c8a6a31a51d93d",
            zhName = "疏散能力",
            kind = "FIELD",
            unit = "人/min"
    )
    private double evacuationCapacity = 0.0D;

    /**
     * 位置（方圆对象成员原名：位置）
     */
    @Schema(
            title = "位置",
            description = "位置",
            example = "position_01"
    )
    @GromaMeta(
            id = "a1a79a748db848fc8e4bf96d2a85b696",
            zhName = "位置",
            kind = "FIELD"
    )
    private GeoPointEntity position = null;

    /**
     * 积水状态（方圆状态成员原名：积水状态） 默认值：无积水 初始状态：无积水
     * 事件触发关系：当积水状态 发生【值变化(v)】 时，启动过程「车站事件墙播报」
     */
    @Schema(
            title = "积水状态",
            description = "积水状态；默认值：无积水；初始状态：无积水",
            example = "无积水"
    )
    @GromaMeta(
            id = "1ffcf85d6d27497a8f6c3d930cf17902",
            zhName = "积水状态",
            kind = "FIELD",
            initState = "无积水"
    )
    private WaterloggingStateEnum waterloggingState = WaterloggingStateEnum.NO_WATERLOGGING;

    /**
     * 挡水墙状态（方圆状态成员原名：挡水墙状态）
     */
    @Schema(
            title = "挡水墙状态",
            description = "挡水墙状态"
    )
    @GromaMeta(
            id = "e68ee8c394e2492f9ce67cdeb36800a1",
            zhName = "挡水墙状态",
            kind = "FIELD"
    )
    private FloodWallStateEnum floodWallState = FloodWallStateEnum.INTACT;

    /**
     * 完好时过水宽度（方圆属性成员原名：完好时过水宽度） 单位：m
     */
    @Schema(
            title = "完好时过水宽度",
            description = "完好时过水宽度；单位：m",
            example = "0.0"
    )
    @GromaMeta(
            id = "d7f1b2362ddd431ca79b35ae0ca2975f",
            zhName = "完好时过水宽度",
            kind = "FIELD",
            unit = "m"
    )
    private double intactFlowWidth = 0.0D;

    /**
     * 失效后过水宽度（方圆属性成员原名：失效后过水宽度） 单位：m
     */
    @Schema(
            title = "失效后过水宽度",
            description = "失效后过水宽度；单位：m",
            example = "0.0"
    )
    @GromaMeta(
            id = "b291a8c48af34222b917aefdb2bd6186",
            zhName = "失效后过水宽度",
            kind = "FIELD",
            unit = "m"
    )
    private double failedFlowWidth = 0.0D;

    /**
     * 入口底高程（方圆属性成员原名：入口底高程） 单位：m
     */
    @Schema(
            title = "入口底高程",
            description = "入口底高程；单位：m",
            example = "0.0"
    )
    @GromaMeta(
            id = "6c5e657f59954542a2f88921a5dbc4ec",
            zhName = "入口底高程",
            kind = "FIELD",
            unit = "m"
    )
    private double inletFloorElevation = 0.0D;

    /**
     * 入口流量系数（方圆属性成员原名：入口流量系数）
     */
    @Schema(
            title = "入口流量系数",
            description = "入口流量系数",
            example = "0.0"
    )
    @GromaMeta(
            id = "4552cc9855324150b1f4d31c241c2826",
            zhName = "入口流量系数",
            kind = "FIELD"
    )
    private double inletFlowCoeff = 0.0D;

    /**
     * 超限累计时间（方圆属性成员原名：超限累计时间） 单位：s
     */
    @Schema(
            title = "超限累计时间",
            description = "超限累计时间；单位：s",
            example = "0.0"
    )
    @GromaMeta(
            id = "dfb99e65d13246369e5bca687df0e7de",
            zhName = "超限累计时间",
            kind = "FIELD",
            unit = "s"
    )
    private double overlimitDuration = 0.0D;

    /**
     * 车站水泵状态（方圆状态成员原名：车站水泵状态） 默认值：关闭 初始状态：关闭
     * 事件触发关系：当车站水泵状态 进入状态「开启」 发生【状态进入(sa)】 时，启动过程「车站排水」
     */
    @Schema(
            title = "车站水泵状态",
            description = "车站水泵状态；默认值：关闭；初始状态：关闭",
            example = "关闭"
    )
    @GromaMeta(
            id = "526466e85a624dd1b73ed27ea3faadf4",
            zhName = "车站水泵状态",
            kind = "FIELD",
            initState = "关闭"
    )
    private ShuiBengRunningStateEnum stationShuiBengState = ShuiBengRunningStateEnum.GUAN_BI;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public StationEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "Station";
    }

    @Override
    public String getTypeZhName() {
        return "车站";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public double getStationWaterVolume() {
        return this.stationWaterVolume;
    }

    /**
     * 写入站内积水量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setStationWaterVolume(double value, GromaWorldContext ctx) {
        if (this.stationWaterVolume == value) {
            return;
        }
        double before = this.stationWaterVolume;
        this.stationWaterVolume = value;
        markDirty(0);
        ctx.onMemberChanged(this, "WmzMJSlPwaBlrlbTNmM", before, value);
    }

    /**
     * 直接写入站内积水量（不发事件；仅用于初始化与对象创建期）
     */
    public void setStationWaterVolume(double value) {
        this.stationWaterVolume = value;
    }

    @Override
    public double getFailureThreshold() {
        return this.failureThreshold;
    }

    /**
     * 写入失效超高阈值并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setFailureThreshold(double value, GromaWorldContext ctx) {
        if (this.failureThreshold == value) {
            return;
        }
        double before = this.failureThreshold;
        this.failureThreshold = value;
        markDirty(1);
        ctx.onMemberChanged(this, "5TfQuwdzAb3nzE0DeNj", before, value);
    }

    /**
     * 直接写入失效超高阈值（不发事件；仅用于初始化与对象创建期）
     */
    public void setFailureThreshold(double value) {
        this.failureThreshold = value;
    }

    @Override
    public double getFailureDuration() {
        return this.failureDuration;
    }

    /**
     * 写入失效持续时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setFailureDuration(double value, GromaWorldContext ctx) {
        if (this.failureDuration == value) {
            return;
        }
        double before = this.failureDuration;
        this.failureDuration = value;
        markDirty(2);
        ctx.onMemberChanged(this, "7PKTRKRD3bFGouXQXE9", before, value);
    }

    /**
     * 直接写入失效持续时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setFailureDuration(double value) {
        this.failureDuration = value;
    }

    @Override
    public double getFloodWallTopElevation() {
        return this.floodWallTopElevation;
    }

    /**
     * 写入挡水墙顶高程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setFloodWallTopElevation(double value, GromaWorldContext ctx) {
        if (this.floodWallTopElevation == value) {
            return;
        }
        double before = this.floodWallTopElevation;
        this.floodWallTopElevation = value;
        markDirty(3);
        ctx.onMemberChanged(this, "QnXPE31gAe7SNzdaqIA", before, value);
    }

    /**
     * 直接写入挡水墙顶高程（不发事件；仅用于初始化与对象创建期）
     */
    public void setFloodWallTopElevation(double value) {
        this.floodWallTopElevation = value;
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
        markDirty(4);
        ctx.onMemberChanged(this, "SN0b88PZFvmoZVdkUM8", before, value);
    }

    /**
     * 直接写入名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setName(String value) {
        this.name = value;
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
        markDirty(5);
        ctx.onMemberChanged(this, "47410dc74df1416ca41810ac1c5603b7", before, value);
    }

    /**
     * 直接写入排水额定能力（不发事件；仅用于初始化与对象创建期）
     */
    public void setRatedDrainCapacity(double value) {
        this.ratedDrainCapacity = value;
    }

    @Override
    public double getStationFloorElevation() {
        return this.stationFloorElevation;
    }

    /**
     * 写入站内底高程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setStationFloorElevation(double value, GromaWorldContext ctx) {
        if (this.stationFloorElevation == value) {
            return;
        }
        double before = this.stationFloorElevation;
        this.stationFloorElevation = value;
        markDirty(6);
        ctx.onMemberChanged(this, "9b12ea8893b34299aed641602009fe2a", before, value);
    }

    /**
     * 直接写入站内底高程（不发事件；仅用于初始化与对象创建期）
     */
    public void setStationFloorElevation(double value) {
        this.stationFloorElevation = value;
    }

    @Override
    public double getEquivalentStorageArea() {
        return this.equivalentStorageArea;
    }

    /**
     * 写入等效蓄水面积并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setEquivalentStorageArea(double value, GromaWorldContext ctx) {
        if (this.equivalentStorageArea == value) {
            return;
        }
        double before = this.equivalentStorageArea;
        this.equivalentStorageArea = value;
        markDirty(7);
        ctx.onMemberChanged(this, "4d44800600034752b3396be841a3b499", before, value);
    }

    /**
     * 直接写入等效蓄水面积（不发事件；仅用于初始化与对象创建期）
     */
    public void setEquivalentStorageArea(double value) {
        this.equivalentStorageArea = value;
    }

    @Override
    public double getStationWaterDepth() {
        return this.stationWaterDepth;
    }

    /**
     * 写入站内水深并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setStationWaterDepth(double value, GromaWorldContext ctx) {
        if (this.stationWaterDepth == value) {
            return;
        }
        double before = this.stationWaterDepth;
        this.stationWaterDepth = value;
        markDirty(8);
        ctx.onMemberChanged(this, "25ea95f2ff4844bf84b2a528f465f8d2", before, value);
    }

    /**
     * 直接写入站内水深（不发事件；仅用于初始化与对象创建期）
     */
    public void setStationWaterDepth(double value) {
        this.stationWaterDepth = value;
    }

    @Override
    public double getEvacuationCapacity() {
        return this.evacuationCapacity;
    }

    /**
     * 写入疏散能力并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setEvacuationCapacity(double value, GromaWorldContext ctx) {
        if (this.evacuationCapacity == value) {
            return;
        }
        double before = this.evacuationCapacity;
        this.evacuationCapacity = value;
        markDirty(9);
        ctx.onMemberChanged(this, "a763f383167e4cfba4c8a6a31a51d93d", before, value);
    }

    /**
     * 直接写入疏散能力（不发事件；仅用于初始化与对象创建期）
     */
    public void setEvacuationCapacity(double value) {
        this.evacuationCapacity = value;
    }

    @Override
    public GeoPointEntity getPosition() {
        return this.position;
    }

    /**
     * 写入位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setPosition(GeoPointEntity value, GromaWorldContext ctx) {
        if (this.position == value) {
            return;
        }
        GeoPointEntity before = this.position;
        this.position = value;
        markDirty(10);
        ctx.onMemberChanged(this, "a1a79a748db848fc8e4bf96d2a85b696", before, value);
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
        markDirty(11);
        ctx.onMemberChanged(this, "1ffcf85d6d27497a8f6c3d930cf17902", before, value);
    }

    /**
     * 直接写入积水状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setWaterloggingState(WaterloggingStateEnum value) {
        this.waterloggingState = value;
    }

    @Override
    public FloodWallStateEnum getFloodWallState() {
        return this.floodWallState;
    }

    /**
     * 写入挡水墙状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setFloodWallState(FloodWallStateEnum value, GromaWorldContext ctx) {
        if (this.floodWallState == value) {
            return;
        }
        FloodWallStateEnum before = this.floodWallState;
        this.floodWallState = value;
        markDirty(12);
        ctx.onMemberChanged(this, "e68ee8c394e2492f9ce67cdeb36800a1", before, value);
    }

    /**
     * 直接写入挡水墙状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setFloodWallState(FloodWallStateEnum value) {
        this.floodWallState = value;
    }

    @Override
    public double getIntactFlowWidth() {
        return this.intactFlowWidth;
    }

    /**
     * 写入完好时过水宽度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setIntactFlowWidth(double value, GromaWorldContext ctx) {
        if (this.intactFlowWidth == value) {
            return;
        }
        double before = this.intactFlowWidth;
        this.intactFlowWidth = value;
        markDirty(13);
        ctx.onMemberChanged(this, "d7f1b2362ddd431ca79b35ae0ca2975f", before, value);
    }

    /**
     * 直接写入完好时过水宽度（不发事件；仅用于初始化与对象创建期）
     */
    public void setIntactFlowWidth(double value) {
        this.intactFlowWidth = value;
    }

    @Override
    public double getFailedFlowWidth() {
        return this.failedFlowWidth;
    }

    /**
     * 写入失效后过水宽度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setFailedFlowWidth(double value, GromaWorldContext ctx) {
        if (this.failedFlowWidth == value) {
            return;
        }
        double before = this.failedFlowWidth;
        this.failedFlowWidth = value;
        markDirty(14);
        ctx.onMemberChanged(this, "b291a8c48af34222b917aefdb2bd6186", before, value);
    }

    /**
     * 直接写入失效后过水宽度（不发事件；仅用于初始化与对象创建期）
     */
    public void setFailedFlowWidth(double value) {
        this.failedFlowWidth = value;
    }

    @Override
    public double getInletFloorElevation() {
        return this.inletFloorElevation;
    }

    /**
     * 写入入口底高程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setInletFloorElevation(double value, GromaWorldContext ctx) {
        if (this.inletFloorElevation == value) {
            return;
        }
        double before = this.inletFloorElevation;
        this.inletFloorElevation = value;
        markDirty(15);
        ctx.onMemberChanged(this, "6c5e657f59954542a2f88921a5dbc4ec", before, value);
    }

    /**
     * 直接写入入口底高程（不发事件；仅用于初始化与对象创建期）
     */
    public void setInletFloorElevation(double value) {
        this.inletFloorElevation = value;
    }

    @Override
    public double getInletFlowCoeff() {
        return this.inletFlowCoeff;
    }

    /**
     * 写入入口流量系数并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setInletFlowCoeff(double value, GromaWorldContext ctx) {
        if (this.inletFlowCoeff == value) {
            return;
        }
        double before = this.inletFlowCoeff;
        this.inletFlowCoeff = value;
        markDirty(16);
        ctx.onMemberChanged(this, "4552cc9855324150b1f4d31c241c2826", before, value);
    }

    /**
     * 直接写入入口流量系数（不发事件；仅用于初始化与对象创建期）
     */
    public void setInletFlowCoeff(double value) {
        this.inletFlowCoeff = value;
    }

    @Override
    public double getOverlimitDuration() {
        return this.overlimitDuration;
    }

    /**
     * 写入超限累计时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setOverlimitDuration(double value, GromaWorldContext ctx) {
        if (this.overlimitDuration == value) {
            return;
        }
        double before = this.overlimitDuration;
        this.overlimitDuration = value;
        markDirty(17);
        ctx.onMemberChanged(this, "dfb99e65d13246369e5bca687df0e7de", before, value);
    }

    /**
     * 直接写入超限累计时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setOverlimitDuration(double value) {
        this.overlimitDuration = value;
    }

    @Override
    public ShuiBengRunningStateEnum getStationShuiBengState() {
        return this.stationShuiBengState;
    }

    /**
     * 写入车站水泵状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setStationShuiBengState(ShuiBengRunningStateEnum value, GromaWorldContext ctx) {
        if (this.stationShuiBengState == value) {
            return;
        }
        ShuiBengRunningStateEnum before = this.stationShuiBengState;
        this.stationShuiBengState = value;
        markDirty(18);
        ctx.onMemberChanged(this, "526466e85a624dd1b73ed27ea3faadf4", before, value);
    }

    /**
     * 直接写入车站水泵状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setStationShuiBengState(ShuiBengRunningStateEnum value) {
        this.stationShuiBengState = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "WmzMJSlPwaBlrlbTNmM" -> {
                return this.stationWaterVolume;
            }
            case "5TfQuwdzAb3nzE0DeNj" -> {
                return this.failureThreshold;
            }
            case "7PKTRKRD3bFGouXQXE9" -> {
                return this.failureDuration;
            }
            case "QnXPE31gAe7SNzdaqIA" -> {
                return this.floodWallTopElevation;
            }
            case "SN0b88PZFvmoZVdkUM8" -> {
                return this.name;
            }
            case "47410dc74df1416ca41810ac1c5603b7" -> {
                return this.ratedDrainCapacity;
            }
            case "9b12ea8893b34299aed641602009fe2a" -> {
                return this.stationFloorElevation;
            }
            case "4d44800600034752b3396be841a3b499" -> {
                return this.equivalentStorageArea;
            }
            case "25ea95f2ff4844bf84b2a528f465f8d2" -> {
                return this.stationWaterDepth;
            }
            case "a763f383167e4cfba4c8a6a31a51d93d" -> {
                return this.evacuationCapacity;
            }
            case "a1a79a748db848fc8e4bf96d2a85b696" -> {
                return this.position;
            }
            case "1ffcf85d6d27497a8f6c3d930cf17902" -> {
                return this.waterloggingState;
            }
            case "e68ee8c394e2492f9ce67cdeb36800a1" -> {
                return this.floodWallState;
            }
            case "d7f1b2362ddd431ca79b35ae0ca2975f" -> {
                return this.intactFlowWidth;
            }
            case "b291a8c48af34222b917aefdb2bd6186" -> {
                return this.failedFlowWidth;
            }
            case "6c5e657f59954542a2f88921a5dbc4ec" -> {
                return this.inletFloorElevation;
            }
            case "4552cc9855324150b1f4d31c241c2826" -> {
                return this.inletFlowCoeff;
            }
            case "dfb99e65d13246369e5bca687df0e7de" -> {
                return this.overlimitDuration;
            }
            case "526466e85a624dd1b73ed27ea3faadf4" -> {
                return this.stationShuiBengState;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "WmzMJSlPwaBlrlbTNmM" -> {
                this.setStationWaterVolume(GromaValues.toDouble(value), ctx);
            }
            case "5TfQuwdzAb3nzE0DeNj" -> {
                this.setFailureThreshold(GromaValues.toDouble(value), ctx);
            }
            case "7PKTRKRD3bFGouXQXE9" -> {
                this.setFailureDuration(GromaValues.toDouble(value), ctx);
            }
            case "QnXPE31gAe7SNzdaqIA" -> {
                this.setFloodWallTopElevation(GromaValues.toDouble(value), ctx);
            }
            case "SN0b88PZFvmoZVdkUM8" -> {
                this.setName(GromaValues.toText(value), ctx);
            }
            case "47410dc74df1416ca41810ac1c5603b7" -> {
                this.setRatedDrainCapacity(GromaValues.toDouble(value), ctx);
            }
            case "9b12ea8893b34299aed641602009fe2a" -> {
                this.setStationFloorElevation(GromaValues.toDouble(value), ctx);
            }
            case "4d44800600034752b3396be841a3b499" -> {
                this.setEquivalentStorageArea(GromaValues.toDouble(value), ctx);
            }
            case "25ea95f2ff4844bf84b2a528f465f8d2" -> {
                this.setStationWaterDepth(GromaValues.toDouble(value), ctx);
            }
            case "a763f383167e4cfba4c8a6a31a51d93d" -> {
                this.setEvacuationCapacity(GromaValues.toDouble(value), ctx);
            }
            case "a1a79a748db848fc8e4bf96d2a85b696" -> {
                this.setPosition((GeoPointEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "1ffcf85d6d27497a8f6c3d930cf17902" -> {
                this.setWaterloggingState(value == null ? null : GromaValues.toEnum(WaterloggingStateEnum.class, value), ctx);
            }
            case "e68ee8c394e2492f9ce67cdeb36800a1" -> {
                this.setFloodWallState(value == null ? null : GromaValues.toEnum(FloodWallStateEnum.class, value), ctx);
            }
            case "d7f1b2362ddd431ca79b35ae0ca2975f" -> {
                this.setIntactFlowWidth(GromaValues.toDouble(value), ctx);
            }
            case "b291a8c48af34222b917aefdb2bd6186" -> {
                this.setFailedFlowWidth(GromaValues.toDouble(value), ctx);
            }
            case "6c5e657f59954542a2f88921a5dbc4ec" -> {
                this.setInletFloorElevation(GromaValues.toDouble(value), ctx);
            }
            case "4552cc9855324150b1f4d31c241c2826" -> {
                this.setInletFlowCoeff(GromaValues.toDouble(value), ctx);
            }
            case "dfb99e65d13246369e5bca687df0e7de" -> {
                this.setOverlimitDuration(GromaValues.toDouble(value), ctx);
            }
            case "526466e85a624dd1b73ed27ea3faadf4" -> {
                this.setStationShuiBengState(value == null ? null : GromaValues.toEnum(ShuiBengRunningStateEnum.class, value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public StationEntity copy(GromaWorldContext ctx) {
        StationEntity copy = new StationEntity(ctx.nextInstanceId("Station"));
        copy.openCreation();
        copy.setStationWaterVolume(this.getStationWaterVolume());
        copy.setFailureThreshold(this.getFailureThreshold());
        copy.setFailureDuration(this.getFailureDuration());
        copy.setFloodWallTopElevation(this.getFloodWallTopElevation());
        copy.setName(this.getName());
        copy.setRatedDrainCapacity(this.getRatedDrainCapacity());
        copy.setStationFloorElevation(this.getStationFloorElevation());
        copy.setEquivalentStorageArea(this.getEquivalentStorageArea());
        copy.setStationWaterDepth(this.getStationWaterDepth());
        copy.setEvacuationCapacity(this.getEvacuationCapacity());
        copy.setPosition(this.getPosition(), ctx);
        copy.setWaterloggingState(this.getWaterloggingState());
        copy.setFloodWallState(this.getFloodWallState());
        copy.setIntactFlowWidth(this.getIntactFlowWidth());
        copy.setFailedFlowWidth(this.getFailedFlowWidth());
        copy.setInletFloorElevation(this.getInletFloorElevation());
        copy.setInletFlowCoeff(this.getInletFlowCoeff());
        copy.setOverlimitDuration(this.getOverlimitDuration());
        copy.setStationShuiBengState(this.getStationShuiBengState());
        ctx.register(copy);
        return copy;
    }
}
