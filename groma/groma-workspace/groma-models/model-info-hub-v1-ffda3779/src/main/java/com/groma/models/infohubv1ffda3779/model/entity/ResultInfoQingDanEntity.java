package com.groma.models.infohubv1ffda3779.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.api.ResultInfoQingDanReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 结果信息清单实体（方圆对象类型原名：结果信息清单）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>结果信息（resultInfo，REF）</li>
 * <li>结束原因（endOriginalYin，BASE）</li>
 * </ul>
 */
@Schema(
        title = "结果信息清单",
        description = "方圆对象类型：结果信息清单"
)
@GromaMeta(
        id = "8VTsJAguVa7sOMiOf9S",
        zhName = "结果信息清单",
        kind = "TYPE"
)
public class ResultInfoQingDanEntity extends BaseSimEntity implements ResultInfoQingDanReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("BPPan2He8WpikClQUkk", "结果信息", "resultInfo", "REF", "com.groma.models.infohubv1ffda3779.model.entity.ResultInfoEntity", ""), new GromaMemberMeta("XpfKDvaXw7Kk6FRixXx", "结束原因", "endOriginalYin", "BASE", "java.lang.String", ""));

    /**
     * 结果信息（方圆对象成员原名：结果信息）
     */
    @Schema(
            title = "结果信息",
            description = "结果信息",
            example = "resultInfo_01"
    )
    @GromaMeta(
            id = "BPPan2He8WpikClQUkk",
            zhName = "结果信息",
            kind = "FIELD"
    )
    private ResultInfoEntity resultInfo = null;

    /**
     * 结束原因（方圆属性成员原名：结束原因）
     */
    @Schema(
            title = "结束原因",
            description = "结束原因",
            example = "endOriginalYin"
    )
    @GromaMeta(
            id = "XpfKDvaXw7Kk6FRixXx",
            zhName = "结束原因",
            kind = "FIELD"
    )
    private String endOriginalYin = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ResultInfoQingDanEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ResultInfoQingDan";
    }

    @Override
    public String getTypeZhName() {
        return "结果信息清单";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public ResultInfoEntity getResultInfo() {
        return this.resultInfo;
    }

    /**
     * 写入结果信息并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setResultInfo(ResultInfoEntity value, GromaWorldContext ctx) {
        if (this.resultInfo == value) {
            return;
        }
        ResultInfoEntity before = this.resultInfo;
        this.resultInfo = value;
        markDirty(0);
        ctx.onMemberChanged(this, "BPPan2He8WpikClQUkk", before, value);
    }

    @Override
    public String getEndOriginalYin() {
        return this.endOriginalYin;
    }

    /**
     * 写入结束原因并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setEndOriginalYin(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.endOriginalYin, value)) {
            return;
        }
        String before = this.endOriginalYin;
        this.endOriginalYin = value;
        markDirty(1);
        ctx.onMemberChanged(this, "XpfKDvaXw7Kk6FRixXx", before, value);
    }

    /**
     * 直接写入结束原因（不发事件；仅用于初始化与对象创建期）
     */
    public void setEndOriginalYin(String value) {
        this.endOriginalYin = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "BPPan2He8WpikClQUkk" -> {
                return this.resultInfo;
            }
            case "XpfKDvaXw7Kk6FRixXx" -> {
                return this.endOriginalYin;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "BPPan2He8WpikClQUkk" -> {
                this.setResultInfo((ResultInfoEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "XpfKDvaXw7Kk6FRixXx" -> {
                this.setEndOriginalYin(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ResultInfoQingDanEntity copy(GromaWorldContext ctx) {
        ResultInfoQingDanEntity copy = new ResultInfoQingDanEntity(ctx.nextInstanceId("ResultInfoQingDan"));
        copy.openCreation();
        copy.setResultInfo(this.getResultInfo(), ctx);
        copy.setEndOriginalYin(this.getEndOriginalYin());
        ctx.register(copy);
        return copy;
    }
}
