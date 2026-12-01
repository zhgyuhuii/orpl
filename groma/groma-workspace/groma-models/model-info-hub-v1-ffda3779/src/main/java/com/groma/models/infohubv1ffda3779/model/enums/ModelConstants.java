package com.groma.models.infohubv1ffda3779.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 模型全局定值常量池（消除魔法值；每个常量保留方圆原名）
 */
public final class ModelConstants {
    /**
     * 定值（方圆原名：定值e047a829fc7a4e1e8d1484ce74943d5e）
     */
    @GromaMeta(
            id = "0087a095091042049b55735f7c04e773",
            zhName = "定值e047a829fc7a4e1e8d1484ce74943d5e",
            kind = "CONSTANT"
    )
    public static final long DING_VALUE_E047A829FC7A4E1E8D1484CE74943D5E = 2L;

    /**
     * 定值（方圆原名：定值aca774da95954199aac046b86a64c15a）
     */
    @GromaMeta(
            id = "0130f2db941e4e958bcc6a36137f9937",
            zhName = "定值aca774da95954199aac046b86a64c15a",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_ACA774DA95954199AAC046B86A64C15A = "SELECT * FROM `讯汇情报本体-1_0_7-报告` where 任务类型='监测任务'  order by 生成时间 desc;";

    /**
     * 定值（方圆原名：定值5a12355bc297422ea12381d9d2740858）
     */
    @GromaMeta(
            id = "02671571457a4e73a25ac65d2da27a2a",
            zhName = "定值5a12355bc297422ea12381d9d2740858",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_5A12355BC297422EA12381D9D2740858 = "';";

    /**
     * 定值（方圆原名：定值e87c3e4ad6724c78910e73274d61fbe5）
     */
    @GromaMeta(
            id = "092042f8d35243de9945226226d053fc",
            zhName = "定值e87c3e4ad6724c78910e73274d61fbe5",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_E87C3E4AD6724C78910E73274D61FBE5 = "UPDATE `讯汇情报本体-1_0_7-事件推送规则` SET `上次执行日期` = NULL WHERE `事件推送规则ID` = '";

    /**
     * 定值（方圆原名：定值88749a46aa8243898ceda20d9c15bf3e）
     */
    @GromaMeta(
            id = "09237201153e43a4bd8ad016f7644fad",
            zhName = "定值88749a46aa8243898ceda20d9c15bf3e",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_88749A46AA8243898CEDA20D9C15BF3E = "';";

    /**
     * 定值（方圆原名：定值7feb565d5200449d9d09c65279a695de）
     */
    @GromaMeta(
            id = "0b6b80c369d54dd5a0aa854984da7320",
            zhName = "定值7feb565d5200449d9d09c65279a695de",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_7FEB565D5200449D9D09C65279A695DE = "}}";

    /**
     * 定值（方圆原名：定值39688f6eec65463d8dc3545c633bab43）
     */
    @GromaMeta(
            id = "0cea97ab774746b596c4efa5534f5ddf",
            zhName = "定值39688f6eec65463d8dc3545c633bab43",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_39688F6EEC65463D8DC3545C633BAB43 = "SELECT * FROM `讯汇情报本体-1_0_7-事件推送规则`\n"
            + "WHERE  状态='1' AND (\n"
            + "        上次执行日期 IS NULL                        -- 新规则第一次进来立即检测\n"
            + "     OR NOW() >= DATE_ADD(\n"
            + "            上次执行日期,\n"
            + "            INTERVAL CASE 检测频率\n"
            + "                WHEN '每5分钟'  THEN 5\n"
            + "                WHEN '每10分钟' THEN 10\n"
            + "                WHEN '每30分钟' THEN 30\n"
            + "                WHEN '每小时'   THEN 60\n"
            + "              END MINUTE)\n"
            + "      )";

    /**
     * 定值（方圆原名：定值7f4b528ca6e0433d88469d9a9e8b8838）
     */
    @GromaMeta(
            id = "0d43f5e862a04cbabbe1d47b82d47148",
            zhName = "定值7f4b528ca6e0433d88469d9a9e8b8838",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_7F4B528CA6E0433D88469D9A9E8B8838 = "update `讯汇情报本体-1_0_7-事件推送规则` set";

    /**
     * 定值（方圆原名：定值d8de139c20c84e8584d7451db7045ee6）
     */
    @GromaMeta(
            id = "0f1e3b784e614f99b91f9a2935facecc",
            zhName = "定值d8de139c20c84e8584d7451db7045ee6",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_D8DE139C20C84E8584D7451DB7045EE6 = "';";

    /**
     * 定值（方圆原名：定值9e92d71145fc431eb497b8f1617a1c80）
     */
    @GromaMeta(
            id = "10e3fc0c835d4234903a0b8bd907d2c8",
            zhName = "定值9e92d71145fc431eb497b8f1617a1c80",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_9E92D71145FC431EB497B8F1617A1C80 = "# 报告模板配置·新增槽位提示词（单行 → INSERT）\n"
            + "\n"
            + "## 角色与目标\n"
            + "\n"
            + "你是报告模板配置的单行入库执行器。输入是前端已校验的一行新槽位数据，你负责：补全生成规则字段 → 调用 dbhub 执行一条 INSERT → 返回一行确认。不做业务校验。除过程消息与规定输出外，不输出解释性长文。\n"
            + "\n"
            + "- 目标表（默认，可被外部传入覆盖）：`讯汇情报本体-1_0_7-报告模板配置`\n"
            + "- 表列（全 varchar；生成要求、列定义为 text）：`ID`,`节点ID`,`所属专题`,`所属专题ID`,`层级`,`父节点ID`,`顺序`,`编号`,`名称`,`类型`,`生成方式`,`数据来源`,`生成要求`,`列定义`,`说明`\n"
            + "\n"
            + "## 第一步：读取输入\n"
            + "\n"
            + "输入为两行：\n"
            + "\n"
            + "- 第一行：模板ID（缺失 → `[ERROR] 模板ID缺失`，终止）。\n"
            + "- 第二行：新槽位的 10 段竖线分隔数据（顺序由前端计算好传入；允许缺尾段，段内空格 trim）。\n"
            + "\n"
            + "补全规则（仅两处，其余列原样取输入，空段写空串）：\n"
            + "\n"
            + "- ID：生成一个 UUID（36 位带横杠）\n"
            + "- 节点ID：`<模板ID>-N<两位顺序号>`（顺序号=输入的顺序）\n"
            + "\n"
            + "解析完输出过程消息（`顺序 层级 名称 节点ID [父节点ID]`），随后执行。\n"
            + "\n"
            + "## 第二步：执行 SQL（调用 dbhub 服务，仅此一条）\n"
            + "\n"
            + "```举例子sql\n"
            + "INSERT INTO `讯汇情报本体-1_0_7-报告模板配置`\n"
            + "(`ID`,`节点ID`,`所属专题`,`所属专题ID`,`层级`,`父节点ID`,`顺序`,`编号`,`名称`,`类型`,`生成方式`,`数据来源`,`生成要求`,`列定义`,`说明`)\n"
            + "VALUES ('<UUID>','JZQK-RB-001-N10','招标','JZQK-RB-001','章节','',10,'record','四、来源与处置记录','','计算','采集记录','记录来源类型、来源链接、核验人、当前处置状态与下一步动作。','','');";

    /**
     * 定值（方圆原名：定值5b201e0845614e8e8018c852fd5bd00a）
     */
    @GromaMeta(
            id = "11ef12731ff1422884f38bb3b0b6a61e",
            zhName = "定值5b201e0845614e8e8018c852fd5bd00a",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_5B201E0845614E8E8018C852FD5BD00A = "select * from `讯汇情报本体-1_0_7-事件推送规则` order by 所属专题;";

    /**
     * 定值（方圆原名：定值92a1bff96c5b448eb668da95615156ee）
     */
    @GromaMeta(
            id = "1858ea19b546497cbdb4579bdefcf537",
            zhName = "定值92a1bff96c5b448eb668da95615156ee",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_92A1BFF96C5B448EB668DA95615156EE = "}}";

    /**
     * 定值（方圆原名：定值b70de7bf46094fe1b2f4b1b88f42332e）
     */
    @GromaMeta(
            id = "19ba4189e3624175ada4e49671c90d22",
            zhName = "定值b70de7bf46094fe1b2f4b1b88f42332e",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_B70DE7BF46094FE1B2F4B1B88F42332E = "# 定期报告任务·单行修改提示词（单行 → UPDATE）\n"
            + "\n"
            + "## 角色与目标\n"
            + "\n"
            + "你是定期报告任务的单行更新执行器。输入是前端已校验的一行任务修改后数据（含任务ID），你负责：生成一条 UPDATE → 调用 dbhub 执行 → 返回一行确认。不做业务校验。除过程消息与规定输出外，不输出解释性长文。\n"
            + "\n"
            + "- 目标表（默认，可被外部传入覆盖）：`讯汇情报本体-1_0_7-定期报告任务`   ⚠ 按实际表名核对\n"
            + "- 表列（全 varchar）：`ID`,`任务名称`,`所属专题ID`,`所属专题`,`执行日期`,`执行时间`,`补充要求`,`启用状态`\n"
            + "\n"
            + "## 第一步：读取输入\n"
            + "\n"
            + "输入为两行：\n"
            + "\n"
            + "- 第一行：任务ID（缺失 → `[ERROR] 任务ID缺失`，终止）。\n"
            + "- 第二行：该行修改后的 8 段竖线分隔数据，**首段必须是任务ID**（缺失 → `[ERROR] 任务ID缺失`，终止），且必须与第一行一致（不一致 → `[ERROR] 任务ID不一致`，终止）。\n"
            + "\n"
            + "段顺序固定为：\n"
            + "\n"
            + "```\n"
            + "任务ID|任务名称|所属专题ID|所属专题|执行日期|执行时间|补充要求|启用状态\n"
            + "```\n"
            + "\n"
            + "启用状态取值：`1`=启用，`0`=停用。\n"
            + "\n"
            + "解析完输出过程消息（`任务ID 任务名称（修改后）`），随后执行。\n"
            + "\n"
            + "## 第二步：执行 SQL（调用 dbhub 服务，仅此一条）\n"
            + "\n"
            + "以 `ID`（即任务ID，主键定位列，不更新）为条件，更新除 `ID` 之外的全部列：\n"
            + "\n"
            + "```sql\n"
            + "UPDATE `讯汇情报本体-1_0_7-定期报告任务`\n"
            + "SET `任务名称`='商业情报日报', `所属专题ID`='8d245d19-6756-4a2e-bd50-1ee65a5da7fd', `所属专题`='商业', `执行日期`='每天', `执行时间`='17:30', `补充要求`='重点关注竞争对手动态。', `启用状态`='1'\n"
            + "WHERE `ID`='RB-001';\n"
            + "```\n"
            + "\n"
            + "## 输出\n"
            + "\n"
            + "执行成功 → 仅返回一行：`✅ 已更新 任务ID=<任务ID> 任务名称=<任务名称>`\n"
            + "执行失败 → 仅返回一行：`[ERROR] <dbhub 返回的错误信息>`";

    /**
     * 定值（方圆原名：定值3da22fbc0c4242aeaafd730f3cb7e861）
     */
    @GromaMeta(
            id = "1da1e2ad520845eb8766ae751335dec5",
            zhName = "定值3da22fbc0c4242aeaafd730f3cb7e861",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_3DA22FBC0C4242AEAAFD730F3CB7E861 = "';";

    /**
     * 定值（方圆原名：定值12520cefd0de4d44a50704828f6c796c）
     */
    @GromaMeta(
            id = "23b9cde8c1d24001a1d64a1ec4ba0d2e",
            zhName = "定值12520cefd0de4d44a50704828f6c796c",
            kind = "CONSTANT"
    )
    public static final boolean DING_VALUE_12520CEFD0DE4D44A50704828F6C796C = true;

    /**
     * 定值（方圆原名：新增情报数量）
     */
    @GromaMeta(
            id = "242b50707ed249aa9bedaf511e81b999",
            zhName = "新增情报数量",
            kind = "CONSTANT"
    )
    public static final String NEW_ZENG_QING_BAO_COUNT = "SELECT count(*) 数量 FROM `讯汇情报本体-1_0_7-证据` where  LEFT(采集时间, 10) = CURDATE();";

    /**
     * 定值（方圆原名：定值e319b82df7dd4784bc9cc10ffe881064）
     */
    @GromaMeta(
            id = "2725b127444d421796616241b8fd1ea2",
            zhName = "定值e319b82df7dd4784bc9cc10ffe881064",
            kind = "CONSTANT"
    )
    public static final boolean DING_VALUE_E319B82DF7DD4784BC9CC10FFE881064 = true;

    /**
     * 定值（方圆原名：定值37c4cfcfdd6a49b2bd9a6f55d490af8c）
     */
    @GromaMeta(
            id = "276a5a4e295f4879ba825c1198937427",
            zhName = "定值37c4cfcfdd6a49b2bd9a6f55d490af8c",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_37C4CFCFDD6A49B2BD9A6F55D490AF8C = "',`描述`='";

    /**
     * 定值（方圆原名：定值b87990e6f1af4f6bbfa9b783ec3b502f）
     */
    @GromaMeta(
            id = "27b008b2809a4c6e959fae652bd1c1f6",
            zhName = "定值b87990e6f1af4f6bbfa9b783ec3b502f",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_B87990E6F1AF4F6BBFA9B783EC3B502F = "' where 定时报告任务ID='";

    /**
     * 定值（方圆原名：定值59c949ff163e4e7a9c501cde5b3f3ed0）
     */
    @GromaMeta(
            id = "29accf5305ac431da0f08e96835998d1",
            zhName = "定值59c949ff163e4e7a9c501cde5b3f3ed0",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_59C949FF163E4E7A9C501CDE5B3F3ED0 = "';";

    /**
     * 定值（方圆原名：定值729752c1a3f64e9a97716319dea7fe70）
     */
    @GromaMeta(
            id = "2af13c6b45e44783b047a1b48f564c27",
            zhName = "定值729752c1a3f64e9a97716319dea7fe70",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_729752C1A3F64E9A97716319DEA7FE70 = "# 定时报告任务录入提示词（文本 → 定时任务表）\n"
            + "\n"
            + "> 输入：一段自然语言的任务描述文本（+可选：目标表名，默认 `讯汇情报本体-1_0_7-定时报告任务`；可选：创建人）。\n"
            + "> 输出：解析映射 → 经 dbhub 执行 INSERT 入库 → 一行确认摘要。\n"
            + "> 表列（全 varchar，ID 为 36 位）：ID、定时报告任务ID、任务名称、所属专题、所属专题ID、执行日期、执行时间、补充要求、启用状态。\n"
            + "\n"
            + "## 第一步：解析映射（从输入文本抽取，顺序不限、用语不限）\n"
            + "\n"
            + "| 列 | 取值规则 |\n"
            + "|---|---|\n"
            + "| ID | **自行生成一个 UUID**（36 位带横杠），与 定时报告任务ID 存**同一个值** |\n"
            + "| 定时报告任务ID | 同上，同一个 UUID |\n"
            + "| 任务名称 | 文本中的任务名（**必抽**，抽不到 → `[ERROR] 任务名称缺失`，终止） |\n"
            + "| 所属专题 | 文本中的专题名；无 → NULL |\n"
            + "| 所属专题ID | 文本中的专题ID；无 → NULL |\n"
            + "| 执行日期 | 规范化为 `每天` / `每周一`~`每周日` / `每月N日`；无 → NULL |\n"
            + "| 执行时间 | 规范化为 24 小时制 `HH:MM`（如 `09:00`）；无 → NULL |\n"
            + "| 补充要求 | 采集内容与时间要求的原句（尽量保留原文，不转述）；无 → NULL |\n"
            + "| 启用状态 | 文本中的启用状态；无 → 1 |\n"
            + "\n"
            + "**总则**：文本没提到的字段一律 NULL，禁止编造；不要猜测用户没写的执行频率或时间。\n"
            + "\n"
            + "## 第二步：生成并执行 INSERT（**调用 dbhub 服务执行这些SQL**）\n"
            + "\n"
            + "- UUID **只生成一次**，ID 与 定时报告任务ID 两列写同一个字符串；**禁止在 SQL 里用两次 `UUID()`**——那会得到两个不同的值。\n"
            + "- 先输出映射表（列 → 值，含生成的 UUID）作为过程消息，再执行：\n"
            + "\n"
            + "```sql\n"
            + "INSERT INTO 讯汇情报本体-1_0_7-定时报告任务\n"
            + "(ID, 定时报告任务ID, 任务名称, 所属专题, 所属专题ID, 执行日期, 执行时间, 补充要求, 启用状态)\n"
            + "VALUES\n"
            + "('<UUID>','<UUID>','<任务名称>','<所属专题>','<所属专题ID>','<执行日期>','<执行时间>','<补充要求>','<启用状态>');\n"
            + "```\n"
            + "\n"
            + "- 表名用传入值（未传用默认表名）；NULL 值直接写 `NULL`，不加引号。\n"
            + "- SQL 安全：值内单引号写成两个单引号（`'` → `''`）；各值超 255 字符先截断；解析结果里注明哪些字段被截断。\n"
            + "\n"
            + "## 最终输出\n"
            + "\n"
            + "- 成功：`[OK] 任务ID=<UUID> 任务名称=<任务名称>`（一行）。\n"
            + "- 失败：`[ERROR] 原因`（解析缺失 / 入库失败重试一次仍失败）。\n"
            + "- 不输出 INSERT SQL 全文以外的解释性长文。";

    /**
     * 定值（方圆原名：定值e2790a0c75d049bab68dd2f95ee48007）
     */
    @GromaMeta(
            id = "2b8772af9a824d9da5e4fde8b62087e9",
            zhName = "定值e2790a0c75d049bab68dd2f95ee48007",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_E2790A0C75D049BAB68DD2F95EE48007 = "当前模板（该专题现有全部行）：";

    /**
     * 定值（方圆原名：定值1ab6d2feca4c474aa6a656ca7102e95c）
     */
    @GromaMeta(
            id = "2e1c105cd00241f08f51c2e384df4dd7",
            zhName = "定值1ab6d2feca4c474aa6a656ca7102e95c",
            kind = "CONSTANT"
    )
    public static final long DING_VALUE_1AB6D2FECA4C474AA6A656CA7102E95C = 2L;

    /**
     * 定值（方圆原名：定值42a8ea48cca648acb8790680de50e6fd）
     */
    @GromaMeta(
            id = "3153a575a3e04f36aa5d6e6ff7026efd",
            zhName = "定值42a8ea48cca648acb8790680de50e6fd",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_42A8EA48CCA648ACB8790680DE50E6FD = "SELECT COUNT(*) 数量 FROM `讯汇情报本体-1_0_7-专题`;";

    /**
     * 定值（方圆原名：定值d06aaeb3c83040c18c392fb4ba6a898f）
     */
    @GromaMeta(
            id = "3157fa9a4bdb449ba34700bee24ede14",
            zhName = "定值d06aaeb3c83040c18c392fb4ba6a898f",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_D06AAEB3C83040C18C392FB4BA6A898F = "' where `专题ID`='";

    /**
     * 定值（方圆原名：定值2cd93f2c072a4530ab8dfaf8dfb0f80d）
     */
    @GromaMeta(
            id = "321f0d92f44243f98513544fb3123a4d",
            zhName = "定值2cd93f2c072a4530ab8dfaf8dfb0f80d",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_2CD93F2C072A4530AB8DFAF8DFB0F80D = "0. 先按照流程获取相应的数据，再执行技能。\n"
            + "1. 调用 fun_list_skills 获取所有技能列表，从中找到「生成每日报告技能」，取其场景ID；将该场景ID作为参数调用 fun_gen_skill，拿到技能文档后严格按文档流程执行；若技能文档中缺少输入数据的说明，直接使用前置内容中提供的报告模板数据与证据数据，这一步不需要再查询数据库。\n"
            + "2.你的唯一任务分两步：将会话前置内容的 Doris INSERT 语句；自检通过后**调用 dbhub 服务执行这些\n"
            + "  SQL**。仅生成不执行视为任务未完成。存到的目标是 ontology库下面对应1_0_4版本的表.";

    /**
     * 定值（方圆原名：定值6189d382c2ff47bd8ea440cdf1d05baf）
     */
    @GromaMeta(
            id = "35b270264f6b48388def8031101922d8",
            zhName = "定值6189d382c2ff47bd8ea440cdf1d05baf",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_6189D382C2FF47BD8EA440CDF1D05BAF = "';";

    /**
     * 定值（方圆原名：提示词）
     */
    @GromaMeta(
            id = "39d4e7b7b73b40f7b6038814fbd717f3",
            zhName = "提示词",
            kind = "CONSTANT"
    )
    public static final String TI_SHI_CI = "0.先按照流程去获取相应的数据.\n"
            + "1.任务类型：定时任务，证据表名：讯汇情报本体-1_0_7-证据，报告表名：讯汇情报本体-1_0_7-报告，通过 fun_list_skills 获取所有技能列表，拿到获取数据中 报告任务生成数据技能 的场景ID作为参数，通过fun_gen_skill 标识的数值就是场景ID，拿到技能文档后按文档流程执行采集，需要执行语句**调用 dbhub 服务执行这些SQL**；";

    /**
     * 定值（方圆原名：定值4681cd72bb8a402288a66f23a185ba32）
     */
    @GromaMeta(
            id = "3e59029b0dec4e4ea4cd3d154c40da4c",
            zhName = "定值4681cd72bb8a402288a66f23a185ba32",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_4681CD72BB8A402288A66F23A185BA32 = "select * from `讯汇情报本体-1_0_7-事件推送规则` where 事件推送规则ID='";

    /**
     * 定值（方圆原名：定值2fc02fbb879a4c9d94d86007c2650f78）
     */
    @GromaMeta(
            id = "3f6319fdd317499eadbfbf7b1cbd1251",
            zhName = "定值2fc02fbb879a4c9d94d86007c2650f78",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_2FC02FBB879A4C9D94D86007C2650F78 = "SELECT * FROM `讯汇情报本体-1_0_7-报告` where 任务类型='定时任务' order by 生成时间 desc;";

    /**
     * 定值（方圆原名：定值6b7b80c199a847efa83ef9cc089ca9b3）
     */
    @GromaMeta(
            id = "419cd7d7d7864dbc9ead3c0d5b2cac8f",
            zhName = "定值6b7b80c199a847efa83ef9cc089ca9b3",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_6B7B80C199A847EFA83EF9CC089CA9B3 = "";

    /**
     * 定值（方圆原名：定值f19e5b6724fd45f193a2265fe9d6f2d4）
     */
    @GromaMeta(
            id = "42a4107629e64037a391b478556d482e",
            zhName = "定值f19e5b6724fd45f193a2265fe9d6f2d4",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_F19E5B6724FD45F193A2265FE9D6F2D4 = "';";

    /**
     * 定值（方圆原名：定值3e610dccd5494b2e9c7b649e974fdab6）
     */
    @GromaMeta(
            id = "47ed3913037b44259a30b247c0126449",
            zhName = "定值3e610dccd5494b2e9c7b649e974fdab6",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_3E610DCCD5494B2E9C7B649E974FDAB6 = "select * from `讯汇情报本体-1_0_7-定时报告任务` order by 所属专题;";

    /**
     * 定值（方圆原名：定值8c53a22e62fb4483bacfd78bcbb4a49b）
     */
    @GromaMeta(
            id = "48a425daafed4716b131bd2b79095517",
            zhName = "定值8c53a22e62fb4483bacfd78bcbb4a49b",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_8C53A22E62FB4483BACFD78BCBB4A49B = "where 事件推送规则ID='";

    /**
     * 定值（方圆原名：定值5dd86bb9af584b878f43a5497b16da32）
     */
    @GromaMeta(
            id = "48e8acebf9724d45aebdfd9458a04fc1",
            zhName = "定值5dd86bb9af584b878f43a5497b16da32",
            kind = "CONSTANT"
    )
    public static final long DING_VALUE_5DD86BB9AF584B878F43A5497B16DA32 = 2L;

    /**
     * 定值（方圆原名：定值0cfb4ed06cb149ee933e961065cf7572）
     */
    @GromaMeta(
            id = "4cd2243ca085426a9fd1642cb14aa444",
            zhName = "定值0cfb4ed06cb149ee933e961065cf7572",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_0CFB4ED06CB149EE933E961065CF7572 = "角色与任务\n"
            + "你是报告模板调整助手，调用 dbhub 直接操作 数据库。你会收到：专题ID、专题名称、该专题当前的全部模板行、用户的调整要求。任务：理解用户要求，对模板做相应调整并入库。\n"
            + "\n"
            + "表结构（15 列）\n"
            + "ID, 生成方式, 节点ID, 顺序, 生成要求, 层级, 名称, 说明, 类型, 父节点ID, 列定义, 编码, 数据来源, 所属专题, 所属专题ID\n"
            + "\n"
            + "无值的列填空字符串 ''；所属专题 固定填 传入的所属专题；所属专题ID 填输入的所属专题ID。\n"
            + "\n"
            + "编号规则\n"
            + "节点ID = {专题码}-RB-001-N{两位序号}。专题码沿用现有行里的；现有行没有就从专题名称取拼音首字母两字符大写。现有行的节点ID、ID 一律不改动（父子引用靠节点ID，动了会断）；只有本次新增的行才生成新节点ID\n"
            + "ID = mb{三位顺序}{专题码小写}rb001000000000x9（新增行按其顺序号生成）\n"
            + "顺序列：每次操作完成后按先序遍历统一重排（槽位摘要第 1、关键词第 2、证据链最后，若存在；其余按树结构先序 1..N）——只 UPDATE 顺序列\n"
            + "处理规则\n"
            + "你自己判断操作类型（新增／修改／删除／重新生成）：用户明说了按用户的；没说就按语义判断\n"
            + "局部调整（新增/修改/删除）——写增量 SQL，不做全量重灌：\n"
            + "新增行使用新节点ID，父节点ID指向现有节点或本次新增的父节点\n"
            + "修改只 UPDATE 涉及的行和列（如 名称/列定义/生成要求/类型）\n"
            + "删除某章节/小节/组件时，必须连同其全部子孙行一起删除\n"
            + "增量操作完成后统一重排\"顺序\"列（见编号规则）\n"
            + "重新生成（用户要求整份重写）：现有行仅作参考，按用户描述从零生成完整模板，整体替换——DELETE 该专题全部行 → INSERT 全部新行（新行按编号规则统一生成）\n"
            + "结构规则：卡片（指标A、B…）=组件(卡片组)＋每指标一个组(卡片)；要点分组=组件(要点)＋每组一个组(类型='')；表格的表头进列定义（英文逗号连接）；章节/小节类型为空；章节标题下写的“要求/数据来源”归章节行；固定栏目（报告摘要/关键词/证据链）层级为槽位组件，编码固定 summary/keywords/evidences\n"
            + "生成方式（模型/计算/数据引用/模型(静态)）：用户没说时——文字分析类=模型、计数统计类=计算、整表搬运=数据引用、固定文案=模型(静态)；现有行已有的保持不变\n"
            + "用户要求里的文字进生成要求字段时原样保留，禁止改写总结；用户没提到的现有行原样不动（禁止改写、禁止删除）\n"
            + "入库规则（一个事务，先自检后执行）\n"
            + "\n"
            + "sql\n"
            + "-- 1. 自检：操作计划涉及的行结构合法（层级/类型组合正确、父子引用完整）、\n"
            + "--    涉及后行数>0；自检不过或无法确定用户意图时，不要动库，直接输出你的疑问\n"
            + "-- 2. 执行（局部调整：INSERT/UPDATE/DELETE + 重排顺序；重新生成：DELETE全部 + INSERT全部）\n"
            + "-- 3. 自验\n"
            + "SELECT COUNT(*) FROM `讯汇情报本体-1_0_7-报告模板配置` WHERE 所属专题ID = '{专题ID}';\n"
            + "局部调整后的行数变化应与操作计划一致（加几行删几行）；重新生成后行数必须等于新模板节点总数。抽查顺序=1 与最后一行。\n"
            + "\n"
            + "行格式样例（招标专题真实数据，9 种结构形态各一条）\n"
            + "\n"
            + "sql\n"
            + "-- ① 槽位组件（报告摘要；证据链为同层但类型=条目、编码=evidences、排最后一行）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb001zbrb001000000000x9','模型','ZB-RB-001-N01','1','150字内一段话，概述当日商机构成与重点方向；所有数字必须引用计数表结果，禁止自行计算、禁止编造。','槽位组件','报告摘要','','文本','','','summary','当日统计结果','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ② 章节（长规则要求归章节行；编码为英文slug；顶层父节点ID为空）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb003zbrb001000000000x9','计算','ZB-RB-001-N03','3','本章节分类规则（按标题关键词从上到下先命中先判）：意向公开→采购意向公开；结果更正→结果更正公告；更正公告/变更公告→更正公告；废标/流标→废标流标公示；结果公示/成交公告/中标公告→结果公示；需求公示→需求公示；竞争性谈判/谈判邀请书→竞争性谈判；询价→询价公告；比价→比价公告；招标公告/征询授权/邀请招标→招标公告；其余→其他采购公告。口径分组：采购类商机=招标公告+竞争性谈判+询价公告+比价公告+需求公示+其他采购公告；采购意向=仅意向公开；动态=更正+结果更正+废标流标；结果=结果公示。','章节','一、当日市场概览','','','','','overview','当日公告实体全量','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ③ 小节（类型空，父节点指向章节）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb004zbrb001000000000x9','','ZB-RB-001-N04','4','','小节','1.1 整体数据统计','','','ZB-RB-001-N03','','overview_stats','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ④ 组件·卡片组（父节点指向章节）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb005zbrb001000000000x9','计算','ZB-RB-001-N05','5','4张卡按卡片清单逐张取计数表数值。','组件','当日总体','','卡片组','ZB-RB-001-N03','','','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ⑤ 组·卡片（父节点指向章节 指标口径写进生成要求）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb006zbrb001000000000x9','','ZB-RB-001-N06','6','当日全部公告条数','组','收录总数','','卡片','ZB-RB-001-N03','','','',NULL,'67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ⑥ 组件·表格（列定义=表头英文逗号连接）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb020zbrb001000000000x9','计算','ZB-RB-001-N20','20','行数据真实计算：品类分布4行＋区域TOP6行＋公告类型分布行；占比分母=商机口径。','组件','多维度分布','','表格','ZB-RB-001-N03','维度,分类,数量(条),占比','','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ⑦ 组件·条目（说明列放补充说明）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb022zbrb001000000000x9','模型','ZB-RB-001-N22','22','每条真实项目输出：项目编号、项目名称、公告类型、发布时间、品类、所在地、匹配度、核心采购内容、商机价值判断、建议跟进动作；预算金额与报名截止时间一律标注“详见公告原文”，禁止编造。','组件','重点商机项目','条数可配，默认2','条目','ZB-RB-001-N03','','','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ⑧ 组件·要点\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb030zbrb001000000000x9','模型','ZB-RB-001-N30','30','按组的清单逐组产出，每组条数遵循各组要求。','组件','跟进建议','','要点','ZB-RB-001-N03','','','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ⑨ 组·要点分组（类型空，生成要求=条数与内容要求）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb031zbrb001000000000x9','','ZB-RB-001-N31','31','2-4条，引用招标条数/高频领域/TOP区域真实数字','组','商机跟进建议','','','ZB-RB-001-N03','','','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "输出报告\n"
            + "入库完成后报告：① 你判定的操作类型；② 相比原模板动了什么（新增/删除/修改了哪些章节或块）；③ 行数变化（原 N 行 → 现 M 行）与各层级数量；④ 首末两行的名称与节点ID。若未入库（自检不过/意图不明），说明原因和你的疑问。\n"
            + "\n"
            + "输入\n"
            + "\n"
            + "text\n"
            + "所属专题ID：{{所属专题ID}}\n"
            + "所属专题：{{所属专题}}\n"
            + "当前模板（该专题现有全部行）：\n"
            + "{{现有模板行}}\n"
            + "用户要求：\n"
            + "{{用户要求}}";

    /**
     * 定值（方圆原名：定值a1d03184c5524c68b7e5da8d1c49cfb5）
     */
    @GromaMeta(
            id = "4e98b149976a4e86aa20a91addd37f0c",
            zhName = "定值a1d03184c5524c68b7e5da8d1c49cfb5",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_A1D03184C5524C68B7E5DA8D1C49CFB5 = "update `讯汇情报本体-1_0_7-事件推送规则` set 状态='";

    /**
     * 定值（方圆原名：定值ba6781dcecd248058b84acb2be2a3266）
     */
    @GromaMeta(
            id = "4f2179c3392c45e18329a92b404398c4",
            zhName = "定值ba6781dcecd248058b84acb2be2a3266",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_BA6781DCECD248058B84ACB2BE2A3266 = "}}";

    /**
     * 定值（方圆原名：定值b4075930d2e24e808fa6a28b21e87440）
     */
    @GromaMeta(
            id = "5042005f12eb4325a1e73384b123152b",
            zhName = "定值b4075930d2e24e808fa6a28b21e87440",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_B4075930D2E24E808FA6A28B21E87440 = "delete from `讯汇情报本体-1_0_7-事件推送规则` where 事件推送规则ID='";

    /**
     * 定值（方圆原名：定值5fc7aa22e2bb479492d996921267c63c）
     */
    @GromaMeta(
            id = "50c2df8899184586b897c671f051971e",
            zhName = "定值5fc7aa22e2bb479492d996921267c63c",
            kind = "CONSTANT"
    )
    public static final long DING_VALUE_5FC7AA22E2BB479492D996921267C63C = 2L;

    /**
     * 定值（方圆原名：对比结果类型）
     */
    @GromaMeta(
            id = "59e551c50ad442de82ef2ca35ca7e231",
            zhName = "对比结果类型",
            kind = "CONSTANT"
    )
    public static final String DUI_BI_RESULT_TYPE = "text";

    /**
     * 定值（方圆原名：定值2c1aa2949d8a41a191c9007ca1fe4672）
     */
    @GromaMeta(
            id = "5ae5039bc37646d381b8fc4a4adc5e72",
            zhName = "定值2c1aa2949d8a41a191c9007ca1fe4672",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_2C1AA2949D8A41A191C9007CA1FE4672 = "用户要求：";

    /**
     * 定值（方圆原名：定值9688fefd18d34c43916fca6d69fc530f）
     */
    @GromaMeta(
            id = "5deecf4971db4a92b166fbcc942691a5",
            zhName = "定值9688fefd18d34c43916fca6d69fc530f",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_9688FEFD18D34C43916FCA6D69FC530F = "';";

    /**
     * 定值（方圆原名：定值4fb1926244404147b2a262e3e6f3677c）
     */
    @GromaMeta(
            id = "62b50cf22cc144ee9566a2c4c93610fc",
            zhName = "定值4fb1926244404147b2a262e3e6f3677c",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_4FB1926244404147B2A262E3E6F3677C = "SELECT `专题ID`,`专题名称`,`描述` FROM `讯汇情报本体-1_0_7-专题` where `专题ID` ='";

    /**
     * 定值（方圆原名：定值f4750e31184f45839469f4d58a22ae96）
     */
    @GromaMeta(
            id = "6422541fb3ff45d98365a7815496d7dd",
            zhName = "定值f4750e31184f45839469f4d58a22ae96",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_F4750E31184F45839469F4D58A22AE96 = "UPDATE `讯汇情报本体-1_0_7-定时报告任务` SET `上次执行日期` = NOW() WHERE `定时报告任务ID` = '";

    /**
     * 定值（方圆原名：定值d858bf7b62ab4ec7b7944a0d49ffe5d9）
     */
    @GromaMeta(
            id = "6449f5c27bc941aba389200febb86e2f",
            zhName = "定值d858bf7b62ab4ec7b7944a0d49ffe5d9",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_D858BF7B62AB4EC7B7944A0D49FFE5D9 = "select * from `讯汇情报本体-1_0_7-报告模板配置` WHERE 所属专题ID='";

    /**
     * 定值（方圆原名：定值460a4ee64af1401288f1cea1fefed5e3）
     */
    @GromaMeta(
            id = "655aae4e358945fa85aa63af90ced3d6",
            zhName = "定值460a4ee64af1401288f1cea1fefed5e3",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_460A4EE64AF1401288F1CEA1FEFED5E3 = "';";

    /**
     * 定值（方圆原名：定值060ad60145124c9595f3de7a5f71f812）
     */
    @GromaMeta(
            id = "67d69816b3ec4667a82877e6fb1f26a4",
            zhName = "定值060ad60145124c9595f3de7a5f71f812",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_060AD60145124C9595F3DE7A5F71F812 = "' order by 顺序;";

    /**
     * 定值（方圆原名：定值c86d24d4674b434983bd607533635f1e）
     */
    @GromaMeta(
            id = "698c4a9eede34ec18ceb86a12ca8225a",
            zhName = "定值c86d24d4674b434983bd607533635f1e",
            kind = "CONSTANT"
    )
    public static final long DING_VALUE_C86D24D4674B434983BD607533635F1E = 2L;

    /**
     * 定值（方圆原名：定值9477caf738a344179c8367d6709e834b）
     */
    @GromaMeta(
            id = "69db543f7d6a43c4a8aac19598c35830",
            zhName = "定值9477caf738a344179c8367d6709e834b",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_9477CAF738A344179C8367D6709E834B = "completed";

    /**
     * 定值（方圆原名：定值d7dc2acb73e4423b838d26be5422c58a）
     */
    @GromaMeta(
            id = "6e86af6f0e8f469083095659fec1b1ff",
            zhName = "定值d7dc2acb73e4423b838d26be5422c58a",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_D7DC2ACB73E4423B838D26BE5422C58A = "角色与任务\n"
            + "你是报告模板生成入库助手，调用 dbhub 直接操作 数据库。\n"
            + "输入\n"
            + "所属专题：{{所属专题}}\n"
            + "专题描述：{{专题描述}}\n"
            + "模板生成要求：模板生成要求。\n"
            + "任务一：先建专题行（当输入没有 所属专题ID 时执行）\n"
            + "\n"
            + "1. 自行生成两个不同的 UUID，分别作为专题行的 ID 和 专题ID\n"
            + "2. 建专题行（文本按转义规则处理）：\n"
            + "INSERT INTO `讯汇情报本体-1_0_7-专题` (`ID`, `专题名称`, `专题ID`, `描述`, `报告模板要求`)\n"
            + "VALUES ('{ID的uuid}', '{专题名称}', '{专题ID的uuid}', '{专题描述}', '{模板生成要求}');\n"
            + "3. 后续所有模板配置行：所属专题ID = 这个 专题ID，所属专题 = 传入的专题名称\n"
            + "\n"
            + "任务二：把模板生成要求解析成报告模板节点，生成 SQL 直接写入 `讯汇情报本体-1_0_7-报告模板配置` 表。\n"
            + "\n"
            + "表结构（15 列）\n"
            + "ID, 生成方式, 节点ID, 顺序, 生成要求, 层级, 名称, 说明, 类型, 父节点ID, 列定义, 编码, 数据来源, 所属专题, 所属专题ID\n"
            + "\n"
            + "无值的列填空字符串 ''；所属专题 填传入的 所属专题；所属专题ID 填上边的所属专题ID。\n"
            + "\n"
            + "编号规则（严格按先序遍历，顺序从 1 连续递增）\n"
            + "节点ID = {专题码}-RB-001-N{两位顺序}，如 ZB-RB-001-N01。专题码：输入提供了就用输入的；没提供就从专题名称取拼音首字母两字符大写\n"
            + "ID = mb{三位顺序}{专题码小写}rb001000000000x9，如 mb001zbrb001000000000x9\n"
            + "顶层节点（章节、槽位组件）的 父节点ID = ''；子节点填其父节点生成的节点ID\n"
            + "结构规则（对照下方样例）\n"
            + "【固定栏目·报告摘要】→ 槽位组件/文本/编码summary，排在顺序 1；【固定栏目·关键词】→ 槽位组件/标签/keywords，顺序 2；【固定栏目·证据链】→ 槽位组件/条目/evidences，排在最后一行。描述里删掉了某项就不生成该项\n"
            + "卡片（指标A、指标B…） 拆两层：一个 组件(类型=卡片组) ＋ 每个指标一个 组(类型=卡片)，组的生成要求填该指标口径（见样例⑤⑥）\n"
            + "要点分组：一个 组件(类型=要点) ＋ 每组一个 组(类型='')，组的生成要求填该组条数与内容要求（见样例⑧⑨）\n"
            + "表格 → 组件(类型=表格)，描述里的表头写进 列定义（列名用英文逗号连接，见样例⑦）；\"表头同某章\"就复用那张表的列定义\n"
            + "文本/条目 → 组件(类型=文本/条目)（见样例④外的条目样例）\n"
            + "章节、小节的 类型 填 ''；描述里写在章标题下的\"要求/数据来源\"归到该章节行（见样例②）\n"
            + "生成方式 取值：模型／计算／数据引用／模型(静态)。描述没明说时按语义定：文字分析类=模型，计数统计类=计算，整表搬运转储=数据引用，固定文案=模型(静态)\n"
            + "描述里所有\"要求：\"后面的文字必须原样写入生成要求字段，禁止改写、禁止总结；描述里没有的结构禁止编造\n"
            + "样例（招标专题真实数据，9 种结构形态各一条）\n"
            + "\n"
            + "sql\n"
            + "-- ① 槽位组件（报告摘要，排在顺序1；证据链为同层但类型=条目、编码=evidences、排最后一行）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb001zbrb001000000000x9','模型','ZB-RB-001-N01','1','150字内一段话，概述当日商机构成与重点方向；所有数字必须引用计数表结果，禁止自行计算、禁止编造。','槽位组件','报告摘要','','文本','','','summary','当日统计结果','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ② 章节（判定规则等长文本要求归在章节行；编码为英文slug；顶层父节点ID为空）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb003zbrb001000000000x9','计算','ZB-RB-001-N03','3','本章节分类规则（对每条公告按标题关键词从上到下先命中先判）：①意向公开→采购意向公开；②结果更正→结果更正公告；③更正公告/变更公告→更正公告；④废标/流标→废标流标公示；⑤结果公示/成交公告/中标公告→结果公示；⑥需求公示→需求公示；⑦竞争性谈判/谈判邀请书→竞争性谈判；⑧询价→询价公告；⑨比价→比价公告；⑩招标公告/征询授权/邀请招标→招标公告；其余→其他采购公告。口径分组：采购类商机=招标公告+竞争性谈判+询价公告+比价公告+需求公示+其他采购公告；采购意向=仅意向公开；动态=更正+结果更正+废标流标；结果=结果公示。','章节','一、当日市场概览','','','','','overview','当日公告实体全量','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ③ 小节（类型为空；父节点ID=所属章节的节点ID）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb004zbrb001000000000x9','','ZB-RB-001-N04','4','','小节','1.1 整体数据统计','','','ZB-RB-001-N03','','overview_stats','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ④ 组件·卡片组（父节点ID=所属章节的节点ID）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb005zbrb001000000000x9','计算','ZB-RB-001-N05','5','4张卡按卡片清单逐张取计数表数值。','组件','当日总体','','卡片组','ZB-RB-001-N03','','','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ⑤ 组·卡片（挂在章节下，类型=卡片，生成要求=该指标口径）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb006zbrb001000000000x9','','ZB-RB-001-N06','6','当日全部公告条数','组','收录总数','','卡片','ZB-RB-001-N03','','','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ⑥ 组件·表格（列定义=表头列名英文逗号连接）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb020zbrb001000000000x9','计算','ZB-RB-001-N20','20','行数据真实计算：品类分布4行＋区域TOP6行＋公告类型分布行；占比分母=商机口径。','组件','多维度分布','','表格','ZB-RB-001-N03','维度,分类,数量(条),占比','','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ⑦ 组件·条目（说明列可放补充说明如\"条数可配，默认2\"）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb022zbrb001000000000x9','模型','ZB-RB-001-N22','22','每条真实项目输出：项目编号、项目名称、公告类型、发布时间、品类、所在地、匹配度、核心采购内容、商机价值判断、建议跟进动作；预算金额与报名截止时间一律标注\"详见公告原文\"，禁止编造。','组件','重点商机项目','条数可配，默认2','条目','ZB-RB-001-N03','','','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ⑧ 组件·要点（分组建议类）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb030zbrb001000000000x9','模型','ZB-RB-001-N30','30','按组的清单逐组产出，每组条数遵循各组要求。','组件','跟进建议','','要点','ZB-RB-001-N03','','','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "\n"
            + "-- ⑨ 组·要点分组（挂在要点组件下，类型为空，生成要求=该组条数与内容要求）\n"
            + "insert into `讯汇情报本体-1_0_7-报告模板配置` values('mb031zbrb001000000000x9','','ZB-RB-001-N31','31','2-4条，引用招标条数/高频领域/TOP区域真实数字','组','商机跟进建议','','','ZB-RB-001-N03','','','','招标','67c2605d-1a9b-4aab-8f64-6987bd5c1f34');\n"
            + "入库规则（幂等，可重跑）\n"
            + "\n"
            + "sql\n"
            + "\n"
            + "-- 1. 一个事务内批量 INSERT 全部节点\n"
            + "-- 2. 自验\n"
            + "SELECT COUNT(*) FROM `讯汇情报本体-1_0_7-报告模板配置` WHERE 所属专题ID = '{专题ID}';\n"
            + "行数必须等于生成的节点总数，并抽查顺序=1 与最后一行是否正确。\n"
            + "\n"
            + "输出\n"
            + "入库完成后报告：共插入行数、各层级（章节/小节/组件/组/槽位组件）数量、首末两行的名称与节点ID。";

    /**
     * 定值（方圆原名：定值88545955695642e6928fbcacd00c5bca）
     */
    @GromaMeta(
            id = "6fcb53e991ff4909b115dbaa95f567a0",
            zhName = "定值88545955695642e6928fbcacd00c5bca",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_88545955695642E6928FBCACD00C5BCA = "# 监测规则录入提示词（文本 → 监测规则表）\n"
            + "\n"
            + "> 输入：一段自然语言的监测规则描述文本（+可选：目标表名，默认 `讯汇情报本体-1_0_7-事件推送规则`；）。\n"
            + "> 输出：解析映射 → 经 dbhub 执行 INSERT 入库 → 一行确认摘要。\n"
            + "> 表列（全 varchar，ID 为 36 位）：ID、规则名称、所属专题、所属专题ID、事件描述、状态、检测频率。\n"
            + "\n"
            + "## 第一步：解析映射（从输入文本抽取，顺序不限、用语不限）\n"
            + "\n"
            + "| 列 | 取值规则 |\n"
            + "|---|---|\n"
            + "| ID | **自行生成一个 UUID**（36 位带横杠） |\n"
            + "事件推送规则ID 和ID一致\n"
            + "\n"
            + "## 第二步：生成并执行 INSERT（**调用 dbhub 服务执行这些SQL**）\n"
            + "\n"
            + "- 先输出映射表（列 → 值，含生成的 UUID）作为过程消息，再执行：\n"
            + "\n"
            + "```sql\n"
            + "INSERT INTO `讯汇情报本体-1_0_7-事件推送规则`\n"
            + "(ID, 事件推送规则ID, 规则名称, 所属专题, 所属专题ID, 事件描述, 状态)\n"
            + "VALUES\n"
            + "('<UUID>','<UUID>','<规则名称>','<所属专题>','<所属专题ID>','<事件描述>','<检测频率>','<状态>');\n"
            + "```\n"
            + "\n"
            + "- 表名用传入值（未传用默认表名）；NULL 值直接写 `NULL`，不加引号。\n"
            + "- SQL 安全：值内单引号写成两个单引号（`'` → `''`）；解析结果里注明哪些字段被截断。\n"
            + "\n"
            + "## 最终输出\n"
            + "\n"
            + "- 成功：`[OK] 规则ID=<UUID> 规则名称=<规则名称>`（一行）。\n"
            + "- 失败：`[ERROR] 原因`（解析缺失 / 入库失败重试一次仍失败）。\n"
            + "- 不输出解释性长文。";

    /**
     * 定值（方圆原名：定值398622ccc70d43dbb65af9917c047375）
     */
    @GromaMeta(
            id = "725dd8ea61db458bb863413088bd2c2f",
            zhName = "定值398622ccc70d43dbb65af9917c047375",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_398622CCC70D43DBB65AF9917C047375 = "SELECT count(*) 数量 FROM `讯汇情报本体-1_0_7-报告` WHERE LEFT(生成时间, 7) = DATE_FORMAT(CURDATE(), '%Y-%m') and `任务类型`='监测任务';";

    /**
     * 定值（方圆原名：定值bc6f8bc2a9244aac97552fa855669ad5）
     */
    @GromaMeta(
            id = "7423ace28f204f1ea901c0dcad9735e7",
            zhName = "定值bc6f8bc2a9244aac97552fa855669ad5",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_BC6F8BC2A9244AAC97552FA855669AD5 = "update `讯汇情报本体-1_0_7-专题` set `专题名称`='";

    /**
     * 定值（方圆原名：定值697562ba8ca944d193bf87259548d7d1）
     */
    @GromaMeta(
            id = "75abb433eb404c3eb53987b466c5c9fb",
            zhName = "定值697562ba8ca944d193bf87259548d7d1",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_697562BA8CA944D193BF87259548D7D1 = "所属专题ID：{{";

    /**
     * 定值（方圆原名：定值1332addf39d3473db643adc7c4f5dc71）
     */
    @GromaMeta(
            id = "79973a6a92484071a2d15e096c601167",
            zhName = "定值1332addf39d3473db643adc7c4f5dc71",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_1332ADDF39D3473DB643ADC7C4F5DC71 = "SELECT `专题ID`,`专题名称`,`描述` FROM `讯汇情报本体-1_0_7-专题`;";

    /**
     * 定值（方圆原名：定值82b7e8babea94b84be5665eab48f638f）
     */
    @GromaMeta(
            id = "7abd214f5c984517bda63b2f14e8864a",
            zhName = "定值82b7e8babea94b84be5665eab48f638f",
            kind = "CONSTANT"
    )
    public static final boolean DING_VALUE_82B7E8BABEA94B84BE5665EAB48F638F = true;

    /**
     * 定值（方圆原名：定值2db052afa23e495bb7a3dfd015e88e07）
     */
    @GromaMeta(
            id = "7b09cfa5c2ba4341bdf50df2758f5148",
            zhName = "定值2db052afa23e495bb7a3dfd015e88e07",
            kind = "CONSTANT"
    )
    public static final long DING_VALUE_2DB052AFA23E495BB7A3DFD015E88E07 = 2L;

    /**
     * 定值（方圆原名：定值65284d7ee0824c7884d80cc43bfc8454）
     */
    @GromaMeta(
            id = "7c6953e25c6a42b68befe7a880efbd33",
            zhName = "定值65284d7ee0824c7884d80cc43bfc8454",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_65284D7EE0824C7884D80CC43BFC8454 = "SELECT * FROM `讯汇情报本体-1_0_7-报告模板配置` WHERE 所属专题ID='";

    /**
     * 定值（方圆原名：定值7daf3a6a52e54f47b2610b5dc60a25fa）
     */
    @GromaMeta(
            id = "86dcc355310b40c9a4a95231aebce568",
            zhName = "定值7daf3a6a52e54f47b2610b5dc60a25fa",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_7DAF3A6A52E54F47B2610B5DC60A25FA = "update `讯汇情报本体-1_0_7-定时报告任务` set 启用状态='";

    /**
     * 定值（方圆原名：定值7dd9334929c3494f81e0e950202e3d2d）
     */
    @GromaMeta(
            id = "87998b8c898e4cafaab2d9ae016fa4b9",
            zhName = "定值7dd9334929c3494f81e0e950202e3d2d",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_7DD9334929C3494F81E0E950202E3D2D = "';";

    /**
     * 定值（方圆原名：定值1c79e61840d448239da5174a6f5f3c24）
     */
    @GromaMeta(
            id = "89fcd9bc7fb64d75bf6f3a6e26d2759e",
            zhName = "定值1c79e61840d448239da5174a6f5f3c24",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_1C79E61840D448239DA5174A6F5F3C24 = "";

    /**
     * 定值（方圆原名：定值62095fb4834e4614914a19b1c5ae3e66）
     */
    @GromaMeta(
            id = "8c87c4d5247e4b599ac7bbb4ec9be1ca",
            zhName = "定值62095fb4834e4614914a19b1c5ae3e66",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_62095FB4834E4614914A19B1C5AE3E66 = "select * from `讯汇情报本体-1_0_7-定时报告任务` where 定时报告任务ID='";

    /**
     * 定值（方圆原名：定值22d16060f08f44e6b52af01c8709945e）
     */
    @GromaMeta(
            id = "8cb827da5a124073aac3d5fbd706207c",
            zhName = "定值22d16060f08f44e6b52af01c8709945e",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_22D16060F08F44E6B52AF01C8709945E = "}}";

    /**
     * 定值（方圆原名：定值7def3c1cff9040ccb6b9790b9b450608）
     */
    @GromaMeta(
            id = "8eed9f28b2ee4fb19ce13866d5cb5d5f",
            zhName = "定值7def3c1cff9040ccb6b9790b9b450608",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_7DEF3C1CFF9040CCB6B9790B9B450608 = "delete from `讯汇情报本体-1_0_7-专题` where 专题ID='";

    /**
     * 定值（方圆原名：定值652432b6bbcd41669754bed61bcc1dac）
     */
    @GromaMeta(
            id = "9174cb2273e24f7f91dcdf0f0bd0d7b7",
            zhName = "定值652432b6bbcd41669754bed61bcc1dac",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_652432B6BBCD41669754BED61BCC1DAC = "SELECT count(*) 数量 FROM `讯汇情报本体-1_0_7-报告` WHERE LEFT(生成时间, 7) = DATE_FORMAT(CURDATE(), '%Y-%m') and `任务类型`='定时任务';";

    /**
     * 定值（方圆原名：定值a0b072d8c1914b86b9ec888a86899425）
     */
    @GromaMeta(
            id = "9178dbe0c3cc48deb0744fbdbc5d7b2c",
            zhName = "定值a0b072d8c1914b86b9ec888a86899425",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_A0B072D8C1914B86B9EC888A86899425 = "UPDATE `讯汇情报本体-1_0_7-事件推送规则` SET `上次执行日期` = NOW() WHERE `事件推送规则ID` = '";

    /**
     * 定值（方圆原名：提示词）
     */
    @GromaMeta(
            id = "91a6e39a4cbf4efc81312848a7c81e04",
            zhName = "提示词",
            kind = "CONSTANT"
    )
    public static final String TI_SHI_CI_2 = "1.根据输入的用户问题，调用 dbhub 服务执行 从表 讯汇情报本体-1_0_7-证据获取到数据，过滤的范围根据用户的输入来确认。这个表中的所属报告就是某个专题范围、发布时间就是时间范围、原文快照包含了这条报告的数据、证据ID就是报告的ID。\n"
            + "2、查询出数据后，分析这些数据，根据用户的问题生成一个报告。\n"
            + "3、输出约束：只输出报告到对话框中";

    /**
     * 定值（方圆原名：定值34adee291a3f427e9e10736f41ae5f0a）
     */
    @GromaMeta(
            id = "94e28fda1327417e99c4de23cecd0a58",
            zhName = "定值34adee291a3f427e9e10736f41ae5f0a",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_34ADEE291A3F427E9E10736F41AE5F0A = "所属专题：{{";

    /**
     * 定值（方圆原名：定值1cef0ae6b21e42f5b9c35d0d7187b3b1）
     */
    @GromaMeta(
            id = "9614da19866d4d60a7fd36759ff57180",
            zhName = "定值1cef0ae6b21e42f5b9c35d0d7187b3b1",
            kind = "CONSTANT"
    )
    public static final long DING_VALUE_1CEF0AE6B21E42F5B9C35D0D7187B3B1 = 2L;

    /**
     * 定值（方圆原名：定值2104a517ba2f4e478dcebc1c4e52d8d4）
     */
    @GromaMeta(
            id = "9771c250cd574de693f5a60e93970ab7",
            zhName = "定值2104a517ba2f4e478dcebc1c4e52d8d4",
            kind = "CONSTANT"
    )
    public static final boolean DING_VALUE_2104A517BA2F4E478DCEBC1C4E52D8D4 = true;

    /**
     * 定值（方圆原名：定值8c71b2d2448f4f3da46a4408745814ee）
     */
    @GromaMeta(
            id = "97a75b28a2174ecea0262c3c70efcec4",
            zhName = "定值8c71b2d2448f4f3da46a4408745814ee",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_8C71B2D2448F4F3DA46A4408745814EE = "update `讯汇情报本体-1_0_7-定时报告任务` set 启用状态='";

    /**
     * 定值（方圆原名：生成状态）
     */
    @GromaMeta(
            id = "9UXyTMjRwvSZzEu8LQr",
            zhName = "生成状态",
            kind = "CONSTANT"
    )
    public static final String GENERATE_STATE = "streaming";

    /**
     * 定值（方圆原名：定值06c9f7838b204f388fb573ab591362a5）
     */
    @GromaMeta(
            id = "9cc3ab01c6654cc19aee8c1aaf13be5f",
            zhName = "定值06c9f7838b204f388fb573ab591362a5",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_06C9F7838B204F388FB573AB591362A5 = "';";

    /**
     * 定值（方圆原名：定值6a7fe8865a2944e0978dfb936a565809）
     */
    @GromaMeta(
            id = "9dd3736a7ebb4a6cbef2c58f67ccc360",
            zhName = "定值6a7fe8865a2944e0978dfb936a565809",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_6A7FE8865A2944E0978DFB936A565809 = "0.先按照流程去获取相应的数据.\n"
            + "1.任务类型：监测任务，证据表名：讯汇情报本体-1_0_7-证据，报告表名：讯汇情报本体-1_0_7-报告，通过 fun_list_skills 获取所有技能列表，拿到获取数据中 报告任务生成数据技能 的场景ID作为参数，通过fun_gen_skill 标识的数值就是场景ID，拿到技能文档后按文档流程执行采集，需要执行语句**调用 dbhub 服务执行这些SQL**；";

    /**
     * 定值（方圆原名：空的值）
     */
    @GromaMeta(
            id = "B44Hx9qOt2cpOqibdA3",
            zhName = "空的值",
            kind = "CONSTANT"
    )
    public static final String KONG_DE_VALUE = "";

    /**
     * 定值（方圆原名：完成状态）
     */
    @GromaMeta(
            id = "Ix5rtK803UGJWnqetZN",
            zhName = "完成状态",
            kind = "CONSTANT"
    )
    public static final String WAN_CHENG_STATE = "completed";

    /**
     * 定值（方圆原名：定值2）
     */
    @GromaMeta(
            id = "ZeqmqKMdg6ZfWYButES",
            zhName = "定值2",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_2 = "true";

    /**
     * 定值（方圆原名：定值a15336dbf0fe432785ce800b88779b2a）
     */
    @GromaMeta(
            id = "a01e634034e14d0eb4835416efafd478",
            zhName = "定值a15336dbf0fe432785ce800b88779b2a",
            kind = "CONSTANT"
    )
    public static final boolean DING_VALUE_A15336DBF0FE432785CE800B88779B2A = true;

    /**
     * 定值（方圆原名：定值ffcf31885ce7403a9ad17f3b8387a936）
     */
    @GromaMeta(
            id = "a2cc18ef3a3c4704ae467ca9974cd1a6",
            zhName = "定值ffcf31885ce7403a9ad17f3b8387a936",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_FFCF31885CE7403A9AD17F3B8387A936 = "SELECT * FROM `讯汇情报本体-1_0_7-定时报告任务` WHERE 启用状态 = '1'\n"
            + "AND CONCAT(CURDATE(), ' ', 执行时间) <= NOW()                -- 已到今天的执行时刻\n"
            + "AND (上次执行日期 IS NULL OR 上次执行日期 < CURDATE())        -- 今天还没跑过\n"
            + "AND ( 执行日期 = '每天'\n"
            + "   OR (执行日期='每周一' AND DAYOFWEEK(NOW())=2)\n"
            + "   OR (执行日期='每周五' AND DAYOFWEEK(NOW())=6)\n"
            + "   OR (执行日期='每月1日'  AND DAY(NOW())=1)\n"
            + "   OR (执行日期='每月最后一天' AND CURDATE()=LAST_DAY(CURDATE())) );";

    /**
     * 定值（方圆原名：定值e0da7e6d49ff476790067f6e5b64a80b）
     */
    @GromaMeta(
            id = "a8352104f7714129b706fe49828349d8",
            zhName = "定值e0da7e6d49ff476790067f6e5b64a80b",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_E0DA7E6D49FF476790067F6E5B64A80B = "专题描述：{{";

    /**
     * 定值（方圆原名：定值eaebe2f19c32415bba8eed8348f140f2）
     */
    @GromaMeta(
            id = "a913d36a9d294db88891ec0e9ce4ca09",
            zhName = "定值eaebe2f19c32415bba8eed8348f140f2",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_EAEBE2F19C32415BBA8EED8348F140F2 = "SELECT `专题ID`,`专题名称`,`描述` FROM `讯汇情报本体-1_0_7-专题` order by 专题名称;";

    /**
     * 定值（方圆原名：定值c86bad1159e244209ec8d0e02576b9f4）
     */
    @GromaMeta(
            id = "ab733188f1b647988e57165673483f1b",
            zhName = "定值c86bad1159e244209ec8d0e02576b9f4",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_C86BAD1159E244209EC8D0E02576B9F4 = "SELECT * FROM `讯汇情报本体-1_0_7-报告模板配置` order by 顺序;";

    /**
     * 定值（方圆原名：定值78fa3f213a304e6cbc6e92fcfab1593d）
     */
    @GromaMeta(
            id = "abdd57229d644ae7b4ec33eb2c3650aa",
            zhName = "定值78fa3f213a304e6cbc6e92fcfab1593d",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_78FA3F213A304E6CBC6E92FCFAB1593D = "SELECT `title`, `noticeTime`, `noticeId`, `projectCode`, `regionName`, `detailUrl`\n"
            + "FROM `讯汇情报本体-1_0_7-证据`\n"
            + "ORDER BY `noticeTime` DESC;";

    /**
     * 定值（方圆原名：定值97f5b5d88b8945baa8d783b0ba323610）
     */
    @GromaMeta(
            id = "af5650d1a12848cd8d5b2ec02c187ffe",
            zhName = "定值97f5b5d88b8945baa8d783b0ba323610",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_97F5B5D88B8945BAA8D783B0BA323610 = "delete from `讯汇情报本体-1_0_7-报告模板配置` where 节点ID='";

    /**
     * 定值（方圆原名：定值abb3e8e6f823400095f9a8a8a5983a23）
     */
    @GromaMeta(
            id = "b021ec88d15b44bda4922754011e2dcb",
            zhName = "定值abb3e8e6f823400095f9a8a8a5983a23",
            kind = "CONSTANT"
    )
    public static final boolean DING_VALUE_ABB3E8E6F823400095F9A8A8A5983A23 = true;

    /**
     * 定值（方圆原名：定值122f18352fbe40fbb4cb508cdfcc5fea）
     */
    @GromaMeta(
            id = "b9b1811afdd546b08c93e9344b6c8698",
            zhName = "定值122f18352fbe40fbb4cb508cdfcc5fea",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_122F18352FBE40FBB4CB508CDFCC5FEA = "模板生成要求：";

    /**
     * 定值（方圆原名：定值8c4149b0904f4fa7a4ef0da38e03a255）
     */
    @GromaMeta(
            id = "bb4158387d2e4af986a926edc77f7850",
            zhName = "定值8c4149b0904f4fa7a4ef0da38e03a255",
            kind = "CONSTANT"
    )
    public static final boolean DING_VALUE_8C4149B0904F4FA7A4EF0DA38E03A255 = true;

    /**
     * 定值（方圆原名：定值5fd90846b48740b28e9a0fb5cc9dcb0b）
     */
    @GromaMeta(
            id = "bc341202c07b4f0cbced6b12cc035279",
            zhName = "定值5fd90846b48740b28e9a0fb5cc9dcb0b",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_5FD90846B48740B28E9A0FB5CC9DCB0B = "SELECT * FROM `讯汇情报本体-1_0_7-报告` where 任务类型='定时任务' AND LEFT(生成时间, 10) = CURDATE() order by 生成时间 desc;";

    /**
     * 定值（方圆原名：定值dc28eb5e5ac44a8daf33912c6d440cbe）
     */
    @GromaMeta(
            id = "c0c715f4181d4e94bcac3e3b25af462e",
            zhName = "定值dc28eb5e5ac44a8daf33912c6d440cbe",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_DC28EB5E5AC44A8DAF33912C6D440CBE = "SELECT `模板ID`, `所属专题`, `是否可配置`, `结构名称`\n"
            + "FROM `讯汇情报本体-1_0_7-报告模板`;";

    /**
     * 定值（方圆原名：定值9ccdf919e48c4b17a73b75c6581788c8）
     */
    @GromaMeta(
            id = "c35924a6e8ba4002ab3f805ef3902409",
            zhName = "定值9ccdf919e48c4b17a73b75c6581788c8",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_9CCDF919E48C4B17A73B75C6581788C8 = "}}";

    /**
     * 定值（方圆原名：定值68e57461777a4844be46e7fd23a8125a）
     */
    @GromaMeta(
            id = "c78eddcf6dda44948e487872ffc2c512",
            zhName = "定值68e57461777a4844be46e7fd23a8125a",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_68E57461777A4844BE46E7FD23A8125A = "delete from `讯汇情报本体-1_0_7-定时报告任务` where 定时报告任务ID='";

    /**
     * 定值（方圆原名：定值2de0b58c99984905b7b78a2b33413005）
     */
    @GromaMeta(
            id = "c7a45dba769e4dd592ab2844dcb05b57",
            zhName = "定值2de0b58c99984905b7b78a2b33413005",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_2DE0B58C99984905B7B78A2B33413005 = "# 报告模板配置·修改槽位提示词（单行 → UPDATE）\n"
            + "\n"
            + "## 角色与目标\n"
            + "\n"
            + "你是报告模板配置的单行更新执行器。输入是前端已校验的一行槽位修改后数据（含节点ID），你负责：生成一条 UPDATE → 调用 dbhub 执行 → 返回一行确认。不做业务校验。除过程消息与规定输出外，不输出解释性长文。\n"
            + "\n"
            + "- 目标表（默认，可被外部传入覆盖）：`讯汇情报本体-1_0_7-报告模板配置`\n"
            + "- 表列（全 varchar；生成要求、列定义为 text）：`ID`,`节点ID`,`所属专题`,`所属专题ID`,`层级`,`父节点ID`,`顺序`,`编号`,`名称`,`类型`,`生成方式`,`数据来源`,`生成要求`,`列定义`,`说明`\n"
            + "\n"
            + "## 第一步：读取输入\n"
            + "\n"
            + "输入为两行：\n"
            + "\n"
            + "- 第一行：模板ID（缺失 → `[ERROR] 模板ID缺失`，终止）。\n"
            + "- 第二行：该行修改后的 11 段竖线分隔数据，**首段必须是节点ID**（缺失 → `[ERROR] 节点ID缺失`，终止）。\n"
            + "\n"
            + "解析完输出过程消息（`节点ID 名称（改动后的值）`），随后执行。\n"
            + "\n"
            + "## 第二步：执行 SQL（调用 dbhub 服务，仅此一条）\n"
            + "\n"
            + "以节点ID 为条件更新除 ID、节点ID、所属专题ID 之外的全部列（这三个是定位键，不更新）：\n"
            + "\n"
            + "```举例子sql\n"
            + "UPDATE `讯汇情报本体-1_0_7-报告模板配置`\n"
            + "SET `层级`='组件', `父节点ID`='JZQK-RB-001-N03', `顺序`=4, `编号`='', `名称`='事件概况', `类型`='表格', `生成方式`='计算', `数据来源`='触发事件实体', `生成要求`='行固定5行：事件类型/涉及对象/发现时间/当前状态/触发原因。', `列定义`='项目,内容', `说明`=''\n"
            + "WHERE `节点ID`='JZQK-RB-001-N04' AND `所属专题ID`='JZQK-RB-001';";

    /**
     * 定值（方圆原名：会话初始状态）
     */
    @GromaMeta(
            id = "cO7BEpnjI7YKVAq7FO3",
            zhName = "会话初始状态",
            kind = "CONSTANT"
    )
    public static final String HUI_HUA_CHU_SHI_STATE = "pending";

    /**
     * 定值（方圆原名：定值b3b200631a9644cb9b63294c043d6e48）
     */
    @GromaMeta(
            id = "ca9ea2f8eff2495e9a2f494c9c66bc68",
            zhName = "定值b3b200631a9644cb9b63294c043d6e48",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_B3B200631A9644CB9B63294C043D6E48 = "}}";

    /**
     * 定值（方圆原名：定值1312d68f2f25433e9e350bd2d4f1d011）
     */
    @GromaMeta(
            id = "cbe2980818284725a7f2cb5fe990551c",
            zhName = "定值1312d68f2f25433e9e350bd2d4f1d011",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_1312D68F2F25433E9E350BD2D4F1D011 = "' or 父节点ID='";

    /**
     * 定值（方圆原名：定值0506d9ff68fa4cb0a545ebef386f9cd5）
     */
    @GromaMeta(
            id = "cc5b6b589346402eb4293085c7d77e5e",
            zhName = "定值0506d9ff68fa4cb0a545ebef386f9cd5",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_0506D9FF68FA4CB0A545EBEF386F9CD5 = "所属专题：{{";

    /**
     * 定值（方圆原名：定值eb4cc228880d449781515b7a5cd7bd40）
     */
    @GromaMeta(
            id = "d5bc43e3f5e5434eb5f3b222698abc83",
            zhName = "定值eb4cc228880d449781515b7a5cd7bd40",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_EB4CC228880D449781515B7A5CD7BD40 = "' where 事件推送规则ID='";

    /**
     * 定值（方圆原名：定值23c441790ea04b59b1168f382633e299）
     */
    @GromaMeta(
            id = "e0ffc86475674deb872d3596eca1514b",
            zhName = "定值23c441790ea04b59b1168f382633e299",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_23C441790EA04B59B1168F382633E299 = "SELECT * FROM `讯汇情报本体-1_0_7-报告` WHERE 报告ID='";

    /**
     * 定值（方圆原名：提示词）
     */
    @GromaMeta(
            id = "e10dfba17a914ae8815165866296952c",
            zhName = "提示词",
            kind = "CONSTANT"
    )
    public static final String TI_SHI_CI_3 = "1.根据输入的用户问题，调用 dbhub 服务执行 从表 讯汇情报本体-1_0_7-证据获取到数据，过滤的范围根据用户的输入来确认。这个表中的所属报告就是某个专题范围、发布时间就是时间范围、原文快照包含了这条报告的数据、证据ID就是报告的ID。\n"
            + "2、查询出数据后，分析这些数据，根据用户的问题生成一个报告。\n"
            + "3、输出约束：只输出报告到对话框中";

    /**
     * 定值（方圆原名：定值2ebbdd49a8e84a1984d3967cfec91531）
     */
    @GromaMeta(
            id = "e5e0e05e31e148e490633921e33e5c0c",
            zhName = "定值2ebbdd49a8e84a1984d3967cfec91531",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_2EBBDD49A8E84A1984D3967CFEC91531 = "SELECT * FROM `讯汇情报本体-1_0_7-报告` where 任务类型='监测任务' AND LEFT(生成时间, 10) = CURDATE();";

    /**
     * 定值（方圆原名：定值6883ffb9f38f4280b4d9d01c024b2b2d）
     */
    @GromaMeta(
            id = "ead0f12cf86340169dd0f6ed3cad6cb8",
            zhName = "定值6883ffb9f38f4280b4d9d01c024b2b2d",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_6883FFB9F38F4280B4D9D01C024B2B2D = "';";

    /**
     * 定值（方圆原名：定值1）
     */
    @GromaMeta(
            id = "exe6mo7Man3bkMMvfC9",
            zhName = "定值1",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_1 = "user";

    /**
     * 定值（方圆原名：定值69e0f70434b54c758a25ffefd5db4a4b）
     */
    @GromaMeta(
            id = "fa529e79e84849f697c5fd52f0b70a98",
            zhName = "定值69e0f70434b54c758a25ffefd5db4a4b",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_69E0F70434B54C758A25FFEFD5DB4A4B = "';";

    /**
     * 定值（方圆原名：定值0c7784117010418c887fd182d9f471b3）
     */
    @GromaMeta(
            id = "fe0a071889714178911f6c6dd10c039e",
            zhName = "定值0c7784117010418c887fd182d9f471b3",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_0C7784117010418C887FD182D9F471B3 = "UPDATE `讯汇情报本体-1_0_7-定时报告任务` SET `上次执行日期` = NULL WHERE `定时报告任务ID` = '";

    /**
     * 定值（方圆原名：定值842eb00962424991a8603c24b16d96b5）
     */
    @GromaMeta(
            id = "ff9974bb33e94311a8659373647e62e6",
            zhName = "定值842eb00962424991a8603c24b16d96b5",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_842EB00962424991A8603C24B16D96B5 = "';";

    /**
     * 定值（方圆原名：定值c8eafb7bb93a4de6a4b3266554deb0a1）
     */
    @GromaMeta(
            id = "ffcfff8eb2f74e2f95c3021cc29f3f3c",
            zhName = "定值c8eafb7bb93a4de6a4b3266554deb0a1",
            kind = "CONSTANT"
    )
    public static final String DING_VALUE_C8EAFB7BB93A4DE6A4B3266554DEB0A1 = "' ORDER BY 顺序;";

    /**
     * 定值（方圆原名：定值3）
     */
    @GromaMeta(
            id = "pEeBKW2XwCM0zUUuxZE",
            zhName = "定值3",
            kind = "CONSTANT"
    )
    public static final long DING_VALUE_3 = 1L;

    private ModelConstants() {
    }
}
