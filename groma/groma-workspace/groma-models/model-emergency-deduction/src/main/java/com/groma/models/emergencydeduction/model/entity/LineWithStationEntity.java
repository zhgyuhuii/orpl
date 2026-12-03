package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.ILineWithStationEntity;
import com.groma.models.emergencydeduction.model.entity.api.LineWithStationReadOnly;
import com.groma.models.emergencydeduction.model.enums.ZhanDianJiaoSeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 线路与车站实体（方圆对象类型原名：线路与车站）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>地铁线路（metroLine，REF）</li>
 * <li>车站（station，REF）</li>
 * <li>线路里程（lineMileage，BASE，单位 m）</li>
 * <li>站点序号（stationLevel，BASE）</li>
 * <li>站点角色（zhanDianJiaoSe，ENUM）</li>
 * </ul>
 */
@Schema(
        title = "线路与车站",
        description = "方圆对象类型：线路与车站"
)
@GromaMeta(
        id = "aa1646b4532d42a59dfd3a91ffcc88e1",
        zhName = "线路与车站",
        kind = "TYPE"
)
public class LineWithStationEntity extends BaseSimEntity implements LineWithStationReadOnly, ILineWithStationEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("78c2e165909449a293222c214a158d80", "地铁线路", "metroLine", "REF", "com.groma.models.emergencydeduction.model.entity.MetroLineEntity", ""), new GromaMemberMeta("c89b91c3bd61450e98b457f099337c21", "车站", "station", "REF", "com.groma.models.emergencydeduction.model.entity.StationEntity", ""), new GromaMemberMeta("2100623db08b49d69e4a1fdfd4392b03", "线路里程", "lineMileage", "BASE", "double", "m"), new GromaMemberMeta("d15ac3571e1a4db4a7dc79582b51f52d", "站点序号", "stationLevel", "BASE", "long", ""), new GromaMemberMeta("a4807f29cb7343e8880c7637533fc874", "站点角色", "zhanDianJiaoSe", "ENUM", "com.groma.models.emergencydeduction.model.enums.ZhanDianJiaoSeEnum", ""));

    /**
     * 地铁线路（方圆对象成员原名：地铁线路）
     */
    @Schema(
            title = "地铁线路",
            description = "地铁线路",
            example = "metroLine_01"
    )
    @GromaMeta(
            id = "78c2e165909449a293222c214a158d80",
            zhName = "地铁线路",
            kind = "FIELD"
    )
    private MetroLineEntity metroLine = null;

    /**
     * 车站（方圆对象成员原名：车站）
     */
    @Schema(
            title = "车站",
            description = "车站",
            example = "station_01"
    )
    @GromaMeta(
            id = "c89b91c3bd61450e98b457f099337c21",
            zhName = "车站",
            kind = "FIELD"
    )
    private StationEntity station = null;

    /**
     * 线路里程（方圆属性成员原名：线路里程） 单位：m
     */
    @Schema(
            title = "线路里程",
            description = "线路里程；单位：m",
            example = "0.0"
    )
    @GromaMeta(
            id = "2100623db08b49d69e4a1fdfd4392b03",
            zhName = "线路里程",
            kind = "FIELD",
            unit = "m"
    )
    private double lineMileage = 0.0D;

    /**
     * 站点序号（方圆属性成员原名：站点序号）
     */
    @Schema(
            title = "站点序号",
            description = "站点序号",
            example = "0"
    )
    @GromaMeta(
            id = "d15ac3571e1a4db4a7dc79582b51f52d",
            zhName = "站点序号",
            kind = "FIELD"
    )
    private long stationLevel = 0L;

    /**
     * 站点角色（方圆状态成员原名：站点角色） 默认值：中间站 初始状态：中间站
     */
    @Schema(
            title = "站点角色",
            description = "站点角色；默认值：中间站；初始状态：中间站",
            example = "中间站"
    )
    @GromaMeta(
            id = "a4807f29cb7343e8880c7637533fc874",
            zhName = "站点角色",
            kind = "FIELD",
            initState = "中间站"
    )
    private ZhanDianJiaoSeEnum zhanDianJiaoSe = ZhanDianJiaoSeEnum.INTERMEDIATE_STATION;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public LineWithStationEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "LineWithStation";
    }

    @Override
    public String getTypeZhName() {
        return "线路与车站";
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
        ctx.onMemberChanged(this, "78c2e165909449a293222c214a158d80", before, value);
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
        ctx.onMemberChanged(this, "c89b91c3bd61450e98b457f099337c21", before, value);
    }

    @Override
    public double getLineMileage() {
        return this.lineMileage;
    }

    /**
     * 写入线路里程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setLineMileage(double value, GromaWorldContext ctx) {
        if (this.lineMileage == value) {
            return;
        }
        double before = this.lineMileage;
        this.lineMileage = value;
        markDirty(2);
        ctx.onMemberChanged(this, "2100623db08b49d69e4a1fdfd4392b03", before, value);
    }

    /**
     * 直接写入线路里程（不发事件；仅用于初始化与对象创建期）
     */
    public void setLineMileage(double value) {
        this.lineMileage = value;
    }

    @Override
    public long getStationLevel() {
        return this.stationLevel;
    }

    /**
     * 写入站点序号并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setStationLevel(long value, GromaWorldContext ctx) {
        if (this.stationLevel == value) {
            return;
        }
        long before = this.stationLevel;
        this.stationLevel = value;
        markDirty(3);
        ctx.onMemberChanged(this, "d15ac3571e1a4db4a7dc79582b51f52d", before, value);
    }

    /**
     * 直接写入站点序号（不发事件；仅用于初始化与对象创建期）
     */
    public void setStationLevel(long value) {
        this.stationLevel = value;
    }

    @Override
    public ZhanDianJiaoSeEnum getZhanDianJiaoSe() {
        return this.zhanDianJiaoSe;
    }

    /**
     * 写入站点角色并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setZhanDianJiaoSe(ZhanDianJiaoSeEnum value, GromaWorldContext ctx) {
        if (this.zhanDianJiaoSe == value) {
            return;
        }
        ZhanDianJiaoSeEnum before = this.zhanDianJiaoSe;
        this.zhanDianJiaoSe = value;
        markDirty(4);
        ctx.onMemberChanged(this, "a4807f29cb7343e8880c7637533fc874", before, value);
    }

    /**
     * 直接写入站点角色（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhanDianJiaoSe(ZhanDianJiaoSeEnum value) {
        this.zhanDianJiaoSe = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "78c2e165909449a293222c214a158d80" -> {
                return this.metroLine;
            }
            case "c89b91c3bd61450e98b457f099337c21" -> {
                return this.station;
            }
            case "2100623db08b49d69e4a1fdfd4392b03" -> {
                return this.lineMileage;
            }
            case "d15ac3571e1a4db4a7dc79582b51f52d" -> {
                return this.stationLevel;
            }
            case "a4807f29cb7343e8880c7637533fc874" -> {
                return this.zhanDianJiaoSe;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "78c2e165909449a293222c214a158d80" -> {
                this.setMetroLine((MetroLineEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "c89b91c3bd61450e98b457f099337c21" -> {
                this.setStation((StationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "2100623db08b49d69e4a1fdfd4392b03" -> {
                this.setLineMileage(GromaValues.toDouble(value), ctx);
            }
            case "d15ac3571e1a4db4a7dc79582b51f52d" -> {
                this.setStationLevel(GromaValues.toLong(value), ctx);
            }
            case "a4807f29cb7343e8880c7637533fc874" -> {
                this.setZhanDianJiaoSe(value == null ? null : GromaValues.toEnum(ZhanDianJiaoSeEnum.class, value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public LineWithStationEntity copy(GromaWorldContext ctx) {
        LineWithStationEntity copy = new LineWithStationEntity(ctx.nextInstanceId("LineWithStation"));
        copy.openCreation();
        copy.setMetroLine(this.getMetroLine(), ctx);
        copy.setStation(this.getStation(), ctx);
        copy.setLineMileage(this.getLineMileage());
        copy.setStationLevel(this.getStationLevel());
        copy.setZhanDianJiaoSe(this.getZhanDianJiaoSe());
        ctx.register(copy);
        return copy;
    }
}
