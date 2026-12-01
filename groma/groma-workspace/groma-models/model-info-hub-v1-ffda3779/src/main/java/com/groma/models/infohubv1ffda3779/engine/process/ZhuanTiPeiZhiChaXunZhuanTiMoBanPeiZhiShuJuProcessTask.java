package com.groma.models.infohubv1ffda3779.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoMoBanPeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiPeiZhiEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;
import java.util.Map;

/**
 * 瞬时过程状态机：查询专题模板配置数据（方圆过程原名：查询专题模板配置数据；宿主对象：专题配置）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "3e8536126f864f8e8c6974e1b361a8de",
        zhName = "查询专题模板配置数据",
        kind = "PROCESS_TASK"
)
public final class ZhuanTiPeiZhiChaXunZhuanTiMoBanPeiZhiShuJuProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(false, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：专题配置）
     */
    private final ZhuanTiPeiZhiEntity self;

    /**
     * 非空输入形参：所属专题ID
     */
    private String suoShuZhuanTiId;

    /**
     * 输出形参：报告模板配置1
     */
    private List<BaoGaoMoBanPeiZhiEntity> baoGaoMoBanPeiZhi1;

    public ZhuanTiPeiZhiChaXunZhuanTiMoBanPeiZhiShuJuProcessTask(GromaWorldContext ctx,
            ZhuanTiPeiZhiEntity self, String suoShuZhuanTiId,
            List<BaoGaoMoBanPeiZhiEntity> baoGaoMoBanPeiZhi1) {
        super(ctx, self, "dv:designView_e86f9688b36e4a54b748ccc4588e1e1f", "查询专题模板配置数据", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 查询专题模板配置数据");
        this.self = self;
        this.suoShuZhuanTiId = suoShuZhuanTiId;
        this.baoGaoMoBanPeiZhi1 = baoGaoMoBanPeiZhi1;
    }

    private void setSuoShuZhuanTiId(String value) {
        this.suoShuZhuanTiId = value;
    }

    /**
     * 非空输入形参：所属专题ID
     */
    public String getSuoShuZhuanTiId() {
        return this.suoShuZhuanTiId;
    }

    private void setBaoGaoMoBanPeiZhi1(List<BaoGaoMoBanPeiZhiEntity> value) {
        this.baoGaoMoBanPeiZhi1 = value;
    }

    /**
     * 输出形参：报告模板配置1
     */
    public List<BaoGaoMoBanPeiZhiEntity> getBaoGaoMoBanPeiZhi1() {
        return this.baoGaoMoBanPeiZhi1;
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
                fireLineProbe("d9ef210e1fbb479d8be2166275a6bd47");
                // 拼接文本（text.splicingText） 文本1 = 定值65284d7ee0824c7884d80cc43bfc8454; 文本2 = 所属专题ID; 文本3 = 定值060ad60145124c9595f3de7a5f71f812;
                String v0 = String.valueOf(null);
                String v1 = String.valueOf(null);
                String v2 = String.valueOf(null);
                String r = v0 + v1 + v2;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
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
        slots.put("suoShuZhuanTiId", GromaValues.encode(this.suoShuZhuanTiId));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.suoShuZhuanTiId = GromaValues.toText(slots.get("suoShuZhuanTiId"));
    }
}
