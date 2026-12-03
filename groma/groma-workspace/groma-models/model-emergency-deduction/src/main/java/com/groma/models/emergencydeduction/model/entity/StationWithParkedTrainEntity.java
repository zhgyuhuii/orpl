package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.IStationWithParkedTrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 车站与列车实体（方圆对象类型原名：车站与列车）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>车站（station，REF）</li>
 * <li>列车（train，REF）</li>
 * <li>离站是否允许（departureAllowed，BASE）</li>
 * <li>规定停站时长（prescribedStopDuration，BASE，单位 s）</li>
 * <li>实际到站时刻（actualArrivalTime，BASE）</li>
 * <li>实际离站时刻（actualDepartureTime，BASE）</li>
 * </ul>
 */
@Schema(
        title = "车站与列车",
        description = "方圆对象类型：车站与列车"
)
@GromaMeta(
        id = "c61960a6818045c3a9ba041ec986599e",
        zhName = "车站与列车",
        kind = "TYPE"
)
public class StationWithParkedTrainEntity extends BaseSimEntity implements StationWithParkedTrainReadOnly, IStationWithParkedTrainEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("d3f1e3f971154fa28081f301413e84aa", "车站", "station", "REF", "com.groma.models.emergencydeduction.model.entity.StationEntity", ""), new GromaMemberMeta("63688961e4594ed7a74a2f35486d1980", "列车", "train", "REF", "com.groma.models.emergencydeduction.model.entity.TrainEntity", ""), new GromaMemberMeta("36dd75d0fb06471b885488a448c5a601", "离站是否允许", "departureAllowed", "BASE", "boolean", ""), new GromaMemberMeta("30c4af05fdd443bba7d78a0f90025c3a", "规定停站时长", "prescribedStopDuration", "BASE", "long", "s"), new GromaMemberMeta("b12d3523e75a473883b7e45840637d59", "实际到站时刻", "actualArrivalTime", "BASE", "long", ""), new GromaMemberMeta("106777cbfcd549788bf70cfc81e817cc", "实际离站时刻", "actualDepartureTime", "BASE", "long", ""));

    /**
     * 车站（方圆对象成员原名：车站）
     */
    @Schema(
            title = "车站",
            description = "车站",
            example = "station_01"
    )
    @GromaMeta(
            id = "d3f1e3f971154fa28081f301413e84aa",
            zhName = "车站",
            kind = "FIELD"
    )
    private StationEntity station = null;

    /**
     * 列车（方圆对象成员原名：列车）
     */
    @Schema(
            title = "列车",
            description = "列车",
            example = "train_01"
    )
    @GromaMeta(
            id = "63688961e4594ed7a74a2f35486d1980",
            zhName = "列车",
            kind = "FIELD"
    )
    private TrainEntity train = null;

    /**
     * 离站是否允许（方圆属性成员原名：离站是否允许） 默认值：false
     */
    @Schema(
            title = "离站是否允许",
            description = "离站是否允许；默认值：false",
            example = "false"
    )
    @GromaMeta(
            id = "36dd75d0fb06471b885488a448c5a601",
            zhName = "离站是否允许",
            kind = "FIELD"
    )
    private boolean departureAllowed = false;

    /**
     * 规定停站时长（方圆属性成员原名：规定停站时长） 单位：s 默认值：30
     */
    @Schema(
            title = "规定停站时长",
            description = "规定停站时长；单位：s；默认值：30",
            example = "0"
    )
    @GromaMeta(
            id = "30c4af05fdd443bba7d78a0f90025c3a",
            zhName = "规定停站时长",
            kind = "FIELD",
            unit = "s"
    )
    private long prescribedStopDuration = 30L;

    /**
     * 实际到站时刻（方圆属性成员原名：实际到站时刻）
     */
    @Schema(
            title = "实际到站时刻",
            description = "实际到站时刻",
            example = "0"
    )
    @GromaMeta(
            id = "b12d3523e75a473883b7e45840637d59",
            zhName = "实际到站时刻",
            kind = "FIELD"
    )
    private long actualArrivalTime = 0L;

    /**
     * 实际离站时刻（方圆属性成员原名：实际离站时刻）
     */
    @Schema(
            title = "实际离站时刻",
            description = "实际离站时刻",
            example = "0"
    )
    @GromaMeta(
            id = "106777cbfcd549788bf70cfc81e817cc",
            zhName = "实际离站时刻",
            kind = "FIELD"
    )
    private long actualDepartureTime = 0L;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public StationWithParkedTrainEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "StationWithParkedTrain";
    }

    @Override
    public String getTypeZhName() {
        return "车站与列车";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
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
        markDirty(0);
        ctx.onMemberChanged(this, "d3f1e3f971154fa28081f301413e84aa", before, value);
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
        ctx.onMemberChanged(this, "63688961e4594ed7a74a2f35486d1980", before, value);
    }

    @Override
    public boolean isDepartureAllowed() {
        return this.departureAllowed;
    }

    /**
     * 写入离站是否允许并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setDepartureAllowed(boolean value, GromaWorldContext ctx) {
        if (this.departureAllowed == value) {
            return;
        }
        boolean before = this.departureAllowed;
        this.departureAllowed = value;
        markDirty(2);
        ctx.onMemberChanged(this, "36dd75d0fb06471b885488a448c5a601", before, value);
    }

    /**
     * 直接写入离站是否允许（不发事件；仅用于初始化与对象创建期）
     */
    public void setDepartureAllowed(boolean value) {
        this.departureAllowed = value;
    }

    @Override
    public long getPrescribedStopDuration() {
        return this.prescribedStopDuration;
    }

    /**
     * 写入规定停站时长并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setPrescribedStopDuration(long value, GromaWorldContext ctx) {
        if (this.prescribedStopDuration == value) {
            return;
        }
        long before = this.prescribedStopDuration;
        this.prescribedStopDuration = value;
        markDirty(3);
        ctx.onMemberChanged(this, "30c4af05fdd443bba7d78a0f90025c3a", before, value);
    }

    /**
     * 直接写入规定停站时长（不发事件；仅用于初始化与对象创建期）
     */
    public void setPrescribedStopDuration(long value) {
        this.prescribedStopDuration = value;
    }

    @Override
    public long getActualArrivalTime() {
        return this.actualArrivalTime;
    }

    /**
     * 写入实际到站时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setActualArrivalTime(long value, GromaWorldContext ctx) {
        if (this.actualArrivalTime == value) {
            return;
        }
        long before = this.actualArrivalTime;
        this.actualArrivalTime = value;
        markDirty(4);
        ctx.onMemberChanged(this, "b12d3523e75a473883b7e45840637d59", before, value);
    }

    /**
     * 直接写入实际到站时刻（不发事件；仅用于初始化与对象创建期）
     */
    public void setActualArrivalTime(long value) {
        this.actualArrivalTime = value;
    }

    @Override
    public long getActualDepartureTime() {
        return this.actualDepartureTime;
    }

    /**
     * 写入实际离站时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setActualDepartureTime(long value, GromaWorldContext ctx) {
        if (this.actualDepartureTime == value) {
            return;
        }
        long before = this.actualDepartureTime;
        this.actualDepartureTime = value;
        markDirty(5);
        ctx.onMemberChanged(this, "106777cbfcd549788bf70cfc81e817cc", before, value);
    }

    /**
     * 直接写入实际离站时刻（不发事件；仅用于初始化与对象创建期）
     */
    public void setActualDepartureTime(long value) {
        this.actualDepartureTime = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "d3f1e3f971154fa28081f301413e84aa" -> {
                return this.station;
            }
            case "63688961e4594ed7a74a2f35486d1980" -> {
                return this.train;
            }
            case "36dd75d0fb06471b885488a448c5a601" -> {
                return this.departureAllowed;
            }
            case "30c4af05fdd443bba7d78a0f90025c3a" -> {
                return this.prescribedStopDuration;
            }
            case "b12d3523e75a473883b7e45840637d59" -> {
                return this.actualArrivalTime;
            }
            case "106777cbfcd549788bf70cfc81e817cc" -> {
                return this.actualDepartureTime;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "d3f1e3f971154fa28081f301413e84aa" -> {
                this.setStation((StationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "63688961e4594ed7a74a2f35486d1980" -> {
                this.setTrain((TrainEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "36dd75d0fb06471b885488a448c5a601" -> {
                this.setDepartureAllowed(GromaValues.toBoolean(value), ctx);
            }
            case "30c4af05fdd443bba7d78a0f90025c3a" -> {
                this.setPrescribedStopDuration(GromaValues.toLong(value), ctx);
            }
            case "b12d3523e75a473883b7e45840637d59" -> {
                this.setActualArrivalTime(GromaValues.toLong(value), ctx);
            }
            case "106777cbfcd549788bf70cfc81e817cc" -> {
                this.setActualDepartureTime(GromaValues.toLong(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public StationWithParkedTrainEntity copy(GromaWorldContext ctx) {
        StationWithParkedTrainEntity copy = new StationWithParkedTrainEntity(ctx.nextInstanceId("StationWithParkedTrain"));
        copy.openCreation();
        copy.setStation(this.getStation(), ctx);
        copy.setTrain(this.getTrain(), ctx);
        copy.setDepartureAllowed(this.isDepartureAllowed());
        copy.setPrescribedStopDuration(this.getPrescribedStopDuration());
        copy.setActualArrivalTime(this.getActualArrivalTime());
        copy.setActualDepartureTime(this.getActualDepartureTime());
        ctx.register(copy);
        return copy;
    }
}
