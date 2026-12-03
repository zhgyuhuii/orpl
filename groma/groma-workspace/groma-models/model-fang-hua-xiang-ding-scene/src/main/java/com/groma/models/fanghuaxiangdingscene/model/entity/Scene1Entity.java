package com.groma.models.fanghuaxiangdingscene.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.container.ObservableEntityList;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.entity.api.IScene1Entity;
import com.groma.models.fanghuaxiangdingscene.model.entity.api.Scene1ReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * 场景1实体（方圆对象类型原名：场景1）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>作业（zuoYe，REF）</li>
 * <li>学生补充（xueShengBuChong，BASE）</li>
 * <li>分析过程（analyzeProcedure，BASE）</li>
 * <li>已提交作业集合（alreadyTiJiaoZuoYeSet，LIST）</li>
 * <li>本次批改作业（thisTimePiGaiZuoYe，REF）</li>
 * <li>学生补充2（xueShengBuChong2，BASE）</li>
 * <li>分析过程2（analyzeProcedure2，BASE）</li>
 * <li>学生补充3（xueShengBuChong3，BASE）</li>
 * <li>分析过程3（analyzeProcedure3，BASE）</li>
 * </ul>
 * 画布建模备注（R27）：
 * <ul>
 * <li>备注1</li>
 * <li>备注2</li>
 * </ul>
 */
