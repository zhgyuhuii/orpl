package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：解析结果获取数量（方圆过程原名：解析结果获取数量；宿主对象：独立过程）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "c0a7cc15e6a24260bb279d544e828854",
        zhName = "解析结果获取数量",
        kind = "PROCESS_TASK"
)
public final class JieXiResultFetchCountProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 非空输入形参：查询结果
     */
    private String chaXunResult;

    /**
     * 输出形参：数量
     */
    private String count;

    public JieXiResultFetchCountProcessTask(GromaWorldContext ctx, String chaXunResult,
            String count) {
        super(ctx, null, "ent:c0a7cc15e6a24260bb279d544e828854", "解析结果获取数量", TIMING);
        this.chaXunResult = chaXunResult;
        this.count = count;
    }

    private void setChaXunResult(String value) {
        this.chaXunResult = value;
    }

    /**
     * 非空输入形参：查询结果
     */
    public String getChaXunResult() {
        return this.chaXunResult;
    }

    private void setCount(String value) {
        this.count = value;
    }

    /**
     * 输出形参：数量
     */
    public String getCount() {
        return this.count;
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
        // 原始手写代码: "JSONArray arr = JSON.parseArray((String)查询结果.getValue()); JSONArray rows = arr.getJSONObject(0).getJSONArray(\"rows\"); int num = (rows != null && !rows.isEmpty()) ? rows.getJSONObject(0).getIntValue(\"数量\") : 0; 数量.setValue(num);";
        fail("手写代码引用了生成模块类路径上不存在的类型 JSONArray");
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
        slots.put("chaXunResult", GromaValues.encode(this.chaXunResult));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.chaXunResult = GromaValues.toText(slots.get("chaXunResult"));
    }
}
