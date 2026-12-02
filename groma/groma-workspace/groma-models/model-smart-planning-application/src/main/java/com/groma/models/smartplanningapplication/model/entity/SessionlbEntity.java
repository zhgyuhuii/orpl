package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.SessionlbReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * session列表实体（方圆对象类型原名：session列表）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>创建时间（createTime，BASE）</li>
 * <li>会话状态（huiHuaState，BASE）</li>
 * <li>agent名称（agentName，BASE）</li>
 * <li>会话id（huiHuaId，BASE）</li>
 * </ul>
 */
@Schema(
        title = "session列表",
        description = "方圆对象类型：session列表"
)
@GromaMeta(
        id = "e70qSAzrCT8lG80psWy",
        zhName = "session列表",
        kind = "TYPE"
)
public class SessionlbEntity extends BaseSimEntity implements SessionlbReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("jwS8zkOjGCZ8DmGWjgO", "创建时间", "createTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("uEcYPALNcnTDbgX5vJV", "会话状态", "huiHuaState", "BASE", "java.lang.String", ""), new GromaMemberMeta("MznqQyTdq529klwlz3l", "agent名称", "agentName", "BASE", "java.lang.String", ""), new GromaMemberMeta("DRfT80TaYkI2GxsvNur", "会话id", "huiHuaId", "BASE", "java.lang.String", ""));

    /**
     * 创建时间（方圆属性成员原名：创建时间）
     */
    @Schema(
            title = "创建时间",
            description = "创建时间",
            example = "createTime"
    )
    @GromaMeta(
            id = "jwS8zkOjGCZ8DmGWjgO",
            zhName = "创建时间",
            kind = "FIELD"
    )
    private String createTime = "";

    /**
     * 会话状态（方圆属性成员原名：会话状态）
     */
    @Schema(
            title = "会话状态",
            description = "会话状态",
            example = "huiHuaState"
    )
    @GromaMeta(
            id = "uEcYPALNcnTDbgX5vJV",
            zhName = "会话状态",
            kind = "FIELD"
    )
    private String huiHuaState = "";

    /**
     * agent名称（方圆属性成员原名：agent名称）
     */
    @Schema(
            title = "agent名称",
            description = "agent名称",
            example = "agentName"
    )
    @GromaMeta(
            id = "MznqQyTdq529klwlz3l",
            zhName = "agent名称",
            kind = "FIELD"
    )
    private String agentName = "";

    /**
     * 会话id（方圆属性成员原名：会话id）
     */
    @Schema(
            title = "会话id",
            description = "会话id",
            example = "huiHuaId"
    )
    @GromaMeta(
            id = "DRfT80TaYkI2GxsvNur",
            zhName = "会话id",
            kind = "FIELD"
    )
    private String huiHuaId = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public SessionlbEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "Sessionlb";
    }

    @Override
    public String getTypeZhName() {
        return "session列表";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * 写入创建时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCreateTime(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.createTime, value)) {
            return;
        }
        String before = this.createTime;
        this.createTime = value;
        markDirty(0);
        ctx.onMemberChanged(this, "jwS8zkOjGCZ8DmGWjgO", before, value);
    }

    /**
     * 直接写入创建时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setCreateTime(String value) {
        this.createTime = value;
    }

    @Override
    public String getHuiHuaState() {
        return this.huiHuaState;
    }

    /**
     * 写入会话状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setHuiHuaState(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.huiHuaState, value)) {
            return;
        }
        String before = this.huiHuaState;
        this.huiHuaState = value;
        markDirty(1);
        ctx.onMemberChanged(this, "uEcYPALNcnTDbgX5vJV", before, value);
    }

    /**
     * 直接写入会话状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setHuiHuaState(String value) {
        this.huiHuaState = value;
    }

    @Override
    public String getAgentName() {
        return this.agentName;
    }

    /**
     * 写入agent名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAgentName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.agentName, value)) {
            return;
        }
        String before = this.agentName;
        this.agentName = value;
        markDirty(2);
        ctx.onMemberChanged(this, "MznqQyTdq529klwlz3l", before, value);
    }

    /**
     * 直接写入agent名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setAgentName(String value) {
        this.agentName = value;
    }

    @Override
    public String getHuiHuaId() {
        return this.huiHuaId;
    }

    /**
     * 写入会话id并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setHuiHuaId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.huiHuaId, value)) {
            return;
        }
        String before = this.huiHuaId;
        this.huiHuaId = value;
        markDirty(3);
        ctx.onMemberChanged(this, "DRfT80TaYkI2GxsvNur", before, value);
    }

    /**
     * 直接写入会话id（不发事件；仅用于初始化与对象创建期）
     */
    public void setHuiHuaId(String value) {
        this.huiHuaId = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "jwS8zkOjGCZ8DmGWjgO" -> {
                return this.createTime;
            }
            case "uEcYPALNcnTDbgX5vJV" -> {
                return this.huiHuaState;
            }
            case "MznqQyTdq529klwlz3l" -> {
                return this.agentName;
            }
            case "DRfT80TaYkI2GxsvNur" -> {
                return this.huiHuaId;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "jwS8zkOjGCZ8DmGWjgO" -> {
                this.setCreateTime(GromaValues.toText(value), ctx);
            }
            case "uEcYPALNcnTDbgX5vJV" -> {
                this.setHuiHuaState(GromaValues.toText(value), ctx);
            }
            case "MznqQyTdq529klwlz3l" -> {
                this.setAgentName(GromaValues.toText(value), ctx);
            }
            case "DRfT80TaYkI2GxsvNur" -> {
                this.setHuiHuaId(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public SessionlbEntity copy(GromaWorldContext ctx) {
        SessionlbEntity copy = new SessionlbEntity(ctx.nextInstanceId("Sessionlb"));
        copy.openCreation();
        copy.setCreateTime(this.getCreateTime());
        copy.setHuiHuaState(this.getHuiHuaState());
        copy.setAgentName(this.getAgentName());
        copy.setHuiHuaId(this.getHuiHuaId());
        ctx.register(copy);
        return copy;
    }
}
