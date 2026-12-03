package com.groma.models.emergencydeduction.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「三站两区间积水与列车运行」过程「列车进入线路」响应出参 VO
 */
@Schema(
        title = "列车进入线路响应结果"
)
@GromaMeta(
        id = "6cb3e50813844d968e93f7d52bc44d74#resp_trainJinRuLine",
        zhName = "列车进入线路出参",
        kind = "RESP_VO"
)
public class ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "线路与列车"
    )
    @GromaMeta(
            id = "7577081d9bcb42dba5811717fca24a01",
            zhName = "线路与列车",
            kind = "PARAM_OUT"
    )
    private LineWithTrainVO lineWithTrain;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public LineWithTrainVO getLineWithTrain() {
        return this.lineWithTrain;
    }

    public void setLineWithTrain(LineWithTrainVO value) {
        this.lineWithTrain = value;
    }
}
