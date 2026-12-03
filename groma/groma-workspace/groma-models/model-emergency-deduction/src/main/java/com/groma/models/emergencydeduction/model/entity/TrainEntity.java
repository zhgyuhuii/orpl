package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.ITrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.TrainReadOnly;
import com.groma.models.emergencydeduction.model.enums.TrainStateEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 列车实体（方圆对象类型原名：列车）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>当前速度（currentSpeed，BASE，单位 m/min）</li>
 * <li>迫停时刻（forcedStopTime，BASE，单位 s）</li>
 * <li>初始位置（initialPosition，REF）</li>
 * <li>名称（name，BASE）</li>
 * <li>列车状态（trainState，ENUM）</li>
 * <li>方向（direction，BASE）</li>
 * <li>当前位置（currentPosition，REF）</li>
 * <li>行驶速度（travelSpeed，BASE，单位 m/min）</li>
 * <li>当前线路（currentLine，REF）</li>
 * <li>是否到达终点站（arriveTerminalStation，BASE）</li>
 * </ul>
 */
@Schema(
        title = "列车",
        description = "方圆对象类型：列车"
)
@GromaMeta(
        id = "blmgbWSWp2tl8mLS8Hl",
        zhName = "列车",
        kind = "TYPE"
)
public class TrainEntity extends BaseSimEntity implements TrainReadOnly, ITrainEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("3prHdGvB6aAt0Cvk9wm", "当前速度", "currentSpeed", "BASE", "double", "m/min"), new GromaMemberMeta("kd3sk7nJKFa0v0BR14B", "迫停时刻", "forcedStopTime", "BASE", "double", "s"), new GromaMemberMeta("D2k0ww0Q9kloCMpEP8y", "初始位置", "initialPosition", "REF", "com.groma.models.emergencydeduction.model.entity.GeoPointEntity", ""), new GromaMemberMeta("4FHO6noSbBIAfULGvqW", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("d2r495OGTOTyZUr3Mdr", "列车状态", "trainState", "ENUM", "com.groma.models.emergencydeduction.model.enums.TrainStateEnum", ""), new GromaMemberMeta("pJUCOlvX09mjxyWQXS3", "方向", "direction", "BASE", "double", ""), new GromaMemberMeta("9f398111defe442eb5ba67916bc4b816", "当前位置", "currentPosition", "REF", "com.groma.models.emergencydeduction.model.entity.GeoPointEntity", ""), new GromaMemberMeta("edd5a4becbb246d0b27573281fe505b1", "行驶速度", "travelSpeed", "BASE", "double", "m/min"), new GromaMemberMeta("0c63d29c9abb4879b9d7d00451bf1729", "当前线路", "currentLine", "REF", "com.groma.models.emergencydeduction.model.entity.MetroLineEntity", ""), new GromaMemberMeta("13ea344fea704ca2b85b6f69eee25fde", "是否到达终点站", "arriveTerminalStation", "BASE", "boolean", ""));

    /**
     * 当前速度（方圆属性成员原名：当前速度） 单位：m/min 默认值：0
     */
    @Schema(
            title = "当前速度",
            description = "当前速度；单位：m/min；默认值：0",
            example = "0.0"
    )
    @GromaMeta(
            id = "3prHdGvB6aAt0Cvk9wm",
            zhName = "当前速度",
            kind = "FIELD",
            unit = "m/min"
    )
    private double currentSpeed = 0.0D;

    /**
     * 迫停时刻（方圆属性成员原名：迫停时刻） 单位：s
     */
    @Schema(
            title = "迫停时刻",
            description = "迫停时刻；单位：s",
            example = "0.0"
    )
    @GromaMeta(
            id = "kd3sk7nJKFa0v0BR14B",
            zhName = "迫停时刻",
            kind = "FIELD",
            unit = "s"
    )
    private double forcedStopTime = 0.0D;

    /**
     * 初始位置（方圆对象成员原名：初始位置）
     */
    @Schema(
            title = "初始位置",
            description = "初始位置",
            example = "initialPosition_01"
    )
    @GromaMeta(
            id = "D2k0ww0Q9kloCMpEP8y",
            zhName = "初始位置",
            kind = "FIELD"
    )
    private GeoPointEntity initialPosition = null;

    /**
     * 名称（方圆属性成员原名：名称）
     */
    @Schema(
            title = "名称",
            description = "名称",
            example = "name"
    )
    @GromaMeta(
            id = "4FHO6noSbBIAfULGvqW",
            zhName = "名称",
            kind = "FIELD"
    )
    private String name = "";

    /**
     * 列车状态（方圆状态成员原名：列车状态） 初始状态：待进入
     */
    @Schema(
            title = "列车状态",
            description = "列车状态；初始状态：待进入",
            example = "待进入"
    )
    @GromaMeta(
            id = "d2r495OGTOTyZUr3Mdr",
            zhName = "列车状态",
            kind = "FIELD",
            initState = "待进入"
    )
    private TrainStateEnum trainState = TrainStateEnum.PENDING_ENTRY;

    /**
     * 方向（方圆属性成员原名：方向）
     */
    @Schema(
            title = "方向",
            description = "方向",
            example = "0.0"
    )
    @GromaMeta(
            id = "pJUCOlvX09mjxyWQXS3",
            zhName = "方向",
            kind = "FIELD"
    )
    private double direction = 0.0D;

    /**
     * 当前位置（方圆对象成员原名：当前位置）
     */
    @Schema(
            title = "当前位置",
            description = "当前位置",
            example = "currentPosition_01"
    )
    @GromaMeta(
            id = "9f398111defe442eb5ba67916bc4b816",
            zhName = "当前位置",
            kind = "FIELD"
    )
    private GeoPointEntity currentPosition = null;

    /**
     * 行驶速度（方圆属性成员原名：行驶速度） 单位：m/min
     */
    @Schema(
            title = "行驶速度",
            description = "行驶速度；单位：m/min",
            example = "0.0"
    )
    @GromaMeta(
            id = "edd5a4becbb246d0b27573281fe505b1",
            zhName = "行驶速度",
            kind = "FIELD",
            unit = "m/min"
    )
    private double travelSpeed = 0.0D;

    /**
     * 当前线路（方圆对象成员原名：当前线路）
     */
    @Schema(
            title = "当前线路",
            description = "当前线路",
            example = "currentLine_01"
    )
    @GromaMeta(
            id = "0c63d29c9abb4879b9d7d00451bf1729",
            zhName = "当前线路",
            kind = "FIELD"
    )
    private MetroLineEntity currentLine = null;

    /**
     * 是否到达终点站（方圆属性成员原名：是否到达终点站） 默认值：false
     */
    @Schema(
            title = "是否到达终点站",
            description = "是否到达终点站；默认值：false",
            example = "false"
    )
    @GromaMeta(
            id = "13ea344fea704ca2b85b6f69eee25fde",
            zhName = "是否到达终点站",
            kind = "FIELD"
    )
    private boolean arriveTerminalStation = false;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public TrainEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "Train";
    }

    @Override
    public String getTypeZhName() {
        return "列车";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public double getCurrentSpeed() {
        return this.currentSpeed;
    }

    /**
     * 写入当前速度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCurrentSpeed(double value, GromaWorldContext ctx) {
        if (this.currentSpeed == value) {
            return;
        }
        double before = this.currentSpeed;
        this.currentSpeed = value;
        markDirty(0);
        ctx.onMemberChanged(this, "3prHdGvB6aAt0Cvk9wm", before, value);
    }

    /**
     * 直接写入当前速度（不发事件；仅用于初始化与对象创建期）
     */
    public void setCurrentSpeed(double value) {
        this.currentSpeed = value;
    }

    @Override
    public double getForcedStopTime() {
        return this.forcedStopTime;
    }

    /**
     * 写入迫停时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setForcedStopTime(double value, GromaWorldContext ctx) {
        if (this.forcedStopTime == value) {
            return;
        }
        double before = this.forcedStopTime;
        this.forcedStopTime = value;
        markDirty(1);
        ctx.onMemberChanged(this, "kd3sk7nJKFa0v0BR14B", before, value);
    }

    /**
     * 直接写入迫停时刻（不发事件；仅用于初始化与对象创建期）
     */
    public void setForcedStopTime(double value) {
        this.forcedStopTime = value;
    }

    @Override
    public GeoPointEntity getInitialPosition() {
        return this.initialPosition;
    }

    /**
     * 写入初始位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setInitialPosition(GeoPointEntity value, GromaWorldContext ctx) {
        if (this.initialPosition == value) {
            return;
        }
        GeoPointEntity before = this.initialPosition;
        this.initialPosition = value;
        markDirty(2);
        ctx.onMemberChanged(this, "D2k0ww0Q9kloCMpEP8y", before, value);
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
        markDirty(3);
        ctx.onMemberChanged(this, "4FHO6noSbBIAfULGvqW", before, value);
    }

    /**
     * 直接写入名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setName(String value) {
        this.name = value;
    }

    @Override
    public TrainStateEnum getTrainState() {
        return this.trainState;
    }

    /**
     * 写入列车状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setTrainState(TrainStateEnum value, GromaWorldContext ctx) {
        if (this.trainState == value) {
            return;
        }
        TrainStateEnum before = this.trainState;
        this.trainState = value;
        markDirty(4);
        ctx.onMemberChanged(this, "d2r495OGTOTyZUr3Mdr", before, value);
    }

    /**
     * 直接写入列车状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setTrainState(TrainStateEnum value) {
        this.trainState = value;
    }

    @Override
    public double getDirection() {
        return this.direction;
    }

    /**
     * 写入方向并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setDirection(double value, GromaWorldContext ctx) {
        if (this.direction == value) {
            return;
        }
        double before = this.direction;
        this.direction = value;
        markDirty(5);
        ctx.onMemberChanged(this, "pJUCOlvX09mjxyWQXS3", before, value);
    }

    /**
     * 直接写入方向（不发事件；仅用于初始化与对象创建期）
     */
    public void setDirection(double value) {
        this.direction = value;
    }

    @Override
    public GeoPointEntity getCurrentPosition() {
        return this.currentPosition;
    }

    /**
     * 写入当前位置并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCurrentPosition(GeoPointEntity value, GromaWorldContext ctx) {
        if (this.currentPosition == value) {
            return;
        }
        GeoPointEntity before = this.currentPosition;
        this.currentPosition = value;
        markDirty(6);
        ctx.onMemberChanged(this, "9f398111defe442eb5ba67916bc4b816", before, value);
    }

    @Override
    public double getTravelSpeed() {
        return this.travelSpeed;
    }

    /**
     * 写入行驶速度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setTravelSpeed(double value, GromaWorldContext ctx) {
        if (this.travelSpeed == value) {
            return;
        }
        double before = this.travelSpeed;
        this.travelSpeed = value;
        markDirty(7);
        ctx.onMemberChanged(this, "edd5a4becbb246d0b27573281fe505b1", before, value);
    }

    /**
     * 直接写入行驶速度（不发事件；仅用于初始化与对象创建期）
     */
    public void setTravelSpeed(double value) {
        this.travelSpeed = value;
    }

    @Override
    public MetroLineEntity getCurrentLine() {
        return this.currentLine;
    }

    /**
     * 写入当前线路并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCurrentLine(MetroLineEntity value, GromaWorldContext ctx) {
        if (this.currentLine == value) {
            return;
        }
        MetroLineEntity before = this.currentLine;
        this.currentLine = value;
        markDirty(8);
        ctx.onMemberChanged(this, "0c63d29c9abb4879b9d7d00451bf1729", before, value);
    }

    @Override
    public boolean isArriveTerminalStation() {
        return this.arriveTerminalStation;
    }

    /**
     * 写入是否到达终点站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setArriveTerminalStation(boolean value, GromaWorldContext ctx) {
        if (this.arriveTerminalStation == value) {
            return;
        }
        boolean before = this.arriveTerminalStation;
        this.arriveTerminalStation = value;
        markDirty(9);
        ctx.onMemberChanged(this, "13ea344fea704ca2b85b6f69eee25fde", before, value);
    }

    /**
     * 直接写入是否到达终点站（不发事件；仅用于初始化与对象创建期）
     */
    public void setArriveTerminalStation(boolean value) {
        this.arriveTerminalStation = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "3prHdGvB6aAt0Cvk9wm" -> {
                return this.currentSpeed;
            }
            case "kd3sk7nJKFa0v0BR14B" -> {
                return this.forcedStopTime;
            }
            case "D2k0ww0Q9kloCMpEP8y" -> {
                return this.initialPosition;
            }
            case "4FHO6noSbBIAfULGvqW" -> {
                return this.name;
            }
            case "d2r495OGTOTyZUr3Mdr" -> {
                return this.trainState;
            }
            case "pJUCOlvX09mjxyWQXS3" -> {
                return this.direction;
            }
            case "9f398111defe442eb5ba67916bc4b816" -> {
                return this.currentPosition;
            }
            case "edd5a4becbb246d0b27573281fe505b1" -> {
                return this.travelSpeed;
            }
            case "0c63d29c9abb4879b9d7d00451bf1729" -> {
                return this.currentLine;
            }
            case "13ea344fea704ca2b85b6f69eee25fde" -> {
                return this.arriveTerminalStation;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "3prHdGvB6aAt0Cvk9wm" -> {
                this.setCurrentSpeed(GromaValues.toDouble(value), ctx);
            }
            case "kd3sk7nJKFa0v0BR14B" -> {
                this.setForcedStopTime(GromaValues.toDouble(value), ctx);
            }
            case "D2k0ww0Q9kloCMpEP8y" -> {
                this.setInitialPosition((GeoPointEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "4FHO6noSbBIAfULGvqW" -> {
                this.setName(GromaValues.toText(value), ctx);
            }
            case "d2r495OGTOTyZUr3Mdr" -> {
                this.setTrainState(value == null ? null : GromaValues.toEnum(TrainStateEnum.class, value), ctx);
            }
            case "pJUCOlvX09mjxyWQXS3" -> {
                this.setDirection(GromaValues.toDouble(value), ctx);
            }
            case "9f398111defe442eb5ba67916bc4b816" -> {
                this.setCurrentPosition((GeoPointEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "edd5a4becbb246d0b27573281fe505b1" -> {
                this.setTravelSpeed(GromaValues.toDouble(value), ctx);
            }
            case "0c63d29c9abb4879b9d7d00451bf1729" -> {
                this.setCurrentLine((MetroLineEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "13ea344fea704ca2b85b6f69eee25fde" -> {
                this.setArriveTerminalStation(GromaValues.toBoolean(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public TrainEntity copy(GromaWorldContext ctx) {
        TrainEntity copy = new TrainEntity(ctx.nextInstanceId("Train"));
        copy.openCreation();
        copy.setCurrentSpeed(this.getCurrentSpeed());
        copy.setForcedStopTime(this.getForcedStopTime());
        copy.setInitialPosition(this.getInitialPosition(), ctx);
        copy.setName(this.getName());
        copy.setTrainState(this.getTrainState());
        copy.setDirection(this.getDirection());
        copy.setCurrentPosition(this.getCurrentPosition(), ctx);
        copy.setTravelSpeed(this.getTravelSpeed());
        copy.setCurrentLine(this.getCurrentLine(), ctx);
        copy.setArriveTerminalStation(this.isArriveTerminalStation());
        ctx.register(copy);
        return copy;
    }
}
