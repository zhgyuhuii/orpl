package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.DiTieNeiLaoYingJiTuiYanXiTongReadOnly;
import com.groma.models.emergencydeduction.model.entity.api.IDiTieNeiLaoYingJiTuiYanXiTongEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 地铁内涝应急推演系统实体（方圆对象类型原名：地铁内涝应急推演系统）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>金水区降雨（jinshuiRainfall，REF）</li>
 * <li>金水区海滩寺站（jinshui，REF）</li>
 * <li>金水区沙口路站（jinshui2，REF）</li>
 * <li>金水区月季公园站（jinshuiYueJiGongYuanZhan，REF）</li>
 * <li>海滩寺站与海沙区间（haitansi，REF）</li>
 * <li>沙口路站与海沙区间（inletFlowSection，REF）</li>
 * <li>沙口路站与沙月区间（shakouluZhanYuShaYueSection，REF）</li>
 * <li>月季公园站与沙月区间（yueJiGongYuanZhanYuShaYueSection，REF）</li>
 * <li>事件播报（shiJianBoBao，REF）</li>
 * <li>线路与列车（lineWithTrain，REF）</li>
 * </ul>
 * 事件接线（类型设计视图）：
 * <ul>
 * <li>当是否到达终点站 发生【值变化(v)】 且满足线上判断 = true 时，启动过程「列车折返」</li>
 * </ul>
 */
