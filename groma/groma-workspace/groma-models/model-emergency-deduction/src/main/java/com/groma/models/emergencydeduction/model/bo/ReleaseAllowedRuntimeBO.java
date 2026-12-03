package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：放行）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "3c81f8d5776341a2bf5d58248f70dbc2#bo",
        zhName = "放行运行帧",
        kind = "RUNTIME_BO"
)
public final class ReleaseAllowedRuntimeBO {
    /**
     * 局部量（方圆原名：允许离站）
     */
    private boolean departureAllowed = true;

    /**
     * 局部量：允许离站
     */
    public boolean getDepartureAllowed() {
        return this.departureAllowed;
    }

    public void setDepartureAllowed(boolean value) {
        this.departureAllowed = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("departureAllowed", GromaValues.encode(this.departureAllowed));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.departureAllowed = (boolean) GromaValues.decode(state.get("departureAllowed"), ctx);
    }
}
