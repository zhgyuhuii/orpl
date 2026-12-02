package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.SessionRecordReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 会话记录实体（方圆对象类型原名：会话记录）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>会话标识（huiHuaIdentifier，BASE）</li>
 * <li>提交内容（tiJiaoContent，BASE）</li>
 * <li>会话状态（huiHuaState，BASE）</li>
 * <li>生成过程内容（generateProcedureContent，BASE）</li>
 * <li>生成结果内容（generateResultContent，BASE）</li>
 * <li>错误信息（errorMessage，BASE）</li>
 * </ul>
 */
@Schema(
        title = "会话记录",
        description = "方圆对象类型：会话记录"
)
@GromaMeta(
        id = "c30d6bb0ae134452a4091c039b77d66f",
        zhName = "会话记录",
        kind = "TYPE"
)
public class SessionRecordEntity extends BaseSimEntity implements SessionRecordReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("6db8d39d7dba435db58c30a0efa5d795", "会话标识", "huiHuaIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("35c882f630934184b757c07ee58bf831", "提交内容", "tiJiaoContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("55516bf05e8543f59c5f4015527bc109", "会话状态", "huiHuaState", "BASE", "java.lang.String", ""), new GromaMemberMeta("4c77be6cedca4322a0ce839509947928", "生成过程内容", "generateProcedureContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("331e9f03b5f047b9beb582e0348c7e7e", "生成结果内容", "generateResultContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("54aa4afdd2e34ff5b15fcb0a47ed16e5", "错误信息", "errorMessage", "BASE", "java.lang.String", ""));

    /**
     * 会话标识（方圆属性成员原名：会话标识）
     */
    @Schema(
            title = "会话标识",
            description = "会话标识",
            example = "huiHuaIdentifier"
    )
    @GromaMeta(
            id = "6db8d39d7dba435db58c30a0efa5d795",
            zhName = "会话标识",
            kind = "FIELD"
    )
    private String huiHuaIdentifier = "";

    /**
     * 提交内容（方圆属性成员原名：提交内容）
     */
    @Schema(
            title = "提交内容",
            description = "提交内容",
            example = "tiJiaoContent"
    )
    @GromaMeta(
            id = "35c882f630934184b757c07ee58bf831",
            zhName = "提交内容",
            kind = "FIELD"
    )
    private String tiJiaoContent = "";

    /**
     * 会话状态（方圆属性成员原名：会话状态）
     */
    @Schema(
            title = "会话状态",
            description = "会话状态",
            example = "huiHuaState"
    )
    @GromaMeta(
            id = "55516bf05e8543f59c5f4015527bc109",
            zhName = "会话状态",
            kind = "FIELD"
    )
    private String huiHuaState = "";

    /**
     * 生成过程内容（方圆属性成员原名：生成过程内容）
     */
    @Schema(
            title = "生成过程内容",
            description = "生成过程内容",
            example = "generateProcedureContent"
    )
    @GromaMeta(
            id = "4c77be6cedca4322a0ce839509947928",
            zhName = "生成过程内容",
            kind = "FIELD"
    )
    private String generateProcedureContent = "";

    /**
     * 生成结果内容（方圆属性成员原名：生成结果内容）
     */
    @Schema(
            title = "生成结果内容",
            description = "生成结果内容",
            example = "generateResultContent"
    )
    @GromaMeta(
            id = "331e9f03b5f047b9beb582e0348c7e7e",
            zhName = "生成结果内容",
            kind = "FIELD"
    )
    private String generateResultContent = "";

    /**
     * 错误信息（方圆属性成员原名：错误信息）
     */
    @Schema(
            title = "错误信息",
            description = "错误信息",
            example = "errorMessage"
    )
    @GromaMeta(
            id = "54aa4afdd2e34ff5b15fcb0a47ed16e5",
            zhName = "错误信息",
            kind = "FIELD"
    )
    private String errorMessage = "";

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public SessionRecordEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "SessionRecord";
    }

    @Override
    public String getTypeZhName() {
        return "会话记录";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getHuiHuaIdentifier() {
        return this.huiHuaIdentifier;
    }

    /**
     * 写入会话标识并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setHuiHuaIdentifier(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.huiHuaIdentifier, value)) {
            return;
        }
        String before = this.huiHuaIdentifier;
        this.huiHuaIdentifier = value;
        markDirty(0);
        ctx.onMemberChanged(this, "6db8d39d7dba435db58c30a0efa5d795", before, value);
    }

    /**
     * 直接写入会话标识（不发事件；仅用于初始化与对象创建期）
     */
    public void setHuiHuaIdentifier(String value) {
        this.huiHuaIdentifier = value;
    }

    @Override
    public String getTiJiaoContent() {
        return this.tiJiaoContent;
    }

    /**
     * 写入提交内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setTiJiaoContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.tiJiaoContent, value)) {
            return;
        }
        String before = this.tiJiaoContent;
        this.tiJiaoContent = value;
        markDirty(1);
        ctx.onMemberChanged(this, "35c882f630934184b757c07ee58bf831", before, value);
    }

    /**
     * 直接写入提交内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setTiJiaoContent(String value) {
        this.tiJiaoContent = value;
    }

    @Override
    public String getHuiHuaState() {
        return this.huiHuaState;
    }

    /**
     * 写入会话状态并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setHuiHuaState(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.huiHuaState, value)) {
            return;
        }
        String before = this.huiHuaState;
        this.huiHuaState = value;
        markDirty(2);
        ctx.onMemberChanged(this, "55516bf05e8543f59c5f4015527bc109", before, value);
    }

    /**
     * 直接写入会话状态（不发事件；仅用于初始化与对象创建期）
     */
    public void setHuiHuaState(String value) {
        this.huiHuaState = value;
    }

    @Override
    public String getGenerateProcedureContent() {
        return this.generateProcedureContent;
    }

    /**
     * 写入生成过程内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGenerateProcedureContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.generateProcedureContent, value)) {
            return;
        }
        String before = this.generateProcedureContent;
        this.generateProcedureContent = value;
        markDirty(3);
        ctx.onMemberChanged(this, "4c77be6cedca4322a0ce839509947928", before, value);
    }

    /**
     * 直接写入生成过程内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setGenerateProcedureContent(String value) {
        this.generateProcedureContent = value;
    }

    @Override
    public String getGenerateResultContent() {
        return this.generateResultContent;
    }

    /**
     * 写入生成结果内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGenerateResultContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.generateResultContent, value)) {
            return;
        }
        String before = this.generateResultContent;
        this.generateResultContent = value;
        markDirty(4);
        ctx.onMemberChanged(this, "331e9f03b5f047b9beb582e0348c7e7e", before, value);
    }

    /**
     * 直接写入生成结果内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setGenerateResultContent(String value) {
        this.generateResultContent = value;
    }

    @Override
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * 写入错误信息并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setErrorMessage(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.errorMessage, value)) {
            return;
        }
        String before = this.errorMessage;
        this.errorMessage = value;
        markDirty(5);
        ctx.onMemberChanged(this, "54aa4afdd2e34ff5b15fcb0a47ed16e5", before, value);
    }

    /**
     * 直接写入错误信息（不发事件；仅用于初始化与对象创建期）
     */
    public void setErrorMessage(String value) {
        this.errorMessage = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "6db8d39d7dba435db58c30a0efa5d795" -> {
                return this.huiHuaIdentifier;
            }
            case "35c882f630934184b757c07ee58bf831" -> {
                return this.tiJiaoContent;
            }
            case "55516bf05e8543f59c5f4015527bc109" -> {
                return this.huiHuaState;
            }
            case "4c77be6cedca4322a0ce839509947928" -> {
                return this.generateProcedureContent;
            }
            case "331e9f03b5f047b9beb582e0348c7e7e" -> {
                return this.generateResultContent;
            }
            case "54aa4afdd2e34ff5b15fcb0a47ed16e5" -> {
                return this.errorMessage;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "6db8d39d7dba435db58c30a0efa5d795" -> {
                this.setHuiHuaIdentifier(GromaValues.toText(value), ctx);
            }
            case "35c882f630934184b757c07ee58bf831" -> {
                this.setTiJiaoContent(GromaValues.toText(value), ctx);
            }
            case "55516bf05e8543f59c5f4015527bc109" -> {
                this.setHuiHuaState(GromaValues.toText(value), ctx);
            }
            case "4c77be6cedca4322a0ce839509947928" -> {
                this.setGenerateProcedureContent(GromaValues.toText(value), ctx);
            }
            case "331e9f03b5f047b9beb582e0348c7e7e" -> {
                this.setGenerateResultContent(GromaValues.toText(value), ctx);
            }
            case "54aa4afdd2e34ff5b15fcb0a47ed16e5" -> {
                this.setErrorMessage(GromaValues.toText(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public SessionRecordEntity copy(GromaWorldContext ctx) {
        SessionRecordEntity copy = new SessionRecordEntity(ctx.nextInstanceId("SessionRecord"));
        copy.openCreation();
        copy.setHuiHuaIdentifier(this.getHuiHuaIdentifier());
        copy.setTiJiaoContent(this.getTiJiaoContent());
        copy.setHuiHuaState(this.getHuiHuaState());
        copy.setGenerateProcedureContent(this.getGenerateProcedureContent());
        copy.setGenerateResultContent(this.getGenerateResultContent());
        copy.setErrorMessage(this.getErrorMessage());
        ctx.register(copy);
        return copy;
    }
}
