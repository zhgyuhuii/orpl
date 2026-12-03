package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.IStationYuYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.api.StationYuYiDongShuiBengReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 车站与移动水泵实体（方圆对象类型原名：车站与移动水泵）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>车站（station，REF）</li>
 * <li>移动水泵（yiDongShuiBeng，REF）</li>
 * </ul>
 */
@Schema(
        title = "车站与移动水泵",
        description = "方圆对象类型：车站与移动水泵"
)
@GromaMeta(
        id = "6d768fbe4af64230870d4be3b2a2c2f2",
        zhName = "车站与移动水泵",
        kind = "TYPE"
)
public class StationYuYiDongShuiBengEntity extends BaseSimEntity implements StationYuYiDongShuiBengReadOnly, IStationYuYiDongShuiBengEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("d379593ee21c45e183d4424d4aaf10ec", "车站", "station", "REF", "com.groma.models.emergencydeduction.model.entity.StationEntity", ""), new GromaMemberMeta("fdc428bdd1db43f99264852e4396b0cd", "移动水泵", "yiDongShuiBeng", "REF", "com.groma.models.emergencydeduction.model.entity.YiDongShuiBengEntity", ""));

    /**
     * 车站（方圆对象成员原名：车站）
     */
    @Schema(
            title = "车站",
            description = "车站",
            example = "station_01"
    )
    @GromaMeta(
            id = "d379593ee21c45e183d4424d4aaf10ec",
            zhName = "车站",
            kind = "FIELD"
    )
    private StationEntity station = null;

    /**
     * 移动水泵（方圆对象成员原名：移动水泵）
     */
    @Schema(
            title = "移动水泵",
            description = "移动水泵",
            example = "yiDongShuiBeng_01"
    )
    @GromaMeta(
            id = "fdc428bdd1db43f99264852e4396b0cd",
            zhName = "移动水泵",
            kind = "FIELD"
    )
    private YiDongShuiBengEntity yiDongShuiBeng = null;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public StationYuYiDongShuiBengEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "StationYuYiDongShuiBeng";
    }

    @Override
    public String getTypeZhName() {
        return "车站与移动水泵";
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
        ctx.onMemberChanged(this, "d379593ee21c45e183d4424d4aaf10ec", before, value);
    }

    @Override
    public YiDongShuiBengEntity getYiDongShuiBeng() {
        return this.yiDongShuiBeng;
    }

    /**
     * 写入移动水泵并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setYiDongShuiBeng(YiDongShuiBengEntity value, GromaWorldContext ctx) {
        if (this.yiDongShuiBeng == value) {
            return;
        }
        YiDongShuiBengEntity before = this.yiDongShuiBeng;
        this.yiDongShuiBeng = value;
        markDirty(1);
        ctx.onMemberChanged(this, "fdc428bdd1db43f99264852e4396b0cd", before, value);
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "d379593ee21c45e183d4424d4aaf10ec" -> {
                return this.station;
            }
            case "fdc428bdd1db43f99264852e4396b0cd" -> {
                return this.yiDongShuiBeng;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "d379593ee21c45e183d4424d4aaf10ec" -> {
                this.setStation((StationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "fdc428bdd1db43f99264852e4396b0cd" -> {
                this.setYiDongShuiBeng((YiDongShuiBengEntity) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public StationYuYiDongShuiBengEntity copy(GromaWorldContext ctx) {
        StationYuYiDongShuiBengEntity copy = new StationYuYiDongShuiBengEntity(ctx.nextInstanceId("StationYuYiDongShuiBeng"));
        copy.openCreation();
        copy.setStation(this.getStation(), ctx);
        copy.setYiDongShuiBeng(this.getYiDongShuiBeng(), ctx);
        ctx.register(copy);
        return copy;
    }
}
