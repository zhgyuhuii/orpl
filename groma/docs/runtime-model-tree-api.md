# 模型→场景→接口 全景树 API 设计 v2（1203-2 复审收割版）

> 状态：**第三层已落地（2026-12-03）**；第一层/第二层按 §9 分阶段挂账推进中
> 日期：2026-12-03
> 修订：v1（2026-12-03 初稿）→ **v2（1203-2.html 复审收割：六大缺陷全收 + 四层闭环架构 + 双模调用）** → **v2.1（1203-3 定稿复审 + 第三层落地实录）**
> 关联：`docs/rename-mapping.md`、1203-1 收割（计算器/多继承语料 4 断流修复已落地）

---

## 0.1 第三层落地实录（2026-12-03，与 §2 设计的差异逐条对账）

已落地（groma-workspace/groma-runtime）：

| 项 | 实现形态 |
|---|---|
| `GET /api/v1/runtime/models` 增强 | modelId/modelName + scenes 结构化对象数组 [{sceneId,sceneCode,sceneName}]（§5.1 ✓，原运维字段零破坏全保留） |
| `GET /api/v1/runtime/models/tree` | §5.2 骨架落地：modelId/modelVersion/kind + scenes[]（sceneId/sceneCode/sceneName/baseUrl/wsEndpoint/initialInstances/snapshotSchema/interfaces）+ modelSchemas + 支持 modelCode/modelId/sceneCode/includeBase 过滤 |
| 动作清单来源 | **落地为 manifest v3 `actionIndex[]` 骨架**（operationCode/supportedModes/defaultMode/executionSemantics，出码期编译语义分级），非 v2 设计的挂载期 Swagger 合成——两者差异见下 |
| 参数/响应 Schema | **落地为 manifest processes[].inputSchema/outputSchema 递归结构原样透传**（含 required 表），request.bodySchema / response.{envelopeType,valueBindPath,dataSchema} 形态符合 §5.3 |
| 动作 invokePath | **如实指向现网真实路由** `/api/v1/studio/sessions/{sessionId}/processes` + invokePayloadTemplate（instanceId/processRef/args）——第一层未落地前不开空头支票，落地后按 §3.1 切换 |
| initialInstances | manifest v3 scenes[].initialInstances 直出（scene REF 成员 spawn-on-init 已在引擎落地，实例真实存在） |
| snapshotSchema | 场景组合成员（REF 实体成员）逐个映射 properties，envelopeType/valueBindPath 齐备 |
| lifecycleBase | 8 条标准生命周期端点模板（start/step/snapshot/speed/pause/resume/list/close） |
| 热卸载安全 | 树为纯 Map 不可变快照 + manifest 缓存随模型 evict（零 Class 引用残留） |

与 v2 设计的偏差（记录在案，非缺陷）：

1. **Schema 源用 manifest 透传，暂非挂载期 Swagger ModelConverters 合成**（§4 第二层挂账未做）。manifest schema 出自出码期 IR，与真实 DTO/VO 结构同源但未经 Jackson 序列化规则对拍——第二层落地时替换。
2. **动作路由为现网真实形态**（手动触发端点），强类型动作端点属第一层挂账；supportedModes/executionSemantics 元数据已按 §5.3 齐备，第一层落地后仅 invokePath 字段切换。
3. **受控等级解析仍未补齐**（§7 挂账保持）；manifest actionIndex 现仅含场景公开过程，INNER 已在出码期过滤。

---

---

## 0. 修订记录

| 版本 | 变更 | 来源 |
|---|---|---|
| v1 | 初稿：manifest.json `interfaces[]` 生成期手拼 + /models 增强 + /models/tree | 设计质询 6 问 |
| **v2** | **六缺陷全收**：modelId/结构化场景数组、SIM 补强类型动作端点（双画像统一）、递归 JSON Schema、统一契约（pathParams/query/body + envelope + valueBindPath）、executionSemantics + snapshotSchema + wsEndpoint、INNER/PRIVATE 过滤 + x-groma-param-id 稳定绑定键；架构升级为四层闭环；新增双模调用（STATELESS/SESSION/default 常驻）与语义分级 | 1203-2.html 复审（六大科学性缺陷 + 方案 C 四层闭环） |

