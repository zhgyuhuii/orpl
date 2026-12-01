package com.groma.models.infohubv1bc37b778.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.api.GuanKeyCiReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 关键词实体（方圆对象类型原名：关键词）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>关键词ID（guanKeyCiId，BASE）</li>
 * <li>关键词内容（guanKeyCiContent，BASE）</li>
 * <li>所属报告（suoShuBaoGao，BASE）</li>
 * </ul>
 */
@Schema(
        title = "关键词",
        description = "方圆对象类型：关键词"
)
@GromaMeta(
        id = "4NtwF29PkKSTuNq9UtP",
        zhName = "关键词",
        kind = "TYPE"
)
public class GuanKeyCiEntity extends BaseSimEntity implements GuanKeyCiReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("Y8BSVvQgHRJJ6jWfVA3", "关键词ID", "guanKeyCiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("ztU1ccbiNgVSjZ23Z4S", "关键词内容", "guanKeyCiContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("uOInWoMSWR6wX49tagH", "所属报告", "suoShuBaoGao", "BASE", "java.lang.String", ""));

    /**
     * 关键词ID（方圆属性成员原名：关键词ID）
     */
    @Schema(
            title = "关键词ID",
            description = "关键词ID",
            example = "guanKeyCiId"
    )
    @GromaMeta(
            id = "Y8BSVvQgHRJJ6jWfVA3",
            zhName = "关键词ID",
            kind = "FIELD"
    )
    private String guanKeyCiId = "";

    /**
     * 关键词内容（方圆属性成员原名：关键词内容）
     */
    @Schema(
            title = "关键词内容",
            description = "关键词内容",
            example = "guanKeyCiContent"
    )
    @GromaMeta(
            id = "ztU1ccbiNgVSjZ23Z4S",
            zhName = "关键词内容",
            kind = "FIELD"
    )
    private String guanKeyCiContent = "";

    /**
     * 所属报告（方圆属性成员原名：所属报告）
     */
    @Schema(
            title = "所属报告",
            description = "所属报告",
            example = "suoShuBaoGao"
    )
    @GromaMeta(
            id = "uOInWoMSWR6wX49tagH",
            zhName = "所属报告",
            kind = "FIELD"
    )
    private String suoShuBaoGao = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public GuanKeyCiEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "GuanKeyCi";
    }

    @Override
    public String getTypeZhName() {
        return "关键词";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getGuanKeyCiId() {
        return this.guanKeyCiId;
    }

    /**
     * 写入关键词ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGuanKeyCiId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.guanKeyCiId, value)) {
            return;
        }
        String before = this.guanKeyCiId;
        this.guanKeyCiId = value;
        markDirty(0);
        ctx.onMemberChanged(this, "Y8BSVvQgHRJJ6jWfVA3", before, value);
    }

    /**
     * 直接写入关键词ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setGuanKeyCiId(String value) {
        this.guanKeyCiId = value;
    }

    @Override
    public String getGuanKeyCiContent() {
        return this.guanKeyCiContent;
    }

    /**
     * 写入关键词内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGuanKeyCiContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.guanKeyCiContent, value)) {
            return;
        }
        String before = this.guanKeyCiContent;
        this.guanKeyCiContent = value;
        markDirty(1);
        ctx.onMemberChanged(this, "ztU1ccbiNgVSjZ23Z4S", before, value);
    }

    /**
     * 直接写入关键词内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setGuanKeyCiContent(String value) {
        this.guanKeyCiContent = value;
    }

    @Override
    public String getSuoShuBaoGao() {
        return this.suoShuBaoGao;
    }

    /**
     * 写入所属报告并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuoShuBaoGao(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.suoShuBaoGao, value)) {
            return;
        }
        String before = this.suoShuBaoGao;
        this.suoShuBaoGao = value;
        markDirty(2);
        ctx.onMemberChanged(this, "uOInWoMSWR6wX49tagH", before, value);
    }

    /**
     * 直接写入所属报告（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuBaoGao(String value) {
        this.suoShuBaoGao = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "Y8BSVvQgHRJJ6jWfVA3" -> {
                return this.guanKeyCiId;
            }
            case "ztU1ccbiNgVSjZ23Z4S" -> {
                return this.guanKeyCiContent;
            }
            case "uOInWoMSWR6wX49tagH" -> {
                return this.suoShuBaoGao;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "Y8BSVvQgHRJJ6jWfVA3" -> {
                this.setGuanKeyCiId(GromaValues.toText(value), ctx);
            }
            case "ztU1ccbiNgVSjZ23Z4S" -> {
                this.setGuanKeyCiContent(GromaValues.toText(value), ctx);
            }
            case "uOInWoMSWR6wX49tagH" -> {
                this.setSuoShuBaoGao(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public GuanKeyCiEntity copy(GromaWorldContext ctx) {
        GuanKeyCiEntity copy = new GuanKeyCiEntity(ctx.nextInstanceId("GuanKeyCi"));
        copy.openCreation();
        copy.setGuanKeyCiId(this.getGuanKeyCiId());
        copy.setGuanKeyCiContent(this.getGuanKeyCiContent());
        copy.setSuoShuBaoGao(this.getSuoShuBaoGao());
        ctx.register(copy);
        return copy;
    }
}
