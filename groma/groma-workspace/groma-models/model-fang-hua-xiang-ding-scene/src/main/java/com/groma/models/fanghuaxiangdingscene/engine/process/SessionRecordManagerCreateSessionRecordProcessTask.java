package com.groma.models.fanghuaxiangdingscene.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.bo.CreateSessionRecordRuntimeBO;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordManagerEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 瞬时过程状态机：创建会话记录（方圆过程原名：创建会话记录；宿主对象：会话记录管理）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "LP940vfglK732MqQRWV",
        zhName = "创建会话记录",
        kind = "PROCESS_TASK"
)
public final class SessionRecordManagerCreateSessionRecordProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：会话记录管理）
     */
    private final SessionRecordManagerEntity self;

    /**
     * 非空输入形参：问题
     */
    private String wenTi;

    /**
     * 输出形参：当前会话记录
     */
    private SessionRecordEntity currentSessionRecord;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final CreateSessionRecordRuntimeBO frame = new CreateSessionRecordRuntimeBO();

    public SessionRecordManagerCreateSessionRecordProcessTask(GromaWorldContext ctx,
            SessionRecordManagerEntity self, String wenTi,
            SessionRecordEntity currentSessionRecord) {
        super(ctx, self, "dv:designView_dMG548nZJSfTse7clhb", "创建会话记录", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 创建会话记录");
        this.self = self;
        this.wenTi = wenTi;
        this.currentSessionRecord = currentSessionRecord;
    }

    /**
     * 本过程的自描述运行期描述符（宿主/耗时语义与目录版逐字段一致）
     */
    public static GromaModuleRuntime.ProcessDescriptor descriptor() {
        return new GromaModuleRuntime.ProcessDescriptor("dv:designView_dMG548nZJSfTse7clhb", "LP940vfglK732MqQRWV", "创建会话记录", "SessionRecordManager", "会话记录管理", "瞬时算子", false, "");
    }

    private void setWenTi(String value) {
        this.wenTi = value;
    }

    /**
     * 非空输入形参：问题
     */
    public String getWenTi() {
        return this.wenTi;
    }

    private void setCurrentSessionRecord(SessionRecordEntity value) {
        this.currentSessionRecord = value;
    }

    /**
     * 输出形参：当前会话记录
     */
    public SessionRecordEntity getCurrentSessionRecord() {
        return this.currentSessionRecord;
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
                fireLineProbe("ydDzoh2acA7jve6Jxby");
                // 调用瞬时子过程：创建一个会话记录
                if (!spawnOrRun(0, new SessionRecordManagerCreateYiGeSessionRecordProcessTask(ctx, self))) return false;
            }
            case 1 -> {
                fireLineProbe("CrNqa9zkgLg0ZdRO7aS");
                // 获取唯一标识（other.getPkCode） 写出: 唯一标识 → 当前会话记录.会话标识;
                String r = ctx.nextInstanceId("uuid");
                frame.setOut1(r);
            }
            case 2 -> {
                fireLineProbe("Nsg0hT5nBSMHOLvUpr4");
                // 赋值（assignment.assign） a = 问题; 写出: b → 当前会话记录.提交内容;
                String v0 = this.wenTi;
                String r = v0;
                frame.setOut2(r);
            }
            case 3 -> {
                fireLineProbe("fCJz0Es9P3HejtWgsjW");
                // 赋值（assignment.assign） a = 会话初始状态; 写出: b → 当前会话记录.会话状态;
                String v0 = "pending";
                String r = v0;
                frame.setOut3(r);
            }
            case 4 -> {
                fireLineProbe("kddZM1aOl9AeKtBW2UL");
                // 尾部增加元素（innerCollectionArray.addTail） 元素 = 当前会话记录;
                SessionRecordEntity v0 = this.currentSessionRecord;
                BuiltinTools.addTail(self.getSessionRecordList(), v0);
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                // 生成：当前会话记录
                this.currentSessionRecord = ctx.spawn(new SessionRecordEntity(ctx.nextInstanceId("SessionRecord")));
                activate(1);
            }
            case 1 -> {
                this.currentSessionRecord.setHuiHuaIdentifier(String.valueOf(frame.getOut1()), ctx);
                activate(2);
            }
            case 2 -> {
                this.currentSessionRecord.setTiJiaoContent(frame.getOut2(), ctx);
                activate(3);
            }
            case 3 -> {
                this.currentSessionRecord.setHuiHuaState(frame.getOut3(), ctx);
                activate(4);
            }
            case 4 -> {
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
        slots.put("wenTi", GromaValues.encode(this.wenTi));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.wenTi = GromaValues.toText(slots.get("wenTi"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }
}