---

## 1. v2 六缺陷裁定表（逐项实证后全收）

| # | 缺陷 | 裁定 | 实证 | v2 落点 |
|---|---|---|---|---|
| 1 | /models 漏 modelId；场景清单为 sceneNames[]/sceneIds[] 平行数组反模式 | **属实** | 现网响应实证 | §4.1：/models 节点补 modelId；scenes 改结构化对象数组 [{sceneId, sceneCode, sceneName}] |
| 2 | SIM/CLEAN 双画像路由割裂——开发期绑定的前端在导出部署后 100% 失效 | **属实（本轮最重）** | SIM 场景控制器 8 映射全为 /sessions*（0 动作端点实证）；业务动作仅走 studio 调试路由 + 中文 args 键；CLEAN 导出为英文强类型端点——两套契约完全不同 | §3 第一层：SIM 也生成强类型动作端点，双画像 REST 形态统一 |
| 3 | 扁平参数结构无法表达嵌套对象/集合/继承 | **属实** | data-b 专题对象集合（专题ID/专题名称/描述）、15 列报告模板配置；data-a 飞机单元继承地图展示对象（经度/纬度/阵营/数量等）；拆分文本双输出（集合+数量）——扁平 [{name,type}] 无法闭环 | §5 树契约改为**递归 JSON Schema**（object.properties / array.items / enum / $ref 共享字典） |
| 4 | HTTP 契约残缺且自相矛盾：request 数组与对象混用；PATH/QUERY/BODY 未区分；invokeExample 必需的 instanceId/processRef 不在参数表；Result<T> 解包路径缺失 | **属实** | v1 §3.2 示例自查 | §5.3 统一契约：request={pathParams[], queryParams[], bodySchema}；response={envelopeType:"Result", valueBindPath:"$.data", dataSchema} |
| 5 | 同步算子 vs 耗时/异步过程输出通道未区分；场景快照 Schema 未按场景实体展开 | **属实** | 瞬时算子可 HTTP 直返；耗时过程触发端点只返回受理态，业务值在快照与 WS 帧中 | §5.5 executionSemantics（kind/outputChannel）+ 每场景 snapshotSchema + wsEndpoint |
| 6 | 暴露边界过滤（INNER 工具/私有子过程）与防改名绑定键缺失 | **属实** | INNER 工具算子（拼接文本/判空/赋值等）不应成为业务接口；画布改名会击穿按中文名的前端绑定 | §7：INNER/非公开过程过滤（parser 现状：INNER 已滤、**受控等级未解析需补**）；每个参数/字段携带 `x-groma-param-id`=画布图元稳定 id（tokenId） |

---

## 2. 四层闭环架构（v2 总体结构）

```
第一层 出码期   统一强类型 REST 契约（SIM==CLEAN 形态一致；动作端点+DTO/VO+@Schema+@GromaMeta+SnapshotVO）
第二层 挂载期   ModelOpenApiCatalogBuilder：真路由扫描（HandlerMapping）× Swagger ModelConverters 递归 Schema × @GromaMeta 扩展 → 冻结 ModelInterfaceCatalog 入注册表
第三层 服务期   GET /api/v1/runtime/models（增强） + GET /api/v1/runtime/models/tree（全景树，纯内存直出）
第四层 绑定契约  前端零胶水：三级树选择 → 表单/控件自动推导 → sessionId 无感注入 → 同步直绑/WS 实时绑/IN_OUT 双向绑
```

### 2.1 与 v1 的关键差异

