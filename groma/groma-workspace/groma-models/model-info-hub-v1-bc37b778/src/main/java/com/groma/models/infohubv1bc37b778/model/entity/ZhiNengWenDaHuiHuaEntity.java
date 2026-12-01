package com.groma.models.infohubv1bc37b778.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.api.ZhiNengWenDaHuiHuaReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 智能问答会话实体（方圆对象类型原名：智能问答会话）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>会话ID（huiHuaId，BASE）</li>
 * <li>提问人（tiWenRen，BASE）</li>
 * <li>问题（wenTi，BASE）</li>
 * <li>选择专题（xuanZeZhuanTi，BASE）</li>
 * <li>生成报告（generateBaoGao，BASE）</li>
 * <li>提问时间（tiWenTime，BASE）</li>
 * </ul>
 */
@Schema(
        title = "智能问答会话",
        description = "方圆对象类型：智能问答会话"
)
@GromaMeta(
        id = "fX5L6LaNuaEzcA6LMaS",
        zhName = "智能问答会话",
        kind = "TYPE"
)
public class ZhiNengWenDaHuiHuaEntity extends BaseSimEntity implements ZhiNengWenDaHuiHuaReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("dV4KAV5BlL4BWjaPsRS", "会话ID", "huiHuaId", "BASE", "java.lang.String", ""), new GromaMemberMeta("xYNvo3ssgPcXOZTSvGu", "提问人", "tiWenRen", "BASE", "java.lang.String", ""), new GromaMemberMeta("QTfBDPbRZ3Z9wXx6C07", "问题", "wenTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("j2FFv92xnNFzMLW5ZjQ", "选择专题", "xuanZeZhuanTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("rbBJ1VTNAvy30QG6m7n", "生成报告", "generateBaoGao", "BASE", "java.lang.String", ""), new GromaMemberMeta("qlNGhOYVvcct2OKvZP8", "提问时间", "tiWenTime", "BASE", "long", ""));

    /**
     * 会话ID（方圆属性成员原名：会话ID）
     */
    @Schema(
            title = "会话ID",
            description = "会话ID",
            example = "huiHuaId"
    )
    @GromaMeta(
            id = "dV4KAV5BlL4BWjaPsRS",
            zhName = "会话ID",
            kind = "FIELD"
    )
    private String huiHuaId = "";

    /**
     * 提问人（方圆属性成员原名：提问人）
     */
    @Schema(
            title = "提问人",
            description = "提问人",
            example = "tiWenRen"
    )
    @GromaMeta(
            id = "xYNvo3ssgPcXOZTSvGu",
            zhName = "提问人",
            kind = "FIELD"
    )
    private String tiWenRen = "";

    /**
     * 问题（方圆属性成员原名：问题）
     */
    @Schema(
            title = "问题",
            description = "问题",
            example = "wenTi"
    )
    @GromaMeta(
            id = "QTfBDPbRZ3Z9wXx6C07",
            zhName = "问题",
            kind = "FIELD"
    )
    private String wenTi = "";

    /**
     * 选择专题（方圆属性成员原名：选择专题）
     */
    @Schema(
            title = "选择专题",
            description = "选择专题",
            example = "xuanZeZhuanTi"
    )
    @GromaMeta(
            id = "j2FFv92xnNFzMLW5ZjQ",
            zhName = "选择专题",
            kind = "FIELD"
    )
    private String xuanZeZhuanTi = "";

    /**
     * 生成报告（方圆属性成员原名：生成报告）
     */
    @Schema(
            title = "生成报告",
            description = "生成报告",
            example = "generateBaoGao"
    )
    @GromaMeta(
            id = "rbBJ1VTNAvy30QG6m7n",
            zhName = "生成报告",
            kind = "FIELD"
    )
    private String generateBaoGao = "";

    /**
     * 提问时间（方圆属性成员原名：提问时间）
     */
    @Schema(
            title = "提问时间",
            description = "提问时间",
            example = "0"
    )
    @GromaMeta(
            id = "qlNGhOYVvcct2OKvZP8",
            zhName = "提问时间",
            kind = "FIELD"
    )
    private long tiWenTime = 0L;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ZhiNengWenDaHuiHuaEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ZhiNengWenDaHuiHua";
    }

    @Override
    public String getTypeZhName() {
        return "智能问答会话";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getHuiHuaId() {
        return this.huiHuaId;
    }

    /**
     * 写入会话ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setHuiHuaId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.huiHuaId, value)) {
            return;
        }
        String before = this.huiHuaId;
        this.huiHuaId = value;
        markDirty(0);
        ctx.onMemberChanged(this, "dV4KAV5BlL4BWjaPsRS", before, value);
    }

    /**
     * 直接写入会话ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setHuiHuaId(String value) {
        this.huiHuaId = value;
    }

    @Override
    public String getTiWenRen() {
        return this.tiWenRen;
    }

    /**
     * 写入提问人并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTiWenRen(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.tiWenRen, value)) {
            return;
        }
        String before = this.tiWenRen;
        this.tiWenRen = value;
        markDirty(1);
        ctx.onMemberChanged(this, "xYNvo3ssgPcXOZTSvGu", before, value);
    }

    /**
     * 直接写入提问人（不发事件；仅用于初始化与对象创建期）
     */
    public void setTiWenRen(String value) {
        this.tiWenRen = value;
    }

    @Override
    public String getWenTi() {
        return this.wenTi;
    }

    /**
     * 写入问题并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setWenTi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.wenTi, value)) {
            return;
        }
        String before = this.wenTi;
        this.wenTi = value;
        markDirty(2);
        ctx.onMemberChanged(this, "QTfBDPbRZ3Z9wXx6C07", before, value);
    }

    /**
     * 直接写入问题（不发事件；仅用于初始化与对象创建期）
     */
    public void setWenTi(String value) {
        this.wenTi = value;
    }

    @Override
    public String getXuanZeZhuanTi() {
        return this.xuanZeZhuanTi;
    }

    /**
     * 写入选择专题并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXuanZeZhuanTi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.xuanZeZhuanTi, value)) {
            return;
        }
        String before = this.xuanZeZhuanTi;
        this.xuanZeZhuanTi = value;
        markDirty(3);
        ctx.onMemberChanged(this, "j2FFv92xnNFzMLW5ZjQ", before, value);
    }

    /**
     * 直接写入选择专题（不发事件；仅用于初始化与对象创建期）
     */
    public void setXuanZeZhuanTi(String value) {
        this.xuanZeZhuanTi = value;
    }

    @Override
    public String getGenerateBaoGao() {
        return this.generateBaoGao;
    }

    /**
     * 写入生成报告并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGenerateBaoGao(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.generateBaoGao, value)) {
            return;
        }
        String before = this.generateBaoGao;
        this.generateBaoGao = value;
        markDirty(4);
        ctx.onMemberChanged(this, "rbBJ1VTNAvy30QG6m7n", before, value);
    }

    /**
     * 直接写入生成报告（不发事件；仅用于初始化与对象创建期）
     */
    public void setGenerateBaoGao(String value) {
        this.generateBaoGao = value;
    }

    @Override
    public long getTiWenTime() {
        return this.tiWenTime;
    }

    /**
     * 写入提问时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTiWenTime(long value, GromaWorldContext ctx) {
        if (this.tiWenTime == value) {
            return;
        }
        long before = this.tiWenTime;
        this.tiWenTime = value;
        markDirty(5);
        ctx.onMemberChanged(this, "qlNGhOYVvcct2OKvZP8", before, value);
    }

    /**
     * 直接写入提问时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setTiWenTime(long value) {
        this.tiWenTime = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "dV4KAV5BlL4BWjaPsRS" -> {
                return this.huiHuaId;
            }
            case "xYNvo3ssgPcXOZTSvGu" -> {
                return this.tiWenRen;
            }
            case "QTfBDPbRZ3Z9wXx6C07" -> {
                return this.wenTi;
            }
            case "j2FFv92xnNFzMLW5ZjQ" -> {
                return this.xuanZeZhuanTi;
            }
            case "rbBJ1VTNAvy30QG6m7n" -> {
                return this.generateBaoGao;
            }
            case "qlNGhOYVvcct2OKvZP8" -> {
                return this.tiWenTime;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "dV4KAV5BlL4BWjaPsRS" -> {
                this.setHuiHuaId(GromaValues.toText(value), ctx);
            }
            case "xYNvo3ssgPcXOZTSvGu" -> {
                this.setTiWenRen(GromaValues.toText(value), ctx);
            }
            case "QTfBDPbRZ3Z9wXx6C07" -> {
                this.setWenTi(GromaValues.toText(value), ctx);
            }
            case "j2FFv92xnNFzMLW5ZjQ" -> {
                this.setXuanZeZhuanTi(GromaValues.toText(value), ctx);
            }
            case "rbBJ1VTNAvy30QG6m7n" -> {
                this.setGenerateBaoGao(GromaValues.toText(value), ctx);
            }
            case "qlNGhOYVvcct2OKvZP8" -> {
                this.setTiWenTime(GromaValues.toLong(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ZhiNengWenDaHuiHuaEntity copy(GromaWorldContext ctx) {
        ZhiNengWenDaHuiHuaEntity copy = new ZhiNengWenDaHuiHuaEntity(ctx.nextInstanceId("ZhiNengWenDaHuiHua"));
        copy.openCreation();
        copy.setHuiHuaId(this.getHuiHuaId());
        copy.setTiWenRen(this.getTiWenRen());
        copy.setWenTi(this.getWenTi());
        copy.setXuanZeZhuanTi(this.getXuanZeZhuanTi());
        copy.setGenerateBaoGao(this.getGenerateBaoGao());
        copy.setTiWenTime(this.getTiWenTime());
        ctx.register(copy);
        return copy;
    }
}
