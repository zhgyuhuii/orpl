package com.groma.models.emergencydeduction.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「三站两区间积水与列车运行」过程「整理折返播报内容」响应出参 VO
 */
@Schema(
        title = "整理折返播报内容响应结果"
)
@GromaMeta(
        id = "3ecd0c702c284dc5ab8541fba5a9d4cc#resp_zhengLiReturnBackBoBaoContent",
        zhName = "整理折返播报内容出参",
        kind = "RESP_VO"
)
public class ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "内容"
    )
    @GromaMeta(
            id = "873356072abc4b20951786c28a709583",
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
