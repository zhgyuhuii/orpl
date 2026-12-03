package com.groma.models.sectionwithendstation.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「默认场景」过程「时间有关过程」响应出参 VO
 */
@Schema(
        title = "时间有关过程响应结果"
)
@GromaMeta(
        id = "16ecb89b42db4243a0a4bf6e5b66bb01#resp_sectionWithEndStation",
        zhName = "时间有关过程出参",
        kind = "RESP_VO"
)
public class DefaultSectionWithEndStationRespVO {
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
