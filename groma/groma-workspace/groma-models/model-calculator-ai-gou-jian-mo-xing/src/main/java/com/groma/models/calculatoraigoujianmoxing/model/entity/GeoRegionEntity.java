package com.groma.models.calculatoraigoujianmoxing.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.container.ObservableEntityList;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.entity.api.GeoRegionReadOnly;
import com.groma.models.calculatoraigoujianmoxing.model.entity.api.IGeoRegionEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * 地理区域实体（方圆对象类型原名：地理区域）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>坐标组（coordinateGroup，LIST）</li>
 * </ul>
 */
@Schema(
        title = "地理区域",
        description = "方圆对象类型：地理区域"
)
@GromaMeta(
        id = "6a9f3429d638424c85ed1b7eb01d81b8",
        zhName = "地理区域",
        kind = "TYPE"
)
public class GeoRegionEntity extends BaseSimEntity implements GeoRegionReadOnly, IGeoRegionEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("9a2ff5616c184ce68b0c3c5eb5480da5", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.calculatoraigoujianmoxing.model.entity.GeoPointEntity>", ""));

    /**
     * 坐标组（方圆属性成员原名：坐标组）
     */
    @Schema(
            title = "坐标组",
            description = "坐标组",
            example = "[]"
    )
    @GromaMeta(
            id = "9a2ff5616c184ce68b0c3c5eb5480da5",
            zhName = "坐标组",
            kind = "FIELD"
    )
    private List<GeoPointEntity> coordinateGroup = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public GeoRegionEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "GeoRegion";
    }

    @Override
    public String getTypeZhName() {
        return "地理区域";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public List<GeoPointEntity> getCoordinateGroup() {
        return this.coordinateGroup;
    }

    /**
     * 写入坐标组并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCoordinateGroup(List<GeoPointEntity> value, GromaWorldContext ctx) {
        if (this.coordinateGroup == value) {
            return;
        }
        List<GeoPointEntity> before = this.coordinateGroup;
        this.coordinateGroup = ObservableEntityList.observed(value, ctx.collectionSink(this, "9a2ff5616c184ce68b0c3c5eb5480da5"));
        markDirty(0);
        ctx.onMemberChanged(this, "9a2ff5616c184ce68b0c3c5eb5480da5", before, value);
    }

    /**
     * 直接写入坐标组（不发事件；仅用于初始化与对象创建期）
     */
    public void setCoordinateGroup(List<GeoPointEntity> value) {
        this.coordinateGroup = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "9a2ff5616c184ce68b0c3c5eb5480da5" -> {
                return this.coordinateGroup;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "9a2ff5616c184ce68b0c3c5eb5480da5" -> {
                this.setCoordinateGroup((List<GeoPointEntity>) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public GeoRegionEntity copy(GromaWorldContext ctx) {
        GeoRegionEntity copy = new GeoRegionEntity(ctx.nextInstanceId("GeoRegion"));
        copy.openCreation();
        copy.setCoordinateGroup(this.getCoordinateGroup());
        ctx.register(copy);
        return copy;
    }
}
