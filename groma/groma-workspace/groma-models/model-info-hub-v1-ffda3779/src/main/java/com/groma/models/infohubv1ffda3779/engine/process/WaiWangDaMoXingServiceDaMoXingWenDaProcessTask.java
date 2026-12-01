package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.ResultInfoQingDanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.WaiWangDaMoXingServiceEntity;
import com.groma.models.infohubv1ffda3779.model.entity.WenTiListEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 耗时过程状态机：大模型问答（方圆过程原名：大模型问答；宿主对象：外网大模型服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "gzjhBwbg80OOwIjFPWt",
        zhName = "大模型问答",
        kind = "PROCESS_TASK"
)
public final class WaiWangDaMoXingServiceDaMoXingWenDaProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "FIXED", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：外网大模型服务）
     */
    private final WaiWangDaMoXingServiceEntity self;

    /**
     * 非空输入形参：使用模型
     */
    private String shiYongMoXing;

    /**
     * 输出形参：批次号
     */
    private long batchNo;

    /**
     * 非空输入形参：使用流返回数据
     */
    private String shiYongLiuFanHuiShuJu;

    /**
     * 非空输入形参：问题列表
     */
    private List<WenTiListEntity> wenTiList;

    /**
     * 输出形参：结果信息清单
     */
    private List<ResultInfoQingDanEntity> resultInfoQingDan;

    public WaiWangDaMoXingServiceDaMoXingWenDaProcessTask(GromaWorldContext ctx,
            WaiWangDaMoXingServiceEntity self, String shiYongMoXing, long batchNo,
            String shiYongLiuFanHuiShuJu, List<WenTiListEntity> wenTiList,
            List<ResultInfoQingDanEntity> resultInfoQingDan) {
        super(ctx, self, "ent:gzjhBwbg80OOwIjFPWt", "大模型问答", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 大模型问答");
        this.self = self;
        this.shiYongMoXing = shiYongMoXing;
        this.batchNo = batchNo;
        this.shiYongLiuFanHuiShuJu = shiYongLiuFanHuiShuJu;
        this.wenTiList = wenTiList;
        this.resultInfoQingDan = resultInfoQingDan;
    }

    private void setShiYongMoXing(String value) {
        this.shiYongMoXing = value;
    }

    /**
     * 非空输入形参：使用模型
     */
    public String getShiYongMoXing() {
        return this.shiYongMoXing;
    }

    private void setBatchNo(long value) {
        this.batchNo = value;
    }

    /**
     * 输出形参：批次号
     */
    public long getBatchNo() {
        return this.batchNo;
    }

    private void setShiYongLiuFanHuiShuJu(String value) {
        this.shiYongLiuFanHuiShuJu = value;
    }

    /**
     * 非空输入形参：使用流返回数据
     */
    public String getShiYongLiuFanHuiShuJu() {
        return this.shiYongLiuFanHuiShuJu;
    }

    private void setWenTiList(List<WenTiListEntity> value) {
        this.wenTiList = value;
    }

    /**
     * 非空输入形参：问题列表
     */
    public List<WenTiListEntity> getWenTiList() {
        return this.wenTiList;
    }

    private void setResultInfoQingDan(List<ResultInfoQingDanEntity> value) {
        this.resultInfoQingDan = value;
    }

    /**
     * 输出形参：结果信息清单
     */
    public List<ResultInfoQingDanEntity> getResultInfoQingDan() {
        return this.resultInfoQingDan;
    }

    @Override
    protected boolean hasFlow() {
        return false;
    }

    @Override
    protected int[] entryNodes() {
        return new int[0];
    }

    @Override
    protected void execLeafBody() {
    }

    @Override
    protected boolean execNode(int pc) {
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        if (pc == -1) return;
    }

    @Override
    protected boolean canStart() {
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("shiYongMoXing", GromaValues.encode(this.shiYongMoXing));
        slots.put("shiYongLiuFanHuiShuJu", GromaValues.encode(this.shiYongLiuFanHuiShuJu));
        slots.put("wenTiList", GromaValues.encode(this.wenTiList));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.shiYongMoXing = GromaValues.toText(slots.get("shiYongMoXing"));
        this.shiYongLiuFanHuiShuJu = GromaValues.toText(slots.get("shiYongLiuFanHuiShuJu"));
        this.wenTiList = (List<WenTiListEntity>) GromaValues.decode(slots.get("wenTiList"), ctx);
    }
}
