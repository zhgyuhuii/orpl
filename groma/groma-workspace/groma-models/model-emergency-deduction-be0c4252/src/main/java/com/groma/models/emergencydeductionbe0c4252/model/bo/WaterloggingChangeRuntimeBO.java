package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShiJianJiBieEnum;
import java.lang.Boolean;
import java.lang.Double;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：积水变化）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "a3ae31f2fca0416db515dbbd5359819f#bo",
        zhName = "积水变化运行帧",
        kind = "RUNTIME_BO"
)
public final class WaterloggingChangeRuntimeBO {
    /**
     * 局部量（方圆原名：事件级别）
     */
    private ShiJianJiBieEnum shiJianJiBie = ShiJianJiBieEnum.GUAN_KEY;

    /**
     * 节点输出：加
     */
    private Double out0;

    /**
     * 节点输出：取大
     */
    private Double out1;

    /**
     * 节点输出：除
     */
    private Double out2;

    /**
     * 节点输出：大于
     */
    private Boolean out3;

    /**
     * 节点输出：拼接文本
     */
    private String out6;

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
     * 节点输出：加
     */
    public Double getOut0() {
        return this.out0;
    }

    public void setOut0(Double value) {
        this.out0 = value;
    }

    /**
     * 节点输出：取大
     */
    public Double getOut1() {
        return this.out1;
    }

    public void setOut1(Double value) {
        this.out1 = value;
    }

    /**
     * 节点输出：除
     */
    public Double getOut2() {
        return this.out2;
    }

    public void setOut2(Double value) {
        this.out2 = value;
    }

    /**
     * 节点输出：大于
     */
    public Boolean getOut3() {
        return this.out3;
    }

    public void setOut3(Boolean value) {
        this.out3 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut6() {
        return this.out6;
    }

    public void setOut6(String value) {
        this.out6 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("shiJianJiBie", GromaValues.encode(this.shiJianJiBie));
        state.put("out0", GromaValues.encode(this.out0));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out3", GromaValues.encode(this.out3));
        state.put("out6", GromaValues.encode(this.out6));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.shiJianJiBie = state.get("shiJianJiBie") == null ? null : GromaValues.toEnum(ShiJianJiBieEnum.class, state.get("shiJianJiBie"));
        this.out0 = (Double) GromaValues.decode(state.get("out0"), ctx);
        this.out1 = (Double) GromaValues.decode(state.get("out1"), ctx);
        this.out2 = (Double) GromaValues.decode(state.get("out2"), ctx);
        this.out3 = (Boolean) GromaValues.decode(state.get("out3"), ctx);
        this.out6 = state.get("out6") == null ? null : GromaValues.toText(state.get("out6"));
    }
}
