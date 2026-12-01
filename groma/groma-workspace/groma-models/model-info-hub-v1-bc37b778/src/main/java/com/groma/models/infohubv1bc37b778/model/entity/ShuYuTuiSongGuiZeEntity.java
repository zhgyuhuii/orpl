package com.groma.models.infohubv1bc37b778.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.container.ObservableEntityList;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.api.ShuYuTuiSongGuiZeReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * 属于推送规则实体（方圆对象类型原名：属于推送规则）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>事件推送规则（shiJianTuiSongGuiZe，LIST）</li>
 * <li>专题（zhuanTi，LIST）</li>
 * </ul>
 */
@Schema(
        title = "属于推送规则",
        description = "方圆对象类型：属于推送规则"
)
@GromaMeta(
        id = "X8ZhEJkTFzXaPpmdGCr",
        zhName = "属于推送规则",
        kind = "TYPE"
)
public class ShuYuTuiSongGuiZeEntity extends BaseSimEntity implements ShuYuTuiSongGuiZeReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("8nnvKM0BuG1luuGmCZK", "事件推送规则", "shiJianTuiSongGuiZe", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.ShiJianTuiSongGuiZeEntity>", ""), new GromaMemberMeta("dIctW70mZQ6vVENqtyn", "专题", "zhuanTi", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.ZhuanTiEntity>", ""));

    /**
     * 事件推送规则（方圆属性成员原名：事件推送规则）
     */
    @Schema(
            title = "事件推送规则",
            description = "事件推送规则",
            example = "[]"
    )
    @GromaMeta(
            id = "8nnvKM0BuG1luuGmCZK",
            zhName = "事件推送规则",
            kind = "FIELD"
    )
    private List<ShiJianTuiSongGuiZeEntity> shiJianTuiSongGuiZe = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 专题（方圆属性成员原名：专题）
     */
    @Schema(
            title = "专题",
            description = "专题",
            example = "[]"
    )
    @GromaMeta(
            id = "dIctW70mZQ6vVENqtyn",
            zhName = "专题",
            kind = "FIELD"
    )
    private List<ZhuanTiEntity> zhuanTi = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ShuYuTuiSongGuiZeEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ShuYuTuiSongGuiZe";
    }

    @Override
    public String getTypeZhName() {
        return "属于推送规则";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public List<ShiJianTuiSongGuiZeEntity> getShiJianTuiSongGuiZe() {
        return this.shiJianTuiSongGuiZe;
    }

    /**
     * 写入事件推送规则并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShiJianTuiSongGuiZe(List<ShiJianTuiSongGuiZeEntity> value,
            GromaWorldContext ctx) {
        if (this.shiJianTuiSongGuiZe == value) {
            return;
        }
        List<ShiJianTuiSongGuiZeEntity> before = this.shiJianTuiSongGuiZe;
        this.shiJianTuiSongGuiZe = ObservableEntityList.observed(value, ctx.collectionSink(this, "8nnvKM0BuG1luuGmCZK"));
        markDirty(0);
        ctx.onMemberChanged(this, "8nnvKM0BuG1luuGmCZK", before, value);
    }

    /**
     * 直接写入事件推送规则（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiJianTuiSongGuiZe(List<ShiJianTuiSongGuiZeEntity> value) {
        this.shiJianTuiSongGuiZe = value;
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
        this.zhuanTi = ObservableEntityList.observed(value, ctx.collectionSink(this, "dIctW70mZQ6vVENqtyn"));
        markDirty(1);
        ctx.onMemberChanged(this, "dIctW70mZQ6vVENqtyn", before, value);
    }

    /**
     * 直接写入专题（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhuanTi(List<ZhuanTiEntity> value) {
        this.zhuanTi = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "8nnvKM0BuG1luuGmCZK" -> {
                return this.shiJianTuiSongGuiZe;
            }
            case "dIctW70mZQ6vVENqtyn" -> {
                return this.zhuanTi;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "8nnvKM0BuG1luuGmCZK" -> {
                this.setShiJianTuiSongGuiZe((List<ShiJianTuiSongGuiZeEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "dIctW70mZQ6vVENqtyn" -> {
                this.setZhuanTi((List<ZhuanTiEntity>) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ShuYuTuiSongGuiZeEntity copy(GromaWorldContext ctx) {
        ShuYuTuiSongGuiZeEntity copy = new ShuYuTuiSongGuiZeEntity(ctx.nextInstanceId("ShuYuTuiSongGuiZe"));
        copy.openCreation();
        copy.setShiJianTuiSongGuiZe(this.getShiJianTuiSongGuiZe());
        copy.setZhuanTi(this.getZhuanTi());
        ctx.register(copy);
        return copy;
    }
}
