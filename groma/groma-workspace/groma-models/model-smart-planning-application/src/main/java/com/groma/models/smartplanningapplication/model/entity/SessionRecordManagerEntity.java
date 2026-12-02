package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.container.ObservableEntityList;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.SessionRecordManagerReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * 会话记录管理实体（方圆对象类型原名：会话记录管理）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>会话记录列表（sessionRecordList，LIST）</li>
 * <li>会话数据（huiHuaShuJu，BASE）</li>
 * </ul>
 * 事件接线（类型设计视图）：
 * <ul>
 * <li>当生成过程内容 发生【值变化(v)】 时，启动过程「生成会话数据」</li>
 * <li>当9cbb9a86f3f4404ab55a4462bbc7dd8f 发生【值变化(v)】 时，启动过程「生成会话数据」</li>
 * <li>当会话状态 发生【值变化(v)】 时，启动过程「生成会话数据」</li>
 * </ul>
 */
@Schema(
        title = "会话记录管理",
        description = "方圆对象类型：会话记录管理"
)
@GromaMeta(
        id = "0effeb2c4c6743fab5ddc2c605e99bd8",
        zhName = "会话记录管理",
        kind = "TYPE"
)
public class SessionRecordManagerEntity extends BaseSimEntity implements SessionRecordManagerReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("1afcce5747e0485f870bfb3241023b5a", "会话记录列表", "sessionRecordList", "LIST", "java.util.List<com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity>", ""), new GromaMemberMeta("288f6b8cbc684a5991a6c3572bc5c6d4", "会话数据", "huiHuaShuJu", "BASE", "java.lang.String", ""));

    /**
     * 会话记录列表（方圆属性成员原名：会话记录列表）
     */
    @Schema(
            title = "会话记录列表",
            description = "会话记录列表",
            example = "[]"
    )
    @GromaMeta(
            id = "1afcce5747e0485f870bfb3241023b5a",
            zhName = "会话记录列表",
            kind = "FIELD"
    )
    private List<SessionRecordEntity> sessionRecordList = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 会话数据（方圆属性成员原名：会话数据）
     */
    @Schema(
            title = "会话数据",
            description = "会话数据",
            example = "huiHuaShuJu"
    )
    @GromaMeta(
            id = "288f6b8cbc684a5991a6c3572bc5c6d4",
            zhName = "会话数据",
            kind = "FIELD"
    )
    private String huiHuaShuJu = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public SessionRecordManagerEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "SessionRecordManager";
    }

    @Override
    public String getTypeZhName() {
        return "会话记录管理";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public List<SessionRecordEntity> getSessionRecordList() {
        return this.sessionRecordList;
    }

    /**
     * 写入会话记录列表并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSessionRecordList(List<SessionRecordEntity> value, GromaWorldContext ctx) {
        if (this.sessionRecordList == value) {
            return;
        }
        List<SessionRecordEntity> before = this.sessionRecordList;
        this.sessionRecordList = ObservableEntityList.observed(value, ctx.collectionSinkWithProxies(this, "1afcce5747e0485f870bfb3241023b5a", List.of("5761242298be45a4885a8850c654711b")));
        markDirty(0);
        ctx.onMemberChanged(this, "1afcce5747e0485f870bfb3241023b5a", before, value);
    }

    /**
     * 直接写入会话记录列表（不发事件；仅用于初始化与对象创建期）
     */
    public void setSessionRecordList(List<SessionRecordEntity> value) {
        this.sessionRecordList = value;
    }

    @Override
    public String getHuiHuaShuJu() {
        return this.huiHuaShuJu;
    }

    /**
     * 写入会话数据并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setHuiHuaShuJu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.huiHuaShuJu, value)) {
            return;
        }
        String before = this.huiHuaShuJu;
        this.huiHuaShuJu = value;
        markDirty(1);
        ctx.onMemberChanged(this, "288f6b8cbc684a5991a6c3572bc5c6d4", before, value);
    }

    /**
     * 直接写入会话数据（不发事件；仅用于初始化与对象创建期）
     */
    public void setHuiHuaShuJu(String value) {
        this.huiHuaShuJu = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "1afcce5747e0485f870bfb3241023b5a" -> {
                return this.sessionRecordList;
            }
            case "288f6b8cbc684a5991a6c3572bc5c6d4" -> {
                return this.huiHuaShuJu;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "1afcce5747e0485f870bfb3241023b5a" -> {
                this.setSessionRecordList((List<SessionRecordEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "288f6b8cbc684a5991a6c3572bc5c6d4" -> {
                this.setHuiHuaShuJu(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public SessionRecordManagerEntity copy(GromaWorldContext ctx) {
        SessionRecordManagerEntity copy = new SessionRecordManagerEntity(ctx.nextInstanceId("SessionRecordManager"));
        copy.openCreation();
        copy.setSessionRecordList(this.getSessionRecordList());
        copy.setHuiHuaShuJu(this.getHuiHuaShuJu());
        ctx.register(copy);
        return copy;
    }
}
