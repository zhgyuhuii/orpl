package com.groma.models.infohubv1ffda3779.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.api.ShuJuYuanReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 数据源实体（方圆对象类型原名：数据源）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>数据源ID（shuJuYuanId，BASE）</li>
 * <li>名称（name，BASE）</li>
 * <li>域名链接（yuMingLianJie，BASE）</li>
 * <li>采集频率限制（caiJiPinLvXianZhi，BASE）</li>
 * </ul>
 */
@Schema(
        title = "数据源",
        description = "方圆对象类型：数据源"
)
@GromaMeta(
        id = "LwIB7rTW2p7x7pIHsqa",
        zhName = "数据源",
        kind = "TYPE"
)
public class ShuJuYuanEntity extends BaseSimEntity implements ShuJuYuanReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("ACO4d1WDDIbE9GWOer4", "数据源ID", "shuJuYuanId", "BASE", "java.lang.String", ""), new GromaMemberMeta("6csTw0MB0JoYTF1j1RP", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("JuIPu0Cu6s0lLhupRoO", "域名链接", "yuMingLianJie", "BASE", "java.lang.String", ""), new GromaMemberMeta("hsIPwoLoMUKPfGnwJeH", "采集频率限制", "caiJiPinLvXianZhi", "BASE", "java.lang.String", ""));

    /**
     * 数据源ID（方圆属性成员原名：数据源ID）
     */
    @Schema(
            title = "数据源ID",
            description = "数据源ID",
            example = "shuJuYuanId"
    )
    @GromaMeta(
            id = "ACO4d1WDDIbE9GWOer4",
            zhName = "数据源ID",
            kind = "FIELD"
    )
    private String shuJuYuanId = "";

    /**
     * 名称（方圆属性成员原名：名称）
     */
    @Schema(
            title = "名称",
            description = "名称",
            example = "name"
    )
    @GromaMeta(
            id = "6csTw0MB0JoYTF1j1RP",
            zhName = "名称",
            kind = "FIELD"
    )
    private String name = "";

    /**
     * 域名链接（方圆属性成员原名：域名链接）
     */
    @Schema(
            title = "域名链接",
            description = "域名链接",
            example = "yuMingLianJie"
    )
    @GromaMeta(
            id = "JuIPu0Cu6s0lLhupRoO",
            zhName = "域名链接",
            kind = "FIELD"
    )
    private String yuMingLianJie = "";

    /**
     * 采集频率限制（方圆属性成员原名：采集频率限制）
     */
    @Schema(
            title = "采集频率限制",
            description = "采集频率限制",
            example = "caiJiPinLvXianZhi"
    )
    @GromaMeta(
            id = "hsIPwoLoMUKPfGnwJeH",
            zhName = "采集频率限制",
            kind = "FIELD"
    )
    private String caiJiPinLvXianZhi = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ShuJuYuanEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ShuJuYuan";
    }

    @Override
    public String getTypeZhName() {
        return "数据源";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getShuJuYuanId() {
        return this.shuJuYuanId;
    }

    /**
     * 写入数据源ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShuJuYuanId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shuJuYuanId, value)) {
            return;
        }
        String before = this.shuJuYuanId;
        this.shuJuYuanId = value;
        markDirty(0);
        ctx.onMemberChanged(this, "ACO4d1WDDIbE9GWOer4", before, value);
    }

    /**
     * 直接写入数据源ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setShuJuYuanId(String value) {
        this.shuJuYuanId = value;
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
        markDirty(1);
        ctx.onMemberChanged(this, "6csTw0MB0JoYTF1j1RP", before, value);
    }

    /**
     * 直接写入名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setName(String value) {
        this.name = value;
    }

    @Override
    public String getYuMingLianJie() {
        return this.yuMingLianJie;
    }

    /**
     * 写入域名链接并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setYuMingLianJie(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.yuMingLianJie, value)) {
            return;
        }
        String before = this.yuMingLianJie;
        this.yuMingLianJie = value;
        markDirty(2);
        ctx.onMemberChanged(this, "JuIPu0Cu6s0lLhupRoO", before, value);
    }

    /**
     * 直接写入域名链接（不发事件；仅用于初始化与对象创建期）
     */
    public void setYuMingLianJie(String value) {
        this.yuMingLianJie = value;
    }

    @Override
    public String getCaiJiPinLvXianZhi() {
        return this.caiJiPinLvXianZhi;
    }

    /**
     * 写入采集频率限制并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCaiJiPinLvXianZhi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.caiJiPinLvXianZhi, value)) {
            return;
        }
        String before = this.caiJiPinLvXianZhi;
        this.caiJiPinLvXianZhi = value;
        markDirty(3);
        ctx.onMemberChanged(this, "hsIPwoLoMUKPfGnwJeH", before, value);
    }

    /**
     * 直接写入采集频率限制（不发事件；仅用于初始化与对象创建期）
     */
    public void setCaiJiPinLvXianZhi(String value) {
        this.caiJiPinLvXianZhi = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "ACO4d1WDDIbE9GWOer4" -> {
                return this.shuJuYuanId;
            }
            case "6csTw0MB0JoYTF1j1RP" -> {
                return this.name;
            }
            case "JuIPu0Cu6s0lLhupRoO" -> {
                return this.yuMingLianJie;
            }
            case "hsIPwoLoMUKPfGnwJeH" -> {
                return this.caiJiPinLvXianZhi;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "ACO4d1WDDIbE9GWOer4" -> {
                this.setShuJuYuanId(GromaValues.toText(value), ctx);
            }
            case "6csTw0MB0JoYTF1j1RP" -> {
                this.setName(GromaValues.toText(value), ctx);
            }
            case "JuIPu0Cu6s0lLhupRoO" -> {
                this.setYuMingLianJie(GromaValues.toText(value), ctx);
            }
            case "hsIPwoLoMUKPfGnwJeH" -> {
                this.setCaiJiPinLvXianZhi(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ShuJuYuanEntity copy(GromaWorldContext ctx) {
        ShuJuYuanEntity copy = new ShuJuYuanEntity(ctx.nextInstanceId("ShuJuYuan"));
        copy.openCreation();
        copy.setShuJuYuanId(this.getShuJuYuanId());
        copy.setName(this.getName());
        copy.setYuMingLianJie(this.getYuMingLianJie());
        copy.setCaiJiPinLvXianZhi(this.getCaiJiPinLvXianZhi());
        ctx.register(copy);
        return copy;
    }
}
