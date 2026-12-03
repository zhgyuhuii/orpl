package com.groma.models.emergencydeduction.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「三站两区间积水与列车运行」过程「列车迫停」响应出参 VO
 */
@Schema(
        title = "列车迫停响应结果"
)
@GromaMeta(
        id = "183962ea54cc481aae85b45b98f18595#resp_trainForcedStop",
        zhName = "列车迫停出参",
        kind = "RESP_VO"
)
public class ThreeStationTwoSectionWaterloggingYuTrainRunningTrainForcedStopRespVO {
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
