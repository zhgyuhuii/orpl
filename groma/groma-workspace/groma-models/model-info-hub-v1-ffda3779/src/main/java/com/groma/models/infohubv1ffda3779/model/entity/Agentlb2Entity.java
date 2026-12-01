package com.groma.models.infohubv1ffda3779.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.container.ObservableEntityList;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.api.Agentlb2ReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * agent列表实体（方圆对象类型原名：agent列表）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>版本（banBen，BASE）</li>
 * <li>名称（name，BASE）</li>
 * <li>是否可用（available，BASE）</li>
 * <li>默认模型（moRenMoXing，BASE）</li>
 * <li>显示名称（xianShiName，BASE）</li>
 * <li>支持能力（zhiChiCapacity，LIST）</li>
 * </ul>
 */
@Schema(
        title = "agent列表",
        description = "方圆对象类型：agent列表"
)
@GromaMeta(
        id = "YCn1FGY3FkdoowMR9LE",
        zhName = "agent列表",
        kind = "TYPE"
)
public class Agentlb2Entity extends BaseSimEntity implements Agentlb2ReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("99C3SyujnODacOi1NLn", "版本", "banBen", "BASE", "java.lang.String", ""), new GromaMemberMeta("Joj3emnTpJ96rgDuWqm", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("jbSFuSKbyopTESNHkwu", "是否可用", "available", "BASE", "boolean", ""), new GromaMemberMeta("uGWVpd8D1TkWpB2xQ4D", "默认模型", "moRenMoXing", "BASE", "java.lang.String", ""), new GromaMemberMeta("1M7mVSsUMvMuoRdqwOB", "显示名称", "xianShiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("A7ZMpAzaHn2awfdeaww", "支持能力", "zhiChiCapacity", "LIST", "java.util.List<java.lang.String>", ""));

    /**
     * 版本（方圆属性成员原名：版本）
     */
    @Schema(
            title = "版本",
            description = "版本",
            example = "banBen"
    )
    @GromaMeta(
            id = "99C3SyujnODacOi1NLn",
            zhName = "版本",
            kind = "FIELD"
    )
    private String banBen = "";

    /**
     * 名称（方圆属性成员原名：名称）
     */
    @Schema(
            title = "名称",
            description = "名称",
            example = "name"
    )
    @GromaMeta(
            id = "Joj3emnTpJ96rgDuWqm",
            zhName = "名称",
            kind = "FIELD"
    )
    private String name = "";

    /**
     * 是否可用（方圆属性成员原名：是否可用）
     */
    @Schema(
            title = "是否可用",
            description = "是否可用",
            example = "false"
    )
    @GromaMeta(
            id = "jbSFuSKbyopTESNHkwu",
            zhName = "是否可用",
            kind = "FIELD"
    )
    private boolean available = false;

    /**
     * 默认模型（方圆属性成员原名：默认模型）
     */
    @Schema(
            title = "默认模型",
            description = "默认模型",
            example = "moRenMoXing"
    )
    @GromaMeta(
            id = "uGWVpd8D1TkWpB2xQ4D",
            zhName = "默认模型",
            kind = "FIELD"
    )
    private String moRenMoXing = "";

    /**
     * 显示名称（方圆属性成员原名：显示名称）
     */
    @Schema(
            title = "显示名称",
            description = "显示名称",
            example = "xianShiName"
    )
    @GromaMeta(
            id = "1M7mVSsUMvMuoRdqwOB",
            zhName = "显示名称",
            kind = "FIELD"
    )
    private String xianShiName = "";

    /**
     * 支持能力（方圆属性成员原名：支持能力）
     */
    @Schema(
            title = "支持能力",
            description = "支持能力",
            example = "[]"
    )
    @GromaMeta(
            id = "A7ZMpAzaHn2awfdeaww",
            zhName = "支持能力",
            kind = "FIELD"
    )
    private List<String> zhiChiCapacity = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public Agentlb2Entity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "Agentlb2";
    }

    @Override
    public String getTypeZhName() {
        return "agent列表";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getBanBen() {
        return this.banBen;
    }

    /**
     * 写入版本并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBanBen(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.banBen, value)) {
            return;
        }
        String before = this.banBen;
        this.banBen = value;
        markDirty(0);
        ctx.onMemberChanged(this, "99C3SyujnODacOi1NLn", before, value);
    }

    /**
     * 直接写入版本（不发事件；仅用于初始化与对象创建期）
     */
    public void setBanBen(String value) {
        this.banBen = value;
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
        ctx.onMemberChanged(this, "Joj3emnTpJ96rgDuWqm", before, value);
    }

    /**
     * 直接写入名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setName(String value) {
        this.name = value;
    }

    @Override
    public boolean isAvailable() {
        return this.available;
    }

    /**
     * 写入是否可用并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAvailable(boolean value, GromaWorldContext ctx) {
        if (this.available == value) {
            return;
        }
        boolean before = this.available;
        this.available = value;
        markDirty(2);
        ctx.onMemberChanged(this, "jbSFuSKbyopTESNHkwu", before, value);
    }

    /**
     * 直接写入是否可用（不发事件；仅用于初始化与对象创建期）
     */
    public void setAvailable(boolean value) {
        this.available = value;
    }

    @Override
    public String getMoRenMoXing() {
        return this.moRenMoXing;
    }

    /**
     * 写入默认模型并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setMoRenMoXing(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.moRenMoXing, value)) {
            return;
        }
        String before = this.moRenMoXing;
        this.moRenMoXing = value;
        markDirty(3);
        ctx.onMemberChanged(this, "uGWVpd8D1TkWpB2xQ4D", before, value);
    }

    /**
     * 直接写入默认模型（不发事件；仅用于初始化与对象创建期）
     */
    public void setMoRenMoXing(String value) {
        this.moRenMoXing = value;
    }

    @Override
    public String getXianShiName() {
        return this.xianShiName;
    }

    /**
     * 写入显示名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXianShiName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.xianShiName, value)) {
            return;
        }
        String before = this.xianShiName;
        this.xianShiName = value;
        markDirty(4);
        ctx.onMemberChanged(this, "1M7mVSsUMvMuoRdqwOB", before, value);
    }

    /**
     * 直接写入显示名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setXianShiName(String value) {
        this.xianShiName = value;
    }

    @Override
    public List<String> getZhiChiCapacity() {
        return this.zhiChiCapacity;
    }

    /**
     * 写入支持能力并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhiChiCapacity(List<String> value, GromaWorldContext ctx) {
        if (this.zhiChiCapacity == value) {
            return;
        }
        List<String> before = this.zhiChiCapacity;
        this.zhiChiCapacity = ObservableEntityList.observed(value, ctx.collectionSink(this, "A7ZMpAzaHn2awfdeaww"));
        markDirty(5);
        ctx.onMemberChanged(this, "A7ZMpAzaHn2awfdeaww", before, value);
    }

    /**
     * 直接写入支持能力（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhiChiCapacity(List<String> value) {
        this.zhiChiCapacity = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "99C3SyujnODacOi1NLn" -> {
                return this.banBen;
            }
            case "Joj3emnTpJ96rgDuWqm" -> {
                return this.name;
            }
            case "jbSFuSKbyopTESNHkwu" -> {
                return this.available;
            }
            case "uGWVpd8D1TkWpB2xQ4D" -> {
                return this.moRenMoXing;
            }
            case "1M7mVSsUMvMuoRdqwOB" -> {
                return this.xianShiName;
            }
            case "A7ZMpAzaHn2awfdeaww" -> {
                return this.zhiChiCapacity;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "99C3SyujnODacOi1NLn" -> {
                this.setBanBen(GromaValues.toText(value), ctx);
            }
            case "Joj3emnTpJ96rgDuWqm" -> {
                this.setName(GromaValues.toText(value), ctx);
            }
            case "jbSFuSKbyopTESNHkwu" -> {
                this.setAvailable(GromaValues.toBoolean(value), ctx);
            }
            case "uGWVpd8D1TkWpB2xQ4D" -> {
                this.setMoRenMoXing(GromaValues.toText(value), ctx);
            }
            case "1M7mVSsUMvMuoRdqwOB" -> {
                this.setXianShiName(GromaValues.toText(value), ctx);
            }
            case "A7ZMpAzaHn2awfdeaww" -> {
                this.setZhiChiCapacity((List<String>) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public Agentlb2Entity copy(GromaWorldContext ctx) {
        Agentlb2Entity copy = new Agentlb2Entity(ctx.nextInstanceId("Agentlb2"));
        copy.openCreation();
        copy.setBanBen(this.getBanBen());
        copy.setName(this.getName());
        copy.setAvailable(this.isAvailable());
        copy.setMoRenMoXing(this.getMoRenMoXing());
        copy.setXianShiName(this.getXianShiName());
        copy.setZhiChiCapacity(this.getZhiChiCapacity());
        ctx.register(copy);
        return copy;
    }
}
