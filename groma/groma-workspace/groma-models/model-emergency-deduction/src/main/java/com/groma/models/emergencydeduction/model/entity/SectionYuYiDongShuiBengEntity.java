package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.ISectionYuYiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.entity.api.SectionYuYiDongShuiBengReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 区间与移动水泵实体（方圆对象类型原名：区间与移动水泵）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>地铁区间（metroSection，REF）</li>
 * <li>移动水泵（yiDongShuiBeng，REF）</li>
 * </ul>
 */
@Schema(
        title = "区间与移动水泵",
        description = "方圆对象类型：区间与移动水泵"
)
@GromaMeta(
        id = "cabfc1c40cf24a5ba7ebd32cf52d07bb",
        zhName = "区间与移动水泵",
        kind = "TYPE"
)
public class SectionYuYiDongShuiBengEntity extends BaseSimEntity implements SectionYuYiDongShuiBengReadOnly, ISectionYuYiDongShuiBengEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("0229f96cee0641cc80ea87f4d6406bcf", "地铁区间", "metroSection", "REF", "com.groma.models.emergencydeduction.model.entity.MetroSectionEntity", ""), new GromaMemberMeta("5a8682ee49f3407583bc803c443c203c", "移动水泵", "yiDongShuiBeng", "REF", "com.groma.models.emergencydeduction.model.entity.YiDongShuiBengEntity", ""));

    /**
     * 地铁区间（方圆对象成员原名：地铁区间）
     */
    @Schema(
            title = "地铁区间",
            description = "地铁区间",
            example = "metroSection_01"
    )
    @GromaMeta(
            id = "0229f96cee0641cc80ea87f4d6406bcf",
            zhName = "地铁区间",
            kind = "FIELD"
    )
    private MetroSectionEntity metroSection = null;

    /**
     * 移动水泵（方圆对象成员原名：移动水泵）
     */
    @Schema(
            title = "移动水泵",
            description = "移动水泵",
            example = "yiDongShuiBeng_01"
    )
    @GromaMeta(
            id = "5a8682ee49f3407583bc803c443c203c",
            zhName = "移动水泵",
            kind = "FIELD"
    )
    private YiDongShuiBengEntity yiDongShuiBeng = null;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public SectionYuYiDongShuiBengEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "SectionYuYiDongShuiBeng";
    }

    @Override
    public String getTypeZhName() {
        return "区间与移动水泵";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public MetroSectionEntity getMetroSection() {
        return this.metroSection;
    }

    /**
     * 写入地铁区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setMetroSection(MetroSectionEntity value, GromaWorldContext ctx) {
        if (this.metroSection == value) {
            return;
        }
        MetroSectionEntity before = this.metroSection;
        this.metroSection = value;
        markDirty(0);
        ctx.onMemberChanged(this, "0229f96cee0641cc80ea87f4d6406bcf", before, value);
    }

    @Override
    public YiDongShuiBengEntity getYiDongShuiBeng() {
        return this.yiDongShuiBeng;
    }

    /**
     * 写入移动水泵并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setYiDongShuiBeng(YiDongShuiBengEntity value, GromaWorldContext ctx) {
        if (this.yiDongShuiBeng == value) {
            return;
        }
        YiDongShuiBengEntity before = this.yiDongShuiBeng;
        this.yiDongShuiBeng = value;
        markDirty(1);
        ctx.onMemberChanged(this, "5a8682ee49f3407583bc803c443c203c", before, value);
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "0229f96cee0641cc80ea87f4d6406bcf" -> {
                return this.metroSection;
            }
            case "5a8682ee49f3407583bc803c443c203c" -> {
                return this.yiDongShuiBeng;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "0229f96cee0641cc80ea87f4d6406bcf" -> {
                this.setMetroSection((MetroSectionEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "5a8682ee49f3407583bc803c443c203c" -> {
                this.setYiDongShuiBeng((YiDongShuiBengEntity) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public SectionYuYiDongShuiBengEntity copy(GromaWorldContext ctx) {
        SectionYuYiDongShuiBengEntity copy = new SectionYuYiDongShuiBengEntity(ctx.nextInstanceId("SectionYuYiDongShuiBeng"));
        copy.openCreation();
        copy.setMetroSection(this.getMetroSection(), ctx);
        copy.setYiDongShuiBeng(this.getYiDongShuiBeng(), ctx);
        ctx.register(copy);
        return copy;
    }
}
