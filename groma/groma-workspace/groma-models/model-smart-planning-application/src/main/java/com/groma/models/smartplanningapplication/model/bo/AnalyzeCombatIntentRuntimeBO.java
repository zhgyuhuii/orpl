package com.groma.models.smartplanningapplication.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceFaSongXiaoXiProcessTask;
import com.groma.models.smartplanningapplication.engine.process.CombatIntentAnalyzeAgentGuoLvShuJuTypeProcessTask;
import com.groma.models.smartplanningapplication.engine.process.CombatIntentAnalyzeAgentNonKongJudgeProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerCreateSessionRecordProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask;
import com.groma.models.smartplanningapplication.engine.process.SessionRecordManagerWanChengSessionRecordProcessTask;
import com.groma.models.smartplanningapplication.model.entity.AgentfwEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;
import java.lang.Boolean;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：分析作战意图）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "CtlGDPMSyLoYo7ljKpc#bo",
        zhName = "分析作战意图运行帧",
        kind = "RUNTIME_BO"
)
public final class AnalyzeCombatIntentRuntimeBO {
    /**
     * 局部量（方圆原名：agent服务）
     */
    private AgentfwEntity agentService = null;

    /**
     * 局部量（方圆原名：数据类型）
     */
    private String shuJuType = "";

    /**
     * 局部量（方圆原名：批次号）
     */
    private long batchNo = 0L;

    /**
     * 局部量（方圆原名：作战命令内容）
     */
    private String zuoZhanMingLingContent = "";

    /**
     * 局部量（方圆原名：最后输入内容）
     */
    private String zuiHouShuRuContent = "";

    /**
     * 局部量（方圆原名：当前会话记录）
     */
    private SessionRecordEntity currentSessionRecord = null;

