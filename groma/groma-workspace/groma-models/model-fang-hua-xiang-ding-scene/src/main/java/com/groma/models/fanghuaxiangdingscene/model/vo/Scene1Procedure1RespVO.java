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
        id = "0ccc132638b94a4a89e287b889561521#resp_procedure1",
        zhName = "过程1出参",
        kind = "RESP_VO"
)
public class Scene1Procedure1RespVO {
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
