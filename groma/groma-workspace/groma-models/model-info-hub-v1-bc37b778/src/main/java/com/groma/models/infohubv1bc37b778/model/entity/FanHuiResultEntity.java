package com.groma.models.infohubv1bc37b778.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.container.ObservableEntityList;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.api.FanHuiResultReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * 返回结果实体（方圆对象类型原名：返回结果）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>结果信息清单（resultInfoQingDan，LIST）</li>
 * <li>批次号（batchNo，BASE）</li>
 * </ul>
 */
@Schema(
        title = "返回结果",
        description = "方圆对象类型：返回结果"
)
@GromaMeta(
        id = "VjHUqatAazMUEx87JCI",
        zhName = "返回结果",
        kind = "TYPE"
)
public class FanHuiResultEntity extends BaseSimEntity implements FanHuiResultReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("TM1JUXgjXJyJVlCoPLF", "结果信息清单", "resultInfoQingDan", "LIST", "java.util.List<com.groma.models.infohubv1bc37b778.model.entity.ResultInfoQingDanEntity>", ""), new GromaMemberMeta("OXBy7F26VN48An47DWf", "批次号", "batchNo", "BASE", "long", ""));

    /**
     * 结果信息清单（方圆属性成员原名：结果信息清单）
     */
    @Schema(
            title = "结果信息清单",
            description = "结果信息清单",
            example = "[]"
    )
    @GromaMeta(
            id = "TM1JUXgjXJyJVlCoPLF",
            zhName = "结果信息清单",
            kind = "FIELD"
    )
    private List<ResultInfoQingDanEntity> resultInfoQingDan = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 批次号（方圆属性成员原名：批次号）
     */
    @Schema(
            title = "批次号",
            description = "批次号",
            example = "0"
    )
    @GromaMeta(
            id = "OXBy7F26VN48An47DWf",
            zhName = "批次号",
            kind = "FIELD"
    )
    private long batchNo = 0L;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public FanHuiResultEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "FanHuiResult";
    }

    @Override
    public String getTypeZhName() {
        return "返回结果";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public List<ResultInfoQingDanEntity> getResultInfoQingDan() {
        return this.resultInfoQingDan;
    }

    /**
     * 写入结果信息清单并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setResultInfoQingDan(List<ResultInfoQingDanEntity> value, GromaWorldContext ctx) {
        if (this.resultInfoQingDan == value) {
            return;
        }
        List<ResultInfoQingDanEntity> before = this.resultInfoQingDan;
        this.resultInfoQingDan = ObservableEntityList.observed(value, ctx.collectionSink(this, "TM1JUXgjXJyJVlCoPLF"));
        markDirty(0);
        ctx.onMemberChanged(this, "TM1JUXgjXJyJVlCoPLF", before, value);
    }

    /**
     * 直接写入结果信息清单（不发事件；仅用于初始化与对象创建期）
     */
    public void setResultInfoQingDan(List<ResultInfoQingDanEntity> value) {
        this.resultInfoQingDan = value;
    }

    @Override
    public long getBatchNo() {
        return this.batchNo;
    }

    /**
     * 写入批次号并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setBatchNo(long value, GromaWorldContext ctx) {
        if (this.batchNo == value) {
            return;
        }
        long before = this.batchNo;
        this.batchNo = value;
        markDirty(1);
        ctx.onMemberChanged(this, "OXBy7F26VN48An47DWf", before, value);
    }

    /**
     * 直接写入批次号（不发事件；仅用于初始化与对象创建期）
     */
    public void setBatchNo(long value) {
        this.batchNo = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "TM1JUXgjXJyJVlCoPLF" -> {
                return this.resultInfoQingDan;
            }
            case "OXBy7F26VN48An47DWf" -> {
                return this.batchNo;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "TM1JUXgjXJyJVlCoPLF" -> {
                this.setResultInfoQingDan((List<ResultInfoQingDanEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "OXBy7F26VN48An47DWf" -> {
                this.setBatchNo(GromaValues.toLong(value), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public FanHuiResultEntity copy(GromaWorldContext ctx) {
        FanHuiResultEntity copy = new FanHuiResultEntity(ctx.nextInstanceId("FanHuiResult"));
        copy.openCreation();
        copy.setResultInfoQingDan(this.getResultInfoQingDan());
        copy.setBatchNo(this.getBatchNo());
        ctx.register(copy);
        return copy;
    }
}
