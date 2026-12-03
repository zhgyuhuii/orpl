package com.groma.models.emergencydeduction.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「三站两区间积水与列车运行」过程「列车行驶」响应出参 VO
 */
@Schema(
        title = "列车行驶响应结果"
)
@GromaMeta(
        id = "47b21f9ca16d4a94a1fff1740d9d7388#resp_trainRun",
        zhName = "列车行驶出参",
        kind = "RESP_VO"
)
public class ThreeStationTwoSectionWaterloggingYuTrainRunningTrainRunRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }
}
