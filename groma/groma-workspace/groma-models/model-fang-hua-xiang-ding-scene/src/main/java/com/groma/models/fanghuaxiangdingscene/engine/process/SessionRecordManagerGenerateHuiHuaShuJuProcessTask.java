package com.groma.models.fanghuaxiangdingscene.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordManagerEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：生成会话数据（方圆过程原名：生成会话数据；宿主对象：会话记录管理）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "EFeyXDvj4puZt8LdOy7",
        zhName = "生成会话数据",
        kind = "PROCESS_TASK"
)
public final class SessionRecordManagerGenerateHuiHuaShuJuProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：会话记录管理）
     */
    private final SessionRecordManagerEntity self;

    /**
     * 非空输入形参：会话记录列表
     */
    private List<SessionRecordEntity> sessionRecordList;

    /**
     * 输出形参：会话数据
     */
    private String huiHuaShuJu;

    public SessionRecordManagerGenerateHuiHuaShuJuProcessTask(GromaWorldContext ctx,
            SessionRecordManagerEntity self, List<SessionRecordEntity> sessionRecordList,
            String huiHuaShuJu) {
        super(ctx, self, "ent:EFeyXDvj4puZt8LdOy7", "生成会话数据", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 生成会话数据");
        this.self = self;
        this.sessionRecordList = sessionRecordList;
        this.huiHuaShuJu = huiHuaShuJu;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("ent:EFeyXDvj4puZt8LdOy7", "EFeyXDvj4puZt8LdOy7", "生成会话数据", "SessionRecordManager", "会话记录管理", "瞬时算子", false, "");
    }

    private void setSessionRecordList(List<SessionRecordEntity> value) {
        this.sessionRecordList = value;
    }

    /**
     * 非空输入形参：会话记录列表
     */
    public List<SessionRecordEntity> getSessionRecordList() {
        return this.sessionRecordList;
    }

    private void setHuiHuaShuJu(String value) {
        this.huiHuaShuJu = value;
    }

    /**
     * 输出形参：会话数据
     */
    public String getHuiHuaShuJu() {
        return this.huiHuaShuJu;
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
        // --- 编译转译自画布过程代码 (原始行数: 1) ---
        self.setHuiHuaShuJu(String.valueOf(com.groma.base.engine.BuiltinTools.itemsToNJson(self.getSessionRecordList())));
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
        if (this.sessionRecordList == null) return false;
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("sessionRecordList", GromaValues.encode(this.sessionRecordList));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.sessionRecordList = (List<SessionRecordEntity>) GromaValues.decode(slots.get("sessionRecordList"), ctx);
    }
}