| v1 设计 | v2 修正 | 修正理由 |
|---|---|---|
| manifest.json 手拼 `interfaces[]`（生成期静态文本） | **废弃**。接口契约改为挂载期从真实注册的 HandlerMethod + Swagger ModelConverters 合成 | 静态文本与实际 Controller/Result<T> 包装/Jackson 序列化规则极易脱节（复审裁定，采纳）；manifest.json 保留场景骨架/模型元数据职责 |
| SIM 只出会话端点，动作走 studio 调试路由 | SIM 场景控制器生成**强类型动作端点**（与 CLEAN 同形态） | 双画像 REST 形态统一，前端绑定跨部署存活 |
| 扁平参数 [{name,type}] | 递归 JSON Schema + $defs 共享字典 | 嵌套对象/集合/继承（data-b 专题对象、15 列模板配置）实证必需 |
| 参数无方向/绑定键 | `x-groma-param-id`（画布图元 id）+ `x-groma-direction`（IN/OUT/IN_OUT）+ 单位/控件类型扩展 | 防改名击穿；IN_OUT 双向绑定 |

---

## 3. 第一层：出码期统一 REST 契约（groma-studio-codegen）

### 3.1 场景动作端点（SIM == CLEAN 同形态）

```
会话态：POST /api/v1/models/{modelCode}/scenes/{sceneCode}/sessions/{sessionId}/actions/{actionCode}
无状态：POST /api/v1/models/{modelCode}/scenes/{sceneCode}/actions/{actionCode}
默认常驻：POST /api/v1/models/{modelCode}/scenes/{sceneCode}/sessions/default/actions/{actionCode}
```

- `{actionCode}` = 过程英文方法名（命名门面产出，锁键防重）
- 原调试路由 `/api/v1/studio/sessions/{sessionId}/processes` 保留给 Studio 画布调试器，**不再暴露给业务前端绑定层**

### 3.2 动作方法生成规则（SIM ServiceLayerEmitter 扩展）

- 每场景公开过程生成一对方法（双模），底层复用同一 ReqDTO/RespVO 与 Service 方法：
  - 无状态直调：瞬时算子/IO 过程在轻量瞬态上下文执行（见 §6）
  - 会话态：命令投递至会话写者线程（MpscRequestBridge 步进安全点串行执行——单写者铁律不破坏）
- 请求 DTO：输入影响形参（in）+ 双向形参（in_out）+ 可选 targetInstanceId（`x-groma-widget: INSTANCE_SELECTOR`）
- 响应 VO：输出影响形参（out）+ 双向形参终值
- 注解：`@Schema(title/description/required/default)` 全量 + `@GromaMeta(id=图元id, direction, unit, refTypeCode)` + 校验注解（@NotNull↔非空输入、@DecimalMin/Max↔值域）
- **过滤**：componentType=INNER 内置工具算子、非公开（受控等级非 PUBLIC）子过程不入树（受控等级解析需在 parser 补齐——现状未解析，为本轮新增解析项）
- **语义分级**（双模开放边界）：`timeConsuming=false && !async` → STATELESS+SESSION 双模；`timeConsuming=true || async` → 仅 SESSION（跨步进状态机必须依托存活 WorldContext 与时间轮）

### 3.3 场景快照强类型化

每场景生成 `{Scene}SnapshotVO`：聚合场景编排内全部对象类型的 VO 成员（如 无人机电量/经纬度/飞行状态），使 `/snapshot` 接口具备完整业务状态 Schema——前端态势面板/仪表盘自动绑定的数据源。

---

## 4. 第二层：挂载期 OpenAPI 合成管线（groma-bootstrap / groma-runtime）

`ModelOpenApiCatalogBuilder` 在模型挂载完成点执行一次（热更重跑）：

