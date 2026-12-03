package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.enums.ShiJianJiBieEnum;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：列车折返）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "fceae21af0534063b83853dd21192a34#bo",
        zhName = "列车折返运行帧",
        kind = "RUNTIME_BO"
)
public final class TrainReturnBackRuntimeBO2 {
    /**
     * 局部量（方圆原名：事件级别）
     */
    private ShiJianJiBieEnum shiJianJiBie = ShiJianJiBieEnum.PU_TONG;

    /**
     * 局部量：事件级别
     */
    public ShiJianJiBieEnum getShiJianJiBie() {
        return this.shiJianJiBie;
    }

    public void setShiJianJiBie(ShiJianJiBieEnum value) {
        this.shiJianJiBie = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("shiJianJiBie", GromaValues.encode(this.shiJianJiBie));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.shiJianJiBie = state.get("shiJianJiBie") == null ? null : GromaValues.toEnum(ShiJianJiBieEnum.class, state.get("shiJianJiBie"));
    }
}
