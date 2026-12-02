package com.groma.models.smartplanningapplication.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「智能筹划应用场景」过程「发起智能筹划会话」响应出参 VO
 */
@Schema(
        title = "发起智能筹划会话响应结果"
)
@GromaMeta(
        id = "3KzRbQVjm5pJADHZbue#resp_faQiSmartPlanningHuiHua",
        zhName = "发起智能筹划会话出参",
        kind = "RESP_VO"
)
public class SmartPlanningAppFaQiSmartPlanningHuiHuaRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "会话"
    )
    @GromaMeta(
            id = "4abJCuINK62tvuMiu3r",
            zhName = "会话",
            kind = "PARAM_OUT"
    )
    private String huiHua;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public String getHuiHua() {
        return this.huiHua;
    }

    public void setHuiHua(String value) {
        this.huiHua = value;
    }
}
