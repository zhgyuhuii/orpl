package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.AreaDianReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 区域点实体（方圆对象类型原名：区域点；继承自 地图展示对象）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>区域名称（areaName，BASE）</li>
 * <li>区域点名称（areaDianName，BASE）</li>
 * <li>经度（longitude，BASE）</li>
 * <li>纬度（latitude，BASE）</li>
 * <li>高度（height，BASE）</li>
 * <li>计划标识（plannedIdentifier，BASE）</li>
 * <li>所属航线标识（suoShuHangXianIdentifier，BASE）</li>
 * <li>所属单元标识（suoShuDanYuanIdentifier，BASE）</li>
 * </ul>
 */
@Schema(
        title = "区域点",
        description = "方圆对象类型：区域点"
)
@GromaMeta(
        id = "4ajtHVEE0Fmo8J0H3sp",
        zhName = "区域点",
        kind = "TYPE"
)
public class AreaDianEntity extends DiTuZhanShiObjectEntity implements AreaDianReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("BJaGl6JXifaNz8n6wPO", "区域名称", "areaName", "BASE", "java.lang.String", ""), new GromaMemberMeta("0QJoX4Ll2aQM2ggHRkC", "区域点名称", "areaDianName", "BASE", "java.lang.String", ""), new GromaMemberMeta("vm9gVZIMwzKWPhBx2oH", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("loF99iUeyFJi3A28nku", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("XJLpvC6kJWQs1rYvJch", "高度", "height", "BASE", "java.lang.String", ""), new GromaMemberMeta("j4EEZaYEldP31J6qO8o", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("fRSwIofF5pJruIAUv2K", "所属航线标识", "suoShuHangXianIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("ADciYsiFTrZBYBOz0vE", "所属单元标识", "suoShuDanYuanIdentifier", "BASE", "java.lang.String", ""));

    /**
     * 区域名称（方圆属性成员原名：区域名称）
     */
    @Schema(
            title = "区域名称",
            description = "区域名称",
            example = "areaName"
    )
    @GromaMeta(
            id = "BJaGl6JXifaNz8n6wPO",
            zhName = "区域名称",
            kind = "FIELD"
    )
    private String areaName = "";

    /**
     * 区域点名称（方圆属性成员原名：区域点名称）
     */
    @Schema(
            title = "区域点名称",
            description = "区域点名称",
            example = "areaDianName"
    )
    @GromaMeta(
            id = "0QJoX4Ll2aQM2ggHRkC",
            zhName = "区域点名称",
            kind = "FIELD"
    )
    private String areaDianName = "";

    /**
     * 经度（方圆属性成员原名：经度）
     */
    @Schema(
            title = "经度",
            description = "经度",
            example = "longitude"
    )
    @GromaMeta(
            id = "vm9gVZIMwzKWPhBx2oH",
            zhName = "经度",
            kind = "FIELD"
    )
    private String longitude = "";

    /**
     * 纬度（方圆属性成员原名：纬度）
     */
    @Schema(
            title = "纬度",
            description = "纬度",
            example = "latitude"
    )
    @GromaMeta(
            id = "loF99iUeyFJi3A28nku",
            zhName = "纬度",
            kind = "FIELD"
    )
    private String latitude = "";

    /**
     * 高度（方圆属性成员原名：高度）
     */
    @Schema(
            title = "高度",
            description = "高度",
            example = "height"
    )
    @GromaMeta(
            id = "XJLpvC6kJWQs1rYvJch",
            zhName = "高度",
            kind = "FIELD"
    )
    private String height = "";

    /**
     * 计划标识（方圆属性成员原名：计划标识）
     */
    @Schema(
            title = "计划标识",
            description = "计划标识",
            example = "plannedIdentifier"
    )
    @GromaMeta(
            id = "j4EEZaYEldP31J6qO8o",
            zhName = "计划标识",
            kind = "FIELD"
    )
    private String plannedIdentifier = "";

    /**
     * 所属航线标识（方圆属性成员原名：所属航线标识）
     */
    @Schema(
            title = "所属航线标识",
            description = "所属航线标识",
            example = "suoShuHangXianIdentifier"
    )
    @GromaMeta(
            id = "fRSwIofF5pJruIAUv2K",
            zhName = "所属航线标识",
            kind = "FIELD"
    )
    private String suoShuHangXianIdentifier = "";

    /**
     * 所属单元标识（方圆属性成员原名：所属单元标识）
     */
    @Schema(
            title = "所属单元标识",
            description = "所属单元标识",
            example = "suoShuDanYuanIdentifier"
    )
    @GromaMeta(
            id = "ADciYsiFTrZBYBOz0vE",
            zhName = "所属单元标识",
            kind = "FIELD"
    )
    private String suoShuDanYuanIdentifier = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public AreaDianEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "AreaDian";
    }

    @Override
    public String getTypeZhName() {
        return "区域点";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getAreaName() {
        return this.areaName;
    }

    /**
     * 写入区域名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAreaName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.areaName, value)) {
            return;
        }
        String before = this.areaName;
        this.areaName = value;
        markDirty(0);
        ctx.onMemberChanged(this, "BJaGl6JXifaNz8n6wPO", before, value);
    }

    /**
     * 直接写入区域名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setAreaName(String value) {
        this.areaName = value;
    }

    @Override
    public String getAreaDianName() {
        return this.areaDianName;
    }

    /**
     * 写入区域点名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAreaDianName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.areaDianName, value)) {
            return;
        }
        String before = this.areaDianName;
        this.areaDianName = value;
        markDirty(1);
        ctx.onMemberChanged(this, "0QJoX4Ll2aQM2ggHRkC", before, value);
    }

    /**
     * 直接写入区域点名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setAreaDianName(String value) {
        this.areaDianName = value;
    }

    @Override
    public String getLongitude() {
        return this.longitude;
    }

    /**
     * 写入经度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setLongitude(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.longitude, value)) {
            return;
        }
        String before = this.longitude;
        this.longitude = value;
        markDirty(2);
        ctx.onMemberChanged(this, "vm9gVZIMwzKWPhBx2oH", before, value);
    }

    /**
     * 直接写入经度（不发事件；仅用于初始化与对象创建期）
     */
    public void setLongitude(String value) {
        this.longitude = value;
    }

    @Override
    public String getLatitude() {
        return this.latitude;
    }

    /**
     * 写入纬度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setLatitude(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.latitude, value)) {
            return;
        }
        String before = this.latitude;
        this.latitude = value;
        markDirty(3);
        ctx.onMemberChanged(this, "loF99iUeyFJi3A28nku", before, value);
    }

    /**
     * 直接写入纬度（不发事件；仅用于初始化与对象创建期）
     */
    public void setLatitude(String value) {
        this.latitude = value;
    }

    @Override
    public String getHeight() {
        return this.height;
    }

    /**
     * 写入高度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setHeight(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.height, value)) {
            return;
        }
        String before = this.height;
        this.height = value;
        markDirty(4);
        ctx.onMemberChanged(this, "XJLpvC6kJWQs1rYvJch", before, value);
    }

    /**
     * 直接写入高度（不发事件；仅用于初始化与对象创建期）
     */
    public void setHeight(String value) {
        this.height = value;
    }

    @Override
    public String getPlannedIdentifier() {
        return this.plannedIdentifier;
    }

    /**
     * 写入计划标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setPlannedIdentifier(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.plannedIdentifier, value)) {
            return;
        }
        String before = this.plannedIdentifier;
        this.plannedIdentifier = value;
        markDirty(5);
        ctx.onMemberChanged(this, "j4EEZaYEldP31J6qO8o", before, value);
    }

    /**
     * 直接写入计划标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setPlannedIdentifier(String value) {
        this.plannedIdentifier = value;
    }

    @Override
    public String getSuoShuHangXianIdentifier() {
        return this.suoShuHangXianIdentifier;
    }

    /**
     * 写入所属航线标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuoShuHangXianIdentifier(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.suoShuHangXianIdentifier, value)) {
            return;
        }
        String before = this.suoShuHangXianIdentifier;
        this.suoShuHangXianIdentifier = value;
        markDirty(6);
        ctx.onMemberChanged(this, "fRSwIofF5pJruIAUv2K", before, value);
    }

    /**
     * 直接写入所属航线标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuHangXianIdentifier(String value) {
        this.suoShuHangXianIdentifier = value;
    }

    @Override
    public String getSuoShuDanYuanIdentifier() {
        return this.suoShuDanYuanIdentifier;
    }

    /**
     * 写入所属单元标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuoShuDanYuanIdentifier(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.suoShuDanYuanIdentifier, value)) {
            return;
        }
        String before = this.suoShuDanYuanIdentifier;
        this.suoShuDanYuanIdentifier = value;
        markDirty(7);
        ctx.onMemberChanged(this, "ADciYsiFTrZBYBOz0vE", before, value);
    }

    /**
     * 直接写入所属单元标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuDanYuanIdentifier(String value) {
        this.suoShuDanYuanIdentifier = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "BJaGl6JXifaNz8n6wPO" -> {
                return this.areaName;
            }
            case "0QJoX4Ll2aQM2ggHRkC" -> {
                return this.areaDianName;
            }
            case "vm9gVZIMwzKWPhBx2oH" -> {
                return this.longitude;
            }
            case "loF99iUeyFJi3A28nku" -> {
                return this.latitude;
            }
            case "XJLpvC6kJWQs1rYvJch" -> {
                return this.height;
            }
            case "j4EEZaYEldP31J6qO8o" -> {
                return this.plannedIdentifier;
            }
            case "fRSwIofF5pJruIAUv2K" -> {
                return this.suoShuHangXianIdentifier;
            }
            case "ADciYsiFTrZBYBOz0vE" -> {
                return this.suoShuDanYuanIdentifier;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "BJaGl6JXifaNz8n6wPO" -> {
                this.setAreaName(GromaValues.toText(value), ctx);
            }
            case "0QJoX4Ll2aQM2ggHRkC" -> {
                this.setAreaDianName(GromaValues.toText(value), ctx);
            }
            case "vm9gVZIMwzKWPhBx2oH" -> {
                this.setLongitude(GromaValues.toText(value), ctx);
            }
            case "loF99iUeyFJi3A28nku" -> {
                this.setLatitude(GromaValues.toText(value), ctx);
            }
            case "XJLpvC6kJWQs1rYvJch" -> {
                this.setHeight(GromaValues.toText(value), ctx);
            }
            case "j4EEZaYEldP31J6qO8o" -> {
                this.setPlannedIdentifier(GromaValues.toText(value), ctx);
            }
            case "fRSwIofF5pJruIAUv2K" -> {
                this.setSuoShuHangXianIdentifier(GromaValues.toText(value), ctx);
            }
            case "ADciYsiFTrZBYBOz0vE" -> {
                this.setSuoShuDanYuanIdentifier(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public AreaDianEntity copy(GromaWorldContext ctx) {
        AreaDianEntity copy = new AreaDianEntity(ctx.nextInstanceId("AreaDian"));
        copy.openCreation();
        copy.setAreaName(this.getAreaName());
        copy.setAreaDianName(this.getAreaDianName());
        copy.setLongitude(this.getLongitude());
        copy.setLatitude(this.getLatitude());
        copy.setHeight(this.getHeight());
        copy.setPlannedIdentifier(this.getPlannedIdentifier());
        copy.setSuoShuHangXianIdentifier(this.getSuoShuHangXianIdentifier());
        copy.setSuoShuDanYuanIdentifier(this.getSuoShuDanYuanIdentifier());
        ctx.register(copy);
        return copy;
    }
}