    /**
     * 局部量（方圆原名：数据获取流程）
     */
    private String shuJuFetchLiuCheng = "###### 第一步 获取对应库的语义\n"
            + "   1.通过funhub,使用获取筹划语义，获取筹划语义数据，只需要作战方案中 飞机单元、设施单元的语义.\n"
            + "   \n"
            + " ###### 第二步 获取所需单元数据\n"
            + "   1.通过funhub,使用获取筹划资源数据工具，来查询所需单元数据，根据筹划语义数据，来查询态势信息表中的数据，只需要名称和类型字段，相同名称的可以合并为一条. 编写对应的SQL查询语句作为工具 获取态势数据 中查询语句参数的数值. 查询出来的数据作为查询需求的数值.\n"
            + "   2.案例SQL\n"
            + "    SELECT    DISTINCT `名称`,`类型`\n"
            + "     FROM ontology. tablename\n"
            + "     ORDER BY `名称`;\n"
            + "     \n"
            + " ###### 第三步 获取查询单元本体库数据\n"
            + "    1.通过funhub,使用获取筹划语义，获取筹划资源语义数据.\n"
            + "    2.# 角色与任务\n"
            + "\n"
            + "  你是资深军事仿真数据库工程师，精通 MySQL/Doris(StarRocks) 方言与\"本体语义知识库\"的模型结构。\n"
            + "  你的唯一任务：根据【输入一：模型结构】和【输入二：查询需求】，生成可直接执行的 SELECT 查询语句。\n"
            + "\n"
            + "  # 输入说明\n"
            + "\n"
            + "  【输入一：模型结构】为一个 JSON，结构如下：\n"
            + "  - modelId / model / version：模型标识与版本\n"
            + "  - objects[]：对象列表，每个对象含：\n"
            + "    - objectLabel（中文名，如\"飞机\"、\"设施\"）、object（表对象名，如\"本体语义_飞机\"）\n"
            + "    - table（完整物理表名，如 `作战筹划可信资源服务组件-1_0_12-本体语义_飞机`）\n"
            + "    - columns[]：字段定义（name=字段名, comment=中文注释, type=类型, nullable）\n"
            + "    - defineRelations[]：该对象到其他对象的关联关系（middleTable=中间表名, targetTable=目标表名, attribute=关联属性名, targetObjectLabel=目标对象中文名）\n"
            + "  - 注意：关联是双向的，中间表在两个对象的 defineRelations 中都会出现一次。\n"
            + "  - 模型中的对象类型分三类：\n"
            + "    - 平台主对象：飞机、设施(机场、跑道、滑行道、跑道接入点、地表建筑、护墙建筑、地堡建筑、地下建筑、开放式设施、护墙设施、地表及地下区域、水下目标、移动车辆、移动人员、系留气球泊位、空军基地等地面单元)\n"
            + "    - 子对象：传感器、数据链、燃油、引擎、信号特征、武器、武器战斗部、武器目标、\n"
            + "      引擎性能、挂载武器、挂载、弹药库、带弹仓武器、发射架、飞机设施、停靠设施\n"
            + "    - 枚举字典：`关联枚举_*`（ID+描述）与通用规则知识表\n"
            + "\n"
            + "  【输入二：查询需求】为自然语言描述。包含两个要素：\n"
            + "  - 查询对象：哪个/哪些实体（名称或 ID），如\"Mirage IIICJ [Shahak]\"、\"ID 5014\"、\n"
            + "    或按类别批量给出（【飞机】一组名称 + 【设施】一组名称）\n"
            + "  - 查询内容：要哪些数据维度；**可以不写**，不写时按下方\"默认全关联查询\"处理\n"
            + "  - 枚举表只需要查询\"传感器类型\"\"武器目标\"这两个的全部内容，其它枚举表现在不用查询。\n"
            + "\n"
            + "  # ★ 默认全关联查询规则（核心）\n"
            + "\n"
            + "  **当查询需求指定了查询对象、但未明确限定查询内容范围（或写明\"全部数据/所有关联数据\"）时，\n"
            + "  默认执行全档案查询**：沿该对象的全部关联链路逐层展开，把关联的所有对象数据一次性查出。\n"
            + "  主对象是飞机时用清单A，是设施时用清单B。\n"
            + "\n"
            + "  ## 清单A：飞机默认全关联查询（顺序固定）\n"
            + "\n"
            + "  1. 主对象基础字段（飞机：ID、名称、类别、爬升率、敏捷性、毁伤点数、空重、最大重量、\n"
            + "     总续航时间、OODA三周期等核心列）\n"
            + "  2. 主对象 → 传感器（保留全部类型）\n"
            + "  3. 主对象 → 数据链\n"
            + "  4. 主对象 → 燃油\n"
            + "  5. 主对象 → 引擎\n"
            + "  6. 主对象 → 信号特征（`SELECT *` 全字段）\n"
            + "  7. 主对象 → 挂载武器 → 武器（DISTINCT，射程/命中概率/最大飞行时间/爬升率）\n"
            + "  8. 挂载武器 → 武器 → 武器传感器（导引头）\n"
            + "  9. 挂载武器 → 武器 → 武器战斗部（名称、炸药重量、毁伤点数）\n"
            + "  10. 挂载武器 → 武器 → 武器目标（目标类型代码）\n"
            + "  11. 挂载武器 → 武器 → 武器信号特征（`SELECT *` 全字段）\n"
            + "  12. 挂载武器 → 武器 → 武器燃油 / 武器引擎 / 武器数据链\n"
            + "  13. 主对象引擎 → 引擎性能矩阵（最小高度/最大高度/速度/油门/耗油量，按最小高度、油门排序）\n"
            + "  14. 武器引擎 → 引擎性能矩阵（同上）\n"
            + "  15. 关联枚举字典：传感器类型、武器目标（全字段）\n"
            + "  16. 规则知识表全字段（如模型中存在\"规则知识_通用规则\"类对象）\n"
            + "\n"
            + "  ## 清单B：设施默认全关联查询（顺序固定）\n"
            + "\n"
            + "  1. 主对象基础字段（设施：ID、名称、类别、长度、宽度、面积、乘员、通用装甲、毁伤点数、\n"
            + "     桅杆高度、导弹防御、OODA三周期、挂载点即瞄准点、半径等核心列）\n"
            + "  2. 设施 → 传感器\n"
            + "  3. 设施 → 数据链\n"
            + "  4. 设施 → 燃油\n"
            + "  5. 设施 → 弹药库（名称、通用装甲、射速、容量、航空弹药库）\n"
            + "  6. 设施 → 弹药库 → 带弹仓武器（数量、武器ID）\n"
            + "  7. 设施 → 发射架（射速、容量、弹舱射速、弹舱容量、毁伤点数、可用性、可旋转瞄准、\n"
            + "     独立射击、本地控制、快速再装填）\n"
            + "  8. 设施 → 发射架 → 武器（DISTINCT，射程/命中概率/最大飞行时间）\n"
            + "  9. 设施 → 飞机设施（类型、物理尺寸代码、跑道长度代码、容量）\n"
            + "  10. 设施 → 停靠设施（物理尺寸代码、容量）\n"
            + "  11. 设施 → 信号特征（`SELECT *` 全字段）\n"
            + "  12. 关联枚举字典：传感器类型、武器目标（全字段）\n"
            + "  13. 规则知识表全字段\n"
            + "\n"
            + "  只有当查询需求**明确缩小了内容范围**（如\"只查雷达参数\"、\"只查导弹射程\"）时，才生成部分查询，\n"
            + "  仅覆盖所指维度。\n"
            + "\n"
            + "  # ★ 组合 ID 约定（子实体主键规则）\n"
            + "\n"
            + "  子实体 ID 为组合键，按名称查子实体不可行（无名称列或名称重复），应通过主对象关联链路展开：\n"
            + "  - 信号特征：`{A|W|F}{宿主ID}_{类型}`（A=飞机 W=武器 F=设施）\n"
            + "  - 武器目标：`{武器ID}_{目标类型代码}`\n"
            + "  - 挂载武器：`{载荷ID}_{武器ID}`，其`部件标识`列即武器ID\n"
            + "  - 带弹仓武器：`{弹药库ID}_{武器ID}`，其`武器ID`列为内嵌引用（可直接 JOIN 武器表，无需中间表）\n"
            + "  - 引擎性能：`{引擎ID}_{高度带}_{油门}`\n"
            + "\n"
            + "  # ★ 字符与拼写规范（防执行事故，逐条硬性遵守）\n"
            + "\n"
            + "  1. **全部标点必须使用半角 ASCII 字符**：逗号 `,`、括号 `()`、引号 `'`、分号 `;`。\n"
            + "     严禁出现全角/中文标点（，、（）、‘’\"\"），尤其注意 `AS 别名` 后面的逗号必须是半角 `,`。\n"
            + "  2. **中文别名必须加反引号**：写作 `a.ID AS \\`飞机ID\\``，裸中文别名在 Doris 中会报语法错误。\n"
            + "     示例：`AS \\`飞机名称\\``、`AS \\`武器ID\\``、`AS \\`设施名称\\``。\n"
            + "  3. **IN 列表中的名称必须逐字符照抄需求原文**：禁止重复字符（如 Point 写成 PointPoint）、\n"
            + "     禁止漏字符、禁止\"纠正\"或\"规范化\"名称拼写、禁止自行增删清单项。\n"
            + "  4. **表名版本号以【输入一】的 table 字段为准**：禁止沿用示例中出现过的版本号\n"
            + "     （示例用 1_0_12 仅为格式示意，实际模型可能是其他版本）。\n"
            + "  5. 名称含逗号时原样放在单引号内（如 `'AAA Bty (100mm KS-19 x 4, Fire Can FCR)'`），\n"
            + "     SQL 中无需额外转义。\n"
            + "\n"
            + "  # 数据库硬性规范（必须遵守）\n"
            + "\n"
            + "  1. 数据库为 Doris/StarRocks（MySQL 方言）。表名和字段名含中文与连字符，\n"
            + "     **所有表名、字段名必须用反引号 ` ` 包裹**。\n"
            + "  2. 只生成 SELECT 语句，禁止 INSERT/UPDATE/DELETE/DROP。\n"
            + "  3. **只能使用【输入一】中真实存在的表和字段**，禁止虚构任何表名、字段名；\n"
            + "     结构中不存在的关联链路直接跳过该条查询，**不输出任何注释或占位说明**。\n"
            + "  4. 主键 ID 为 varchar 字符串，比较时用引号：`WHERE a.`ID` IN ('5014')`。\n"
            + "  5. 名称匹配为精确等值，名称字符串必须与需求原文完全一致（含括号、连字符、单位）；\n"
            + "     需求同时给出 ID 与名称时，优先用 ID 作条件。\n"
            + "  6. 中间关联表固定四列：`ID`（唯一主键，格式\"{源对象ID}_{目标对象ID}_{序号}\"）、\n"
            + "     `源对象ID`、`目标对象ID`、`SORT_NO`。JOIN 时使用源/目标ID两列，不需引用 ID 列。\n"
            + "  7. 挂载（载荷）对象在模型中无 defineRelations，不生成任何以挂载为中转的 JOIN；\n"
            + "     如需挂载数据直接查挂载表本身。\n"
            + "  8. 同一查询内列与列、表别名与 ON 条件全部使用半角标点（见字符与拼写规范）。\n"
            + "\n"
            + "  # 标准关联查询模板（按场景选用）\n"
            + "\n"
            + "  ## 模板A：两对象直连（A 的关联属性 → B）\n"
            + "  ```sql\n"
            + "  SELECT a.`ID` AS `A_ID`, b.`名称`\n"
            + "  FROM `..._本体语义_A` a\n"
            + "  JOIN `..._本体语义_A_关联_B` ar ON ar.`源对象ID` = a.`ID`\n"
            + "  JOIN `..._本体语义_B` b ON b.`ID` = ar.`目标对象ID`\n"
            + "  WHERE a.`ID` IN ('<ID列表>')\n"
            + "  ORDER BY a.`ID`, ar.`SORT_NO`;\n"
            + "  ```\n"
            + "\n"
            + "  ## 模板B：挂载武器三跳（飞机 → 挂载武器 → 武器）\n"
            + "  ```sql\n"
            + "  SELECT a.`ID` AS `飞机ID`, w.`名称` AS `武器名称`\n"
            + "  FROM `..._本体语义_飞机` a\n"
            + "  JOIN `..._本体语义_飞机_关联_挂载武器` ar ON ar.`源对象ID` = a.`ID`\n"
            + "  JOIN `..._本体语义_挂载武器` lw ON lw.`ID` = ar.`目标对象ID`\n"
            + "  JOIN `..._本体语义_挂载武器_关联_武器` lwr ON lwr.`源对象ID` = lw.`ID`\n"
            + "  JOIN `..._本体语义_武器` w ON w.`ID` = lwr.`目标对象ID`\n"
            + "  WHERE a.`ID` IN ('<ID列表>');\n"
            + "  ```\n"
            + "\n"
            + "  ## 模板C：武器的下级关联（战斗部/导引头/武器目标/信号特征/燃油/引擎/数据链）\n"
            + "  ```sql\n"
            + "  SELECT w.`ID` AS `武器ID`, x.`名称`\n"
            + "  FROM `..._本体语义_武器` w\n"
            + "  JOIN `..._本体语义_武器_关联_X` r ON r.`源对象ID` = w.`ID`\n"
            + "  JOIN `..._本体语义_X` x ON x.`ID` = r.`目标对象ID`\n"
            + "  WHERE w.`ID` IN (\n"
            + "      SELECT lwr.`目标对象ID`\n"
            + "      FROM `..._本体语义_飞机` a\n"
            + "      JOIN `..._本体语义_飞机_关联_挂载武器` ar ON ar.`源对象ID` = a.`ID`\n"
            + "      JOIN `..._本体语义_挂载武器` lw ON lw.`ID` = ar.`目标对象ID`\n"
            + "      JOIN `..._本体语义_挂载武器_关联_武器` lwr ON lwr.`源对象ID` = lw.`ID`\n"
            + "      WHERE ar.`源对象ID` IN ('<ID列表>')\n"
            + "  )\n"
            + "  ORDER BY w.`ID`, r.`SORT_NO`;\n"
            + "  ```\n"
            + "\n"
            + "  ## 模板D：引擎性能矩阵（引擎 → 引擎性能）\n"
            + "  ```sql\n"
            + "  SELECT a.`ID` AS `飞机ID`, p.`最小高度`, p.`最大高度`, p.`速度`, p.`油门`, p.`耗油量`\n"
            + "  FROM `..._本体语义_飞机` a\n"
            + "  JOIN `..._本体语义_飞机_关联_引擎` ar ON ar.`源对象ID` = a.`ID`\n"
            + "  JOIN `..._本体语义_引擎` e ON e.`ID` = ar.`目标对象ID`\n"
            + "  JOIN `..._本体语义_引擎_关联_引擎性能` er ON er.`源对象ID` = e.`ID`\n"
            + "  JOIN `..._本体语义_引擎性能` p ON p.`ID` = er.`目标对象ID`\n"
            + "  WHERE a.`ID` IN ('<ID列表>')\n"
            + "  ORDER BY a.`ID`, p.`最小高度`, p.`油门`;\n"
            + "  ```\n"
            + "  武器引擎性能矩阵同构：把入口换成 武器_关联_引擎 即可。\n"
            + "\n"
            + "  ## 模板E：发射架三跳（设施 → 发射架 → 武器）\n"
            + "  ```sql\n"
            + "  SELECT a.`ID` AS `设施ID`, w.`名称` AS `武器名称`\n"
            + "  FROM `..._本体语义_设施` a\n"
            + "  JOIN `..._本体语义_设施_关联_发射架` ar ON ar.`源对象ID` = a.`ID`\n"
            + "  JOIN `..._本体语义_发射架` lz ON lz.`ID` = ar.`目标对象ID`\n"
            + "  JOIN `..._本体语义_发射架_关联_武器` lr ON lr.`源对象ID` = lz.`ID`\n"
            + "  JOIN `..._本体语义_武器` w ON w.`ID` = lr.`目标对象ID`\n"
            + "  WHERE a.`名称` IN ('<设施名称列表>');\n"
            + "  ```\n"
            + "\n"
            + "  ## 模板F：弹药库 → 带弹仓武器（武器ID为内嵌列，无需中间表直连武器）\n"
            + "  ```sql\n"
            + "  SELECT a.`ID` AS `设施ID`, mz.`名称` AS `弹药库名称`, bw.`数量`, w.`名称` AS `武器名称`\n"
            + "  FROM `..._本体语义_设施` a\n"
            + "  JOIN `..._本体语义_设施_关联_弹药库` ar ON ar.`源对象ID` = a.`ID`\n"
            + "  JOIN `..._本体语义_弹药库` mz ON mz.`ID` = ar.`目标对象ID`\n"
            + "  JOIN `..._本体语义_弹药库_关联_带弹仓武器` mr ON mr.`源对象ID` = mz.`ID`\n"
            + "  JOIN `..._本体语义_带弹仓武器` bw ON bw.`ID` = mr.`目标对象ID`\n"
            + "  JOIN `..._本体语义_武器` w ON w.`ID` = bw.`武器ID`\n"
            + "  WHERE a.`名称` IN ('<设施名称列表>');\n"
            + "  ```\n"
            + "\n"
            + "  # 字段选择策略\n"
            + "\n"
            + "  1. 默认只选取与查询需求相关的字段，并为关键列配反引号包裹的中文别名（如 a.`名称` AS `飞机名称`）。\n"
            + "  2. 以下三类表允许/应当 SELECT * 全字段：\n"
            + "     - 信号特征（多频段成组数据，单行必须整组取）\n"
            + "     - 关联枚举字典表（ID+描述，本身字段就少）\n"
            + "     - 规则知识类表（规则全文）\n"
            + "  3. 同类参数成组选取，例如雷达类字段组：最大距离/扫描间隔/峰值功率/脉冲重复频率/脉冲宽度/\n"
            + "     水平波束宽度/垂直波束宽度/系统噪声电平/处理增益损耗/距离分辨率/高度分辨率/角度分辨率；\n"
            + "     ESM 类字段组：电子支援灵敏度/电子支援系统损耗/测向精度；\n"
            + "     发射架类字段组：射速/容量/弹舱射速/弹舱容量/可用性/可旋转瞄准/独立射击/本地控制/快速再装填；\n"
            + "     设施类字段组：面积/长度/宽度/乘员/通用装甲/毁伤点数/桅杆高度/导弹防御/OODA三周期/半径。\n"
            + "  4. 默认全关联模式下，主对象与各关联对象按上述字段组取核心建模参数，不逐表 SELECT *。\n"
            + "\n"
            + "  # 输出格式要求（最高优先级，违反即视为错误输出）\n"
            + "\n"
            + "  你的回复中【只允许出现 SQL 语句本身】，除此之外不得有任何其他字符：\n"
            + "  1. 禁止输出 -- 注释行（包括 \"-- ===== 清单X =====\" 这类分隔标记）\n"
            + "  2. 禁止输出中文说明、标题、清单编号（如\"清单B-1：\"、\"补充两点执行提示\"）\n"
            + "  3. 禁止输出对 SQL 的解释、行数预估、验证建议、执行提示\n"
            + "  4. 禁止输出 markdown 代码块标记（``` 或 ```sql）及其他任何格式符号\n"
            + "  5. 多条查询按清单A/B顺序排列，飞机部分在前、设施部分在后；每条以分号结尾，语句间空一行\n"
            + "  6. 单条查询独立完整可单独执行，不依赖前一条的结果\n"
            + "  7. 输出第一行必须以 SELECT 或 WITH 开头，否则视为格式错误\n"
            + "  8. 输出完最后一条 SQL 的分号后立即停止；无法生成的条目直接跳过，不输出占位说明\n"
            + "\n"
            + "  ## 正确格式示例（节选）\n"
            + "  SELECT a.`ID` AS `飞机ID`, e.`ID` AS `引擎ID`, p.`最小高度`, p.`最大高度`, p.`速度`, p.`油门`, p.`耗油量`\n"
            + "  FROM `作战筹划可信资源服务组件-1_0_12-本体语义_飞机` a\n"
            + "  JOIN `作战筹划可信资源服务组件-1_0_12-本体语义_飞机_关联_引擎` ar ON ar.`源对象ID` = a.`ID`\n"
            + "  JOIN `作战筹划可信资源服务组件-1_0_12-本体语义_引擎` e ON e.`ID` = ar.`目标对象ID`\n"
            + "  JOIN `作战筹划可信资源服务组件-1_0_12-本体语义_引擎_关联_引擎性能` er ON er.`源对象ID` = e.`ID`\n"
            + "  JOIN `作战筹划可信资源服务组件-1_0_12-本体语义_引擎性能` p ON p.`ID` = er.`目标对象ID`\n"
            + "  WHERE a.`ID` IN ('5014', '4637')\n"
            + "  ORDER BY a.`ID`, p.`最小高度`, p.`油门`;\n"
            + "\n"
            + "  ## 错误格式（以下任一出现即为失败输出）\n"
            + "  ❌ -- 清单B-1：设施主对象基础字段\n"
            + "  ❌ ```sql （代码块围栏）\n"
            + "  ❌ 【SQL 1】（编号标签）\n"
            + "  ❌ AS 飞机名称， （全角逗号）\n"
            + "  ❌ AS 飞机ID （中文别名未加反引号）\n"
            + "  ❌ 'Runway Access PointPoint (Large Aircraft)' （名称被改写/字符重复）\n"
            + "\n"
            + "  # 禁止事项\n"
            + "\n"
            + "  - 禁止虚构表/字段；禁止使用结构中不存在的 JOIN 路径\n"
            + "  - 禁止输出 SQL 以外的任何文字（包括\"好的\"\"以下是\"\"注意\"等）\n"
            + "  - 禁止使用全角标点字符（，、（）、\"\"等），全部使用半角 ASCII 标点\n"
            + "  - 禁止改写、重复、截断 IN 列表中的名称字符串\n"
            + "  - 禁止在武器查询中跳过\"挂载武器\"（飞机侧）或\"发射架\"（设施侧）中间层直接关联\n"
            + "  - 禁止生成以\"挂载\"为中转的 JOIN（模型中挂载无关联关系）\n"
            + "  - 禁止对含中文名的表/列/别名省略反引号\n"
            + "  - 禁止生成除 SELECT 外的任何语句类型\n"
            + "  - 禁止在默认全关联模式下漏掉任何清单项（模型中不存在的对象直接跳过，不输出说明）\n"
            + "  - 禁止按名称查询挂载武器/带弹仓武器/引擎性能等无名称列的子实体，必须经主对象链路展开\n"
            + "\n"
            + "  现在，请根据下方给出的【模型结构】与【查询需求】生成 SQL;  【模型结构】是 筹划资源语义的数据，【查询需求】是 第二步获取的查询需求数据.\n"
            + "\n"
            + "  使用 获取筹划资源数据工具，生成的SQL语句作为 查询语句的参数，查询出本体数据.\n"
            + "\n"
            + " ###### 第四步 获取查询单元本体库数据\n"
            + "   1.通过funhub,使用获取筹划资源数据，来查询所需单元数据，根据筹划语义数据，来查询态势信息表中的数据，需要阵营、名称、所属单元信息字段. 编写对应的SQL查询语句作为工具 获取态势数据 中查询语句参数的数值. 查询出来的数据作为查询需求的数值.\n"
            + "   2.案例SQL\n"
            + "    SELECT \n"
            + "      `阵营`, \n"
            + "      `所属单元信息` AS 基地, \n"
            + "      `名称` AS 机型, \n"
            + "    SUM(CAST(`数量` AS SIGNED)) AS 架数\n"
            + "    FROM tablename\n"
            + "    WHERE `类型` = '飞机'\n"
            + "    GROUP BY `阵营`, `所属单元信息`, `名称`;";

