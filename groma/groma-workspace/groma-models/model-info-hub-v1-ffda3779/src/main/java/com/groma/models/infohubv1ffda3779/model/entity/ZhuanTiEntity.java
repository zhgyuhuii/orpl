package com.groma.models.infohubv1ffda3779.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.api.ZhuanTiReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 专题实体（方圆对象类型原名：专题）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>专题ID（zhuanTiId，BASE）</li>
 * <li>专题名称（zhuanTiName，BASE）</li>
 * <li>描述（miaoShu，BASE）</li>
 * <li>创建人（createRen，BASE）</li>
 * <li>报告模板要求（baoGaoMoBanYaoQiu，BASE）</li>
 * </ul>
 */
@Schema(
        title = "专题",
        description = "方圆对象类型：专题"
)
@GromaMeta(
        id = "TafdlnfrhNrXo4UhgqX",
        zhName = "专题",
        kind = "TYPE"
)
public class ZhuanTiEntity extends BaseSimEntity implements ZhuanTiReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("cdQ2V2YWJG9wkcTpBSB", "专题ID", "zhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("kg49bPWAE4juenHIODK", "专题名称", "zhuanTiName", "BASE", "java.lang.String", ""), new GromaMemberMeta("FlOtYPkDg14NsWq0RD6", "描述", "miaoShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("v6Gxq0BZK73xO1iLDk5", "创建人", "createRen", "BASE", "java.lang.String", ""), new GromaMemberMeta("BOpngaVhOP7naRsreZZ", "报告模板要求", "baoGaoMoBanYaoQiu", "BASE", "java.lang.String", ""));

    /**
     * 专题ID（方圆属性成员原名：专题ID）
     */
    @Schema(
            title = "专题ID",
            description = "专题ID",
            example = "zhuanTiId"
    )
    @GromaMeta(
            id = "cdQ2V2YWJG9wkcTpBSB",
            zhName = "专题ID",
            kind = "FIELD"
    )
    private String zhuanTiId = "";

    /**
     * 专题名称（方圆属性成员原名：专题名称）
     */
    @Schema(
            title = "专题名称",
            description = "专题名称",
            example = "zhuanTiName"
    )
    @GromaMeta(
            id = "kg49bPWAE4juenHIODK",
            zhName = "专题名称",
            kind = "FIELD"
    )
    private String zhuanTiName = "";

    /**
     * 描述（方圆属性成员原名：描述）
     */
    @Schema(
            title = "描述",
            description = "描述",
            example = "miaoShu"
    )
    @GromaMeta(
            id = "FlOtYPkDg14NsWq0RD6",
            zhName = "描述",
            kind = "FIELD"
    )
    private String miaoShu = "";

    /**
     * 创建人（方圆属性成员原名：创建人）
     */
    @Schema(
            title = "创建人",
            description = "创建人",
            example = "createRen"
    )
    @GromaMeta(
            id = "v6Gxq0BZK73xO1iLDk5",
            zhName = "创建人",
            kind = "FIELD"
    )
    private String createRen = "";

    /**
     * 报告模板要求（方圆属性成员原名：报告模板要求）
     */
    @Schema(
            title = "报告模板要求",
            description = "报告模板要求",
            example = "baoGaoMoBanYaoQiu"
    )
    @GromaMeta(
            id = "BOpngaVhOP7naRsreZZ",
            zhName = "报告模板要求",
            kind = "FIELD"
    )
    private String baoGaoMoBanYaoQiu = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ZhuanTiEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ZhuanTi";
    }

    @Override
    public String getTypeZhName() {
        return "专题";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getZhuanTiId() {
        return this.zhuanTiId;
    }

    /**
     * 写入专题ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhuanTiId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhuanTiId, value)) {
            return;
        }
        String before = this.zhuanTiId;
        this.zhuanTiId = value;
        markDirty(0);
        ctx.onMemberChanged(this, "cdQ2V2YWJG9wkcTpBSB", before, value);
    }

    /**
     * 直接写入专题ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhuanTiId(String value) {
        this.zhuanTiId = value;
    }

    @Override
    public String getZhuanTiName() {
        return this.zhuanTiName;
    }

    /**
     * 写入专题名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhuanTiName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhuanTiName, value)) {
            return;
        }
        String before = this.zhuanTiName;
        this.zhuanTiName = value;
        markDirty(1);
        ctx.onMemberChanged(this, "kg49bPWAE4juenHIODK", before, value);
    }

    /**
     * 直接写入专题名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhuanTiName(String value) {
        this.zhuanTiName = value;
    }

    @Override
    public String getMiaoShu() {
        return this.miaoShu;
    }

    /**
     * 写入描述并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setMiaoShu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.miaoShu, value)) {
            return;
        }
        String before = this.miaoShu;
        this.miaoShu = value;
        markDirty(2);
        ctx.onMemberChanged(this, "FlOtYPkDg14NsWq0RD6", before, value);
    }

    /**
     * 直接写入描述（不发事件；仅用于初始化与对象创建期）
     */
    public void setMiaoShu(String value) {
        this.miaoShu = value;
    }

    @Override
    public String getCreateRen() {
        return this.createRen;
    }

    /**
     * 写入创建人并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCreateRen(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.createRen, value)) {
            return;
        }
        String before = this.createRen;
        this.createRen = value;
        markDirty(3);
        ctx.onMemberChanged(this, "v6Gxq0BZK73xO1iLDk5", before, value);
    }

    /**
     * 直接写入创建人（不发事件；仅用于初始化与对象创建期）
     */
    public void setCreateRen(String value) {
        this.createRen = value;
    }

    @Override
    public String getBaoGaoMoBanYaoQiu() {
        return this.baoGaoMoBanYaoQiu;
    }

    /**
     * 写入报告模板要求并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBaoGaoMoBanYaoQiu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.baoGaoMoBanYaoQiu, value)) {
            return;
        }
        String before = this.baoGaoMoBanYaoQiu;
        this.baoGaoMoBanYaoQiu = value;
        markDirty(4);
        ctx.onMemberChanged(this, "BOpngaVhOP7naRsreZZ", before, value);
    }

    /**
     * 直接写入报告模板要求（不发事件；仅用于初始化与对象创建期）
     */
    public void setBaoGaoMoBanYaoQiu(String value) {
        this.baoGaoMoBanYaoQiu = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "cdQ2V2YWJG9wkcTpBSB" -> {
                return this.zhuanTiId;
            }
            case "kg49bPWAE4juenHIODK" -> {
                return this.zhuanTiName;
            }
            case "FlOtYPkDg14NsWq0RD6" -> {
                return this.miaoShu;
            }
            case "v6Gxq0BZK73xO1iLDk5" -> {
                return this.createRen;
            }
            case "BOpngaVhOP7naRsreZZ" -> {
                return this.baoGaoMoBanYaoQiu;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "cdQ2V2YWJG9wkcTpBSB" -> {
                this.setZhuanTiId(GromaValues.toText(value), ctx);
            }
            case "kg49bPWAE4juenHIODK" -> {
                this.setZhuanTiName(GromaValues.toText(value), ctx);
            }
            case "FlOtYPkDg14NsWq0RD6" -> {
                this.setMiaoShu(GromaValues.toText(value), ctx);
            }
            case "v6Gxq0BZK73xO1iLDk5" -> {
                this.setCreateRen(GromaValues.toText(value), ctx);
            }
            case "BOpngaVhOP7naRsreZZ" -> {
                this.setBaoGaoMoBanYaoQiu(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ZhuanTiEntity copy(GromaWorldContext ctx) {
        ZhuanTiEntity copy = new ZhuanTiEntity(ctx.nextInstanceId("ZhuanTi"));
        copy.openCreation();
        copy.setZhuanTiId(this.getZhuanTiId());
        copy.setZhuanTiName(this.getZhuanTiName());
        copy.setMiaoShu(this.getMiaoShu());
        copy.setCreateRen(this.getCreateRen());
        copy.setBaoGaoMoBanYaoQiu(this.getBaoGaoMoBanYaoQiu());
        ctx.register(copy);
        return copy;
    }
}
