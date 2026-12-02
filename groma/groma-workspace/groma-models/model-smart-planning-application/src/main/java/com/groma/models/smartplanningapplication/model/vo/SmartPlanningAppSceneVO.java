package com.groma.models.smartplanningapplication.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：智能筹划应用场景）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "智能筹划应用场景",
        description = "方圆对象类型：智能筹划应用场景"
)
public record SmartPlanningAppSceneVO(
        @Schema(title = "对象实例标识", description = "推演世界内唯一且稳定的对象实例标识") String instanceId,
        @Schema(title = "实例存活状态", description = "对象实例当前是否仍在推演世界中存活", requiredMode = Schema.RequiredMode.REQUIRED) boolean alive,
        @Schema(title = "我方意图", description = "我方意图；默认值：以色列空军几乎全部作战力量实施先发制人突然空袭。利用埃及清晨空中巡逻返航落地、防空网络临时关停、指挥链断裂的时间窗口，对埃及军用机场实施突然空袭，将埃及空军主力飞机摧毁于地面，夺取绝对制空权，为地面部队横扫西奈创造条件。\n"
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
                        + "持续实施空袭，直至埃及空中力量全部被摧毁。", example = "woFangYiTu") String woFangYiTu,
        @Schema(title = "我方可用兵力", description = "我方可用兵力；默认值：以色列空军战斗序列: 拉马特大卫空军基地,第 107 中队 暴风雨战斗机（20 架）,第 109 中队 神秘 IVA 战斗机（16 架）,第 110 中队 秃鹫 IIN（5 架）、秃鹫 IIBR（4 架）、秃鹫 IIA（10 架）,第 117 中队 幻影 IIICJ（22 架）、幻影 IIIBJ（2 架）;泰尔诺夫空军基地,第 109 中队 神秘 IVA 战斗机（8 架）,第 113 中队 暴风雨战斗机（20 架）,第 116 中队 神秘 IVA 战斗机（17 架）,第 119 中队 幻影 IIICJ（19 架）、幻影 IIIRJ（2 架）;哈措尔空军基地,第 101 中队 幻影 IIICJ（22 架）、幻影 IIIBJ（1 架）,第 105 中队 超级神秘 B.2（24 架）;罗德空军基地,第 107 中队 暴风雨战斗机（4 架）;哈泽里姆空军基地,第 147 中队 ;师教练机（45 架）;指挥控制,以色列空军司令部;电磁管控,有限电磁发射（Limited Emissions）;以色列空军适合打击跑道的弹药包括500kg常规炸弹、250kg常规炸弹、较重的反跑道炸弹（Olar Khad）、70kg反跑道炸弹、T-10火箭弹。口径更小的火箭弹、凝固汽油炸弹并不适合打击跑道。打击停放飞机采用30mm航炮弹;以色列空军 244 架 / 5 基地（各基地驻机构成与坐标）;机型与挂载能力、弹药清单（1200 磅反跑道弹/250 与 500kg 炸弹/68mm 火箭/R.530/蜻蜓）、各弹末速-杀伤半径-单发毁伤概率;本土 HAWK 14 连 + 预警雷达 11 部;地勤保障：周转 7.5 分钟/架，单机日出动 8 架次", example = "woFangAvailableBingLi") String woFangAvailableBingLi,
        @Schema(title = "约束", description = "约束；默认值：全程时间窗口三小时,突然性为计划成立前提.\n"
                        + "以色列国土狭长，缺乏纵深。东部为海岸平原，西部与约旦接壤，边境为约旦大裂谷，中部为内格夫沙漠。埃及沙漠与半沙漠占全国95%，其中西奈半岛为沙漠，东部为阿拉伯沙漠，西部为利比亚沙漠。\n"
                        + "日期 / 时间：1967 年 6 月 5 日 当地时间 07:00:00\n"
                        + "地点：埃及 —— 西奈半岛\n"
                        + "时长：3 小时\n"
                        + "以色列作为蓝方;埃及作为红方; 可操控阵营：以色列", example = "yueShu") String yueShu,
        @Schema(title = "作战意图及情报信息", description = "作战意图及情报信息", example = "combatIntentJiQingBaoInfo") String combatIntentJiQingBaoInfo,
        @Schema(title = "智能筹划会话", description = "智能筹划会话", example = "smartPlanningHuiHua") String smartPlanningHuiHua,
        @Schema(title = "分析作战意图智能体", description = "分析作战意图智能体", example = "analyzeCombatIntentAgent_01") String analyzeCombatIntentAgent,
        @Schema(title = "想定配置生成过程", description = "想定配置生成过程", example = "scenarioConfigGenerateProcedure") String scenarioConfigGenerateProcedure,
        @Schema(title = "生成作战计划智能体", description = "生成作战计划智能体", example = "generateCombatPlanAgent_01") String generateCombatPlanAgent,
        @Schema(title = "生成想定配置智能体", description = "生成想定配置智能体", example = "generateScenarioConfigAgent_01") String generateScenarioConfigAgent,
        @Schema(title = "作战意图分析过程", description = "作战意图分析过程", example = "combatIntentAnalyzeProcedure") String combatIntentAnalyzeProcedure,
        @Schema(title = "作战计划生成过程", description = "作战计划生成过程", example = "combatPlanGenerateProcedure") String combatPlanGenerateProcedure,
        @Schema(title = "作战意图分析结果", description = "作战意图分析结果", example = "combatIntentAnalyzeResult") String combatIntentAnalyzeResult,
        @Schema(title = "作战计划生成结果", description = "作战计划生成结果", example = "combatPlanGenerateResult") String combatPlanGenerateResult,
        @Schema(title = "想定配置结果", description = "想定配置结果", example = "scenarioConfigResult") String scenarioConfigResult,
        @Schema(title = "敌方情报", description = "敌方情报；默认值：一、兵力部署\n"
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
                        + "  - 跑道被切断后埃机的实际升空成功率", example = "diFangQingBao") String diFangQingBao,
        @Schema(title = "作战意图补充内容", description = "作战意图补充内容", example = "combatIntentBuChongContent") String combatIntentBuChongContent,
        @Schema(title = "作战计划补充内容", description = "作战计划补充内容", example = "combatPlanBuChongContent") String combatPlanBuChongContent,
        @Schema(title = "想定生成补充内容", description = "想定生成补充内容", example = "xiangDingGenerateBuChongContent") String xiangDingGenerateBuChongContent,
        @Schema(title = "智能筹划态势地图", description = "智能筹划态势地图", example = "smartPlanningSituationMap_01") String smartPlanningSituationMap,
        @Schema(title = "会话记录管理", description = "会话记录管理", example = "sessionRecordManager_01") String sessionRecordManager) {
}
