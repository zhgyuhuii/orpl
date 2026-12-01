package com.groma.models.infohubv1ffda3779.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.common.container.ObservableEntityList;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.api.ShuYuDingShiTaskReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.List;

/**
 * 属于定时任务实体（方圆对象类型原名：属于定时任务）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>定时报告任务（dingShiBaoGaoTask，LIST）</li>
 * <li>专题（zhuanTi，LIST）</li>
 * </ul>
 */
@Schema(
        title = "属于定时任务",
        description = "方圆对象类型：属于定时任务"
)
@GromaMeta(
        id = "eycBF6jxFlQrSKECBUL",
        zhName = "属于定时任务",
        kind = "TYPE"
)
public class ShuYuDingShiTaskEntity extends BaseSimEntity implements ShuYuDingShiTaskReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("4FNFd3y4JP0uvYRh5ek", "定时报告任务", "dingShiBaoGaoTask", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity>", ""), new GromaMemberMeta("Xwdpkhjlt6I9oFbFy7P", "专题", "zhuanTi", "LIST", "java.util.List<com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity>", ""));

    /**
     * 定时报告任务（方圆属性成员原名：定时报告任务）
     */
    @Schema(
            title = "定时报告任务",
            description = "定时报告任务",
            example = "[]"
    )
    @GromaMeta(
            id = "4FNFd3y4JP0uvYRh5ek",
            zhName = "定时报告任务",
            kind = "FIELD"
    )
    private List<DingShiBaoGaoTaskEntity> dingShiBaoGaoTask = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * 专题（方圆属性成员原名：专题）
     */
    @Schema(
            title = "专题",
            description = "专题",
            example = "[]"
    )
    @GromaMeta(
            id = "Xwdpkhjlt6I9oFbFy7P",
            zhName = "专题",
            kind = "FIELD"
    )
    private List<ZhuanTiEntity> zhuanTi = new ObservableEntityList<>(new ArrayList<>(16), null);

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public ShuYuDingShiTaskEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "ShuYuDingShiTask";
    }

    @Override
    public String getTypeZhName() {
        return "属于定时任务";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public List<DingShiBaoGaoTaskEntity> getDingShiBaoGaoTask() {
        return this.dingShiBaoGaoTask;
    }

    /**
     * 写入定时报告任务并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setDingShiBaoGaoTask(List<DingShiBaoGaoTaskEntity> value, GromaWorldContext ctx) {
        if (this.dingShiBaoGaoTask == value) {
            return;
        }
        List<DingShiBaoGaoTaskEntity> before = this.dingShiBaoGaoTask;
        this.dingShiBaoGaoTask = ObservableEntityList.observed(value, ctx.collectionSink(this, "4FNFd3y4JP0uvYRh5ek"));
        markDirty(0);
        ctx.onMemberChanged(this, "4FNFd3y4JP0uvYRh5ek", before, value);
    }

    /**
     * 直接写入定时报告任务（不发事件；仅用于初始化与对象创建期）
     */
    public void setDingShiBaoGaoTask(List<DingShiBaoGaoTaskEntity> value) {
        this.dingShiBaoGaoTask = value;
    }

    @Override
    public List<ZhuanTiEntity> getZhuanTi() {
        return this.zhuanTi;
    }

    /**
     * 写入专题并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setZhuanTi(List<ZhuanTiEntity> value, GromaWorldContext ctx) {
        if (this.zhuanTi == value) {
            return;
        }
        List<ZhuanTiEntity> before = this.zhuanTi;
        this.zhuanTi = ObservableEntityList.observed(value, ctx.collectionSink(this, "Xwdpkhjlt6I9oFbFy7P"));
        markDirty(1);
        ctx.onMemberChanged(this, "Xwdpkhjlt6I9oFbFy7P", before, value);
    }

    /**
     * 直接写入专题（不发事件；仅用于初始化与对象创建期）
     */
    public void setZhuanTi(List<ZhuanTiEntity> value) {
        this.zhuanTi = value;
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "4FNFd3y4JP0uvYRh5ek" -> {
                return this.dingShiBaoGaoTask;
            }
            case "Xwdpkhjlt6I9oFbFy7P" -> {
                return this.zhuanTi;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "4FNFd3y4JP0uvYRh5ek" -> {
                this.setDingShiBaoGaoTask((List<DingShiBaoGaoTaskEntity>) GromaValues.decode(value, ctx), ctx);
            }
            case "Xwdpkhjlt6I9oFbFy7P" -> {
                this.setZhuanTi((List<ZhuanTiEntity>) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public ShuYuDingShiTaskEntity copy(GromaWorldContext ctx) {
        ShuYuDingShiTaskEntity copy = new ShuYuDingShiTaskEntity(ctx.nextInstanceId("ShuYuDingShiTask"));
        copy.openCreation();
        copy.setDingShiBaoGaoTask(this.getDingShiBaoGaoTask());
        copy.setZhuanTi(this.getZhuanTi());
        ctx.register(copy);
        return copy;
    }
}
