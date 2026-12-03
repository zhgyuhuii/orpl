package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.IThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import com.groma.models.emergencydeduction.model.entity.api.ThreeStationTwoSectionWaterloggingYuTrainRunningReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 三站两区间积水与列车运行实体（方圆对象类型原名：三站两区间积水与列车运行）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>金水区降雨（jinshuiRainfall，REF）</li>
 * <li>金水区海滩寺站（jinshuiHaitansiZhan，REF）</li>
 * <li>海滩寺站与海沙区间（haitansiZhanYuHaiShaSection，REF）</li>
 * <li>金水区沙口路站（jinshuiShakouluZhan，REF）</li>
 * <li>金水区月季公园站（jinshuiYueJiGongYuanZhan，REF）</li>
 * <li>沙口路站与海沙区间（shakouluZhanYuHaiShaSection，REF）</li>
 * <li>沙口路站与沙月区间（shakouluZhanYuShaYueSection，REF）</li>
 * <li>月季公园站与沙月区间（yueJiGongYuanZhanYuShaYueSection，REF）</li>
 * <li>线路与列车（lineWithTrain，REF）</li>
 * <li>水泵调运安排（shuiBengDiaoYunAnPai，REF）</li>
 * <li>事件播报（shiJianBoBao，REF）</li>
 * </ul>
 * 事件接线（类型设计视图）：
 * <ul>
 * <li>当是否到达终点站 发生【值变化(v)】 且满足线上判断 = true 时，启动过程「列车折返」</li>
 * </ul>
 */
