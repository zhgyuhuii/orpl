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
 * 过程运行帧（方圆过程原名：积水状态播报）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "980ed12d959847118a7e83b1eb5370b5#bo",
        zhName = "积水状态播报运行帧",
        kind = "RUNTIME_BO"
)
public final class WaterloggingStateBoBaoRuntimeBO {
    /**
     * 局部量（方圆原名：事件级别）
     */
    private ShiJianJiBieEnum shiJianJiBie = ShiJianJiBieEnum.GUAN_KEY;

    /**
     * 节点输出：拼接文本
     */
    private String out0;

    /**
     * 局部量：事件级别
     */
    public ShiJianJiBieEnum getShiJianJiBie() {
        return this.shiJianJiBie;
    }

    public void setShiJianJiBie(ShiJianJiBieEnum value) {
        this.shiJianJiBie = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut0() {
        return this.out0;
    }

    public void setOut0(String value) {
        this.out0 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("shiJianJiBie", GromaValues.encode(this.shiJianJiBie));
        state.put("out0", GromaValues.encode(this.out0));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.shiJianJiBie = state.get("shiJianJiBie") == null ? null : GromaValues.toEnum(ShiJianJiBieEnum.class, state.get("shiJianJiBie"));
        this.out0 = state.get("out0") == null ? null : GromaValues.toText(state.get("out0"));
    }
}
