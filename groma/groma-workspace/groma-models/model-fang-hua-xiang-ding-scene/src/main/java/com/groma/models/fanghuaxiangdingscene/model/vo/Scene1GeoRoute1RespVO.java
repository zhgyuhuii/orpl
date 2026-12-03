package com.groma.models.fanghuaxiangdingscene.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「场景1」过程「1-受理任务」响应出参 VO
 */
@Schema(
        title = "1-受理任务响应结果"
)
@GromaMeta(
        id = "7721b25cc12e4977aae4d5249bfeb6b5#resp_geoRoute1",
        zhName = "1-受理任务出参",
        kind = "RESP_VO"
)
public class Scene1GeoRoute1RespVO {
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
