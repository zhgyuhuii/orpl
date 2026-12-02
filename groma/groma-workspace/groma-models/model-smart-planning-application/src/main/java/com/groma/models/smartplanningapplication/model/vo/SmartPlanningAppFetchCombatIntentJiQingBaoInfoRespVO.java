package com.groma.models.smartplanningapplication.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「智能筹划应用场景」过程「获取作战意图及情报信息」响应出参 VO
 */
@Schema(
        title = "获取作战意图及情报信息响应结果"
)
@GromaMeta(
        id = "c1cd44f6445740bf98e7d5e528e62bc3#resp_fetchCombatIntentJiQingBaoInfo",
        zhName = "获取作战意图及情报信息出参",
        kind = "RESP_VO"
)
public class SmartPlanningAppFetchCombatIntentJiQingBaoInfoRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "请求文字"
    )
    @GromaMeta(
            id = "08faa53784a54e328d59d5fc26ed0cd9",
            zhName = "请求文字",
            kind = "PARAM_OUT"
    )
    private String qingQiuWenZi;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public String getQingQiuWenZi() {
        return this.qingQiuWenZi;
    }

    public void setQingQiuWenZi(String value) {
        this.qingQiuWenZi = value;
    }
}
