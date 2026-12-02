package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：创建会话记录）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "97168cec377e44a09bb3a13402c8e441#bo",
        zhName = "创建会话记录运行帧",
        kind = "RUNTIME_BO"
)
public final class CreateSessionRecordRuntimeBO {
    /**
     * 节点输出：获取唯一标识
     */
    private Object out1;

    /**
     * 节点输出：赋值
     */
    private String out2;

    /**
     * 节点输出：赋值
     */
    private String out3;

    /**
     * 节点输出：获取唯一标识
     */
    public Object getOut1() {
        return this.out1;
    }

    public void setOut1(Object value) {
        this.out1 = value;
    }

    /**
     * 节点输出：赋值
     */
    public String getOut2() {
        return this.out2;
    }

    public void setOut2(String value) {
        this.out2 = value;
    }

    /**
     * 节点输出：赋值
     */
    public String getOut3() {
        return this.out3;
    }

    public void setOut3(String value) {
        this.out3 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out3", GromaValues.encode(this.out3));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.out1 = (Object) GromaValues.decode(state.get("out1"), ctx);
        this.out2 = state.get("out2") == null ? null : GromaValues.toText(state.get("out2"));
        this.out3 = state.get("out3") == null ? null : GromaValues.toText(state.get("out3"));
    }
}
