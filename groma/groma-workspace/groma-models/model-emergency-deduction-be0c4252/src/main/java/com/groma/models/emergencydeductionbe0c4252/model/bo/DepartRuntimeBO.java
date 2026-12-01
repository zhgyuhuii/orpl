package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainZhengLiDepartBoBaoContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShiJianJiBieEnum;
import java.lang.Double;
import java.lang.Long;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：离站）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "db07a139cb484550ae3f3f88d777d8ee#bo",
        zhName = "离站运行帧",
        kind = "RUNTIME_BO"
)
public final class DepartRuntimeBO {
    /**
     * 局部量（方圆原名：普通事件）
     */
    private ShiJianJiBieEnum puTongShiJian = ShiJianJiBieEnum.PU_TONG;

    /**
     * 节点输出：赋值
     */
    private Long out0;

    /**
     * 节点输出：赋值
     */
    private Double out1;

    /**
     * 子过程句柄：整理离站播报内容
     */
    private TrainZhengLiDepartBoBaoContentProcessTask child2;

    /**
     * 局部量：普通事件
     */
    public ShiJianJiBieEnum getPuTongShiJian() {
        return this.puTongShiJian;
    }

    public void setPuTongShiJian(ShiJianJiBieEnum value) {
        this.puTongShiJian = value;
    }

    /**
     * 节点输出：赋值
     */
    public Long getOut0() {
        return this.out0;
    }

    public void setOut0(Long value) {
        this.out0 = value;
    }

    /**
     * 节点输出：赋值
     */
    public Double getOut1() {
        return this.out1;
    }

    public void setOut1(Double value) {
        this.out1 = value;
    }

    /**
     * 子过程句柄：整理离站播报内容
     */
    public TrainZhengLiDepartBoBaoContentProcessTask getChild2() {
        return this.child2;
    }

    public void setChild2(TrainZhengLiDepartBoBaoContentProcessTask value) {
        this.child2 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("puTongShiJian", GromaValues.encode(this.puTongShiJian));
        state.put("out0", GromaValues.encode(this.out0));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("child2", this.child2 == null ? "" : this.child2.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.puTongShiJian = state.get("puTongShiJian") == null ? null : GromaValues.toEnum(ShiJianJiBieEnum.class, state.get("puTongShiJian"));
        this.out0 = (Long) GromaValues.decode(state.get("out0"), ctx);
        this.out1 = (Double) GromaValues.decode(state.get("out1"), ctx);
    }
}