@Schema(
        title = "地铁内涝应急推演系统",
        description = "方圆对象类型：地铁内涝应急推演系统"
)
@GromaMeta(
        id = "a8e4922f2edf4263850f77963e49f4d7",
        zhName = "地铁内涝应急推演系统",
        kind = "TYPE"
)
public class DiTieNeiLaoYingJiTuiYanXiTongEntity extends BaseSimEntity implements DiTieNeiLaoYingJiTuiYanXiTongReadOnly, IDiTieNeiLaoYingJiTuiYanXiTongEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("79849bba6ae6439ea046142703c4647d", "金水区降雨", "jinshuiRainfall", "REF", "com.groma.models.emergencydeduction.model.entity.RainfallAffectedAreaEntity", ""), new GromaMemberMeta("33a6f7331ff340e89eb1f1998521b9cf", "金水区海滩寺站", "jinshui", "REF", "com.groma.models.emergencydeduction.model.entity.AreaWithStationEntity", ""), new GromaMemberMeta("27187487ac0141ed8af35eb87a96cb10", "金水区沙口路站", "jinshui2", "REF", "com.groma.models.emergencydeduction.model.entity.AreaWithStationEntity", ""), new GromaMemberMeta("10ce94df082f48439c845952ba496d7f", "金水区月季公园站", "jinshuiYueJiGongYuanZhan", "REF", "com.groma.models.emergencydeduction.model.entity.AreaWithStationEntity", ""), new GromaMemberMeta("46a53e9928f24a3f9e98d0aff5b1b7ab", "海滩寺站与海沙区间", "haitansi", "REF", "com.groma.models.emergencydeduction.model.entity.SectionWithTrainEntity", ""), new GromaMemberMeta("9c60281e8c164dbe931107b4555dc90e", "沙口路站与海沙区间", "inletFlowSection", "REF", "com.groma.models.emergencydeduction.model.entity.SectionWithTrainEntity", ""), new GromaMemberMeta("b9bef10c5fcf413483737694349e88c7", "沙口路站与沙月区间", "shakouluZhanYuShaYueSection", "REF", "com.groma.models.emergencydeduction.model.entity.SectionWithTrainEntity", ""), new GromaMemberMeta("ab11ba2a4393499fafb9b3cf8f56fbfc", "月季公园站与沙月区间", "yueJiGongYuanZhanYuShaYueSection", "REF", "com.groma.models.emergencydeduction.model.entity.SectionWithTrainEntity", ""), new GromaMemberMeta("4348aaf8a44a4501b5b864740016995d", "事件播报", "shiJianBoBao", "REF", "com.groma.models.emergencydeduction.model.entity.ShiJianQiangEntity", ""), new GromaMemberMeta("9ed94b8d09014e8b8fe7c414fcadbc17", "线路与列车", "lineWithTrain", "REF", "com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity", ""));

    /**
     * 金水区降雨（方圆对象成员原名：金水区降雨）
     */
    @Schema(
            title = "金水区降雨",
            description = "金水区降雨",
            example = "jinshuiRainfall_01"
    )
    @GromaMeta(
            id = "79849bba6ae6439ea046142703c4647d",
            zhName = "金水区降雨",
            kind = "FIELD"
    )
    private RainfallAffectedAreaEntity jinshuiRainfall = null;

    /**
     * 金水区海滩寺站（方圆对象成员原名：金水区海滩寺站）
     */
    @Schema(
            title = "金水区海滩寺站",
            description = "金水区海滩寺站",
            example = "jinshui_01"
    )
    @GromaMeta(
            id = "33a6f7331ff340e89eb1f1998521b9cf",
            zhName = "金水区海滩寺站",
            kind = "FIELD"
    )
    private AreaWithStationEntity jinshui = null;

    /**
     * 金水区沙口路站（方圆对象成员原名：金水区沙口路站）
     */
    @Schema(
            title = "金水区沙口路站",
            description = "金水区沙口路站",
            example = "jinshui2_01"
    )
    @GromaMeta(
            id = "27187487ac0141ed8af35eb87a96cb10",
            zhName = "金水区沙口路站",
            kind = "FIELD"
    )
    private AreaWithStationEntity jinshui2 = null;

    /**
     * 金水区月季公园站（方圆对象成员原名：金水区月季公园站）
     */
    @Schema(
            title = "金水区月季公园站",
            description = "金水区月季公园站",
            example = "jinshuiYueJiGongYuanZhan_01"
    )
    @GromaMeta(
            id = "10ce94df082f48439c845952ba496d7f",
            zhName = "金水区月季公园站",
            kind = "FIELD"
    )
    private AreaWithStationEntity jinshuiYueJiGongYuanZhan = null;

    /**
     * 海滩寺站与海沙区间（方圆对象成员原名：海滩寺站与海沙区间）
     */
    @Schema(
            title = "海滩寺站与海沙区间",
            description = "海滩寺站与海沙区间",
            example = "haitansi_01"
    )
    @GromaMeta(
            id = "46a53e9928f24a3f9e98d0aff5b1b7ab",
            zhName = "海滩寺站与海沙区间",
            kind = "FIELD"
    )
    private SectionWithTrainEntity haitansi = null;

    /**
     * 沙口路站与海沙区间（方圆对象成员原名：沙口路站与海沙区间）
     */
    @Schema(
            title = "沙口路站与海沙区间",
            description = "沙口路站与海沙区间",
            example = "inletFlowSection_01"
    )
    @GromaMeta(
            id = "9c60281e8c164dbe931107b4555dc90e",
            zhName = "沙口路站与海沙区间",
            kind = "FIELD"
    )
    private SectionWithTrainEntity inletFlowSection = null;

    /**
     * 沙口路站与沙月区间（方圆对象成员原名：沙口路站与沙月区间）
     */
    @Schema(
            title = "沙口路站与沙月区间",
            description = "沙口路站与沙月区间",
            example = "shakouluZhanYuShaYueSection_01"
    )
    @GromaMeta(
            id = "b9bef10c5fcf413483737694349e88c7",
            zhName = "沙口路站与沙月区间",
            kind = "FIELD"
    )
    private SectionWithTrainEntity shakouluZhanYuShaYueSection = null;

    /**
     * 月季公园站与沙月区间（方圆对象成员原名：月季公园站与沙月区间）
     */
    @Schema(
            title = "月季公园站与沙月区间",
            description = "月季公园站与沙月区间",
            example = "yueJiGongYuanZhanYuShaYueSection_01"
    )
    @GromaMeta(
            id = "ab11ba2a4393499fafb9b3cf8f56fbfc",
            zhName = "月季公园站与沙月区间",
            kind = "FIELD"
    )
    private SectionWithTrainEntity yueJiGongYuanZhanYuShaYueSection = null;

    /**
     * 事件播报（方圆对象成员原名：事件播报）
     */
    @Schema(
            title = "事件播报",
            description = "事件播报",
            example = "shiJianBoBao_01"
    )
    @GromaMeta(
            id = "4348aaf8a44a4501b5b864740016995d",
            zhName = "事件播报",
            kind = "FIELD"
    )
    private ShiJianQiangEntity shiJianBoBao = null;

    /**
     * 线路与列车（方圆对象成员原名：线路与列车）
     */
    @Schema(
            title = "线路与列车",
            description = "线路与列车",
            example = "lineWithTrain_01"
    )
    @GromaMeta(
            id = "9ed94b8d09014e8b8fe7c414fcadbc17",
            zhName = "线路与列车",
            kind = "FIELD"
    )
    private LineWithTrainEntity lineWithTrain = null;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public DiTieNeiLaoYingJiTuiYanXiTongEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "DiTieNeiLaoYingJiTuiYanXiTong";
    }

    @Override
    public String getTypeZhName() {
        return "地铁内涝应急推演系统";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public RainfallAffectedAreaEntity getJinshuiRainfall() {
        return this.jinshuiRainfall;
    }

    /**
     * 写入金水区降雨并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setJinshuiRainfall(RainfallAffectedAreaEntity value, GromaWorldContext ctx) {
        if (this.jinshuiRainfall == value) {
            return;
        }
        RainfallAffectedAreaEntity before = this.jinshuiRainfall;
        this.jinshuiRainfall = value;
        markDirty(0);
        ctx.onMemberChanged(this, "79849bba6ae6439ea046142703c4647d", before, value);
    }

    @Override
    public AreaWithStationEntity getJinshui() {
        return this.jinshui;
    }

    /**
     * 写入金水区海滩寺站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setJinshui(AreaWithStationEntity value, GromaWorldContext ctx) {
        if (this.jinshui == value) {
            return;
        }
        AreaWithStationEntity before = this.jinshui;
        this.jinshui = value;
        markDirty(1);
        ctx.onMemberChanged(this, "33a6f7331ff340e89eb1f1998521b9cf", before, value);
    }

    @Override
    public AreaWithStationEntity getJinshui2() {
        return this.jinshui2;
    }

    /**
     * 写入金水区沙口路站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setJinshui2(AreaWithStationEntity value, GromaWorldContext ctx) {
        if (this.jinshui2 == value) {
            return;
        }
        AreaWithStationEntity before = this.jinshui2;
        this.jinshui2 = value;
        markDirty(2);
        ctx.onMemberChanged(this, "27187487ac0141ed8af35eb87a96cb10", before, value);
    }

    @Override
    public AreaWithStationEntity getJinshuiYueJiGongYuanZhan() {
        return this.jinshuiYueJiGongYuanZhan;
    }

    /**
     * 写入金水区月季公园站并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setJinshuiYueJiGongYuanZhan(AreaWithStationEntity value, GromaWorldContext ctx) {
        if (this.jinshuiYueJiGongYuanZhan == value) {
            return;
        }
        AreaWithStationEntity before = this.jinshuiYueJiGongYuanZhan;
        this.jinshuiYueJiGongYuanZhan = value;
        markDirty(3);
        ctx.onMemberChanged(this, "10ce94df082f48439c845952ba496d7f", before, value);
    }

    @Override
    public SectionWithTrainEntity getHaitansi() {
        return this.haitansi;
    }

    /**
     * 写入海滩寺站与海沙区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setHaitansi(SectionWithTrainEntity value, GromaWorldContext ctx) {
        if (this.haitansi == value) {
            return;
        }
        SectionWithTrainEntity before = this.haitansi;
        this.haitansi = value;
        markDirty(4);
        ctx.onMemberChanged(this, "46a53e9928f24a3f9e98d0aff5b1b7ab", before, value);
    }

    @Override
    public SectionWithTrainEntity getInletFlowSection() {
        return this.inletFlowSection;
    }

    /**
     * 写入沙口路站与海沙区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setInletFlowSection(SectionWithTrainEntity value, GromaWorldContext ctx) {
        if (this.inletFlowSection == value) {
            return;
        }
        SectionWithTrainEntity before = this.inletFlowSection;
        this.inletFlowSection = value;
        markDirty(5);
        ctx.onMemberChanged(this, "9c60281e8c164dbe931107b4555dc90e", before, value);
    }

    @Override
    public SectionWithTrainEntity getShakouluZhanYuShaYueSection() {
        return this.shakouluZhanYuShaYueSection;
    }

    /**
     * 写入沙口路站与沙月区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShakouluZhanYuShaYueSection(SectionWithTrainEntity value,
            GromaWorldContext ctx) {
        if (this.shakouluZhanYuShaYueSection == value) {
            return;
        }
        SectionWithTrainEntity before = this.shakouluZhanYuShaYueSection;
        this.shakouluZhanYuShaYueSection = value;
        markDirty(6);
        ctx.onMemberChanged(this, "b9bef10c5fcf413483737694349e88c7", before, value);
    }

    @Override
    public SectionWithTrainEntity getYueJiGongYuanZhanYuShaYueSection() {
        return this.yueJiGongYuanZhanYuShaYueSection;
    }

    /**
     * 写入月季公园站与沙月区间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setYueJiGongYuanZhanYuShaYueSection(SectionWithTrainEntity value,
            GromaWorldContext ctx) {
        if (this.yueJiGongYuanZhanYuShaYueSection == value) {
            return;
        }
        SectionWithTrainEntity before = this.yueJiGongYuanZhanYuShaYueSection;
        this.yueJiGongYuanZhanYuShaYueSection = value;
        markDirty(7);
        ctx.onMemberChanged(this, "ab11ba2a4393499fafb9b3cf8f56fbfc", before, value);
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
        markDirty(8);
        ctx.onMemberChanged(this, "4348aaf8a44a4501b5b864740016995d", before, value);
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
        markDirty(9);
        ctx.onMemberChanged(this, "9ed94b8d09014e8b8fe7c414fcadbc17", before, value);
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "79849bba6ae6439ea046142703c4647d" -> {
                return this.jinshuiRainfall;
            }
            case "33a6f7331ff340e89eb1f1998521b9cf" -> {
                return this.jinshui;
            }
            case "27187487ac0141ed8af35eb87a96cb10" -> {
                return this.jinshui2;
            }
            case "10ce94df082f48439c845952ba496d7f" -> {
                return this.jinshuiYueJiGongYuanZhan;
            }
            case "46a53e9928f24a3f9e98d0aff5b1b7ab" -> {
                return this.haitansi;
            }
            case "9c60281e8c164dbe931107b4555dc90e" -> {
                return this.inletFlowSection;
            }
            case "b9bef10c5fcf413483737694349e88c7" -> {
                return this.shakouluZhanYuShaYueSection;
            }
            case "ab11ba2a4393499fafb9b3cf8f56fbfc" -> {
                return this.yueJiGongYuanZhanYuShaYueSection;
            }
            case "4348aaf8a44a4501b5b864740016995d" -> {
                return this.shiJianBoBao;
            }
            case "9ed94b8d09014e8b8fe7c414fcadbc17" -> {
                return this.lineWithTrain;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "79849bba6ae6439ea046142703c4647d" -> {
                this.setJinshuiRainfall((RainfallAffectedAreaEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "33a6f7331ff340e89eb1f1998521b9cf" -> {
                this.setJinshui((AreaWithStationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "27187487ac0141ed8af35eb87a96cb10" -> {
                this.setJinshui2((AreaWithStationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "10ce94df082f48439c845952ba496d7f" -> {
                this.setJinshuiYueJiGongYuanZhan((AreaWithStationEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "46a53e9928f24a3f9e98d0aff5b1b7ab" -> {
                this.setHaitansi((SectionWithTrainEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "9c60281e8c164dbe931107b4555dc90e" -> {
                this.setInletFlowSection((SectionWithTrainEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "b9bef10c5fcf413483737694349e88c7" -> {
                this.setShakouluZhanYuShaYueSection((SectionWithTrainEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "ab11ba2a4393499fafb9b3cf8f56fbfc" -> {
                this.setYueJiGongYuanZhanYuShaYueSection((SectionWithTrainEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "4348aaf8a44a4501b5b864740016995d" -> {
                this.setShiJianBoBao((ShiJianQiangEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "9ed94b8d09014e8b8fe7c414fcadbc17" -> {
                this.setLineWithTrain((LineWithTrainEntity) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public DiTieNeiLaoYingJiTuiYanXiTongEntity copy(GromaWorldContext ctx) {
        DiTieNeiLaoYingJiTuiYanXiTongEntity copy = new DiTieNeiLaoYingJiTuiYanXiTongEntity(ctx.nextInstanceId("DiTieNeiLaoYingJiTuiYanXiTong"));
        copy.openCreation();
        copy.setJinshuiRainfall(this.getJinshuiRainfall(), ctx);
        copy.setJinshui(this.getJinshui(), ctx);
        copy.setJinshui2(this.getJinshui2(), ctx);
        copy.setJinshuiYueJiGongYuanZhan(this.getJinshuiYueJiGongYuanZhan(), ctx);
        copy.setHaitansi(this.getHaitansi(), ctx);
        copy.setInletFlowSection(this.getInletFlowSection(), ctx);
        copy.setShakouluZhanYuShaYueSection(this.getShakouluZhanYuShaYueSection(), ctx);
        copy.setYueJiGongYuanZhanYuShaYueSection(this.getYueJiGongYuanZhanYuShaYueSection(), ctx);
        copy.setShiJianBoBao(this.getShiJianBoBao(), ctx);
        copy.setLineWithTrain(this.getLineWithTrain(), ctx);
        ctx.register(copy);
        return copy;
    }
}
