package com.groma.models.smartplanningapplication.service.impl;

import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanEntity;
import com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity;
import com.groma.models.smartplanningapplication.service.IGisDiTuServiceService;
import com.groma.models.smartplanningapplication.service.ISmartPlanningSituationMapService;
import java.lang.Override;
import java.lang.String;
import java.util.ArrayList;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * 智能筹划态势地图 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class SmartPlanningSituationMapServiceImpl implements ISmartPlanningSituationMapService {
    private final IGisDiTuServiceService gisDiTuServiceService;

    public SmartPlanningSituationMapServiceImpl(
            @Lazy IGisDiTuServiceService gisDiTuServiceService) {
        this.gisDiTuServiceService = gisDiTuServiceService;
    }

    @Override
    public boolean zhanShiCombatPlan(GromaWorldContext ctx, SmartPlanningSituationMapEntity self) {
        // @GromaUserCode-START ["9980b64197834cdc9df48233c2d08d7c"]
        // 过程「展示作战计划」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["9980b64197834cdc9df48233c2d08d7c"]

        CombatPlanEntity zhiDingCombatPlan = null;
        CombatPlanEntity __out1 = null;
        if (!this.chuShiHuaCombatPlan(ctx, self)) {
            return false;
        }
         {
            // 按标识取元素（innerCollectionArray.getByIndex） 标识 = 本对象.指定作战计划标识; 写出: 元素 → 指定作战计划;
            long v0 = self.getZhiDingCombatPlanIdentifier();
            CombatPlanEntity r = (CombatPlanEntity) BuiltinTools.getByIndex(self.getCombatPlan(), v0);
            __out1 = r;
            zhiDingCombatPlan = r;
        }
        if (!this.genJuPlannedIdentifierChaXunTime(ctx, self, zhiDingCombatPlan.getPlannedIdentifier())) {
            return false;
        }
        if (!this.genJuPlannedIdentifierChaXunHangXian(ctx, self, zhiDingCombatPlan.getPlannedIdentifier())) {
            return false;
        }
        if (!this.combatPlanShangTu(ctx, self)) {
            return false;
        }
        return true;
    }

    @Override
    public boolean chuShiHuaCombatPlan(GromaWorldContext ctx,
            SmartPlanningSituationMapEntity self) {
        // @GromaUserCode-START ["c75fabb235f646dabd40b0161e54438f"]
        // 过程「初始化作战计划」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["c75fabb235f646dabd40b0161e54438f"]

         {
            // 清空（innerCollectionArray.clear）
            BuiltinTools.clearCollection(self.getZuoZhanTime());
        }
         {
            // 清空（innerCollectionArray.clear）
            BuiltinTools.clearCollection(self.getHangXianDian());
        }
        return true;
    }

    @Override
    public boolean genJuPlannedIdentifierChaXunTime(GromaWorldContext ctx,
            SmartPlanningSituationMapEntity self, String zhiDingCombatPlanDePlannedIdentifier) {
        // @GromaUserCode-START ["cba0ec0d3c094d57814ce6d258d3188a"]
        // 过程「根据计划标识查询时刻」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["cba0ec0d3c094d57814ce6d258d3188a"]

        String __out0 = null;
         {
            // 拼接文本（text.splicingText） 文本1 = 作战时刻查询语句前段; 文本2 = 指定作战计划的计划标识; 文本3 = 作战时刻查询语句中段;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
            __out0 = r;
        }
         {
            // 拼接文本（text.splicingText） 文本1 = 拼接文本.结果文本; 文本2 = 指定作战计划的计划标识; 文本3 = 作战时刻查询语句后段;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
        }
        return true;
    }

    @Override
    public boolean chuShiHuaDiTu(GromaWorldContext ctx, SmartPlanningSituationMapEntity self) {
        // @GromaUserCode-START ["f1126840f313409f97e57c85cf3ea5ba"]
        // 过程「初始化地图」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["f1126840f313409f97e57c85cf3ea5ba"]

        if (!this.gisDiTuServiceService.qingKongScene(ctx, self.getChouHuaDiTu(), "chouhua")) {
            return false;
        }
        return true;
    }

    @Override
    public boolean genJuPlannedIdentifierChaXunHangXian(GromaWorldContext ctx,
            SmartPlanningSituationMapEntity self, String zhiDingCombatPlanDePlannedIdentifier) {
        // @GromaUserCode-START ["269d375072c6425bac37ccfbdf62e29a"]
        // 过程「根据计划标识查询航线」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["269d375072c6425bac37ccfbdf62e29a"]

         {
            // 拼接文本（text.splicingText） 文本1 = 航线点查询语句前段; 文本2 = 指定作战计划的计划标识; 文本3 = 航线点查询语句后段;
            String v0 = String.valueOf(null);
            String v1 = String.valueOf(null);
            String v2 = String.valueOf(null);
            String r = v0 + v1 + v2;
        }
        return true;
    }

    @Override
    public boolean combatPlanShangTu(GromaWorldContext ctx, SmartPlanningSituationMapEntity self) {
        // @GromaUserCode-START ["53ec3166e3364456ae0d829e17171745"]
        // 过程「作战计划上图」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["53ec3166e3364456ae0d829e17171745"]

        if (!this.gisDiTuServiceService.yiChuTuCengHeObject(ctx, self.getChouHuaDiTu(), "航线", "chouhua")) {
            return false;
        }
        if (!this.gisDiTuServiceService.duoObjectShangTu(ctx, self.getChouHuaDiTu(), new ArrayList<>(self.getHangXianDian()))) {
            return false;
        }
        return true;
    }
}
