package com.groma.models.infohubv1ffda3779.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.ZhiNengWenDaBaoGaoWenDaProcedureProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.ZhiNengWenDaBaoGaoEntity;
import java.lang.Boolean;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：AI修改报告模板配置）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "472936f4182b4a5cbde7380b7db292b9#bo",
        zhName = "AI修改报告模板配置运行帧",
        kind = "RUNTIME_BO"
)
public final class AiXiuGaiBaoGaoMoBanPeiZhiRuntimeBO {
    /**
     * 局部量（方圆原名：智能问答报告1）
     */
    private ZhiNengWenDaBaoGaoEntity zhiNengWenDaBaoGao1 = null;

    /**
     * 节点输出：等于
     */
    private Boolean out0;

    /**
     * 子过程句柄：问答过程
     */
    private ZhiNengWenDaBaoGaoWenDaProcedureProcessTask child2;

    /**
     * 节点输出：拼接文本
     */
    private String out3;

    /**
     * 节点输出：拼接文本
     */
    private String out4;

    /**
     * 节点输出：拼接文本
     */
    private String out5;

    /**
     * 节点输出：拼接文本
     */
    private String out6;

    /**
     * 节点输出：拼接文本
     */
    private String out7;

    /**
     * 节点输出：拼接文本
     */
    private String out8;

    /**
     * 局部量：智能问答报告1
     */
    public ZhiNengWenDaBaoGaoEntity getZhiNengWenDaBaoGao1() {
        return this.zhiNengWenDaBaoGao1;
    }

    public void setZhiNengWenDaBaoGao1(ZhiNengWenDaBaoGaoEntity value) {
        this.zhiNengWenDaBaoGao1 = value;
    }

    /**
     * 节点输出：等于
     */
    public Boolean getOut0() {
        return this.out0;
    }

    public void setOut0(Boolean value) {
        this.out0 = value;
    }

    /**
     * 子过程句柄：问答过程
     */
    public ZhiNengWenDaBaoGaoWenDaProcedureProcessTask getChild2() {
        return this.child2;
    }

    public void setChild2(ZhiNengWenDaBaoGaoWenDaProcedureProcessTask value) {
        this.child2 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut3() {
        return this.out3;
    }

    public void setOut3(String value) {
        this.out3 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut4() {
        return this.out4;
    }

    public void setOut4(String value) {
        this.out4 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut5() {
        return this.out5;
    }

    public void setOut5(String value) {
        this.out5 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut6() {
        return this.out6;
    }

    public void setOut6(String value) {
        this.out6 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut7() {
        return this.out7;
    }

    public void setOut7(String value) {
        this.out7 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut8() {
        return this.out8;
    }

    public void setOut8(String value) {
        this.out8 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("zhiNengWenDaBaoGao1", GromaValues.encode(this.zhiNengWenDaBaoGao1));
        state.put("out0", GromaValues.encode(this.out0));
        state.put("child2", this.child2 == null ? "" : this.child2.getProcessInstanceId());
        state.put("out3", GromaValues.encode(this.out3));
        state.put("out4", GromaValues.encode(this.out4));
        state.put("out5", GromaValues.encode(this.out5));
        state.put("out6", GromaValues.encode(this.out6));
        state.put("out7", GromaValues.encode(this.out7));
        state.put("out8", GromaValues.encode(this.out8));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.zhiNengWenDaBaoGao1 = (ZhiNengWenDaBaoGaoEntity) GromaValues.decode(state.get("zhiNengWenDaBaoGao1"), ctx);
        this.out0 = (Boolean) GromaValues.decode(state.get("out0"), ctx);
        this.out3 = state.get("out3") == null ? null : GromaValues.toText(state.get("out3"));
        this.out4 = state.get("out4") == null ? null : GromaValues.toText(state.get("out4"));
        this.out5 = state.get("out5") == null ? null : GromaValues.toText(state.get("out5"));
        this.out6 = state.get("out6") == null ? null : GromaValues.toText(state.get("out6"));
        this.out7 = state.get("out7") == null ? null : GromaValues.toText(state.get("out7"));
        this.out8 = state.get("out8") == null ? null : GromaValues.toText(state.get("out8"));
    }
}
