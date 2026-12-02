package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.WaterSurfaceJianTingDanYuanReadOnly;
import com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 水面舰艇单元实体（方圆对象类型原名：水面舰艇单元；继承自 地图展示对象）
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
 * <li>经度（longitude，BASE）</li>
 * <li>阵营（zhenYing，BASE）</li>
 * <li>类型（type，BASE）</li>
 * <li>数量（count，BASE）</li>
 * <li>所属单元信息（suoShuDanYuanInfo，BASE）</li>
 * <li>名称（name，BASE）</li>
 * <li>纬度（latitude，BASE）</li>
 * <li>实例名称（shiLiName，BASE）</li>
 * </ul>
 */
@Schema(
        title = "水面舰艇单元",
        description = "方圆对象类型：水面舰艇单元"
)
@GromaMeta(
        id = "yYq1PENQIneaP2PifXr",
        zhName = "水面舰艇单元",
        kind = "TYPE"
)
public class WaterSurfaceJianTingDanYuanEntity extends DiTuZhanShiObjectEntity implements WaterSurfaceJianTingDanYuanReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("q9iTon3aiaEjZDLczc4", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("ZUTAOswjDzArHDRRXQi", "阵营", "zhenYing", "BASE", "java.lang.String", ""), new GromaMemberMeta("WGqEkHFcRwED21e7CJa", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("HnAVwQx1DkOKYhbOz4R", "数量", "count", "BASE", "java.lang.String", ""), new GromaMemberMeta("SQ8qcVQBmNOfysSbt2z", "所属单元信息", "suoShuDanYuanInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("TdFx8jEa8AKjVXq8q1m", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("11P9orB5TBcryJCZAHY", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("ee0kxEJ2x3poTCG5ogC", "实例名称", "shiLiName", "BASE", "java.lang.String", ""));

    /**
     * 经度（方圆属性成员原名：经度）
     */
    @Schema(
            title = "经度",
            description = "经度",
            example = "longitude"
    )
    @GromaMeta(
            id = "q9iTon3aiaEjZDLczc4",
            zhName = "经度",
            kind = "FIELD"
    )
    private String longitude = "";

    /**
     * 阵营（方圆属性成员原名：阵营）
     */
    @Schema(
            title = "阵营",
            description = "阵营",
            example = "zhenYing"
    )
    @GromaMeta(
            id = "ZUTAOswjDzArHDRRXQi",
            zhName = "阵营",
            kind = "FIELD"
    )
    private String zhenYing = "";

    /**
     * 类型（方圆属性成员原名：类型）
     */
    @Schema(
            title = "类型",
            description = "类型",
            example = "type"
    )
    @GromaMeta(
            id = "WGqEkHFcRwED21e7CJa",
            zhName = "类型",
            kind = "FIELD"
    )
    private String type = "";

    /**
     * 数量（方圆属性成员原名：数量）
     */
    @Schema(
            title = "数量",
            description = "数量",
            example = "count"
    )
    @GromaMeta(
            id = "HnAVwQx1DkOKYhbOz4R",
            zhName = "数量",
            kind = "FIELD"
    )
    private String count = "";

    /**
     * 所属单元信息（方圆属性成员原名：所属单元信息）
     */
    @Schema(
            title = "所属单元信息",
            description = "所属单元信息",
            example = "suoShuDanYuanInfo"
    )
    @GromaMeta(
            id = "SQ8qcVQBmNOfysSbt2z",
            zhName = "所属单元信息",
            kind = "FIELD"
    )
    private String suoShuDanYuanInfo = "";

    /**
     * 名称（方圆属性成员原名：名称）
     */
    @Schema(
            title = "名称",
            description = "名称",
            example = "name"
    )
    @GromaMeta(
            id = "TdFx8jEa8AKjVXq8q1m",
            zhName = "名称",
            kind = "FIELD"
    )
    private String name = "";

    /**
     * 纬度（方圆属性成员原名：纬度）
     */
    @Schema(
            title = "纬度",
            description = "纬度",
            example = "latitude"
    )
    @GromaMeta(
            id = "11P9orB5TBcryJCZAHY",
            zhName = "纬度",
            kind = "FIELD"
    )
    private String latitude = "";

    /**
     * 实例名称（方圆属性成员原名：实例名称）
     */
    @Schema(
            title = "实例名称",
            description = "实例名称",
            example = "shiLiName"
    )
    @GromaMeta(
            id = "ee0kxEJ2x3poTCG5ogC",
            zhName = "实例名称",
            kind = "FIELD"
    )
    private String shiLiName = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public WaterSurfaceJianTingDanYuanEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "WaterSurfaceJianTingDanYuan";
    }

    @Override
    public String getTypeZhName() {
        return "水面舰艇单元";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getLongitude() {
        return this.longitude;
    }

    /**
     * 写入经度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setLongitude(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.longitude, value)) {
            return;
        }
        String before = this.longitude;
        this.longitude = value;
        markDirty(15);
        ctx.onMemberChanged(this, "q9iTon3aiaEjZDLczc4", before, value);
    }

    /**
     * 直接写入经度（不发事件；仅用于初始化与对象创建期）
     */
    public void setLongitude(String value) {
        this.longitude = value;
    }

    @Override
    public String getZhenYing() {
        return this.zhenYing;
    }

    /**
     * 写入阵营并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhenYing(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.zhenYing, value)) {
            return;
        }
        String before = this.zhenYing;
        this.zhenYing = value;
        markDirty(16);
        ctx.onMemberChanged(this, "ZUTAOswjDzArHDRRXQi", before, value);
    }

    /**
     * 直接写入阵营（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhenYing(String value) {
        this.zhenYing = value;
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
        markDirty(17);
        ctx.onMemberChanged(this, "WGqEkHFcRwED21e7CJa", before, value);
    }

    /**
     * 直接写入类型（不发事件；仅用于初始化与对象创建期）
     */
    public void setType(String value) {
        this.type = value;
    }

    @Override
    public String getCount() {
        return this.count;
    }

    /**
     * 写入数量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCount(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.count, value)) {
            return;
        }
        String before = this.count;
        this.count = value;
        markDirty(18);
        ctx.onMemberChanged(this, "HnAVwQx1DkOKYhbOz4R", before, value);
    }

    /**
     * 直接写入数量（不发事件；仅用于初始化与对象创建期）
     */
    public void setCount(String value) {
        this.count = value;
    }

    @Override
    public String getSuoShuDanYuanInfo() {
        return this.suoShuDanYuanInfo;
    }

    /**
     * 写入所属单元信息并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuoShuDanYuanInfo(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.suoShuDanYuanInfo, value)) {
            return;
        }
        String before = this.suoShuDanYuanInfo;
        this.suoShuDanYuanInfo = value;
        markDirty(19);
        ctx.onMemberChanged(this, "SQ8qcVQBmNOfysSbt2z", before, value);
    }

    /**
     * 直接写入所属单元信息（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuDanYuanInfo(String value) {
        this.suoShuDanYuanInfo = value;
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
        markDirty(20);
        ctx.onMemberChanged(this, "TdFx8jEa8AKjVXq8q1m", before, value);
    }

    /**
     * 直接写入名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setName(String value) {
        this.name = value;
    }

    @Override
    public String getLatitude() {
        return this.latitude;
    }

    /**
     * 写入纬度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setLatitude(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.latitude, value)) {
            return;
        }
        String before = this.latitude;
        this.latitude = value;
        markDirty(21);
        ctx.onMemberChanged(this, "11P9orB5TBcryJCZAHY", before, value);
    }

    /**
     * 直接写入纬度（不发事件；仅用于初始化与对象创建期）
     */
    public void setLatitude(String value) {
        this.latitude = value;
    }

    @Override
    public String getShiLiName() {
        return this.shiLiName;
    }

    /**
     * 写入实例名称并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setShiLiName(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shiLiName, value)) {
            return;
        }
        String before = this.shiLiName;
        this.shiLiName = value;
        markDirty(22);
        ctx.onMemberChanged(this, "ee0kxEJ2x3poTCG5ogC", before, value);
    }

    /**
     * 直接写入实例名称（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiLiName(String value) {
        this.shiLiName = value;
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
            case "q9iTon3aiaEjZDLczc4" -> {
                return this.longitude;
            }
            case "ZUTAOswjDzArHDRRXQi" -> {
                return this.zhenYing;
            }
            case "WGqEkHFcRwED21e7CJa" -> {
                return this.type;
            }
            case "HnAVwQx1DkOKYhbOz4R" -> {
                return this.count;
            }
            case "SQ8qcVQBmNOfysSbt2z" -> {
                return this.suoShuDanYuanInfo;
            }
            case "TdFx8jEa8AKjVXq8q1m" -> {
                return this.name;
            }
            case "11P9orB5TBcryJCZAHY" -> {
                return this.latitude;
            }
            case "ee0kxEJ2x3poTCG5ogC" -> {
                return this.shiLiName;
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
            case "q9iTon3aiaEjZDLczc4" -> {
                this.setLongitude(GromaValues.toText(value), ctx);
            }
            case "ZUTAOswjDzArHDRRXQi" -> {
                this.setZhenYing(GromaValues.toText(value), ctx);
            }
            case "WGqEkHFcRwED21e7CJa" -> {
                this.setType(GromaValues.toText(value), ctx);
            }
            case "HnAVwQx1DkOKYhbOz4R" -> {
                this.setCount(GromaValues.toText(value), ctx);
            }
            case "SQ8qcVQBmNOfysSbt2z" -> {
                this.setSuoShuDanYuanInfo(GromaValues.toText(value), ctx);
            }
            case "TdFx8jEa8AKjVXq8q1m" -> {
                this.setName(GromaValues.toText(value), ctx);
            }
            case "11P9orB5TBcryJCZAHY" -> {
                this.setLatitude(GromaValues.toText(value), ctx);
            }
            case "ee0kxEJ2x3poTCG5ogC" -> {
                this.setShiLiName(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public WaterSurfaceJianTingDanYuanEntity copy(GromaWorldContext ctx) {
        WaterSurfaceJianTingDanYuanEntity copy = new WaterSurfaceJianTingDanYuanEntity(ctx.nextInstanceId("WaterSurfaceJianTingDanYuan"));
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
        copy.setLongitude(this.getLongitude());
        copy.setZhenYing(this.getZhenYing());
        copy.setType(this.getType());
        copy.setCount(this.getCount());
        copy.setSuoShuDanYuanInfo(this.getSuoShuDanYuanInfo());
        copy.setName(this.getName());
        copy.setLatitude(this.getLatitude());
        copy.setShiLiName(this.getShiLiName());
        ctx.register(copy);
        return copy;
    }
}
