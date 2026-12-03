package com.groma.models.emergencydeduction.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「三站两区间积水与列车运行」过程「播报内容整理」响应出参 VO
 */
@Schema(
        title = "播报内容整理响应结果"
)
@GromaMeta(
        id = "b74e3c53f1954359ade679670b183da0#resp_boBaoContentZhengLi",
        zhName = "播报内容整理出参",
        kind = "RESP_VO"
)
public class ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiRespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "正文"
    )
    @GromaMeta(
            id = "888bd527b27e4d3e935e1b6b4f652e6d",
            zhName = "正文",
            kind = "PARAM_OUT"
    )
    private String zhengWen;

    public boolean isSucceeded() {
        return this.succeeded;
    }

    public void setSucceeded(boolean succeeded) {
        this.succeeded = succeeded;
    }

    public String getZhengWen() {
        return this.zhengWen;
    }

    public void setZhengWen(String value) {
        this.zhengWen = value;
    }
}
