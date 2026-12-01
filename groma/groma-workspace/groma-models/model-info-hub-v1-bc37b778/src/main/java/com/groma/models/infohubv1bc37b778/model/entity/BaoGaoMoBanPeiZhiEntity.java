package com.groma.models.infohubv1bc37b778.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.api.BaoGaoMoBanPeiZhiReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 报告模板配置实体（方圆对象类型原名：报告模板配置）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>节点ID（jieDianId，BASE）</li>
 * <li>父节点ID（fuJieDianId，BASE）</li>
 * <li>名称（name，BASE）</li>
 * <li>所属专题ID（suoShuZhuanTiId，BASE）</li>
 * <li>顺序（shunXu，BASE）</li>
 * <li>类型（type，BASE）</li>
 * <li>列定义（lieDingYi，BASE）</li>
 * <li>生成要求（generateYaoQiu，BASE）</li>
 * <li>层级（cengJi，BASE）</li>
 * <li>编码（bianMa，BASE）</li>
 * <li>说明（shuoMing，BASE）</li>
 * <li>生成方式（generateFangShi，BASE）</li>
 * <li>数据来源（shuJuLaiYuan，BASE）</li>
 * <li>所属专题（suoShuZhuanTi，BASE）</li>
 * </ul>
 */
@Schema(
        title = "报告模板配置",
        description = "方圆对象类型：报告模板配置"
)
@GromaMeta(
        id = "9MO6udNBuPvlEsczhR9",
        zhName = "报告模板配置",
        kind = "TYPE"
)
public class BaoGaoMoBanPeiZhiEntity extends BaseSimEntity implements BaoGaoMoBanPeiZhiReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("5C9EuxL7WHowmxiuR24", "节点ID", "jieDianId", "BASE", "java.lang.String", ""), new GromaMemberMeta("gsS6ZPqjFNboRv36CxX", "父节点ID", "fuJieDianId", "BASE", "java.lang.String", ""), new GromaMemberMeta("oljIqxRjSF8wBX9RfVv", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("XylYoCMfMdoIrdzbUEd", "所属专题ID", "suoShuZhuanTiId", "BASE", "java.lang.String", ""), new GromaMemberMeta("LATXbJMgfVHPHK5BIn9", "顺序", "shunXu", "BASE", "long", ""), new GromaMemberMeta("8Ncptq5MAGzwJbe0l6e", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("w270CS3KJbPp4Wj4IoO", "列定义", "lieDingYi", "BASE", "java.lang.String", ""), new GromaMemberMeta("NbZrsfqGPzdj3UNIpTp", "生成要求", "generateYaoQiu", "BASE", "java.lang.String", ""), new GromaMemberMeta("NZmwNTRdxFHj4QnpUUj", "层级", "cengJi", "BASE", "java.lang.String", ""), new GromaMemberMeta("jd7XvHMPFWyw07OO815", "编码", "bianMa", "BASE", "java.lang.String", ""), new GromaMemberMeta("lZEPzfhtAhUVeF2CJ1v", "说明", "shuoMing", "BASE", "java.lang.String", ""), new GromaMemberMeta("vpVVVgsLqaFEw2fvh6D", "生成方式", "generateFangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("a2XKpfd143mgIEac8O2", "数据来源", "shuJuLaiYuan", "BASE", "java.lang.String", ""), new GromaMemberMeta("k8DhV54gtwwIOcx5B9a", "所属专题", "suoShuZhuanTi", "BASE", "java.lang.String", ""));

    /**
     * 节点ID（方圆属性成员原名：节点ID）
     */
    @Schema(
            title = "节点ID",
            description = "节点ID",
            example = "jieDianId"
    )
    @GromaMeta(
            id = "5C9EuxL7WHowmxiuR24",
            zhName = "节点ID",
            kind = "FIELD"
    )
    private String jieDianId = "";

    /**
     * 父节点ID（方圆属性成员原名：父节点ID）
     */
    @Schema(
            title = "父节点ID",
            description = "父节点ID",
            example = "fuJieDianId"
    )
    @GromaMeta(
            id = "gsS6ZPqjFNboRv36CxX",
            zhName = "父节点ID",
            kind = "FIELD"
    )
    private String fuJieDianId = "";

    /**
     * 名称（方圆属性成员原名：名称）
     */
    @Schema(
            title = "名称",
            description = "名称",
            example = "name"
    )
    @GromaMeta(
            id = "oljIqxRjSF8wBX9RfVv",
            zhName = "名称",
            kind = "FIELD"
    )
    private String name = "";

    /**
     * 所属专题ID（方圆属性成员原名：所属专题ID）
     */
    @Schema(
            title = "所属专题ID",
            description = "所属专题ID",
            example = "suoShuZhuanTiId"
    )
    @GromaMeta(
            id = "XylYoCMfMdoIrdzbUEd",
            zhName = "所属专题ID",
            kind = "FIELD"
    )
    private String suoShuZhuanTiId = "";

    /**
     * 顺序（方圆属性成员原名：顺序）
     */
    @Schema(
            title = "顺序",
            description = "顺序",
            example = "0"
    )
    @GromaMeta(
            id = "LATXbJMgfVHPHK5BIn9",
            zhName = "顺序",
            kind = "FIELD"
    )
    private long shunXu = 0L;

    /**
     * 类型（方圆属性成员原名：类型）
     */
    @Schema(
            title = "类型",
            description = "类型",
            example = "type"
    )
    @GromaMeta(
            id = "8Ncptq5MAGzwJbe0l6e",
            zhName = "类型",
            kind = "FIELD"
    )
    private String type = "";

    /**
     * 列定义（方圆属性成员原名：列定义）
     */
    @Schema(
            title = "列定义",
            description = "列定义",
            example = "lieDingYi"
    )
    @GromaMeta(
            id = "w270CS3KJbPp4Wj4IoO",
            zhName = "列定义",
            kind = "FIELD"
    )
    private String lieDingYi = "";

    /**
     * 生成要求（方圆属性成员原名：生成要求）
     */
    @Schema(
            title = "生成要求",
            description = "生成要求",
            example = "generateYaoQiu"
    )
    @GromaMeta(
            id = "NbZrsfqGPzdj3UNIpTp",
            zhName = "生成要求",
            kind = "FIELD"
    )
    private String generateYaoQiu = "";

    /**
     * 层级（方圆属性成员原名：层级）
     */
    @Schema(
            title = "层级",
            description = "层级",
            example = "cengJi"
    )
    @GromaMeta(
            id = "NZmwNTRdxFHj4QnpUUj",
            zhName = "层级",
            kind = "FIELD"
    )
    private String cengJi = "";

    /**
     * 编码（方圆属性成员原名：编码）
     */
    @Schema(
            title = "编码",
            description = "编码",
            example = "bianMa"
    )
    @GromaMeta(
            id = "jd7XvHMPFWyw07OO815",
            zhName = "编码",
            kind = "FIELD"
    )
    private String bianMa = "";

    /**
     * 说明（方圆属性成员原名：说明）
     */
    @Schema(
            title = "说明",
            description = "说明",
            example = "shuoMing"
    )
    @GromaMeta(
            id = "lZEPzfhtAhUVeF2CJ1v",
            zhName = "说明",
            kind = "FIELD"
    )
    private String shuoMing = "";

    /**
     * 生成方式（方圆属性成员原名：生成方式）
     */
    @Schema(
            title = "生成方式",
            description = "生成方式",
            example = "generateFangShi"
    )
    @GromaMeta(
            id = "vpVVVgsLqaFEw2fvh6D",
            zhName = "生成方式",
            kind = "FIELD"
    )
    private String generateFangShi = "";

    /**
     * 数据来源（方圆属性成员原名：数据来源）
     */
    @Schema(
            title = "数据来源",
            description = "数据来源",
            example = "shuJuLaiYuan"
    )
    @GromaMeta(
            id = "a2XKpfd143mgIEac8O2",
            zhName = "数据来源",
            kind = "FIELD"
    )
    private String shuJuLaiYuan = "";

    /**
     * 所属专题（方圆属性成员原名：所属专题）
     */
    @Schema(
            title = "所属专题",
            description = "所属专题",
            example = "suoShuZhuanTi"
    )
    @GromaMeta(
            id = "k8DhV54gtwwIOcx5B9a",
            zhName = "所属专题",
            kind = "FIELD"
    )
    private String suoShuZhuanTi = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public BaoGaoMoBanPeiZhiEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "BaoGaoMoBanPeiZhi";
    }

    @Override
    public String getTypeZhName() {
        return "报告模板配置";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getJieDianId() {
        return this.jieDianId;
    }

    /**
     * 写入节点ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setJieDianId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.jieDianId, value)) {
            return;
        }
        String before = this.jieDianId;
        this.jieDianId = value;
        markDirty(0);
        ctx.onMemberChanged(this, "5C9EuxL7WHowmxiuR24", before, value);
    }

    /**
     * 直接写入节点ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setJieDianId(String value) {
        this.jieDianId = value;
    }

    @Override
    public String getFuJieDianId() {
        return this.fuJieDianId;
    }

    /**
     * 写入父节点ID并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setFuJieDianId(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.fuJieDianId, value)) {
            return;
        }
        String before = this.fuJieDianId;
        this.fuJieDianId = value;
        markDirty(1);
        ctx.onMemberChanged(this, "gsS6ZPqjFNboRv36CxX", before, value);
    }

    /**
     * 直接写入父节点ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setFuJieDianId(String value) {
        this.fuJieDianId = value;
    }

    @Override
    public String getName() {
        return this.name;
    }

    /**
     * 写入名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.name, value)) {
            return;
        }
        String before = this.name;
        this.name = value;
        markDirty(2);
        ctx.onMemberChanged(this, "oljIqxRjSF8wBX9RfVv", before, value);
    }

    /**
     * 直接写入名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setName(String value) {
        this.name = value;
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
        markDirty(3);
        ctx.onMemberChanged(this, "XylYoCMfMdoIrdzbUEd", before, value);
    }

    /**
     * 直接写入所属专题ID（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuZhuanTiId(String value) {
        this.suoShuZhuanTiId = value;
    }

    @Override
    public long getShunXu() {
        return this.shunXu;
    }

    /**
     * 写入顺序并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShunXu(long value, GromaWorldContext ctx) {
        if (this.shunXu == value) {
            return;
        }
        long before = this.shunXu;
        this.shunXu = value;
        markDirty(4);
        ctx.onMemberChanged(this, "LATXbJMgfVHPHK5BIn9", before, value);
    }

    /**
     * 直接写入顺序（不发事件；仅用于初始化与对象创建期）
     */
    public void setShunXu(long value) {
        this.shunXu = value;
    }

    @Override
    public String getType() {
        return this.type;
    }

    /**
     * 写入类型并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setType(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.type, value)) {
            return;
        }
        String before = this.type;
        this.type = value;
        markDirty(5);
        ctx.onMemberChanged(this, "8Ncptq5MAGzwJbe0l6e", before, value);
    }

    /**
     * 直接写入类型（不发事件；仅用于初始化与对象创建期）
     */
    public void setType(String value) {
        this.type = value;
    }

    @Override
    public String getLieDingYi() {
        return this.lieDingYi;
    }

    /**
     * 写入列定义并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setLieDingYi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.lieDingYi, value)) {
            return;
        }
        String before = this.lieDingYi;
        this.lieDingYi = value;
        markDirty(6);
        ctx.onMemberChanged(this, "w270CS3KJbPp4Wj4IoO", before, value);
    }

    /**
     * 直接写入列定义（不发事件；仅用于初始化与对象创建期）
     */
    public void setLieDingYi(String value) {
        this.lieDingYi = value;
    }

    @Override
    public String getGenerateYaoQiu() {
        return this.generateYaoQiu;
    }

    /**
     * 写入生成要求并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGenerateYaoQiu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.generateYaoQiu, value)) {
            return;
        }
        String before = this.generateYaoQiu;
        this.generateYaoQiu = value;
        markDirty(7);
        ctx.onMemberChanged(this, "NbZrsfqGPzdj3UNIpTp", before, value);
    }

    /**
     * 直接写入生成要求（不发事件；仅用于初始化与对象创建期）
     */
    public void setGenerateYaoQiu(String value) {
        this.generateYaoQiu = value;
    }

    @Override
    public String getCengJi() {
        return this.cengJi;
    }

    /**
     * 写入层级并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCengJi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.cengJi, value)) {
            return;
        }
        String before = this.cengJi;
        this.cengJi = value;
        markDirty(8);
        ctx.onMemberChanged(this, "NZmwNTRdxFHj4QnpUUj", before, value);
    }

    /**
     * 直接写入层级（不发事件；仅用于初始化与对象创建期）
     */
    public void setCengJi(String value) {
        this.cengJi = value;
    }

    @Override
    public String getBianMa() {
        return this.bianMa;
    }

    /**
     * 写入编码并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBianMa(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.bianMa, value)) {
            return;
        }
        String before = this.bianMa;
        this.bianMa = value;
        markDirty(9);
        ctx.onMemberChanged(this, "jd7XvHMPFWyw07OO815", before, value);
    }

    /**
     * 直接写入编码（不发事件；仅用于初始化与对象创建期）
     */
    public void setBianMa(String value) {
        this.bianMa = value;
    }

    @Override
    public String getShuoMing() {
        return this.shuoMing;
    }

    /**
     * 写入说明并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShuoMing(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shuoMing, value)) {
            return;
        }
        String before = this.shuoMing;
        this.shuoMing = value;
        markDirty(10);
        ctx.onMemberChanged(this, "lZEPzfhtAhUVeF2CJ1v", before, value);
    }

    /**
     * 直接写入说明（不发事件；仅用于初始化与对象创建期）
     */
    public void setShuoMing(String value) {
        this.shuoMing = value;
    }

    @Override
    public String getGenerateFangShi() {
        return this.generateFangShi;
    }

    /**
     * 写入生成方式并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGenerateFangShi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.generateFangShi, value)) {
            return;
        }
        String before = this.generateFangShi;
        this.generateFangShi = value;
        markDirty(11);
        ctx.onMemberChanged(this, "vpVVVgsLqaFEw2fvh6D", before, value);
    }

    /**
     * 直接写入生成方式（不发事件；仅用于初始化与对象创建期）
     */
    public void setGenerateFangShi(String value) {
        this.generateFangShi = value;
    }

    @Override
    public String getShuJuLaiYuan() {
        return this.shuJuLaiYuan;
    }

    /**
     * 写入数据来源并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShuJuLaiYuan(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shuJuLaiYuan, value)) {
            return;
        }
        String before = this.shuJuLaiYuan;
        this.shuJuLaiYuan = value;
        markDirty(12);
        ctx.onMemberChanged(this, "a2XKpfd143mgIEac8O2", before, value);
    }

    /**
     * 直接写入数据来源（不发事件；仅用于初始化与对象创建期）
     */
    public void setShuJuLaiYuan(String value) {
        this.shuJuLaiYuan = value;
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
        markDirty(13);
        ctx.onMemberChanged(this, "k8DhV54gtwwIOcx5B9a", before, value);
    }

    /**
     * 直接写入所属专题（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuZhuanTi(String value) {
        this.suoShuZhuanTi = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "5C9EuxL7WHowmxiuR24" -> {
                return this.jieDianId;
            }
            case "gsS6ZPqjFNboRv36CxX" -> {
                return this.fuJieDianId;
            }
            case "oljIqxRjSF8wBX9RfVv" -> {
                return this.name;
            }
            case "XylYoCMfMdoIrdzbUEd" -> {
                return this.suoShuZhuanTiId;
            }
            case "LATXbJMgfVHPHK5BIn9" -> {
                return this.shunXu;
            }
            case "8Ncptq5MAGzwJbe0l6e" -> {
                return this.type;
            }
            case "w270CS3KJbPp4Wj4IoO" -> {
                return this.lieDingYi;
            }
            case "NbZrsfqGPzdj3UNIpTp" -> {
                return this.generateYaoQiu;
            }
            case "NZmwNTRdxFHj4QnpUUj" -> {
                return this.cengJi;
            }
            case "jd7XvHMPFWyw07OO815" -> {
                return this.bianMa;
            }
            case "lZEPzfhtAhUVeF2CJ1v" -> {
                return this.shuoMing;
            }
            case "vpVVVgsLqaFEw2fvh6D" -> {
                return this.generateFangShi;
            }
            case "a2XKpfd143mgIEac8O2" -> {
                return this.shuJuLaiYuan;
            }
            case "k8DhV54gtwwIOcx5B9a" -> {
                return this.suoShuZhuanTi;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "5C9EuxL7WHowmxiuR24" -> {
                this.setJieDianId(GromaValues.toText(value), ctx);
            }
            case "gsS6ZPqjFNboRv36CxX" -> {
                this.setFuJieDianId(GromaValues.toText(value), ctx);
            }
            case "oljIqxRjSF8wBX9RfVv" -> {
                this.setName(GromaValues.toText(value), ctx);
            }
            case "XylYoCMfMdoIrdzbUEd" -> {
                this.setSuoShuZhuanTiId(GromaValues.toText(value), ctx);
            }
            case "LATXbJMgfVHPHK5BIn9" -> {
                this.setShunXu(GromaValues.toLong(value), ctx);
            }
            case "8Ncptq5MAGzwJbe0l6e" -> {
                this.setType(GromaValues.toText(value), ctx);
            }
            case "w270CS3KJbPp4Wj4IoO" -> {
                this.setLieDingYi(GromaValues.toText(value), ctx);
            }
            case "NbZrsfqGPzdj3UNIpTp" -> {
                this.setGenerateYaoQiu(GromaValues.toText(value), ctx);
            }
            case "NZmwNTRdxFHj4QnpUUj" -> {
                this.setCengJi(GromaValues.toText(value), ctx);
            }
            case "jd7XvHMPFWyw07OO815" -> {
                this.setBianMa(GromaValues.toText(value), ctx);
            }
            case "lZEPzfhtAhUVeF2CJ1v" -> {
                this.setShuoMing(GromaValues.toText(value), ctx);
            }
            case "vpVVVgsLqaFEw2fvh6D" -> {
                this.setGenerateFangShi(GromaValues.toText(value), ctx);
            }
            case "a2XKpfd143mgIEac8O2" -> {
                this.setShuJuLaiYuan(GromaValues.toText(value), ctx);
            }
            case "k8DhV54gtwwIOcx5B9a" -> {
                this.setSuoShuZhuanTi(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public BaoGaoMoBanPeiZhiEntity copy(GromaWorldContext ctx) {
        BaoGaoMoBanPeiZhiEntity copy = new BaoGaoMoBanPeiZhiEntity(ctx.nextInstanceId("BaoGaoMoBanPeiZhi"));
        copy.openCreation();
        copy.setJieDianId(this.getJieDianId());
        copy.setFuJieDianId(this.getFuJieDianId());
        copy.setName(this.getName());
        copy.setSuoShuZhuanTiId(this.getSuoShuZhuanTiId());
        copy.setShunXu(this.getShunXu());
        copy.setType(this.getType());
        copy.setLieDingYi(this.getLieDingYi());
        copy.setGenerateYaoQiu(this.getGenerateYaoQiu());
        copy.setCengJi(this.getCengJi());
        copy.setBianMa(this.getBianMa());
        copy.setShuoMing(this.getShuoMing());
        copy.setGenerateFangShi(this.getGenerateFangShi());
        copy.setShuJuLaiYuan(this.getShuJuLaiYuan());
        copy.setSuoShuZhuanTi(this.getSuoShuZhuanTi());
        ctx.register(copy);
        return copy;
    }
}
