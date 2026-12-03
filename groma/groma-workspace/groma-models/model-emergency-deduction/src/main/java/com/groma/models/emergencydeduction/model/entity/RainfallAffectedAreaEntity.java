package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.IRainfallAffectedAreaEntity;
import com.groma.models.emergencydeduction.model.entity.api.RainfallAffectedAreaReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Double;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 降雨与区域实体（方圆对象类型原名：降雨与区域）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>降雨（rainfall，REF）</li>
 * <li>区域（area，REF）</li>
 * <li>雨量序列（rainfallSeries，MAP）</li>
 * <li>累计雨量（cumulativeRainfall，BASE，单位 mm）</li>
 * <li>当前雨强（currentRainIntensity，BASE，单位 mm/min）</li>
 * <li>当前汇水流量（currentCatchmentFlow，BASE，单位 m³/s）</li>
 * <li>本步进汇水量（stepCatchmentVolume，BASE，单位 m³）</li>
 * </ul>
 */
@Schema(
        title = "降雨与区域",
        description = "方圆对象类型：降雨与区域"
)
@GromaMeta(
        id = "3209f03990ff471e956a9d2f38c92324",
        zhName = "降雨与区域",
        kind = "TYPE"
)
public class RainfallAffectedAreaEntity extends BaseSimEntity implements RainfallAffectedAreaReadOnly, IRainfallAffectedAreaEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("e4537952d5a3427999ced64ce0fdd598", "降雨", "rainfall", "REF", "com.groma.models.emergencydeduction.model.entity.RainfallEntity", ""), new GromaMemberMeta("7ca59a46e72c41ab9e70ee0bbc8b63af", "区域", "area", "REF", "com.groma.models.emergencydeduction.model.entity.AreaEntity", ""), new GromaMemberMeta("2acc8219537742f8920fa0b4a93f757a", "雨量序列", "rainfallSeries", "MAP", "java.util.Map<java.lang.Long, java.lang.Double>", ""), new GromaMemberMeta("1281564d6cbd4d71a5287de24b46cd93", "累计雨量", "cumulativeRainfall", "BASE", "double", "mm"), new GromaMemberMeta("49fc4b40d35a40a695cf5a0eb94036d9", "当前雨强", "currentRainIntensity", "BASE", "double", "mm/min"), new GromaMemberMeta("f410766815eb48bda29937472e426447", "当前汇水流量", "currentCatchmentFlow", "BASE", "double", "m³/s"), new GromaMemberMeta("0f07ac9cbabb49b3bb458f16950cfb56", "本步进汇水量", "stepCatchmentVolume", "BASE", "double", "m³"));

    /**
     * 降雨（方圆对象成员原名：降雨）
     */
    @Schema(
            title = "降雨",
            description = "降雨",
            example = "rainfall_01"
    )
    @GromaMeta(
            id = "e4537952d5a3427999ced64ce0fdd598",
            zhName = "降雨",
            kind = "FIELD"
    )
    private RainfallEntity rainfall = null;

    /**
     * 区域（方圆对象成员原名：区域）
     */
    @Schema(
            title = "区域",
            description = "区域",
            example = "area_01"
    )
    @GromaMeta(
            id = "7ca59a46e72c41ab9e70ee0bbc8b63af",
            zhName = "区域",
            kind = "FIELD"
    )
    private AreaEntity area = null;

    /**
     * 雨量序列（方圆属性成员原名：雨量序列）
     */
    @Schema(
            title = "雨量序列",
            description = "雨量序列",
            example = "{}"
    )
    @GromaMeta(
            id = "2acc8219537742f8920fa0b4a93f757a",
            zhName = "雨量序列",
            kind = "FIELD"
    )
    private Map<Long, Double> rainfallSeries = new java.util.LinkedHashMap<>(16);

    /**
     * 累计雨量（方圆属性成员原名：累计雨量） 单位：mm
     */
    @Schema(
            title = "累计雨量",
            description = "累计雨量；单位：mm",
            example = "0.0"
    )
    @GromaMeta(
            id = "1281564d6cbd4d71a5287de24b46cd93",
            zhName = "累计雨量",
            kind = "FIELD",
            unit = "mm"
    )
    private double cumulativeRainfall = 0.0D;

    /**
     * 当前雨强（方圆属性成员原名：当前雨强） 单位：mm/min
     */
    @Schema(
            title = "当前雨强",
            description = "当前雨强；单位：mm/min",
            example = "0.0"
    )
    @GromaMeta(
            id = "49fc4b40d35a40a695cf5a0eb94036d9",
            zhName = "当前雨强",
            kind = "FIELD",
            unit = "mm/min"
    )
    private double currentRainIntensity = 0.0D;

    /**
     * 当前汇水流量（方圆属性成员原名：当前汇水流量） 单位：m³/s
     */
    @Schema(
            title = "当前汇水流量",
            description = "当前汇水流量；单位：m³/s",
            example = "0.0"
    )
    @GromaMeta(
            id = "f410766815eb48bda29937472e426447",
            zhName = "当前汇水流量",
            kind = "FIELD",
            unit = "m³/s"
    )
    private double currentCatchmentFlow = 0.0D;

    /**
     * 本步进汇水量（方圆属性成员原名：本步进汇水量） 单位：m³
     */
    @Schema(
            title = "本步进汇水量",
            description = "本步进汇水量；单位：m³",
            example = "0.0"
    )
    @GromaMeta(
            id = "0f07ac9cbabb49b3bb458f16950cfb56",
            zhName = "本步进汇水量",
            kind = "FIELD",
            unit = "m³"
    )
    private double stepCatchmentVolume = 0.0D;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public RainfallAffectedAreaEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "RainfallAffectedArea";
    }

    @Override
    public String getTypeZhName() {
        return "降雨与区域";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public RainfallEntity getRainfall() {
        return this.rainfall;
    }

    /**
     * 写入降雨并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setRainfall(RainfallEntity value, GromaWorldContext ctx) {
        if (this.rainfall == value) {
            return;
        }
        RainfallEntity before = this.rainfall;
        this.rainfall = value;
        markDirty(0);
        ctx.onMemberChanged(this, "e4537952d5a3427999ced64ce0fdd598", before, value);
    }

    @Override
    public AreaEntity getArea() {
        return this.area;
    }

    /**
     * 写入区域并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setArea(AreaEntity value, GromaWorldContext ctx) {
        if (this.area == value) {
            return;
        }
        AreaEntity before = this.area;
        this.area = value;
        markDirty(1);
        ctx.onMemberChanged(this, "7ca59a46e72c41ab9e70ee0bbc8b63af", before, value);
    }

    @Override
    public Map<Long, Double> getRainfallSeries() {
        return this.rainfallSeries;
    }

    /**
     * 写入雨量序列并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setRainfallSeries(Map<Long, Double> value, GromaWorldContext ctx) {
        if (this.rainfallSeries == value) {
            return;
        }
        Map<Long, Double> before = this.rainfallSeries;
        this.rainfallSeries = value;
        markDirty(2);
        ctx.onMemberChanged(this, "2acc8219537742f8920fa0b4a93f757a", before, value);
    }

    /**
     * 直接写入雨量序列（不发事件；仅用于初始化与对象创建期）
     */
    public void setRainfallSeries(Map<Long, Double> value) {
        this.rainfallSeries = value;
    }

    @Override
    public double getCumulativeRainfall() {
        return this.cumulativeRainfall;
    }

    /**
     * 写入累计雨量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCumulativeRainfall(double value, GromaWorldContext ctx) {
        if (this.cumulativeRainfall == value) {
            return;
        }
        double before = this.cumulativeRainfall;
        this.cumulativeRainfall = value;
        markDirty(3);
        ctx.onMemberChanged(this, "1281564d6cbd4d71a5287de24b46cd93", before, value);
    }

    /**
     * 直接写入累计雨量（不发事件；仅用于初始化与对象创建期）
     */
    public void setCumulativeRainfall(double value) {
        this.cumulativeRainfall = value;
    }

    @Override
    public double getCurrentRainIntensity() {
        return this.currentRainIntensity;
    }

    /**
     * 写入当前雨强并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCurrentRainIntensity(double value, GromaWorldContext ctx) {
        if (this.currentRainIntensity == value) {
            return;
        }
        double before = this.currentRainIntensity;
        this.currentRainIntensity = value;
        markDirty(4);
        ctx.onMemberChanged(this, "49fc4b40d35a40a695cf5a0eb94036d9", before, value);
    }

    /**
     * 直接写入当前雨强（不发事件；仅用于初始化与对象创建期）
     */
    public void setCurrentRainIntensity(double value) {
        this.currentRainIntensity = value;
    }

    @Override
    public double getCurrentCatchmentFlow() {
        return this.currentCatchmentFlow;
    }

    /**
     * 写入当前汇水流量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCurrentCatchmentFlow(double value, GromaWorldContext ctx) {
        if (this.currentCatchmentFlow == value) {
            return;
        }
        double before = this.currentCatchmentFlow;
        this.currentCatchmentFlow = value;
        markDirty(5);
        ctx.onMemberChanged(this, "f410766815eb48bda29937472e426447", before, value);
    }

    /**
     * 直接写入当前汇水流量（不发事件；仅用于初始化与对象创建期）
     */
    public void setCurrentCatchmentFlow(double value) {
        this.currentCatchmentFlow = value;
    }

    @Override
    public double getStepCatchmentVolume() {
        return this.stepCatchmentVolume;
    }

    /**
     * 写入本步进汇水量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setStepCatchmentVolume(double value, GromaWorldContext ctx) {
        if (this.stepCatchmentVolume == value) {
            return;
        }
        double before = this.stepCatchmentVolume;
        this.stepCatchmentVolume = value;
        markDirty(6);
        ctx.onMemberChanged(this, "0f07ac9cbabb49b3bb458f16950cfb56", before, value);
    }

    /**
     * 直接写入本步进汇水量（不发事件；仅用于初始化与对象创建期）
     */
    public void setStepCatchmentVolume(double value) {
        this.stepCatchmentVolume = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "e4537952d5a3427999ced64ce0fdd598" -> {
                return this.rainfall;
            }
            case "7ca59a46e72c41ab9e70ee0bbc8b63af" -> {
                return this.area;
            }
            case "2acc8219537742f8920fa0b4a93f757a" -> {
                return this.rainfallSeries;
            }
            case "1281564d6cbd4d71a5287de24b46cd93" -> {
                return this.cumulativeRainfall;
            }
            case "49fc4b40d35a40a695cf5a0eb94036d9" -> {
                return this.currentRainIntensity;
            }
            case "f410766815eb48bda29937472e426447" -> {
                return this.currentCatchmentFlow;
            }
            case "0f07ac9cbabb49b3bb458f16950cfb56" -> {
                return this.stepCatchmentVolume;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "e4537952d5a3427999ced64ce0fdd598" -> {
                this.setRainfall((RainfallEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "7ca59a46e72c41ab9e70ee0bbc8b63af" -> {
                this.setArea((AreaEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "2acc8219537742f8920fa0b4a93f757a" -> {
                this.setRainfallSeries((Map<Long, Double>) GromaValues.decode(value, ctx), ctx);
            }
            case "1281564d6cbd4d71a5287de24b46cd93" -> {
                this.setCumulativeRainfall(GromaValues.toDouble(value), ctx);
            }
            case "49fc4b40d35a40a695cf5a0eb94036d9" -> {
                this.setCurrentRainIntensity(GromaValues.toDouble(value), ctx);
            }
            case "f410766815eb48bda29937472e426447" -> {
                this.setCurrentCatchmentFlow(GromaValues.toDouble(value), ctx);
            }
            case "0f07ac9cbabb49b3bb458f16950cfb56" -> {
                this.setStepCatchmentVolume(GromaValues.toDouble(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public RainfallAffectedAreaEntity copy(GromaWorldContext ctx) {
        RainfallAffectedAreaEntity copy = new RainfallAffectedAreaEntity(ctx.nextInstanceId("RainfallAffectedArea"));
        copy.openCreation();
        copy.setRainfall(this.getRainfall(), ctx);
        copy.setArea(this.getArea(), ctx);
        copy.setRainfallSeries(this.getRainfallSeries());
        copy.setCumulativeRainfall(this.getCumulativeRainfall());
        copy.setCurrentRainIntensity(this.getCurrentRainIntensity());
        copy.setCurrentCatchmentFlow(this.getCurrentCatchmentFlow());
        copy.setStepCatchmentVolume(this.getStepCatchmentVolume());
        ctx.register(copy);
        return copy;
    }
}
