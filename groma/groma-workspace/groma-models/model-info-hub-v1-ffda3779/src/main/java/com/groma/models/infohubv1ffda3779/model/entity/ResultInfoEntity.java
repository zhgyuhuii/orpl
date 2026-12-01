package com.groma.models.infohubv1ffda3779.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.api.ResultInfoReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 结果信息实体（方圆对象类型原名：结果信息）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>回答内容（huiDaContent，BASE）</li>
 * </ul>
 */
@Schema(
        title = "结果信息",
        description = "方圆对象类型：结果信息"
)
@GromaMeta(
        id = "VP7VAzfjiwNzLgz1avg",
        zhName = "结果信息",
        kind = "TYPE"
)
public class ResultInfoEntity extends BaseSimEntity implements ResultInfoReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("eppKIebfnhVmDLExpoQ", "回答内容", "huiDaContent", "BASE", "java.lang.String", ""));

    /**
     * 回答内容（方圆属性成员原名：回答内容）
     */
    @Schema(
            title = "回答内容",
            description = "回答内容",
            example = "huiDaContent"
    )
    @GromaMeta(
            id = "eppKIebfnhVmDLExpoQ",
            zhName = "回答内容",
            kind = "FIELD"
    )
    private String huiDaContent = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ResultInfoEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ResultInfo";
    }

    @Override
    public String getTypeZhName() {
        return "结果信息";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getHuiDaContent() {
        return this.huiDaContent;
    }

    /**
     * 写入回答内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setHuiDaContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.huiDaContent, value)) {
            return;
        }
        String before = this.huiDaContent;
        this.huiDaContent = value;
        markDirty(0);
        ctx.onMemberChanged(this, "eppKIebfnhVmDLExpoQ", before, value);
    }

    /**
     * 直接写入回答内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setHuiDaContent(String value) {
        this.huiDaContent = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "eppKIebfnhVmDLExpoQ" -> {
                return this.huiDaContent;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "eppKIebfnhVmDLExpoQ" -> {
                this.setHuiDaContent(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ResultInfoEntity copy(GromaWorldContext ctx) {
        ResultInfoEntity copy = new ResultInfoEntity(ctx.nextInstanceId("ResultInfo"));
        copy.openCreation();
        copy.setHuiDaContent(this.getHuiDaContent());
        ctx.register(copy);
        return copy;
    }
}
