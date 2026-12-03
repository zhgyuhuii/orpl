package com.groma.models.fanghuaxiangdingscene.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「场景1」过程「过程1」响应出参 VO
 */
@Schema(
        title = "过程1响应结果"
)
@GromaMeta(
        id = "e656f36369d647708e5306ef986e307c#resp_procedure13",
        zhName = "过程1出参",
        kind = "RESP_VO"
)
public class Scene1Procedure13RespVO {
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
