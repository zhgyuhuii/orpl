package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroLineEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity;
import java.lang.Boolean;
import java.lang.Double;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：列车进入线路）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "712d0d0c239a41e79b7b4ebbdf98f74a#bo",
        zhName = "列车进入线路运行帧",
        kind = "RUNTIME_BO"
)
public final class TrainJinRuLineRuntimeBO2 {
    /**
     * 局部量（方圆原名：运行关联）
     */
    private LineWithTrainEntity runningRelation2 = null;

    /**
     * 节点输出：指向
     */
    private MetroLineEntity out1;

    /**
     * 节点输出：指向
     */
    private TrainEntity out2;

    /**
     * 节点输出：指向
     */
    private StationYuTrainEntity out3;

    /**
     * 节点输出：赋值
     */
    private Double out4;

    /**
     * 节点输出：赋值
     */
    private Boolean out5;

    /**
     * 节点输出：指向
     */
    private MetroLineEntity out6;

    /**
     * 节点输出：指向
     */
    private LineWithTrainEntity out7;

    /**
     * 局部量：运行关联
     */
    public LineWithTrainEntity getRunningRelation2() {
        return this.runningRelation2;
    }

    public void setRunningRelation2(LineWithTrainEntity value) {
        this.runningRelation2 = value;
    }

    /**
     * 节点输出：指向
     */
    public MetroLineEntity getOut1() {
        return this.out1;
    }

    public void setOut1(MetroLineEntity value) {
        this.out1 = value;
    }

    /**
     * 节点输出：指向
     */
    public TrainEntity getOut2() {
        return this.out2;
    }

    public void setOut2(TrainEntity value) {
        this.out2 = value;
    }

    /**
     * 节点输出：指向
     */
    public StationYuTrainEntity getOut3() {
        return this.out3;
    }

    public void setOut3(StationYuTrainEntity value) {
        this.out3 = value;
    }

    /**
     * 节点输出：赋值
     */
    public Double getOut4() {
        return this.out4;
    }

    public void setOut4(Double value) {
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
     * 节点输出：指向
     */
    public MetroLineEntity getOut6() {
        return this.out6;
    }

    public void setOut6(MetroLineEntity value) {
        this.out6 = value;
    }

    /**
     * 节点输出：指向
     */
    public LineWithTrainEntity getOut7() {
        return this.out7;
    }

    public void setOut7(LineWithTrainEntity value) {
        this.out7 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("runningRelation2", GromaValues.encode(this.runningRelation2));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out3", GromaValues.encode(this.out3));
        state.put("out4", GromaValues.encode(this.out4));
        state.put("out5", GromaValues.encode(this.out5));
        state.put("out6", GromaValues.encode(this.out6));
        state.put("out7", GromaValues.encode(this.out7));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.runningRelation2 = (LineWithTrainEntity) GromaValues.decode(state.get("runningRelation2"), ctx);
        this.out1 = (MetroLineEntity) GromaValues.decode(state.get("out1"), ctx);
        this.out2 = (TrainEntity) GromaValues.decode(state.get("out2"), ctx);
        this.out3 = (StationYuTrainEntity) GromaValues.decode(state.get("out3"), ctx);
        this.out4 = (Double) GromaValues.decode(state.get("out4"), ctx);
        this.out5 = (Boolean) GromaValues.decode(state.get("out5"), ctx);
        this.out6 = (MetroLineEntity) GromaValues.decode(state.get("out6"), ctx);
        this.out7 = (LineWithTrainEntity) GromaValues.decode(state.get("out7"), ctx);
    }
}
