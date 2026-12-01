package com.groma.models.emergencydeductionbe0c4252.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.DaYinReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 打印实体（方圆对象类型原名：打印）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>打印内容（daYinContent，BASE）</li>
 * </ul>
 */
@Schema(
        title = "打印",
        description = "方圆对象类型：打印"
)
@GromaMeta(
        id = "4cdb5f95ea7f4ccaa8f82295cb05243d",
        zhName = "打印",
        kind = "TYPE"
)
public class DaYinEntity extends BaseSimEntity implements DaYinReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("e7fa6a44d262465fb8da7319b543facc", "打印内容", "daYinContent", "BASE", "java.lang.String", ""));

    /**
     * 打印内容（方圆属性成员原名：打印内容）
     */
    @Schema(
            title = "打印内容",
            description = "打印内容",
            example = "daYinContent"
    )
    @GromaMeta(
            id = "e7fa6a44d262465fb8da7319b543facc",
            zhName = "打印内容",
            kind = "FIELD"
    )
    private String daYinContent = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public DaYinEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "DaYin";
    }

    @Override
    public String getTypeZhName() {
        return "打印";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getDaYinContent() {
        return this.daYinContent;
    }

    /**
     * 写入打印内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setDaYinContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.daYinContent, value)) {
            return;
        }
        String before = this.daYinContent;
        this.daYinContent = value;
        markDirty(0);
        ctx.onMemberChanged(this, "e7fa6a44d262465fb8da7319b543facc", before, value);
    }

    /**
     * 直接写入打印内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setDaYinContent(String value) {
        this.daYinContent = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "e7fa6a44d262465fb8da7319b543facc" -> {
                return this.daYinContent;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "e7fa6a44d262465fb8da7319b543facc" -> {
                this.setDaYinContent(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public DaYinEntity copy(GromaWorldContext ctx) {
        DaYinEntity copy = new DaYinEntity(ctx.nextInstanceId("DaYin"));
        copy.openCreation();
        copy.setDaYinContent(this.getDaYinContent());
        ctx.register(copy);
        return copy;
    }
}