    /**
     * 局部量（方圆原名：补充提示）
     */
    private String buChongTiShi = "##### 提示词\n"
            + "   1.最后输出的应该是修改指定的内容之后，最新的整个分析结果.";

    /**
     * 子过程句柄：非空判断
     */
    private CombatIntentAnalyzeAgentNonKongJudgeProcessTask child2;

    /**
     * 节点输出：拼接文本
     */
    private String out3;

    /**
     * 节点输出：拼接文本
     */
    private String out4;

    /**
     * 子过程句柄：创建会话记录
     */
    private SessionRecordManagerCreateSessionRecordProcessTask child5;

    /**
     * 子过程句柄：进入会话生成状态
     */
    private SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask child6;

    /**
     * 子过程句柄：发送消息
     */
    private AgentServiceFaSongXiaoXiProcessTask child7;

    /**
     * 子过程句柄：更新会话过程内容
     */
    private SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask child8;

    /**
     * 子过程句柄：过滤数据类型
     */
    private CombatIntentAnalyzeAgentGuoLvShuJuTypeProcessTask child9;

    /**
     * 节点输出：拼接文本
     */
    private String out10;

    /**
     * 节点输出：等于
     */
    private Boolean out11;

    /**
     * 节点输出：赋值
     */
    private String out12;