| Step | 内容 |
|---|---|
| 1 骨架 | 读 `ModuleRuntime`（modelCode/modelLabel/modelId/modelVersion/scenes[]）+ 包内 manifest.json（场景初始实例表 initialInstances） |
| 2 真路由 | TCCL 切至 `ModelModuleClassLoader`，从 `RequestMappingHandlerMapping` 精确匹配归属该模型的 HandlerMethod——**未注册成功的端点绝不入树**（杜绝空头支票接口） |
| 3 Schema | 对 @PathVariable/@RequestParam/@RequestBody（ReqDTO/StartDTO）与 `Result<RespVO>`/`Result<SnapshotVO>` 调 `io.swagger.v3.core.converter.ModelConverters.readAllAsResolvedSchema(type)`——递归展开嵌套对象/泛型集合/多继承全量字段/枚举可选项，收敛至模型级 $defs（**依赖已就绪：springdoc 2.8.0 传递 swagger-core-jakarta 2.2.27，零新增依赖**） |
| 4 融合冻结 | 读 @GromaMeta 写 `x-groma-param-id/direction/unit/ref-type-code` 扩展 → 转纯不可变数据 `ModelInterfaceCatalog` 入 `GromaModelRegistry`（零 Class<?> 引用残留，卸载安全）→ 同步注册每模型 `GroupedOpenApi`（顺手修复 Swagger UI 动态分组）→ 卸载/热替回调同步驱逐 |

---

## 5. 第三层：标准接口清单与全景树契约

### 5.1 `GET /api/v1/runtime/models`（轻量清单 v2）

```json
{"success": true, "data": [{
  "modelId": "kJlg4YCtXvsESu1I9vj",
  "modelCode": "calculator-ai-gou-jian-mo-xing",
  "modelName": "计算器AI构建模型",
  "modelVersion": 14,
  "kind": "classpath",
  "activeLeases": 0,
  "retiring": false,
  "updatedAt": "...",
  "openApiGroupUrl": "/v3/api-docs/calculator-ai-gou-jian-mo-xing",
  "scenes": [
    {"sceneId": "cf5399783386...", "sceneCode": "jiaFaCeShi", "sceneName": "加法测试"}
  ]
}]}
```

- modelId ← `ModuleRuntime.modelId()`（画布模型 id，绑定持久化用它，改名不击穿）
- scenes 为结构化对象数组（v1 平行数组反模式废除）

### 5.2 `GET /api/v1/runtime/models/tree`（全景树，OpenAPI 3.1 + x-groma 扩展）

支持 `?modelCode=` / `?modelId=` 单模型过滤、`?includeBase=true|false`（默认 true）、`?includeMcp=true`（可选 MCP 绑定块）。

顶层：

```json
{
  "schemaSpecVersion": "OpenAPI-3.1-Groma-1.0",
  "sharedSchemas": { "SessionSummaryVO": {...} },
  "models": [{
    "modelId": "...", "modelCode": "...", "modelName": "...", "modelVersion": 14,
    "schemas": { "TopicVO": {"type":"object", "title":"专题", "x-groma-type-id":"...", "properties":{...}} },
    "scenes": [{
      "sceneId": "...", "sceneCode": "...", "sceneName": "...",
      "baseUrl": "/api/v1/models/{modelCode}/scenes/{sceneCode}",
      "wsEndpoint": "/ws/groma/{modelCode}/{sceneCode}/{sessionId}",
      "initialInstances": [{"instanceId":"...","instanceName":"...","typeCode":"...","typeName":"..."}],
      "snapshotSchema": {"valueRootPath": "$.data", "properties": {"计算器实例": {"$ref": "#/models/0/schemas/CalculatorVO"}}},
      "interfaces": {
        "actions": [ /* 见 §5.3 单节点契约 */ ],
        "lifecycleBase": [ /* 会话生命周期端点；6 个全模型一致项提取至 sharedSchemas $ref */ ]
      }
    }]
  }]
}
```

### 5.3 动作接口单节点契约（单节点双模声明）

