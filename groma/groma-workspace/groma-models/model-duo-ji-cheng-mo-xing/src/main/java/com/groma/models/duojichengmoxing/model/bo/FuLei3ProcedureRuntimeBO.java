package com.groma.models.duojichengmoxing.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import java.lang.Long;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：父类3过程）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "8BQ5h9pqILpOMumBTGI#bo",
        zhName = "父类3过程运行帧",
        kind = "RUNTIME_BO"
)
public final class FuLei3ProcedureRuntimeBO {
    /**
     * 局部量（方圆原名：文本1）
     */
    private String text12 = "0";

    /**
     * 局部量（方圆原名：文本2）
     */
    private String text2 = "0";

    /**
     * 局部量（方圆原名：文本3）
     */
    private String text3 = "0";

    /**
     * 局部量（方圆原名：文本4）
     */
    private String text4 = "0";

    /**
     * 局部量（方圆原名：文本5）
     */
    private String text5 = "0";

    /**
     * 节点输出：赋值
     */
    private String out0;

    /**
     * 节点输出：赋值
     */
    private String out1;

    /**
     * 节点输出：赋值
     */
    private String out2;

    /**
     * 节点输出：赋值
     */
    private String out3;

    /**
     * 节点输出：赋值
     */
    private Long out4;

    /**
     * 局部量：文本1
     */
    public String getText12() {
        return this.text12;
    }

    public void setText12(String value) {
        this.text12 = value;
    }

    /**
     * 局部量：文本2
     */
    public String getText2() {
        return this.text2;
    }

    public void setText2(String value) {
        this.text2 = value;
    }

    /**
     * 局部量：文本3
     */
    public String getText3() {
        return this.text3;
    }

    public void setText3(String value) {
        this.text3 = value;
    }

    /**
     * 局部量：文本4
     */
    public String getText4() {
        return this.text4;
    }

    public void setText4(String value) {
        this.text4 = value;
    }

    /**
     * 局部量：文本5
     */
    public String getText5() {
        return this.text5;
    }

    public void setText5(String value) {
        this.text5 = value;
    }

    /**
     * 节点输出：赋值
     */
    public String getOut0() {
        return this.out0;
    }

    public void setOut0(String value) {
        this.out0 = value;
    }

    /**
     * 节点输出：赋值
     */
    public String getOut1() {
        return this.out1;
    }

    public void setOut1(String value) {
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

    /**
     * 节点输出：赋值
     */
    public Long getOut4() {
        return this.out4;
    }

    public void setOut4(Long value) {
        this.out4 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("text12", GromaValues.encode(this.text12));
        state.put("text2", GromaValues.encode(this.text2));
        state.put("text3", GromaValues.encode(this.text3));
        state.put("text4", GromaValues.encode(this.text4));
        state.put("text5", GromaValues.encode(this.text5));
        state.put("out0", GromaValues.encode(this.out0));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        state.put("out3", GromaValues.encode(this.out3));
        state.put("out4", GromaValues.encode(this.out4));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.text12 = state.get("text12") == null ? null : GromaValues.toText(state.get("text12"));
        this.text2 = state.get("text2") == null ? null : GromaValues.toText(state.get("text2"));
        this.text3 = state.get("text3") == null ? null : GromaValues.toText(state.get("text3"));
        this.text4 = state.get("text4") == null ? null : GromaValues.toText(state.get("text4"));
        this.text5 = state.get("text5") == null ? null : GromaValues.toText(state.get("text5"));
        this.out0 = state.get("out0") == null ? null : GromaValues.toText(state.get("out0"));
        this.out1 = state.get("out1") == null ? null : GromaValues.toText(state.get("out1"));
        this.out2 = state.get("out2") == null ? null : GromaValues.toText(state.get("out2"));
        this.out3 = state.get("out3") == null ? null : GromaValues.toText(state.get("out3"));
        this.out4 = (Long) GromaValues.decode(state.get("out4"), ctx);
    }
}
