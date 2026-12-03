package com.groma.models.computeqiaigoujianmoxing.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.computeqiaigoujianmoxing.model.entity.api.ComputeQiZongHeCeShiReadOnly;
import com.groma.models.computeqiaigoujianmoxing.model.entity.api.IComputeQiZongHeCeShiEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 计算器综合测试实体（方圆对象类型原名：计算器综合测试）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>计算器实例（computeQiShiLi，REF）</li>
 * <li>测试变量（ceShiBianLiang，REF）</li>
 * </ul>
 */
@Schema(
        title = "计算器综合测试",
        description = "方圆对象类型：计算器综合测试"
)
@GromaMeta(
        id = "6ghDhaPWyvThzNYY1vI",
        zhName = "计算器综合测试",
        kind = "TYPE"
)
public class ComputeQiZongHeCeShiEntity extends BaseSimEntity implements ComputeQiZongHeCeShiReadOnly, IComputeQiZongHeCeShiEntity {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("6f74a0a9e0ce4d50995a54d74d8e943a", "计算器实例", "computeQiShiLi", "REF", "com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeEntity", ""), new GromaMemberMeta("c899badc7a2a4bb690329bc92daeb9bf", "测试变量", "ceShiBianLiang", "REF", "com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeRainfallEntity", ""));

    /**
     * 计算器实例（方圆对象成员原名：计算器实例）
     */
    @Schema(
            title = "计算器实例",
            description = "计算器实例",
            example = "computeQiShiLi_01"
    )
    @GromaMeta(
            id = "6f74a0a9e0ce4d50995a54d74d8e943a",
            zhName = "计算器实例",
            kind = "FIELD"
    )
    private ComputeEntity computeQiShiLi = null;

    /**
     * 测试变量（方圆对象成员原名：测试变量）
     */
    @Schema(
            title = "测试变量",
            description = "测试变量",
            example = "ceShiBianLiang_01"
    )
    @GromaMeta(
            id = "c899badc7a2a4bb690329bc92daeb9bf",
            zhName = "测试变量",
            kind = "FIELD"
    )
    private ComputeRainfallEntity ceShiBianLiang = null;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ComputeQiZongHeCeShiEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ComputeQiZongHeCeShi";
    }

    @Override
    public String getTypeZhName() {
        return "计算器综合测试";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public ComputeEntity getComputeQiShiLi() {
        return this.computeQiShiLi;
    }

    /**
     * 写入计算器实例并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setComputeQiShiLi(ComputeEntity value, GromaWorldContext ctx) {
        if (this.computeQiShiLi == value) {
            return;
        }
        ComputeEntity before = this.computeQiShiLi;
        this.computeQiShiLi = value;
        markDirty(0);
        ctx.onMemberChanged(this, "6f74a0a9e0ce4d50995a54d74d8e943a", before, value);
    }

    @Override
    public ComputeRainfallEntity getCeShiBianLiang() {
        return this.ceShiBianLiang;
    }

    /**
     * 写入测试变量并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    @Override
    public void setCeShiBianLiang(ComputeRainfallEntity value, GromaWorldContext ctx) {
        if (this.ceShiBianLiang == value) {
            return;
        }
        ComputeRainfallEntity before = this.ceShiBianLiang;
        this.ceShiBianLiang = value;
        markDirty(1);
        ctx.onMemberChanged(this, "c899badc7a2a4bb690329bc92daeb9bf", before, value);
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "6f74a0a9e0ce4d50995a54d74d8e943a" -> {
                return this.computeQiShiLi;
            }
            case "c899badc7a2a4bb690329bc92daeb9bf" -> {
                return this.ceShiBianLiang;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "6f74a0a9e0ce4d50995a54d74d8e943a" -> {
                this.setComputeQiShiLi((ComputeEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "c899badc7a2a4bb690329bc92daeb9bf" -> {
                this.setCeShiBianLiang((ComputeRainfallEntity) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ComputeQiZongHeCeShiEntity copy(GromaWorldContext ctx) {
        ComputeQiZongHeCeShiEntity copy = new ComputeQiZongHeCeShiEntity(ctx.nextInstanceId("ComputeQiZongHeCeShi"));
        copy.openCreation();
        copy.setComputeQiShiLi(this.getComputeQiShiLi(), ctx);
        copy.setCeShiBianLiang(this.getCeShiBianLiang(), ctx);
        ctx.register(copy);
        return copy;
    }
}
