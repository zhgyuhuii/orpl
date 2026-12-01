package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianEntity;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShiJianJiBieEnum;
import java.lang.Long;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：关键事件记录）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "1c1a893344694c1fb4b0137ba913c8e1#bo",
        zhName = "关键事件记录运行帧",
        kind = "RUNTIME_BO"
)
public final class GuanKeyShiJianRecordRuntimeBO {
    /**
     * 局部量（方圆原名：新事件）
     */
    private ShiJianEntity newShiJian = null;

    /**
     * 节点输出：赋值
     */
    private String out1;

    /**
     * 节点输出：赋值
     */
    private ShiJianJiBieEnum out2;

    /**
     * 节点输出：赋值
     */
    private Long out3;

    /**
     * 局部量：新事件
     */
    public ShiJianEntity getNewShiJian() {
        return this.newShiJian;
    }

    public void setNewShiJian(ShiJianEntity value) {
        this.newShiJian = value;
    }

    /**
     * 节点输出：赋值
     */
    public String getOut1() {
        return this.out1;
    }

    public void setOut1(String value) {
        this.out1 = value;
    }

    /**
     * 节点输出：赋值
     */
    public ShiJianJiBieEnum getOut2() {
        return this.out2;
    }

    public void setOut2(ShiJianJiBieEnum value) {
        this.out2 = value;
    }

    /**
     * 节点输出：赋值
     */
    public Long getOut3() {
        return this.out3;
    }

    public void setOut3(Long value) {
        this.out3 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("newShiJian", GromaValues.encode(this.newShiJian));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out3", GromaValues.encode(this.out3));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.newShiJian = (ShiJianEntity) GromaValues.decode(state.get("newShiJian"), ctx);
        this.out1 = state.get("out1") == null ? null : GromaValues.toText(state.get("out1"));
        this.out2 = state.get("out2") == null ? null : GromaValues.toEnum(ShiJianJiBieEnum.class, state.get("out2"));
        this.out3 = (Long) GromaValues.decode(state.get("out3"), ctx);
    }
}
