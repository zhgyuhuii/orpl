package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainQueDingRunSectionProcessTask;
import com.groma.models.emergencydeductionbe0c4252.engine.process.TrainQueDingXiaYiZhanProcessTask;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：进入区间）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "b5ba1c22ab084b48878a54ca62aa96f4#bo",
        zhName = "进入区间运行帧",
        kind = "RUNTIME_BO"
)
public final class JinRuSectionRuntimeBO {
    /**
     * 局部量（方圆原名：目标车站）
     */
    private StationEntity targetStation = null;

    /**
     * 局部量（方圆原名：本次行驶区间）
     */
    private MetroSectionEntity thisTimeRunSection = null;

    /**
     * 局部量（方圆原名：临时行驶关联）
     */
    private SectionYuTrainEntity tempRunRelation = null;

    /**
     * 子过程句柄：确定下一站
     */
    private TrainQueDingXiaYiZhanProcessTask child0;

    /**
     * 子过程句柄：确定行驶区间
     */
    private TrainQueDingRunSectionProcessTask child1;

    /**
     * 节点输出：指向
     */
    private StationEntity out3;

    /**
     * 节点输出：指向
     */
    private StationEntity out4;

    /**
     * 节点输出：指向
     */
    private TrainEntity out5;

    /**
     * 节点输出：指向
     */
    private MetroSectionEntity out6;

    /**
     * 节点输出：指向
     */
    private SectionYuTrainEntity out7;

    /**
     * 局部量：目标车站
     */
    public StationEntity getTargetStation() {
        return this.targetStation;
    }

    public void setTargetStation(StationEntity value) {
        this.targetStation = value;
    }

    /**
     * 局部量：本次行驶区间
     */
    public MetroSectionEntity getThisTimeRunSection() {
        return this.thisTimeRunSection;
    }

    public void setThisTimeRunSection(MetroSectionEntity value) {
        this.thisTimeRunSection = value;
    }

    /**
     * 局部量：临时行驶关联
     */
    public SectionYuTrainEntity getTempRunRelation() {
        return this.tempRunRelation;
    }

    public void setTempRunRelation(SectionYuTrainEntity value) {
        this.tempRunRelation = value;
    }

    /**
     * 子过程句柄：确定下一站
     */
    public TrainQueDingXiaYiZhanProcessTask getChild0() {
        return this.child0;
    }

    public void setChild0(TrainQueDingXiaYiZhanProcessTask value) {
        this.child0 = value;
    }

    /**
     * 子过程句柄：确定行驶区间
     */
    public TrainQueDingRunSectionProcessTask getChild1() {
        return this.child1;
    }

    public void setChild1(TrainQueDingRunSectionProcessTask value) {
        this.child1 = value;
    }

    /**
     * 节点输出：指向
     */
    public StationEntity getOut3() {
        return this.out3;
    }

    public void setOut3(StationEntity value) {
        this.out3 = value;
    }

    /**
     * 节点输出：指向
     */
    public StationEntity getOut4() {
        return this.out4;
    }

    public void setOut4(StationEntity value) {
        this.out4 = value;
    }

    /**
     * 节点输出：指向
     */
    public TrainEntity getOut5() {
        return this.out5;
    }

    public void setOut5(TrainEntity value) {
        this.out5 = value;
    }

    /**
     * 节点输出：指向
     */
    public MetroSectionEntity getOut6() {
        return this.out6;
    }

    public void setOut6(MetroSectionEntity value) {
        this.out6 = value;
    }

    /**
     * 节点输出：指向
     */
    public SectionYuTrainEntity getOut7() {
        return this.out7;
    }

    public void setOut7(SectionYuTrainEntity value) {
        this.out7 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("targetStation", GromaValues.encode(this.targetStation));
        state.put("thisTimeRunSection", GromaValues.encode(this.thisTimeRunSection));
        state.put("tempRunRelation", GromaValues.encode(this.tempRunRelation));
        state.put("child0", this.child0 == null ? "" : this.child0.getProcessInstanceId());
        state.put("child1", this.child1 == null ? "" : this.child1.getProcessInstanceId());
        state.put("out3", GromaValues.encode(this.out3));
        state.put("out4", GromaValues.encode(this.out4));
        state.put("out5", GromaValues.encode(this.out5));
        state.put("out6", GromaValues.encode(this.out6));
        state.put("out7", GromaValues.encode(this.out7));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.targetStation = (StationEntity) GromaValues.decode(state.get("targetStation"), ctx);
        this.thisTimeRunSection = (MetroSectionEntity) GromaValues.decode(state.get("thisTimeRunSection"), ctx);
        this.tempRunRelation = (SectionYuTrainEntity) GromaValues.decode(state.get("tempRunRelation"), ctx);
        this.out3 = (StationEntity) GromaValues.decode(state.get("out3"), ctx);
        this.out4 = (StationEntity) GromaValues.decode(state.get("out4"), ctx);
        this.out5 = (TrainEntity) GromaValues.decode(state.get("out5"), ctx);
        this.out6 = (MetroSectionEntity) GromaValues.decode(state.get("out6"), ctx);
        this.out7 = (SectionYuTrainEntity) GromaValues.decode(state.get("out7"), ctx);
    }
}
