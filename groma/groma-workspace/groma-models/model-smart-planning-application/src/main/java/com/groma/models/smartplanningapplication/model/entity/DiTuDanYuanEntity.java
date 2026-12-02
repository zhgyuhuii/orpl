package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.DiTuDanYuanReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 地图单元实体（方圆对象类型原名：地图单元）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>经度（longitude，BASE）</li>
 * <li>纬度（latitude，BASE）</li>
 * <li>高度（height，BASE）</li>
 * <li>名称（name，BASE）</li>
 * <li>类型（type，BASE）</li>
 * <li>标识（identifier，BASE）</li>
 * <li>计划标识（plannedIdentifier，BASE）</li>
 * <li>阵营标识（zhenYingIdentifier，BASE）</li>
 * <li>数量（count，BASE）</li>
 * <li>所属编组（suoShuBianGroup，BASE）</li>
 * </ul>
 */
@Schema(
        title = "地图单元",
        description = "方圆对象类型：地图单元"
)
@GromaMeta(
        id = "UId7wExu7X7PbDtUHps",
        zhName = "地图单元",
        kind = "TYPE"
)
public class DiTuDanYuanEntity extends BaseSimEntity implements DiTuDanYuanReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("xMGVFoy1BgRxMxeaERD", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("9EgJ6KAIUE7jtZ8vBKM", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("cnrpSYomJoHxAmLxXbc", "高度", "height", "BASE", "java.lang.String", ""), new GromaMemberMeta("brIVjSVVzHvqIOEu05e", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("CQ6tEpp51ConA9NDspe", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("42D09V6uMLimxnxpZAV", "标识", "identifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("gQagAu8eJnWSQpc2sW7", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("jtPf4rr2IhMQLX48wAA", "阵营标识", "zhenYingIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("0bzskQROQK6prSPomkW", "数量", "count", "BASE", "java.lang.String", ""), new GromaMemberMeta("90T3coY91ARegM8GmRe", "所属编组", "suoShuBianGroup", "BASE", "java.lang.String", ""));

    /**
     * 经度（方圆属性成员原名：经度）
     */
    @Schema(
            title = "经度",
            description = "经度",
            example = "longitude"
    )
    @GromaMeta(
            id = "xMGVFoy1BgRxMxeaERD",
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
            id = "9EgJ6KAIUE7jtZ8vBKM",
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
            id = "cnrpSYomJoHxAmLxXbc",
            zhName = "高度",
            kind = "FIELD"
    )
    private String height = "";

    /**
     * 名称（方圆属性成员原名：名称）
     */
    @Schema(
            title = "名称",
            description = "名称",
            example = "name"
    )
    @GromaMeta(
            id = "brIVjSVVzHvqIOEu05e",
            zhName = "名称",
            kind = "FIELD"
    )
    private String name = "";

    /**
     * 类型（方圆属性成员原名：类型）
     */
    @Schema(
            title = "类型",
            description = "类型",
            example = "type"
    )
    @GromaMeta(
            id = "CQ6tEpp51ConA9NDspe",
            zhName = "类型",
            kind = "FIELD"
    )
    private String type = "";

    /**
     * 标识（方圆属性成员原名：标识）
     */
    @Schema(
            title = "标识",
            description = "标识",
            example = "identifier"
    )
    @GromaMeta(
            id = "42D09V6uMLimxnxpZAV",
            zhName = "标识",
            kind = "FIELD"
    )
    private String identifier = "";

    /**
     * 计划标识（方圆属性成员原名：计划标识）
     */
    @Schema(
            title = "计划标识",
            description = "计划标识",
            example = "plannedIdentifier"
    )
    @GromaMeta(
            id = "gQagAu8eJnWSQpc2sW7",
            zhName = "计划标识",
            kind = "FIELD"
    )
    private String plannedIdentifier = "";

    /**
     * 阵营标识（方圆属性成员原名：阵营标识）
     */
    @Schema(
            title = "阵营标识",
            description = "阵营标识",
            example = "zhenYingIdentifier"
    )
    @GromaMeta(
            id = "jtPf4rr2IhMQLX48wAA",
            zhName = "阵营标识",
            kind = "FIELD"
    )
    private String zhenYingIdentifier = "";

    /**
     * 数量（方圆属性成员原名：数量）
     */
    @Schema(
            title = "数量",
            description = "数量",
            example = "count"
    )
    @GromaMeta(
            id = "0bzskQROQK6prSPomkW",
            zhName = "数量",
            kind = "FIELD"
    )
    private String count = "";

    /**
     * 所属编组（方圆属性成员原名：所属编组）
     */
    @Schema(
            title = "所属编组",
            description = "所属编组",
            example = "suoShuBianGroup"
    )
    @GromaMeta(
            id = "90T3coY91ARegM8GmRe",
            zhName = "所属编组",
            kind = "FIELD"
    )
    private String suoShuBianGroup = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public DiTuDanYuanEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "DiTuDanYuan";
    }

    @Override
    public String getTypeZhName() {
        return "地图单元";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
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
        markDirty(0);
        ctx.onMemberChanged(this, "xMGVFoy1BgRxMxeaERD", before, value);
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
        markDirty(1);
        ctx.onMemberChanged(this, "9EgJ6KAIUE7jtZ8vBKM", before, value);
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
        markDirty(2);
        ctx.onMemberChanged(this, "cnrpSYomJoHxAmLxXbc", before, value);
    }

    /**
     * 直接写入高度（不发事件；仅用于初始化与对象创建期）
     */
    public void setHeight(String value) {
        this.height = value;
    }

    @Override
    public String getName() {
        return this.name;
    }

    /**
     * 写入名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.name, value)) {
            return;
        }
        String before = this.name;
        this.name = value;
        markDirty(3);
        ctx.onMemberChanged(this, "brIVjSVVzHvqIOEu05e", before, value);
    }

    /**
     * 直接写入名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setName(String value) {
        this.name = value;
    }

    @Override
    public String getType() {
        return this.type;
    }

    /**
     * 写入类型并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setType(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.type, value)) {
            return;
        }
        String before = this.type;
        this.type = value;
        markDirty(4);
        ctx.onMemberChanged(this, "CQ6tEpp51ConA9NDspe", before, value);
    }

    /**
     * 直接写入类型（不发事件；仅用于初始化与对象创建期）
     */
    public void setType(String value) {
        this.type = value;
    }

    @Override
    public String getIdentifier() {
        return this.identifier;
    }

    /**
     * 写入标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setIdentifier(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.identifier, value)) {
            return;
        }
        String before = this.identifier;
        this.identifier = value;
        markDirty(5);
        ctx.onMemberChanged(this, "42D09V6uMLimxnxpZAV", before, value);
    }

    /**
     * 直接写入标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setIdentifier(String value) {
        this.identifier = value;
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
        markDirty(6);
        ctx.onMemberChanged(this, "gQagAu8eJnWSQpc2sW7", before, value);
    }

    /**
     * 直接写入计划标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setPlannedIdentifier(String value) {
        this.plannedIdentifier = value;
    }

    @Override
    public String getZhenYingIdentifier() {
        return this.zhenYingIdentifier;
    }

    /**
     * 写入阵营标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhenYingIdentifier(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhenYingIdentifier, value)) {
            return;
        }
        String before = this.zhenYingIdentifier;
        this.zhenYingIdentifier = value;
        markDirty(7);
        ctx.onMemberChanged(this, "jtPf4rr2IhMQLX48wAA", before, value);
    }

    /**
     * 直接写入阵营标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhenYingIdentifier(String value) {
        this.zhenYingIdentifier = value;
    }

    @Override
    public String getCount() {
        return this.count;
    }

    /**
     * 写入数量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCount(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.count, value)) {
            return;
        }
        String before = this.count;
        this.count = value;
        markDirty(8);
        ctx.onMemberChanged(this, "0bzskQROQK6prSPomkW", before, value);
    }

    /**
     * 直接写入数量（不发事件；仅用于初始化与对象创建期）
     */
    public void setCount(String value) {
        this.count = value;
    }

    @Override
    public String getSuoShuBianGroup() {
        return this.suoShuBianGroup;
    }

    /**
     * 写入所属编组并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuoShuBianGroup(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.suoShuBianGroup, value)) {
            return;
        }
        String before = this.suoShuBianGroup;
        this.suoShuBianGroup = value;
        markDirty(9);
        ctx.onMemberChanged(this, "90T3coY91ARegM8GmRe", before, value);
    }

    /**
     * 直接写入所属编组（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuBianGroup(String value) {
        this.suoShuBianGroup = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "xMGVFoy1BgRxMxeaERD" -> {
                return this.longitude;
            }
            case "9EgJ6KAIUE7jtZ8vBKM" -> {
                return this.latitude;
            }
            case "cnrpSYomJoHxAmLxXbc" -> {
                return this.height;
            }
            case "brIVjSVVzHvqIOEu05e" -> {
                return this.name;
            }
            case "CQ6tEpp51ConA9NDspe" -> {
                return this.type;
            }
            case "42D09V6uMLimxnxpZAV" -> {
                return this.identifier;
            }
            case "gQagAu8eJnWSQpc2sW7" -> {
                return this.plannedIdentifier;
            }
            case "jtPf4rr2IhMQLX48wAA" -> {
                return this.zhenYingIdentifier;
            }
            case "0bzskQROQK6prSPomkW" -> {
                return this.count;
            }
            case "90T3coY91ARegM8GmRe" -> {
                return this.suoShuBianGroup;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "xMGVFoy1BgRxMxeaERD" -> {
                this.setLongitude(GromaValues.toText(value), ctx);
            }
            case "9EgJ6KAIUE7jtZ8vBKM" -> {
                this.setLatitude(GromaValues.toText(value), ctx);
            }
            case "cnrpSYomJoHxAmLxXbc" -> {
                this.setHeight(GromaValues.toText(value), ctx);
            }
            case "brIVjSVVzHvqIOEu05e" -> {
                this.setName(GromaValues.toText(value), ctx);
            }
            case "CQ6tEpp51ConA9NDspe" -> {
                this.setType(GromaValues.toText(value), ctx);
            }
            case "42D09V6uMLimxnxpZAV" -> {
                this.setIdentifier(GromaValues.toText(value), ctx);
            }
            case "gQagAu8eJnWSQpc2sW7" -> {
                this.setPlannedIdentifier(GromaValues.toText(value), ctx);
            }
            case "jtPf4rr2IhMQLX48wAA" -> {
                this.setZhenYingIdentifier(GromaValues.toText(value), ctx);
            }
            case "0bzskQROQK6prSPomkW" -> {
                this.setCount(GromaValues.toText(value), ctx);
            }
            case "90T3coY91ARegM8GmRe" -> {
                this.setSuoShuBianGroup(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public DiTuDanYuanEntity copy(GromaWorldContext ctx) {
        DiTuDanYuanEntity copy = new DiTuDanYuanEntity(ctx.nextInstanceId("DiTuDanYuan"));
        copy.openCreation();
        copy.setLongitude(this.getLongitude());
        copy.setLatitude(this.getLatitude());
        copy.setHeight(this.getHeight());
        copy.setName(this.getName());
        copy.setType(this.getType());
        copy.setIdentifier(this.getIdentifier());
        copy.setPlannedIdentifier(this.getPlannedIdentifier());
        copy.setZhenYingIdentifier(this.getZhenYingIdentifier());
        copy.setCount(this.getCount());
        copy.setSuoShuBianGroup(this.getSuoShuBianGroup());
        ctx.register(copy);
        return copy;
    }
}