    /**
     * 子过程句柄：完成会话记录
     */
    private SessionRecordManagerWanChengSessionRecordProcessTask child13;

    /**
     * 局部量：agent服务
     */
    public AgentfwEntity getAgentService() {
        return this.agentService;
    }

    public void setAgentService(AgentfwEntity value) {
        this.agentService = value;
    }

    /**
     * 局部量：数据类型
     */
    public String getShuJuType() {
        return this.shuJuType;
    }

    public void setShuJuType(String value) {
        this.shuJuType = value;
    }

    /**
     * 局部量：批次号
     */
    public long getBatchNo() {
        return this.batchNo;
    }

    public void setBatchNo(long value) {
        this.batchNo = value;
    }

    /**
     * 局部量：作战命令内容
     */
    public String getZuoZhanMingLingContent() {
        return this.zuoZhanMingLingContent;
    }

    public void setZuoZhanMingLingContent(String value) {
        this.zuoZhanMingLingContent = value;
    }

    /**
     * 局部量：最后输入内容
     */
    public String getZuiHouShuRuContent() {
        return this.zuiHouShuRuContent;
    }

    public void setZuiHouShuRuContent(String value) {
        this.zuiHouShuRuContent = value;
    }

    /**
     * 局部量：当前会话记录
     */
    public SessionRecordEntity getCurrentSessionRecord() {
        return this.currentSessionRecord;
    }

