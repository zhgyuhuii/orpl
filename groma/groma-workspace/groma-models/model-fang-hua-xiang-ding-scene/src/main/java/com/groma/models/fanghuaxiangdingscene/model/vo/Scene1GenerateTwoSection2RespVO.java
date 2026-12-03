package com.groma.models.fanghuaxiangdingscene.model.vo;

import com.groma.base.common.annotation.GromaMeta;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 场景「场景1」过程「2-生成情况判断」响应出参 VO
 */
@Schema(
        title = "2-生成情况判断响应结果"
)
@GromaMeta(
        id = "313458b5df304f9fbe47bcafc05b1030#resp_generateTwoSection2",
        zhName = "2-生成情况判断出参",
        kind = "RESP_VO"
)
public class Scene1GenerateTwoSection2RespVO {
    @Schema(
            title = "是否成功执行"
    )
    private boolean succeeded;

    @Schema(
            title = "作业"
    )
    @GromaMeta(
            id = "2910af24cf24462a8987cf014645ad73",
            zhName = "作业",
            kind = "PARAM_OUT"
    )
    private ZuoYeVO zuoYe;

    @Schema(
            title = "分析结果"
    )
    @GromaMeta(
            id = "b5a266c318494a5086caa8e629f5a296",
            zhName = "分析结果",
            kind = "PARAM_OUT"
    )
    private String analyzeResult;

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

    public String getAnalyzeResult() {
        return this.analyzeResult;
    }

    public void setAnalyzeResult(String value) {
        this.analyzeResult = value;
    }
}
