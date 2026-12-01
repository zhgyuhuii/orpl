package com.groma.models.infohubv1ffda3779.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.JieXiResultFetchCountProcessTask;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：已生成报告）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "908acb92bf5c4bc48429ef2705543934#bo",
        zhName = "已生成报告运行帧",
        kind = "RUNTIME_BO"
)
public final class AlreadyGenerateBaoGaoRuntimeBO {
    /**
     * 子过程句柄：解析结果获取数量
     */
    private JieXiResultFetchCountProcessTask child0;

    /**
     * 子过程句柄：解析结果获取数量
     */
    public JieXiResultFetchCountProcessTask getChild0() {
        return this.child0;
    }

    public void setChild0(JieXiResultFetchCountProcessTask value) {
        this.child0 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("child0", this.child0 == null ? "" : this.child0.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
    }
}
