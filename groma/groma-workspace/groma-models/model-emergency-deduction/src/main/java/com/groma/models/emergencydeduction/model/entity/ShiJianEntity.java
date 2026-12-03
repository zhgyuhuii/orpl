package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.IShiJianEntity;
import com.groma.models.emergencydeduction.model.entity.api.ShiJianReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 事件实体（方圆对象类型原名：事件）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>时间（time，BASE）</li>
 * <li>事件内容（shiJianContent，BASE）</li>
 * <li>事件级别（shiJianJiBie，REF）</li>
 * <li>事件图片（shiJianTuPian，BASE）</li>
 * <li>事件链接（shiJianLianJie，BASE）</li>
 * </ul>
 */
@Schema(
        title = "事件",
        description = "方圆对象类型：事件"
)
@GromaMeta(
        id = "DjVavK9aSh7j1B44r8S",
        zhName = "事件",
        kind = "TYPE"
)
public class ShiJianEntity extends BaseSimEntity implements ShiJianReadOnly, IShiJianEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("WehqsYqK7ROuCh9WPg2", "时间", "time", "BASE", "long", ""), new GromaMemberMeta("DE0tPmPlGlspbgbSDOq", "事件内容", "shiJianContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("e36IPqDgafCsXGZCn4I", "事件级别", "shiJianJiBie", "REF", "java.lang.Object", ""), new GromaMemberMeta("UvnKkHK4lFZ87MEyxIs", "事件图片", "shiJianTuPian", "BASE", "java.lang.String", ""), new GromaMemberMeta("rh15oM5LYVPZeGoW9Wa", "事件链接", "shiJianLianJie", "BASE", "java.lang.String", ""));

    /**
     * 时间（方圆属性成员原名：时间）
     */
    @Schema(
            title = "时间",
            description = "时间",
            example = "0"
    )
    @GromaMeta(
            id = "WehqsYqK7ROuCh9WPg2",
            zhName = "时间",
            kind = "FIELD"
    )
    private long time = 0L;

    /**
     * 事件内容（方圆属性成员原名：事件内容）
     */
    @Schema(
            title = "事件内容",
            description = "事件内容",
            example = "shiJianContent"
    )
    @GromaMeta(
            id = "DE0tPmPlGlspbgbSDOq",
            zhName = "事件内容",
            kind = "FIELD"
    )
    private String shiJianContent = "";

    /**
     * 事件级别（方圆对象成员原名：事件级别） 默认值：普通
     */
    @Schema(
            title = "事件级别",
            description = "事件级别；默认值：普通",
            example = "shiJianJiBie_01"
    )
    @GromaMeta(
            id = "e36IPqDgafCsXGZCn4I",
            zhName = "事件级别",
            kind = "FIELD"
    )
    private Object shiJianJiBie = null;

    /**
     * 事件图片（方圆属性成员原名：事件图片）
     */
    @Schema(
            title = "事件图片",
            description = "事件图片",
            example = "shiJianTuPian"
    )
    @GromaMeta(
            id = "UvnKkHK4lFZ87MEyxIs",
            zhName = "事件图片",
            kind = "FIELD"
    )
    private String shiJianTuPian = "";

    /**
     * 事件链接（方圆属性成员原名：事件链接）
     */
    @Schema(
            title = "事件链接",
            description = "事件链接",
            example = "shiJianLianJie"
    )
    @GromaMeta(
            id = "rh15oM5LYVPZeGoW9Wa",
            zhName = "事件链接",
            kind = "FIELD"
    )
    private String shiJianLianJie = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ShiJianEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ShiJian";
    }

    @Override
    public String getTypeZhName() {
        return "事件";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public long getTime() {
        return this.time;
    }

    /**
     * 写入时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setTime(long value, GromaWorldContext ctx) {
        if (this.time == value) {
            return;
        }
        long before = this.time;
        this.time = value;
        markDirty(0);
        ctx.onMemberChanged(this, "WehqsYqK7ROuCh9WPg2", before, value);
    }

    /**
     * 直接写入时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setTime(long value) {
        this.time = value;
    }

    @Override
    public String getShiJianContent() {
        return this.shiJianContent;
    }

    /**
     * 写入事件内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShiJianContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shiJianContent, value)) {
            return;
        }
        String before = this.shiJianContent;
        this.shiJianContent = value;
        markDirty(1);
        ctx.onMemberChanged(this, "DE0tPmPlGlspbgbSDOq", before, value);
    }

    /**
     * 直接写入事件内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiJianContent(String value) {
        this.shiJianContent = value;
    }

    @Override
    public Object getShiJianJiBie() {
        return this.shiJianJiBie;
    }

    /**
     * 写入事件级别并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShiJianJiBie(Object value, GromaWorldContext ctx) {
        if (this.shiJianJiBie == value) {
            return;
        }
        Object before = this.shiJianJiBie;
        this.shiJianJiBie = value;
        markDirty(2);
        ctx.onMemberChanged(this, "e36IPqDgafCsXGZCn4I", before, value);
    }

    @Override
    public String getShiJianTuPian() {
        return this.shiJianTuPian;
    }

    /**
     * 写入事件图片并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShiJianTuPian(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shiJianTuPian, value)) {
            return;
        }
        String before = this.shiJianTuPian;
        this.shiJianTuPian = value;
        markDirty(3);
        ctx.onMemberChanged(this, "UvnKkHK4lFZ87MEyxIs", before, value);
    }

    /**
     * 直接写入事件图片（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiJianTuPian(String value) {
        this.shiJianTuPian = value;
    }

    @Override
    public String getShiJianLianJie() {
        return this.shiJianLianJie;
    }

    /**
     * 写入事件链接并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShiJianLianJie(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shiJianLianJie, value)) {
            return;
        }
        String before = this.shiJianLianJie;
        this.shiJianLianJie = value;
        markDirty(4);
        ctx.onMemberChanged(this, "rh15oM5LYVPZeGoW9Wa", before, value);
    }

    /**
     * 直接写入事件链接（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiJianLianJie(String value) {
        this.shiJianLianJie = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "WehqsYqK7ROuCh9WPg2" -> {
                return this.time;
            }
            case "DE0tPmPlGlspbgbSDOq" -> {
                return this.shiJianContent;
            }
            case "e36IPqDgafCsXGZCn4I" -> {
                return this.shiJianJiBie;
            }
            case "UvnKkHK4lFZ87MEyxIs" -> {
                return this.shiJianTuPian;
            }
            case "rh15oM5LYVPZeGoW9Wa" -> {
                return this.shiJianLianJie;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "WehqsYqK7ROuCh9WPg2" -> {
                this.setTime(GromaValues.toLong(value), ctx);
            }
            case "DE0tPmPlGlspbgbSDOq" -> {
                this.setShiJianContent(GromaValues.toText(value), ctx);
            }
            case "e36IPqDgafCsXGZCn4I" -> {
                this.setShiJianJiBie((Object) GromaValues.decode(value, ctx), ctx);
            }
            case "UvnKkHK4lFZ87MEyxIs" -> {
                this.setShiJianTuPian(GromaValues.toText(value), ctx);
            }
            case "rh15oM5LYVPZeGoW9Wa" -> {
                this.setShiJianLianJie(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ShiJianEntity copy(GromaWorldContext ctx) {
        ShiJianEntity copy = new ShiJianEntity(ctx.nextInstanceId("ShiJian"));
        copy.openCreation();
        copy.setTime(this.getTime());
        copy.setShiJianContent(this.getShiJianContent());
        copy.setShiJianJiBie(this.getShiJianJiBie(), ctx);
        copy.setShiJianTuPian(this.getShiJianTuPian());
        copy.setShiJianLianJie(this.getShiJianLianJie());
        ctx.register(copy);
        return copy;
    }
}
