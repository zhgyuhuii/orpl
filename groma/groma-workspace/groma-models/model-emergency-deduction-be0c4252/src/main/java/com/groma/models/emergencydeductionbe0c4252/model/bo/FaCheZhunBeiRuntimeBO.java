package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithStationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ZhanDianJiaoSeEnum;
import java.lang.Boolean;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：发车准备）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "94b1a4603f0d42b3a4ac052c23574c08#bo",
        zhName = "发车准备运行帧",
        kind = "RUNTIME_BO"
)
public final class FaCheZhunBeiRuntimeBO {
    /**
     * 局部量（方圆原名：标识）
     */
    private long identifier = 1L;

    /**
     * 局部量（方圆原名：当前线路与车站）
     */
    private LineWithStationEntity currentLineWithStation = null;

    /**
     * 局部量（方圆原名：站点角色1）
     */
    private ZhanDianJiaoSeEnum zhanDianJiaoSe1 = ZhanDianJiaoSeEnum.TERMINAL_STATION;

    /**
     * 节点输出：大于等于
     */
    private Boolean out0;

    /**
     * 节点输出：按标识取元素
     */
    private LineWithStationEntity out1;

    /**
     * 节点输出：是同一实例
     */
    private Boolean out2;

    /**
     * 节点输出：是同一实例
     */
    private Boolean out4;

    /**
     * 节点输出：等于
     */
    private Boolean out5;

    /**
     * 节点输出：赋值
     */
    private Boolean out6;

    /**
     * 局部量：标识
     */
    public long getIdentifier() {
        return this.identifier;
    }

    public void setIdentifier(long value) {
        this.identifier = value;
    }

    /**
     * 局部量：当前线路与车站
     */
    public LineWithStationEntity getCurrentLineWithStation() {
        return this.currentLineWithStation;
    }

    public void setCurrentLineWithStation(LineWithStationEntity value) {
        this.currentLineWithStation = value;
    }

    /**
     * 局部量：站点角色1
     */
    public ZhanDianJiaoSeEnum getZhanDianJiaoSe1() {
        return this.zhanDianJiaoSe1;
    }

    public void setZhanDianJiaoSe1(ZhanDianJiaoSeEnum value) {
        this.zhanDianJiaoSe1 = value;
    }

    /**
     * 节点输出：大于等于
     */
    public Boolean getOut0() {
        return this.out0;
    }

    public void setOut0(Boolean value) {
        this.out0 = value;
    }

    /**
     * 节点输出：按标识取元素
     */
    public LineWithStationEntity getOut1() {
        return this.out1;
    }

    public void setOut1(LineWithStationEntity value) {
        this.out1 = value;
    }

    /**
     * 节点输出：是同一实例
     */
    public Boolean getOut2() {
        return this.out2;
    }

    public void setOut2(Boolean value) {
        this.out2 = value;
    }

    /**
     * 节点输出：是同一实例
     */
    public Boolean getOut4() {
        return this.out4;
    }

    public void setOut4(Boolean value) {
        this.out4 = value;
    }

    /**
     * 节点输出：等于
     */
    public Boolean getOut5() {
        return this.out5;
    }

    public void setOut5(Boolean value) {
        this.out5 = value;
    }

    /**
     * 节点输出：赋值
     */
    public Boolean getOut6() {
        return this.out6;
    }

    public void setOut6(Boolean value) {
        this.out6 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("identifier", GromaValues.encode(this.identifier));
        state.put("currentLineWithStation", GromaValues.encode(this.currentLineWithStation));
        state.put("zhanDianJiaoSe1", GromaValues.encode(this.zhanDianJiaoSe1));
        state.put("out0", GromaValues.encode(this.out0));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out4", GromaValues.encode(this.out4));
        state.put("out5", GromaValues.encode(this.out5));
        state.put("out6", GromaValues.encode(this.out6));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.identifier = (long) GromaValues.decode(state.get("identifier"), ctx);
        this.currentLineWithStation = (LineWithStationEntity) GromaValues.decode(state.get("currentLineWithStation"), ctx);
        this.zhanDianJiaoSe1 = state.get("zhanDianJiaoSe1") == null ? null : GromaValues.toEnum(ZhanDianJiaoSeEnum.class, state.get("zhanDianJiaoSe1"));
        this.out0 = (Boolean) GromaValues.decode(state.get("out0"), ctx);
        this.out1 = (LineWithStationEntity) GromaValues.decode(state.get("out1"), ctx);
        this.out2 = (Boolean) GromaValues.decode(state.get("out2"), ctx);
        this.out4 = (Boolean) GromaValues.decode(state.get("out4"), ctx);
        this.out5 = (Boolean) GromaValues.decode(state.get("out5"), ctx);
        this.out6 = (Boolean) GromaValues.decode(state.get("out6"), ctx);
    }
}
