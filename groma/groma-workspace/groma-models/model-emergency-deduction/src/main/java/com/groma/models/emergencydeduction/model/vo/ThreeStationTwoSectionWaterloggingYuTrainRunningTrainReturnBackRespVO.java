package com.groma.models.emergencydeduction.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「三站两区间积水与列车运行」过程「列车折返」响应出参 VO
 */
@Schema(
        title = "列车折返响应结果"
)
@GromaMeta(
        id = "7a33f666b2504f76af78878b07c5f1ba#resp_trainReturnBack",
        zhName = "列车折返出参",
        kind = "RESP_VO"
)
public class ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "当前运行关联"
    )
    @GromaMeta(
            id = "05ce5b12a7f74ddab867f1a60ab9c1b2",
            zhName = "当前运行关联",
            kind = "PARAM_OUT"
    )
    private LineWithTrainVO currentRunningRelation;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public LineWithTrainVO getCurrentRunningRelation() {
        return this.currentRunningRelation;
    }

    public void setCurrentRunningRelation(LineWithTrainVO value) {
        this.currentRunningRelation = value;
    }
}
