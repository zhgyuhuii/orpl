package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.engine.process.TrainZhengLiArriveStationBoBaoContentProcessTask;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.enums.ShiJianJiBieEnum;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：到达站点）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "3ed48efb20304acf861ea69ac4df472f#bo",
        zhName = "到达站点运行帧",
        kind = "RUNTIME_BO"
)
public final class ArrivedTimeRuntimeBO {
    /**
     * 局部量（方圆原名：临时停靠关联）
     */
    private StationWithParkedTrainEntity tempDockingRelation = null;

    /**
     * 局部量（方圆原名：关键）
     */
    private ShiJianJiBieEnum waterway = ShiJianJiBieEnum.GUAN_KEY;

    /**
     * 节点输出：指向
     */
    private StationEntity out1;

    /**
     * 节点输出：指向
     */
    private TrainEntity out2;

    /**
     * 节点输出：指向
     */
    private StationWithParkedTrainEntity out3;

    /**
     * 子过程句柄：整理到达车站播报内容
     */
    private TrainZhengLiArriveStationBoBaoContentProcessTask child4;

    /**
     * 局部量：临时停靠关联
     */
    public StationWithParkedTrainEntity getTempDockingRelation() {
        return this.tempDockingRelation;
    }

    public void setTempDockingRelation(StationWithParkedTrainEntity value) {
        this.tempDockingRelation = value;
    }

    /**
     * 局部量：关键
     */
    public ShiJianJiBieEnum getWaterway() {
        return this.waterway;
    }

    public void setWaterway(ShiJianJiBieEnum value) {
        this.waterway = value;
    }

    /**
     * 节点输出：指向
     */
    public StationEntity getOut1() {
        return this.out1;
    }

    public void setOut1(StationEntity value) {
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
    public StationWithParkedTrainEntity getOut3() {
        return this.out3;
    }

    public void setOut3(StationWithParkedTrainEntity value) {
        this.out3 = value;
    }

    /**
     * 子过程句柄：整理到达车站播报内容
     */
    public TrainZhengLiArriveStationBoBaoContentProcessTask getChild4() {
        return this.child4;
    }

    public void setChild4(TrainZhengLiArriveStationBoBaoContentProcessTask value) {
        this.child4 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("tempDockingRelation", GromaValues.encode(this.tempDockingRelation));
        state.put("waterway", GromaValues.encode(this.waterway));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out3", GromaValues.encode(this.out3));
        state.put("child4", this.child4 == null ? "" : this.child4.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.tempDockingRelation = (StationWithParkedTrainEntity) GromaValues.decode(state.get("tempDockingRelation"), ctx);
        this.waterway = state.get("waterway") == null ? null : GromaValues.toEnum(ShiJianJiBieEnum.class, state.get("waterway"));
        this.out1 = (StationEntity) GromaValues.decode(state.get("out1"), ctx);
        this.out2 = (TrainEntity) GromaValues.decode(state.get("out2"), ctx);
        this.out3 = (StationWithParkedTrainEntity) GromaValues.decode(state.get("out3"), ctx);
    }
}
