package com.groma.models.fanghuaxiangdingscene.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「场景1」过程「4-生成决心报告」响应出参 VO
 */
@Schema(
        title = "4-生成决心报告响应结果"
)
@GromaMeta(
        id = "abfc3ba7f0e74209b32aa749f1711d7c#resp_generateJueXinBaoGao4",
        zhName = "4-生成决心报告出参",
        kind = "RESP_VO"
)
public class Scene1GenerateJueXinBaoGao4RespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "作业"
    )
    @GromaMeta(
            id = "7394bcb99c7248f2bac22043da902876",
            zhName = "作业",
            kind = "PARAM_OUT"
    )
    private ZuoYeVO zuoYe;

    @Schema(
            title = "分析过程"
    )
    @GromaMeta(
            id = "35d678bd9d2340af87180d3fc9bf2c25",
            zhName = "分析过程",
            kind = "PARAM_OUT"
    )
    private String analyzeProcedure;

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

    public String getAnalyzeProcedure() {
        return this.analyzeProcedure;
    }

    public void setAnalyzeProcedure(String value) {
        this.analyzeProcedure = value;
    }
}
