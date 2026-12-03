package com.groma.models.fanghuaxiangdingscene.service.impl;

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
import com.groma.models.fanghuaxiangdingscene.service.IScene1Service;
import java.lang.Override;
import java.lang.String;
import org.springframework.stereotype.Service;

/**
 * 场景1 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class Scene1ServiceImpl implements IScene1Service {
    @Override
    public Scene14GenerateJueXinBaoGaoOutBO generateJueXinBaoGao4(GromaWorldContext ctx,
            Scene1Entity self, ZuoYeEntity zuoYe, String analyzeProcedure, String xueShengBuChong) {
        // @GromaUserCode-START ["abfc3ba7f0e74209b32aa749f1711d7c"]
        // 过程「4-生成决心报告」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["abfc3ba7f0e74209b32aa749f1711d7c"]

        if (zuoYe == null) {
            return new Scene14GenerateJueXinBaoGaoOutBO(false, null, "");
        }
        if (!this.procedure1(ctx, self)) {
            return new com.groma.models.fanghuaxiangdingscene.model.bo.Scene14GenerateJueXinBaoGaoOutBO(false, null, "");
        }
        return new Scene14GenerateJueXinBaoGaoOutBO(true, zuoYe, analyzeProcedure);
    }

    @Override
    public Scene12GenerateQingKuangJudgeOutBO generateTwoSection2(GromaWorldContext ctx,
            Scene1Entity self, ZuoYeEntity zuoYe, String xueShengBuChong, String analyzeResult) {
        // @GromaUserCode-START ["313458b5df304f9fbe47bcafc05b1030"]
        // 过程「2-生成情况判断」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["313458b5df304f9fbe47bcafc05b1030"]

        if (zuoYe == null) {
            return new Scene12GenerateQingKuangJudgeOutBO(false, null, "");
        }
        if (!this.procedure13(ctx, self)) {
            return new com.groma.models.fanghuaxiangdingscene.model.bo.Scene12GenerateQingKuangJudgeOutBO(false, null, "");
        }
        return new Scene12GenerateQingKuangJudgeOutBO(true, zuoYe, analyzeResult);
    }

    @Override
    public Scene12GenerateChuPingOutBO generateChuPing2(GromaWorldContext ctx, Scene1Entity self,
            ZuoYeEntity zuoYe) {
        // @GromaUserCode-START ["2ca723a9adc94807a7b8694186fbca33"]
        // 过程「2-生成初评」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["2ca723a9adc94807a7b8694186fbca33"]

        if (zuoYe == null) {
            return new Scene12GenerateChuPingOutBO(false, null);
        }
        if (!this.procedure14(ctx, self)) {
            return new com.groma.models.fanghuaxiangdingscene.model.bo.Scene12GenerateChuPingOutBO(false, null);
        }
        return new Scene12GenerateChuPingOutBO(true, zuoYe);
    }

    @Override
    public Scene13GenerateBingDuiBiCandidatePlanOutBO generateBingDuiBiCandidatePlan3(
            GromaWorldContext ctx, Scene1Entity self, ZuoYeEntity zuoYe, String analyzeProcedure,
            String xueShengBuChong) {
        // @GromaUserCode-START ["9bb4e3d31519444bb94334883bb93172"]
        // 过程「3-生成并对比候选方案」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["9bb4e3d31519444bb94334883bb93172"]

        if (zuoYe == null) {
            return new Scene13GenerateBingDuiBiCandidatePlanOutBO(false, null, "");
        }
        if (!this.procedure12(ctx, self)) {
            return new com.groma.models.fanghuaxiangdingscene.model.bo.Scene13GenerateBingDuiBiCandidatePlanOutBO(false, null, "");
        }
        return new Scene13GenerateBingDuiBiCandidatePlanOutBO(true, zuoYe, analyzeProcedure);
    }

    @Override
    public boolean procedure1(GromaWorldContext ctx, Scene1Entity self) {
        // @GromaUserCode-START ["0ccc132638b94a4a89e287b889561521"]
        // 过程「过程1」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["0ccc132638b94a4a89e287b889561521"]

        return true;
    }

    @Override
    public Scene10FaBuZuoYeOutBO faBuZuoYe0(GromaWorldContext ctx, Scene1Entity self,
            ZuoYeTaskEntity zuoYeTask) {
        // @GromaUserCode-START ["1c50e8f7b5f84ec69425dba97135c393"]
        // 过程「0-发布作业」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["1c50e8f7b5f84ec69425dba97135c393"]

        return new Scene10FaBuZuoYeOutBO(true, zuoYeTask);
    }

    @Override
    public boolean procedure12(GromaWorldContext ctx, Scene1Entity self) {
        // @GromaUserCode-START ["6c7f89b8eaa747adb027ac6ce27b4460"]
        // 过程「过程1」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["6c7f89b8eaa747adb027ac6ce27b4460"]

        return true;
    }

    @Override
    public boolean geoRoute1(GromaWorldContext ctx, Scene1Entity self,
            ZuoYeTaskReadOnly zuoYeTask) {
        // @GromaUserCode-START ["7721b25cc12e4977aae4d5249bfeb6b5"]
        // 过程「1-受理任务」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["7721b25cc12e4977aae4d5249bfeb6b5"]

        if (zuoYeTask == null) {
            return false;
        }
        return true;
    }

    @Override
    public Scene13QueRenPingJiaOutBO queRenPingJia3(GromaWorldContext ctx, Scene1Entity self,
            ZuoYeEntity zuoYe) {
        // @GromaUserCode-START ["8b5b74cb07d347c885c4431091b6f286"]
        // 过程「3-确认评价」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["8b5b74cb07d347c885c4431091b6f286"]

        if (zuoYe == null) {
            return new Scene13QueRenPingJiaOutBO(false, null);
        }
        return new Scene13QueRenPingJiaOutBO(true, zuoYe);
    }

    @Override
    public boolean procedure13(GromaWorldContext ctx, Scene1Entity self) {
        // @GromaUserCode-START ["e656f36369d647708e5306ef986e307c"]
        // 过程「过程1」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["e656f36369d647708e5306ef986e307c"]

        return true;
    }

    @Override
    public boolean procedure14(GromaWorldContext ctx, Scene1Entity self) {
        // @GromaUserCode-START ["ee0d28e48f2b4d85b46472676eb6644b"]
        // 过程「过程1」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["ee0d28e48f2b4d85b46472676eb6644b"]

        return true;
    }
}