@Schema(
        title = "场景1",
        description = "方圆对象类型：场景1"
)
@GromaMeta(
        id = "f7b78c9d420c4e6e8bd6d9341cce68d6",
        zhName = "场景1",
        kind = "TYPE"
)
public class Scene1Entity extends BaseSimEntity implements Scene1ReadOnly, IScene1Entity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("27f6967b37114c1bb9e4d74e23b5c11a", "作业", "zuoYe", "REF", "com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity", ""), new GromaMemberMeta("df2df9ae84ab4457901d93ac3548f094", "学生补充", "xueShengBuChong", "BASE", "java.lang.String", ""), new GromaMemberMeta("fad2a25818a14285b6c4619e635dc00a", "分析过程", "analyzeProcedure", "BASE", "java.lang.String", ""), new GromaMemberMeta("6122b234029f4cb8b67d69255050733d", "已提交作业集合", "alreadyTiJiaoZuoYeSet", "LIST", "java.util.List<com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity>", ""), new GromaMemberMeta("0f513d0c4bd04e0fae17fdb3b89e3d35", "本次批改作业", "thisTimePiGaiZuoYe", "REF", "com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity", ""), new GromaMemberMeta("e2ba641e0a8b48968a8b4faab46c42e6", "学生补充2", "xueShengBuChong2", "BASE", "java.lang.String", ""), new GromaMemberMeta("11e04077362c43eeaceed7fd6763994b", "分析过程2", "analyzeProcedure2", "BASE", "java.lang.String", ""), new GromaMemberMeta("7ab66805255942da822de6ab69be6f61", "学生补充3", "xueShengBuChong3", "BASE", "java.lang.String", ""), new GromaMemberMeta("e59726b4056e4f26b3e27483691630b2", "分析过程3", "analyzeProcedure3", "BASE", "java.lang.String", ""));

    /**
     * 作业（方圆对象成员原名：作业）
     */
    @Schema(
            title = "作业",
            description = "作业",
            example = "zuoYe_01"
    )
    @GromaMeta(
            id = "27f6967b37114c1bb9e4d74e23b5c11a",
            zhName = "作业",
            kind = "FIELD"
    )
    private ZuoYeEntity zuoYe = null;

    /**
     * 学生补充（方圆属性成员原名：学生补充）
     */
    @Schema(
            title = "学生补充",
            description = "学生补充",
            example = "xueShengBuChong"
    )
    @GromaMeta(
            id = "df2df9ae84ab4457901d93ac3548f094",
            zhName = "学生补充",
            kind = "FIELD"
    )
    private String xueShengBuChong = "";

    /**
     * 分析过程（方圆属性成员原名：分析过程）
     */
    @Schema(
            title = "分析过程",
            description = "分析过程",
            example = "analyzeProcedure"
    )
    @GromaMeta(
            id = "fad2a25818a14285b6c4619e635dc00a",
            zhName = "分析过程",
            kind = "FIELD"
    )
    private String analyzeProcedure = "";

    /**
     * 已提交作业集合（方圆属性成员原名：已提交作业集合）
     */
    @Schema(
            title = "已提交作业集合",
            description = "已提交作业集合",
            example = "[]"
    )
    @GromaMeta(
            id = "6122b234029f4cb8b67d69255050733d",
            zhName = "已提交作业集合",
            kind = "FIELD"
    )
    private List<ZuoYeEntity> alreadyTiJiaoZuoYeSet = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 本次批改作业（方圆对象成员原名：本次批改作业）
     */
    @Schema(
            title = "本次批改作业",
            description = "本次批改作业",
            example = "thisTimePiGaiZuoYe_01"
    )
    @GromaMeta(
            id = "0f513d0c4bd04e0fae17fdb3b89e3d35",
            zhName = "本次批改作业",
            kind = "FIELD"
    )
    private ZuoYeEntity thisTimePiGaiZuoYe = null;

    /**
     * 学生补充2（方圆属性成员原名：学生补充2）
     */
    @Schema(
            title = "学生补充2",
            description = "学生补充2",
            example = "xueShengBuChong2"
    )
    @GromaMeta(
            id = "e2ba641e0a8b48968a8b4faab46c42e6",
            zhName = "学生补充2",
            kind = "FIELD"
    )
    private String xueShengBuChong2 = "";

    /**
     * 分析过程2（方圆属性成员原名：分析过程2）
     */
    @Schema(
            title = "分析过程2",
            description = "分析过程2",
            example = "analyzeProcedure2"
    )
    @GromaMeta(
            id = "11e04077362c43eeaceed7fd6763994b",
            zhName = "分析过程2",
            kind = "FIELD"
    )
    private String analyzeProcedure2 = "";

    /**
     * 学生补充3（方圆属性成员原名：学生补充3）
     */
    @Schema(
            title = "学生补充3",
            description = "学生补充3",
            example = "xueShengBuChong3"
    )
    @GromaMeta(
            id = "7ab66805255942da822de6ab69be6f61",
            zhName = "学生补充3",
            kind = "FIELD"
    )
    private String xueShengBuChong3 = "";

    /**
     * 分析过程3（方圆属性成员原名：分析过程3）
     */
    @Schema(
            title = "分析过程3",
            description = "分析过程3",
            example = "analyzeProcedure3"
    )
    @GromaMeta(
            id = "e59726b4056e4f26b3e27483691630b2",
            zhName = "分析过程3",
            kind = "FIELD"
    )
    private String analyzeProcedure3 = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public Scene1Entity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "Scene1";
    }

    @Override
    public String getTypeZhName() {
        return "场景1";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public ZuoYeEntity getZuoYe() {
        return this.zuoYe;
    }

    /**
     * 写入作业并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setZuoYe(ZuoYeEntity value, GromaWorldContext ctx) {
        if (this.zuoYe == value) {
            return;
        }
        ZuoYeEntity before = this.zuoYe;
        this.zuoYe = value;
        markDirty(0);
        ctx.onMemberChanged(this, "27f6967b37114c1bb9e4d74e23b5c11a", before, value);
    }

    @Override
    public String getXueShengBuChong() {
        return this.xueShengBuChong;
    }

    /**
     * 写入学生补充并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setXueShengBuChong(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.xueShengBuChong, value)) {
            return;
        }
        String before = this.xueShengBuChong;
        this.xueShengBuChong = value;
        markDirty(1);
        ctx.onMemberChanged(this, "df2df9ae84ab4457901d93ac3548f094", before, value);
    }

    /**
     * 直接写入学生补充（不发事件；仅用于初始化与对象创建期）
     */
    public void setXueShengBuChong(String value) {
        this.xueShengBuChong = value;
    }

    @Override
    public String getAnalyzeProcedure() {
        return this.analyzeProcedure;
    }

    /**
     * 写入分析过程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setAnalyzeProcedure(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.analyzeProcedure, value)) {
            return;
        }
        String before = this.analyzeProcedure;
        this.analyzeProcedure = value;
        markDirty(2);
        ctx.onMemberChanged(this, "fad2a25818a14285b6c4619e635dc00a", before, value);
    }

    /**
     * 直接写入分析过程（不发事件；仅用于初始化与对象创建期）
     */
    public void setAnalyzeProcedure(String value) {
        this.analyzeProcedure = value;
    }

    @Override
    public List<ZuoYeEntity> getAlreadyTiJiaoZuoYeSet() {
        return this.alreadyTiJiaoZuoYeSet;
    }

    /**
     * 写入已提交作业集合并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setAlreadyTiJiaoZuoYeSet(List<ZuoYeEntity> value, GromaWorldContext ctx) {
        if (this.alreadyTiJiaoZuoYeSet == value) {
            return;
        }
        List<ZuoYeEntity> before = this.alreadyTiJiaoZuoYeSet;
        this.alreadyTiJiaoZuoYeSet = ObservableEntityList.observed(value, ctx.collectionSink(this, "6122b234029f4cb8b67d69255050733d"));
        markDirty(3);
        ctx.onMemberChanged(this, "6122b234029f4cb8b67d69255050733d", before, value);
    }

    /**
     * 直接写入已提交作业集合（不发事件；仅用于初始化与对象创建期）
     */
    public void setAlreadyTiJiaoZuoYeSet(List<ZuoYeEntity> value) {
        this.alreadyTiJiaoZuoYeSet = value;
    }

    @Override
    public ZuoYeEntity getThisTimePiGaiZuoYe() {
        return this.thisTimePiGaiZuoYe;
    }

    /**
     * 写入本次批改作业并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setThisTimePiGaiZuoYe(ZuoYeEntity value, GromaWorldContext ctx) {
        if (this.thisTimePiGaiZuoYe == value) {
            return;
        }
        ZuoYeEntity before = this.thisTimePiGaiZuoYe;
        this.thisTimePiGaiZuoYe = value;
        markDirty(4);
        ctx.onMemberChanged(this, "0f513d0c4bd04e0fae17fdb3b89e3d35", before, value);
    }

    @Override
    public String getXueShengBuChong2() {
        return this.xueShengBuChong2;
    }

    /**
     * 写入学生补充2并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setXueShengBuChong2(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.xueShengBuChong2, value)) {
            return;
        }
        String before = this.xueShengBuChong2;
        this.xueShengBuChong2 = value;
        markDirty(5);
        ctx.onMemberChanged(this, "e2ba641e0a8b48968a8b4faab46c42e6", before, value);
    }

    /**
     * 直接写入学生补充2（不发事件；仅用于初始化与对象创建期）
     */
    public void setXueShengBuChong2(String value) {
        this.xueShengBuChong2 = value;
    }

    @Override
    public String getAnalyzeProcedure2() {
        return this.analyzeProcedure2;
    }

    /**
     * 写入分析过程2并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setAnalyzeProcedure2(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.analyzeProcedure2, value)) {
            return;
        }
        String before = this.analyzeProcedure2;
        this.analyzeProcedure2 = value;
        markDirty(6);
        ctx.onMemberChanged(this, "11e04077362c43eeaceed7fd6763994b", before, value);
    }

    /**
     * 直接写入分析过程2（不发事件；仅用于初始化与对象创建期）
     */
    public void setAnalyzeProcedure2(String value) {
        this.analyzeProcedure2 = value;
    }

    @Override
    public String getXueShengBuChong3() {
        return this.xueShengBuChong3;
    }

    /**
     * 写入学生补充3并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setXueShengBuChong3(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.xueShengBuChong3, value)) {
            return;
        }
        String before = this.xueShengBuChong3;
        this.xueShengBuChong3 = value;
        markDirty(7);
        ctx.onMemberChanged(this, "7ab66805255942da822de6ab69be6f61", before, value);
    }

    /**
     * 直接写入学生补充3（不发事件；仅用于初始化与对象创建期）
     */
    public void setXueShengBuChong3(String value) {
        this.xueShengBuChong3 = value;
    }

    @Override
    public String getAnalyzeProcedure3() {
        return this.analyzeProcedure3;
    }

    /**
     * 写入分析过程3并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setAnalyzeProcedure3(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.analyzeProcedure3, value)) {
            return;
        }
        String before = this.analyzeProcedure3;
        this.analyzeProcedure3 = value;
        markDirty(8);
        ctx.onMemberChanged(this, "e59726b4056e4f26b3e27483691630b2", before, value);
    }

    /**
     * 直接写入分析过程3（不发事件；仅用于初始化与对象创建期）
     */
    public void setAnalyzeProcedure3(String value) {
        this.analyzeProcedure3 = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "27f6967b37114c1bb9e4d74e23b5c11a" -> {
                return this.zuoYe;
            }
            case "df2df9ae84ab4457901d93ac3548f094" -> {
                return this.xueShengBuChong;
            }
            case "fad2a25818a14285b6c4619e635dc00a" -> {
                return this.analyzeProcedure;
            }
            case "6122b234029f4cb8b67d69255050733d" -> {
                return this.alreadyTiJiaoZuoYeSet;
            }
            case "0f513d0c4bd04e0fae17fdb3b89e3d35" -> {
                return this.thisTimePiGaiZuoYe;
            }
            case "e2ba641e0a8b48968a8b4faab46c42e6" -> {
                return this.xueShengBuChong2;
            }
            case "11e04077362c43eeaceed7fd6763994b" -> {
                return this.analyzeProcedure2;
            }
            case "7ab66805255942da822de6ab69be6f61" -> {
                return this.xueShengBuChong3;
            }
            case "e59726b4056e4f26b3e27483691630b2" -> {
                return this.analyzeProcedure3;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "27f6967b37114c1bb9e4d74e23b5c11a" -> {
                this.setZuoYe((ZuoYeEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "df2df9ae84ab4457901d93ac3548f094" -> {
                this.setXueShengBuChong(GromaValues.toText(value), ctx);
            }
            case "fad2a25818a14285b6c4619e635dc00a" -> {
                this.setAnalyzeProcedure(GromaValues.toText(value), ctx);
            }
            case "6122b234029f4cb8b67d69255050733d" -> {
                this.setAlreadyTiJiaoZuoYeSet((List<ZuoYeEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "0f513d0c4bd04e0fae17fdb3b89e3d35" -> {
                this.setThisTimePiGaiZuoYe((ZuoYeEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "e2ba641e0a8b48968a8b4faab46c42e6" -> {
                this.setXueShengBuChong2(GromaValues.toText(value), ctx);
            }
            case "11e04077362c43eeaceed7fd6763994b" -> {
                this.setAnalyzeProcedure2(GromaValues.toText(value), ctx);
            }
            case "7ab66805255942da822de6ab69be6f61" -> {
                this.setXueShengBuChong3(GromaValues.toText(value), ctx);
            }
            case "e59726b4056e4f26b3e27483691630b2" -> {
                this.setAnalyzeProcedure3(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public Scene1Entity copy(GromaWorldContext ctx) {
        Scene1Entity copy = new Scene1Entity(ctx.nextInstanceId("Scene1"));
        copy.openCreation();
        copy.setZuoYe(this.getZuoYe(), ctx);
        copy.setXueShengBuChong(this.getXueShengBuChong());
        copy.setAnalyzeProcedure(this.getAnalyzeProcedure());
        copy.setAlreadyTiJiaoZuoYeSet(this.getAlreadyTiJiaoZuoYeSet());
        copy.setThisTimePiGaiZuoYe(this.getThisTimePiGaiZuoYe(), ctx);
        copy.setXueShengBuChong2(this.getXueShengBuChong2());
        copy.setAnalyzeProcedure2(this.getAnalyzeProcedure2());
        copy.setXueShengBuChong3(this.getXueShengBuChong3());
        copy.setAnalyzeProcedure3(this.getAnalyzeProcedure3());
        ctx.register(copy);
        return copy;
    }
}
