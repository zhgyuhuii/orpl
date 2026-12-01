package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainJinRuLineProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroLineEntity;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShiJianJiBieEnum;
import java.lang.Boolean;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：列车折返）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "7a33f666b2504f76af78878b07c5f1ba#bo",
        zhName = "列车折返运行帧",
        kind = "RUNTIME_BO"
)
public final class TrainReturnBackRuntimeBO {
    /**
     * 局部量（方圆原名：普通）
     */
    private ShiJianJiBieEnum puTong = ShiJianJiBieEnum.PU_TONG;

    /**
     * 局部量（方圆原名：临时地铁线路）
     */
    private MetroLineEntity tempMetroLine = null;

    /**
     * 局部量（方圆原名：新运行关联）
     */
    private LineWithTrainEntity newRunningRelation = null;

    /**
     * 局部量（方圆原名：关键）
     */
    private ShiJianJiBieEnum guanKey = ShiJianJiBieEnum.GUAN_KEY;

    /**
     * 子过程句柄：整理到达终点站播报内容
     */
    private ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentProcessTask child0;

    /**
     * 节点输出：按标识取元素
     */
    private MetroLineEntity out2;

    /**
     * 节点输出：是同一实例
     */
    private Boolean out3;

    /**
     * 节点输出：按标识取元素
     */
    private MetroLineEntity out4;

    /**
     * 子过程句柄：列车进入线路
     */
    private TrainJinRuLineProcessTask child5;

    /**
     * 节点输出：指向
     */
    private LineWithTrainEntity out6;

    /**
     * 子过程句柄：整理折返播报内容
     */
    private ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentProcessTask child7;

    /**
     * 局部量：普通
     */
    public ShiJianJiBieEnum getPuTong() {
        return this.puTong;
    }

    public void setPuTong(ShiJianJiBieEnum value) {
        this.puTong = value;
    }

    /**
     * 局部量：临时地铁线路
     */
    public MetroLineEntity getTempMetroLine() {
        return this.tempMetroLine;
    }

    public void setTempMetroLine(MetroLineEntity value) {
        this.tempMetroLine = value;
    }

    /**
     * 局部量：新运行关联
     */
    public LineWithTrainEntity getNewRunningRelation() {
        return this.newRunningRelation;
    }

    public void setNewRunningRelation(LineWithTrainEntity value) {
        this.newRunningRelation = value;
    }

    /**
     * 局部量：关键
     */
    public ShiJianJiBieEnum getGuanKey() {
        return this.guanKey;
    }

    public void setGuanKey(ShiJianJiBieEnum value) {
        this.guanKey = value;
    }

    /**
     * 子过程句柄：整理到达终点站播报内容
     */
    public ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentProcessTask getChild0(
            ) {
        return this.child0;
    }

    public void setChild0(
            ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentProcessTask value) {
        this.child0 = value;
    }

    /**
     * 节点输出：按标识取元素
     */
    public MetroLineEntity getOut2() {
        return this.out2;
    }

    public void setOut2(MetroLineEntity value) {
        this.out2 = value;
    }

    /**
     * 节点输出：是同一实例
     */
    public Boolean getOut3() {
        return this.out3;
    }

    public void setOut3(Boolean value) {
        this.out3 = value;
    }

    /**
     * 节点输出：按标识取元素
     */
    public MetroLineEntity getOut4() {
        return this.out4;
    }

    public void setOut4(MetroLineEntity value) {
        this.out4 = value;
    }

    /**
     * 子过程句柄：列车进入线路
     */
    public TrainJinRuLineProcessTask getChild5() {
        return this.child5;
    }

    public void setChild5(TrainJinRuLineProcessTask value) {
        this.child5 = value;
    }

    /**
     * 节点输出：指向
     */
    public LineWithTrainEntity getOut6() {
        return this.out6;
    }

    public void setOut6(LineWithTrainEntity value) {
        this.out6 = value;
    }

    /**
     * 子过程句柄：整理折返播报内容
     */
    public ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentProcessTask getChild7(
            ) {
        return this.child7;
    }

    public void setChild7(
            ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentProcessTask value) {
        this.child7 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("puTong", GromaValues.encode(this.puTong));
        state.put("tempMetroLine", GromaValues.encode(this.tempMetroLine));
        state.put("newRunningRelation", GromaValues.encode(this.newRunningRelation));
        state.put("guanKey", GromaValues.encode(this.guanKey));
        state.put("child0", this.child0 == null ? "" : this.child0.getProcessInstanceId());
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out3", GromaValues.encode(this.out3));
        state.put("out4", GromaValues.encode(this.out4));
        state.put("child5", this.child5 == null ? "" : this.child5.getProcessInstanceId());
        state.put("out6", GromaValues.encode(this.out6));
        state.put("child7", this.child7 == null ? "" : this.child7.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.puTong = state.get("puTong") == null ? null : GromaValues.toEnum(ShiJianJiBieEnum.class, state.get("puTong"));
        this.tempMetroLine = (MetroLineEntity) GromaValues.decode(state.get("tempMetroLine"), ctx);
        this.newRunningRelation = (LineWithTrainEntity) GromaValues.decode(state.get("newRunningRelation"), ctx);
        this.guanKey = state.get("guanKey") == null ? null : GromaValues.toEnum(ShiJianJiBieEnum.class, state.get("guanKey"));
        this.out2 = (MetroLineEntity) GromaValues.decode(state.get("out2"), ctx);
        this.out3 = (Boolean) GromaValues.decode(state.get("out3"), ctx);
        this.out4 = (MetroLineEntity) GromaValues.decode(state.get("out4"), ctx);
        this.out6 = (LineWithTrainEntity) GromaValues.decode(state.get("out6"), ctx);
    }
}
