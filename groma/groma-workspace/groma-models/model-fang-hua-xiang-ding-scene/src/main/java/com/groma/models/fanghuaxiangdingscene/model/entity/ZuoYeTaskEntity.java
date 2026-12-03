package com.groma.models.fanghuaxiangdingscene.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.entity.api.IZuoYeTaskEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.api.ZuoYeTaskReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 作业任务实体（方圆对象类型原名：作业任务）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>题面（tiMian，BASE）</li>
 * <li>初始态势（chuShiTaiShi，BASE）</li>
 * <li>作业要求（zuoYeYaoQiu，BASE）</li>
 * <li>导调（daoDiao，BASE）</li>
 * <li>报告模板（baoGaoMoBan，BASE）</li>
 * </ul>
 */
@Schema(
        title = "作业任务",
        description = "方圆对象类型：作业任务"
)
@GromaMeta(
        id = "fdd63dbd19784a1ba463960156ad84b3",
        zhName = "作业任务",
        kind = "TYPE"
)
public class ZuoYeTaskEntity extends BaseSimEntity implements ZuoYeTaskReadOnly, IZuoYeTaskEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("0005efba3d424483889249a91ab605bf", "题面", "tiMian", "BASE", "java.lang.String", ""), new GromaMemberMeta("495534699fa14ffeb06e564b43727383", "初始态势", "chuShiTaiShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("3acd88ae13b2494893ad09e6f45cddce", "作业要求", "zuoYeYaoQiu", "BASE", "java.lang.String", ""), new GromaMemberMeta("0002962def6a483bb93466ce3b46b6fe", "导调", "daoDiao", "BASE", "java.lang.String", ""), new GromaMemberMeta("f16dfae5069a42f5bdb94e07cba657b6", "报告模板", "baoGaoMoBan", "BASE", "java.lang.String", ""));

    /**
     * 题面（方圆属性成员原名：题面）
     */
    @Schema(
            title = "题面",
            description = "题面",
            example = "tiMian"
    )
    @GromaMeta(
            id = "0005efba3d424483889249a91ab605bf",
            zhName = "题面",
            kind = "FIELD"
    )
    private String tiMian = "";

    /**
     * 初始态势（方圆属性成员原名：初始态势）
     */
    @Schema(
            title = "初始态势",
            description = "初始态势",
            example = "chuShiTaiShi"
    )
    @GromaMeta(
            id = "495534699fa14ffeb06e564b43727383",
            zhName = "初始态势",
            kind = "FIELD"
    )
    private String chuShiTaiShi = "";

    /**
     * 作业要求（方圆属性成员原名：作业要求）
     */
    @Schema(
            title = "作业要求",
            description = "作业要求",
            example = "zuoYeYaoQiu"
    )
    @GromaMeta(
            id = "3acd88ae13b2494893ad09e6f45cddce",
            zhName = "作业要求",
            kind = "FIELD"
    )
    private String zuoYeYaoQiu = "";

    /**
     * 导调（方圆属性成员原名：导调）
     */
    @Schema(
            title = "导调",
            description = "导调",
            example = "daoDiao"
    )
    @GromaMeta(
            id = "0002962def6a483bb93466ce3b46b6fe",
            zhName = "导调",
            kind = "FIELD"
    )
    private String daoDiao = "";

    /**
     * 报告模板（方圆属性成员原名：报告模板）
     */
    @Schema(
            title = "报告模板",
            description = "报告模板",
            example = "baoGaoMoBan"
    )
    @GromaMeta(
            id = "f16dfae5069a42f5bdb94e07cba657b6",
            zhName = "报告模板",
            kind = "FIELD"
    )
    private String baoGaoMoBan = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ZuoYeTaskEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ZuoYeTask";
    }

    @Override
    public String getTypeZhName() {
        return "作业任务";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getTiMian() {
        return this.tiMian;
    }

    /**
     * 写入题面并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setTiMian(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.tiMian, value)) {
            return;
        }
        String before = this.tiMian;
        this.tiMian = value;
        markDirty(0);
        ctx.onMemberChanged(this, "0005efba3d424483889249a91ab605bf", before, value);
    }

    /**
     * 直接写入题面（不发事件；仅用于初始化与对象创建期）
     */
    public void setTiMian(String value) {
        this.tiMian = value;
    }

    @Override
    public String getChuShiTaiShi() {
        return this.chuShiTaiShi;
    }

    /**
     * 写入初始态势并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setChuShiTaiShi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.chuShiTaiShi, value)) {
            return;
        }
        String before = this.chuShiTaiShi;
        this.chuShiTaiShi = value;
        markDirty(1);
        ctx.onMemberChanged(this, "495534699fa14ffeb06e564b43727383", before, value);
    }

    /**
     * 直接写入初始态势（不发事件；仅用于初始化与对象创建期）
     */
    public void setChuShiTaiShi(String value) {
        this.chuShiTaiShi = value;
    }

    @Override
    public String getZuoYeYaoQiu() {
        return this.zuoYeYaoQiu;
    }

    /**
     * 写入作业要求并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setZuoYeYaoQiu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zuoYeYaoQiu, value)) {
            return;
        }
        String before = this.zuoYeYaoQiu;
        this.zuoYeYaoQiu = value;
        markDirty(2);
        ctx.onMemberChanged(this, "3acd88ae13b2494893ad09e6f45cddce", before, value);
    }

    /**
     * 直接写入作业要求（不发事件；仅用于初始化与对象创建期）
     */
    public void setZuoYeYaoQiu(String value) {
        this.zuoYeYaoQiu = value;
    }

    @Override
    public String getDaoDiao() {
        return this.daoDiao;
    }

    /**
     * 写入导调并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setDaoDiao(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.daoDiao, value)) {
            return;
        }
        String before = this.daoDiao;
        this.daoDiao = value;
        markDirty(3);
        ctx.onMemberChanged(this, "0002962def6a483bb93466ce3b46b6fe", before, value);
    }

    /**
     * 直接写入导调（不发事件；仅用于初始化与对象创建期）
     */
    public void setDaoDiao(String value) {
        this.daoDiao = value;
    }

    @Override
    public String getBaoGaoMoBan() {
        return this.baoGaoMoBan;
    }

    /**
     * 写入报告模板并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setBaoGaoMoBan(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.baoGaoMoBan, value)) {
            return;
        }
        String before = this.baoGaoMoBan;
        this.baoGaoMoBan = value;
        markDirty(4);
        ctx.onMemberChanged(this, "f16dfae5069a42f5bdb94e07cba657b6", before, value);
    }

    /**
     * 直接写入报告模板（不发事件；仅用于初始化与对象创建期）
     */
    public void setBaoGaoMoBan(String value) {
        this.baoGaoMoBan = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "0005efba3d424483889249a91ab605bf" -> {
                return this.tiMian;
            }
            case "495534699fa14ffeb06e564b43727383" -> {
                return this.chuShiTaiShi;
            }
            case "3acd88ae13b2494893ad09e6f45cddce" -> {
                return this.zuoYeYaoQiu;
            }
            case "0002962def6a483bb93466ce3b46b6fe" -> {
                return this.daoDiao;
            }
            case "f16dfae5069a42f5bdb94e07cba657b6" -> {
                return this.baoGaoMoBan;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "0005efba3d424483889249a91ab605bf" -> {
                this.setTiMian(GromaValues.toText(value), ctx);
            }
            case "495534699fa14ffeb06e564b43727383" -> {
                this.setChuShiTaiShi(GromaValues.toText(value), ctx);
            }
            case "3acd88ae13b2494893ad09e6f45cddce" -> {
                this.setZuoYeYaoQiu(GromaValues.toText(value), ctx);
            }
            case "0002962def6a483bb93466ce3b46b6fe" -> {
                this.setDaoDiao(GromaValues.toText(value), ctx);
            }
            case "f16dfae5069a42f5bdb94e07cba657b6" -> {
                this.setBaoGaoMoBan(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ZuoYeTaskEntity copy(GromaWorldContext ctx) {
        ZuoYeTaskEntity copy = new ZuoYeTaskEntity(ctx.nextInstanceId("ZuoYeTask"));
        copy.openCreation();
        copy.setTiMian(this.getTiMian());
        copy.setChuShiTaiShi(this.getChuShiTaiShi());
        copy.setZuoYeYaoQiu(this.getZuoYeYaoQiu());
        copy.setDaoDiao(this.getDaoDiao());
        copy.setBaoGaoMoBan(this.getBaoGaoMoBan());
        ctx.register(copy);
        return copy;
    }
}
