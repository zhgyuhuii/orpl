package com.groma.models.infohubv1ffda3779.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.api.ZhengJuReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 证据实体（方圆对象类型原名：证据）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>所属报告（suoShuBaoGao，BASE）</li>
 * <li>采集时间（caiJiTime，BASE）</li>
 * <li>发布时间（faBuTime，BASE）</li>
 * <li>证据描述（zhengJuMiaoShu，BASE）</li>
 * <li>引用数据源（yinYongShuJuYuan，BASE）</li>
 * <li>原文链接（originalWenLianJie，BASE）</li>
 * <li>原文快照（originalWenKuaiZhao，BASE）</li>
 * <li>证据ID（zhengJuId，BASE）</li>
 * </ul>
 */
@Schema(
        title = "证据",
        description = "方圆对象类型：证据"
)
@GromaMeta(
        id = "BDKh2zZ2wwOZnv67n3E",
        zhName = "证据",
        kind = "TYPE"
)
public class ZhengJuEntity extends BaseSimEntity implements ZhengJuReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("d0ExK4jyRRgR1k6cUGz", "所属报告", "suoShuBaoGao", "BASE", "java.lang.String", ""), new GromaMemberMeta("WwHzStSaGlOuWHiPeMd", "采集时间", "caiJiTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("9VAcIL4aVud3uu0nHAE", "发布时间", "faBuTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("axtMgAvlLMpDdkXeFIm", "证据描述", "zhengJuMiaoShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("GJ8F8sXjXyOtYV9t22o", "引用数据源", "yinYongShuJuYuan", "BASE", "java.lang.String", ""), new GromaMemberMeta("Qk3ReFMej2qi3oxbriP", "原文链接", "originalWenLianJie", "BASE", "java.lang.String", ""), new GromaMemberMeta("25nCsiwyLgn3GkBfFzO", "原文快照", "originalWenKuaiZhao", "BASE", "java.lang.String", ""), new GromaMemberMeta("FwulVurSuA3iwXbJ9vd", "证据ID", "zhengJuId", "BASE", "java.lang.String", ""));

    /**
     * 所属报告（方圆属性成员原名：所属报告）
     */
    @Schema(
            title = "所属报告",
            description = "所属报告",
            example = "suoShuBaoGao"
    )
    @GromaMeta(
            id = "d0ExK4jyRRgR1k6cUGz",
            zhName = "所属报告",
            kind = "FIELD"
    )
    private String suoShuBaoGao = "";

    /**
     * 采集时间（方圆属性成员原名：采集时间）
     */
    @Schema(
            title = "采集时间",
            description = "采集时间",
            example = "caiJiTime"
    )
    @GromaMeta(
            id = "WwHzStSaGlOuWHiPeMd",
            zhName = "采集时间",
            kind = "FIELD"
    )
    private String caiJiTime = "";

    /**
     * 发布时间（方圆属性成员原名：发布时间）
     */
    @Schema(
            title = "发布时间",
            description = "发布时间",
            example = "faBuTime"
    )
    @GromaMeta(
            id = "9VAcIL4aVud3uu0nHAE",
            zhName = "发布时间",
            kind = "FIELD"
    )
    private String faBuTime = "";

    /**
     * 证据描述（方圆属性成员原名：证据描述）
     */
    @Schema(
            title = "证据描述",
            description = "证据描述",
            example = "zhengJuMiaoShu"
    )
    @GromaMeta(
            id = "axtMgAvlLMpDdkXeFIm",
            zhName = "证据描述",
            kind = "FIELD"
    )
    private String zhengJuMiaoShu = "";

    /**
     * 引用数据源（方圆属性成员原名：引用数据源）
     */
    @Schema(
            title = "引用数据源",
            description = "引用数据源",
            example = "yinYongShuJuYuan"
    )
    @GromaMeta(
            id = "GJ8F8sXjXyOtYV9t22o",
            zhName = "引用数据源",
            kind = "FIELD"
    )
    private String yinYongShuJuYuan = "";

    /**
     * 原文链接（方圆属性成员原名：原文链接）
     */
    @Schema(
            title = "原文链接",
            description = "原文链接",
            example = "originalWenLianJie"
    )
    @GromaMeta(
            id = "Qk3ReFMej2qi3oxbriP",
            zhName = "原文链接",
            kind = "FIELD"
    )
    private String originalWenLianJie = "";

    /**
     * 原文快照（方圆属性成员原名：原文快照）
     */
    @Schema(
            title = "原文快照",
            description = "原文快照",
            example = "originalWenKuaiZhao"
    )
    @GromaMeta(
            id = "25nCsiwyLgn3GkBfFzO",
            zhName = "原文快照",
            kind = "FIELD"
    )
    private String originalWenKuaiZhao = "";

    /**
     * 证据ID（方圆属性成员原名：证据ID）
     */
    @Schema(
            title = "证据ID",
            description = "证据ID",
            example = "zhengJuId"
    )
    @GromaMeta(
            id = "FwulVurSuA3iwXbJ9vd",
            zhName = "证据ID",
            kind = "FIELD"
    )
    private String zhengJuId = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ZhengJuEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ZhengJu";
    }

    @Override
    public String getTypeZhName() {
        return "证据";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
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
        markDirty(0);
        ctx.onMemberChanged(this, "d0ExK4jyRRgR1k6cUGz", before, value);
    }

    /**
     * 直接写入所属报告（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuBaoGao(String value) {
        this.suoShuBaoGao = value;
    }

    @Override
    public String getCaiJiTime() {
        return this.caiJiTime;
    }

    /**
     * 写入采集时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCaiJiTime(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.caiJiTime, value)) {
            return;
        }
        String before = this.caiJiTime;
        this.caiJiTime = value;
        markDirty(1);
        ctx.onMemberChanged(this, "WwHzStSaGlOuWHiPeMd", before, value);
    }

    /**
     * 直接写入采集时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setCaiJiTime(String value) {
        this.caiJiTime = value;
    }

    @Override
    public String getFaBuTime() {
        return this.faBuTime;
    }

    /**
     * 写入发布时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setFaBuTime(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.faBuTime, value)) {
            return;
        }
        String before = this.faBuTime;
        this.faBuTime = value;
        markDirty(2);
        ctx.onMemberChanged(this, "9VAcIL4aVud3uu0nHAE", before, value);
    }

    /**
     * 直接写入发布时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setFaBuTime(String value) {
        this.faBuTime = value;
    }

    @Override
    public String getZhengJuMiaoShu() {
        return this.zhengJuMiaoShu;
    }

    /**
     * 写入证据描述并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhengJuMiaoShu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhengJuMiaoShu, value)) {
            return;
        }
        String before = this.zhengJuMiaoShu;
        this.zhengJuMiaoShu = value;
        markDirty(3);
        ctx.onMemberChanged(this, "axtMgAvlLMpDdkXeFIm", before, value);
    }

    /**
     * 直接写入证据描述（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhengJuMiaoShu(String value) {
        this.zhengJuMiaoShu = value;
    }

    @Override
    public String getYinYongShuJuYuan() {
        return this.yinYongShuJuYuan;
    }

    /**
     * 写入引用数据源并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setYinYongShuJuYuan(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.yinYongShuJuYuan, value)) {
            return;
        }
        String before = this.yinYongShuJuYuan;
        this.yinYongShuJuYuan = value;
        markDirty(4);
        ctx.onMemberChanged(this, "GJ8F8sXjXyOtYV9t22o", before, value);
    }

    /**
     * 直接写入引用数据源（不发事件；仅用于初始化与对象创建期）
     */
    public void setYinYongShuJuYuan(String value) {
        this.yinYongShuJuYuan = value;
    }

    @Override
    public String getOriginalWenLianJie() {
        return this.originalWenLianJie;
    }

    /**
     * 写入原文链接并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setOriginalWenLianJie(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.originalWenLianJie, value)) {
            return;
        }
        String before = this.originalWenLianJie;
        this.originalWenLianJie = value;
        markDirty(5);
        ctx.onMemberChanged(this, "Qk3ReFMej2qi3oxbriP", before, value);
    }

    /**
     * 直接写入原文链接（不发事件；仅用于初始化与对象创建期）
     */
    public void setOriginalWenLianJie(String value) {
        this.originalWenLianJie = value;
    }

    @Override
    public String getOriginalWenKuaiZhao() {
        return this.originalWenKuaiZhao;
    }

    /**
     * 写入原文快照并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setOriginalWenKuaiZhao(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.originalWenKuaiZhao, value)) {
            return;
        }
        String before = this.originalWenKuaiZhao;
        this.originalWenKuaiZhao = value;
        markDirty(6);
        ctx.onMemberChanged(this, "25nCsiwyLgn3GkBfFzO", before, value);
    }

    /**
     * 直接写入原文快照（不发事件；仅用于初始化与对象创建期）
     */
    public void setOriginalWenKuaiZhao(String value) {
        this.originalWenKuaiZhao = value;
    }

    @Override
    public String getZhengJuId() {
        return this.zhengJuId;
    }

    /**
     * 写入证据ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhengJuId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhengJuId, value)) {
            return;
        }
        String before = this.zhengJuId;
        this.zhengJuId = value;
        markDirty(7);
        ctx.onMemberChanged(this, "FwulVurSuA3iwXbJ9vd", before, value);
    }

    /**
     * 直接写入证据ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhengJuId(String value) {
        this.zhengJuId = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "d0ExK4jyRRgR1k6cUGz" -> {
                return this.suoShuBaoGao;
            }
            case "WwHzStSaGlOuWHiPeMd" -> {
                return this.caiJiTime;
            }
            case "9VAcIL4aVud3uu0nHAE" -> {
                return this.faBuTime;
            }
            case "axtMgAvlLMpDdkXeFIm" -> {
                return this.zhengJuMiaoShu;
            }
            case "GJ8F8sXjXyOtYV9t22o" -> {
                return this.yinYongShuJuYuan;
            }
            case "Qk3ReFMej2qi3oxbriP" -> {
                return this.originalWenLianJie;
            }
            case "25nCsiwyLgn3GkBfFzO" -> {
                return this.originalWenKuaiZhao;
            }
            case "FwulVurSuA3iwXbJ9vd" -> {
                return this.zhengJuId;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "d0ExK4jyRRgR1k6cUGz" -> {
                this.setSuoShuBaoGao(GromaValues.toText(value), ctx);
            }
            case "WwHzStSaGlOuWHiPeMd" -> {
                this.setCaiJiTime(GromaValues.toText(value), ctx);
            }
            case "9VAcIL4aVud3uu0nHAE" -> {
                this.setFaBuTime(GromaValues.toText(value), ctx);
            }
            case "axtMgAvlLMpDdkXeFIm" -> {
                this.setZhengJuMiaoShu(GromaValues.toText(value), ctx);
            }
            case "GJ8F8sXjXyOtYV9t22o" -> {
                this.setYinYongShuJuYuan(GromaValues.toText(value), ctx);
            }
            case "Qk3ReFMej2qi3oxbriP" -> {
                this.setOriginalWenLianJie(GromaValues.toText(value), ctx);
            }
            case "25nCsiwyLgn3GkBfFzO" -> {
                this.setOriginalWenKuaiZhao(GromaValues.toText(value), ctx);
            }
            case "FwulVurSuA3iwXbJ9vd" -> {
                this.setZhengJuId(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ZhengJuEntity copy(GromaWorldContext ctx) {
        ZhengJuEntity copy = new ZhengJuEntity(ctx.nextInstanceId("ZhengJu"));
        copy.openCreation();
        copy.setSuoShuBaoGao(this.getSuoShuBaoGao());
        copy.setCaiJiTime(this.getCaiJiTime());
        copy.setFaBuTime(this.getFaBuTime());
        copy.setZhengJuMiaoShu(this.getZhengJuMiaoShu());
        copy.setYinYongShuJuYuan(this.getYinYongShuJuYuan());
        copy.setOriginalWenLianJie(this.getOriginalWenLianJie());
        copy.setOriginalWenKuaiZhao(this.getOriginalWenKuaiZhao());
        copy.setZhengJuId(this.getZhengJuId());
        ctx.register(copy);
        return copy;
    }
}
