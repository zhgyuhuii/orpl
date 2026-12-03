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
        id = "ee0d28e48f2b4d85b46472676eb6644b#resp_procedure14",
        zhName = "过程1出参",
        kind = "RESP_VO"
)
public class Scene1Procedure14RespVO {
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
