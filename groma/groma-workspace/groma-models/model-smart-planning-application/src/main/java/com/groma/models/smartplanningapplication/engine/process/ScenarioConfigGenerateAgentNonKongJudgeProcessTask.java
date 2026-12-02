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
 * 瞬时过程状态机：非空判断（方圆过程原名：非空判断；宿主对象：想定配置生成智能体）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "bd5cff1ad4844665baacf62e59c5d4b4",
        zhName = "非空判断",
        kind = "PROCESS_TASK"
)
public final class ScenarioConfigGenerateAgentNonKongJudgeProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：想定配置生成智能体）
     */
    private final ScenarioConfigGenerateAgentEntity self;

    /**
     * 非空输入形参：文本值
     */
    private String textValue;

    /**
     * 输出形参：判断结果
     */
    private boolean judgeResult;

    public ScenarioConfigGenerateAgentNonKongJudgeProcessTask(GromaWorldContext ctx,
            ScenarioConfigGenerateAgentEntity self, String textValue, boolean judgeResult) {
        super(ctx, self, "ent:bd5cff1ad4844665baacf62e59c5d4b4", "非空判断", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 非空判断");
        this.self = self;
        this.textValue = textValue;
        this.judgeResult = judgeResult;
    }

    private void setTextValue(String value) {
        this.textValue = value;
    }

    /**
     * 非空输入形参：文本值
     */
    public String getTextValue() {
        return this.textValue;
    }

    private void setJudgeResult(boolean value) {
        this.judgeResult = value;
    }

    /**
     * 输出形参：判断结果
     */
    public boolean getJudgeResult() {
        return this.judgeResult;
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
        String data = (String) this.textValue;
        Boolean result = false;
        if (data == null || data.isBlank()) {
            result = true;
        }
        this.setJudgeResult(result);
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
        slots.put("textValue", GromaValues.encode(this.textValue));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.textValue = GromaValues.toText(slots.get("textValue"));
    }
}
