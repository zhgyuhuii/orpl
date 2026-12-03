package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.ILineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.api.LineWithTrainReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 线路与列车实体（方圆对象类型原名：线路与列车）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>地铁线路（metroLine，REF）</li>
 * <li>列车（train，REF）</li>
 * <li>当前停靠关联（currentParkedRelation，REF）</li>
 * <li>当前线路里程（currentLineMileage，BASE）</li>
 * <li>当前行驶关联（currentRunningRelation，REF）</li>
 * <li>是否到达终点站（arriveTerminalStation，BASE）</li>
 * </ul>
 */
@Schema(
        title = "线路与列车",
        description = "方圆对象类型：线路与列车"
)
@GromaMeta(
        id = "0320b84f44344951a936220ffd518380",
        zhName = "线路与列车",
        kind = "TYPE"
)
public class LineWithTrainEntity extends BaseSimEntity implements LineWithTrainReadOnly, ILineWithTrainEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("5cf6e44ea63f4fa0bf8a641d3d3d5fb2", "地铁线路", "metroLine", "REF", "com.groma.models.emergencydeduction.model.entity.MetroLineEntity", ""), new GromaMemberMeta("990b31eaf79d4f0fb5374e853a9cc71a", "列车", "train", "REF", "com.groma.models.emergencydeduction.model.entity.TrainEntity", ""), new GromaMemberMeta("65f30cf119ac414a914feb1f62c6e24f", "当前停靠关联", "currentParkedRelation", "REF", "com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity", ""), new GromaMemberMeta("eae42b903f8e4bc49103aedc81220071", "当前线路里程", "currentLineMileage", "BASE", "double", ""), new GromaMemberMeta("1c105d82a38741498cf5bbebe1745f06", "当前行驶关联", "currentRunningRelation", "REF", "com.groma.models.emergencydeduction.model.entity.SectionWithTrain2Entity", ""), new GromaMemberMeta("e9548241557e44f3902139d38efa5578", "是否到达终点站", "arriveTerminalStation", "BASE", "boolean", ""));

    /**
     * 地铁线路（方圆对象成员原名：地铁线路）
     */
    @Schema(
            title = "地铁线路",
            description = "地铁线路",
            example = "metroLine_01"
    )
    @GromaMeta(
            id = "5cf6e44ea63f4fa0bf8a641d3d3d5fb2",
            zhName = "地铁线路",
            kind = "FIELD"
    )
    private MetroLineEntity metroLine = null;

    /**
     * 列车（方圆对象成员原名：列车）
     */
    @Schema(
            title = "列车",
            description = "列车",
            example = "train_01"
    )
    @GromaMeta(
            id = "990b31eaf79d4f0fb5374e853a9cc71a",
            zhName = "列车",
            kind = "FIELD"
    )
    private TrainEntity train = null;

    /**
     * 当前停靠关联（方圆对象成员原名：当前停靠关联）
     */
    @Schema(
            title = "当前停靠关联",
            description = "当前停靠关联",
            example = "currentParkedRelation_01"
    )
    @GromaMeta(
            id = "65f30cf119ac414a914feb1f62c6e24f",
            zhName = "当前停靠关联",
            kind = "FIELD"
    )
    private StationWithParkedTrainEntity currentParkedRelation = null;

    /**
     * 当前线路里程（方圆属性成员原名：当前线路里程）
     */
    @Schema(
            title = "当前线路里程",
            description = "当前线路里程",
            example = "0.0"
    )
    @GromaMeta(
            id = "eae42b903f8e4bc49103aedc81220071",
            zhName = "当前线路里程",
            kind = "FIELD"
    )
    private double currentLineMileage = 0.0D;

    /**
     * 当前行驶关联（方圆对象成员原名：当前行驶关联）
     */
    @Schema(
            title = "当前行驶关联",
            description = "当前行驶关联",
            example = "currentRunningRelation_01"
    )
    @GromaMeta(
            id = "1c105d82a38741498cf5bbebe1745f06",
            zhName = "当前行驶关联",
            kind = "FIELD"
    )
    private SectionWithTrain2Entity currentRunningRelation = null;

    /**
     * 是否到达终点站（方圆属性成员原名：是否到达终点站） 默认值：false
     */
    @Schema(
            title = "是否到达终点站",
            description = "是否到达终点站；默认值：false",
            example = "false"
    )
    @GromaMeta(
            id = "e9548241557e44f3902139d38efa5578",
            zhName = "是否到达终点站",
            kind = "FIELD"
    )
    private boolean arriveTerminalStation = false;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public LineWithTrainEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "LineWithTrain";
    }

    @Override
    public String getTypeZhName() {
        return "线路与列车";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public MetroLineEntity getMetroLine() {
        return this.metroLine;
    }

    /**
     * 写入地铁线路并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setMetroLine(MetroLineEntity value, GromaWorldContext ctx) {
        if (this.metroLine == value) {
            return;
        }
        MetroLineEntity before = this.metroLine;
        this.metroLine = value;
        markDirty(0);
        ctx.onMemberChanged(this, "5cf6e44ea63f4fa0bf8a641d3d3d5fb2", before, value);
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
        ctx.onMemberChanged(this, "990b31eaf79d4f0fb5374e853a9cc71a", before, value);
    }

    @Override
    public StationWithParkedTrainEntity getCurrentParkedRelation() {
        return this.currentParkedRelation;
    }

    /**
     * 写入当前停靠关联并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCurrentParkedRelation(StationWithParkedTrainEntity value,
            GromaWorldContext ctx) {
        if (this.currentParkedRelation == value) {
            return;
        }
        StationWithParkedTrainEntity before = this.currentParkedRelation;
        this.currentParkedRelation = value;
        markDirty(2);
        ctx.onMemberChanged(this, "65f30cf119ac414a914feb1f62c6e24f", before, value);
    }

    @Override
    public double getCurrentLineMileage() {
        return this.currentLineMileage;
    }

    /**
     * 写入当前线路里程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCurrentLineMileage(double value, GromaWorldContext ctx) {
        if (this.currentLineMileage == value) {
            return;
        }
        double before = this.currentLineMileage;
        this.currentLineMileage = value;
        markDirty(3);
        ctx.onMemberChanged(this, "eae42b903f8e4bc49103aedc81220071", before, value);
    }

    /**
     * 直接写入当前线路里程（不发事件；仅用于初始化与对象创建期）
     */
    public void setCurrentLineMileage(double value) {
        this.currentLineMileage = value;
    }

    @Override
    public SectionWithTrain2Entity getCurrentRunningRelation() {
        return this.currentRunningRelation;
    }

    /**
     * 写入当前行驶关联并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCurrentRunningRelation(SectionWithTrain2Entity value, GromaWorldContext ctx) {
        if (this.currentRunningRelation == value) {
            return;
        }
        SectionWithTrain2Entity before = this.currentRunningRelation;
        this.currentRunningRelation = value;
        markDirty(4);
        ctx.onMemberChanged(this, "1c105d82a38741498cf5bbebe1745f06", before, value);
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
        markDirty(5);
        ctx.onMemberChanged(this, "e9548241557e44f3902139d38efa5578", before, value);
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
            case "5cf6e44ea63f4fa0bf8a641d3d3d5fb2" -> {
                return this.metroLine;
            }
            case "990b31eaf79d4f0fb5374e853a9cc71a" -> {
                return this.train;
            }
            case "65f30cf119ac414a914feb1f62c6e24f" -> {
                return this.currentParkedRelation;
            }
            case "eae42b903f8e4bc49103aedc81220071" -> {
                return this.currentLineMileage;
            }
            case "1c105d82a38741498cf5bbebe1745f06" -> {
                return this.currentRunningRelation;
            }
            case "e9548241557e44f3902139d38efa5578" -> {
                return this.arriveTerminalStation;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "5cf6e44ea63f4fa0bf8a641d3d3d5fb2" -> {
                this.setMetroLine((MetroLineEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "990b31eaf79d4f0fb5374e853a9cc71a" -> {
                this.setTrain((TrainEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "65f30cf119ac414a914feb1f62c6e24f" -> {
                this.setCurrentParkedRelation((StationWithParkedTrainEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "eae42b903f8e4bc49103aedc81220071" -> {
                this.setCurrentLineMileage(GromaValues.toDouble(value), ctx);
            }
            case "1c105d82a38741498cf5bbebe1745f06" -> {
                this.setCurrentRunningRelation((SectionWithTrain2Entity) GromaValues.decode(value, ctx), ctx);
            }
            case "e9548241557e44f3902139d38efa5578" -> {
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
    public LineWithTrainEntity copy(GromaWorldContext ctx) {
        LineWithTrainEntity copy = new LineWithTrainEntity(ctx.nextInstanceId("LineWithTrain"));
        copy.openCreation();
        copy.setMetroLine(this.getMetroLine(), ctx);
        copy.setTrain(this.getTrain(), ctx);
        copy.setCurrentParkedRelation(this.getCurrentParkedRelation(), ctx);
        copy.setCurrentLineMileage(this.getCurrentLineMileage());
        copy.setCurrentRunningRelation(this.getCurrentRunningRelation(), ctx);
        copy.setArriveTerminalStation(this.isArriveTerminalStation());
        ctx.register(copy);
        return copy;
    }
}
