package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.ShiJianEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianQiangEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：转换JSON（方圆过程原名：转换JSON；宿主对象：事件墙）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "WgK8PvOdlWTIEGBJmhY",
        zhName = "转换JSON",
        kind = "PROCESS_TASK"
)
public final class ShiJianQiangZhuanHuanJsonProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：事件墙）
     */
    private final ShiJianQiangEntity self;

    /**
     * 非空输入形参：事件列表
     */
    private List<ShiJianEntity> shiJianList;

    /**
     * 输出形参：文本
     */
    private String text;

    public ShiJianQiangZhuanHuanJsonProcessTask(GromaWorldContext ctx, ShiJianQiangEntity self,
            List<ShiJianEntity> shiJianList, String text) {
        super(ctx, self, "ent:WgK8PvOdlWTIEGBJmhY", "转换JSON", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 转换JSON");
        this.self = self;
        this.shiJianList = shiJianList;
        this.text = text;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("ent:WgK8PvOdlWTIEGBJmhY", "WgK8PvOdlWTIEGBJmhY", "转换JSON", "ShiJianQiang", "事件墙", "瞬时算子", false, "");
    }

    private void setShiJianList(List<ShiJianEntity> value) {
        this.shiJianList = value;
    }

    /**
     * 非空输入形参：事件列表
     */
    public List<ShiJianEntity> getShiJianList() {
        return this.shiJianList;
    }

    private void setText(String value) {
        this.text = value;
    }

    /**
     * 输出形参：文本
     */
    public String getText() {
        return this.text;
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
        this.setText(String.valueOf(com.groma.base.engine.BuiltinTools.itemsToNJson(self.getShiJianList())));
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
        slots.put("shiJianList", GromaValues.encode(this.shiJianList));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.shiJianList = (List<ShiJianEntity>) GromaValues.decode(slots.get("shiJianList"), ctx);
    }
}
