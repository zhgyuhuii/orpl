package com.groma.models.infohubv1ffda3779.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.WaiWangDaMoXingServiceDaMoXingWenDaProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.ResultInfoQingDanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.WaiWangDaMoXingServiceEntity;
import com.groma.models.infohubv1ffda3779.model.entity.WenTiListEntity;
import java.lang.Boolean;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：执行回答）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "Xl1Y1baM4dWqqn2Co5y#bo",
        zhName = "执行回答运行帧",
        kind = "RUNTIME_BO"
)
public final class ExecuteHuiDaRuntimeBO {
    /**
     * 局部量（方圆原名：外网大模型服务1）
     */
    private WaiWangDaMoXingServiceEntity waiWangDaMoXingService1 = null;

    /**
     * 局部量（方圆原名：问题列表2）
     */
    private List<WenTiListEntity> wenTiList2 = new java.util.ArrayList<>(16);

    /**
     * 局部量（方圆原名：结果信息清单1）
     */
    private List<ResultInfoQingDanEntity> resultInfoQingDan1 = new java.util.ArrayList<>(16);

    /**
     * 局部量（方圆原名：批次号）
     */
    private long batchNo = 0L;

    /**
     * 局部量（方圆原名：结果信息清单2）
     */
    private ResultInfoQingDanEntity resultInfoQingDan2 = null;

    /**
     * 局部量（方圆原名：问题列表1）
     */
    private WenTiListEntity wenTiList1 = null;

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
     * 子过程句柄：大模型问答
     */
    private WaiWangDaMoXingServiceDaMoXingWenDaProcessTask child4;

    /**
     * 节点输出：按标识取元素
     */
    private ResultInfoQingDanEntity out5;

    /**
     * 节点输出：小于
     */
    private Boolean out6;

    /**
     * 节点输出：拼接文本
     */
    private String out7;

    /**
     * 局部量：外网大模型服务1
     */
    public WaiWangDaMoXingServiceEntity getWaiWangDaMoXingService1() {
        return this.waiWangDaMoXingService1;
    }

    public void setWaiWangDaMoXingService1(WaiWangDaMoXingServiceEntity value) {
        this.waiWangDaMoXingService1 = value;
    }

    /**
     * 局部量：问题列表2
     */
    public List<WenTiListEntity> getWenTiList2() {
        return this.wenTiList2;
    }

    public void setWenTiList2(List<WenTiListEntity> value) {
        this.wenTiList2 = value;
    }

    /**
     * 局部量：结果信息清单1
     */
    public List<ResultInfoQingDanEntity> getResultInfoQingDan1() {
        return this.resultInfoQingDan1;
    }

    public void setResultInfoQingDan1(List<ResultInfoQingDanEntity> value) {
        this.resultInfoQingDan1 = value;
    }

    /**
     * 局部量：批次号
     */
    public long getBatchNo() {
        return this.batchNo;
    }

    public void setBatchNo(long value) {
        this.batchNo = value;
    }

    /**
     * 局部量：结果信息清单2
     */
    public ResultInfoQingDanEntity getResultInfoQingDan2() {
        return this.resultInfoQingDan2;
    }

    public void setResultInfoQingDan2(ResultInfoQingDanEntity value) {
        this.resultInfoQingDan2 = value;
    }

    /**
     * 局部量：问题列表1
     */
    public WenTiListEntity getWenTiList1() {
        return this.wenTiList1;
    }

    public void setWenTiList1(WenTiListEntity value) {
        this.wenTiList1 = value;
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
     * 子过程句柄：大模型问答
     */
    public WaiWangDaMoXingServiceDaMoXingWenDaProcessTask getChild4() {
        return this.child4;
    }

    public void setChild4(WaiWangDaMoXingServiceDaMoXingWenDaProcessTask value) {
        this.child4 = value;
    }

    /**
     * 节点输出：按标识取元素
     */
    public ResultInfoQingDanEntity getOut5() {
        return this.out5;
    }

    public void setOut5(ResultInfoQingDanEntity value) {
        this.out5 = value;
    }

    /**
     * 节点输出：小于
     */
    public Boolean getOut6() {
        return this.out6;
    }

    public void setOut6(Boolean value) {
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

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("waiWangDaMoXingService1", GromaValues.encode(this.waiWangDaMoXingService1));
        state.put("wenTiList2", GromaValues.encode(this.wenTiList2));
        state.put("resultInfoQingDan1", GromaValues.encode(this.resultInfoQingDan1));
        state.put("batchNo", GromaValues.encode(this.batchNo));
        state.put("resultInfoQingDan2", GromaValues.encode(this.resultInfoQingDan2));
        state.put("wenTiList1", GromaValues.encode(this.wenTiList1));
        state.put("out0", GromaValues.encode(this.out0));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out2", GromaValues.encode(this.out2));
        state.put("child4", this.child4 == null ? "" : this.child4.getProcessInstanceId());
        state.put("out5", GromaValues.encode(this.out5));
        state.put("out6", GromaValues.encode(this.out6));
        state.put("out7", GromaValues.encode(this.out7));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.waiWangDaMoXingService1 = (WaiWangDaMoXingServiceEntity) GromaValues.decode(state.get("waiWangDaMoXingService1"), ctx);
        this.wenTiList2 = (List<WenTiListEntity>) GromaValues.decode(state.get("wenTiList2"), ctx);
        this.resultInfoQingDan1 = (List<ResultInfoQingDanEntity>) GromaValues.decode(state.get("resultInfoQingDan1"), ctx);
        this.batchNo = (long) GromaValues.decode(state.get("batchNo"), ctx);
        this.resultInfoQingDan2 = (ResultInfoQingDanEntity) GromaValues.decode(state.get("resultInfoQingDan2"), ctx);
        this.wenTiList1 = (WenTiListEntity) GromaValues.decode(state.get("wenTiList1"), ctx);
        this.out0 = state.get("out0") == null ? null : GromaValues.toText(state.get("out0"));
        this.out1 = state.get("out1") == null ? null : GromaValues.toText(state.get("out1"));
        this.out2 = state.get("out2") == null ? null : GromaValues.toText(state.get("out2"));
        this.out5 = (ResultInfoQingDanEntity) GromaValues.decode(state.get("out5"), ctx);
        this.out6 = (Boolean) GromaValues.decode(state.get("out6"), ctx);
        this.out7 = state.get("out7") == null ? null : GromaValues.toText(state.get("out7"));
    }
}
