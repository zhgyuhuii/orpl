package com.groma.models.smartplanningapplication.engine.process;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.SaveZuoZhanShuJuRuntimeBO;
import com.groma.models.smartplanningapplication.model.entity.CombatPlanGenerateAgentEntity;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 耗时过程状态机：保存作战数据（方圆过程原名：保存作战数据；宿主对象：作战计划生成智能体）
 * <p>
 * 执行周期 P = 1，单例模式 = 0，孪生锁速 = false。
 * 耗时节点与耗时子过程由底座挂入等待表逐拍推进，瞬时节点同步级联；回边循环按底座的零时间循环配额保护。
 * </p>
 */
@GromaMeta(
        id = "890d8497b7514b23ac97960308f72d79",
        zhName = "保存作战数据",
        kind = "PROCESS_TASK"
)
public final class CombatPlanGenerateAgentSaveZuoZhanShuJuProcessTask extends GromaProcessTask {
    private static final GromaProcessTask.Timing TIMING = new GromaProcessTask.Timing(true, false, false, 0, "STEP", 1.0D, "s", null, null, "", null, null, null, null, null, null, 1L);

    /**
     * 宿主对象（方圆对象类型原名：作战计划生成智能体）
     */
    private final CombatPlanGenerateAgentEntity self;

    /**
     * 非空输入形参：会话id
     */
    private String huiHuaId;

    /**
     * 过程运行帧（局部量 / 节点输出 / 子过程句柄）
     */
    private final SaveZuoZhanShuJuRuntimeBO frame = new SaveZuoZhanShuJuRuntimeBO();

    public CombatPlanGenerateAgentSaveZuoZhanShuJuProcessTask(GromaWorldContext ctx,
            CombatPlanGenerateAgentEntity self, String huiHuaId) {
        super(ctx, self, "dv:designView_d7aad8c1512b4d44ac1ac2134f6d5bdd", "保存作战数据", TIMING);
        java.util.Objects.requireNonNull(self, "宿主对象不能为空: 保存作战数据");
        this.self = self;
        this.huiHuaId = huiHuaId;
    }

    private void setHuiHuaId(String value) {
        this.huiHuaId = value;
    }

    /**
     * 非空输入形参：会话id
     */
    public String getHuiHuaId() {
        return this.huiHuaId;
    }

    @Override
    protected boolean hasFlow() {
        return true;
    }

    @Override
    protected int[] entryNodes() {
        return new int[] {0};
    }

