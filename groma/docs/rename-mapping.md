# 模块改名/双仓分离 决策就绪映射清单（1202-7 架构收割）

> 状态：**R1 已执行（2026-12-03，200 用例全绿 + scan 零违规，git 以 rename 保留历史）**。执行需专用会话 + 全量门禁重验证（193+ 用例、六语料 ECJ、
> 快照确定性、dev.md/scripts-sandbox/tools 路径同步、本文档自身更新）。
> 来源：1201-10.html 架构师审计"双射对照表"，已按现网仓库实际逐行校订——审计原表基于
> "归档.zip 快照"，多行与现网对不上（见每行"校订"列）。

## 0. 执行记录（R1 于 1202-7 架构批次续完成）

已改：`groma-studio/` 四模块目录与 artifactId（compiler-hotswap→studio-compiler、model-import→studio-import、model-parser→studio-parser、source-generator→studio-codegen），同步根 pom、studio 聚合、bootstrap/debug-server/workspace-sync/codegen/parser 依赖坐标、README、AGENTS.md、dev.md、tools/regression 四脚本。包名未动（生成产物/锁键/快照零影响）。

### 原始决策记录（为何未随上一批执行）

1. **纯规范性收益**：不改任何行为，只改坐标/目录/包名；churn 巨大（33 模块聚合、全部生成
   模板常量、锁键快照、文档路径、脚本工具）。
2. **会作废本轮全部产出物的文件引用**（parser 五文件路径、SharedSymbolCache/Weaver 位置、
   记忆与交接文档），同一会话内先改名后开工才是正确顺序——本轮开工在前，改名只能另起。
3. **包名改名 ≠ 目录改名**：生成产物 import `com.groma.base.*` 全链、NP-R10 存量包检查、
   MethodNameLockKeyEquivalenceTest、六语料出码包名全部钉在现网包名上；包名一动 = 生成器
   全模板 + 全语料门禁 + 真机热挂载路径重验，是数周级工程。

## 1. 建议执行顺序（专用会话内）

| 步骤 | 内容 | 门禁 |
|------|------|------|
| R1 | 模块目录/artifactId 改名（§2 表，包名不动） | `mvn clean test` 全量 + scan |
| R2 | 生成器内 basePkg 常量层评审（`PlanModel.basePkg`、`CanvasJson` 无关不动） | 六语料 SHA 重录 + 真机热挂载 |
| R3 | 包名双射（`com.groma.studio.* → com.groma.studio.*` 大多已合规；重点核对 §3 差异行） | MethodNameLockKey + 300 拍确定性 |
| R4 | 双仓物理分离（platform / workspace） | 与 git 瘦身基线（v9）合并规划，远端 fetch+reset 流程同步更新 |

## 2. 模块目录/artifactId 改名对照（R1 执行清单）

| 现网模块 | audit 原表提议 | 校订结论 |
|---|---|---|
| `groma-studio/groma-studio-compiler` | `groma-studio/groma-studio-compiler` | **可执行**（现网已有 SharedSymbolCache/BytecodeGuardrailWeaver/EcjInMemoryCompiler，职责即 compiler） |
| `groma-studio/groma-workspace-sync` | 并入 `groma-workspace` 仓 | **双仓阶段（R4）再动**，单仓内不迁 |
| `groma-studio/groma-studio-import` | `groma-studio/groma-studio-import` | 可执行（低价值，随 R1 批量做） |
| `groma-studio/groma-studio-parser` | `groma-studio/groma-studio-parser` | 可执行（同上；本轮拆分的 5 文件随模块走） |
| `groma-studio/groma-naming-engine` | 保持 | 校订：audit 行基于不存在的 `groma-naming-onnx-plugin` 拆分提案（CNN/信创挂账另议） |
| `groma-studio/groma-studio-codegen` | `groma-studio/groma-studio-codegen` | 可执行（同 R1 批量） |
| `groma-studio/groma-studio-web` | 保持 | 前端目录，audit 未列 |
| `groma-base/groma-base-kernel`（新建） | audit 主张抽出"无锁 TickEventLoop 微内核" | **不采纳**：现网 `groma-base-engine` 已是该内核（TickEventLoopGroup/ClockDomain/单写者会话），另立 kernel = 平行内核，违反"不造平行件"铁律；GasMeter/GasQuotaExceededException 已落 engine |
| `groma-bootstrap` | `groma-bootstrap`（保持） | 已合规 |

## 3. 包名差异行（R3 执行清单；现网包名 vs audit 建议根包）

| 现网包 | audit 建议 | 校订结论 |
|---|---|---|
| `com.groma.studio.*` | `com.groma.studio.*` | 已合规 |
| `com.groma.base.*` | `com.groma.base.*` | 已合规（audit 的 `com.groma.base.kernel` 分包主张见 §2 不采纳行） |
| 生成产物包 `com.groma.models.{code}.*` | 同 | 已合规（含版本化目录） |

## 4. 双仓分离（R4）关键约束

- `groma-workspace/` 内含 `.groma/sync-baseline.json` 与真机同步状态——拆仓须同步迁移
  sync 流程与 `ModelLifecycleHotUnloadManager` 回收站路径约定。
- 仓库瘦身基线（2026-11-28 v9：语料不入库 + Assumptions 守卫 + 六类模式剔除）是拆仓的
  上游约束；阿里云 clone `fetch + reset --hard` 流程要同步改。
- 拆仓后 scan.py 的 `groma-workspace/` 剪除规则（1202-7 收割）迁往 workspace 仓自身的门禁。
