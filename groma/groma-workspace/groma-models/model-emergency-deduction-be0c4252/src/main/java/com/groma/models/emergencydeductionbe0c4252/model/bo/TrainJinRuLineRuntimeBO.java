package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainJinRuLineProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShiJianJiBieEnum;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：列车进入线路）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "6cb3e50813844d968e93f7d52bc44d74#bo",
        zhName = "列车进入线路运行帧",
        kind = "RUNTIME_BO"
)
public final class TrainJinRuLineRuntimeBO {
    /**
     * 局部量（方圆原名：起点里程）
     */
    private double startMileage = 0.0D;

    /**
     * 局部量（方圆原名：事件级别）
     */
    private ShiJianJiBieEnum shiJianJiBie = ShiJianJiBieEnum.GUAN_KEY;

    /**
     * 子过程句柄：列车进入线路
     */
    private TrainJinRuLineProcessTask child0;

    /**
     * 子过程句柄：播报内容整理
     */
    private ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiProcessTask child1;

    /**
     * 局部量：起点里程
     */
    public double getStartMileage() {
        return this.startMileage;
    }

    public void setStartMileage(double value) {
        this.startMileage = value;
    }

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
     * 子过程句柄：列车进入线路
     */
    public TrainJinRuLineProcessTask getChild0() {
        return this.child0;
    }

    public void setChild0(TrainJinRuLineProcessTask value) {
        this.child0 = value;
    }

    /**
     * 子过程句柄：播报内容整理
     */
    public ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiProcessTask getChild1(
            ) {
        return this.child1;
    }

    public void setChild1(
            ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiProcessTask value) {
        this.child1 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("startMileage", GromaValues.encode(this.startMileage));
        state.put("shiJianJiBie", GromaValues.encode(this.shiJianJiBie));
        state.put("child0", this.child0 == null ? "" : this.child0.getProcessInstanceId());
        state.put("child1", this.child1 == null ? "" : this.child1.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.startMileage = (double) GromaValues.decode(state.get("startMileage"), ctx);
        this.shiJianJiBie = state.get("shiJianJiBie") == null ? null : GromaValues.toEnum(ShiJianJiBieEnum.class, state.get("shiJianJiBie"));
    }
}
