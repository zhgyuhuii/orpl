package com.groma.models.infohubv1bc37b778.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.api.JianSuoReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 检索实体（方圆对象类型原名：检索）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>检索ID（jianSuoId，BASE）</li>
 * <li>检索人（jianSuoRen，BASE）</li>
 * <li>检索词（jianSuoCi，BASE）</li>
 * <li>所属专题（suoShuZhuanTi，BASE）</li>
 * <li>检索时间（jianSuoTime，BASE）</li>
 * <li>结果数量（resultCount，BASE）</li>
 * </ul>
 */
@Schema(
        title = "检索",
        description = "方圆对象类型：检索"
)
@GromaMeta(
        id = "tRJdGqYmnfwAy85MANi",
        zhName = "检索",
        kind = "TYPE"
)
public class JianSuoEntity extends BaseSimEntity implements JianSuoReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("vQ9Q61lNpo0qgqeqyAq", "检索ID", "jianSuoId", "BASE", "java.lang.String", ""), new GromaMemberMeta("QYHRJCNOotiZ2pEsp5q", "检索人", "jianSuoRen", "BASE", "java.lang.String", ""), new GromaMemberMeta("OsbATAREwaUznXMr3KX", "检索词", "jianSuoCi", "BASE", "java.lang.String", ""), new GromaMemberMeta("wMr1Z6Qn7Djurud2Ie9", "所属专题", "suoShuZhuanTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("QAbh7lGj2bomwFJNNmy", "检索时间", "jianSuoTime", "BASE", "long", ""), new GromaMemberMeta("yeOhLO9e7YK5OFw0eVW", "结果数量", "resultCount", "BASE", "double", ""));

    /**
     * 检索ID（方圆属性成员原名：检索ID）
     */
    @Schema(
            title = "检索ID",
            description = "检索ID",
            example = "jianSuoId"
    )
    @GromaMeta(
            id = "vQ9Q61lNpo0qgqeqyAq",
            zhName = "检索ID",
            kind = "FIELD"
    )
    private String jianSuoId = "";

    /**
     * 检索人（方圆属性成员原名：检索人）
     */
    @Schema(
            title = "检索人",
            description = "检索人",
            example = "jianSuoRen"
    )
    @GromaMeta(
            id = "QYHRJCNOotiZ2pEsp5q",
            zhName = "检索人",
            kind = "FIELD"
    )
    private String jianSuoRen = "";

    /**
     * 检索词（方圆属性成员原名：检索词）
     */
    @Schema(
            title = "检索词",
            description = "检索词",
            example = "jianSuoCi"
    )
    @GromaMeta(
            id = "OsbATAREwaUznXMr3KX",
            zhName = "检索词",
            kind = "FIELD"
    )
    private String jianSuoCi = "";

    /**
     * 所属专题（方圆属性成员原名：所属专题）
     */
    @Schema(
            title = "所属专题",
            description = "所属专题",
            example = "suoShuZhuanTi"
    )
    @GromaMeta(
            id = "wMr1Z6Qn7Djurud2Ie9",
            zhName = "所属专题",
            kind = "FIELD"
    )
    private String suoShuZhuanTi = "";

    /**
     * 检索时间（方圆属性成员原名：检索时间）
     */
    @Schema(
            title = "检索时间",
            description = "检索时间",
            example = "0"
    )
    @GromaMeta(
            id = "QAbh7lGj2bomwFJNNmy",
            zhName = "检索时间",
            kind = "FIELD"
    )
    private long jianSuoTime = 0L;

    /**
     * 结果数量（方圆属性成员原名：结果数量）
     */
    @Schema(
            title = "结果数量",
            description = "结果数量",
            example = "0.0"
    )
    @GromaMeta(
            id = "yeOhLO9e7YK5OFw0eVW",
            zhName = "结果数量",
            kind = "FIELD"
    )
    private double resultCount = 0.0D;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public JianSuoEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "JianSuo";
    }

    @Override
    public String getTypeZhName() {
        return "检索";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getJianSuoId() {
        return this.jianSuoId;
    }

    /**
     * 写入检索ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setJianSuoId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.jianSuoId, value)) {
            return;
        }
        String before = this.jianSuoId;
        this.jianSuoId = value;
        markDirty(0);
        ctx.onMemberChanged(this, "vQ9Q61lNpo0qgqeqyAq", before, value);
    }

    /**
     * 直接写入检索ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setJianSuoId(String value) {
        this.jianSuoId = value;
    }

    @Override
    public String getJianSuoRen() {
        return this.jianSuoRen;
    }

    /**
     * 写入检索人并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setJianSuoRen(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.jianSuoRen, value)) {
            return;
        }
        String before = this.jianSuoRen;
        this.jianSuoRen = value;
        markDirty(1);
        ctx.onMemberChanged(this, "QYHRJCNOotiZ2pEsp5q", before, value);
    }

    /**
     * 直接写入检索人（不发事件；仅用于初始化与对象创建期）
     */
    public void setJianSuoRen(String value) {
        this.jianSuoRen = value;
    }

    @Override
    public String getJianSuoCi() {
        return this.jianSuoCi;
    }

    /**
     * 写入检索词并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setJianSuoCi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.jianSuoCi, value)) {
            return;
        }
        String before = this.jianSuoCi;
        this.jianSuoCi = value;
        markDirty(2);
        ctx.onMemberChanged(this, "OsbATAREwaUznXMr3KX", before, value);
    }

    /**
     * 直接写入检索词（不发事件；仅用于初始化与对象创建期）
     */
    public void setJianSuoCi(String value) {
        this.jianSuoCi = value;
    }

    @Override
    public String getSuoShuZhuanTi() {
        return this.suoShuZhuanTi;
    }

    /**
     * 写入所属专题并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuoShuZhuanTi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.suoShuZhuanTi, value)) {
            return;
        }
        String before = this.suoShuZhuanTi;
        this.suoShuZhuanTi = value;
        markDirty(3);
        ctx.onMemberChanged(this, "wMr1Z6Qn7Djurud2Ie9", before, value);
    }

    /**
     * 直接写入所属专题（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuZhuanTi(String value) {
        this.suoShuZhuanTi = value;
    }

    @Override
    public long getJianSuoTime() {
        return this.jianSuoTime;
    }

    /**
     * 写入检索时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setJianSuoTime(long value, GromaWorldContext ctx) {
        if (this.jianSuoTime == value) {
            return;
        }
        long before = this.jianSuoTime;
        this.jianSuoTime = value;
        markDirty(4);
        ctx.onMemberChanged(this, "QAbh7lGj2bomwFJNNmy", before, value);
    }

    /**
     * 直接写入检索时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setJianSuoTime(long value) {
        this.jianSuoTime = value;
    }

    @Override
    public double getResultCount() {
        return this.resultCount;
    }

    /**
     * 写入结果数量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setResultCount(double value, GromaWorldContext ctx) {
        if (this.resultCount == value) {
            return;
        }
        double before = this.resultCount;
        this.resultCount = value;
        markDirty(5);
        ctx.onMemberChanged(this, "yeOhLO9e7YK5OFw0eVW", before, value);
    }

    /**
     * 直接写入结果数量（不发事件；仅用于初始化与对象创建期）
     */
    public void setResultCount(double value) {
        this.resultCount = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "vQ9Q61lNpo0qgqeqyAq" -> {
                return this.jianSuoId;
            }
            case "QYHRJCNOotiZ2pEsp5q" -> {
                return this.jianSuoRen;
            }
            case "OsbATAREwaUznXMr3KX" -> {
                return this.jianSuoCi;
            }
            case "wMr1Z6Qn7Djurud2Ie9" -> {
                return this.suoShuZhuanTi;
            }
            case "QAbh7lGj2bomwFJNNmy" -> {
                return this.jianSuoTime;
            }
            case "yeOhLO9e7YK5OFw0eVW" -> {
                return this.resultCount;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "vQ9Q61lNpo0qgqeqyAq" -> {
                this.setJianSuoId(GromaValues.toText(value), ctx);
            }
            case "QYHRJCNOotiZ2pEsp5q" -> {
                this.setJianSuoRen(GromaValues.toText(value), ctx);
            }
            case "OsbATAREwaUznXMr3KX" -> {
                this.setJianSuoCi(GromaValues.toText(value), ctx);
            }
            case "wMr1Z6Qn7Djurud2Ie9" -> {
                this.setSuoShuZhuanTi(GromaValues.toText(value), ctx);
            }
            case "QAbh7lGj2bomwFJNNmy" -> {
                this.setJianSuoTime(GromaValues.toLong(value), ctx);
            }
            case "yeOhLO9e7YK5OFw0eVW" -> {
                this.setResultCount(GromaValues.toDouble(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public JianSuoEntity copy(GromaWorldContext ctx) {
        JianSuoEntity copy = new JianSuoEntity(ctx.nextInstanceId("JianSuo"));
        copy.openCreation();
        copy.setJianSuoId(this.getJianSuoId());
        copy.setJianSuoRen(this.getJianSuoRen());
        copy.setJianSuoCi(this.getJianSuoCi());
        copy.setSuoShuZhuanTi(this.getSuoShuZhuanTi());
        copy.setJianSuoTime(this.getJianSuoTime());
        copy.setResultCount(this.getResultCount());
        ctx.register(copy);
        return copy;
    }
}
