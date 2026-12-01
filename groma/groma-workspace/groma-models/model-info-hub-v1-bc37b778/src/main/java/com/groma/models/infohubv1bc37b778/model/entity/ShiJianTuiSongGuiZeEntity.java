package com.groma.models.infohubv1bc37b778.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.api.ShiJianTuiSongGuiZeReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 事件推送规则实体（方圆对象类型原名：事件推送规则）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>事件推送规则ID（shiJianTuiSongGuiZeId，BASE）</li>
 * <li>规则名称（guiZeName，BASE）</li>
 * <li>所属专题（suoShuZhuanTi，BASE）</li>
 * <li>事件描述（shiJianMiaoShu，BASE）</li>
 * <li>上次执行日期（shangCiExecuteRiQi，BASE）</li>
 * <li>所属专题ID（suoShuZhuanTiId，BASE）</li>
 * </ul>
 */
@Schema(
        title = "事件推送规则",
        description = "方圆对象类型：事件推送规则"
)
@GromaMeta(
        id = "MHr2WQRx64qSlGUcMn2",
        zhName = "事件推送规则",
        kind = "TYPE"
)
public class ShiJianTuiSongGuiZeEntity extends BaseSimEntity implements ShiJianTuiSongGuiZeReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("IqFHx2Cg1bOogUnnQsT", "事件推送规则ID", "shiJianTuiSongGuiZeId", "BASE", "java.lang.String", ""), new GromaMemberMeta("psau2EmofM80F0lVzUG", "规则名称", "guiZeName", "BASE", "java.lang.String", ""), new GromaMemberMeta("UEtal3iVaJUvvKaWKhD", "所属专题", "suoShuZhuanTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("aDROP0QiSIommwCGCJM", "事件描述", "shiJianMiaoShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("W7uirVqAMllMCG94ouJ", "上次执行日期", "shangCiExecuteRiQi", "BASE", "long", ""), new GromaMemberMeta("YLGWhAHfhHWjut1J32b", "所属专题ID", "suoShuZhuanTiId", "BASE", "java.lang.String", ""));

    /**
     * 事件推送规则ID（方圆属性成员原名：事件推送规则ID）
     */
    @Schema(
            title = "事件推送规则ID",
            description = "事件推送规则ID",
            example = "shiJianTuiSongGuiZeId"
    )
    @GromaMeta(
            id = "IqFHx2Cg1bOogUnnQsT",
            zhName = "事件推送规则ID",
            kind = "FIELD"
    )
    private String shiJianTuiSongGuiZeId = "";

    /**
     * 规则名称（方圆属性成员原名：规则名称）
     */
    @Schema(
            title = "规则名称",
            description = "规则名称",
            example = "guiZeName"
    )
    @GromaMeta(
            id = "psau2EmofM80F0lVzUG",
            zhName = "规则名称",
            kind = "FIELD"
    )
    private String guiZeName = "";

    /**
     * 所属专题（方圆属性成员原名：所属专题）
     */
    @Schema(
            title = "所属专题",
            description = "所属专题",
            example = "suoShuZhuanTi"
    )
    @GromaMeta(
            id = "UEtal3iVaJUvvKaWKhD",
            zhName = "所属专题",
            kind = "FIELD"
    )
    private String suoShuZhuanTi = "";

    /**
     * 事件描述（方圆属性成员原名：事件描述）
     */
    @Schema(
            title = "事件描述",
            description = "事件描述",
            example = "shiJianMiaoShu"
    )
    @GromaMeta(
            id = "aDROP0QiSIommwCGCJM",
            zhName = "事件描述",
            kind = "FIELD"
    )
    private String shiJianMiaoShu = "";

    /**
     * 上次执行日期（方圆属性成员原名：上次执行日期）
     */
    @Schema(
            title = "上次执行日期",
            description = "上次执行日期",
            example = "0"
    )
    @GromaMeta(
            id = "W7uirVqAMllMCG94ouJ",
            zhName = "上次执行日期",
            kind = "FIELD"
    )
    private long shangCiExecuteRiQi = 0L;

    /**
     * 所属专题ID（方圆属性成员原名：所属专题ID）
     */
    @Schema(
            title = "所属专题ID",
            description = "所属专题ID",
            example = "suoShuZhuanTiId"
    )
    @GromaMeta(
            id = "YLGWhAHfhHWjut1J32b",
            zhName = "所属专题ID",
            kind = "FIELD"
    )
    private String suoShuZhuanTiId = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ShiJianTuiSongGuiZeEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ShiJianTuiSongGuiZe";
    }

    @Override
    public String getTypeZhName() {
        return "事件推送规则";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getShiJianTuiSongGuiZeId() {
        return this.shiJianTuiSongGuiZeId;
    }

    /**
     * 写入事件推送规则ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShiJianTuiSongGuiZeId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shiJianTuiSongGuiZeId, value)) {
            return;
        }
        String before = this.shiJianTuiSongGuiZeId;
        this.shiJianTuiSongGuiZeId = value;
        markDirty(0);
        ctx.onMemberChanged(this, "IqFHx2Cg1bOogUnnQsT", before, value);
    }

    /**
     * 直接写入事件推送规则ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiJianTuiSongGuiZeId(String value) {
        this.shiJianTuiSongGuiZeId = value;
    }

    @Override
    public String getGuiZeName() {
        return this.guiZeName;
    }

    /**
     * 写入规则名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGuiZeName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.guiZeName, value)) {
            return;
        }
        String before = this.guiZeName;
        this.guiZeName = value;
        markDirty(1);
        ctx.onMemberChanged(this, "psau2EmofM80F0lVzUG", before, value);
    }

    /**
     * 直接写入规则名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setGuiZeName(String value) {
        this.guiZeName = value;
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
        markDirty(2);
        ctx.onMemberChanged(this, "UEtal3iVaJUvvKaWKhD", before, value);
    }

    /**
     * 直接写入所属专题（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuZhuanTi(String value) {
        this.suoShuZhuanTi = value;
    }

    @Override
    public String getShiJianMiaoShu() {
        return this.shiJianMiaoShu;
    }

    /**
     * 写入事件描述并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShiJianMiaoShu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shiJianMiaoShu, value)) {
            return;
        }
        String before = this.shiJianMiaoShu;
        this.shiJianMiaoShu = value;
        markDirty(3);
        ctx.onMemberChanged(this, "aDROP0QiSIommwCGCJM", before, value);
    }

    /**
     * 直接写入事件描述（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiJianMiaoShu(String value) {
        this.shiJianMiaoShu = value;
    }

    @Override
    public long getShangCiExecuteRiQi() {
        return this.shangCiExecuteRiQi;
    }

    /**
     * 写入上次执行日期并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShangCiExecuteRiQi(long value, GromaWorldContext ctx) {
        if (this.shangCiExecuteRiQi == value) {
            return;
        }
        long before = this.shangCiExecuteRiQi;
        this.shangCiExecuteRiQi = value;
        markDirty(4);
        ctx.onMemberChanged(this, "W7uirVqAMllMCG94ouJ", before, value);
    }

    /**
     * 直接写入上次执行日期（不发事件；仅用于初始化与对象创建期）
     */
    public void setShangCiExecuteRiQi(long value) {
        this.shangCiExecuteRiQi = value;
    }

    @Override
    public String getSuoShuZhuanTiId() {
        return this.suoShuZhuanTiId;
    }

    /**
     * 写入所属专题ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuoShuZhuanTiId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.suoShuZhuanTiId, value)) {
            return;
        }
        String before = this.suoShuZhuanTiId;
        this.suoShuZhuanTiId = value;
        markDirty(5);
        ctx.onMemberChanged(this, "YLGWhAHfhHWjut1J32b", before, value);
    }

    /**
     * 直接写入所属专题ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuZhuanTiId(String value) {
        this.suoShuZhuanTiId = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "IqFHx2Cg1bOogUnnQsT" -> {
                return this.shiJianTuiSongGuiZeId;
            }
            case "psau2EmofM80F0lVzUG" -> {
                return this.guiZeName;
            }
            case "UEtal3iVaJUvvKaWKhD" -> {
                return this.suoShuZhuanTi;
            }
            case "aDROP0QiSIommwCGCJM" -> {
                return this.shiJianMiaoShu;
            }
            case "W7uirVqAMllMCG94ouJ" -> {
                return this.shangCiExecuteRiQi;
            }
            case "YLGWhAHfhHWjut1J32b" -> {
                return this.suoShuZhuanTiId;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "IqFHx2Cg1bOogUnnQsT" -> {
                this.setShiJianTuiSongGuiZeId(GromaValues.toText(value), ctx);
            }
            case "psau2EmofM80F0lVzUG" -> {
                this.setGuiZeName(GromaValues.toText(value), ctx);
            }
            case "UEtal3iVaJUvvKaWKhD" -> {
                this.setSuoShuZhuanTi(GromaValues.toText(value), ctx);
            }
            case "aDROP0QiSIommwCGCJM" -> {
                this.setShiJianMiaoShu(GromaValues.toText(value), ctx);
            }
            case "W7uirVqAMllMCG94ouJ" -> {
                this.setShangCiExecuteRiQi(GromaValues.toLong(value), ctx);
            }
            case "YLGWhAHfhHWjut1J32b" -> {
                this.setSuoShuZhuanTiId(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ShiJianTuiSongGuiZeEntity copy(GromaWorldContext ctx) {
        ShiJianTuiSongGuiZeEntity copy = new ShiJianTuiSongGuiZeEntity(ctx.nextInstanceId("ShiJianTuiSongGuiZe"));
        copy.openCreation();
        copy.setShiJianTuiSongGuiZeId(this.getShiJianTuiSongGuiZeId());
        copy.setGuiZeName(this.getGuiZeName());
        copy.setSuoShuZhuanTi(this.getSuoShuZhuanTi());
        copy.setShiJianMiaoShu(this.getShiJianMiaoShu());
        copy.setShangCiExecuteRiQi(this.getShangCiExecuteRiQi());
        copy.setSuoShuZhuanTiId(this.getSuoShuZhuanTiId());
        ctx.register(copy);
        return copy;
    }
}
