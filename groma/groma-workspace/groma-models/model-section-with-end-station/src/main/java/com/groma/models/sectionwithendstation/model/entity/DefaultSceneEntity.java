package com.groma.models.sectionwithendstation.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.sectionwithendstation.model.entity.api.DefaultSceneReadOnly;
import com.groma.models.sectionwithendstation.model.entity.api.IDefaultSceneEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 默认场景实体（方圆对象类型原名：默认场景）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>文本1（text1，BASE）</li>
 * </ul>
 * 事件接线（类型设计视图）：
 * <ul>
 * <li>当文本1 发生【对象出现(a)】 时，启动过程「时间有关过程」</li>
 * <li>当文本1 发生【值变化(v)】 时，启动过程「算子过程」</li>
 * </ul>
 */
@Schema(
        title = "默认场景",
        description = "方圆对象类型：默认场景"
)
@GromaMeta(
        id = "JERevRDeQAIXE5xb41k",
        zhName = "默认场景",
        kind = "TYPE"
)
public class DefaultSceneEntity extends BaseSimEntity implements DefaultSceneReadOnly, IDefaultSceneEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("c4020ffa71cd4207af33e1546e5f1ad1", "文本1", "text1", "BASE", "java.lang.String", ""));

    /**
     * 文本1（方圆属性成员原名：文本1）
     * 事件触发关系：当文本1 发生【对象出现(a)】 时，启动过程「时间有关过程」
     * 事件触发关系：当文本1 发生【值变化(v)】 时，启动过程「算子过程」
     */
    @Schema(
            title = "文本1",
            description = "文本1",
            example = "text1"
    )
    @GromaMeta(
            id = "c4020ffa71cd4207af33e1546e5f1ad1",
            zhName = "文本1",
            kind = "FIELD"
    )
    private String text1 = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public DefaultSceneEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "DefaultScene";
    }

    @Override
    public String getTypeZhName() {
        return "默认场景";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getText1() {
        return this.text1;
    }

    /**
     * 写入文本1并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setText1(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.text1, value)) {
            return;
        }
        String before = this.text1;
        this.text1 = value;
        markDirty(0);
        ctx.onMemberChanged(this, "c4020ffa71cd4207af33e1546e5f1ad1", before, value);
    }

    /**
     * 直接写入文本1（不发事件；仅用于初始化与对象创建期）
     */
    public void setText1(String value) {
        this.text1 = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "c4020ffa71cd4207af33e1546e5f1ad1" -> {
                return this.text1;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "c4020ffa71cd4207af33e1546e5f1ad1" -> {
                this.setText1(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public DefaultSceneEntity copy(GromaWorldContext ctx) {
        DefaultSceneEntity copy = new DefaultSceneEntity(ctx.nextInstanceId("DefaultScene"));
        copy.openCreation();
        copy.setText1(this.getText1());
        ctx.register(copy);
        return copy;
    }
}
