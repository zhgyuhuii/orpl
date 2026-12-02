package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.ScenarioConfigGenerateAgentEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：过滤数据类型（方圆过程原名：过滤数据类型；宿主对象：想定配置生成智能体）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "269dca64d8b04b2daa6597bf50d478b2",
        zhName = "过滤数据类型",
        kind = "PROCESS_TASK"
)
public final class ScenarioConfigGenerateAgentGuoLvShuJuTypeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：想定配置生成智能体）
     */
    private final ScenarioConfigGenerateAgentEntity self;

    /**
     * 非空输入形参：数据类型
     */
    private String shuJuType;

    /**
     * 输出形参：是否过滤
     */
    private boolean guoLv;

    public ScenarioConfigGenerateAgentGuoLvShuJuTypeProcessTask(GromaWorldContext ctx,
            ScenarioConfigGenerateAgentEntity self, String shuJuType, boolean guoLv) {
        super(ctx, self, "ent:269dca64d8b04b2daa6597bf50d478b2", "过滤数据类型", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 过滤数据类型");
        this.self = self;
        this.shuJuType = shuJuType;
        this.guoLv = guoLv;
    }

    private void setShuJuType(String value) {
        this.shuJuType = value;
    }

    /**
     * 非空输入形参：数据类型
     */
    public String getShuJuType() {
        return this.shuJuType;
    }

    private void setGuoLv(boolean value) {
        this.guoLv = value;
    }

    /**
     * 输出形参：是否过滤
     */
    public boolean getGuoLv() {
        return this.guoLv;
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
        // 以下代码由画布过程代码框转译（中文引用已无损重写为英文访问）
        // --- 编译转译自画布过程代码 (原始行数: 6) ---
        String data = (String) this.shuJuType;
        Boolean result = false;
        if (data.contains("request") || data.contains("result") || data.contains("done")) {
            result = true;
        }
        this.setGuoLv(result);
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
        slots.put("shuJuType", GromaValues.encode(this.shuJuType));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.shuJuType = GromaValues.toText(slots.get("shuJuType"));
    }
}
