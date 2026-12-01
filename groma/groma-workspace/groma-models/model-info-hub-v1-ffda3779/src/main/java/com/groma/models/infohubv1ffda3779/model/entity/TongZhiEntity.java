package com.groma.models.infohubv1ffda3779.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.api.TongZhiReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 通知实体（方圆对象类型原名：通知）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>通知ID（tongZhiId，BASE）</li>
 * <li>接收人（jieShouRen，BASE）</li>
 * <li>关联对象（relationObject，BASE）</li>
 * <li>内容（content，BASE）</li>
 * <li>发送时间（faSongTime，BASE）</li>
 * </ul>
 */
@Schema(
        title = "通知",
        description = "方圆对象类型：通知"
)
@GromaMeta(
        id = "PjYwiVYowjZL3YWQM6c",
        zhName = "通知",
        kind = "TYPE"
)
public class TongZhiEntity extends BaseSimEntity implements TongZhiReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("SJmYghDAXov4U8LP39e", "通知ID", "tongZhiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("roTmSGBGfSm2F1aJ0BH", "接收人", "jieShouRen", "BASE", "java.lang.String", ""), new GromaMemberMeta("aF6fhVJMZUEJSirubts", "关联对象", "relationObject", "BASE", "java.lang.String", ""), new GromaMemberMeta("JBmAQhlc9AAQ7SbJhev", "内容", "content", "BASE", "java.lang.String", ""), new GromaMemberMeta("mW7tBU8QAHh4tpCG80f", "发送时间", "faSongTime", "BASE", "long", ""));

    /**
     * 通知ID（方圆属性成员原名：通知ID）
     */
    @Schema(
            title = "通知ID",
            description = "通知ID",
            example = "tongZhiId"
    )
    @GromaMeta(
            id = "SJmYghDAXov4U8LP39e",
            zhName = "通知ID",
            kind = "FIELD"
    )
    private String tongZhiId = "";

    /**
     * 接收人（方圆属性成员原名：接收人）
     */
    @Schema(
            title = "接收人",
            description = "接收人",
            example = "jieShouRen"
    )
    @GromaMeta(
            id = "roTmSGBGfSm2F1aJ0BH",
            zhName = "接收人",
            kind = "FIELD"
    )
    private String jieShouRen = "";

    /**
     * 关联对象（方圆属性成员原名：关联对象）
     */
    @Schema(
            title = "关联对象",
            description = "关联对象",
            example = "relationObject"
    )
    @GromaMeta(
            id = "aF6fhVJMZUEJSirubts",
            zhName = "关联对象",
            kind = "FIELD"
    )
    private String relationObject = "";

    /**
     * 内容（方圆属性成员原名：内容）
     */
    @Schema(
            title = "内容",
            description = "内容",
            example = "content"
    )
    @GromaMeta(
            id = "JBmAQhlc9AAQ7SbJhev",
            zhName = "内容",
            kind = "FIELD"
    )
    private String content = "";

    /**
     * 发送时间（方圆属性成员原名：发送时间）
     */
    @Schema(
            title = "发送时间",
            description = "发送时间",
            example = "0"
    )
    @GromaMeta(
            id = "mW7tBU8QAHh4tpCG80f",
            zhName = "发送时间",
            kind = "FIELD"
    )
    private long faSongTime = 0L;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public TongZhiEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "TongZhi";
    }

    @Override
    public String getTypeZhName() {
        return "通知";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getTongZhiId() {
        return this.tongZhiId;
    }

    /**
     * 写入通知ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTongZhiId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.tongZhiId, value)) {
            return;
        }
        String before = this.tongZhiId;
        this.tongZhiId = value;
        markDirty(0);
        ctx.onMemberChanged(this, "SJmYghDAXov4U8LP39e", before, value);
    }

    /**
     * 直接写入通知ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setTongZhiId(String value) {
        this.tongZhiId = value;
    }

    @Override
    public String getJieShouRen() {
        return this.jieShouRen;
    }

    /**
     * 写入接收人并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setJieShouRen(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.jieShouRen, value)) {
            return;
        }
        String before = this.jieShouRen;
        this.jieShouRen = value;
        markDirty(1);
        ctx.onMemberChanged(this, "roTmSGBGfSm2F1aJ0BH", before, value);
    }

    /**
     * 直接写入接收人（不发事件；仅用于初始化与对象创建期）
     */
    public void setJieShouRen(String value) {
        this.jieShouRen = value;
    }

    @Override
    public String getRelationObject() {
        return this.relationObject;
    }

    /**
     * 写入关联对象并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setRelationObject(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.relationObject, value)) {
            return;
        }
        String before = this.relationObject;
        this.relationObject = value;
        markDirty(2);
        ctx.onMemberChanged(this, "aF6fhVJMZUEJSirubts", before, value);
    }

    /**
     * 直接写入关联对象（不发事件；仅用于初始化与对象创建期）
     */
    public void setRelationObject(String value) {
        this.relationObject = value;
    }

    @Override
    public String getContent() {
        return this.content;
    }

    /**
     * 写入内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.content, value)) {
            return;
        }
        String before = this.content;
        this.content = value;
        markDirty(3);
        ctx.onMemberChanged(this, "JBmAQhlc9AAQ7SbJhev", before, value);
    }

    /**
     * 直接写入内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setContent(String value) {
        this.content = value;
    }

    @Override
    public long getFaSongTime() {
        return this.faSongTime;
    }

    /**
     * 写入发送时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setFaSongTime(long value, GromaWorldContext ctx) {
        if (this.faSongTime == value) {
            return;
        }
        long before = this.faSongTime;
        this.faSongTime = value;
        markDirty(4);
        ctx.onMemberChanged(this, "mW7tBU8QAHh4tpCG80f", before, value);
    }

    /**
     * 直接写入发送时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setFaSongTime(long value) {
        this.faSongTime = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "SJmYghDAXov4U8LP39e" -> {
                return this.tongZhiId;
            }
            case "roTmSGBGfSm2F1aJ0BH" -> {
                return this.jieShouRen;
            }
            case "aF6fhVJMZUEJSirubts" -> {
                return this.relationObject;
            }
            case "JBmAQhlc9AAQ7SbJhev" -> {
                return this.content;
            }
            case "mW7tBU8QAHh4tpCG80f" -> {
                return this.faSongTime;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "SJmYghDAXov4U8LP39e" -> {
                this.setTongZhiId(GromaValues.toText(value), ctx);
            }
            case "roTmSGBGfSm2F1aJ0BH" -> {
                this.setJieShouRen(GromaValues.toText(value), ctx);
            }
            case "aF6fhVJMZUEJSirubts" -> {
                this.setRelationObject(GromaValues.toText(value), ctx);
            }
            case "JBmAQhlc9AAQ7SbJhev" -> {
                this.setContent(GromaValues.toText(value), ctx);
            }
            case "mW7tBU8QAHh4tpCG80f" -> {
                this.setFaSongTime(GromaValues.toLong(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public TongZhiEntity copy(GromaWorldContext ctx) {
        TongZhiEntity copy = new TongZhiEntity(ctx.nextInstanceId("TongZhi"));
        copy.openCreation();
        copy.setTongZhiId(this.getTongZhiId());
        copy.setJieShouRen(this.getJieShouRen());
        copy.setRelationObject(this.getRelationObject());
        copy.setContent(this.getContent());
        copy.setFaSongTime(this.getFaSongTime());
        ctx.register(copy);
        return copy;
    }
}
