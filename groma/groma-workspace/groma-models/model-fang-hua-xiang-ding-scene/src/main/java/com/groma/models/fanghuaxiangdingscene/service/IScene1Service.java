package com.groma.models.fanghuaxiangdingscene.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.bo.Scene10FaBuZuoYeOutBO;
import com.groma.models.fanghuaxiangdingscene.model.bo.Scene12GenerateChuPingOutBO;
import com.groma.models.fanghuaxiangdingscene.model.bo.Scene12GenerateQingKuangJudgeOutBO;
import com.groma.models.fanghuaxiangdingscene.model.bo.Scene13GenerateBingDuiBiCandidatePlanOutBO;
import com.groma.models.fanghuaxiangdingscene.model.bo.Scene13QueRenPingJiaOutBO;
import com.groma.models.fanghuaxiangdingscene.model.bo.Scene14GenerateJueXinBaoGaoOutBO;
import com.groma.models.fanghuaxiangdingscene.model.entity.Scene1Entity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.api.ZuoYeTaskReadOnly;
import java.lang.String;

/**
 * 场景1 业务过程服务接口
 */
public interface IScene1Service {
    /**
     * 过程「4-生成决心报告」
     */
    Scene14GenerateJueXinBaoGaoOutBO generateJueXinBaoGao4(GromaWorldContext ctx, Scene1Entity self,
            ZuoYeEntity zuoYe, String analyzeProcedure, String xueShengBuChong);

    /**
     * 过程「2-生成情况判断」
     */
    Scene12GenerateQingKuangJudgeOutBO generateTwoSection2(GromaWorldContext ctx, Scene1Entity self,
            ZuoYeEntity zuoYe, String xueShengBuChong, String analyzeResult);

    /**
     * 过程「2-生成初评」
     */
    Scene12GenerateChuPingOutBO generateChuPing2(GromaWorldContext ctx, Scene1Entity self,
            ZuoYeEntity zuoYe);

    /**
     * 过程「3-生成并对比候选方案」
     */
    Scene13GenerateBingDuiBiCandidatePlanOutBO generateBingDuiBiCandidatePlan3(
            GromaWorldContext ctx, Scene1Entity self, ZuoYeEntity zuoYe, String analyzeProcedure,
            String xueShengBuChong);

    /**
     * 过程「过程1」
     */
    boolean procedure1(GromaWorldContext ctx, Scene1Entity self);

    /**
     * 过程「0-发布作业」
     */
    Scene10FaBuZuoYeOutBO faBuZuoYe0(GromaWorldContext ctx, Scene1Entity self,
            ZuoYeTaskEntity zuoYeTask);

    /**
     * 过程「过程1」
     */
    boolean procedure12(GromaWorldContext ctx, Scene1Entity self);

    /**
     * 过程「1-受理任务」
     */
    boolean geoRoute1(GromaWorldContext ctx, Scene1Entity self, ZuoYeTaskReadOnly zuoYeTask);

    /**
     * 过程「3-确认评价」
     */
    Scene13QueRenPingJiaOutBO queRenPingJia3(GromaWorldContext ctx, Scene1Entity self,
            ZuoYeEntity zuoYe);

    /**
     * 过程「过程1」
     */
    boolean procedure13(GromaWorldContext ctx, Scene1Entity self);

    /**
     * 过程「过程1」
     */
    boolean procedure14(GromaWorldContext ctx, Scene1Entity self);
}