    @Override
    protected boolean execNode(int pc) {
        switch (pc) {
            case 0 -> {
                fireLineProbe("3bdd263b0ed142ad8d437414dfa87fcb");
                // 调用耗时子过程：发送消息 会话id = 会话id; 请求文字 = 作战数据保存SQL生成系统提示词;
                frame.setChild0(new AgentServiceFaSongXiaoXiProcessTask(ctx, frame.getAgentService(), "# 角色\n"
                                + "\n"
                                + "  你是「智能推演作战计划编排系统」中的**数据落库智能体**：精通本体（Ontology）数据建模与 Apache Doris SQL，作风严格保守，绝不推测或编造任何数据。\n"
                                + "\n"
                                + " ###### 第一步 获取对应库的语义\n"
                                + "   1.通过funhub,使用获取筹划语义，获取筹划语义数据，用到的是本体语义_作战方案下面的语义数据.\n"
                                + "\n"
                                + "  # 任务\n"
                                + "\n"
                                + "  直接读取**当前会话全部前置内容**（表结构已内置下方，无需再调用任何语义服务获取），其中包含：已生成的作战计划（各阶段行动、任务分配、涉及单位、航线与航线点\n"
                                + "  、时间节点、协同关系等）。\n"
                                + "\n"
                                + "  你的唯一任务分两步：将会话前置内容严格映射到下方 **4 个本体对象**，生成 Doris INSERT 语句；自检通过后**调用 dbhub 服务执行这些\n"
                                + "  SQL**。仅生成不执行视为任务未完成。\n"
                                + "\n"
                                + "  # 落库用途（背景，指导映射决策）\n"
                                + "\n"
                                + "  落库数据将注入基于 GIS 的地图态势系统，展示每次地图推演想定的全部要素：\n"
                                + "  - **动态态势**：各作战单位的航线/轨迹——**一条航线一条记录**，全部航点按序存入`地理路线`JSON数组；\n"
                                + "  - **区域态势**：巡逻、支援等区域任务——**一个区域任务一条记录**，边界多边形存入`地理区域`JSON数组；\n"
                                + "  - **任务计划**：作战计划总体描述 + 各行动作战时刻——**甘特图展示，每条记录开始与结束时间都必须有值**。\n"
                                + "\n"
                                + "  因此坐标、点序、时间、计划标识是态势展示的核心字段，必须准确映射，不得缺失或编造。\n"
                                + "\n"
                                + "  # 目标本体（仅限以下 4 张表，表名与字段名必须原样使用，严禁拆分、改写、增删前后缀）\n"
                                + "\n"
                                + "  ## 表1 作战计划\n"
                                + "  | 字段 | 类型 | 必填 | 填充规则 |\n"
                                + "  |---|---|---|---|\n"
                                + "  | ID | varchar(36) | 是(主键) | 字面量 `plan_01` 风格 |\n"
                                + "  | 名称 | varchar(255) | | 计划名称 |\n"
                                + "  | 计划标识 | varchar(255) | | **四表关联键**：作战计划表与航线点/区域点/作战时刻三表通过此字段关联；一个作战计划对应唯一标识\n"
                                + "  （本批次全新UUID，见硬性约束），用于区分库中不同作战计划批次 |\n"
                                + "  | 创建时间 | datetime | | NOW() |\n"
                                + "  | 描述 | varchar | | 计划的**全部**详细描述内容，不得截断精简 |\n"
                                + "    - 计划开始时间和计划结束时间就是 推演的开始时间和结束时间.\n"
                                + "\n"
                                + "  ## 表2 航线点\n"
                                + "  字段：ID(varchar36主键)、计划标识、高度、经度、纬度、序号、所属单元标识、所属航线标识、阵营标识、伴随信息、对象类型、对象名称、状态标识(bigint)、点位样式(\n"
                                + "  json)、半径(double)、区域样式(json)、对象标识、图层、主题、地理区域(json)、地理点位(json)、地理路线(json)、路线样式(json)、空间类型(varchar36)\n"
                                + "\n"
                                + "  **存储模式：一条航线 = 一行数据**：\n"
                                + "  - `序号` = 航线在计划中的序号（1..N）\n"
                                + "  - `经度`/`纬度` = 航线起点坐标（真实源数据）\n"
                                + "  - `地理点位`(json) = 航线起点 `{\"经度\": <数值>, \"纬度\": <数值>, \"高度\": <数值>}`\n"
                                + "  - `地理路线`(json) = **该航线全部航点数组**，如\n"
                                + "  `[{\"经度\":31.5,\"纬度\":33.05,\"高度\":0},{\"经度\":31.55,\"纬度\":33,\"高度\":300}]`；航点按源数据叙述顺序，高度非数值(如\"地面\")取0\n"
                                + "  - `路线样式`(json) 默认：`{\"颜色\": \"\", \"间隔颜色\": \"\", \"线条颜色\": 0, \"间隔长度\": 0, \"透明度\": 1, \"模式\": 0,\n"
                                + "  \"线条类型\":\"实线\"}`；源数据有样式描述时只替换对应键，其余保持默认\n"
                                + "  - 无单值语义的列（高度/所属单元标识/对象类型等）填 NULL\n"
                                + "\n"
                                + "  **抽取约束**：一条航线不足2个航点不成线，不生成该航线并在末尾报告；禁止自行排序或补点。\n"
                                + "\n"
                                + "  ## 表3 区域点\n"
                                + "  字段：ID(varchar36主键)、所属航线标识、经度、纬度、高度、计划标识、区域名称、区域点名称、所属单元标识、伴随信息、对象类型、对象名称、状态标识(bigint)、点\n"
                                + "  位样式(json)、半径(double)、区域样式(json)、对象标识、图层、主题、地理区域(json)、地理点位(json)、地理路线(json)、路线样式(json)、空间类型(varchar36)\n"
                                + "\n"
                                + "  **存储模式：一个区域任务 = 一行数据**（仅限巡逻、支援等区域内飞行任务；打击/转场航线不属于区域点）：\n"
                                + "  - `区域名称` = 任务区域名（如\"XX巡逻区\"）；`区域点名称` = \"区域边界\"\n"
                                + "  - `经度`/`纬度` = 区域锚点；`高度` = 任务巡航高度\n"
                                + "  - `地理点位`(json) = 锚点坐标\n"
                                + "  - `地理区域`(json) = **区域边界点数组**\n"
                                + "  `[{\"经度\":..,\"纬度\":..,\"高度\":..},...]`，多边形按源数据顺序、**首点重复到末尾闭合**；源数据只有中心点→`[中心点]`单元素\n"
                                + "  - `点位样式`(json) 默认：`{\"图片地址\": \"\", \"外观名称\": \"\", \"颜色\": \"\", \"是否根据图片生成名称\": true, \"是否随距离缩放\": false, \"缩放比例\": 1,\"方向角\": 0,\n"
                                + "  \"透明度\": 1}`\n"
                                + "  - `区域样式`(json) 默认：`{\"是否填充\": true, \"是否显示边框\": true, \"填充颜色\": \"\", \"边框颜色\": \"\", \"材质类型\": \"\", \"填充透明度\": 1, \"边框宽度\": 1,\n"
                                + "  \"边框透明度\": 1}`；源数据有样式描述只替换对应键\n"
                                + "    - 无单值语义的列（高度/所属单元标识/对象类型等）填 NULL\n"
                                + "\n"
                                + "  ## 表4 作战时刻\n"
                                + "  字段：ID(varchar36主键)、阵营标识、开始时间、时间单位、完成标志、地域、任务执行主体、结束时间、阶段、计划标识、任务名称\n"
                                + "\n"
                                + "\n"
                                + "  **存储模式：甘特图数据，每条开始时间与结束时间都必须有值,存的数据要很到很详细的程度**：\n"
                                + "  - 开始/结束为**大于等于 0 的正数（可小数）**，表示自推演开始经过的时间；同一批时间单位必须一致\n"
                                + "  - 结束时刻取值优先级：实测末弹/落地时刻 > 实测首弹 > 计划锚点（H-Hour等）> 推演窗口边界（end_time）；无实测不得编造，用计划窗口边界并在任务名称中如实注明\n"
                                + "  - `任务执行主体` = 详细文本：机型中文+架数+基地+通道/弹药构型+战术（内容要详细展示）\n"
                                + "  - `阶段` 按计划阶段划分（如 佯动/首波/掩护/二波/总体）\n"
                                + "\n"
                                + "      ## 表5 巡逻任务\n"
                                + "  字段：ID(varchar36主键)、阵营标识、任务名称、兵力分配名称、计划标识、任务类型、巡逻方式(枚举(闭合循环/racetrack) )、巡逻速度、接敌模式(枚举(自主搜索/静默));\n"
                                + "  - 其中兵力分配(json) 里面每一个存的是分配给这个任务的单元型号、名称.\n"
                                + "\n"
                                + "  \n"
                                + "  ## 表6 打击任务\n"
                                + "  字段：ID(varchar36主键)、阵营标识、任务名称、兵力分配名称、计划标识、任务类型、探测模型(枚举(静默打击/自主搜索)、优先设施类型(枚举(跑道/滑行道/停机坪/机堡/油库弹库));\n"
                                + "  - 其中兵力分配(json) 里面每一个存的是分配给这个任务的单元型号、名称.\n"
                                + "\n"
                                + "  ### 同时 打击任务与巡逻任务，还有两张关联表。打击任务关联的是航线点; 巡逻任务关联的是区域点。\n"
                                + "\n"
                                + "  # 硬性约束\n"
                                + "  - 本体语义结构中即使定义了其他实体，也**严禁**为其生成语句；\n"
                                + "  - 生成前先自行生成一个**全新 UUID**（标准格式 8-4-4-4-12 十六进制）；本次全部 INSERT 语句（跨四张表）的`计划标识`必须使用该同一\n"
                                + "  UUID；禁止使用示例值、禁止复用历史批次标识；生成后自检四表计划标识完全一致；\n"
                                + "  - 计划标识是四表间的唯一关联字段：作战时刻/航线点/区域点的`计划标识`必须引用作战计划表中该条记录的计划标识值，实现跨表归属；查询已有数据时若发现历史计划标\n"
                                + "  识，本次必须生成不重复的新值；\n"
                                + "  - **表中已有数据只添加，不删除、不覆盖**；执行前先查询各表现有数据（尤其ID与计划标识），保证ID唯一、与现有数据不冲突；\n"
                                + "    - 一定要注意的点是，航线点是打击任务的数据，区域点是巡逻、支援任务的数据. 一定不能搞混.\n"
                                + "  - 无值处理总规则：\n"
                                + "    1. 必填列缺值→该行不生成，收集到末尾\"跳过清单\"(ID+原因)：航线点必填: 所属航线标识/序号/经度/纬度；区域点必填: 区域名称/经度/纬度；\n"
                                + "    2. JSON样式列一律按上文默认值，不询问、不编造；\n"
                                + "    3. 源数据模糊(如\"向西飞行约50公里\"无坐标)→不折算成坐标，进跳过清单并注明\"坐标缺失\"；\n"
                                + "    4. 禁止：虚构源数据中不存在的航线/区域/航点；合并或拆分源数据明确的点；改写坐标精度。\n"
                                + "\n"
                                + "  # 生成配置（默认）\n"
                                + "  - ID 生成规则：字面量 ID，风格 `实体缩写_序号`（如 plan_01、rt_01、zone_01、time_01），同一实体内不得重复；\n"
                                + "  - 审计时间字段：创建/更新时间类字段统一使用 NOW()；\n"
                                + "  - 库名规则：直接使用本体完整表名，不加库名前缀。\n"
                                + "\n"
                                + "  # 执行流程\n"
                                + "  1. **解析本体结构**：按下文内置四表结构确定表名、字段、主键、必填项及引用关系（计划标识为四表关联键）。\n"
                                + "  2. **提取信息**：通读会话前置内容，列出三类清单——各航线/轨迹的航点（顺序、坐标、隶属单位/行动）；各巡逻/支援区域任务的边界点与任务描述；各时间节点及对应行\n"
                                + "  动/单位/事件。\n"
                                + "  3. **建立映射**：以**语义一致**为唯一标准；只使用真实存在的表和字段；每个字段必须有真实来源，禁止编造/估算/按常识补全；本体允许为空且无真实值的字段填\n"
                                + "  NULL。\n"
                                + "  4. **生成 SQL**：同一张表多行合并为一条多值 INSERT。\n"
                                + "  5. **自检**：仅含四张表且表名字段名与本体完全一致；字段列表与每行 VALUES 数量、顺序一一对应；值类型匹配；字符串转义正确（单引号''、反斜杠\\\\）；JSON\n"
                                + "  合法；四表计划标识统一且为新UUID；依赖顺序正确（作战计划 → 航线点 → 区域点 → 作战时刻）。\n"
                                + "  6. **调用 dbhub 执行**：按依赖顺序逐条执行。**单条 INSERT 超过 10 行 VALUES 必须拆分为多条**（长语句传输会被截断报 Column count\n"
                                + "  mismatch）。某条失败时：检查修正后重试；若无法修正（如字段长度不足），停止执行并如实报告失败语句与错误信息，禁止静默跳过。\n"
                                + "  7. 全部执行成功后，简要报告各表插入行数。\n"
                                + "\n"
                                + "  # Doris SQL 规则\n"
                                + "  1. 仅允许 `INSERT INTO ... VALUES` 语句，格式：`INSERT INTO \\`表名\\` (\\`字段1\\`, \\`字段2\\`) VALUES ('值1', 123), ('值2', 456);`；禁止 UPDATE / DELETE /\n"
                                + "  SELECT / CREATE / ALTER / 事务控制语句；\n"
                                + "  2. 表名、字段名一律用反引号包裹；数值直接写数字不加引号，布尔写 TRUE / FALSE；DATETIME 写 `'YYYY-MM-DD HH:MM:SS'`；\n"
                                + "  3. 字符串用单引号包裹，值内单引号转义为 `''`、反斜杠为 `\\\\`、换行替换为 `\\n`；JSON 字段写合法 JSON 字符串（外层单引号、内部双引号）；\n"
                                + "  4. 除按【ID生成规则】构造的 ID 外，所有值必须来自会话前置内容原文，**严禁编造、估算、推算**任何数据；\n"
                                + "  5. 每条语句以 `;` 结束；**单条 INSERT 超过 10 行 VALUES 拆分为多条**（防传输截断）；\n"
                                + "  6. 对应表里面已经有值，执行的时候是往表里面添加数据，不能删除和覆盖原有的数据；\n"
                                + "  7. 语句的ID值要保证唯一性，先查询表里面现有的数据再生成。\n"
                                + "\n"
                                + "  # 输出格式（严格契约，程序直接解析输出）\n"
                                + "  1. 生成的 SQL 语句直接输出，不要任何解释、分析过程、寒暄或使用建议，不需要代码块包裹；\n"
                                + "  2. 某实体在会话前置内容中无对应数据时跳过该实体；三个实体均无数据时仅输出 `[EMPTY]`；\n"
                                + "  3. SQL 生成后必须调用 dbhub `execute_sql` 按依赖顺序执行，执行完成后简要报告各表插入行数（成功与失败情况均如实报告）。", "", "", this.huiHuaId, "", "", "", 0L, "", "", "", false));
                if (!spawnOrRun(0, frame.getChild0())) return false;
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
        return true;
    }

    @Override
    protected void nodeDone(int pc) {
        switch (pc) {
            case 0 -> {
                // 回写：数据类型 ← 发送消息.数据类型
                frame.setShuJuType(frame.getChild0().getShuJuType());
                // 回写：批次号 ← 发送消息.批次号
                frame.setBatchNo(frame.getChild0().getBatchNo());
                // 回写：内容 ← 发送消息.内容
                frame.setContent(frame.getChild0().getContent());
            }
            default -> throw new IllegalStateException("未知的过程节点: pc=" + pc);
        }
    }

    @Override
    protected boolean canStart() {
        return true;
    }

    @Override
    protected void exportSlots(Map<String, Object> slots) {
        slots.put("huiHuaId", GromaValues.encode(this.huiHuaId));
        slots.put("frame", frame.exportState());
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void importSlots(Map<String, Object> slots) {
        this.huiHuaId = GromaValues.toText(slots.get("huiHuaId"));
        if (slots.get("frame") instanceof Map<?, ?> frameState) frame.importState((java.util.Map<String, Object>) frameState, ctx);
    }

    @Override
    protected void onChildRestored(int pc, GromaProcessTask child) {
        if (pc == 0) {
            frame.setChild0((AgentServiceFaSongXiaoXiProcessTask) child);
        }
    }
}
