package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.ISectionWithTrain2Entity;
import com.groma.models.emergencydeduction.model.entity.api.SectionWithTrain2ReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 区间与列车实体（方圆对象类型原名：区间与列车）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>地铁区间（metroSection，REF）</li>
 * <li>列车（train，REF）</li>
 * <li>出发车站（departureStation，REF）</li>
 * <li>目标车站（targetStation，REF）</li>
 * <li>已行驶距离（travelledDistance，BASE）</li>
 * <li>是否到达目标车站（arrivedTargetStation，BASE）</li>
 * </ul>
 */
@Schema(
        title = "区间与列车",
        description = "方圆对象类型：区间与列车"
)
@GromaMeta(
        id = "1916076d4756478480784128311562e6",
        zhName = "区间与列车",
        kind = "TYPE"
)
public class SectionWithTrain2Entity extends BaseSimEntity implements SectionWithTrain2ReadOnly, ISectionWithTrain2Entity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("d131d08b5e6c4560951f86510f075bf9", "地铁区间", "metroSection", "REF", "com.groma.models.emergencydeduction.model.entity.MetroSectionEntity", ""), new GromaMemberMeta("e5e40f32440e48e6b960c10fe90b8c10", "列车", "train", "REF", "com.groma.models.emergencydeduction.model.entity.TrainEntity", ""), new GromaMemberMeta("7acbb3dea1e741eda212bffb4d93782d", "出发车站", "departureStation", "REF", "com.groma.models.emergencydeduction.model.entity.StationEntity", ""), new GromaMemberMeta("fc6de326ea7a40ad812844b035fd1483", "目标车站", "targetStation", "REF", "com.groma.models.emergencydeduction.model.entity.StationEntity", ""), new GromaMemberMeta("9987c1caf4a8458ab7a70deed883d3ee", "已行驶距离", "travelledDistance", "BASE", "double", ""), new GromaMemberMeta("98682587856148ffa50b45db737a8138", "是否到达目标车站", "arrivedTargetStation", "BASE", "boolean", ""));

    /**
     * 地铁区间（方圆对象成员原名：地铁区间）
     */
    @Schema(
            title = "地铁区间",
            description = "地铁区间",
            example = "metroSection_01"
    )
    @GromaMeta(
            id = "d131d08b5e6c4560951f86510f075bf9",
            zhName = "地铁区间",
            kind = "FIELD"
    )
    private MetroSectionEntity metroSection = null;

    /**
     * 列车（方圆对象成员原名：列车）
     */
    @Schema(
            title = "列车",
            description = "列车",
            example = "train_01"
    )
    @GromaMeta(
            id = "e5e40f32440e48e6b960c10fe90b8c10",
            zhName = "列车",
            kind = "FIELD"
    )
    private TrainEntity train = null;

    /**
     * 出发车站（方圆对象成员原名：出发车站）
     */
    @Schema(
            title = "出发车站",
            description = "出发车站",
            example = "departureStation_01"
    )
    @GromaMeta(
            id = "7acbb3dea1e741eda212bffb4d93782d",
            zhName = "出发车站",
            kind = "FIELD"
    )
    private StationEntity departureStation = null;

    /**
     * 目标车站（方圆对象成员原名：目标车站）
     */
    @Schema(
            title = "目标车站",
            description = "目标车站",
            example = "targetStation_01"
    )
    @GromaMeta(
            id = "fc6de326ea7a40ad812844b035fd1483",
            zhName = "目标车站",
            kind = "FIELD"
    )
    private StationEntity targetStation = null;

    /**
     * 已行驶距离（方圆属性成员原名：已行驶距离） 默认值：0
     */
    @Schema(
            title = "已行驶距离",
            description = "已行驶距离；默认值：0",
            example = "0.0"
    )
    @GromaMeta(
            id = "9987c1caf4a8458ab7a70deed883d3ee",
            zhName = "已行驶距离",
            kind = "FIELD"
    )
    private double travelledDistance = 0.0D;

    /**
     * 是否到达目标车站（方圆属性成员原名：是否到达目标车站） 默认值：false
     */
    @Schema(
            title = "是否到达目标车站",
            description = "是否到达目标车站；默认值：false",
            example = "false"
    )
    @GromaMeta(
            id = "98682587856148ffa50b45db737a8138",
            zhName = "是否到达目标车站",
            kind = "FIELD"
    )
    private boolean arrivedTargetStation = false;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public SectionWithTrain2Entity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "SectionWithTrain2";
    }

    @Override
    public String getTypeZhName() {
        return "区间与列车";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public MetroSectionEntity getMetroSection() {
        return this.metroSection;
    }

    /**
     * 写入地铁区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setMetroSection(MetroSectionEntity value, GromaWorldContext ctx) {
        if (this.metroSection == value) {
            return;
        }
        MetroSectionEntity before = this.metroSection;
        this.metroSection = value;
        markDirty(0);
        ctx.onMemberChanged(this, "d131d08b5e6c4560951f86510f075bf9", before, value);
    }

    @Override
    public TrainEntity getTrain() {
        return this.train;
    }

    /**
     * 写入列车并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setTrain(TrainEntity value, GromaWorldContext ctx) {
        if (this.train == value) {
            return;
        }
        TrainEntity before = this.train;
        this.train = value;
        markDirty(1);
        ctx.onMemberChanged(this, "e5e40f32440e48e6b960c10fe90b8c10", before, value);
    }

    @Override
    public StationEntity getDepartureStation() {
        return this.departureStation;
    }

    /**
     * 写入出发车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setDepartureStation(StationEntity value, GromaWorldContext ctx) {
        if (this.departureStation == value) {
            return;
        }
        StationEntity before = this.departureStation;
        this.departureStation = value;
        markDirty(2);
        ctx.onMemberChanged(this, "7acbb3dea1e741eda212bffb4d93782d", before, value);
    }

    @Override
    public StationEntity getTargetStation() {
        return this.targetStation;
    }

    /**
     * 写入目标车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setTargetStation(StationEntity value, GromaWorldContext ctx) {
        if (this.targetStation == value) {
            return;
        }
        StationEntity before = this.targetStation;
        this.targetStation = value;
        markDirty(3);
        ctx.onMemberChanged(this, "fc6de326ea7a40ad812844b035fd1483", before, value);
    }

    @Override
    public double getTravelledDistance() {
        return this.travelledDistance;
    }

    /**
     * 写入已行驶距离并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setTravelledDistance(double value, GromaWorldContext ctx) {
        if (this.travelledDistance == value) {
            return;
        }
        double before = this.travelledDistance;
        this.travelledDistance = value;
        markDirty(4);
        ctx.onMemberChanged(this, "9987c1caf4a8458ab7a70deed883d3ee", before, value);
    }

    /**
     * 直接写入已行驶距离（不发事件；仅用于初始化与对象创建期）
     */
    public void setTravelledDistance(double value) {
        this.travelledDistance = value;
    }

    @Override
    public boolean isArrivedTargetStation() {
        return this.arrivedTargetStation;
    }

    /**
     * 写入是否到达目标车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setArrivedTargetStation(boolean value, GromaWorldContext ctx) {
        if (this.arrivedTargetStation == value) {
            return;
        }
        boolean before = this.arrivedTargetStation;
        this.arrivedTargetStation = value;
        markDirty(5);
        ctx.onMemberChanged(this, "98682587856148ffa50b45db737a8138", before, value);
    }

    /**
     * 直接写入是否到达目标车站（不发事件；仅用于初始化与对象创建期）
     */
    public void setArrivedTargetStation(boolean value) {
        this.arrivedTargetStation = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "d131d08b5e6c4560951f86510f075bf9" -> {
                return this.metroSection;
            }
            case "e5e40f32440e48e6b960c10fe90b8c10" -> {
                return this.train;
            }
            case "7acbb3dea1e741eda212bffb4d93782d" -> {
                return this.departureStation;
            }
            case "fc6de326ea7a40ad812844b035fd1483" -> {
                return this.targetStation;
            }
            case "9987c1caf4a8458ab7a70deed883d3ee" -> {
                return this.travelledDistance;
            }
            case "98682587856148ffa50b45db737a8138" -> {
                return this.arrivedTargetStation;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "d131d08b5e6c4560951f86510f075bf9" -> {
                this.setMetroSection((MetroSectionEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "e5e40f32440e48e6b960c10fe90b8c10" -> {
                this.setTrain((TrainEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "7acbb3dea1e741eda212bffb4d93782d" -> {
                this.setDepartureStation((StationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "fc6de326ea7a40ad812844b035fd1483" -> {
                this.setTargetStation((StationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "9987c1caf4a8458ab7a70deed883d3ee" -> {
                this.setTravelledDistance(GromaValues.toDouble(value), ctx);
            }
            case "98682587856148ffa50b45db737a8138" -> {
                this.setArrivedTargetStation(GromaValues.toBoolean(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public SectionWithTrain2Entity copy(GromaWorldContext ctx) {
        SectionWithTrain2Entity copy = new SectionWithTrain2Entity(ctx.nextInstanceId("SectionWithTrain2"));
        copy.openCreation();
        copy.setMetroSection(this.getMetroSection(), ctx);
        copy.setTrain(this.getTrain(), ctx);
        copy.setDepartureStation(this.getDepartureStation(), ctx);
        copy.setTargetStation(this.getTargetStation(), ctx);
        copy.setTravelledDistance(this.getTravelledDistance());
        copy.setArrivedTargetStation(this.isArrivedTargetStation());
        ctx.register(copy);
        return copy;
    }
}
