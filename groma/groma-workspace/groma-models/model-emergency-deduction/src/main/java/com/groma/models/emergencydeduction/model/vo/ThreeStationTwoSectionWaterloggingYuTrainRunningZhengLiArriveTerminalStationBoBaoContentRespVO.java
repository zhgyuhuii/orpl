package com.groma.models.emergencydeduction.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「三站两区间积水与列车运行」过程「整理到达终点站播报内容」响应出参 VO
 */
@Schema(
        title = "整理到达终点站播报内容响应结果"
)
@GromaMeta(
        id = "8873bc2ff1d94a6d83330aa16e88e544#resp_zhengLiArriveTerminalStationBoBaoContent",
        zhName = "整理到达终点站播报内容出参",
        kind = "RESP_VO"
)
public class ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "内容"
    )
    @GromaMeta(
            id = "50e4cfe553964edd97fe80565dbc509c",
            zhName = "内容",
            kind = "PARAM_OUT"
    )
    private String content;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String value) {
        this.content = value;
    }
}
