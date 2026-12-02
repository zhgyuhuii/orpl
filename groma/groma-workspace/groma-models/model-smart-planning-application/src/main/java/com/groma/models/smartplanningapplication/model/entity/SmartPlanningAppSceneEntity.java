package com.groma.models.smartplanningapplication.model.entity;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.entity.api.SmartPlanningAppSceneReadOnly;
import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.List;

/**
 * 智能筹划应用场景实体（方圆对象类型原名：智能筹划应用场景）
 * <p>
 * 成员写入统一走带世界上下文的 Setter：框架按成员种类发出值变化(v)、状态进入/退出(sa/sx)、引用变化(ra/rv/rx) 事件，
 * 并维护反向引用索引，供类型设计视图里登记的事件接线派发。对象创建期间（首次被引用前）的成员赋值不产生事件。
 * </p>
 * 成员清单：
 * <ul>
 * <li>我方意图（woFangYiTu，BASE）</li>
 * <li>我方可用兵力（woFangAvailableBingLi，BASE）</li>
 * <li>约束（yueShu，BASE）</li>
 * <li>作战意图及情报信息（combatIntentJiQingBaoInfo，BASE）</li>
 * <li>智能筹划会话（smartPlanningHuiHua，BASE）</li>
 * <li>分析作战意图智能体（analyzeCombatIntentAgent，REF）</li>
 * <li>想定配置生成过程（scenarioConfigGenerateProcedure，BASE）</li>
 * <li>生成作战计划智能体（generateCombatPlanAgent，REF）</li>
 * <li>生成想定配置智能体（generateScenarioConfigAgent，REF）</li>
 * <li>作战意图分析过程（combatIntentAnalyzeProcedure，BASE）</li>
 * <li>作战计划生成过程（combatPlanGenerateProcedure，BASE）</li>
 * <li>作战意图分析结果（combatIntentAnalyzeResult，BASE）</li>
 * <li>作战计划生成结果（combatPlanGenerateResult，BASE）</li>
 * <li>想定配置结果（scenarioConfigResult，BASE）</li>
 * <li>敌方情报（diFangQingBao，BASE）</li>
 * <li>作战意图补充内容（combatIntentBuChongContent，BASE）</li>
 * <li>作战计划补充内容（combatPlanBuChongContent，BASE）</li>
 * <li>想定生成补充内容（xiangDingGenerateBuChongContent，BASE）</li>
 * <li>智能筹划态势地图（smartPlanningSituationMap，REF）</li>
 * <li>会话记录管理（sessionRecordManager，REF）</li>
 * </ul>
 */
