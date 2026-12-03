package com.groma.models.emergencydeduction.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：扣车）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "6f6095c3e0fa4b94a0a9b699b95ce0f3#bo",
        zhName = "扣车运行帧",
        kind = "RUNTIME_BO"
)
public final class KouCheRuntimeBO {
    /**
     * 局部量（方圆原名：不允许离站）
     */
    private boolean notDepartureAllowed = false;

    /**
     * 局部量：不允许离站
     */
    public boolean getNotDepartureAllowed() {
        return this.notDepartureAllowed;
    }

    public void setNotDepartureAllowed(boolean value) {
        this.notDepartureAllowed = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("notDepartureAllowed", GromaValues.encode(this.notDepartureAllowed));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.notDepartureAllowed = (boolean) GromaValues.decode(state.get("notDepartureAllowed"), ctx);
    }
}
