package com.groma.models.infohubv1bc37b778.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：启用或者停用事件推送规则）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "04ee905fb760445db7b2f79b7b28f9bf#bo",
        zhName = "启用或者停用事件推送规则运行帧",
        kind = "RUNTIME_BO"
)
public final class QiYongHuoZheTingYongShiJianTuiSongGuiZeRuntimeBO {
    /**
     * 节点输出：拼接文本
     */
    private String out0;

    /**
     * 节点输出：拼接文本
     */
    public String getOut0() {
        return this.out0;
    }

    public void setOut0(String value) {
        this.out0 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("out0", GromaValues.encode(this.out0));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.out0 = state.get("out0") == null ? null : GromaValues.toText(state.get("out0"));
    }
}