```json
{
  "interfaceId": "proc_<图元id>",
  "operationCode": "loadTopicDetail",
  "name": "加载专题详情",
  "httpMethod": "POST",
  "contentType": "application/json",
  "invocation": {
    "supportedModes": ["STATELESS", "SESSION"],
    "defaultMode": "STATELESS",
    "statelessEndpoint": "/api/v1/models/{modelCode}/scenes/{sceneCode}/actions/{actionCode}",
    "sessionEndpoint": "/api/v1/models/{modelCode}/scenes/{sceneCode}/sessions/{sessionId}/actions/{actionCode}",
    "supportsDefaultSingletonSession": true
  },
  "executionSemantics": {
    "kind": "SYNC_OPERATOR",
    "timeConsuming": false,
    "async": false,
    "ownerKind": "ENTITY_TYPE",
    "ownerTypeCode": "Calculator",
    "outputChannel": "HTTP_RESPONSE"
  },
  "request": {
    "pathParams": [{"name":"sessionId","title":"推演会话ID","required":true,"schema":{"type":"string"},"x-groma-auto-inject":"SCENE_SESSION_CONTEXT"}],
    "queryParams": [],
    "bodySchema": {
      "type": "object",
      "required": ["数a", "数b"],
      "properties": {
        "targetInstanceId": {"type":"string","title":"执行目标实例ID","x-groma-widget":"INSTANCE_SELECTOR","x-groma-ref-type":"Calculator"},
        "数a": {"type":"number","title":"数a","x-groma-param-id":"<图元id>","x-groma-direction":"IN"}
      }
    }
  },
  "response": {
    "envelopeType": "Result",
    "valueBindPath": "$.data",
    "dataSchema": {
      "type": "object",
      "properties": {"结果": {"type":"number","x-groma-param-id":"<图元id>","x-groma-direction":"OUT"}}
    }
  }
}
```

语义分级（双模开放边界，编译期判定）：

| 过程类别 | 判定 | supportedModes |
|---|---|---|
| 纯瞬时算子/计算 | timeConsuming=false && !async | STATELESS + SESSION |
| 外部连接/AI 协同过程 | 连接器 IO，不依赖步进刻度 | STATELESS（虚拟线程直返） + SESSION（WAITING_SYNC_IO 让核） |
| 仿真时间推演过程 | timeConsuming=true || async | 仅 SESSION（跨步进状态机必须依托存活 WorldContext + 时间轮） |

### 5.4 绑定契约要点（第四层，前端零胶水）

- 绑定持久化用不可变 id（modelId/sceneId/interfaceId/x-groma-param-id）——中文改名不击穿
- sessionId 无感注入：`x-groma-auto-inject: SCENE_SESSION_CONTEXT`（页面容器持有会话，拦截器替换路径参数）
- 同步算子：HTTP 直返按 `valueBindPath=$.data` 回填；耗时/异步：`outputChannel=WS_SNAPSHOT`，按 snapshotSchema 字段路径响应式刷新
- IN_OUT：同 `x-groma-param-id` 双侧出现 → 前端自动编译为双向绑定（提交前读组件值、响应后回写）
- 防呆：仅 SESSION 的动作被无状态页面绑定时，按 invocation 元数据提示并可一键切 `/sessions/default`（常驻单例）

---

## 6. 双模执行的引擎语义（新增引擎能力，单写者铁律不破坏）

| 模式 | 路由 | 执行路径 |
|---|---|---|
| A 无状态瞬时直调 | `.../actions/{actionCode}`（无 sessionId） | 不注册会话/不占租约/不进 TickEventLoop；对象过程在**瞬态轻量上下文**（TransientWorldContext，栈上创建即弃）以场景默认初值执行；JDK21 虚拟线程，0 僵尸会话 |
| B 标准多会话 | `.../sessions/{sessionId}/actions/{actionCode}` | GromaSessionManager 定位沙盒 → 命令入 MpscRequestBridge → 步进安全点串行执行（防 Web/仿真线程竞态） |
| C 默认常驻单例 | `.../sessions/default/actions/{actionCode}` | 按 (modelCode, sceneCode) 原子懒加载唯一常驻沙盒（数字孪生大屏：要状态持续又要免会话运维） |

约束：耗时/异步过程（语义分级第 3 类）**仅开放 B/C**；无状态直调对它们返回明确错误（前端按 invocation 元数据前置防呆）。

---

## 7. 暴露过滤与稳定绑定键

| 规则 | 内容 |
|---|---|
| INNER 过滤 | componentType=INNER 内置工具算子不入树（parser 现状已滤 ✓，树侧二次防御） |
| 受控等级过滤 | 仅 PUBLIC 场景可达过程入树；PRIVATE/PROTECTED 子过程屏蔽——**parser 需新增受控等级解析**（现状未解析，本轮新增项） |
| 稳定绑定键 | 每参数/字段携带 `x-groma-param-id`（画布图元 tokenId，改名不变）；前端持久化绑定一律存 id，中文名仅展示 |

