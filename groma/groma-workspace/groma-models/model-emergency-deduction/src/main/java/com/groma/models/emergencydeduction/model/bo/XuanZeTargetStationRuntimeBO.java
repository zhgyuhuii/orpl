package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：选择目标车站）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "8ed96d2ac61e477dab9881b138d3deb4#bo",
        zhName = "选择目标车站运行帧",
        kind = "RUNTIME_BO"
)
public final class XuanZeTargetStationRuntimeBO {
    /**
     * 局部量（方圆原名：选中车站）
     */
    private StationEntity intermediateStation = null;

    /**
     * 局部量：选中车站
     */
    public StationEntity getIntermediateStation() {
        return this.intermediateStation;
    }

    public void setIntermediateStation(StationEntity value) {
        this.intermediateStation = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("intermediateStation", GromaValues.encode(this.intermediateStation));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.intermediateStation = (StationEntity) GromaValues.decode(state.get("intermediateStation"), ctx);
    }
}
