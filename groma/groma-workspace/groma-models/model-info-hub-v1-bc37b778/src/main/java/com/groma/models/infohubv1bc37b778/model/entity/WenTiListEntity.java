package com.groma.models.infohubv1bc37b778.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.api.WenTiListReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 问题列表实体（方圆对象类型原名：问题列表）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>问题内容（wenTiContent，BASE）</li>
 * <li>用户角色（yongHuJiaoSe，BASE）</li>
 * </ul>
 */
@Schema(
        title = "问题列表",
        description = "方圆对象类型：问题列表"
)
@GromaMeta(
        id = "0qUCMFSWKvZjP97JFfb",
        zhName = "问题列表",
        kind = "TYPE"
)
public class WenTiListEntity extends BaseSimEntity implements WenTiListReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("wG4XbonRfc4kgShWOAa", "问题内容", "wenTiContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("boo3YQZ12bD3RKvGyhZ", "用户角色", "yongHuJiaoSe", "BASE", "java.lang.String", ""));

    /**
     * 问题内容（方圆属性成员原名：问题内容）
     */
    @Schema(
            title = "问题内容",
            description = "问题内容",
            example = "wenTiContent"
    )
    @GromaMeta(
            id = "wG4XbonRfc4kgShWOAa",
            zhName = "问题内容",
            kind = "FIELD"
    )
    private String wenTiContent = "";

    /**
     * 用户角色（方圆属性成员原名：用户角色）
     */
    @Schema(
            title = "用户角色",
            description = "用户角色",
            example = "yongHuJiaoSe"
    )
    @GromaMeta(
            id = "boo3YQZ12bD3RKvGyhZ",
            zhName = "用户角色",
            kind = "FIELD"
    )
    private String yongHuJiaoSe = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public WenTiListEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "WenTiList";
    }

    @Override
    public String getTypeZhName() {
        return "问题列表";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getWenTiContent() {
        return this.wenTiContent;
    }

    /**
     * 写入问题内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setWenTiContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.wenTiContent, value)) {
            return;
        }
        String before = this.wenTiContent;
        this.wenTiContent = value;
        markDirty(0);
        ctx.onMemberChanged(this, "wG4XbonRfc4kgShWOAa", before, value);
    }

    /**
     * 直接写入问题内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setWenTiContent(String value) {
        this.wenTiContent = value;
    }

    @Override
    public String getYongHuJiaoSe() {
        return this.yongHuJiaoSe;
    }

    /**
     * 写入用户角色并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setYongHuJiaoSe(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.yongHuJiaoSe, value)) {
            return;
        }
        String before = this.yongHuJiaoSe;
        this.yongHuJiaoSe = value;
        markDirty(1);
        ctx.onMemberChanged(this, "boo3YQZ12bD3RKvGyhZ", before, value);
    }

    /**
     * 直接写入用户角色（不发事件；仅用于初始化与对象创建期）
     */
    public void setYongHuJiaoSe(String value) {
        this.yongHuJiaoSe = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "wG4XbonRfc4kgShWOAa" -> {
                return this.wenTiContent;
            }
            case "boo3YQZ12bD3RKvGyhZ" -> {
                return this.yongHuJiaoSe;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "wG4XbonRfc4kgShWOAa" -> {
                this.setWenTiContent(GromaValues.toText(value), ctx);
            }
            case "boo3YQZ12bD3RKvGyhZ" -> {
                this.setYongHuJiaoSe(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public WenTiListEntity copy(GromaWorldContext ctx) {
        WenTiListEntity copy = new WenTiListEntity(ctx.nextInstanceId("WenTiList"));
        copy.openCreation();
        copy.setWenTiContent(this.getWenTiContent());
        copy.setYongHuJiaoSe(this.getYongHuJiaoSe());
        ctx.register(copy);
        return copy;
    }
}