@Schema(
        title = "三站两区间积水与列车运行",
        description = "方圆对象类型：三站两区间积水与列车运行"
)
@GromaMeta(
        id = "d1bcde361aa04509be8878d5de798984",
        zhName = "三站两区间积水与列车运行",
        kind = "TYPE"
)
public class ThreeStationTwoSectionWaterloggingYuTrainRunningEntity extends BaseSimEntity implements ThreeStationTwoSectionWaterloggingYuTrainRunningReadOnly, IThreeStationTwoSectionWaterloggingYuTrainRunningEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("3854f698f8f642879ef4c9adcee412ad", "金水区降雨", "jinshuiRainfall", "REF", "com.groma.models.emergencydeduction.model.entity.RainfallYuAreaEntity", ""), new GromaMemberMeta("92d8676cc6f54745aec7d1ca8fcbf0c3", "金水区海滩寺站", "jinshuiHaitansiZhan", "REF", "com.groma.models.emergencydeduction.model.entity.AreaYuStationEntity", ""), new GromaMemberMeta("1ee1207863ba4cd59a35610c0b97f6ec", "海滩寺站与海沙区间", "haitansiZhanYuHaiShaSection", "REF", "com.groma.models.emergencydeduction.model.entity.SectionYuStationEntity", ""), new GromaMemberMeta("c03381604b49441d9bfd325296c6c44c", "金水区沙口路站", "jinshuiShakouluZhan", "REF", "com.groma.models.emergencydeduction.model.entity.AreaYuStationEntity", ""), new GromaMemberMeta("a91a3271b7a04f1a80cc47c5ccfd7dfb", "金水区月季公园站", "jinshuiYueJiGongYuanZhan", "REF", "com.groma.models.emergencydeduction.model.entity.AreaYuStationEntity", ""), new GromaMemberMeta("ccc72aef7d0e40efb44b658d650cae90", "沙口路站与海沙区间", "shakouluZhanYuHaiShaSection", "REF", "com.groma.models.emergencydeduction.model.entity.SectionYuStationEntity", ""), new GromaMemberMeta("64d406ac3797454abca6fb0996d495e0", "沙口路站与沙月区间", "shakouluZhanYuShaYueSection", "REF", "com.groma.models.emergencydeduction.model.entity.SectionYuStationEntity", ""), new GromaMemberMeta("b7469d6bbb9347f89dae3727eef1d4f7", "月季公园站与沙月区间", "yueJiGongYuanZhanYuShaYueSection", "REF", "com.groma.models.emergencydeduction.model.entity.SectionYuStationEntity", ""), new GromaMemberMeta("83b3540b562748a4abd500a56c2cb1ef", "线路与列车", "lineWithTrain", "REF", "com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity", ""), new GromaMemberMeta("1000f6ceb6144e6cbabc45608ab25900", "水泵调运安排", "shuiBengDiaoYunAnPai", "REF", "com.groma.models.emergencydeduction.model.entity.ShuiBengDiaoYunAnPaiEntity", ""), new GromaMemberMeta("91975d25d86448fd8eea966c5982a1e9", "事件播报", "shiJianBoBao", "REF", "com.groma.models.emergencydeduction.model.entity.ShiJianQiangEntity", ""));

    /**
     * 金水区降雨（方圆对象成员原名：金水区降雨）
     */
    @Schema(
            title = "金水区降雨",
            description = "金水区降雨",
            example = "jinshuiRainfall_01"
    )
    @GromaMeta(
            id = "3854f698f8f642879ef4c9adcee412ad",
            zhName = "金水区降雨",
            kind = "FIELD"
    )
    private RainfallYuAreaEntity jinshuiRainfall = null;

    /**
     * 金水区海滩寺站（方圆对象成员原名：金水区海滩寺站）
     */
    @Schema(
            title = "金水区海滩寺站",
            description = "金水区海滩寺站",
            example = "jinshuiHaitansiZhan_01"
    )
    @GromaMeta(
            id = "92d8676cc6f54745aec7d1ca8fcbf0c3",
            zhName = "金水区海滩寺站",
            kind = "FIELD"
    )
    private AreaYuStationEntity jinshuiHaitansiZhan = null;

    /**
     * 海滩寺站与海沙区间（方圆对象成员原名：海滩寺站与海沙区间）
     */
    @Schema(
            title = "海滩寺站与海沙区间",
            description = "海滩寺站与海沙区间",
            example = "haitansiZhanYuHaiShaSection_01"
    )
    @GromaMeta(
            id = "1ee1207863ba4cd59a35610c0b97f6ec",
            zhName = "海滩寺站与海沙区间",
            kind = "FIELD"
    )
    private SectionYuStationEntity haitansiZhanYuHaiShaSection = null;

    /**
     * 金水区沙口路站（方圆对象成员原名：金水区沙口路站）
     */
    @Schema(
            title = "金水区沙口路站",
            description = "金水区沙口路站",
            example = "jinshuiShakouluZhan_01"
    )
    @GromaMeta(
            id = "c03381604b49441d9bfd325296c6c44c",
            zhName = "金水区沙口路站",
            kind = "FIELD"
    )
    private AreaYuStationEntity jinshuiShakouluZhan = null;

    /**
     * 金水区月季公园站（方圆对象成员原名：金水区月季公园站）
     */
    @Schema(
            title = "金水区月季公园站",
            description = "金水区月季公园站",
            example = "jinshuiYueJiGongYuanZhan_01"
    )
    @GromaMeta(
            id = "a91a3271b7a04f1a80cc47c5ccfd7dfb",
            zhName = "金水区月季公园站",
            kind = "FIELD"
    )
    private AreaYuStationEntity jinshuiYueJiGongYuanZhan = null;

    /**
     * 沙口路站与海沙区间（方圆对象成员原名：沙口路站与海沙区间）
     */
    @Schema(
            title = "沙口路站与海沙区间",
            description = "沙口路站与海沙区间",
            example = "shakouluZhanYuHaiShaSection_01"
    )
    @GromaMeta(
            id = "ccc72aef7d0e40efb44b658d650cae90",
            zhName = "沙口路站与海沙区间",
            kind = "FIELD"
    )
    private SectionYuStationEntity shakouluZhanYuHaiShaSection = null;

    /**
     * 沙口路站与沙月区间（方圆对象成员原名：沙口路站与沙月区间）
     */
    @Schema(
            title = "沙口路站与沙月区间",
            description = "沙口路站与沙月区间",
            example = "shakouluZhanYuShaYueSection_01"
    )
    @GromaMeta(
            id = "64d406ac3797454abca6fb0996d495e0",
            zhName = "沙口路站与沙月区间",
            kind = "FIELD"
    )
    private SectionYuStationEntity shakouluZhanYuShaYueSection = null;

    /**
     * 月季公园站与沙月区间（方圆对象成员原名：月季公园站与沙月区间）
     */
    @Schema(
            title = "月季公园站与沙月区间",
            description = "月季公园站与沙月区间",
            example = "yueJiGongYuanZhanYuShaYueSection_01"
    )
    @GromaMeta(
            id = "b7469d6bbb9347f89dae3727eef1d4f7",
            zhName = "月季公园站与沙月区间",
            kind = "FIELD"
    )
    private SectionYuStationEntity yueJiGongYuanZhanYuShaYueSection = null;

    /**
     * 线路与列车（方圆对象成员原名：线路与列车）
     */
    @Schema(
            title = "线路与列车",
            description = "线路与列车",
            example = "lineWithTrain_01"
    )
    @GromaMeta(
            id = "83b3540b562748a4abd500a56c2cb1ef",
            zhName = "线路与列车",
            kind = "FIELD"
    )
    private LineWithTrainEntity lineWithTrain = null;

    /**
     * 水泵调运安排（方圆对象成员原名：水泵调运安排）
     */
    @Schema(
            title = "水泵调运安排",
            description = "水泵调运安排",
            example = "shuiBengDiaoYunAnPai_01"
    )
    @GromaMeta(
            id = "1000f6ceb6144e6cbabc45608ab25900",
            zhName = "水泵调运安排",
            kind = "FIELD"
    )
    private ShuiBengDiaoYunAnPaiEntity shuiBengDiaoYunAnPai = null;

    /**
     * 事件播报（方圆对象成员原名：事件播报）
     */
    @Schema(
            title = "事件播报",
            description = "事件播报",
            example = "shiJianBoBao_01"
    )
    @GromaMeta(
            id = "91975d25d86448fd8eea966c5982a1e9",
            zhName = "事件播报",
            kind = "FIELD"
    )
    private ShiJianQiangEntity shiJianBoBao = null;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ThreeStationTwoSectionWaterloggingYuTrainRunningEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ThreeStationTwoSectionWaterloggingYuTrainRunning";
    }

    @Override
    public String getTypeZhName() {
        return "三站两区间积水与列车运行";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public RainfallYuAreaEntity getJinshuiRainfall() {
        return this.jinshuiRainfall;
    }

    /**
     * 写入金水区降雨并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setJinshuiRainfall(RainfallYuAreaEntity value, GromaWorldContext ctx) {
        if (this.jinshuiRainfall == value) {
            return;
        }
        RainfallYuAreaEntity before = this.jinshuiRainfall;
        this.jinshuiRainfall = value;
        markDirty(0);
        ctx.onMemberChanged(this, "3854f698f8f642879ef4c9adcee412ad", before, value);
    }

    @Override
    public AreaYuStationEntity getJinshuiHaitansiZhan() {
        return this.jinshuiHaitansiZhan;
    }

    /**
     * 写入金水区海滩寺站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setJinshuiHaitansiZhan(AreaYuStationEntity value, GromaWorldContext ctx) {
        if (this.jinshuiHaitansiZhan == value) {
            return;
        }
        AreaYuStationEntity before = this.jinshuiHaitansiZhan;
        this.jinshuiHaitansiZhan = value;
        markDirty(1);
        ctx.onMemberChanged(this, "92d8676cc6f54745aec7d1ca8fcbf0c3", before, value);
    }

    @Override
    public SectionYuStationEntity getHaitansiZhanYuHaiShaSection() {
        return this.haitansiZhanYuHaiShaSection;
    }

    /**
     * 写入海滩寺站与海沙区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setHaitansiZhanYuHaiShaSection(SectionYuStationEntity value,
            GromaWorldContext ctx) {
        if (this.haitansiZhanYuHaiShaSection == value) {
            return;
        }
        SectionYuStationEntity before = this.haitansiZhanYuHaiShaSection;
        this.haitansiZhanYuHaiShaSection = value;
        markDirty(2);
        ctx.onMemberChanged(this, "1ee1207863ba4cd59a35610c0b97f6ec", before, value);
    }

    @Override
    public AreaYuStationEntity getJinshuiShakouluZhan() {
        return this.jinshuiShakouluZhan;
    }

    /**
     * 写入金水区沙口路站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setJinshuiShakouluZhan(AreaYuStationEntity value, GromaWorldContext ctx) {
        if (this.jinshuiShakouluZhan == value) {
            return;
        }
        AreaYuStationEntity before = this.jinshuiShakouluZhan;
        this.jinshuiShakouluZhan = value;
        markDirty(3);
        ctx.onMemberChanged(this, "c03381604b49441d9bfd325296c6c44c", before, value);
    }

    @Override
    public AreaYuStationEntity getJinshuiYueJiGongYuanZhan() {
        return this.jinshuiYueJiGongYuanZhan;
    }

    /**
     * 写入金水区月季公园站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setJinshuiYueJiGongYuanZhan(AreaYuStationEntity value, GromaWorldContext ctx) {
        if (this.jinshuiYueJiGongYuanZhan == value) {
            return;
        }
        AreaYuStationEntity before = this.jinshuiYueJiGongYuanZhan;
        this.jinshuiYueJiGongYuanZhan = value;
        markDirty(4);
        ctx.onMemberChanged(this, "a91a3271b7a04f1a80cc47c5ccfd7dfb", before, value);
    }

    @Override
    public SectionYuStationEntity getShakouluZhanYuHaiShaSection() {
        return this.shakouluZhanYuHaiShaSection;
    }

    /**
     * 写入沙口路站与海沙区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShakouluZhanYuHaiShaSection(SectionYuStationEntity value,
            GromaWorldContext ctx) {
        if (this.shakouluZhanYuHaiShaSection == value) {
            return;
        }
        SectionYuStationEntity before = this.shakouluZhanYuHaiShaSection;
        this.shakouluZhanYuHaiShaSection = value;
        markDirty(5);
        ctx.onMemberChanged(this, "ccc72aef7d0e40efb44b658d650cae90", before, value);
    }

    @Override
    public SectionYuStationEntity getShakouluZhanYuShaYueSection() {
        return this.shakouluZhanYuShaYueSection;
    }

    /**
     * 写入沙口路站与沙月区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShakouluZhanYuShaYueSection(SectionYuStationEntity value,
            GromaWorldContext ctx) {
        if (this.shakouluZhanYuShaYueSection == value) {
            return;
        }
        SectionYuStationEntity before = this.shakouluZhanYuShaYueSection;
        this.shakouluZhanYuShaYueSection = value;
        markDirty(6);
        ctx.onMemberChanged(this, "64d406ac3797454abca6fb0996d495e0", before, value);
    }

    @Override
    public SectionYuStationEntity getYueJiGongYuanZhanYuShaYueSection() {
        return this.yueJiGongYuanZhanYuShaYueSection;
    }

    /**
     * 写入月季公园站与沙月区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setYueJiGongYuanZhanYuShaYueSection(SectionYuStationEntity value,
            GromaWorldContext ctx) {
        if (this.yueJiGongYuanZhanYuShaYueSection == value) {
            return;
        }
        SectionYuStationEntity before = this.yueJiGongYuanZhanYuShaYueSection;
        this.yueJiGongYuanZhanYuShaYueSection = value;
        markDirty(7);
        ctx.onMemberChanged(this, "b7469d6bbb9347f89dae3727eef1d4f7", before, value);
    }

    @Override
    public LineWithTrainEntity getLineWithTrain() {
        return this.lineWithTrain;
    }

    /**
     * 写入线路与列车并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setLineWithTrain(LineWithTrainEntity value, GromaWorldContext ctx) {
        if (this.lineWithTrain == value) {
            return;
        }
        LineWithTrainEntity before = this.lineWithTrain;
        this.lineWithTrain = value;
        markDirty(8);
        ctx.onMemberChanged(this, "83b3540b562748a4abd500a56c2cb1ef", before, value);
    }

    @Override
    public ShuiBengDiaoYunAnPaiEntity getShuiBengDiaoYunAnPai() {
        return this.shuiBengDiaoYunAnPai;
    }

    /**
     * 写入水泵调运安排并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShuiBengDiaoYunAnPai(ShuiBengDiaoYunAnPaiEntity value, GromaWorldContext ctx) {
        if (this.shuiBengDiaoYunAnPai == value) {
            return;
        }
        ShuiBengDiaoYunAnPaiEntity before = this.shuiBengDiaoYunAnPai;
        this.shuiBengDiaoYunAnPai = value;
        markDirty(9);
        ctx.onMemberChanged(this, "1000f6ceb6144e6cbabc45608ab25900", before, value);
    }

    @Override
    public ShiJianQiangEntity getShiJianBoBao() {
        return this.shiJianBoBao;
    }

    /**
     * 写入事件播报并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShiJianBoBao(ShiJianQiangEntity value, GromaWorldContext ctx) {
        if (this.shiJianBoBao == value) {
            return;
        }
        ShiJianQiangEntity before = this.shiJianBoBao;
        this.shiJianBoBao = value;
        markDirty(10);
        ctx.onMemberChanged(this, "91975d25d86448fd8eea966c5982a1e9", before, value);
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "3854f698f8f642879ef4c9adcee412ad" -> {
                return this.jinshuiRainfall;
            }
            case "92d8676cc6f54745aec7d1ca8fcbf0c3" -> {
                return this.jinshuiHaitansiZhan;
            }
            case "1ee1207863ba4cd59a35610c0b97f6ec" -> {
                return this.haitansiZhanYuHaiShaSection;
            }
            case "c03381604b49441d9bfd325296c6c44c" -> {
                return this.jinshuiShakouluZhan;
            }
            case "a91a3271b7a04f1a80cc47c5ccfd7dfb" -> {
                return this.jinshuiYueJiGongYuanZhan;
            }
            case "ccc72aef7d0e40efb44b658d650cae90" -> {
                return this.shakouluZhanYuHaiShaSection;
            }
            case "64d406ac3797454abca6fb0996d495e0" -> {
                return this.shakouluZhanYuShaYueSection;
            }
            case "b7469d6bbb9347f89dae3727eef1d4f7" -> {
                return this.yueJiGongYuanZhanYuShaYueSection;
            }
            case "83b3540b562748a4abd500a56c2cb1ef" -> {
                return this.lineWithTrain;
            }
            case "1000f6ceb6144e6cbabc45608ab25900" -> {
                return this.shuiBengDiaoYunAnPai;
            }
            case "91975d25d86448fd8eea966c5982a1e9" -> {
                return this.shiJianBoBao;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "3854f698f8f642879ef4c9adcee412ad" -> {
                this.setJinshuiRainfall((RainfallYuAreaEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "92d8676cc6f54745aec7d1ca8fcbf0c3" -> {
                this.setJinshuiHaitansiZhan((AreaYuStationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "1ee1207863ba4cd59a35610c0b97f6ec" -> {
                this.setHaitansiZhanYuHaiShaSection((SectionYuStationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "c03381604b49441d9bfd325296c6c44c" -> {
                this.setJinshuiShakouluZhan((AreaYuStationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "a91a3271b7a04f1a80cc47c5ccfd7dfb" -> {
                this.setJinshuiYueJiGongYuanZhan((AreaYuStationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "ccc72aef7d0e40efb44b658d650cae90" -> {
                this.setShakouluZhanYuHaiShaSection((SectionYuStationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "64d406ac3797454abca6fb0996d495e0" -> {
                this.setShakouluZhanYuShaYueSection((SectionYuStationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "b7469d6bbb9347f89dae3727eef1d4f7" -> {
                this.setYueJiGongYuanZhanYuShaYueSection((SectionYuStationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "83b3540b562748a4abd500a56c2cb1ef" -> {
                this.setLineWithTrain((LineWithTrainEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "1000f6ceb6144e6cbabc45608ab25900" -> {
                this.setShuiBengDiaoYunAnPai((ShuiBengDiaoYunAnPaiEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "91975d25d86448fd8eea966c5982a1e9" -> {
                this.setShiJianBoBao((ShiJianQiangEntity) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ThreeStationTwoSectionWaterloggingYuTrainRunningEntity copy(GromaWorldContext ctx) {
        ThreeStationTwoSectionWaterloggingYuTrainRunningEntity copy = new ThreeStationTwoSectionWaterloggingYuTrainRunningEntity(ctx.nextInstanceId("ThreeStationTwoSectionWaterloggingYuTrainRunning"));
        copy.openCreation();
        copy.setJinshuiRainfall(this.getJinshuiRainfall(), ctx);
        copy.setJinshuiHaitansiZhan(this.getJinshuiHaitansiZhan(), ctx);
        copy.setHaitansiZhanYuHaiShaSection(this.getHaitansiZhanYuHaiShaSection(), ctx);
        copy.setJinshuiShakouluZhan(this.getJinshuiShakouluZhan(), ctx);
        copy.setJinshuiYueJiGongYuanZhan(this.getJinshuiYueJiGongYuanZhan(), ctx);
        copy.setShakouluZhanYuHaiShaSection(this.getShakouluZhanYuHaiShaSection(), ctx);
        copy.setShakouluZhanYuShaYueSection(this.getShakouluZhanYuShaYueSection(), ctx);
        copy.setYueJiGongYuanZhanYuShaYueSection(this.getYueJiGongYuanZhanYuShaYueSection(), ctx);
        copy.setLineWithTrain(this.getLineWithTrain(), ctx);
        copy.setShuiBengDiaoYunAnPai(this.getShuiBengDiaoYunAnPai(), ctx);
        copy.setShiJianBoBao(this.getShiJianBoBao(), ctx);
        ctx.register(copy);
        return copy;
    }
}
