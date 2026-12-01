package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import java.lang.Boolean;
import java.lang.Double;
import java.lang.Long;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：查找下一站）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "83e884099f1740a2b714d1cf935ea7b9#bo",
        zhName = "查找下一站运行帧",
        kind = "RUNTIME_BO"
)
public final class ChaZhaoXiaYiZhanRuntimeBO {
    /**
     * 局部量（方圆原名：方向系数）
     */
    private long directionFactor = 0L;

    /**
     * 局部量（方圆原名：车站标识）
     */
    private long stationIdentifier = 1L;

    /**
     * 局部量（方圆原名：最近距离）
     */
    private double nearestDistance = 0.0D;

    /**
     * 局部量（方圆原名：候选距离）
     */
    private double candidateDistance = 0.0D;

    /**
     * 节点输出：等于
     */
    private Boolean out0;

    /**
     * 节点输出：赋值
     */
    private Long out1;

    /**
     * 节点输出：赋值
     */
    private Long out2;

    /**
     * 节点输出：大于等于
     */
    private Boolean out3;

    /**
     * 节点输出：大于
     */
    private Boolean out4;

    /**
     * 节点输出：赋值
     */
    private Boolean out5;

    /**
     * 节点输出：赋值
     */
    private Boolean out6;

    /**
     * 节点输出：减
     */
    private Object out7;

    /**
     * 节点输出：乘
     */
    private Object out8;

    /**
     * 节点输出：大于
     */
    private Boolean out10;

    /**
     * 节点输出：赋值
     */
    private Double out11;

    /**
     * 节点输出：等于
     */
    private Boolean out13;

    /**
     * 节点输出：小于
     */
    private Boolean out14;

    /**
     * 局部量：方向系数
     */
    public long getDirectionFactor() {
        return this.directionFactor;
    }

    public void setDirectionFactor(long value) {
        this.directionFactor = value;
    }

    /**
     * 局部量：车站标识
     */
    public long getStationIdentifier() {
        return this.stationIdentifier;
    }

    public void setStationIdentifier(long value) {
        this.stationIdentifier = value;
    }

    /**
     * 局部量：最近距离
     */
    public double getNearestDistance() {
        return this.nearestDistance;
    }

    public void setNearestDistance(double value) {
        this.nearestDistance = value;
    }

    /**
     * 局部量：候选距离
     */
    public double getCandidateDistance() {
        return this.candidateDistance;
    }

    public void setCandidateDistance(double value) {
        this.candidateDistance = value;
    }

    /**
     * 节点输出：等于
     */
    public Boolean getOut0() {
        return this.out0;
    }

    public void setOut0(Boolean value) {
        this.out0 = value;
    }

    /**
     * 节点输出：赋值
     */
    public Long getOut1() {
        return this.out1;
    }

    public void setOut1(Long value) {
        this.out1 = value;
    }

    /**
     * 节点输出：赋值
     */
    public Long getOut2() {
        return this.out2;
    }

    public void setOut2(Long value) {
        this.out2 = value;
    }

    /**
     * 节点输出：大于等于
     */
    public Boolean getOut3() {
        return this.out3;
    }

    public void setOut3(Boolean value) {
        this.out3 = value;
    }

    /**
     * 节点输出：大于
     */
    public Boolean getOut4() {
        return this.out4;
    }

    public void setOut4(Boolean value) {
        this.out4 = value;
    }

    /**
     * 节点输出：赋值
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

    /**
     * 节点输出：减
     */
    public Object getOut7() {
        return this.out7;
    }

    public void setOut7(Object value) {
        this.out7 = value;
    }

    /**
     * 节点输出：乘
     */
    public Object getOut8() {
        return this.out8;
    }

    public void setOut8(Object value) {
        this.out8 = value;
    }

    /**
     * 节点输出：大于
     */
    public Boolean getOut10() {
        return this.out10;
    }

    public void setOut10(Boolean value) {
        this.out10 = value;
    }

    /**
     * 节点输出：赋值
     */
    public Double getOut11() {
        return this.out11;
    }

    public void setOut11(Double value) {
        this.out11 = value;
    }

    /**
     * 节点输出：等于
     */
    public Boolean getOut13() {
        return this.out13;
    }

    public void setOut13(Boolean value) {
        this.out13 = value;
    }

    /**
     * 节点输出：小于
     */
    public Boolean getOut14() {
        return this.out14;
    }

    public void setOut14(Boolean value) {
        this.out14 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("directionFactor", GromaValues.encode(this.directionFactor));
        state.put("stationIdentifier", GromaValues.encode(this.stationIdentifier));
        state.put("nearestDistance", GromaValues.encode(this.nearestDistance));
        state.put("candidateDistance", GromaValues.encode(this.candidateDistance));
        state.put("out0", GromaValues.encode(this.out0));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out3", GromaValues.encode(this.out3));
        state.put("out4", GromaValues.encode(this.out4));
        state.put("out5", GromaValues.encode(this.out5));
        state.put("out6", GromaValues.encode(this.out6));
        state.put("out7", GromaValues.encode(this.out7));
        state.put("out8", GromaValues.encode(this.out8));
        state.put("out10", GromaValues.encode(this.out10));
        state.put("out11", GromaValues.encode(this.out11));
        state.put("out13", GromaValues.encode(this.out13));
        state.put("out14", GromaValues.encode(this.out14));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.directionFactor = (long) GromaValues.decode(state.get("directionFactor"), ctx);
        this.stationIdentifier = (long) GromaValues.decode(state.get("stationIdentifier"), ctx);
        this.nearestDistance = (double) GromaValues.decode(state.get("nearestDistance"), ctx);
        this.candidateDistance = (double) GromaValues.decode(state.get("candidateDistance"), ctx);
        this.out0 = (Boolean) GromaValues.decode(state.get("out0"), ctx);
        this.out1 = (Long) GromaValues.decode(state.get("out1"), ctx);
        this.out2 = (Long) GromaValues.decode(state.get("out2"), ctx);
        this.out3 = (Boolean) GromaValues.decode(state.get("out3"), ctx);
        this.out4 = (Boolean) GromaValues.decode(state.get("out4"), ctx);
        this.out5 = (Boolean) GromaValues.decode(state.get("out5"), ctx);
        this.out6 = (Boolean) GromaValues.decode(state.get("out6"), ctx);
        this.out7 = (Object) GromaValues.decode(state.get("out7"), ctx);
        this.out8 = (Object) GromaValues.decode(state.get("out8"), ctx);
        this.out10 = (Boolean) GromaValues.decode(state.get("out10"), ctx);
        this.out11 = (Double) GromaValues.decode(state.get("out11"), ctx);
        this.out13 = (Boolean) GromaValues.decode(state.get("out13"), ctx);
        this.out14 = (Boolean) GromaValues.decode(state.get("out14"), ctx);
    }
}
