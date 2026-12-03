package com.groma.models.fanghuaxiangdingscene.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 场景「场景1」过程「2-生成初评」响应出参 VO
 */
@Schema(
        title = "2-生成初评响应结果"
)
@GromaMeta(
        id = "2ca723a9adc94807a7b8694186fbca33#resp_generateChuPing2",
        zhName = "2-生成初评出参",
        kind = "RESP_VO"
)
public class Scene1GenerateChuPing2RespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "作业"
    )
    @GromaMeta(
            id = "d75e5ea973c440a8b9235fcb6329c186",
            zhName = "作业",
            kind = "PARAM_OUT"
    )
    private ZuoYeVO zuoYe;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public ZuoYeVO getZuoYe() {
        return this.zuoYe;
    }

    public void setZuoYe(ZuoYeVO value) {
        this.zuoYe = value;
    }
}
