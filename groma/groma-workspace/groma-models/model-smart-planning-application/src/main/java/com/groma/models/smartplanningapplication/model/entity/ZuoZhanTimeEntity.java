package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.ZuoZhanTimeReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 作战时刻实体（方圆对象类型原名：作战时刻）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>阶段（stage，BASE）</li>
 * <li>开始时间（startTime，BASE）</li>
 * <li>计划标识（plannedIdentifier，BASE）</li>
 * <li>结束时间（endTime，BASE）</li>
 * <li>时间单位（timeDanWei，BASE）</li>
 * <li>地域（diYu，BASE）</li>
 * <li>任务名称（taskName，BASE）</li>
 * <li>完成标志（wanChengBiaoZhi，BASE）</li>
 * <li>阵营标识（zhenYingIdentifier，BASE）</li>
 * <li>任务执行主体（taskExecuteZhuTi，BASE）</li>
 * </ul>
 */
@Schema(
        title = "作战时刻",
        description = "方圆对象类型：作战时刻"
)
@GromaMeta(
        id = "HUrlZaOGZ1AtGYAZwxJ",
        zhName = "作战时刻",
        kind = "TYPE"
)
public class ZuoZhanTimeEntity extends BaseSimEntity implements ZuoZhanTimeReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("NAyLSEs2efooM3POmbs", "阶段", "stage", "BASE", "java.lang.String", ""), new GromaMemberMeta("bmS11jAONfOWEqhA1VU", "开始时间", "startTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("0Mo58oED3p6w3z1aemc", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("2YYNRFjsSn1lZ9LMl3H", "结束时间", "endTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("iPrSU1uY4t7FqYFUhRv", "时间单位", "timeDanWei", "BASE", "java.lang.String", ""), new GromaMemberMeta("3uSOiQbf3pCLxpXypN6", "地域", "diYu", "BASE", "java.lang.String", ""), new GromaMemberMeta("K0wIuTyLIErrIMoVHeZ", "任务名称", "taskName", "BASE", "java.lang.String", ""), new GromaMemberMeta("4w6x536iGu6r3uDPlNd", "完成标志", "wanChengBiaoZhi", "BASE", "java.lang.String", ""), new GromaMemberMeta("kfeiELeEjgbRoFFe1C1", "阵营标识", "zhenYingIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("h42lEWhTk6AXVAB2dbi", "任务执行主体", "taskExecuteZhuTi", "BASE", "java.lang.String", ""));

    /**
     * 阶段（方圆属性成员原名：阶段）
     */
    @Schema(
            title = "阶段",
            description = "阶段",
            example = "stage"
    )
    @GromaMeta(
            id = "NAyLSEs2efooM3POmbs",
            zhName = "阶段",
            kind = "FIELD"
    )
    private String stage = "";

    /**
     * 开始时间（方圆属性成员原名：开始时间）
     */
    @Schema(
            title = "开始时间",
            description = "开始时间",
            example = "startTime"
    )
    @GromaMeta(
            id = "bmS11jAONfOWEqhA1VU",
            zhName = "开始时间",
            kind = "FIELD"
    )
    private String startTime = "";

    /**
     * 计划标识（方圆属性成员原名：计划标识）
     */
    @Schema(
            title = "计划标识",
            description = "计划标识",
            example = "plannedIdentifier"
    )
    @GromaMeta(
            id = "0Mo58oED3p6w3z1aemc",
            zhName = "计划标识",
            kind = "FIELD"
    )
    private String plannedIdentifier = "";

    /**
     * 结束时间（方圆属性成员原名：结束时间）
     */
    @Schema(
            title = "结束时间",
            description = "结束时间",
            example = "endTime"
    )
    @GromaMeta(
            id = "2YYNRFjsSn1lZ9LMl3H",
            zhName = "结束时间",
            kind = "FIELD"
    )
    private String endTime = "";

    /**
     * 时间单位（方圆属性成员原名：时间单位）
     */
    @Schema(
            title = "时间单位",
            description = "时间单位",
            example = "timeDanWei"
    )
    @GromaMeta(
            id = "iPrSU1uY4t7FqYFUhRv",
            zhName = "时间单位",
            kind = "FIELD"
    )
    private String timeDanWei = "";

    /**
     * 地域（方圆属性成员原名：地域）
     */
    @Schema(
            title = "地域",
            description = "地域",
            example = "diYu"
    )
    @GromaMeta(
            id = "3uSOiQbf3pCLxpXypN6",
            zhName = "地域",
            kind = "FIELD"
    )
    private String diYu = "";

    /**
     * 任务名称（方圆属性成员原名：任务名称）
     */
    @Schema(
            title = "任务名称",
            description = "任务名称",
            example = "taskName"
    )
    @GromaMeta(
            id = "K0wIuTyLIErrIMoVHeZ",
            zhName = "任务名称",
            kind = "FIELD"
    )
    private String taskName = "";

    /**
     * 完成标志（方圆属性成员原名：完成标志）
     */
    @Schema(
            title = "完成标志",
            description = "完成标志",
            example = "wanChengBiaoZhi"
    )
    @GromaMeta(
            id = "4w6x536iGu6r3uDPlNd",
            zhName = "完成标志",
            kind = "FIELD"
    )
    private String wanChengBiaoZhi = "";

    /**
     * 阵营标识（方圆属性成员原名：阵营标识）
     */
    @Schema(
            title = "阵营标识",
            description = "阵营标识",
            example = "zhenYingIdentifier"
    )
    @GromaMeta(
            id = "kfeiELeEjgbRoFFe1C1",
            zhName = "阵营标识",
            kind = "FIELD"
    )
    private String zhenYingIdentifier = "";

    /**
     * 任务执行主体（方圆属性成员原名：任务执行主体）
     */
    @Schema(
            title = "任务执行主体",
            description = "任务执行主体",
            example = "taskExecuteZhuTi"
    )
    @GromaMeta(
            id = "h42lEWhTk6AXVAB2dbi",
            zhName = "任务执行主体",
            kind = "FIELD"
    )
    private String taskExecuteZhuTi = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ZuoZhanTimeEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ZuoZhanTime";
    }

    @Override
    public String getTypeZhName() {
        return "作战时刻";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getStage() {
        return this.stage;
    }

    /**
     * 写入阶段并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setStage(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.stage, value)) {
            return;
        }
        String before = this.stage;
        this.stage = value;
        markDirty(0);
        ctx.onMemberChanged(this, "NAyLSEs2efooM3POmbs", before, value);
    }

    /**
     * 直接写入阶段（不发事件；仅用于初始化与对象创建期）
     */
    public void setStage(String value) {
        this.stage = value;
    }

    @Override
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * 写入开始时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setStartTime(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.startTime, value)) {
            return;
        }
        String before = this.startTime;
        this.startTime = value;
        markDirty(1);
        ctx.onMemberChanged(this, "bmS11jAONfOWEqhA1VU", before, value);
    }

    /**
     * 直接写入开始时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setStartTime(String value) {
        this.startTime = value;
    }

    @Override
    public String getPlannedIdentifier() {
        return this.plannedIdentifier;
    }

    /**
     * 写入计划标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setPlannedIdentifier(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.plannedIdentifier, value)) {
            return;
        }
        String before = this.plannedIdentifier;
        this.plannedIdentifier = value;
        markDirty(2);
        ctx.onMemberChanged(this, "0Mo58oED3p6w3z1aemc", before, value);
    }

    /**
     * 直接写入计划标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setPlannedIdentifier(String value) {
        this.plannedIdentifier = value;
    }

    @Override
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * 写入结束时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setEndTime(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.endTime, value)) {
            return;
        }
        String before = this.endTime;
        this.endTime = value;
        markDirty(3);
        ctx.onMemberChanged(this, "2YYNRFjsSn1lZ9LMl3H", before, value);
    }

    /**
     * 直接写入结束时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setEndTime(String value) {
        this.endTime = value;
    }

    @Override
    public String getTimeDanWei() {
        return this.timeDanWei;
    }

    /**
     * 写入时间单位并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTimeDanWei(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.timeDanWei, value)) {
            return;
        }
        String before = this.timeDanWei;
        this.timeDanWei = value;
        markDirty(4);
        ctx.onMemberChanged(this, "iPrSU1uY4t7FqYFUhRv", before, value);
    }

    /**
     * 直接写入时间单位（不发事件；仅用于初始化与对象创建期）
     */
    public void setTimeDanWei(String value) {
        this.timeDanWei = value;
    }

    @Override
    public String getDiYu() {
        return this.diYu;
    }

    /**
     * 写入地域并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setDiYu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.diYu, value)) {
            return;
        }
        String before = this.diYu;
        this.diYu = value;
        markDirty(5);
        ctx.onMemberChanged(this, "3uSOiQbf3pCLxpXypN6", before, value);
    }

    /**
     * 直接写入地域（不发事件；仅用于初始化与对象创建期）
     */
    public void setDiYu(String value) {
        this.diYu = value;
    }

    @Override
    public String getTaskName() {
        return this.taskName;
    }

    /**
     * 写入任务名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTaskName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.taskName, value)) {
            return;
        }
        String before = this.taskName;
        this.taskName = value;
        markDirty(6);
        ctx.onMemberChanged(this, "K0wIuTyLIErrIMoVHeZ", before, value);
    }

    /**
     * 直接写入任务名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setTaskName(String value) {
        this.taskName = value;
    }

    @Override
    public String getWanChengBiaoZhi() {
        return this.wanChengBiaoZhi;
    }

    /**
     * 写入完成标志并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setWanChengBiaoZhi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.wanChengBiaoZhi, value)) {
            return;
        }
        String before = this.wanChengBiaoZhi;
        this.wanChengBiaoZhi = value;
        markDirty(7);
        ctx.onMemberChanged(this, "4w6x536iGu6r3uDPlNd", before, value);
    }

    /**
     * 直接写入完成标志（不发事件；仅用于初始化与对象创建期）
     */
    public void setWanChengBiaoZhi(String value) {
        this.wanChengBiaoZhi = value;
    }

    @Override
    public String getZhenYingIdentifier() {
        return this.zhenYingIdentifier;
    }

    /**
     * 写入阵营标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhenYingIdentifier(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhenYingIdentifier, value)) {
            return;
        }
        String before = this.zhenYingIdentifier;
        this.zhenYingIdentifier = value;
        markDirty(8);
        ctx.onMemberChanged(this, "kfeiELeEjgbRoFFe1C1", before, value);
    }

    /**
     * 直接写入阵营标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhenYingIdentifier(String value) {
        this.zhenYingIdentifier = value;
    }

    @Override
    public String getTaskExecuteZhuTi() {
        return this.taskExecuteZhuTi;
    }

    /**
     * 写入任务执行主体并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTaskExecuteZhuTi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.taskExecuteZhuTi, value)) {
            return;
        }
        String before = this.taskExecuteZhuTi;
        this.taskExecuteZhuTi = value;
        markDirty(9);
        ctx.onMemberChanged(this, "h42lEWhTk6AXVAB2dbi", before, value);
    }

    /**
     * 直接写入任务执行主体（不发事件；仅用于初始化与对象创建期）
     */
    public void setTaskExecuteZhuTi(String value) {
        this.taskExecuteZhuTi = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "NAyLSEs2efooM3POmbs" -> {
                return this.stage;
            }
            case "bmS11jAONfOWEqhA1VU" -> {
                return this.startTime;
            }
            case "0Mo58oED3p6w3z1aemc" -> {
                return this.plannedIdentifier;
            }
            case "2YYNRFjsSn1lZ9LMl3H" -> {
                return this.endTime;
            }
            case "iPrSU1uY4t7FqYFUhRv" -> {
                return this.timeDanWei;
            }
            case "3uSOiQbf3pCLxpXypN6" -> {
                return this.diYu;
            }
            case "K0wIuTyLIErrIMoVHeZ" -> {
                return this.taskName;
            }
            case "4w6x536iGu6r3uDPlNd" -> {
                return this.wanChengBiaoZhi;
            }
            case "kfeiELeEjgbRoFFe1C1" -> {
                return this.zhenYingIdentifier;
            }
            case "h42lEWhTk6AXVAB2dbi" -> {
                return this.taskExecuteZhuTi;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "NAyLSEs2efooM3POmbs" -> {
                this.setStage(GromaValues.toText(value), ctx);
            }
            case "bmS11jAONfOWEqhA1VU" -> {
                this.setStartTime(GromaValues.toText(value), ctx);
            }
            case "0Mo58oED3p6w3z1aemc" -> {
                this.setPlannedIdentifier(GromaValues.toText(value), ctx);
            }
            case "2YYNRFjsSn1lZ9LMl3H" -> {
                this.setEndTime(GromaValues.toText(value), ctx);
            }
            case "iPrSU1uY4t7FqYFUhRv" -> {
                this.setTimeDanWei(GromaValues.toText(value), ctx);
            }
            case "3uSOiQbf3pCLxpXypN6" -> {
                this.setDiYu(GromaValues.toText(value), ctx);
            }
            case "K0wIuTyLIErrIMoVHeZ" -> {
                this.setTaskName(GromaValues.toText(value), ctx);
            }
            case "4w6x536iGu6r3uDPlNd" -> {
                this.setWanChengBiaoZhi(GromaValues.toText(value), ctx);
            }
            case "kfeiELeEjgbRoFFe1C1" -> {
                this.setZhenYingIdentifier(GromaValues.toText(value), ctx);
            }
            case "h42lEWhTk6AXVAB2dbi" -> {
                this.setTaskExecuteZhuTi(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ZuoZhanTimeEntity copy(GromaWorldContext ctx) {
        ZuoZhanTimeEntity copy = new ZuoZhanTimeEntity(ctx.nextInstanceId("ZuoZhanTime"));
        copy.openCreation();
        copy.setStage(this.getStage());
        copy.setStartTime(this.getStartTime());
        copy.setPlannedIdentifier(this.getPlannedIdentifier());
        copy.setEndTime(this.getEndTime());
        copy.setTimeDanWei(this.getTimeDanWei());
        copy.setDiYu(this.getDiYu());
        copy.setTaskName(this.getTaskName());
        copy.setWanChengBiaoZhi(this.getWanChengBiaoZhi());
        copy.setZhenYingIdentifier(this.getZhenYingIdentifier());
        copy.setTaskExecuteZhuTi(this.getTaskExecuteZhuTi());
        ctx.register(copy);
        return copy;
    }
}
