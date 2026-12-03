package com.groma.models.sectionwithendstation.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「默认场景」过程「算子过程」响应出参 VO
 */
@Schema(
        title = "算子过程响应结果"
)
@GromaMeta(
        id = "84b91ffcbdcf4cbc982b2e384d52872e#resp_suanZiProcedure",
        zhName = "算子过程出参",
        kind = "RESP_VO"
)
public class DefaultSuanZiProcedureRespVO {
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
