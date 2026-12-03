package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.IZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity;
import com.groma.models.emergencydeduction.model.entity.api.ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 郑州地铁暴雨内涝应急推演实体（方圆对象类型原名：郑州地铁暴雨内涝应急推演）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>郑州地铁5号线三站两区间（zhengzhouDiTie5LineThreeStationTwoSection，REF）</li>
 * </ul>
 */
@Schema(
        title = "郑州地铁暴雨内涝应急推演",
        description = "方圆对象类型：郑州地铁暴雨内涝应急推演"
)
@GromaMeta(
        id = "8008e59963fe4686a45ecbd3a2258495",
        zhName = "郑州地铁暴雨内涝应急推演",
        kind = "TYPE"
)
public class ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity extends BaseSimEntity implements ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanReadOnly, IZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("09783645c7b449ba9e921b2fbf8cde74", "郑州地铁5号线三站两区间", "zhengzhouDiTie5LineThreeStationTwoSection", "REF", "com.groma.models.emergencydeduction.model.entity.DiTieNeiLaoYingJiTuiYanXiTongEntity", ""));

    /**
     * 郑州地铁5号线三站两区间（方圆对象成员原名：郑州地铁5号线三站两区间）
     */
    @Schema(
            title = "郑州地铁5号线三站两区间",
            description = "郑州地铁5号线三站两区间",
            example = "zhengzhouDiTie5LineThreeStationTwoSection_01"
    )
    @GromaMeta(
            id = "09783645c7b449ba9e921b2fbf8cde74",
            zhName = "郑州地铁5号线三站两区间",
            kind = "FIELD"
    )
    private DiTieNeiLaoYingJiTuiYanXiTongEntity zhengzhouDiTie5LineThreeStationTwoSection = null;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ZhengzhouDiTieRainstormNeiLaoYingJiTuiYan";
    }

    @Override
    public String getTypeZhName() {
        return "郑州地铁暴雨内涝应急推演";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public DiTieNeiLaoYingJiTuiYanXiTongEntity getZhengzhouDiTie5LineThreeStationTwoSection() {
        return this.zhengzhouDiTie5LineThreeStationTwoSection;
    }

    /**
     * 写入郑州地铁5号线三站两区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setZhengzhouDiTie5LineThreeStationTwoSection(
            DiTieNeiLaoYingJiTuiYanXiTongEntity value, GromaWorldContext ctx) {
        if (this.zhengzhouDiTie5LineThreeStationTwoSection == value) {
            return;
        }
        DiTieNeiLaoYingJiTuiYanXiTongEntity before = this.zhengzhouDiTie5LineThreeStationTwoSection;
        this.zhengzhouDiTie5LineThreeStationTwoSection = value;
        markDirty(0);
        ctx.onMemberChanged(this, "09783645c7b449ba9e921b2fbf8cde74", before, value);
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "09783645c7b449ba9e921b2fbf8cde74" -> {
                return this.zhengzhouDiTie5LineThreeStationTwoSection;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "09783645c7b449ba9e921b2fbf8cde74" -> {
                this.setZhengzhouDiTie5LineThreeStationTwoSection((DiTieNeiLaoYingJiTuiYanXiTongEntity) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity copy(GromaWorldContext ctx) {
        ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity copy = new ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity(ctx.nextInstanceId("ZhengzhouDiTieRainstormNeiLaoYingJiTuiYan"));
        copy.openCreation();
        copy.setZhengzhouDiTie5LineThreeStationTwoSection(this.getZhengzhouDiTie5LineThreeStationTwoSection(), ctx);
        ctx.register(copy);
        return copy;
    }
}
