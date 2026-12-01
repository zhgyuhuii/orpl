package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainZhengLiStartStoppedAtStationBoBaoContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainZhengLiStoppedAtStationEndBoBaoContentProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.GeoPointEntity;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShiJianJiBieEnum;
import java.lang.Boolean;
import java.lang.Long;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：停站）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "b4991ae9864a4b67ba3223b607170e2c#bo",
        zhName = "停站运行帧",
        kind = "RUNTIME_BO"
)
public final class StoppedAtStationRuntimeBO {
    /**
     * 局部量（方圆原名：普通事件）
     */
    private ShiJianJiBieEnum puTongShiJian = ShiJianJiBieEnum.PU_TONG;

    /**
     * 局部量（方圆原名：等待时长）
     */
    private long waitingDuration = 0L;

    /**
     * 局部量（方圆原名：允许离站）
     */
    private boolean departureAllowed = true;

    /**
     * 子过程句柄：整理开始停站播报内容
     */
    private TrainZhengLiStartStoppedAtStationBoBaoContentProcessTask child0;

    /**
     * 节点输出：赋值
     */
    private GeoPointEntity out2;

    /**
     * 节点输出：赋值
     */
    private GeoPointEntity out3;

    /**
     * 节点输出：赋值
     */
    private Long out4;

    /**
     * 节点输出：大于
     */
    private Boolean out5;

    /**
     * 节点输出：赋值
     */
    private Boolean out6;

    /**
     * 子过程句柄：整理停站结束播报内容
     */
    private TrainZhengLiStoppedAtStationEndBoBaoContentProcessTask child8;

    /**
     * 局部量：普通事件
     */
    public ShiJianJiBieEnum getPuTongShiJian() {
        return this.puTongShiJian;
    }

    public void setPuTongShiJian(ShiJianJiBieEnum value) {
        this.puTongShiJian = value;
    }

    /**
     * 局部量：等待时长
     */
    public long getWaitingDuration() {
        return this.waitingDuration;
    }

    public void setWaitingDuration(long value) {
        this.waitingDuration = value;
    }

    /**
     * 局部量：允许离站
     */
    public boolean getDepartureAllowed() {
        return this.departureAllowed;
    }

    public void setDepartureAllowed(boolean value) {
        this.departureAllowed = value;
    }

    /**
     * 子过程句柄：整理开始停站播报内容
     */
    public TrainZhengLiStartStoppedAtStationBoBaoContentProcessTask getChild0() {
        return this.child0;
    }

    public void setChild0(TrainZhengLiStartStoppedAtStationBoBaoContentProcessTask value) {
        this.child0 = value;
    }

    /**
     * 节点输出：赋值
     */
    public GeoPointEntity getOut2() {
        return this.out2;
    }

    public void setOut2(GeoPointEntity value) {
        this.out2 = value;
    }

    /**
     * 节点输出：赋值
     */
    public GeoPointEntity getOut3() {
        return this.out3;
    }

    public void setOut3(GeoPointEntity value) {
        this.out3 = value;
    }

    /**
     * 节点输出：赋值
     */
    public Long getOut4() {
        return this.out4;
    }

    public void setOut4(Long value) {
        this.out4 = value;
    }

    /**
     * 节点输出：大于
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
     * 子过程句柄：整理停站结束播报内容
     */
    public TrainZhengLiStoppedAtStationEndBoBaoContentProcessTask getChild8() {
        return this.child8;
    }

    public void setChild8(TrainZhengLiStoppedAtStationEndBoBaoContentProcessTask value) {
        this.child8 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("puTongShiJian", GromaValues.encode(this.puTongShiJian));
        state.put("waitingDuration", GromaValues.encode(this.waitingDuration));
        state.put("departureAllowed", GromaValues.encode(this.departureAllowed));
        state.put("child0", this.child0 == null ? "" : this.child0.getProcessInstanceId());
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out3", GromaValues.encode(this.out3));
        state.put("out4", GromaValues.encode(this.out4));
        state.put("out5", GromaValues.encode(this.out5));
        state.put("out6", GromaValues.encode(this.out6));
        state.put("child8", this.child8 == null ? "" : this.child8.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.puTongShiJian = state.get("puTongShiJian") == null ? null : GromaValues.toEnum(ShiJianJiBieEnum.class, state.get("puTongShiJian"));
        this.waitingDuration = (long) GromaValues.decode(state.get("waitingDuration"), ctx);
        this.departureAllowed = (boolean) GromaValues.decode(state.get("departureAllowed"), ctx);
        this.out2 = (GeoPointEntity) GromaValues.decode(state.get("out2"), ctx);
        this.out3 = (GeoPointEntity) GromaValues.decode(state.get("out3"), ctx);
        this.out4 = (Long) GromaValues.decode(state.get("out4"), ctx);
        this.out5 = (Boolean) GromaValues.decode(state.get("out5"), ctx);
        this.out6 = (Boolean) GromaValues.decode(state.get("out6"), ctx);
    }
}
