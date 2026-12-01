package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：选择目标区间）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "82ff79e0d8d24c82b25936a5ed9a64fd#bo",
        zhName = "选择目标区间运行帧",
        kind = "RUNTIME_BO"
)
public final class XuanZeTargetSectionRuntimeBO {
    /**
     * 节点输出：按标识取元素
     */
    private MetroSectionEntity out1;

    /**
     * 节点输出：按标识取元素
     */
    public MetroSectionEntity getOut1() {
        return this.out1;
    }

    public void setOut1(MetroSectionEntity value) {
        this.out1 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("out1", GromaValues.encode(this.out1));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.out1 = (MetroSectionEntity) GromaValues.decode(state.get("out1"), ctx);
    }
}
