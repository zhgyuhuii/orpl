package com.groma.models.fanghuaxiangdingscene.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「场景1」过程「0-发布作业」响应出参 VO
 */
@Schema(
        title = "0-发布作业响应结果"
)
@GromaMeta(
        id = "1c50e8f7b5f84ec69425dba97135c393#resp_faBuZuoYe0",
        zhName = "0-发布作业出参",
        kind = "RESP_VO"
)
public class Scene1FaBuZuoYe0RespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "作业任务"
    )
    @GromaMeta(
            id = "96fa1b8baaec4d8681e77ba0b91edf5a",
            zhName = "作业任务",
            kind = "PARAM_OUT"
    )
    private ZuoYeTaskVO zuoYeTask;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public ZuoYeTaskVO getZuoYeTask() {
        return this.zuoYeTask;
    }

    public void setZuoYeTask(ZuoYeTaskVO value) {
        this.zuoYeTask = value;
    }
}
