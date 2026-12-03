package com.groma.models.emergencydeduction.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.container.ObservableEntityList;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.api.IShiJianQiangEntity;
import com.groma.models.emergencydeduction.model.entity.api.ShiJianQiangReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * 事件墙实体（方圆对象类型原名：事件墙）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>事件列表（shiJianList，LIST）</li>
 * <li>事件墙信息（shiJianQiangInfo，BASE）</li>
 * </ul>
 * 事件接线（类型设计视图）：
 * <ul>
 * <li>当事件链接 发生【值变化(v)】 时，启动过程「转换JSON」</li>
 * <li>当e04a0fbcd596498d8718a15e1469eca4 发生【对象出现(a)】 时，启动过程「转换JSON」</li>
 * <li>当时间 发生【值变化(v)】 时，启动过程「转换JSON」</li>
 * <li>当事件级别 发生【值变化(v)】 时，启动过程「转换JSON」</li>
 * <li>当事件内容 发生【值变化(v)】 时，启动过程「转换JSON」</li>
 * <li>当事件图片 发生【值变化(v)】 时，启动过程「转换JSON」</li>
 * <li>当W8GfNYyUBXxynzsX7p6 发生【值变化(v)】 时，启动过程「转换JSON」</li>
 * </ul>
 */
@Schema(
        title = "事件墙",
        description = "方圆对象类型：事件墙"
)
@GromaMeta(
        id = "sCLEF7IEHAiLoO0gEq4",
        zhName = "事件墙",
        kind = "TYPE"
)
public class ShiJianQiangEntity extends BaseSimEntity implements ShiJianQiangReadOnly, IShiJianQiangEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("kQGUVyRtJNNkZCKKTSe", "事件列表", "shiJianList", "LIST", "java.util.List<com.groma.models.emergencydeduction.model.entity.ShiJianEntity>", ""), new GromaMemberMeta("K31l4BbbVPTp70URP11", "事件墙信息", "shiJianQiangInfo", "BASE", "java.lang.String", ""));

    /**
     * 事件列表（方圆属性成员原名：事件列表）
     */
    @Schema(
            title = "事件列表",
            description = "事件列表",
            example = "[]"
    )
    @GromaMeta(
            id = "kQGUVyRtJNNkZCKKTSe",
            zhName = "事件列表",
            kind = "FIELD"
    )
    private List<ShiJianEntity> shiJianList = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 事件墙信息（方圆属性成员原名：事件墙信息）
     */
    @Schema(
            title = "事件墙信息",
            description = "事件墙信息",
            example = "shiJianQiangInfo"
    )
    @GromaMeta(
            id = "K31l4BbbVPTp70URP11",
            zhName = "事件墙信息",
            kind = "FIELD"
    )
    private String shiJianQiangInfo = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ShiJianQiangEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ShiJianQiang";
    }

    @Override
    public String getTypeZhName() {
        return "事件墙";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public List<ShiJianEntity> getShiJianList() {
        return this.shiJianList;
    }

    /**
     * 写入事件列表并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShiJianList(List<ShiJianEntity> value, GromaWorldContext ctx) {
        if (this.shiJianList == value) {
            return;
        }
        List<ShiJianEntity> before = this.shiJianList;
        this.shiJianList = ObservableEntityList.observed(value, ctx.collectionSinkWithProxies(this, "kQGUVyRtJNNkZCKKTSe", List.of("2lUpWEmvVKNwLdXIW0y"), List.of("W8GfNYyUBXxynzsX7p6")));
        markDirty(0);
        ctx.onMemberChanged(this, "kQGUVyRtJNNkZCKKTSe", before, value);
    }

    /**
     * 直接写入事件列表（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiJianList(List<ShiJianEntity> value) {
        this.shiJianList = value;
    }

    @Override
    public String getShiJianQiangInfo() {
        return this.shiJianQiangInfo;
    }

    /**
     * 写入事件墙信息并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setShiJianQiangInfo(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.shiJianQiangInfo, value)) {
            return;
        }
        String before = this.shiJianQiangInfo;
        this.shiJianQiangInfo = value;
        markDirty(1);
        ctx.onMemberChanged(this, "K31l4BbbVPTp70URP11", before, value);
    }

    /**
     * 直接写入事件墙信息（不发事件；仅用于初始化与对象创建期）
     */
    public void setShiJianQiangInfo(String value) {
        this.shiJianQiangInfo = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "kQGUVyRtJNNkZCKKTSe" -> {
                return this.shiJianList;
            }
            case "K31l4BbbVPTp70URP11" -> {
                return this.shiJianQiangInfo;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "kQGUVyRtJNNkZCKKTSe" -> {
                this.setShiJianList((List<ShiJianEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "K31l4BbbVPTp70URP11" -> {
                this.setShiJianQiangInfo(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ShiJianQiangEntity copy(GromaWorldContext ctx) {
        ShiJianQiangEntity copy = new ShiJianQiangEntity(ctx.nextInstanceId("ShiJianQiang"));
        copy.openCreation();
        copy.setShiJianList(this.getShiJianList());
        copy.setShiJianQiangInfo(this.getShiJianQiangInfo());
        ctx.register(copy);
        return copy;
    }
}