---

## 8. 对 v1 §8 四个开放问题的裁定（1203-2 §4.1，全部采纳）

| v1 开放问题 | v2 裁定 |
|---|---|
| base[] 展开粒度 | StartDTO 与 SnapshotVO **全字段展开**（两者随场景实体动态变化，是想定表单与实时状态绑定的核心）；step/speed/pause/resume/list/delete 六个全模型一致项提取至顶层 `sharedSchemas` 经 $ref 引用 |
| 动作 invokePath 策略 | **废弃** studio processes 路由暴露给业务前端；统一场景强类型动作路径（SIM/CLEAN 同形态） |
| 枚举/实体引用表示 | 枚举：`enum` 值清单 + `x-groma-enum-options:[{value,label 中文名}]`；数据结构形参（TopicVO 等）→ 递归展开 object.properties；场景存活实体指向 → `type:string + x-groma-widget:INSTANCE_SELECTOR + x-groma-ref-type` |
| 是否附 MCP | 动作节点可选 `mcpBinding:{toolName}` 扩展块，`?includeMcp=true` 按需返回——智能体画布与前端 UI 共用同一棵树 |

---

## 9. 分阶段落地与验证（多会话）

| 阶段 | 内容 | 门禁 |
|---|---|---|
| 一 | 出码期：SIM 场景控制器强类型动作方法 + ReqDTO/RespVO + {Scene}SnapshotVO + @Schema/@GromaMeta 全量注解 + INNER/受控等级过滤 + 受控等级解析补齐 | ECJ 八语料 + 新增生成器断言（动作端点存在/DTO 字段方向正确/过滤生效） |
| 二 | 挂载期：ModelOpenApiCatalogBuilder（真路由扫描 + ModelConverters + x-groma-* + 目录缓存 + GroupedOpenApi 修复 + 卸载钩子） | 目录断言（真路由条数=注册数；schema 与真实 HTTP 响应对拍） |
| 三 | 服务期：/models 增强 + /models/tree 双端点 | 18282 实测（calculator 全树 + 加法 3+4=7 端到端复测） |
| 四 | 双语料契约对拍门禁：data-a（继承/多返回值）+ data-b（嵌套实体/集合）入单测，断言树中每条 path 真实可调通、bodySchema/dataSchema 与真实响应 100% 匹配 | 契约 oracle 测试 |

---

## 10. 审计断言勘误（保持实证纪律）

| 审计断言 | 裁定 |
|---|---|
| "AbModelWorker 110KB" | 过时（拆分后 AbModelWorker 2094 行/~80KB，且已五文件化） |
| "groma-workspace 缺 groma-bootstrap" | 已修（v38 起工作区结构由流水线管理；bootstrap 在宿主仓库） |
| "方案 B 静态文本极易脱节" | **采纳**——v1 的 manifest interfaces[] 方案确实有此风险，v2 改挂载期合成 |
| "SIM 压根没生成动作方法" | **属实**（本轮实证 8 映射 0 动作端点）——正是阶段一要补的 |
| 双模语义分级表（瞬时/IO/耗时三分类） | 采纳，但**耗时过程无状态直调必须硬拒**（状态机离开时间轮即失效），前端防呆前置 |

---

## 11. 与既有挂账的关系

| 既有挂账 | 本设计的关系 |
|---|---|
| CLEAN 双画像对齐（1203-1 挂账） | **升级为本设计第一层主干**（不再是"另批处理"） |
| 预置库 FileService/Geo* 空壳路由至连接器 | 阶段一过滤规则联动：预置库过程不入树，直至连接器路由落地（另批） |
| 场景内 edge-invocation 串联编排 | 独立挂账，不阻塞本设计 |
| 受控等级解析缺失 | **纳入阶段一**（过滤规则的前置） |
