package com.groma.models.fanghuaxiangdingscene.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「场景1」过程「3-确认评价」响应出参 VO
 */
@Schema(
        title = "3-确认评价响应结果"
)
@GromaMeta(
        id = "8b5b74cb07d347c885c4431091b6f286#resp_queRenPingJia3",
        zhName = "3-确认评价出参",
        kind = "RESP_VO"
)
public class Scene1QueRenPingJia3RespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "作业"
    )
    @GromaMeta(
            id = "e1776d810bd44e87b2b749803ceb886c",
            zhName = "作业",
            kind = "PARAM_OUT"
    )
    private ZuoYeVO zuoYe;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public ZuoYeVO getZuoYe() {
        return this.zuoYe;
    }

    public void setZuoYe(ZuoYeVO value) {
        this.zuoYe = value;
    }
}
