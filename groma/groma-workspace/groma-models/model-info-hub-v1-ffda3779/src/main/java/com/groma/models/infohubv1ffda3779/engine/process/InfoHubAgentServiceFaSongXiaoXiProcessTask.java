package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.Xhagentfw2Entity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：发送消息（方圆过程原名：发送消息；宿主对象：讯汇agent服务）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "bWzvL4FCsCHoM1uPSvF",
        zhName = "发送消息",
        kind = "PROCESS_TASK"
)
public final class InfoHubAgentServiceFaSongXiaoXiProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：讯汇agent服务）
     */
    private final Xhagentfw2Entity self;

    /**
     * 非空输入形参：请求文字
     */
    private String qingQiuWenZi;

    /**
     * 非空输入形参：会话id
     */
    private String huiHuaId;

    /**
     * 输出形参：工具描述
     */
    private String gongJuMiaoShu;

    /**
     * 输出形参：数据类型
     */
    private String shuJuType;

    /**
     * 输出形参：是否错误
     */
    private boolean error;

    /**
     * 输出形参：请求id
     */
    private String qingQiuId;

    /**
     * 输出形参：内容
     */
    private String content;

    /**
     * 输出形参：批次号
     */
    private long batchNo;

    /**
     * 输出形参：停止原因
     */
    private String stopOriginalYin;

    /**
     * 输出形参：工具使用id
     */
    private String gongJuShiYongId;

    /**
     * 输出形参：工具输入
     */
    private String gongJuShuRu;

    /**
     * 输出形参：工具
     */
    private String gongJu;

    public InfoHubAgentServiceFaSongXiaoXiProcessTask(GromaWorldContext ctx, Xhagentfw2Entity self,
            String qingQiuWenZi, String huiHuaId, String gongJuMiaoShu, String shuJuType,
            boolean error, String qingQiuId, String content, long batchNo, String stopOriginalYin,
            String gongJuShiYongId, String gongJuShuRu, String gongJu) {
        super(ctx, self, "ent:bWzvL4FCsCHoM1uPSvF", "发送消息", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 发送消息");
        this.self = self;
        this.qingQiuWenZi = qingQiuWenZi;
        this.huiHuaId = huiHuaId;
        this.gongJuMiaoShu = gongJuMiaoShu;
        this.shuJuType = shuJuType;
        this.error = error;
        this.qingQiuId = qingQiuId;
        this.content = content;
        this.batchNo = batchNo;
        this.stopOriginalYin = stopOriginalYin;
        this.gongJuShiYongId = gongJuShiYongId;
        this.gongJuShuRu = gongJuShuRu;
        this.gongJu = gongJu;
    }

    private void setQingQiuWenZi(String value) {
        this.qingQiuWenZi = value;
    }

    /**
     * 非空输入形参：请求文字
     */
    public String getQingQiuWenZi() {
        return this.qingQiuWenZi;
    }

    private void setHuiHuaId(String value) {
        this.huiHuaId = value;
    }

    /**
     * 非空输入形参：会话id
     */
    public String getHuiHuaId() {
        return this.huiHuaId;
    }

    private void setGongJuMiaoShu(String value) {
        this.gongJuMiaoShu = value;
    }

    /**
     * 输出形参：工具描述
     */
    public String getGongJuMiaoShu() {
        return this.gongJuMiaoShu;
    }

    private void setShuJuType(String value) {
        this.shuJuType = value;
    }

    /**
     * 输出形参：数据类型
     */
    public String getShuJuType() {
        return this.shuJuType;
    }

    private void setError(boolean value) {
        this.error = value;
    }

    /**
     * 输出形参：是否错误
     */
    public boolean getError() {
        return this.error;
    }

    private void setQingQiuId(String value) {
        this.qingQiuId = value;
    }

    /**
     * 输出形参：请求id
     */
    public String getQingQiuId() {
        return this.qingQiuId;
    }

    private void setContent(String value) {
        this.content = value;
    }

    /**
     * 输出形参：内容
     */
    public String getContent() {
        return this.content;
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

    private void setStopOriginalYin(String value) {
        this.stopOriginalYin = value;
    }

    /**
     * 输出形参：停止原因
     */
    public String getStopOriginalYin() {
        return this.stopOriginalYin;
    }

    private void setGongJuShiYongId(String value) {
        this.gongJuShiYongId = value;
    }

    /**
     * 输出形参：工具使用id
     */
    public String getGongJuShiYongId() {
        return this.gongJuShiYongId;
    }

    private void setGongJuShuRu(String value) {
        this.gongJuShuRu = value;
    }

    /**
     * 输出形参：工具输入
     */
    public String getGongJuShuRu() {
        return this.gongJuShuRu;
    }

    private void setGongJu(String value) {
        this.gongJu = value;
    }

    /**
     * 输出形参：工具
     */
    public String getGongJu() {
        return this.gongJu;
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
        slots.put("qingQiuWenZi", GromaValues.encode(this.qingQiuWenZi));
        slots.put("huiHuaId", GromaValues.encode(this.huiHuaId));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.qingQiuWenZi = GromaValues.toText(slots.get("qingQiuWenZi"));
        this.huiHuaId = GromaValues.toText(slots.get("huiHuaId"));
    }
}
