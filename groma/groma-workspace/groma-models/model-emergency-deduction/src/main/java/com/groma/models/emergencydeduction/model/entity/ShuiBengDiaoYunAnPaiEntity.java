package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.container.ObservableEntityList;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.IShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeduction.model.entity.api.ShuiBengDiaoYunAnPaiReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * 水泵调运安排实体（方圆对象类型原名：水泵调运安排）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>调运水泵（diaoYunShuiBeng，REF）</li>
 * <li>目标区间（targetSection，REF）</li>
 * <li>目标车站（targetStation，REF）</li>
 * <li>水泵部署车站关联（shuiBengBuShuStationRelation，REF）</li>
 * <li>水泵部署区间关联（shuiBengBuShuSectionRelation，REF）</li>
 * <li>车站标识（stationIdentifier，BASE）</li>
 * <li>区间标识（sectionIdentifier，BASE）</li>
 * <li>全部车站（allStation，LIST）</li>
 * <li>全部区间（allSection，LIST）</li>
 * </ul>
 * 事件接线（类型设计视图）：
 * <ul>
 * <li>当车站标识 发生【值变化(v)】 时，启动过程「选择目标车站」</li>
 * <li>当目标车站 发生【获得引用(ra)】 时，启动过程「调运水泵至车站」</li>
 * <li>当目标车站 发生【引用改向(rv)】 时，启动过程「调运水泵至车站」</li>
 * <li>当区间标识 发生【值变化(v)】 时，启动过程「选择目标区间」</li>
 * <li>当目标区间 发生【获得引用(ra)】 时，启动过程「调运水泵至区间」</li>
 * <li>当目标区间 发生【引用改向(rv)】 时，启动过程「调运水泵至区间」</li>
 * </ul>
 */
