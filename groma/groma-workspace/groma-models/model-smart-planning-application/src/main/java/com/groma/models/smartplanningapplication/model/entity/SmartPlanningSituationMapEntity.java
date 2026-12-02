package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.container.ObservableEntityList;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.SmartPlanningSituationMapReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * 智能筹划态势地图实体（方圆对象类型原名：智能筹划态势地图）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>筹划地图（chouHuaDiTu，REF）</li>
 * <li>态势设施单元（taiShiSheShiDanYuan，LIST）</li>
 * <li>作战时刻（zuoZhanTime，LIST）</li>
 * <li>航线点（hangXianDian，LIST）</li>
 * <li>作战计划（combatPlan，LIST）</li>
 * <li>指定作战计划标识（zhiDingCombatPlanIdentifier，BASE）</li>
 * </ul>
 */
@Schema(
        title = "智能筹划态势地图",
        description = "方圆对象类型：智能筹划态势地图"
)
@GromaMeta(
        id = "901fc6ae6e2d4316bef91d3b9a72e364",
        zhName = "智能筹划态势地图",
        kind = "TYPE"
)
public class SmartPlanningSituationMapEntity extends BaseSimEntity implements SmartPlanningSituationMapReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("dd82c87b63ae4aecb64471cb4c08bda6", "筹划地图", "chouHuaDiTu", "REF", "com.groma.models.smartplanningapplication.model.entity.GisDiTuServiceEntity", ""), new GromaMemberMeta("66d45af3eea34f698f4fcc5b873dabc8", "态势设施单元", "taiShiSheShiDanYuan", "LIST", "java.util.List<com.groma.models.smartplanningapplication.model.entity.SheShiDanYuanEntity>", ""), new GromaMemberMeta("d8926dad81ce475c878e3efb0beff420", "作战时刻", "zuoZhanTime", "LIST", "java.util.List<com.groma.models.smartplanningapplication.model.entity.ZuoZhanTimeEntity>", ""), new GromaMemberMeta("db30fecf275d41118279c12b75e0c1b3", "航线点", "hangXianDian", "LIST", "java.util.List<com.groma.models.smartplanningapplication.model.entity.HangXianDianEntity>", ""), new GromaMemberMeta("84b81a3952c44a39ae2c856b75a97c3c", "作战计划", "combatPlan", "LIST", "java.util.List<com.groma.models.smartplanningapplication.model.entity.CombatPlanEntity>", ""), new GromaMemberMeta("1252ac5bffbe4e3b906206ca36906542", "指定作战计划标识", "zhiDingCombatPlanIdentifier", "BASE", "long", ""));

    /**
     * 筹划地图（方圆对象成员原名：筹划地图）
     */
    @Schema(
            title = "筹划地图",
            description = "筹划地图",
            example = "chouHuaDiTu_01"
    )
    @GromaMeta(
            id = "dd82c87b63ae4aecb64471cb4c08bda6",
            zhName = "筹划地图",
            kind = "FIELD"
    )
    private GisDiTuServiceEntity chouHuaDiTu = null;

    /**
     * 态势设施单元（方圆属性成员原名：态势设施单元）
     */
    @Schema(
            title = "态势设施单元",
            description = "态势设施单元",
            example = "[]"
    )
    @GromaMeta(
            id = "66d45af3eea34f698f4fcc5b873dabc8",
            zhName = "态势设施单元",
            kind = "FIELD"
    )
    private List<SheShiDanYuanEntity> taiShiSheShiDanYuan = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 作战时刻（方圆属性成员原名：作战时刻）
     */
    @Schema(
            title = "作战时刻",
            description = "作战时刻",
            example = "[]"
    )
    @GromaMeta(
            id = "d8926dad81ce475c878e3efb0beff420",
            zhName = "作战时刻",
            kind = "FIELD"
    )
    private List<ZuoZhanTimeEntity> zuoZhanTime = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 航线点（方圆属性成员原名：航线点）
     */
    @Schema(
            title = "航线点",
            description = "航线点",
            example = "[]"
    )
    @GromaMeta(
            id = "db30fecf275d41118279c12b75e0c1b3",
            zhName = "航线点",
            kind = "FIELD"
    )
    private List<HangXianDianEntity> hangXianDian = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 作战计划（方圆属性成员原名：作战计划）
     */
    @Schema(
            title = "作战计划",
            description = "作战计划",
            example = "[]"
    )
    @GromaMeta(
            id = "84b81a3952c44a39ae2c856b75a97c3c",
            zhName = "作战计划",
            kind = "FIELD"
    )
    private List<CombatPlanEntity> combatPlan = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 指定作战计划标识（方圆属性成员原名：指定作战计划标识） 默认值：1
     */
    @Schema(
            title = "指定作战计划标识",
            description = "指定作战计划标识；默认值：1",
            example = "0"
    )
    @GromaMeta(
            id = "1252ac5bffbe4e3b906206ca36906542",
            zhName = "指定作战计划标识",
            kind = "FIELD"
    )
    private long zhiDingCombatPlanIdentifier = 1L;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public SmartPlanningSituationMapEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "SmartPlanningSituationMap";
    }

    @Override
    public String getTypeZhName() {
        return "智能筹划态势地图";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public GisDiTuServiceEntity getChouHuaDiTu() {
        return this.chouHuaDiTu;
    }

    /**
     * 写入筹划地图并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setChouHuaDiTu(GisDiTuServiceEntity value, GromaWorldContext ctx) {
        if (this.chouHuaDiTu == value) {
            return;
        }
        GisDiTuServiceEntity before = this.chouHuaDiTu;
        this.chouHuaDiTu = value;
        markDirty(0);
        ctx.onMemberChanged(this, "dd82c87b63ae4aecb64471cb4c08bda6", before, value);
    }

    @Override
    public List<SheShiDanYuanEntity> getTaiShiSheShiDanYuan() {
        return this.taiShiSheShiDanYuan;
    }

    /**
     * 写入态势设施单元并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTaiShiSheShiDanYuan(List<SheShiDanYuanEntity> value, GromaWorldContext ctx) {
        if (this.taiShiSheShiDanYuan == value) {
            return;
        }
        List<SheShiDanYuanEntity> before = this.taiShiSheShiDanYuan;
        this.taiShiSheShiDanYuan = ObservableEntityList.observed(value, ctx.collectionSink(this, "66d45af3eea34f698f4fcc5b873dabc8"));
        markDirty(1);
        ctx.onMemberChanged(this, "66d45af3eea34f698f4fcc5b873dabc8", before, value);
    }

    /**
     * 直接写入态势设施单元（不发事件；仅用于初始化与对象创建期）
     */
    public void setTaiShiSheShiDanYuan(List<SheShiDanYuanEntity> value) {
        this.taiShiSheShiDanYuan = value;
    }

    @Override
    public List<ZuoZhanTimeEntity> getZuoZhanTime() {
        return this.zuoZhanTime;
    }

    /**
     * 写入作战时刻并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZuoZhanTime(List<ZuoZhanTimeEntity> value, GromaWorldContext ctx) {
        if (this.zuoZhanTime == value) {
            return;
        }
        List<ZuoZhanTimeEntity> before = this.zuoZhanTime;
        this.zuoZhanTime = ObservableEntityList.observed(value, ctx.collectionSink(this, "d8926dad81ce475c878e3efb0beff420"));
        markDirty(2);
        ctx.onMemberChanged(this, "d8926dad81ce475c878e3efb0beff420", before, value);
    }

    /**
     * 直接写入作战时刻（不发事件；仅用于初始化与对象创建期）
     */
    public void setZuoZhanTime(List<ZuoZhanTimeEntity> value) {
        this.zuoZhanTime = value;
    }

    @Override
    public List<HangXianDianEntity> getHangXianDian() {
        return this.hangXianDian;
    }

    /**
     * 写入航线点并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setHangXianDian(List<HangXianDianEntity> value, GromaWorldContext ctx) {
        if (this.hangXianDian == value) {
            return;
        }
        List<HangXianDianEntity> before = this.hangXianDian;
        this.hangXianDian = ObservableEntityList.observed(value, ctx.collectionSink(this, "db30fecf275d41118279c12b75e0c1b3"));
        markDirty(3);
        ctx.onMemberChanged(this, "db30fecf275d41118279c12b75e0c1b3", before, value);
    }

    /**
     * 直接写入航线点（不发事件；仅用于初始化与对象创建期）
     */
    public void setHangXianDian(List<HangXianDianEntity> value) {
        this.hangXianDian = value;
    }

    @Override
    public List<CombatPlanEntity> getCombatPlan() {
        return this.combatPlan;
    }

    /**
     * 写入作战计划并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCombatPlan(List<CombatPlanEntity> value, GromaWorldContext ctx) {
        if (this.combatPlan == value) {
            return;
        }
        List<CombatPlanEntity> before = this.combatPlan;
        this.combatPlan = ObservableEntityList.observed(value, ctx.collectionSink(this, "84b81a3952c44a39ae2c856b75a97c3c"));
        markDirty(4);
        ctx.onMemberChanged(this, "84b81a3952c44a39ae2c856b75a97c3c", before, value);
    }

    /**
     * 直接写入作战计划（不发事件；仅用于初始化与对象创建期）
     */
    public void setCombatPlan(List<CombatPlanEntity> value) {
        this.combatPlan = value;
    }

    @Override
    public long getZhiDingCombatPlanIdentifier() {
        return this.zhiDingCombatPlanIdentifier;
    }

    /**
     * 写入指定作战计划标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhiDingCombatPlanIdentifier(long value, GromaWorldContext ctx) {
        if (this.zhiDingCombatPlanIdentifier == value) {
            return;
        }
        long before = this.zhiDingCombatPlanIdentifier;
        this.zhiDingCombatPlanIdentifier = value;
        markDirty(5);
        ctx.onMemberChanged(this, "1252ac5bffbe4e3b906206ca36906542", before, value);
    }

    /**
     * 直接写入指定作战计划标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhiDingCombatPlanIdentifier(long value) {
        this.zhiDingCombatPlanIdentifier = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "dd82c87b63ae4aecb64471cb4c08bda6" -> {
                return this.chouHuaDiTu;
            }
            case "66d45af3eea34f698f4fcc5b873dabc8" -> {
                return this.taiShiSheShiDanYuan;
            }
            case "d8926dad81ce475c878e3efb0beff420" -> {
                return this.zuoZhanTime;
            }
            case "db30fecf275d41118279c12b75e0c1b3" -> {
                return this.hangXianDian;
            }
            case "84b81a3952c44a39ae2c856b75a97c3c" -> {
                return this.combatPlan;
            }
            case "1252ac5bffbe4e3b906206ca36906542" -> {
                return this.zhiDingCombatPlanIdentifier;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "dd82c87b63ae4aecb64471cb4c08bda6" -> {
                this.setChouHuaDiTu((GisDiTuServiceEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "66d45af3eea34f698f4fcc5b873dabc8" -> {
                this.setTaiShiSheShiDanYuan((List<SheShiDanYuanEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "d8926dad81ce475c878e3efb0beff420" -> {
                this.setZuoZhanTime((List<ZuoZhanTimeEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "db30fecf275d41118279c12b75e0c1b3" -> {
                this.setHangXianDian((List<HangXianDianEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "84b81a3952c44a39ae2c856b75a97c3c" -> {
                this.setCombatPlan((List<CombatPlanEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "1252ac5bffbe4e3b906206ca36906542" -> {
                this.setZhiDingCombatPlanIdentifier(GromaValues.toLong(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public SmartPlanningSituationMapEntity copy(GromaWorldContext ctx) {
        SmartPlanningSituationMapEntity copy = new SmartPlanningSituationMapEntity(ctx.nextInstanceId("SmartPlanningSituationMap"));
        copy.openCreation();
        copy.setChouHuaDiTu(this.getChouHuaDiTu(), ctx);
        copy.setTaiShiSheShiDanYuan(this.getTaiShiSheShiDanYuan());
        copy.setZuoZhanTime(this.getZuoZhanTime());
        copy.setHangXianDian(this.getHangXianDian());
        copy.setCombatPlan(this.getCombatPlan());
        copy.setZhiDingCombatPlanIdentifier(this.getZhiDingCombatPlanIdentifier());
        ctx.register(copy);
        return copy;
    }
}
