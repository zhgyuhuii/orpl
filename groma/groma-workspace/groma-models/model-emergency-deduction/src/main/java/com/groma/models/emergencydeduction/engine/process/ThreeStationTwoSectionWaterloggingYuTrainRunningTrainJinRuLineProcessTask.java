package com.groma.models.emergencydeduction.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.bo.TrainJinRuLineRuntimeBO;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeduction.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：列车进入线路（方圆过程原名：列车进入线路；宿主对象：三站两区间积水与列车运行）
 * <p>
 * 执行周期 P = 1，单例模式 = 1，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "6cb3e50813844d968e93f7d52bc44d74",
        zhName = "列车进入线路",
        kind = "PROCESS_TASK"
)
public final class ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 1, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：三站两区间积水与列车运行）
     */
    private final ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self;

    /**
     * 输出形参：线路与列车
     */
    private LineWithTrainEntity lineWithTrain;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final TrainJinRuLineRuntimeBO frame = new TrainJinRuLineRuntimeBO();

    public ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineProcessTask(
            GromaWorldContext ctx, ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self,
            LineWithTrainEntity lineWithTrain) {
        super(ctx, self, "dv:designView_056f3493d04945fa903f05ed8168d569", "列车进入线路", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 列车进入线路");
        this.self = self;
        this.lineWithTrain = lineWithTrain;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_056f3493d04945fa903f05ed8168d569", "6cb3e50813844d968e93f7d52bc44d74", "列车进入线路", "ThreeStationTwoSectionWaterloggingYuTrainRunning", "三站两区间积水与列车运行", "瞬时算子", false, "");
    }

    private void setLineWithTrain(LineWithTrainEntity value) {
        this.lineWithTrain = value;
    }

    /**
     * 输出形参：线路与列车
     */
    public LineWithTrainEntity getLineWithTrain() {
        return this.lineWithTrain;
    }

    @Override
    protected boolean hasFlow() {
        return true;
    }

    @Override
    protected int[] entryNodes() {
        return new int[] {0};
    }

    @Override
    protected boolean execNode(int pc) {
        switch (pc) {
            case 0 -> {
                fireLineProbe("401f59e804054aa0a784f44e6c60491d");
                // 调用瞬时子过程：列车进入线路 当前停靠关联 = 实例0149次列车—初始停靠海滩寺站; 线路 = 实例郑州地铁5号线上行; 进入线路里程 = 起点里程; 列车 = 实例0149次列车;
                frame.setChild0(new TrainJinRuLineProcessTask(ctx, ((TrainEntity) ((BaseSimEntity) ctx.namedInstance("1b47d1c4d9db43f78d521e0b0e6758e4"))), ((MetroLineEntity) ((BaseSimEntity) ctx.namedInstance("25eb787f32e74690beef2bbdf6fce309"))), null, ((StationYuTrainEntity) ((BaseSimEntity) ctx.namedInstance("ac161e5bf26143dd97d9380ebd1e66ac"))), frame.getStartMileage()));
                if (!spawnOrRun(0, frame.getChild0())) return false;
            }
            case 1 -> {
                fireLineProbe("1ec6267b1bf845e7b2545f81a2f5ecaf");
                // 调用瞬时子过程：播报内容整理 列车名称 = 实例0149次列车.名称; 线路名称 = 实例郑州地铁5号线上行.线路名称; 车站名称 = 实例0149次列车—初始停靠海滩寺站.车站.名称;
                frame.setChild1(new ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiProcessTask(ctx, self, ((TrainEntity) ((BaseSimEntity) ctx.namedInstance("1b47d1c4d9db43f78d521e0b0e6758e4"))).getName(), "", ((MetroLineEntity) ((BaseSimEntity) ctx.namedInstance("25eb787f32e74690beef2bbdf6fce309"))).getLineName(), ((StationYuTrainEntity) ((BaseSimEntity) ctx.namedInstance("ac161e5bf26143dd97d9380ebd1e66ac"))).getStation().getName()));
                if (!spawnOrRun(1, frame.getChild1())) return false;
            }
            case 2 -> {
                fireLineProbe("d491a036483849699883e770d43f027d");
                // 调用瞬时子过程：关键事件记录 事件内容 = 播报内容整理.正文; 事件级别 = 事件级别;
                if (!spawnOrRun(2, new GuanKeyShiJianRecordProcessTask(ctx, frame.getChild1().getZhengWen(), frame.getShiJianJiBie()))) return false;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                // 回写：线路与列车 ← 列车进入线路.运行关联
                this.lineWithTrain = frame.getChild0().getRunningRelation();
                activate(1);
            }
            case 1 -> {
                activate(2);
            }
            case 2 -> {
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 0) {
            frame.setChild0((TrainJinRuLineProcessTask) child);
        }
        if (pc == 1) {
            frame.setChild1((ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiProcessTask) child);
        }
    }
}