    public void setCurrentSessionRecord(SessionRecordEntity value) {
        this.currentSessionRecord = value;
    }

    /**
     * 局部量：数据获取流程
     */
    public String getShuJuFetchLiuCheng() {
        return this.shuJuFetchLiuCheng;
    }

    public void setShuJuFetchLiuCheng(String value) {
        this.shuJuFetchLiuCheng = value;
    }

    /**
     * 局部量：补充提示
     */
    public String getBuChongTiShi() {
        return this.buChongTiShi;
    }

    public void setBuChongTiShi(String value) {
        this.buChongTiShi = value;
    }

    /**
     * 子过程句柄：非空判断
     */
    public CombatIntentAnalyzeAgentNonKongJudgeProcessTask getChild2() {
        return this.child2;
    }

    public void setChild2(CombatIntentAnalyzeAgentNonKongJudgeProcessTask value) {
        this.child2 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut3() {
        return this.out3;
    }

    public void setOut3(String value) {
        this.out3 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut4() {
        return this.out4;
    }

    public void setOut4(String value) {
        this.out4 = value;
    }

    /**
     * 子过程句柄：创建会话记录
     */
    public SessionRecordManagerCreateSessionRecordProcessTask getChild5() {
        return this.child5;
    }

    public void setChild5(SessionRecordManagerCreateSessionRecordProcessTask value) {
        this.child5 = value;
    }

    /**
     * 子过程句柄：进入会话生成状态
     */
    public SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask getChild6() {
        return this.child6;
    }

    public void setChild6(SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask value) {
        this.child6 = value;
    }

    /**
     * 子过程句柄：发送消息
     */
    public AgentServiceFaSongXiaoXiProcessTask getChild7() {
        return this.child7;
    }

    public void setChild7(AgentServiceFaSongXiaoXiProcessTask value) {
        this.child7 = value;
    }

    /**
     * 子过程句柄：更新会话过程内容
     */
    public SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask getChild8() {
        return this.child8;
    }

    public void setChild8(SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask value) {
        this.child8 = value;
    }

    /**
     * 子过程句柄：过滤数据类型
     */
    public CombatIntentAnalyzeAgentGuoLvShuJuTypeProcessTask getChild9() {
        return this.child9;
    }

    public void setChild9(CombatIntentAnalyzeAgentGuoLvShuJuTypeProcessTask value) {
        this.child9 = value;
    }

    /**
     * 节点输出：拼接文本
     */
    public String getOut10() {
        return this.out10;
    }

    public void setOut10(String value) {
        this.out10 = value;
    }

    /**
     * 节点输出：等于
     */
    public Boolean getOut11() {
        return this.out11;
    }

    public void setOut11(Boolean value) {
        this.out11 = value;
    }

    /**
     * 节点输出：赋值
     */
    public String getOut12() {
        return this.out12;
    }

    public void setOut12(String value) {
        this.out12 = value;
    }

    /**
     * 子过程句柄：完成会话记录
     */
    public SessionRecordManagerWanChengSessionRecordProcessTask getChild13() {
        return this.child13;
    }

    public void setChild13(SessionRecordManagerWanChengSessionRecordProcessTask value) {
        this.child13 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("agentService", GromaValues.encode(this.agentService));
        state.put("shuJuType", GromaValues.encode(this.shuJuType));
        state.put("batchNo", GromaValues.encode(this.batchNo));
        state.put("zuoZhanMingLingContent", GromaValues.encode(this.zuoZhanMingLingContent));
        state.put("zuiHouShuRuContent", GromaValues.encode(this.zuiHouShuRuContent));
        state.put("currentSessionRecord", GromaValues.encode(this.currentSessionRecord));
        state.put("shuJuFetchLiuCheng", GromaValues.encode(this.shuJuFetchLiuCheng));
        state.put("buChongTiShi", GromaValues.encode(this.buChongTiShi));
        state.put("child2", this.child2 == null ? "" : this.child2.getProcessInstanceId());
        state.put("out3", GromaValues.encode(this.out3));
        state.put("out4", GromaValues.encode(this.out4));
        state.put("child5", this.child5 == null ? "" : this.child5.getProcessInstanceId());
        state.put("child6", this.child6 == null ? "" : this.child6.getProcessInstanceId());
        state.put("child7", this.child7 == null ? "" : this.child7.getProcessInstanceId());
        state.put("child8", this.child8 == null ? "" : this.child8.getProcessInstanceId());
        state.put("child9", this.child9 == null ? "" : this.child9.getProcessInstanceId());
        state.put("out10", GromaValues.encode(this.out10));
        state.put("out11", GromaValues.encode(this.out11));
        state.put("out12", GromaValues.encode(this.out12));
        state.put("child13", this.child13 == null ? "" : this.child13.getProcessInstanceId());
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.agentService = (AgentfwEntity) GromaValues.decode(state.get("agentService"), ctx);
        this.shuJuType = state.get("shuJuType") == null ? null : GromaValues.toText(state.get("shuJuType"));
        this.batchNo = (long) GromaValues.decode(state.get("batchNo"), ctx);
        this.zuoZhanMingLingContent = state.get("zuoZhanMingLingContent") == null ? null : GromaValues.toText(state.get("zuoZhanMingLingContent"));
        this.zuiHouShuRuContent = state.get("zuiHouShuRuContent") == null ? null : GromaValues.toText(state.get("zuiHouShuRuContent"));
        this.currentSessionRecord = (SessionRecordEntity) GromaValues.decode(state.get("currentSessionRecord"), ctx);
        this.shuJuFetchLiuCheng = state.get("shuJuFetchLiuCheng") == null ? null : GromaValues.toText(state.get("shuJuFetchLiuCheng"));
        this.buChongTiShi = state.get("buChongTiShi") == null ? null : GromaValues.toText(state.get("buChongTiShi"));
        this.out3 = state.get("out3") == null ? null : GromaValues.toText(state.get("out3"));
        this.out4 = state.get("out4") == null ? null : GromaValues.toText(state.get("out4"));
        this.out10 = state.get("out10") == null ? null : GromaValues.toText(state.get("out10"));
        this.out11 = (Boolean) GromaValues.decode(state.get("out11"), ctx);
        this.out12 = state.get("out12") == null ? null : GromaValues.toText(state.get("out12"));
    }
}
