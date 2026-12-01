package com.groma.models.infohubv1bc37b778.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.container.ObservableEntityList;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.api.ShiYongMoBanReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * 使用模板实体（方圆对象类型原名：使用模板）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>专题（zhuanTi，LIST）</li>
 * <li>报告模板（baoGaoMoBan，LIST）</li>
 * </ul>
 */
@Schema(
        title = "使用模板",
        description = "方圆对象类型：使用模板"
)
@GromaMeta(
        id = "WjtTacKz3mASWzorkTt",
        zhName = "使用模板",
        kind = "TYPE"
)
public class ShiYongMoBanEntity extends BaseSimEntity implements ShiYongMoBanReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("Yfa61Ahd4PpjlsLFbK0", "专题", "zhuanTi", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiEntity>", ""), new GromaMemberMeta("pVtMOuUCuIdEOjXeci2", "报告模板", "baoGaoMoBan", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.BaoGaoMoBanEntity>", ""));

    /**
     * 专题（方圆属性成员原名：专题）
     */
    @Schema(
            title = "专题",
            description = "专题",
            example = "[]"
    )
    @GromaMeta(
            id = "Yfa61Ahd4PpjlsLFbK0",
            zhName = "专题",
            kind = "FIELD"
    )
    private List<ZhuanTiEntity> zhuanTi = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 报告模板（方圆属性成员原名：报告模板）
     */
    @Schema(
            title = "报告模板",
            description = "报告模板",
            example = "[]"
    )
    @GromaMeta(
            id = "pVtMOuUCuIdEOjXeci2",
            zhName = "报告模板",
            kind = "FIELD"
    )
    private List<BaoGaoMoBanEntity> baoGaoMoBan = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ShiYongMoBanEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ShiYongMoBan";
    }

    @Override
    public String getTypeZhName() {
        return "使用模板";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public List<ZhuanTiEntity> getZhuanTi() {
        return this.zhuanTi;
    }

    /**
     * 写入专题并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhuanTi(List<ZhuanTiEntity> value, GromaWorldContext ctx) {
        if (this.zhuanTi == value) {
            return;
        }
        List<ZhuanTiEntity> before = this.zhuanTi;
        this.zhuanTi = ObservableEntityList.observed(value, ctx.collectionSink(this, "Yfa61Ahd4PpjlsLFbK0"));
        markDirty(0);
        ctx.onMemberChanged(this, "Yfa61Ahd4PpjlsLFbK0", before, value);
    }

    /**
     * 直接写入专题（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhuanTi(List<ZhuanTiEntity> value) {
        this.zhuanTi = value;
    }

    @Override
    public List<BaoGaoMoBanEntity> getBaoGaoMoBan() {
        return this.baoGaoMoBan;
    }

    /**
     * 写入报告模板并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBaoGaoMoBan(List<BaoGaoMoBanEntity> value, GromaWorldContext ctx) {
        if (this.baoGaoMoBan == value) {
            return;
        }
        List<BaoGaoMoBanEntity> before = this.baoGaoMoBan;
        this.baoGaoMoBan = ObservableEntityList.observed(value, ctx.collectionSink(this, "pVtMOuUCuIdEOjXeci2"));
        markDirty(1);
        ctx.onMemberChanged(this, "pVtMOuUCuIdEOjXeci2", before, value);
    }

    /**
     * 直接写入报告模板（不发事件；仅用于初始化与对象创建期）
     */
    public void setBaoGaoMoBan(List<BaoGaoMoBanEntity> value) {
        this.baoGaoMoBan = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "Yfa61Ahd4PpjlsLFbK0" -> {
                return this.zhuanTi;
            }
            case "pVtMOuUCuIdEOjXeci2" -> {
                return this.baoGaoMoBan;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "Yfa61Ahd4PpjlsLFbK0" -> {
                this.setZhuanTi((List<ZhuanTiEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "pVtMOuUCuIdEOjXeci2" -> {
                this.setBaoGaoMoBan((List<BaoGaoMoBanEntity>) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ShiYongMoBanEntity copy(GromaWorldContext ctx) {
        ShiYongMoBanEntity copy = new ShiYongMoBanEntity(ctx.nextInstanceId("ShiYongMoBan"));
        copy.openCreation();
        copy.setZhuanTi(this.getZhuanTi());
        copy.setBaoGaoMoBan(this.getBaoGaoMoBan());
        ctx.register(copy);
        return copy;
    }
}