@Schema(
        title = "智能筹划应用场景",
        description = "方圆对象类型：智能筹划应用场景"
)
@GromaMeta(
        id = "hC1vBfHTMO5wGNwivnD",
        zhName = "智能筹划应用场景",
        kind = "TYPE"
)
public class SmartPlanningAppSceneEntity extends BaseSimEntity implements SmartPlanningAppSceneReadOnly {
    private static final List<GromaMemberMeta> MEMBERS = List.of(new GromaMemberMeta("h7G2Y99o48YiqoNyHNT", "我方意图", "woFangYiTu", "BASE", "java.lang.String", ""), new GromaMemberMeta("9Nuxg3lgOfTyz26oUMB", "我方可用兵力", "woFangAvailableBingLi", "BASE", "java.lang.String", ""), new GromaMemberMeta("W1Y11iyvhMMwiIWyIzI", "约束", "yueShu", "BASE", "java.lang.String", ""), new GromaMemberMeta("3msLTeQk1yxnrrUDVgQ", "作战意图及情报信息", "combatIntentJiQingBaoInfo", "BASE", "java.lang.String", ""), new GromaMemberMeta("JWcMTvljXFWhj19wYfz", "智能筹划会话", "smartPlanningHuiHua", "BASE", "java.lang.String", ""), new GromaMemberMeta("3Kgm6syuRxTdlWwIy4h", "分析作战意图智能体", "analyzeCombatIntentAgent", "REF", "com.groma.models.smartplanningapplication.model.entity.CombatIntentAnalyzeAgentEntity", ""), new GromaMemberMeta("9QIfHczl1M7UwwG1A2S", "想定配置生成过程", "scenarioConfigGenerateProcedure", "BASE", "java.lang.String", ""), new GromaMemberMeta("1aIY5v8TLn4v8QrWb8H", "生成作战计划智能体", "generateCombatPlanAgent", "REF", "com.groma.models.smartplanningapplication.model.entity.CombatPlanGenerateAgentEntity", ""), new GromaMemberMeta("fb59Eq0VfysDAyHx7pO", "生成想定配置智能体", "generateScenarioConfigAgent", "REF", "com.groma.models.smartplanningapplication.model.entity.ScenarioConfigGenerateAgentEntity", ""), new GromaMemberMeta("h5gvzwFOwOkJwSzOrbB", "作战意图分析过程", "combatIntentAnalyzeProcedure", "BASE", "java.lang.String", ""), new GromaMemberMeta("e6lkrm9M9OT9W2KnnxC", "作战计划生成过程", "combatPlanGenerateProcedure", "BASE", "java.lang.String", ""), new GromaMemberMeta("a7ZiSJ531qHP3tAIGGH", "作战意图分析结果", "combatIntentAnalyzeResult", "BASE", "java.lang.String", ""), new GromaMemberMeta("y7qVuehQ5QTOl7AdO6n", "作战计划生成结果", "combatPlanGenerateResult", "BASE", "java.lang.String", ""), new GromaMemberMeta("cGNbwfMx4v4tv141JLa", "想定配置结果", "scenarioConfigResult", "BASE", "java.lang.String", ""), new GromaMemberMeta("rPw2lM2l3GgmPBlScXF", "敌方情报", "diFangQingBao", "BASE", "java.lang.String", ""), new GromaMemberMeta("kvivtEcp3rUKp00mdh0", "作战意图补充内容", "combatIntentBuChongContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("zbSKbkp4NGI89U7w0b7", "作战计划补充内容", "combatPlanBuChongContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("c9371b9f9a2f4a78bb7df696856c7dfe", "想定生成补充内容", "xiangDingGenerateBuChongContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("13f26153bfb3432b88c312b4f1a66da9", "智能筹划态势地图", "smartPlanningSituationMap", "REF", "com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity", ""), new GromaMemberMeta("550b5a96027b4879a9725870c3318723", "会话记录管理", "sessionRecordManager", "REF", "com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity", ""));

    /**
     * 我方意图（方圆属性成员原名：我方意图） 默认值：以色列空军几乎全部作战力量实施先发制人突然空袭。利用埃及清晨空中巡逻返航落地、防空网络临时关停、指挥链断裂的时间窗口，对埃及军用机场实施突然空袭，将埃及空军主力飞机摧毁于地面，夺取绝对制空权，为地面部队横扫西奈创造条件。
     * 目标在于摧毁停放在地面的飞机，使其在后续行动中丧失争夺制空权的可能.
     * 比尔阿勒塔马达：米格 - 17F “壁画 C”、米格 - 17PF “壁画 D”、米 - 4 “猎犬”、伊尔 - 14 “板条箱”
     * 比尔吉夫加法：米格 - 21F-13 “鱼窝 C”、米格 - 15 比斯 “柴捆 B”
     * 阿里什：米格 - 17F “壁画 C”、米格 - 17PF “壁画 D”
     * 杰贝勒利布尼：米格 - 21F-13 “鱼窝 C”、米格 - 15 比斯 “柴捆 B”
     * 阿布苏韦尔：米格 - 21F-13 “鱼窝 C”、伊尔 - 28 “小猎犬”
     * 贝尼苏韦夫：图 - 16 “獾”
     * 开罗西机场：图 - 16 “獾”、伊尔 - 28 “小猎犬”、米格 - 19S “农夫 C”、安 - 12 “幼狐”、伊尔 - 14 “板条箱”、C-47 “达科他”
     * 开罗国际机场：米格 - 21F-13 “鱼窝 C”
     * 法伊德：苏 - 7BMK “装配匠 A”、米格 - 21PF “鱼窝 D”、米格 - 21F-13 “鱼窝 C”、米格 - 19S “农夫 C”、米格 - 17F “壁画 C”、伊尔 - 28 “小猎犬”、伊尔 - 14 “板条箱”、安 - 12 “幼狐”
     * 因查斯：米格 - 21PF “鱼窝 D”、米格 - 21PFM “鱼窝 F”、米格 - 21F-13 “鱼窝 C”
     * 基布里特：米格 - 21PFM “鱼窝 F”、米格 - 17F “壁画 C”、米格 - 15 比斯 “柴捆 B”、伊尔 - 28 “小猎犬”
     * 赫尔格达：米格 - 19S “农夫 C”、伊尔 - 28 “小猎犬”、米 - 8 “河马 C”
     * 卢克索：图 - 16 “獾”、米格 - 17PF “壁画 D”、安 - 12 “幼狐”
     * 本次大规模空袭核心目标：将埃及空军主力摧毁于地面。
     * 条件允许情况下，拦截并击落阿米尔元帅与西德基・马哈茂德中将的专机。该机将从马扎机场飞往比尔塔马达，埃及当地时间约 07:00 升空。
     * 在西奈半岛、苏伊士运河东侧建立南北环形航线，实施进攻性电子对抗（ECM）。
     * 首要打击目标：机库、飞机掩体、停机坪，确保消灭地面停放战机。
     * 持续实施空袭，直至埃及空中力量全部被摧毁。
     */
    @Schema(
            title = "我方意图",
            description = "我方意图；默认值：以色列空军几乎全部作战力量实施先发制人突然空袭。利用埃及清晨空中巡逻返航落地、防空网络临时关停、指挥链断裂的时间窗口，对埃及军用机场实施突然空袭，将埃及空军主力飞机摧毁于地面，夺取绝对制空权，为地面部队横扫西奈创造条件。\n"
                            + "目标在于摧毁停放在地面的飞机，使其在后续行动中丧失争夺制空权的可能.\n"
                            + "比尔阿勒塔马达：米格 - 17F “壁画 C”、米格 - 17PF “壁画 D”、米 - 4 “猎犬”、伊尔 - 14 “板条箱”\n"
                            + "比尔吉夫加法：米格 - 21F-13 “鱼窝 C”、米格 - 15 比斯 “柴捆 B”\n"
                            + "阿里什：米格 - 17F “壁画 C”、米格 - 17PF “壁画 D”\n"
                            + "杰贝勒利布尼：米格 - 21F-13 “鱼窝 C”、米格 - 15 比斯 “柴捆 B”\n"
                            + "阿布苏韦尔：米格 - 21F-13 “鱼窝 C”、伊尔 - 28 “小猎犬”\n"
                            + "贝尼苏韦夫：图 - 16 “獾”\n"
                            + "开罗西机场：图 - 16 “獾”、伊尔 - 28 “小猎犬”、米格 - 19S “农夫 C”、安 - 12 “幼狐”、伊尔 - 14 “板条箱”、C-47 “达科他”\n"
                            + "开罗国际机场：米格 - 21F-13 “鱼窝 C”\n"
                            + "法伊德：苏 - 7BMK “装配匠 A”、米格 - 21PF “鱼窝 D”、米格 - 21F-13 “鱼窝 C”、米格 - 19S “农夫 C”、米格 - 17F “壁画 C”、伊尔 - 28 “小猎犬”、伊尔 - 14 “板条箱”、安 - 12 “幼狐”\n"
                            + "因查斯：米格 - 21PF “鱼窝 D”、米格 - 21PFM “鱼窝 F”、米格 - 21F-13 “鱼窝 C”\n"
                            + "基布里特：米格 - 21PFM “鱼窝 F”、米格 - 17F “壁画 C”、米格 - 15 比斯 “柴捆 B”、伊尔 - 28 “小猎犬”\n"
                            + "赫尔格达：米格 - 19S “农夫 C”、伊尔 - 28 “小猎犬”、米 - 8 “河马 C”\n"
                            + "卢克索：图 - 16 “獾”、米格 - 17PF “壁画 D”、安 - 12 “幼狐”\n"
                            + "本次大规模空袭核心目标：将埃及空军主力摧毁于地面。\n"
                            + "条件允许情况下，拦截并击落阿米尔元帅与西德基・马哈茂德中将的专机。该机将从马扎机场飞往比尔塔马达，埃及当地时间约 07:00 升空。\n"
                            + "在西奈半岛、苏伊士运河东侧建立南北环形航线，实施进攻性电子对抗（ECM）。\n"
                            + "首要打击目标：机库、飞机掩体、停机坪，确保消灭地面停放战机。\n"
                            + "持续实施空袭，直至埃及空中力量全部被摧毁。",
            example = "woFangYiTu"
    )
    @GromaMeta(
            id = "h7G2Y99o48YiqoNyHNT",
            zhName = "我方意图",
            kind = "FIELD"
    )
    private String woFangYiTu = "以色列空军几乎全部作战力量实施先发制人突然空袭。利用埃及清晨空中巡逻返航落地、防空网络临时关停、指挥链断裂的时间窗口，对埃及军用机场实施突然空袭，将埃及空军主力飞机摧毁于地面，夺取绝对制空权，为地面部队横扫西奈创造条件。\n"
            + "目标在于摧毁停放在地面的飞机，使其在后续行动中丧失争夺制空权的可能.\n"
            + "比尔阿勒塔马达：米格 - 17F “壁画 C”、米格 - 17PF “壁画 D”、米 - 4 “猎犬”、伊尔 - 14 “板条箱”\n"
            + "比尔吉夫加法：米格 - 21F-13 “鱼窝 C”、米格 - 15 比斯 “柴捆 B”\n"
            + "阿里什：米格 - 17F “壁画 C”、米格 - 17PF “壁画 D”\n"
            + "杰贝勒利布尼：米格 - 21F-13 “鱼窝 C”、米格 - 15 比斯 “柴捆 B”\n"
            + "阿布苏韦尔：米格 - 21F-13 “鱼窝 C”、伊尔 - 28 “小猎犬”\n"
            + "贝尼苏韦夫：图 - 16 “獾”\n"
            + "开罗西机场：图 - 16 “獾”、伊尔 - 28 “小猎犬”、米格 - 19S “农夫 C”、安 - 12 “幼狐”、伊尔 - 14 “板条箱”、C-47 “达科他”\n"
            + "开罗国际机场：米格 - 21F-13 “鱼窝 C”\n"
            + "法伊德：苏 - 7BMK “装配匠 A”、米格 - 21PF “鱼窝 D”、米格 - 21F-13 “鱼窝 C”、米格 - 19S “农夫 C”、米格 - 17F “壁画 C”、伊尔 - 28 “小猎犬”、伊尔 - 14 “板条箱”、安 - 12 “幼狐”\n"
            + "因查斯：米格 - 21PF “鱼窝 D”、米格 - 21PFM “鱼窝 F”、米格 - 21F-13 “鱼窝 C”\n"
            + "基布里特：米格 - 21PFM “鱼窝 F”、米格 - 17F “壁画 C”、米格 - 15 比斯 “柴捆 B”、伊尔 - 28 “小猎犬”\n"
            + "赫尔格达：米格 - 19S “农夫 C”、伊尔 - 28 “小猎犬”、米 - 8 “河马 C”\n"
            + "卢克索：图 - 16 “獾”、米格 - 17PF “壁画 D”、安 - 12 “幼狐”\n"
            + "本次大规模空袭核心目标：将埃及空军主力摧毁于地面。\n"
            + "条件允许情况下，拦截并击落阿米尔元帅与西德基・马哈茂德中将的专机。该机将从马扎机场飞往比尔塔马达，埃及当地时间约 07:00 升空。\n"
            + "在西奈半岛、苏伊士运河东侧建立南北环形航线，实施进攻性电子对抗（ECM）。\n"
            + "首要打击目标：机库、飞机掩体、停机坪，确保消灭地面停放战机。\n"
            + "持续实施空袭，直至埃及空中力量全部被摧毁。";

    /**
     * 我方可用兵力（方圆属性成员原名：我方可用兵力） 默认值：以色列空军战斗序列: 拉马特大卫空军基地,第 107 中队 暴风雨战斗机（20 架）,第 109 中队 神秘 IVA 战斗机（16 架）,第 110 中队 秃鹫 IIN（5 架）、秃鹫 IIBR（4 架）、秃鹫 IIA（10 架）,第 117 中队 幻影 IIICJ（22 架）、幻影 IIIBJ（2 架）;泰尔诺夫空军基地,第 109 中队 神秘 IVA 战斗机（8 架）,第 113 中队 暴风雨战斗机（20 架）,第 116 中队 神秘 IVA 战斗机（17 架）,第 119 中队 幻影 IIICJ（19 架）、幻影 IIIRJ（2 架）;哈措尔空军基地,第 101 中队 幻影 IIICJ（22 架）、幻影 IIIBJ（1 架）,第 105 中队 超级神秘 B.2（24 架）;罗德空军基地,第 107 中队 暴风雨战斗机（4 架）;哈泽里姆空军基地,第 147 中队 ;师教练机（45 架）;指挥控制,以色列空军司令部;电磁管控,有限电磁发射（Limited Emissions）;以色列空军适合打击跑道的弹药包括500kg常规炸弹、250kg常规炸弹、较重的反跑道炸弹（Olar Khad）、70kg反跑道炸弹、T-10火箭弹。口径更小的火箭弹、凝固汽油炸弹并不适合打击跑道。打击停放飞机采用30mm航炮弹;以色列空军 244 架 / 5 基地（各基地驻机构成与坐标）;机型与挂载能力、弹药清单（1200 磅反跑道弹/250 与 500kg 炸弹/68mm 火箭/R.530/蜻蜓）、各弹末速-杀伤半径-单发毁伤概率;本土 HAWK 14 连 + 预警雷达 11 部;地勤保障：周转 7.5 分钟/架，单机日出动 8 架次
     */
    @Schema(
            title = "我方可用兵力",
            description = "我方可用兵力；默认值：以色列空军战斗序列: 拉马特大卫空军基地,第 107 中队 暴风雨战斗机（20 架）,第 109 中队 神秘 IVA 战斗机（16 架）,第 110 中队 秃鹫 IIN（5 架）、秃鹫 IIBR（4 架）、秃鹫 IIA（10 架）,第 117 中队 幻影 IIICJ（22 架）、幻影 IIIBJ（2 架）;泰尔诺夫空军基地,第 109 中队 神秘 IVA 战斗机（8 架）,第 113 中队 暴风雨战斗机（20 架）,第 116 中队 神秘 IVA 战斗机（17 架）,第 119 中队 幻影 IIICJ（19 架）、幻影 IIIRJ（2 架）;哈措尔空军基地,第 101 中队 幻影 IIICJ（22 架）、幻影 IIIBJ（1 架）,第 105 中队 超级神秘 B.2（24 架）;罗德空军基地,第 107 中队 暴风雨战斗机（4 架）;哈泽里姆空军基地,第 147 中队 ;师教练机（45 架）;指挥控制,以色列空军司令部;电磁管控,有限电磁发射（Limited Emissions）;以色列空军适合打击跑道的弹药包括500kg常规炸弹、250kg常规炸弹、较重的反跑道炸弹（Olar Khad）、70kg反跑道炸弹、T-10火箭弹。口径更小的火箭弹、凝固汽油炸弹并不适合打击跑道。打击停放飞机采用30mm航炮弹;以色列空军 244 架 / 5 基地（各基地驻机构成与坐标）;机型与挂载能力、弹药清单（1200 磅反跑道弹/250 与 500kg 炸弹/68mm 火箭/R.530/蜻蜓）、各弹末速-杀伤半径-单发毁伤概率;本土 HAWK 14 连 + 预警雷达 11 部;地勤保障：周转 7.5 分钟/架，单机日出动 8 架次",
            example = "woFangAvailableBingLi"
    )
    @GromaMeta(
            id = "9Nuxg3lgOfTyz26oUMB",
            zhName = "我方可用兵力",
            kind = "FIELD"
    )
    private String woFangAvailableBingLi = "以色列空军战斗序列: 拉马特大卫空军基地,第 107 中队 暴风雨战斗机（20 架）,第 109 中队 神秘 IVA 战斗机（16 架）,第 110 中队 秃鹫 IIN（5 架）、秃鹫 IIBR（4 架）、秃鹫 IIA（10 架）,第 117 中队 幻影 IIICJ（22 架）、幻影 IIIBJ（2 架）;泰尔诺夫空军基地,第 109 中队 神秘 IVA 战斗机（8 架）,第 113 中队 暴风雨战斗机（20 架）,第 116 中队 神秘 IVA 战斗机（17 架）,第 119 中队 幻影 IIICJ（19 架）、幻影 IIIRJ（2 架）;哈措尔空军基地,第 101 中队 幻影 IIICJ（22 架）、幻影 IIIBJ（1 架）,第 105 中队 超级神秘 B.2（24 架）;罗德空军基地,第 107 中队 暴风雨战斗机（4 架）;哈泽里姆空军基地,第 147 中队 ;师教练机（45 架）;指挥控制,以色列空军司令部;电磁管控,有限电磁发射（Limited Emissions）;以色列空军适合打击跑道的弹药包括500kg常规炸弹、250kg常规炸弹、较重的反跑道炸弹（Olar Khad）、70kg反跑道炸弹、T-10火箭弹。口径更小的火箭弹、凝固汽油炸弹并不适合打击跑道。打击停放飞机采用30mm航炮弹;以色列空军 244 架 / 5 基地（各基地驻机构成与坐标）;机型与挂载能力、弹药清单（1200 磅反跑道弹/250 与 500kg 炸弹/68mm 火箭/R.530/蜻蜓）、各弹末速-杀伤半径-单发毁伤概率;本土 HAWK 14 连 + 预警雷达 11 部;地勤保障：周转 7.5 分钟/架，单机日出动 8 架次";

    /**
     * 约束（方圆属性成员原名：约束） 默认值：全程时间窗口三小时,突然性为计划成立前提.
     * 以色列国土狭长，缺乏纵深。东部为海岸平原，西部与约旦接壤，边境为约旦大裂谷，中部为内格夫沙漠。埃及沙漠与半沙漠占全国95%，其中西奈半岛为沙漠，东部为阿拉伯沙漠，西部为利比亚沙漠。
     * 日期 / 时间：1967 年 6 月 5 日 当地时间 07:00:00
     * 地点：埃及 —— 西奈半岛
     * 时长：3 小时
     * 以色列作为蓝方;埃及作为红方; 可操控阵营：以色列
     */
    @Schema(
            title = "约束",
            description = "约束；默认值：全程时间窗口三小时,突然性为计划成立前提.\n"
                            + "以色列国土狭长，缺乏纵深。东部为海岸平原，西部与约旦接壤，边境为约旦大裂谷，中部为内格夫沙漠。埃及沙漠与半沙漠占全国95%，其中西奈半岛为沙漠，东部为阿拉伯沙漠，西部为利比亚沙漠。\n"
                            + "日期 / 时间：1967 年 6 月 5 日 当地时间 07:00:00\n"
                            + "地点：埃及 —— 西奈半岛\n"
                            + "时长：3 小时\n"
                            + "以色列作为蓝方;埃及作为红方; 可操控阵营：以色列",
            example = "yueShu"
    )
    @GromaMeta(
            id = "W1Y11iyvhMMwiIWyIzI",
            zhName = "约束",
            kind = "FIELD"
    )
    private String yueShu = "全程时间窗口三小时,突然性为计划成立前提.\n"
            + "以色列国土狭长，缺乏纵深。东部为海岸平原，西部与约旦接壤，边境为约旦大裂谷，中部为内格夫沙漠。埃及沙漠与半沙漠占全国95%，其中西奈半岛为沙漠，东部为阿拉伯沙漠，西部为利比亚沙漠。\n"
            + "日期 / 时间：1967 年 6 月 5 日 当地时间 07:00:00\n"
            + "地点：埃及 —— 西奈半岛\n"
            + "时长：3 小时\n"
            + "以色列作为蓝方;埃及作为红方; 可操控阵营：以色列";

    /**
     * 作战意图及情报信息（方圆属性成员原名：作战意图及情报信息）
     */
    @Schema(
            title = "作战意图及情报信息",
            description = "作战意图及情报信息",
            example = "combatIntentJiQingBaoInfo"
    )
    @GromaMeta(
            id = "3msLTeQk1yxnrrUDVgQ",
            zhName = "作战意图及情报信息",
            kind = "FIELD"
    )
    private String combatIntentJiQingBaoInfo = "";

    /**
     * 智能筹划会话（方圆属性成员原名：智能筹划会话）
     */
    @Schema(
            title = "智能筹划会话",
            description = "智能筹划会话",
            example = "smartPlanningHuiHua"
    )
    @GromaMeta(
            id = "JWcMTvljXFWhj19wYfz",
            zhName = "智能筹划会话",
            kind = "FIELD"
    )
    private String smartPlanningHuiHua = "";

    /**
     * 分析作战意图智能体（方圆对象成员原名：分析作战意图智能体）
     */
    @Schema(
            title = "分析作战意图智能体",
            description = "分析作战意图智能体",
            example = "analyzeCombatIntentAgent_01"
    )
    @GromaMeta(
            id = "3Kgm6syuRxTdlWwIy4h",
            zhName = "分析作战意图智能体",
            kind = "FIELD"
    )
    private CombatIntentAnalyzeAgentEntity analyzeCombatIntentAgent = null;

    /**
     * 想定配置生成过程（方圆属性成员原名：想定配置生成过程）
     */
    @Schema(
            title = "想定配置生成过程",
            description = "想定配置生成过程",
            example = "scenarioConfigGenerateProcedure"
    )
    @GromaMeta(
            id = "9QIfHczl1M7UwwG1A2S",
            zhName = "想定配置生成过程",
            kind = "FIELD"
    )
    private String scenarioConfigGenerateProcedure = "";

    /**
     * 生成作战计划智能体（方圆对象成员原名：生成作战计划智能体）
     */
    @Schema(
            title = "生成作战计划智能体",
            description = "生成作战计划智能体",
            example = "generateCombatPlanAgent_01"
    )
    @GromaMeta(
            id = "1aIY5v8TLn4v8QrWb8H",
            zhName = "生成作战计划智能体",
            kind = "FIELD"
    )
    private CombatPlanGenerateAgentEntity generateCombatPlanAgent = null;

    /**
     * 生成想定配置智能体（方圆对象成员原名：生成想定配置智能体）
     */
    @Schema(
            title = "生成想定配置智能体",
            description = "生成想定配置智能体",
            example = "generateScenarioConfigAgent_01"
    )
    @GromaMeta(
            id = "fb59Eq0VfysDAyHx7pO",
            zhName = "生成想定配置智能体",
            kind = "FIELD"
    )
    private ScenarioConfigGenerateAgentEntity generateScenarioConfigAgent = null;

    /**
     * 作战意图分析过程（方圆属性成员原名：作战意图分析过程）
     */
    @Schema(
            title = "作战意图分析过程",
            description = "作战意图分析过程",
            example = "combatIntentAnalyzeProcedure"
    )
    @GromaMeta(
            id = "h5gvzwFOwOkJwSzOrbB",
            zhName = "作战意图分析过程",
            kind = "FIELD"
    )
    private String combatIntentAnalyzeProcedure = "";

    /**
     * 作战计划生成过程（方圆属性成员原名：作战计划生成过程）
     */
    @Schema(
            title = "作战计划生成过程",
            description = "作战计划生成过程",
            example = "combatPlanGenerateProcedure"
    )
    @GromaMeta(
            id = "e6lkrm9M9OT9W2KnnxC",
            zhName = "作战计划生成过程",
            kind = "FIELD"
    )
    private String combatPlanGenerateProcedure = "";

    /**
     * 作战意图分析结果（方圆属性成员原名：作战意图分析结果）
     */
    @Schema(
            title = "作战意图分析结果",
            description = "作战意图分析结果",
            example = "combatIntentAnalyzeResult"
    )
    @GromaMeta(
            id = "a7ZiSJ531qHP3tAIGGH",
            zhName = "作战意图分析结果",
            kind = "FIELD"
    )
    private String combatIntentAnalyzeResult = "";

    /**
     * 作战计划生成结果（方圆属性成员原名：作战计划生成结果）
     */
    @Schema(
            title = "作战计划生成结果",
            description = "作战计划生成结果",
            example = "combatPlanGenerateResult"
    )
    @GromaMeta(
            id = "y7qVuehQ5QTOl7AdO6n",
            zhName = "作战计划生成结果",
            kind = "FIELD"
    )
    private String combatPlanGenerateResult = "";

    /**
     * 想定配置结果（方圆属性成员原名：想定配置结果）
     */
    @Schema(
            title = "想定配置结果",
            description = "想定配置结果",
            example = "scenarioConfigResult"
    )
    @GromaMeta(
            id = "cGNbwfMx4v4tv141JLa",
            zhName = "想定配置结果",
            kind = "FIELD"
    )
    private String scenarioConfigResult = "";

    /**
     * 敌方情报（方圆属性成员原名：敌方情报） 默认值：一、兵力部署
     *   - 埃及 15 个军用机场的全部坐标与平面布局：跑道条数与长度、滑行道、停机坪机位分布、机库/油库/弹药库/塔台位置
     *   - 各机场驻机逐机位构成与数量：总数 563 架，每型每机场几架、停在哪个机位
     *   - 停放方式：露天成排、无加固机堡、机头朝跑道、同排间距 60-80m / 排间 120-150m
     *   - 图-16 集中于 3 个机场：开罗西 20、贝尼苏韦夫 16、卢克索 16——战略轰炸力量的精确位置
     *   - 运输机/直升机/侦察机的分布（An-12、IL-14、Mi-4/8 的机场归属）
     *
     *   二、防空体系
     *   - SA-2 导弹营 37 个营的阵位坐标；SA-2 性能参数（射程 29km/射高 25km/最低有效射高、命中概率)
     *   - 高炮网部署：100mm KS-19 营 54 个、57mm 营 54 个的阵地分布区域（运河区/开罗区/西奈各机场）
     *   - 预警雷达站 13 部 Bar Lock 的位置与天线朝向（朝东）——位置由侦听定位，朝向由航拍判读；“西向地中海低空为探测盲区”是以方依据朝向几何自行推算的结论
     *
     *   三、指挥与活动规律
     *   - 每日清晨巡逻规律：巡逻机队起飞时段、例行航线、07:45 前后返航落地、飞行员随后离机早餐——多日重复确认的作息
     *   - 埃军防空操作习惯：高官专机在空期间防空网关机（防误击条令）——由以往多次侦听到的“雷达辐射消失与专机飞行时间吻合”归纳
     *   - 指挥链：总参谋长/元帅的行程习惯，无线电密码前一日刚更换（侦听发现通信量骤变）
     *   - 埃军紧急起飞条令：从警报到升空需 15-30 分钟，且完全依赖跑道完好
     *   - 埃雷达员对以军例行清晨出海巡逻的判读已模式化（“今日如常”心态）——侦听/试探飞行确认
     *
     *   四、当日实时情报
     *   - 今日巡逻规律与往日一致（已升空巡逻队，可判读“今日如常”）
     *   - 元帅专机（An-12）今日 07:00 自马扎起飞、飞往比尔塔马达、巡航 1500ft
     *
     *   五、情报边界（以方不知道的 / 属于假设）
     *   - 防空关停的确切持续时长
     *   - 埃及当日的部署是否有临时变更
     *   - 约旦/叙利亚的实时反应 
     *   - 跑道被切断后埃机的实际升空成功率
     */
    @Schema(
            title = "敌方情报",
            description = "敌方情报；默认值：一、兵力部署\n"
                            + "  - 埃及 15 个军用机场的全部坐标与平面布局：跑道条数与长度、滑行道、停机坪机位分布、机库/油库/弹药库/塔台位置\n"
                            + "  - 各机场驻机逐机位构成与数量：总数 563 架，每型每机场几架、停在哪个机位\n"
                            + "  - 停放方式：露天成排、无加固机堡、机头朝跑道、同排间距 60-80m / 排间 120-150m\n"
                            + "  - 图-16 集中于 3 个机场：开罗西 20、贝尼苏韦夫 16、卢克索 16——战略轰炸力量的精确位置\n"
                            + "  - 运输机/直升机/侦察机的分布（An-12、IL-14、Mi-4/8 的机场归属）\n"
                            + "\n"
                            + "  二、防空体系\n"
                            + "  - SA-2 导弹营 37 个营的阵位坐标；SA-2 性能参数（射程 29km/射高 25km/最低有效射高、命中概率)\n"
                            + "  - 高炮网部署：100mm KS-19 营 54 个、57mm 营 54 个的阵地分布区域（运河区/开罗区/西奈各机场）\n"
                            + "  - 预警雷达站 13 部 Bar Lock 的位置与天线朝向（朝东）——位置由侦听定位，朝向由航拍判读；“西向地中海低空为探测盲区”是以方依据朝向几何自行推算的结论\n"
                            + "\n"
                            + "  三、指挥与活动规律\n"
                            + "  - 每日清晨巡逻规律：巡逻机队起飞时段、例行航线、07:45 前后返航落地、飞行员随后离机早餐——多日重复确认的作息\n"
                            + "  - 埃军防空操作习惯：高官专机在空期间防空网关机（防误击条令）——由以往多次侦听到的“雷达辐射消失与专机飞行时间吻合”归纳\n"
                            + "  - 指挥链：总参谋长/元帅的行程习惯，无线电密码前一日刚更换（侦听发现通信量骤变）\n"
                            + "  - 埃军紧急起飞条令：从警报到升空需 15-30 分钟，且完全依赖跑道完好\n"
                            + "  - 埃雷达员对以军例行清晨出海巡逻的判读已模式化（“今日如常”心态）——侦听/试探飞行确认\n"
                            + "\n"
                            + "  四、当日实时情报\n"
                            + "  - 今日巡逻规律与往日一致（已升空巡逻队，可判读“今日如常”）\n"
                            + "  - 元帅专机（An-12）今日 07:00 自马扎起飞、飞往比尔塔马达、巡航 1500ft\n"
                            + "\n"
                            + "  五、情报边界（以方不知道的 / 属于假设）\n"
                            + "  - 防空关停的确切持续时长\n"
                            + "  - 埃及当日的部署是否有临时变更\n"
                            + "  - 约旦/叙利亚的实时反应 \n"
                            + "  - 跑道被切断后埃机的实际升空成功率",
            example = "diFangQingBao"
    )
    @GromaMeta(
            id = "rPw2lM2l3GgmPBlScXF",
            zhName = "敌方情报",
            kind = "FIELD"
    )
    private String diFangQingBao = "一、兵力部署\n"
            + "  - 埃及 15 个军用机场的全部坐标与平面布局：跑道条数与长度、滑行道、停机坪机位分布、机库/油库/弹药库/塔台位置\n"
            + "  - 各机场驻机逐机位构成与数量：总数 563 架，每型每机场几架、停在哪个机位\n"
            + "  - 停放方式：露天成排、无加固机堡、机头朝跑道、同排间距 60-80m / 排间 120-150m\n"
            + "  - 图-16 集中于 3 个机场：开罗西 20、贝尼苏韦夫 16、卢克索 16——战略轰炸力量的精确位置\n"
            + "  - 运输机/直升机/侦察机的分布（An-12、IL-14、Mi-4/8 的机场归属）\n"
            + "\n"
            + "  二、防空体系\n"
            + "  - SA-2 导弹营 37 个营的阵位坐标；SA-2 性能参数（射程 29km/射高 25km/最低有效射高、命中概率)\n"
            + "  - 高炮网部署：100mm KS-19 营 54 个、57mm 营 54 个的阵地分布区域（运河区/开罗区/西奈各机场）\n"
            + "  - 预警雷达站 13 部 Bar Lock 的位置与天线朝向（朝东）——位置由侦听定位，朝向由航拍判读；“西向地中海低空为探测盲区”是以方依据朝向几何自行推算的结论\n"
            + "\n"
            + "  三、指挥与活动规律\n"
            + "  - 每日清晨巡逻规律：巡逻机队起飞时段、例行航线、07:45 前后返航落地、飞行员随后离机早餐——多日重复确认的作息\n"
            + "  - 埃军防空操作习惯：高官专机在空期间防空网关机（防误击条令）——由以往多次侦听到的“雷达辐射消失与专机飞行时间吻合”归纳\n"
            + "  - 指挥链：总参谋长/元帅的行程习惯，无线电密码前一日刚更换（侦听发现通信量骤变）\n"
            + "  - 埃军紧急起飞条令：从警报到升空需 15-30 分钟，且完全依赖跑道完好\n"
            + "  - 埃雷达员对以军例行清晨出海巡逻的判读已模式化（“今日如常”心态）——侦听/试探飞行确认\n"
            + "\n"
            + "  四、当日实时情报\n"
            + "  - 今日巡逻规律与往日一致（已升空巡逻队，可判读“今日如常”）\n"
            + "  - 元帅专机（An-12）今日 07:00 自马扎起飞、飞往比尔塔马达、巡航 1500ft\n"
            + "\n"
            + "  五、情报边界（以方不知道的 / 属于假设）\n"
            + "  - 防空关停的确切持续时长\n"
            + "  - 埃及当日的部署是否有临时变更\n"
            + "  - 约旦/叙利亚的实时反应 \n"
            + "  - 跑道被切断后埃机的实际升空成功率";

    /**
     * 作战意图补充内容（方圆属性成员原名：作战意图补充内容）
     */
    @Schema(
            title = "作战意图补充内容",
            description = "作战意图补充内容",
            example = "combatIntentBuChongContent"
    )
    @GromaMeta(
            id = "kvivtEcp3rUKp00mdh0",
            zhName = "作战意图补充内容",
            kind = "FIELD"
    )
    private String combatIntentBuChongContent = "";

    /**
     * 作战计划补充内容（方圆属性成员原名：作战计划补充内容）
     */
    @Schema(
            title = "作战计划补充内容",
            description = "作战计划补充内容",
            example = "combatPlanBuChongContent"
    )
    @GromaMeta(
            id = "zbSKbkp4NGI89U7w0b7",
            zhName = "作战计划补充内容",
            kind = "FIELD"
    )
    private String combatPlanBuChongContent = "";

    /**
     * 想定生成补充内容（方圆属性成员原名：想定生成补充内容）
     */
    @Schema(
            title = "想定生成补充内容",
            description = "想定生成补充内容",
            example = "xiangDingGenerateBuChongContent"
    )
    @GromaMeta(
            id = "c9371b9f9a2f4a78bb7df696856c7dfe",
            zhName = "想定生成补充内容",
            kind = "FIELD"
    )
    private String xiangDingGenerateBuChongContent = "";

    /**
     * 智能筹划态势地图（方圆对象成员原名：智能筹划态势地图）
     */
    @Schema(
            title = "智能筹划态势地图",
            description = "智能筹划态势地图",
            example = "smartPlanningSituationMap_01"
    )
    @GromaMeta(
            id = "13f26153bfb3432b88c312b4f1a66da9",
            zhName = "智能筹划态势地图",
            kind = "FIELD"
    )
    private SmartPlanningSituationMapEntity smartPlanningSituationMap = null;

    /**
     * 会话记录管理（方圆对象成员原名：会话记录管理）
     */
    @Schema(
            title = "会话记录管理",
            description = "会话记录管理",
            example = "sessionRecordManager_01"
    )
    @GromaMeta(
            id = "550b5a96027b4879a9725870c3318723",
            zhName = "会话记录管理",
            kind = "FIELD"
    )
    private SessionRecordManagerEntity sessionRecordManager = null;

    /**
     * @param instanceId 实例标识（命名实例取画布对象实体 id，运行期生成的对象由世界上下文分配）
     */
    public SmartPlanningAppSceneEntity(String instanceId) {
        super(instanceId);
    }

    @Override
    public String getTypeCode() {
        return "SmartPlanningAppScene";
    }

    @Override
    public String getTypeZhName() {
        return "智能筹划应用场景";
    }

    @Override
    public List<GromaMemberMeta> memberMetas() {
        return MEMBERS;
    }

    @Override
    public String getWoFangYiTu() {
        return this.woFangYiTu;
    }

    /**
     * 写入我方意图并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setWoFangYiTu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.woFangYiTu, value)) {
            return;
        }
        String before = this.woFangYiTu;
        this.woFangYiTu = value;
        markDirty(0);
        ctx.onMemberChanged(this, "h7G2Y99o48YiqoNyHNT", before, value);
    }

    /**
     * 直接写入我方意图（不发事件；仅用于初始化与对象创建期）
     */
    public void setWoFangYiTu(String value) {
        this.woFangYiTu = value;
    }

    @Override
    public String getWoFangAvailableBingLi() {
        return this.woFangAvailableBingLi;
    }

    /**
     * 写入我方可用兵力并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setWoFangAvailableBingLi(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.woFangAvailableBingLi, value)) {
            return;
        }
        String before = this.woFangAvailableBingLi;
        this.woFangAvailableBingLi = value;
        markDirty(1);
        ctx.onMemberChanged(this, "9Nuxg3lgOfTyz26oUMB", before, value);
    }

    /**
     * 直接写入我方可用兵力（不发事件；仅用于初始化与对象创建期）
     */
    public void setWoFangAvailableBingLi(String value) {
        this.woFangAvailableBingLi = value;
    }

    @Override
    public String getYueShu() {
        return this.yueShu;
    }

    /**
     * 写入约束并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setYueShu(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.yueShu, value)) {
            return;
        }
        String before = this.yueShu;
        this.yueShu = value;
        markDirty(2);
        ctx.onMemberChanged(this, "W1Y11iyvhMMwiIWyIzI", before, value);
    }

    /**
     * 直接写入约束（不发事件；仅用于初始化与对象创建期）
     */
    public void setYueShu(String value) {
        this.yueShu = value;
    }

    @Override
    public String getCombatIntentJiQingBaoInfo() {
        return this.combatIntentJiQingBaoInfo;
    }

    /**
     * 写入作战意图及情报信息并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCombatIntentJiQingBaoInfo(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.combatIntentJiQingBaoInfo, value)) {
            return;
        }
        String before = this.combatIntentJiQingBaoInfo;
        this.combatIntentJiQingBaoInfo = value;
        markDirty(3);
        ctx.onMemberChanged(this, "3msLTeQk1yxnrrUDVgQ", before, value);
    }

    /**
     * 直接写入作战意图及情报信息（不发事件；仅用于初始化与对象创建期）
     */
    public void setCombatIntentJiQingBaoInfo(String value) {
        this.combatIntentJiQingBaoInfo = value;
    }

    @Override
    public String getSmartPlanningHuiHua() {
        return this.smartPlanningHuiHua;
    }

    /**
     * 写入智能筹划会话并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSmartPlanningHuiHua(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.smartPlanningHuiHua, value)) {
            return;
        }
        String before = this.smartPlanningHuiHua;
        this.smartPlanningHuiHua = value;
        markDirty(4);
        ctx.onMemberChanged(this, "JWcMTvljXFWhj19wYfz", before, value);
    }

    /**
     * 直接写入智能筹划会话（不发事件；仅用于初始化与对象创建期）
     */
    public void setSmartPlanningHuiHua(String value) {
        this.smartPlanningHuiHua = value;
    }

    @Override
    public CombatIntentAnalyzeAgentEntity getAnalyzeCombatIntentAgent() {
        return this.analyzeCombatIntentAgent;
    }

    /**
     * 写入分析作战意图智能体并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setAnalyzeCombatIntentAgent(CombatIntentAnalyzeAgentEntity value,
            GromaWorldContext ctx) {
        if (this.analyzeCombatIntentAgent == value) {
            return;
        }
        CombatIntentAnalyzeAgentEntity before = this.analyzeCombatIntentAgent;
        this.analyzeCombatIntentAgent = value;
        markDirty(5);
        ctx.onMemberChanged(this, "3Kgm6syuRxTdlWwIy4h", before, value);
    }

    @Override
    public String getScenarioConfigGenerateProcedure() {
        return this.scenarioConfigGenerateProcedure;
    }

    /**
     * 写入想定配置生成过程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setScenarioConfigGenerateProcedure(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.scenarioConfigGenerateProcedure, value)) {
            return;
        }
        String before = this.scenarioConfigGenerateProcedure;
        this.scenarioConfigGenerateProcedure = value;
        markDirty(6);
        ctx.onMemberChanged(this, "9QIfHczl1M7UwwG1A2S", before, value);
    }

    /**
     * 直接写入想定配置生成过程（不发事件；仅用于初始化与对象创建期）
     */
    public void setScenarioConfigGenerateProcedure(String value) {
        this.scenarioConfigGenerateProcedure = value;
    }

    @Override
    public CombatPlanGenerateAgentEntity getGenerateCombatPlanAgent() {
        return this.generateCombatPlanAgent;
    }

    /**
     * 写入生成作战计划智能体并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGenerateCombatPlanAgent(CombatPlanGenerateAgentEntity value,
            GromaWorldContext ctx) {
        if (this.generateCombatPlanAgent == value) {
            return;
        }
        CombatPlanGenerateAgentEntity before = this.generateCombatPlanAgent;
        this.generateCombatPlanAgent = value;
        markDirty(7);
        ctx.onMemberChanged(this, "1aIY5v8TLn4v8QrWb8H", before, value);
    }

    @Override
    public ScenarioConfigGenerateAgentEntity getGenerateScenarioConfigAgent() {
        return this.generateScenarioConfigAgent;
    }

    /**
     * 写入生成想定配置智能体并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setGenerateScenarioConfigAgent(ScenarioConfigGenerateAgentEntity value,
            GromaWorldContext ctx) {
        if (this.generateScenarioConfigAgent == value) {
            return;
        }
        ScenarioConfigGenerateAgentEntity before = this.generateScenarioConfigAgent;
        this.generateScenarioConfigAgent = value;
        markDirty(8);
        ctx.onMemberChanged(this, "fb59Eq0VfysDAyHx7pO", before, value);
    }

    @Override
    public String getCombatIntentAnalyzeProcedure() {
        return this.combatIntentAnalyzeProcedure;
    }

    /**
     * 写入作战意图分析过程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCombatIntentAnalyzeProcedure(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.combatIntentAnalyzeProcedure, value)) {
            return;
        }
        String before = this.combatIntentAnalyzeProcedure;
        this.combatIntentAnalyzeProcedure = value;
        markDirty(9);
        ctx.onMemberChanged(this, "h5gvzwFOwOkJwSzOrbB", before, value);
    }

    /**
     * 直接写入作战意图分析过程（不发事件；仅用于初始化与对象创建期）
     */
    public void setCombatIntentAnalyzeProcedure(String value) {
        this.combatIntentAnalyzeProcedure = value;
    }

    @Override
    public String getCombatPlanGenerateProcedure() {
        return this.combatPlanGenerateProcedure;
    }

    /**
     * 写入作战计划生成过程并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCombatPlanGenerateProcedure(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.combatPlanGenerateProcedure, value)) {
            return;
        }
        String before = this.combatPlanGenerateProcedure;
        this.combatPlanGenerateProcedure = value;
        markDirty(10);
        ctx.onMemberChanged(this, "e6lkrm9M9OT9W2KnnxC", before, value);
    }

    /**
     * 直接写入作战计划生成过程（不发事件；仅用于初始化与对象创建期）
     */
    public void setCombatPlanGenerateProcedure(String value) {
        this.combatPlanGenerateProcedure = value;
    }

    @Override
    public String getCombatIntentAnalyzeResult() {
        return this.combatIntentAnalyzeResult;
    }

    /**
     * 写入作战意图分析结果并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCombatIntentAnalyzeResult(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.combatIntentAnalyzeResult, value)) {
            return;
        }
        String before = this.combatIntentAnalyzeResult;
        this.combatIntentAnalyzeResult = value;
        markDirty(11);
        ctx.onMemberChanged(this, "a7ZiSJ531qHP3tAIGGH", before, value);
    }

    /**
     * 直接写入作战意图分析结果（不发事件；仅用于初始化与对象创建期）
     */
    public void setCombatIntentAnalyzeResult(String value) {
        this.combatIntentAnalyzeResult = value;
    }

    @Override
    public String getCombatPlanGenerateResult() {
        return this.combatPlanGenerateResult;
    }

    /**
     * 写入作战计划生成结果并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCombatPlanGenerateResult(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.combatPlanGenerateResult, value)) {
            return;
        }
        String before = this.combatPlanGenerateResult;
        this.combatPlanGenerateResult = value;
        markDirty(12);
        ctx.onMemberChanged(this, "y7qVuehQ5QTOl7AdO6n", before, value);
    }

    /**
     * 直接写入作战计划生成结果（不发事件；仅用于初始化与对象创建期）
     */
    public void setCombatPlanGenerateResult(String value) {
        this.combatPlanGenerateResult = value;
    }

    @Override
    public String getScenarioConfigResult() {
        return this.scenarioConfigResult;
    }

    /**
     * 写入想定配置结果并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setScenarioConfigResult(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.scenarioConfigResult, value)) {
            return;
        }
        String before = this.scenarioConfigResult;
        this.scenarioConfigResult = value;
        markDirty(13);
        ctx.onMemberChanged(this, "cGNbwfMx4v4tv141JLa", before, value);
    }

    /**
     * 直接写入想定配置结果（不发事件；仅用于初始化与对象创建期）
     */
    public void setScenarioConfigResult(String value) {
        this.scenarioConfigResult = value;
    }

    @Override
    public String getDiFangQingBao() {
        return this.diFangQingBao;
    }

    /**
     * 写入敌方情报并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setDiFangQingBao(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.diFangQingBao, value)) {
            return;
        }
        String before = this.diFangQingBao;
        this.diFangQingBao = value;
        markDirty(14);
        ctx.onMemberChanged(this, "rPw2lM2l3GgmPBlScXF", before, value);
    }

    /**
     * 直接写入敌方情报（不发事件；仅用于初始化与对象创建期）
     */
    public void setDiFangQingBao(String value) {
        this.diFangQingBao = value;
    }

    @Override
    public String getCombatIntentBuChongContent() {
        return this.combatIntentBuChongContent;
    }

    /**
     * 写入作战意图补充内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCombatIntentBuChongContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.combatIntentBuChongContent, value)) {
            return;
        }
        String before = this.combatIntentBuChongContent;
        this.combatIntentBuChongContent = value;
        markDirty(15);
        ctx.onMemberChanged(this, "kvivtEcp3rUKp00mdh0", before, value);
    }

    /**
     * 直接写入作战意图补充内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setCombatIntentBuChongContent(String value) {
        this.combatIntentBuChongContent = value;
    }

    @Override
    public String getCombatPlanBuChongContent() {
        return this.combatPlanBuChongContent;
    }

    /**
     * 写入作战计划补充内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setCombatPlanBuChongContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.combatPlanBuChongContent, value)) {
            return;
        }
        String before = this.combatPlanBuChongContent;
        this.combatPlanBuChongContent = value;
        markDirty(16);
        ctx.onMemberChanged(this, "zbSKbkp4NGI89U7w0b7", before, value);
    }

    /**
     * 直接写入作战计划补充内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setCombatPlanBuChongContent(String value) {
        this.combatPlanBuChongContent = value;
    }

    @Override
    public String getXiangDingGenerateBuChongContent() {
        return this.xiangDingGenerateBuChongContent;
    }

    /**
     * 写入想定生成补充内容并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setXiangDingGenerateBuChongContent(String value, GromaWorldContext ctx) {
        if (java.util.Objects.equals(this.xiangDingGenerateBuChongContent, value)) {
            return;
        }
        String before = this.xiangDingGenerateBuChongContent;
        this.xiangDingGenerateBuChongContent = value;
        markDirty(17);
        ctx.onMemberChanged(this, "c9371b9f9a2f4a78bb7df696856c7dfe", before, value);
    }

    /**
     * 直接写入想定生成补充内容（不发事件；仅用于初始化与对象创建期）
     */
    public void setXiangDingGenerateBuChongContent(String value) {
        this.xiangDingGenerateBuChongContent = value;
    }

    @Override
    public SmartPlanningSituationMapEntity getSmartPlanningSituationMap() {
        return this.smartPlanningSituationMap;
    }

    /**
     * 写入智能筹划态势地图并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSmartPlanningSituationMap(SmartPlanningSituationMapEntity value,
            GromaWorldContext ctx) {
        if (this.smartPlanningSituationMap == value) {
            return;
        }
        SmartPlanningSituationMapEntity before = this.smartPlanningSituationMap;
        this.smartPlanningSituationMap = value;
        markDirty(18);
        ctx.onMemberChanged(this, "13f26153bfb3432b88c312b4f1a66da9", before, value);
    }

    @Override
    public SessionRecordManagerEntity getSessionRecordManager() {
        return this.sessionRecordManager;
    }

    /**
     * 写入会话记录管理并发出对应事件（初始化静默期与对象创建期间不发事件）
     */
    public void setSessionRecordManager(SessionRecordManagerEntity value, GromaWorldContext ctx) {
        if (this.sessionRecordManager == value) {
            return;
        }
        SessionRecordManagerEntity before = this.sessionRecordManager;
        this.sessionRecordManager = value;
        markDirty(19);
        ctx.onMemberChanged(this, "550b5a96027b4879a9725870c3318723", before, value);
    }

    @Override
    public Object getMemberValue(String token) {
        switch (token) {
            case "h7G2Y99o48YiqoNyHNT" -> {
                return this.woFangYiTu;
            }
            case "9Nuxg3lgOfTyz26oUMB" -> {
                return this.woFangAvailableBingLi;
            }
            case "W1Y11iyvhMMwiIWyIzI" -> {
                return this.yueShu;
            }
            case "3msLTeQk1yxnrrUDVgQ" -> {
                return this.combatIntentJiQingBaoInfo;
            }
            case "JWcMTvljXFWhj19wYfz" -> {
                return this.smartPlanningHuiHua;
            }
            case "3Kgm6syuRxTdlWwIy4h" -> {
                return this.analyzeCombatIntentAgent;
            }
            case "9QIfHczl1M7UwwG1A2S" -> {
                return this.scenarioConfigGenerateProcedure;
            }
            case "1aIY5v8TLn4v8QrWb8H" -> {
                return this.generateCombatPlanAgent;
            }
            case "fb59Eq0VfysDAyHx7pO" -> {
                return this.generateScenarioConfigAgent;
            }
            case "h5gvzwFOwOkJwSzOrbB" -> {
                return this.combatIntentAnalyzeProcedure;
            }
            case "e6lkrm9M9OT9W2KnnxC" -> {
                return this.combatPlanGenerateProcedure;
            }
            case "a7ZiSJ531qHP3tAIGGH" -> {
                return this.combatIntentAnalyzeResult;
            }
            case "y7qVuehQ5QTOl7AdO6n" -> {
                return this.combatPlanGenerateResult;
            }
            case "cGNbwfMx4v4tv141JLa" -> {
                return this.scenarioConfigResult;
            }
            case "rPw2lM2l3GgmPBlScXF" -> {
                return this.diFangQingBao;
            }
            case "kvivtEcp3rUKp00mdh0" -> {
                return this.combatIntentBuChongContent;
            }
            case "zbSKbkp4NGI89U7w0b7" -> {
                return this.combatPlanBuChongContent;
            }
            case "c9371b9f9a2f4a78bb7df696856c7dfe" -> {
                return this.xiangDingGenerateBuChongContent;
            }
            case "13f26153bfb3432b88c312b4f1a66da9" -> {
                return this.smartPlanningSituationMap;
            }
            case "550b5a96027b4879a9725870c3318723" -> {
                return this.sessionRecordManager;
            }
            default -> { return BaseSimEntity.MEMBER_NOT_FOUND; }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public boolean setMemberValue(String token, Object value, GromaWorldContext ctx) {
        switch (token) {
            case "h7G2Y99o48YiqoNyHNT" -> {
                this.setWoFangYiTu(GromaValues.toText(value), ctx);
            }
            case "9Nuxg3lgOfTyz26oUMB" -> {
                this.setWoFangAvailableBingLi(GromaValues.toText(value), ctx);
            }
            case "W1Y11iyvhMMwiIWyIzI" -> {
                this.setYueShu(GromaValues.toText(value), ctx);
            }
            case "3msLTeQk1yxnrrUDVgQ" -> {
                this.setCombatIntentJiQingBaoInfo(GromaValues.toText(value), ctx);
            }
            case "JWcMTvljXFWhj19wYfz" -> {
                this.setSmartPlanningHuiHua(GromaValues.toText(value), ctx);
            }
            case "3Kgm6syuRxTdlWwIy4h" -> {
                this.setAnalyzeCombatIntentAgent((CombatIntentAnalyzeAgentEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "9QIfHczl1M7UwwG1A2S" -> {
                this.setScenarioConfigGenerateProcedure(GromaValues.toText(value), ctx);
            }
            case "1aIY5v8TLn4v8QrWb8H" -> {
                this.setGenerateCombatPlanAgent((CombatPlanGenerateAgentEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "fb59Eq0VfysDAyHx7pO" -> {
                this.setGenerateScenarioConfigAgent((ScenarioConfigGenerateAgentEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "h5gvzwFOwOkJwSzOrbB" -> {
                this.setCombatIntentAnalyzeProcedure(GromaValues.toText(value), ctx);
            }
            case "e6lkrm9M9OT9W2KnnxC" -> {
                this.setCombatPlanGenerateProcedure(GromaValues.toText(value), ctx);
            }
            case "a7ZiSJ531qHP3tAIGGH" -> {
                this.setCombatIntentAnalyzeResult(GromaValues.toText(value), ctx);
            }
            case "y7qVuehQ5QTOl7AdO6n" -> {
                this.setCombatPlanGenerateResult(GromaValues.toText(value), ctx);
            }
            case "cGNbwfMx4v4tv141JLa" -> {
                this.setScenarioConfigResult(GromaValues.toText(value), ctx);
            }
            case "rPw2lM2l3GgmPBlScXF" -> {
                this.setDiFangQingBao(GromaValues.toText(value), ctx);
            }
            case "kvivtEcp3rUKp00mdh0" -> {
                this.setCombatIntentBuChongContent(GromaValues.toText(value), ctx);
            }
            case "zbSKbkp4NGI89U7w0b7" -> {
                this.setCombatPlanBuChongContent(GromaValues.toText(value), ctx);
            }
            case "c9371b9f9a2f4a78bb7df696856c7dfe" -> {
                this.setXiangDingGenerateBuChongContent(GromaValues.toText(value), ctx);
            }
            case "13f26153bfb3432b88c312b4f1a66da9" -> {
                this.setSmartPlanningSituationMap((SmartPlanningSituationMapEntity) GromaValues.decode(value, ctx), ctx);
            }
            case "550b5a96027b4879a9725870c3318723" -> {
                this.setSessionRecordManager((SessionRecordManagerEntity) GromaValues.decode(value, ctx), ctx);
            }
            default -> { return false; }
        }
        return true;
    }

    /**
     * 值复制（赋值运算）：基础值与枚举值逐成员复制，对象引用按引用复制；副本以新实例标识登记进世界
     */
    @Override
    public SmartPlanningAppSceneEntity copy(GromaWorldContext ctx) {
        SmartPlanningAppSceneEntity copy = new SmartPlanningAppSceneEntity(ctx.nextInstanceId("SmartPlanningAppScene"));
        copy.openCreation();
        copy.setWoFangYiTu(this.getWoFangYiTu());
        copy.setWoFangAvailableBingLi(this.getWoFangAvailableBingLi());
        copy.setYueShu(this.getYueShu());
        copy.setCombatIntentJiQingBaoInfo(this.getCombatIntentJiQingBaoInfo());
        copy.setSmartPlanningHuiHua(this.getSmartPlanningHuiHua());
        copy.setAnalyzeCombatIntentAgent(this.getAnalyzeCombatIntentAgent(), ctx);
        copy.setScenarioConfigGenerateProcedure(this.getScenarioConfigGenerateProcedure());
        copy.setGenerateCombatPlanAgent(this.getGenerateCombatPlanAgent(), ctx);
        copy.setGenerateScenarioConfigAgent(this.getGenerateScenarioConfigAgent(), ctx);
        copy.setCombatIntentAnalyzeProcedure(this.getCombatIntentAnalyzeProcedure());
        copy.setCombatPlanGenerateProcedure(this.getCombatPlanGenerateProcedure());
        copy.setCombatIntentAnalyzeResult(this.getCombatIntentAnalyzeResult());
        copy.setCombatPlanGenerateResult(this.getCombatPlanGenerateResult());
        copy.setScenarioConfigResult(this.getScenarioConfigResult());
        copy.setDiFangQingBao(this.getDiFangQingBao());
        copy.setCombatIntentBuChongContent(this.getCombatIntentBuChongContent());
        copy.setCombatPlanBuChongContent(this.getCombatPlanBuChongContent());
        copy.setXiangDingGenerateBuChongContent(this.getXiangDingGenerateBuChongContent());
        copy.setSmartPlanningSituationMap(this.getSmartPlanningSituationMap(), ctx);
        copy.setSessionRecordManager(this.getSessionRecordManager(), ctx);
        ctx.register(copy);
        return copy;
    }
}
