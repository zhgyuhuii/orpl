package com.groma.models.fanghuaxiangdingscene.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「场景1」过程「3-生成并对比候选方案」响应出参 VO
 */
@Schema(
        title = "3-生成并对比候选方案响应结果"
)
@GromaMeta(
        id = "9bb4e3d31519444bb94334883bb93172#resp_generateBingDuiBiCandidatePlan3",
        zhName = "3-生成并对比候选方案出参",
        kind = "RESP_VO"
)
public class Scene1GenerateBingDuiBiCandidatePlan3RespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "作业"
    )
    @GromaMeta(
            id = "0d85080a689e4fe5948042e07c54d1c6",
            zhName = "作业",
            kind = "PARAM_OUT"
    )
    private ZuoYeVO zuoYe;

    @Schema(
            title = "分析过程"
    )
    @GromaMeta(
            id = "68397ffca9284085a7addf1e129f797e",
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
