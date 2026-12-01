package com.groma.models.infohubv1ffda3779.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.api.DingShiBaoGaoTaskReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 定时报告任务实体（方圆对象类型原名：定时报告任务）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>定时报告任务ID（dingShiBaoGaoTaskId，BASE）</li>
 * <li>任务名称（taskName，BASE）</li>
 * <li>所属专题（suoShuZhuanTi，BASE）</li>
 * <li>执行日期（executeRiQi，BASE）</li>
 * <li>执行时间（executeTime，BASE）</li>
 * <li>补充要求（buChongYaoQiu，BASE）</li>
 * <li>接收范围（jieShouFanWei，BASE）</li>
 * <li>创建人（createRen，BASE）</li>
 * <li>上次执行日期（shangCiExecuteRiQi，BASE）</li>
 * <li>启用状态（qiYongState，BASE）</li>
 * <li>所属专题ID（suoShuZhuanTiId，BASE）</li>
 * </ul>
 */
@Schema(
        title = "定时报告任务",
        description = "方圆对象类型：定时报告任务"
)
@GromaMeta(
        id = "NQSxDKO8ykbjecnwxbV",
        zhName = "定时报告任务",
        kind = "TYPE"
)
public class DingShiBaoGaoTaskEntity extends BaseSimEntity implements DingShiBaoGaoTaskReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("gDOGvf0QuJKqN6DUoeh", "定时报告任务ID", "dingShiBaoGaoTaskId", "BASE", "java.lang.String", ""), new GromaMemberMeta("qxlMEgSQXCC7U5hQKCs", "任务名称", "taskName", "BASE", "java.lang.String", ""), new GromaMemberMeta("MOCJxs4w0ZbqOGcE5Ee", "所属专题", "suoShuZhuanTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("hjCMYJTtruLXviGrcCI", "执行日期", "executeRiQi", "BASE", "java.lang.String", ""), new GromaMemberMeta("DFOC4tIqam356ANCzEW", "执行时间", "executeTime", "BASE", "java.lang.String", ""), new GromaMemberMeta("iFaJSnBWmqMQVxCNg4e", "补充要求", "buChongYaoQiu", "BASE", "java.lang.String", ""), new GromaMemberMeta("WtEvfBhI4vowkLjDciI", "接收范围", "jieShouFanWei", "BASE", "java.lang.String", ""), new GromaMemberMeta("k6ghsZzHasfaJl2FXWt", "创建人", "createRen", "BASE", "java.lang.String", ""), new GromaMemberMeta("9tsnf4hni4GI9v8rKTZ", "上次执行日期", "shangCiExecuteRiQi", "BASE", "long", ""), new GromaMemberMeta("rqR0ktwnczFl3f9EQBW", "启用状态", "qiYongState", "BASE", "java.lang.String", ""), new GromaMemberMeta("bWGM7KnSAfgjrsqHR7S", "所属专题ID", "suoShuZhuanTiId", "BASE", "java.lang.String", ""));

    /**
     * 定时报告任务ID（方圆属性成员原名：定时报告任务ID）
     */
    @Schema(
            title = "定时报告任务ID",
            description = "定时报告任务ID",
            example = "dingShiBaoGaoTaskId"
    )
    @GromaMeta(
            id = "gDOGvf0QuJKqN6DUoeh",
            zhName = "定时报告任务ID",
            kind = "FIELD"
    )
    private String dingShiBaoGaoTaskId = "";

    /**
     * 任务名称（方圆属性成员原名：任务名称）
     */
    @Schema(
            title = "任务名称",
            description = "任务名称",
            example = "taskName"
    )
    @GromaMeta(
            id = "qxlMEgSQXCC7U5hQKCs",
            zhName = "任务名称",
            kind = "FIELD"
    )
    private String taskName = "";

    /**
     * 所属专题（方圆属性成员原名：所属专题）
     */
    @Schema(
            title = "所属专题",
            description = "所属专题",
            example = "suoShuZhuanTi"
    )
    @GromaMeta(
            id = "MOCJxs4w0ZbqOGcE5Ee",
            zhName = "所属专题",
            kind = "FIELD"
    )
    private String suoShuZhuanTi = "";

    /**
     * 执行日期（方圆属性成员原名：执行日期）
     */
    @Schema(
            title = "执行日期",
            description = "执行日期",
            example = "executeRiQi"
    )
    @GromaMeta(
            id = "hjCMYJTtruLXviGrcCI",
            zhName = "执行日期",
            kind = "FIELD"
    )
    private String executeRiQi = "";

    /**
     * 执行时间（方圆属性成员原名：执行时间）
     */
    @Schema(
            title = "执行时间",
            description = "执行时间",
            example = "executeTime"
    )
    @GromaMeta(
            id = "DFOC4tIqam356ANCzEW",
            zhName = "执行时间",
            kind = "FIELD"
    )
    private String executeTime = "";

    /**
     * 补充要求（方圆属性成员原名：补充要求）
     */
    @Schema(
            title = "补充要求",
            description = "补充要求",
            example = "buChongYaoQiu"
    )
    @GromaMeta(
            id = "iFaJSnBWmqMQVxCNg4e",
            zhName = "补充要求",
            kind = "FIELD"
    )
    private String buChongYaoQiu = "";

    /**
     * 接收范围（方圆属性成员原名：接收范围）
     */
    @Schema(
            title = "接收范围",
            description = "接收范围",
            example = "jieShouFanWei"
    )
    @GromaMeta(
            id = "WtEvfBhI4vowkLjDciI",
            zhName = "接收范围",
            kind = "FIELD"
    )
    private String jieShouFanWei = "";

    /**
     * 创建人（方圆属性成员原名：创建人）
     */
    @Schema(
            title = "创建人",
            description = "创建人",
            example = "createRen"
    )
    @GromaMeta(
            id = "k6ghsZzHasfaJl2FXWt",
            zhName = "创建人",
            kind = "FIELD"
    )
    private String createRen = "";

    /**
     * 上次执行日期（方圆属性成员原名：上次执行日期）
     */
    @Schema(
            title = "上次执行日期",
            description = "上次执行日期",
            example = "0"
    )
    @GromaMeta(
            id = "9tsnf4hni4GI9v8rKTZ",
            zhName = "上次执行日期",
            kind = "FIELD"
    )
    private long shangCiExecuteRiQi = 0L;

    /**
     * 启用状态（方圆属性成员原名：启用状态）
     */
    @Schema(
            title = "启用状态",
            description = "启用状态",
            example = "qiYongState"
    )
    @GromaMeta(
            id = "rqR0ktwnczFl3f9EQBW",
            zhName = "启用状态",
            kind = "FIELD"
    )
    private String qiYongState = "";

    /**
     * 所属专题ID（方圆属性成员原名：所属专题ID）
     */
    @Schema(
            title = "所属专题ID",
            description = "所属专题ID",
            example = "suoShuZhuanTiId"
    )
    @GromaMeta(
            id = "bWGM7KnSAfgjrsqHR7S",
            zhName = "所属专题ID",
            kind = "FIELD"
    )
    private String suoShuZhuanTiId = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public DingShiBaoGaoTaskEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "DingShiBaoGaoTask";
    }

    @Override
    public String getTypeZhName() {
        return "定时报告任务";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getDingShiBaoGaoTaskId() {
        return this.dingShiBaoGaoTaskId;
    }

    /**
     * 写入定时报告任务ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setDingShiBaoGaoTaskId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.dingShiBaoGaoTaskId, value)) {
            return;
        }
        String before = this.dingShiBaoGaoTaskId;
        this.dingShiBaoGaoTaskId = value;
        markDirty(0);
        ctx.onMemberChanged(this, "gDOGvf0QuJKqN6DUoeh", before, value);
    }

    /**
     * 直接写入定时报告任务ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setDingShiBaoGaoTaskId(String value) {
        this.dingShiBaoGaoTaskId = value;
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
        markDirty(1);
        ctx.onMemberChanged(this, "qxlMEgSQXCC7U5hQKCs", before, value);
    }

    /**
     * 直接写入任务名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setTaskName(String value) {
        this.taskName = value;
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
        ctx.onMemberChanged(this, "MOCJxs4w0ZbqOGcE5Ee", before, value);
    }

    /**
     * 直接写入所属专题（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuZhuanTi(String value) {
        this.suoShuZhuanTi = value;
    }

    @Override
    public String getExecuteRiQi() {
        return this.executeRiQi;
    }

    /**
     * 写入执行日期并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setExecuteRiQi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.executeRiQi, value)) {
            return;
        }
        String before = this.executeRiQi;
        this.executeRiQi = value;
        markDirty(3);
        ctx.onMemberChanged(this, "hjCMYJTtruLXviGrcCI", before, value);
    }

    /**
     * 直接写入执行日期（不发事件；仅用于初始化与对象创建期）
     */
    public void setExecuteRiQi(String value) {
        this.executeRiQi = value;
    }

    @Override
    public String getExecuteTime() {
        return this.executeTime;
    }

    /**
     * 写入执行时间并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setExecuteTime(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.executeTime, value)) {
            return;
        }
        String before = this.executeTime;
        this.executeTime = value;
        markDirty(4);
        ctx.onMemberChanged(this, "DFOC4tIqam356ANCzEW", before, value);
    }

    /**
     * 直接写入执行时间（不发事件；仅用于初始化与对象创建期）
     */
    public void setExecuteTime(String value) {
        this.executeTime = value;
    }

    @Override
    public String getBuChongYaoQiu() {
        return this.buChongYaoQiu;
    }

    /**
     * 写入补充要求并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBuChongYaoQiu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.buChongYaoQiu, value)) {
            return;
        }
        String before = this.buChongYaoQiu;
        this.buChongYaoQiu = value;
        markDirty(5);
        ctx.onMemberChanged(this, "iFaJSnBWmqMQVxCNg4e", before, value);
    }

    /**
     * 直接写入补充要求（不发事件；仅用于初始化与对象创建期）
     */
    public void setBuChongYaoQiu(String value) {
        this.buChongYaoQiu = value;
    }

    @Override
    public String getJieShouFanWei() {
        return this.jieShouFanWei;
    }

    /**
     * 写入接收范围并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setJieShouFanWei(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.jieShouFanWei, value)) {
            return;
        }
        String before = this.jieShouFanWei;
        this.jieShouFanWei = value;
        markDirty(6);
        ctx.onMemberChanged(this, "WtEvfBhI4vowkLjDciI", before, value);
    }

    /**
     * 直接写入接收范围（不发事件；仅用于初始化与对象创建期）
     */
    public void setJieShouFanWei(String value) {
        this.jieShouFanWei = value;
    }

    @Override
    public String getCreateRen() {
        return this.createRen;
    }

    /**
     * 写入创建人并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCreateRen(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.createRen, value)) {
            return;
        }
        String before = this.createRen;
        this.createRen = value;
        markDirty(7);
        ctx.onMemberChanged(this, "k6ghsZzHasfaJl2FXWt", before, value);
    }

    /**
     * 直接写入创建人（不发事件；仅用于初始化与对象创建期）
     */
    public void setCreateRen(String value) {
        this.createRen = value;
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
        markDirty(8);
        ctx.onMemberChanged(this, "9tsnf4hni4GI9v8rKTZ", before, value);
    }

    /**
     * 直接写入上次执行日期（不发事件；仅用于初始化与对象创建期）
     */
    public void setShangCiExecuteRiQi(long value) {
        this.shangCiExecuteRiQi = value;
    }

    @Override
    public String getQiYongState() {
        return this.qiYongState;
    }

    /**
     * 写入启用状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setQiYongState(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.qiYongState, value)) {
            return;
        }
        String before = this.qiYongState;
        this.qiYongState = value;
        markDirty(9);
        ctx.onMemberChanged(this, "rqR0ktwnczFl3f9EQBW", before, value);
    }

    /**
     * 直接写入启用状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setQiYongState(String value) {
        this.qiYongState = value;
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
        markDirty(10);
        ctx.onMemberChanged(this, "bWGM7KnSAfgjrsqHR7S", before, value);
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
            case "gDOGvf0QuJKqN6DUoeh" -> {
                return this.dingShiBaoGaoTaskId;
            }
            case "qxlMEgSQXCC7U5hQKCs" -> {
                return this.taskName;
            }
            case "MOCJxs4w0ZbqOGcE5Ee" -> {
                return this.suoShuZhuanTi;
            }
            case "hjCMYJTtruLXviGrcCI" -> {
                return this.executeRiQi;
            }
            case "DFOC4tIqam356ANCzEW" -> {
                return this.executeTime;
            }
            case "iFaJSnBWmqMQVxCNg4e" -> {
                return this.buChongYaoQiu;
            }
            case "WtEvfBhI4vowkLjDciI" -> {
                return this.jieShouFanWei;
            }
            case "k6ghsZzHasfaJl2FXWt" -> {
                return this.createRen;
            }
            case "9tsnf4hni4GI9v8rKTZ" -> {
                return this.shangCiExecuteRiQi;
            }
            case "rqR0ktwnczFl3f9EQBW" -> {
                return this.qiYongState;
            }
            case "bWGM7KnSAfgjrsqHR7S" -> {
                return this.suoShuZhuanTiId;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "gDOGvf0QuJKqN6DUoeh" -> {
                this.setDingShiBaoGaoTaskId(GromaValues.toText(value), ctx);
            }
            case "qxlMEgSQXCC7U5hQKCs" -> {
                this.setTaskName(GromaValues.toText(value), ctx);
            }
            case "MOCJxs4w0ZbqOGcE5Ee" -> {
                this.setSuoShuZhuanTi(GromaValues.toText(value), ctx);
            }
            case "hjCMYJTtruLXviGrcCI" -> {
                this.setExecuteRiQi(GromaValues.toText(value), ctx);
            }
            case "DFOC4tIqam356ANCzEW" -> {
                this.setExecuteTime(GromaValues.toText(value), ctx);
            }
            case "iFaJSnBWmqMQVxCNg4e" -> {
                this.setBuChongYaoQiu(GromaValues.toText(value), ctx);
            }
            case "WtEvfBhI4vowkLjDciI" -> {
                this.setJieShouFanWei(GromaValues.toText(value), ctx);
            }
            case "k6ghsZzHasfaJl2FXWt" -> {
                this.setCreateRen(GromaValues.toText(value), ctx);
            }
            case "9tsnf4hni4GI9v8rKTZ" -> {
                this.setShangCiExecuteRiQi(GromaValues.toLong(value), ctx);
            }
            case "rqR0ktwnczFl3f9EQBW" -> {
                this.setQiYongState(GromaValues.toText(value), ctx);
            }
            case "bWGM7KnSAfgjrsqHR7S" -> {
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
    public DingShiBaoGaoTaskEntity copy(GromaWorldContext ctx) {
        DingShiBaoGaoTaskEntity copy = new DingShiBaoGaoTaskEntity(ctx.nextInstanceId("DingShiBaoGaoTask"));
        copy.openCreation();
        copy.setDingShiBaoGaoTaskId(this.getDingShiBaoGaoTaskId());
        copy.setTaskName(this.getTaskName());
        copy.setSuoShuZhuanTi(this.getSuoShuZhuanTi());
        copy.setExecuteRiQi(this.getExecuteRiQi());
        copy.setExecuteTime(this.getExecuteTime());
        copy.setBuChongYaoQiu(this.getBuChongYaoQiu());
        copy.setJieShouFanWei(this.getJieShouFanWei());
        copy.setCreateRen(this.getCreateRen());
        copy.setShangCiExecuteRiQi(this.getShangCiExecuteRiQi());
        copy.setQiYongState(this.getQiYongState());
        copy.setSuoShuZhuanTiId(this.getSuoShuZhuanTiId());
        ctx.register(copy);
        return copy;
    }
}
