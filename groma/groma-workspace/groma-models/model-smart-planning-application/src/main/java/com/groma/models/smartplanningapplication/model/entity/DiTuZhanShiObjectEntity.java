package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.DiTuZhanShiObjectReadOnly;
import com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 地图展示对象实体（方圆对象类型原名：地图展示对象）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>对象标识（objectIdentifier，BASE）</li>
 * <li>对象名称（objectName，BASE）</li>
 * <li>对象类型（objectType，BASE）</li>
 * <li>主题（zhuTi，BASE）</li>
 * <li>图层（tuCeng，BASE）</li>
 * <li>半径（banJing，BASE）</li>
 * <li>状态标识（stateIdentifier，BASE）</li>
 * <li>空间类型（kongJianType，ENUM）</li>
 * <li>点位样式（pointYangShi，BASE）</li>
 * <li>路线样式（routeYangShi，BASE）</li>
 * <li>地理点位（geoPoint，BASE）</li>
 * <li>地理路线（geoRoute，BASE）</li>
 * <li>地理区域（geoRegion，BASE）</li>
 * <li>区域样式（areaYangShi，BASE）</li>
 * <li>伴随信息（banSuiInfo，BASE）</li>
 * </ul>
 */
@Schema(
        title = "地图展示对象",
        description = "方圆对象类型：地图展示对象"
)
@GromaMeta(
        id = "8ESQFyP8tH40MToOBkp",
        zhName = "地图展示对象",
        kind = "TYPE"
)
public class DiTuZhanShiObjectEntity extends BaseSimEntity implements DiTuZhanShiObjectReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""));

    /**
     * 对象标识（方圆属性成员原名：对象标识）
     */
    @Schema(
            title = "对象标识",
            description = "对象标识",
            example = "objectIdentifier"
    )
    @GromaMeta(
            id = "FCgWfarYqpDpEdYjG92",
            zhName = "对象标识",
            kind = "FIELD"
    )
    protected String objectIdentifier = "";

    /**
     * 对象名称（方圆属性成员原名：对象名称）
     */
    @Schema(
            title = "对象名称",
            description = "对象名称",
            example = "objectName"
    )
    @GromaMeta(
            id = "QCCMQ3OFJmKjUAhlQ6E",
            zhName = "对象名称",
            kind = "FIELD"
    )
    protected String objectName = "";

    /**
     * 对象类型（方圆属性成员原名：对象类型）
     */
    @Schema(
            title = "对象类型",
            description = "对象类型",
            example = "objectType"
    )
    @GromaMeta(
            id = "wViTPjkkkjvxdNa5JBK",
            zhName = "对象类型",
            kind = "FIELD"
    )
    protected String objectType = "";

    /**
     * 主题（方圆属性成员原名：主题）
     */
    @Schema(
            title = "主题",
            description = "主题",
            example = "zhuTi"
    )
    @GromaMeta(
            id = "SU2usLeox8rlNlTT0nJ",
            zhName = "主题",
            kind = "FIELD"
    )
    protected String zhuTi = "";

    /**
     * 图层（方圆属性成员原名：图层）
     */
    @Schema(
            title = "图层",
            description = "图层",
            example = "tuCeng"
    )
    @GromaMeta(
            id = "RLyEzAalonpubbmCrUT",
            zhName = "图层",
            kind = "FIELD"
    )
    protected String tuCeng = "";

    /**
     * 半径（方圆属性成员原名：半径）
     */
    @Schema(
            title = "半径",
            description = "半径",
            example = "0.0"
    )
    @GromaMeta(
            id = "djz7Pzlk5kksR4LNypz",
            zhName = "半径",
            kind = "FIELD"
    )
    protected double banJing = 0.0D;

    /**
     * 状态标识（方圆属性成员原名：状态标识） 默认值：0
     */
    @Schema(
            title = "状态标识",
            description = "状态标识；默认值：0",
            example = "0"
    )
    @GromaMeta(
            id = "1KQV059FCo7A7N8SuHi",
            zhName = "状态标识",
            kind = "FIELD"
    )
    protected long stateIdentifier = 0L;

    /**
     * 空间类型（方圆状态成员原名：空间类型） 默认值：点位 初始状态：点位
     */
    @Schema(
            title = "空间类型",
            description = "空间类型；默认值：点位；初始状态：点位",
            example = "点位"
    )
    @GromaMeta(
            id = "Ms5JqAyTcykMoBBL0Ea",
            zhName = "空间类型",
            kind = "FIELD",
            initState = "点位"
    )
    protected KongJianTypeEnum kongJianType = KongJianTypeEnum.POINT;

    /**
     * 点位样式（方圆属性成员原名：点位样式）
     */
    @Schema(
            title = "点位样式",
            description = "点位样式",
            example = "pointYangShi"
    )
    @GromaMeta(
            id = "0A2vOfTJ8bxd2gV861E",
            zhName = "点位样式",
            kind = "FIELD"
    )
    protected String pointYangShi = "";

    /**
     * 路线样式（方圆属性成员原名：路线样式）
     */
    @Schema(
            title = "路线样式",
            description = "路线样式",
            example = "routeYangShi"
    )
    @GromaMeta(
            id = "OQU2HTLIqukZ3fKeBbY",
            zhName = "路线样式",
            kind = "FIELD"
    )
    protected String routeYangShi = "";

    /**
     * 地理点位（方圆属性成员原名：地理点位）
     */
    @Schema(
            title = "地理点位",
            description = "地理点位",
            example = "geoPoint"
    )
    @GromaMeta(
            id = "an9ds74C38JpIzcptZ7",
            zhName = "地理点位",
            kind = "FIELD"
    )
    protected String geoPoint = "";

    /**
     * 地理路线（方圆属性成员原名：地理路线）
     */
    @Schema(
            title = "地理路线",
            description = "地理路线",
            example = "geoRoute"
    )
    @GromaMeta(
            id = "j9BhcxT5mAJiRegD0Cn",
            zhName = "地理路线",
            kind = "FIELD"
    )
    protected String geoRoute = "";

    /**
     * 地理区域（方圆属性成员原名：地理区域）
     */
    @Schema(
            title = "地理区域",
            description = "地理区域",
            example = "geoRegion"
    )
    @GromaMeta(
            id = "zCBIei8rHjumb5qUP6u",
            zhName = "地理区域",
            kind = "FIELD"
    )
    protected String geoRegion = "";

    /**
     * 区域样式（方圆属性成员原名：区域样式）
     */
    @Schema(
            title = "区域样式",
            description = "区域样式",
            example = "areaYangShi"
    )
    @GromaMeta(
            id = "tan8Obuc9I1Q8gXNYuV",
            zhName = "区域样式",
            kind = "FIELD"
    )
    protected String areaYangShi = "";

    /**
     * 伴随信息（方圆属性成员原名：伴随信息）
     */
    @Schema(
            title = "伴随信息",
            description = "伴随信息",
            example = "banSuiInfo"
    )
    @GromaMeta(
            id = "6WWZK154uNiKjMZlA0t",
            zhName = "伴随信息",
            kind = "FIELD"
    )
    protected String banSuiInfo = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public DiTuZhanShiObjectEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "DiTuZhanShiObject";
    }

    @Override
    public String getTypeZhName() {
        return "地图展示对象";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getObjectIdentifier() {
        return this.objectIdentifier;
    }

    /**
     * 写入对象标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setObjectIdentifier(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.objectIdentifier, value)) {
            return;
        }
        String before = this.objectIdentifier;
        this.objectIdentifier = value;
        markDirty(0);
        ctx.onMemberChanged(this, "FCgWfarYqpDpEdYjG92", before, value);
    }

    /**
     * 直接写入对象标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setObjectIdentifier(String value) {
        this.objectIdentifier = value;
    }

    @Override
    public String getObjectName() {
        return this.objectName;
    }

    /**
     * 写入对象名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setObjectName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.objectName, value)) {
            return;
        }
        String before = this.objectName;
        this.objectName = value;
        markDirty(1);
        ctx.onMemberChanged(this, "QCCMQ3OFJmKjUAhlQ6E", before, value);
    }

    /**
     * 直接写入对象名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setObjectName(String value) {
        this.objectName = value;
    }

    @Override
    public String getObjectType() {
        return this.objectType;
    }

    /**
     * 写入对象类型并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setObjectType(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.objectType, value)) {
            return;
        }
        String before = this.objectType;
        this.objectType = value;
        markDirty(2);
        ctx.onMemberChanged(this, "wViTPjkkkjvxdNa5JBK", before, value);
    }

    /**
     * 直接写入对象类型（不发事件；仅用于初始化与对象创建期）
     */
    public void setObjectType(String value) {
        this.objectType = value;
    }

    @Override
    public String getZhuTi() {
        return this.zhuTi;
    }

    /**
     * 写入主题并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhuTi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhuTi, value)) {
            return;
        }
        String before = this.zhuTi;
        this.zhuTi = value;
        markDirty(3);
        ctx.onMemberChanged(this, "SU2usLeox8rlNlTT0nJ", before, value);
    }

    /**
     * 直接写入主题（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhuTi(String value) {
        this.zhuTi = value;
    }

    @Override
    public String getTuCeng() {
        return this.tuCeng;
    }

    /**
     * 写入图层并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTuCeng(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.tuCeng, value)) {
            return;
        }
        String before = this.tuCeng;
        this.tuCeng = value;
        markDirty(4);
        ctx.onMemberChanged(this, "RLyEzAalonpubbmCrUT", before, value);
    }

    /**
     * 直接写入图层（不发事件；仅用于初始化与对象创建期）
     */
    public void setTuCeng(String value) {
        this.tuCeng = value;
    }

    @Override
    public double getBanJing() {
        return this.banJing;
    }

    /**
     * 写入半径并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBanJing(double value, GromaWorldContext ctx) {
        if (this.banJing == value) {
            return;
        }
        double before = this.banJing;
        this.banJing = value;
        markDirty(5);
        ctx.onMemberChanged(this, "djz7Pzlk5kksR4LNypz", before, value);
    }

    /**
     * 直接写入半径（不发事件；仅用于初始化与对象创建期）
     */
    public void setBanJing(double value) {
        this.banJing = value;
    }

    @Override
    public long getStateIdentifier() {
        return this.stateIdentifier;
    }

    /**
     * 写入状态标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setStateIdentifier(long value, GromaWorldContext ctx) {
        if (this.stateIdentifier == value) {
            return;
        }
        long before = this.stateIdentifier;
        this.stateIdentifier = value;
        markDirty(6);
        ctx.onMemberChanged(this, "1KQV059FCo7A7N8SuHi", before, value);
    }

    /**
     * 直接写入状态标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setStateIdentifier(long value) {
        this.stateIdentifier = value;
    }

    @Override
    public KongJianTypeEnum getKongJianType() {
        return this.kongJianType;
    }

    /**
     * 写入空间类型并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setKongJianType(KongJianTypeEnum value, GromaWorldContext ctx) {
        if (this.kongJianType == value) {
            return;
        }
        KongJianTypeEnum before = this.kongJianType;
        this.kongJianType = value;
        markDirty(7);
        ctx.onMemberChanged(this, "Ms5JqAyTcykMoBBL0Ea", before, value);
    }

    /**
     * 直接写入空间类型（不发事件；仅用于初始化与对象创建期）
     */
    public void setKongJianType(KongJianTypeEnum value) {
        this.kongJianType = value;
    }

    @Override
    public String getPointYangShi() {
        return this.pointYangShi;
    }

    /**
     * 写入点位样式并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setPointYangShi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.pointYangShi, value)) {
            return;
        }
        String before = this.pointYangShi;
        this.pointYangShi = value;
        markDirty(8);
        ctx.onMemberChanged(this, "0A2vOfTJ8bxd2gV861E", before, value);
    }

    /**
     * 直接写入点位样式（不发事件；仅用于初始化与对象创建期）
     */
    public void setPointYangShi(String value) {
        this.pointYangShi = value;
    }

    @Override
    public String getRouteYangShi() {
        return this.routeYangShi;
    }

    /**
     * 写入路线样式并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setRouteYangShi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.routeYangShi, value)) {
            return;
        }
        String before = this.routeYangShi;
        this.routeYangShi = value;
        markDirty(9);
        ctx.onMemberChanged(this, "OQU2HTLIqukZ3fKeBbY", before, value);
    }

    /**
     * 直接写入路线样式（不发事件；仅用于初始化与对象创建期）
     */
    public void setRouteYangShi(String value) {
        this.routeYangShi = value;
    }

    @Override
    public String getGeoPoint() {
        return this.geoPoint;
    }

    /**
     * 写入地理点位并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGeoPoint(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.geoPoint, value)) {
            return;
        }
        String before = this.geoPoint;
        this.geoPoint = value;
        markDirty(10);
        ctx.onMemberChanged(this, "an9ds74C38JpIzcptZ7", before, value);
    }

    /**
     * 直接写入地理点位（不发事件；仅用于初始化与对象创建期）
     */
    public void setGeoPoint(String value) {
        this.geoPoint = value;
    }

    @Override
    public String getGeoRoute() {
        return this.geoRoute;
    }

    /**
     * 写入地理路线并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGeoRoute(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.geoRoute, value)) {
            return;
        }
        String before = this.geoRoute;
        this.geoRoute = value;
        markDirty(11);
        ctx.onMemberChanged(this, "j9BhcxT5mAJiRegD0Cn", before, value);
    }

    /**
     * 直接写入地理路线（不发事件；仅用于初始化与对象创建期）
     */
    public void setGeoRoute(String value) {
        this.geoRoute = value;
    }

    @Override
    public String getGeoRegion() {
        return this.geoRegion;
    }

    /**
     * 写入地理区域并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGeoRegion(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.geoRegion, value)) {
            return;
        }
        String before = this.geoRegion;
        this.geoRegion = value;
        markDirty(12);
        ctx.onMemberChanged(this, "zCBIei8rHjumb5qUP6u", before, value);
    }

    /**
     * 直接写入地理区域（不发事件；仅用于初始化与对象创建期）
     */
    public void setGeoRegion(String value) {
        this.geoRegion = value;
    }

    @Override
    public String getAreaYangShi() {
        return this.areaYangShi;
    }

    /**
     * 写入区域样式并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAreaYangShi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.areaYangShi, value)) {
            return;
        }
        String before = this.areaYangShi;
        this.areaYangShi = value;
        markDirty(13);
        ctx.onMemberChanged(this, "tan8Obuc9I1Q8gXNYuV", before, value);
    }

    /**
     * 直接写入区域样式（不发事件；仅用于初始化与对象创建期）
     */
    public void setAreaYangShi(String value) {
        this.areaYangShi = value;
    }

    @Override
    public String getBanSuiInfo() {
        return this.banSuiInfo;
    }

    /**
     * 写入伴随信息并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBanSuiInfo(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.banSuiInfo, value)) {
            return;
        }
        String before = this.banSuiInfo;
        this.banSuiInfo = value;
        markDirty(14);
        ctx.onMemberChanged(this, "6WWZK154uNiKjMZlA0t", before, value);
    }

    /**
     * 直接写入伴随信息（不发事件；仅用于初始化与对象创建期）
     */
    public void setBanSuiInfo(String value) {
        this.banSuiInfo = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "FCgWfarYqpDpEdYjG92" -> {
                return this.objectIdentifier;
            }
            case "QCCMQ3OFJmKjUAhlQ6E" -> {
                return this.objectName;
            }
            case "wViTPjkkkjvxdNa5JBK" -> {
                return this.objectType;
            }
            case "SU2usLeox8rlNlTT0nJ" -> {
                return this.zhuTi;
            }
            case "RLyEzAalonpubbmCrUT" -> {
                return this.tuCeng;
            }
            case "djz7Pzlk5kksR4LNypz" -> {
                return this.banJing;
            }
            case "1KQV059FCo7A7N8SuHi" -> {
                return this.stateIdentifier;
            }
            case "Ms5JqAyTcykMoBBL0Ea" -> {
                return this.kongJianType;
            }
            case "0A2vOfTJ8bxd2gV861E" -> {
                return this.pointYangShi;
            }
            case "OQU2HTLIqukZ3fKeBbY" -> {
                return this.routeYangShi;
            }
            case "an9ds74C38JpIzcptZ7" -> {
                return this.geoPoint;
            }
            case "j9BhcxT5mAJiRegD0Cn" -> {
                return this.geoRoute;
            }
            case "zCBIei8rHjumb5qUP6u" -> {
                return this.geoRegion;
            }
            case "tan8Obuc9I1Q8gXNYuV" -> {
                return this.areaYangShi;
            }
            case "6WWZK154uNiKjMZlA0t" -> {
                return this.banSuiInfo;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "FCgWfarYqpDpEdYjG92" -> {
                this.setObjectIdentifier(GromaValues.toText(value), ctx);
            }
            case "QCCMQ3OFJmKjUAhlQ6E" -> {
                this.setObjectName(GromaValues.toText(value), ctx);
            }
            case "wViTPjkkkjvxdNa5JBK" -> {
                this.setObjectType(GromaValues.toText(value), ctx);
            }
            case "SU2usLeox8rlNlTT0nJ" -> {
                this.setZhuTi(GromaValues.toText(value), ctx);
            }
            case "RLyEzAalonpubbmCrUT" -> {
                this.setTuCeng(GromaValues.toText(value), ctx);
            }
            case "djz7Pzlk5kksR4LNypz" -> {
                this.setBanJing(GromaValues.toDouble(value), ctx);
            }
            case "1KQV059FCo7A7N8SuHi" -> {
                this.setStateIdentifier(GromaValues.toLong(value), ctx);
            }
            case "Ms5JqAyTcykMoBBL0Ea" -> {
                this.setKongJianType(value == null ? null : GromaValues.toEnum(KongJianTypeEnum.class, value), ctx);
            }
            case "0A2vOfTJ8bxd2gV861E" -> {
                this.setPointYangShi(GromaValues.toText(value), ctx);
            }
            case "OQU2HTLIqukZ3fKeBbY" -> {
                this.setRouteYangShi(GromaValues.toText(value), ctx);
            }
            case "an9ds74C38JpIzcptZ7" -> {
                this.setGeoPoint(GromaValues.toText(value), ctx);
            }
            case "j9BhcxT5mAJiRegD0Cn" -> {
                this.setGeoRoute(GromaValues.toText(value), ctx);
            }
            case "zCBIei8rHjumb5qUP6u" -> {
                this.setGeoRegion(GromaValues.toText(value), ctx);
            }
            case "tan8Obuc9I1Q8gXNYuV" -> {
                this.setAreaYangShi(GromaValues.toText(value), ctx);
            }
            case "6WWZK154uNiKjMZlA0t" -> {
                this.setBanSuiInfo(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public DiTuZhanShiObjectEntity copy(GromaWorldContext ctx) {
        DiTuZhanShiObjectEntity copy = new DiTuZhanShiObjectEntity(ctx.nextInstanceId("DiTuZhanShiObject"));
        copy.openCreation();
        copy.setObjectIdentifier(this.getObjectIdentifier());
        copy.setObjectName(this.getObjectName());
        copy.setObjectType(this.getObjectType());
        copy.setZhuTi(this.getZhuTi());
        copy.setTuCeng(this.getTuCeng());
        copy.setBanJing(this.getBanJing());
        copy.setStateIdentifier(this.getStateIdentifier());
        copy.setKongJianType(this.getKongJianType());
        copy.setPointYangShi(this.getPointYangShi());
        copy.setRouteYangShi(this.getRouteYangShi());
        copy.setGeoPoint(this.getGeoPoint());
        copy.setGeoRoute(this.getGeoRoute());
        copy.setGeoRegion(this.getGeoRegion());
        copy.setAreaYangShi(this.getAreaYangShi());
        copy.setBanSuiInfo(this.getBanSuiInfo());
        ctx.register(copy);
        return copy;
    }
}