@Schema(
        title = "水泵调运安排",
        description = "方圆对象类型：水泵调运安排"
)
@GromaMeta(
        id = "480e35957e1c496d861845ea0d2d393c",
        zhName = "水泵调运安排",
        kind = "TYPE"
)
public class ShuiBengDiaoYunAnPaiEntity extends BaseSimEntity implements ShuiBengDiaoYunAnPaiReadOnly, IShuiBengDiaoYunAnPaiEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("414877c915cd40eda27df6b9975e845c", "调运水泵", "diaoYunShuiBeng", "REF", "com.groma.models.emergencydeduction.model.entity.YiDongShuiBengEntity", ""), new GromaMemberMeta("3a938a0b4dc748e4af6847adce0785e7", "目标区间", "targetSection", "REF", "com.groma.models.emergencydeduction.model.entity.MetroSectionEntity", ""), new GromaMemberMeta("05a5af6230d6496cae649fba4f80594b", "目标车站", "targetStation", "REF", "com.groma.models.emergencydeduction.model.entity.StationEntity", ""), new GromaMemberMeta("6db9258b029d41afbc44ef0724930a8e", "水泵部署车站关联", "shuiBengBuShuStationRelation", "REF", "com.groma.models.emergencydeduction.model.entity.StationYuYiDongShuiBengEntity", ""), new GromaMemberMeta("c29ad89726624041a765d30e45dbf229", "水泵部署区间关联", "shuiBengBuShuSectionRelation", "REF", "com.groma.models.emergencydeduction.model.entity.SectionYuYiDongShuiBengEntity", ""), new GromaMemberMeta("f07ba6dd833845e2aa4b8fed154ddc7e", "车站标识", "stationIdentifier", "BASE", "long", ""), new GromaMemberMeta("fb8155adb3ec4bd9984654692b396313", "区间标识", "sectionIdentifier", "BASE", "long", ""), new GromaMemberMeta("c51d655832574c23a04611098e87300b", "全部车站", "allStation", "LIST", "java.util.List<com.groma.models.emergencydeduction.model.entity.StationEntity>", ""), new GromaMemberMeta("df28c3e6f27542bf9878a180632d0e87", "全部区间", "allSection", "LIST", "java.util.List<com.groma.models.emergencydeduction.model.entity.MetroSectionEntity>", ""));

    /**
     * 调运水泵（方圆对象成员原名：调运水泵）
     */
    @Schema(
            title = "调运水泵",
            description = "调运水泵",
            example = "diaoYunShuiBeng_01"
    )
    @GromaMeta(
            id = "414877c915cd40eda27df6b9975e845c",
            zhName = "调运水泵",
            kind = "FIELD"
    )
    private YiDongShuiBengEntity diaoYunShuiBeng = null;

    /**
     * 目标区间（方圆对象成员原名：目标区间）
     * 事件触发关系：当目标区间 发生【获得引用(ra)】 时，启动过程「调运水泵至区间」
     * 事件触发关系：当目标区间 发生【引用改向(rv)】 时，启动过程「调运水泵至区间」
     */
    @Schema(
            title = "目标区间",
            description = "目标区间",
            example = "targetSection_01"
    )
    @GromaMeta(
            id = "3a938a0b4dc748e4af6847adce0785e7",
            zhName = "目标区间",
            kind = "FIELD"
    )
    private MetroSectionEntity targetSection = null;

    /**
     * 目标车站（方圆对象成员原名：目标车站）
     * 事件触发关系：当目标车站 发生【获得引用(ra)】 时，启动过程「调运水泵至车站」
     * 事件触发关系：当目标车站 发生【引用改向(rv)】 时，启动过程「调运水泵至车站」
     */
    @Schema(
            title = "目标车站",
            description = "目标车站",
            example = "targetStation_01"
    )
    @GromaMeta(
            id = "05a5af6230d6496cae649fba4f80594b",
            zhName = "目标车站",
            kind = "FIELD"
    )
    private StationEntity targetStation = null;

    /**
     * 水泵部署车站关联（方圆对象成员原名：水泵部署车站关联）
     */
    @Schema(
            title = "水泵部署车站关联",
            description = "水泵部署车站关联",
            example = "shuiBengBuShuStationRelation_01"
    )
    @GromaMeta(
            id = "6db9258b029d41afbc44ef0724930a8e",
            zhName = "水泵部署车站关联",
            kind = "FIELD"
    )
    private StationYuYiDongShuiBengEntity shuiBengBuShuStationRelation = null;

    /**
     * 水泵部署区间关联（方圆对象成员原名：水泵部署区间关联）
     */
    @Schema(
            title = "水泵部署区间关联",
            description = "水泵部署区间关联",
            example = "shuiBengBuShuSectionRelation_01"
    )
    @GromaMeta(
            id = "c29ad89726624041a765d30e45dbf229",
            zhName = "水泵部署区间关联",
            kind = "FIELD"
    )
    private SectionYuYiDongShuiBengEntity shuiBengBuShuSectionRelation = null;

    /**
     * 车站标识（方圆属性成员原名：车站标识）
     * 事件触发关系：当车站标识 发生【值变化(v)】 时，启动过程「选择目标车站」
     */
    @Schema(
            title = "车站标识",
            description = "车站标识",
            example = "0"
    )
    @GromaMeta(
            id = "f07ba6dd833845e2aa4b8fed154ddc7e",
            zhName = "车站标识",
            kind = "FIELD"
    )
    private long stationIdentifier = 0L;

    /**
     * 区间标识（方圆属性成员原名：区间标识）
     * 事件触发关系：当区间标识 发生【值变化(v)】 时，启动过程「选择目标区间」
     */
    @Schema(
            title = "区间标识",
            description = "区间标识",
            example = "0"
    )
    @GromaMeta(
            id = "fb8155adb3ec4bd9984654692b396313",
            zhName = "区间标识",
            kind = "FIELD"
    )
    private long sectionIdentifier = 0L;

    /**
     * 全部车站（方圆属性成员原名：全部车站）
     */
    @Schema(
            title = "全部车站",
            description = "全部车站",
            example = "[]"
    )
    @GromaMeta(
            id = "c51d655832574c23a04611098e87300b",
            zhName = "全部车站",
            kind = "FIELD"
    )
    private List<StationEntity> allStation = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 全部区间（方圆属性成员原名：全部区间）
     */
    @Schema(
            title = "全部区间",
            description = "全部区间",
            example = "[]"
    )
    @GromaMeta(
            id = "df28c3e6f27542bf9878a180632d0e87",
            zhName = "全部区间",
            kind = "FIELD"
    )
    private List<MetroSectionEntity> allSection = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ShuiBengDiaoYunAnPaiEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ShuiBengDiaoYunAnPai";
    }

    @Override
    public String getTypeZhName() {
        return "水泵调运安排";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public YiDongShuiBengEntity getDiaoYunShuiBeng() {
        return this.diaoYunShuiBeng;
    }

    /**
     * 写入调运水泵并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setDiaoYunShuiBeng(YiDongShuiBengEntity value, GromaWorldContext ctx) {
        if (this.diaoYunShuiBeng == value) {
            return;
        }
        YiDongShuiBengEntity before = this.diaoYunShuiBeng;
        this.diaoYunShuiBeng = value;
        markDirty(0);
        ctx.onMemberChanged(this, "414877c915cd40eda27df6b9975e845c", before, value);
    }

    @Override
    public MetroSectionEntity getTargetSection() {
        return this.targetSection;
    }

    /**
     * 写入目标区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setTargetSection(MetroSectionEntity value, GromaWorldContext ctx) {
        if (this.targetSection == value) {
            return;
        }
        MetroSectionEntity before = this.targetSection;
        this.targetSection = value;
        markDirty(1);
        ctx.onMemberChanged(this, "3a938a0b4dc748e4af6847adce0785e7", before, value);
    }

    @Override
    public StationEntity getTargetStation() {
        return this.targetStation;
    }

    /**
     * 写入目标车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setTargetStation(StationEntity value, GromaWorldContext ctx) {
        if (this.targetStation == value) {
            return;
        }
        StationEntity before = this.targetStation;
        this.targetStation = value;
        markDirty(2);
        ctx.onMemberChanged(this, "05a5af6230d6496cae649fba4f80594b", before, value);
    }

    @Override
    public StationYuYiDongShuiBengEntity getShuiBengBuShuStationRelation() {
        return this.shuiBengBuShuStationRelation;
    }

    /**
     * 写入水泵部署车站关联并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShuiBengBuShuStationRelation(StationYuYiDongShuiBengEntity value,
            GromaWorldContext ctx) {
        if (this.shuiBengBuShuStationRelation == value) {
            return;
        }
        StationYuYiDongShuiBengEntity before = this.shuiBengBuShuStationRelation;
        this.shuiBengBuShuStationRelation = value;
        markDirty(3);
        ctx.onMemberChanged(this, "6db9258b029d41afbc44ef0724930a8e", before, value);
    }

    @Override
    public SectionYuYiDongShuiBengEntity getShuiBengBuShuSectionRelation() {
        return this.shuiBengBuShuSectionRelation;
    }

    /**
     * 写入水泵部署区间关联并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShuiBengBuShuSectionRelation(SectionYuYiDongShuiBengEntity value,
            GromaWorldContext ctx) {
        if (this.shuiBengBuShuSectionRelation == value) {
            return;
        }
        SectionYuYiDongShuiBengEntity before = this.shuiBengBuShuSectionRelation;
        this.shuiBengBuShuSectionRelation = value;
        markDirty(4);
        ctx.onMemberChanged(this, "c29ad89726624041a765d30e45dbf229", before, value);
    }

    @Override
    public long getStationIdentifier() {
        return this.stationIdentifier;
    }

    /**
     * 写入车站标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setStationIdentifier(long value, GromaWorldContext ctx) {
        if (this.stationIdentifier == value) {
            return;
        }
        long before = this.stationIdentifier;
        this.stationIdentifier = value;
        markDirty(5);
        ctx.onMemberChanged(this, "f07ba6dd833845e2aa4b8fed154ddc7e", before, value);
    }

    /**
     * 直接写入车站标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setStationIdentifier(long value) {
        this.stationIdentifier = value;
    }

    @Override
    public long getSectionIdentifier() {
        return this.sectionIdentifier;
    }

    /**
     * 写入区间标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setSectionIdentifier(long value, GromaWorldContext ctx) {
        if (this.sectionIdentifier == value) {
            return;
        }
        long before = this.sectionIdentifier;
        this.sectionIdentifier = value;
        markDirty(6);
        ctx.onMemberChanged(this, "fb8155adb3ec4bd9984654692b396313", before, value);
    }

    /**
     * 直接写入区间标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setSectionIdentifier(long value) {
        this.sectionIdentifier = value;
    }

    @Override
    public List<StationEntity> getAllStation() {
        return this.allStation;
    }

    /**
     * 写入全部车站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setAllStation(List<StationEntity> value, GromaWorldContext ctx) {
        if (this.allStation == value) {
            return;
        }
        List<StationEntity> before = this.allStation;
        this.allStation = ObservableEntityList.observed(value, ctx.collectionSink(this, "c51d655832574c23a04611098e87300b"));
        markDirty(7);
        ctx.onMemberChanged(this, "c51d655832574c23a04611098e87300b", before, value);
    }

    /**
     * 直接写入全部车站（不发事件；仅用于初始化与对象创建期）
     */
    public void setAllStation(List<StationEntity> value) {
        this.allStation = value;
    }

    @Override
    public List<MetroSectionEntity> getAllSection() {
        return this.allSection;
    }

    /**
     * 写入全部区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setAllSection(List<MetroSectionEntity> value, GromaWorldContext ctx) {
        if (this.allSection == value) {
            return;
        }
        List<MetroSectionEntity> before = this.allSection;
        this.allSection = ObservableEntityList.observed(value, ctx.collectionSink(this, "df28c3e6f27542bf9878a180632d0e87"));
        markDirty(8);
        ctx.onMemberChanged(this, "df28c3e6f27542bf9878a180632d0e87", before, value);
    }

    /**
     * 直接写入全部区间（不发事件；仅用于初始化与对象创建期）
     */
    public void setAllSection(List<MetroSectionEntity> value) {
        this.allSection = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "414877c915cd40eda27df6b9975e845c" -> {
                return this.diaoYunShuiBeng;
            }
            case "3a938a0b4dc748e4af6847adce0785e7" -> {
                return this.targetSection;
            }
            case "05a5af6230d6496cae649fba4f80594b" -> {
                return this.targetStation;
            }
            case "6db9258b029d41afbc44ef0724930a8e" -> {
                return this.shuiBengBuShuStationRelation;
            }
            case "c29ad89726624041a765d30e45dbf229" -> {
                return this.shuiBengBuShuSectionRelation;
            }
            case "f07ba6dd833845e2aa4b8fed154ddc7e" -> {
                return this.stationIdentifier;
            }
            case "fb8155adb3ec4bd9984654692b396313" -> {
                return this.sectionIdentifier;
            }
            case "c51d655832574c23a04611098e87300b" -> {
                return this.allStation;
            }
            case "df28c3e6f27542bf9878a180632d0e87" -> {
                return this.allSection;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "414877c915cd40eda27df6b9975e845c" -> {
                this.setDiaoYunShuiBeng((YiDongShuiBengEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "3a938a0b4dc748e4af6847adce0785e7" -> {
                this.setTargetSection((MetroSectionEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "05a5af6230d6496cae649fba4f80594b" -> {
                this.setTargetStation((StationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "6db9258b029d41afbc44ef0724930a8e" -> {
                this.setShuiBengBuShuStationRelation((StationYuYiDongShuiBengEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "c29ad89726624041a765d30e45dbf229" -> {
                this.setShuiBengBuShuSectionRelation((SectionYuYiDongShuiBengEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "f07ba6dd833845e2aa4b8fed154ddc7e" -> {
                this.setStationIdentifier(GromaValues.toLong(value), ctx);
            }
            case "fb8155adb3ec4bd9984654692b396313" -> {
                this.setSectionIdentifier(GromaValues.toLong(value), ctx);
            }
            case "c51d655832574c23a04611098e87300b" -> {
                this.setAllStation((List<StationEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "df28c3e6f27542bf9878a180632d0e87" -> {
                this.setAllSection((List<MetroSectionEntity>) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ShuiBengDiaoYunAnPaiEntity copy(GromaWorldContext ctx) {
        ShuiBengDiaoYunAnPaiEntity copy = new ShuiBengDiaoYunAnPaiEntity(ctx.nextInstanceId("ShuiBengDiaoYunAnPai"));
        copy.openCreation();
        copy.setDiaoYunShuiBeng(this.getDiaoYunShuiBeng(), ctx);
        copy.setTargetSection(this.getTargetSection(), ctx);
        copy.setTargetStation(this.getTargetStation(), ctx);
        copy.setShuiBengBuShuStationRelation(this.getShuiBengBuShuStationRelation(), ctx);
        copy.setShuiBengBuShuSectionRelation(this.getShuiBengBuShuSectionRelation(), ctx);
        copy.setStationIdentifier(this.getStationIdentifier());
        copy.setSectionIdentifier(this.getSectionIdentifier());
        copy.setAllStation(this.getAllStation());
        copy.setAllSection(this.getAllSection());
        ctx.register(copy);
        return copy;
    }
}
