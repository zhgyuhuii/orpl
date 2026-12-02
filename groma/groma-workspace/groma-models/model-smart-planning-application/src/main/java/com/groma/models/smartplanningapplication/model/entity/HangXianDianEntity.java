package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.HangXianDianReadOnly;
import com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 航线点实体（方圆对象类型原名：航线点；继承自 地图展示对象）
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
 * <li>纬度（latitude，BASE）</li>
 * <li>高度（height，BASE）</li>
 * <li>所属单元标识（suoShuDanYuanIdentifier，BASE）</li>
 * <li>所属航线标识（suoShuHangXianIdentifier，BASE）</li>
 * <li>序号（index，BASE）</li>
 * <li>计划标识（plannedIdentifier，BASE）</li>
 * <li>阵营标识（zhenYingIdentifier，BASE）</li>
 * </ul>
 */
@Schema(
        title = "航线点",
        description = "方圆对象类型：航线点"
)
@GromaMeta(
        id = "8cnxRJYoAqrnZuCsBZ2",
        zhName = "航线点",
        kind = "TYPE"
)
public class HangXianDianEntity extends DiTuZhanShiObjectEntity implements HangXianDianReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("FCgWfarYqpDpEdYjG92", "对象标识", "objectIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("QCCMQ3OFJmKjUAhlQ6E", "对象名称", "objectName", "BASE", "java.lang.String", ""), new GromaMemberMeta("wViTPjkkkjvxdNa5JBK", "对象类型", "objectType", "BASE", "java.lang.String", ""), new GromaMemberMeta("SU2usLeox8rlNlTT0nJ", "主题", "zhuTi", "BASE", "java.lang.String", ""), new GromaMemberMeta("RLyEzAalonpubbmCrUT", "图层", "tuCeng", "BASE", "java.lang.String", ""), new GromaMemberMeta("djz7Pzlk5kksR4LNypz", "半径", "banJing", "BASE", "double", ""), new GromaMemberMeta("1KQV059FCo7A7N8SuHi", "状态标识", "stateIdentifier", "BASE", "long", ""), new GromaMemberMeta("Ms5JqAyTcykMoBBL0Ea", "空间类型", "kongJianType", "ENUM", "com.groma.models.smartplanningapplication.model.enums.KongJianTypeEnum", ""), new GromaMemberMeta("0A2vOfTJ8bxd2gV861E", "点位样式", "pointYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("OQU2HTLIqukZ3fKeBbY", "路线样式", "routeYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("an9ds74C38JpIzcptZ7", "地理点位", "geoPoint", "BASE", "java.lang.String", ""), new GromaMemberMeta("j9BhcxT5mAJiRegD0Cn", "地理路线", "geoRoute", "BASE", "java.lang.String", ""), new GromaMemberMeta("zCBIei8rHjumb5qUP6u", "地理区域", "geoRegion", "BASE", "java.lang.String", ""), new GromaMemberMeta("tan8Obuc9I1Q8gXNYuV", "区域样式", "areaYangShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("6WWZK154uNiKjMZlA0t", "伴随信息", "banSuiInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("GWpyFGdhF1JhYxocGQp", "经度", "longitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("cQ90F2dmWp2ZP6efLd9", "纬度", "latitude", "BASE", "java.lang.String", ""), new GromaMemberMeta("7VWxkQW6oHsOc9kAxWd", "高度", "height", "BASE", "java.lang.String", ""), new GromaMemberMeta("ng1w2Gtk3slsIO9Sdf5", "所属单元标识", "suoShuDanYuanIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("Oyvi198FTspu3ZuWoeT", "所属航线标识", "suoShuHangXianIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("zeIDlz5NfCJkSIi6A9f", "序号", "index", "BASE", "java.lang.String", ""), new GromaMemberMeta("mtz6TPkgFGb0frRQbLA", "计划标识", "plannedIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("BWkQN4MQ4HaLDvGAj4J", "阵营标识", "zhenYingIdentifier", "BASE", "java.lang.String", ""));

    /**
     * 经度（方圆属性成员原名：经度）
     */
    @Schema(
            title = "经度",
            description = "经度",
            example = "longitude"
    )
    @GromaMeta(
            id = "GWpyFGdhF1JhYxocGQp",
            zhName = "经度",
            kind = "FIELD"
    )
    private String longitude = "";

    /**
     * 纬度（方圆属性成员原名：纬度）
     */
    @Schema(
            title = "纬度",
            description = "纬度",
            example = "latitude"
    )
    @GromaMeta(
            id = "cQ90F2dmWp2ZP6efLd9",
            zhName = "纬度",
            kind = "FIELD"
    )
    private String latitude = "";

    /**
     * 高度（方圆属性成员原名：高度）
     */
    @Schema(
            title = "高度",
            description = "高度",
            example = "height"
    )
    @GromaMeta(
            id = "7VWxkQW6oHsOc9kAxWd",
            zhName = "高度",
            kind = "FIELD"
    )
    private String height = "";

    /**
     * 所属单元标识（方圆属性成员原名：所属单元标识）
     */
    @Schema(
            title = "所属单元标识",
            description = "所属单元标识",
            example = "suoShuDanYuanIdentifier"
    )
    @GromaMeta(
            id = "ng1w2Gtk3slsIO9Sdf5",
            zhName = "所属单元标识",
            kind = "FIELD"
    )
    private String suoShuDanYuanIdentifier = "";

    /**
     * 所属航线标识（方圆属性成员原名：所属航线标识）
     */
    @Schema(
            title = "所属航线标识",
            description = "所属航线标识",
            example = "suoShuHangXianIdentifier"
    )
    @GromaMeta(
            id = "Oyvi198FTspu3ZuWoeT",
            zhName = "所属航线标识",
            kind = "FIELD"
    )
    private String suoShuHangXianIdentifier = "";

    /**
     * 序号（方圆属性成员原名：序号）
     */
    @Schema(
            title = "序号",
            description = "序号",
            example = "index"
    )
    @GromaMeta(
            id = "zeIDlz5NfCJkSIi6A9f",
            zhName = "序号",
            kind = "FIELD"
    )
    private String index = "";

    /**
     * 计划标识（方圆属性成员原名：计划标识）
     */
    @Schema(
            title = "计划标识",
            description = "计划标识",
            example = "plannedIdentifier"
    )
    @GromaMeta(
            id = "mtz6TPkgFGb0frRQbLA",
            zhName = "计划标识",
            kind = "FIELD"
    )
    private String plannedIdentifier = "";

    /**
     * 阵营标识（方圆属性成员原名：阵营标识）
     */
    @Schema(
            title = "阵营标识",
            description = "阵营标识",
            example = "zhenYingIdentifier"
    )
    @GromaMeta(
            id = "BWkQN4MQ4HaLDvGAj4J",
            zhName = "阵营标识",
            kind = "FIELD"
    )
    private String zhenYingIdentifier = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public HangXianDianEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "HangXianDian";
    }

    @Override
    public String getTypeZhName() {
        return "航线点";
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
        ctx.onMemberChanged(this, "GWpyFGdhF1JhYxocGQp", before, value);
    }

    /**
     * 直接写入经度（不发事件；仅用于初始化与对象创建期）
     */
    public void setLongitude(String value) {
        this.longitude = value;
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
        markDirty(16);
        ctx.onMemberChanged(this, "cQ90F2dmWp2ZP6efLd9", before, value);
    }

    /**
     * 直接写入纬度（不发事件；仅用于初始化与对象创建期）
     */
    public void setLatitude(String value) {
        this.latitude = value;
    }

    @Override
    public String getHeight() {
        return this.height;
    }

    /**
     * 写入高度并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setHeight(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.height, value)) {
            return;
        }
        String before = this.height;
        this.height = value;
        markDirty(17);
        ctx.onMemberChanged(this, "7VWxkQW6oHsOc9kAxWd", before, value);
    }

    /**
     * 直接写入高度（不发事件；仅用于初始化与对象创建期）
     */
    public void setHeight(String value) {
        this.height = value;
    }

    @Override
    public String getSuoShuDanYuanIdentifier() {
        return this.suoShuDanYuanIdentifier;
    }

    /**
     * 写入所属单元标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuoShuDanYuanIdentifier(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.suoShuDanYuanIdentifier, value)) {
            return;
        }
        String before = this.suoShuDanYuanIdentifier;
        this.suoShuDanYuanIdentifier = value;
        markDirty(18);
        ctx.onMemberChanged(this, "ng1w2Gtk3slsIO9Sdf5", before, value);
    }

    /**
     * 直接写入所属单元标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuDanYuanIdentifier(String value) {
        this.suoShuDanYuanIdentifier = value;
    }

    @Override
    public String getSuoShuHangXianIdentifier() {
        return this.suoShuHangXianIdentifier;
    }

    /**
     * 写入所属航线标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSuoShuHangXianIdentifier(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.suoShuHangXianIdentifier, value)) {
            return;
        }
        String before = this.suoShuHangXianIdentifier;
        this.suoShuHangXianIdentifier = value;
        markDirty(19);
        ctx.onMemberChanged(this, "Oyvi198FTspu3ZuWoeT", before, value);
    }

    /**
     * 直接写入所属航线标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setSuoShuHangXianIdentifier(String value) {
        this.suoShuHangXianIdentifier = value;
    }

    @Override
    public String getIndex() {
        return this.index;
    }

    /**
     * 写入序号并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setIndex(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.index, value)) {
            return;
        }
        String before = this.index;
        this.index = value;
        markDirty(20);
        ctx.onMemberChanged(this, "zeIDlz5NfCJkSIi6A9f", before, value);
    }

    /**
     * 直接写入序号（不发事件；仅用于初始化与对象创建期）
     */
    public void setIndex(String value) {
        this.index = value;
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
        markDirty(21);
        ctx.onMemberChanged(this, "mtz6TPkgFGb0frRQbLA", before, value);
    }

    /**
     * 直接写入计划标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setPlannedIdentifier(String value) {
        this.plannedIdentifier = value;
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
        markDirty(22);
        ctx.onMemberChanged(this, "BWkQN4MQ4HaLDvGAj4J", before, value);
    }

    /**
     * 直接写入阵营标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhenYingIdentifier(String value) {
        this.zhenYingIdentifier = value;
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
            case "GWpyFGdhF1JhYxocGQp" -> {
                return this.longitude;
            }
            case "cQ90F2dmWp2ZP6efLd9" -> {
                return this.latitude;
            }
            case "7VWxkQW6oHsOc9kAxWd" -> {
                return this.height;
            }
            case "ng1w2Gtk3slsIO9Sdf5" -> {
                return this.suoShuDanYuanIdentifier;
            }
            case "Oyvi198FTspu3ZuWoeT" -> {
                return this.suoShuHangXianIdentifier;
            }
            case "zeIDlz5NfCJkSIi6A9f" -> {
                return this.index;
            }
            case "mtz6TPkgFGb0frRQbLA" -> {
                return this.plannedIdentifier;
            }
            case "BWkQN4MQ4HaLDvGAj4J" -> {
                return this.zhenYingIdentifier;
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
            case "GWpyFGdhF1JhYxocGQp" -> {
                this.setLongitude(GromaValues.toText(value), ctx);
            }
            case "cQ90F2dmWp2ZP6efLd9" -> {
                this.setLatitude(GromaValues.toText(value), ctx);
            }
            case "7VWxkQW6oHsOc9kAxWd" -> {
                this.setHeight(GromaValues.toText(value), ctx);
            }
            case "ng1w2Gtk3slsIO9Sdf5" -> {
                this.setSuoShuDanYuanIdentifier(GromaValues.toText(value), ctx);
            }
            case "Oyvi198FTspu3ZuWoeT" -> {
                this.setSuoShuHangXianIdentifier(GromaValues.toText(value), ctx);
            }
            case "zeIDlz5NfCJkSIi6A9f" -> {
                this.setIndex(GromaValues.toText(value), ctx);
            }
            case "mtz6TPkgFGb0frRQbLA" -> {
                this.setPlannedIdentifier(GromaValues.toText(value), ctx);
            }
            case "BWkQN4MQ4HaLDvGAj4J" -> {
                this.setZhenYingIdentifier(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public HangXianDianEntity copy(GromaWorldContext ctx) {
        HangXianDianEntity copy = new HangXianDianEntity(ctx.nextInstanceId("HangXianDian"));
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
        copy.setLatitude(this.getLatitude());
        copy.setHeight(this.getHeight());
        copy.setSuoShuDanYuanIdentifier(this.getSuoShuDanYuanIdentifier());
        copy.setSuoShuHangXianIdentifier(this.getSuoShuHangXianIdentifier());
        copy.setIndex(this.getIndex());
        copy.setPlannedIdentifier(this.getPlannedIdentifier());
        copy.setZhenYingIdentifier(this.getZhenYingIdentifier());
        ctx.register(copy);
        return copy;
    }
}
