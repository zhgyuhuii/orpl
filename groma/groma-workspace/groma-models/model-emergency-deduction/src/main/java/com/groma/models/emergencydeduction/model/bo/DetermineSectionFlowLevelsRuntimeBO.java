package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.SectionWithTrainEntity;
import java.lang.Boolean;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：确定行驶区间）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "bd278e90714846c3ae0b62155038aaf4#bo",
        zhName = "确定行驶区间运行帧",
        kind = "RUNTIME_BO"
)
public final class DetermineSectionFlowLevelsRuntimeBO {
    /**
     * 局部量（方圆原名：外层标识）
     */
    private long waiCengIdentifier = 1L;

    /**
     * 局部量（方圆原名：出发站与关联）
     */
    private SectionWithTrainEntity departureStationTwoStation = null;

    /**
     * 局部量（方圆原名：内层标识）
     */
    private long neiCengIdentifier = 1L;

    /**
     * 局部量（方圆原名：目标站关联）
     */
    private SectionWithTrainEntity targetRelatedApplication = null;

    /**
     * 节点输出：大于等于
     */
    private Boolean out0;

    /**
     * 节点输出：按标识取元素
     */
    private SectionWithTrainEntity out1;

    /**
     * 节点输出：是同一实例
     */
    private Boolean out2;

    /**
     * 节点输出：大于等于
     */
    private Boolean out5;

    /**
     * 节点输出：按标识取元素
     */
    private SectionWithTrainEntity out6;

    /**
     * 节点输出：是同一实例
     */
    private Boolean out7;

    /**
     * 节点输出：是同一实例
     */
    private Boolean out8;

    /**
     * 节点输出：与
     */
    private Boolean out9;

    /**
     * 节点输出：指向
     */
    private MetroSectionEntity out11;

    /**
     * 局部量：外层标识
     */
    public long getWaiCengIdentifier() {
        return this.waiCengIdentifier;
    }

    public void setWaiCengIdentifier(long value) {
        this.waiCengIdentifier = value;
    }

    /**
     * 局部量：出发站与关联
     */
    public SectionWithTrainEntity getDepartureStationTwoStation() {
        return this.departureStationTwoStation;
    }

    public void setDepartureStationTwoStation(SectionWithTrainEntity value) {
        this.departureStationTwoStation = value;
    }

    /**
     * 局部量：内层标识
     */
    public long getNeiCengIdentifier() {
        return this.neiCengIdentifier;
    }

    public void setNeiCengIdentifier(long value) {
        this.neiCengIdentifier = value;
    }

    /**
     * 局部量：目标站关联
     */
    public SectionWithTrainEntity getTargetRelatedApplication() {
        return this.targetRelatedApplication;
    }

    public void setTargetRelatedApplication(SectionWithTrainEntity value) {
        this.targetRelatedApplication = value;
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
    public SectionWithTrainEntity getOut1() {
        return this.out1;
    }

    public void setOut1(SectionWithTrainEntity value) {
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
     * 节点输出：大于等于
     */
    public Boolean getOut5() {
        return this.out5;
    }

    public void setOut5(Boolean value) {
        this.out5 = value;
    }

    /**
     * 节点输出：按标识取元素
     */
    public SectionWithTrainEntity getOut6() {
        return this.out6;
    }

    public void setOut6(SectionWithTrainEntity value) {
        this.out6 = value;
    }

    /**
     * 节点输出：是同一实例
     */
    public Boolean getOut7() {
        return this.out7;
    }

    public void setOut7(Boolean value) {
        this.out7 = value;
    }

    /**
     * 节点输出：是同一实例
     */
    public Boolean getOut8() {
        return this.out8;
    }

    public void setOut8(Boolean value) {
        this.out8 = value;
    }

    /**
     * 节点输出：与
     */
    public Boolean getOut9() {
        return this.out9;
    }

    public void setOut9(Boolean value) {
        this.out9 = value;
    }

    /**
     * 节点输出：指向
     */
    public MetroSectionEntity getOut11() {
        return this.out11;
    }

    public void setOut11(MetroSectionEntity value) {
        this.out11 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("waiCengIdentifier", GromaValues.encode(this.waiCengIdentifier));
        state.put("departureStationTwoStation", GromaValues.encode(this.departureStationTwoStation));
        state.put("neiCengIdentifier", GromaValues.encode(this.neiCengIdentifier));
        state.put("targetRelatedApplication", GromaValues.encode(this.targetRelatedApplication));
        state.put("out0", GromaValues.encode(this.out0));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out5", GromaValues.encode(this.out5));
        state.put("out6", GromaValues.encode(this.out6));
        state.put("out7", GromaValues.encode(this.out7));
        state.put("out8", GromaValues.encode(this.out8));
        state.put("out9", GromaValues.encode(this.out9));
        state.put("out11", GromaValues.encode(this.out11));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.waiCengIdentifier = (long) GromaValues.decode(state.get("waiCengIdentifier"), ctx);
        this.departureStationTwoStation = (SectionWithTrainEntity) GromaValues.decode(state.get("departureStationTwoStation"), ctx);
        this.neiCengIdentifier = (long) GromaValues.decode(state.get("neiCengIdentifier"), ctx);
        this.targetRelatedApplication = (SectionWithTrainEntity) GromaValues.decode(state.get("targetRelatedApplication"), ctx);
        this.out0 = (Boolean) GromaValues.decode(state.get("out0"), ctx);
        this.out1 = (SectionWithTrainEntity) GromaValues.decode(state.get("out1"), ctx);
        this.out2 = (Boolean) GromaValues.decode(state.get("out2"), ctx);
        this.out5 = (Boolean) GromaValues.decode(state.get("out5"), ctx);
        this.out6 = (SectionWithTrainEntity) GromaValues.decode(state.get("out6"), ctx);
        this.out7 = (Boolean) GromaValues.decode(state.get("out7"), ctx);
        this.out8 = (Boolean) GromaValues.decode(state.get("out8"), ctx);
        this.out9 = (Boolean) GromaValues.decode(state.get("out9"), ctx);
        this.out11 = (MetroSectionEntity) GromaValues.decode(state.get("out11"), ctx);
    }
}
