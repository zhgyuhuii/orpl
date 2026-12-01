package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：整理开始停站播报内容）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "575a88cce3f84667a13ef3a3dad186df#bo",
        zhName = "整理开始停站播报内容运行帧",
        kind = "RUNTIME_BO"
)
public final class ZhengLiStartStoppedAtStationBoBaoContentRuntimeBO {
    /**
     * 节点输出：拼接文本
     */
    private String out0;

    /**
     * 节点输出：拼接文本
     */
    private String out1;

    /**
     * 节点输出：拼接文本
     */
    private String out2;

    /**
     * 节点输出：拼接文本
     */
    public String getOut0() {
        return this.out0;
    }

    public void setOut0(String value) {
        this.out0 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut1() {
        return this.out1;
    }

    public void setOut1(String value) {
        this.out1 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut2() {
        return this.out2;
    }

    public void setOut2(String value) {
        this.out2 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("out0", GromaValues.encode(this.out0));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.out0 = state.get("out0") == null ? null : GromaValues.toText(state.get("out0"));
        this.out1 = state.get("out1") == null ? null : GromaValues.toText(state.get("out1"));
        this.out2 = state.get("out2") == null ? null : GromaValues.toText(state.get("out2"));
    }
}
