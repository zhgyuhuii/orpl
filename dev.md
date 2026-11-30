# dev.md — 项目调试运行手册

> 仓库根：`/Users/zyh/work/orpl`；日常开发全部发生在新平台工程 `groma/`（模型文件 → 代码 → 服务 → MCP）。
> 存量六个目录（`ods/`、`ods-dp/`、`ods-hci/`、`orpl-front/`、`orpl-backend/`、`orp-service-proxy/`）**只读**，零修改（门禁 CMD-NP-00 把关）。

---

## 1. 环境准备

| 依赖 | 本机路径 / 版本 | 说明 |
|---|---|---|
| JDK 21 | `/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home` | **必须显式 `JAVA_HOME`**，不要依赖 shell 默认 java |
| Maven | `~/tools/apache-maven-3.9.9/bin/mvn` | groma 构建默认加 `-o` 离线（本地 `~/.m2` 已齐） |
| Node.js | 本机已装 | 仅前端 `groma-studio-web` 需要（Vite 5 / Vue 3.5） |
| 语料 | `docs/model/data-a.json`、`docs/model/data-b.json` | **不入库**（2026-11-28 瘦身决策，靠 `.gitignore` 留存本地）；另有 `model-chain.json`、`call-graph.json`、`process-tree` 三份派生产物 |
| 依赖服务 | Kafka `localhost:9092`（可用 `GROMA_KAFKA_SERVERS` 改） | 连接器 MQ 语义用；REST/WS/MCP 调试不强依赖 |

```bash
# 统一环境变量（建议写进每次会话）
export JAVA_HOME=/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home
export PATH="$JAVA_HOME/bin:$HOME/tools/apache-maven-3.9.9/bin:$PATH"
```

> 存量 `ods`/`orpl-backend` 编译需要内网构件，本机离线编不过属正常；它们是只读参考，不需要编。

---

## 2. 构建步骤（在 `groma/` 工程根执行）

```bash
cd /Users/zyh/work/orpl/groma

# 2.1 全量构建 + 全部单测（JDK21 + Spring Boot 4.1）
mvn -B clean package

# 2.2 只打宿主 fat jar（调试运行最常用；-am 连带上游模块）
mvn -B -o package -pl groma-bootstrap -am -DskipTests
# 产物: groma-bootstrap/target/groma-bootstrap-1.0.0.jar

# 2.3 全量测试（离线）
mvn -B -o test

# 2.4 单个子模块测试 —— 必须带 -am，否则拿到 ~/.m2 旧构件假报错
mvn -B -o test -pl groma-base/groma-base-engine -am

# 2.5 单模型裁剪独立打包（只打一个模型模块）
mvn -B clean package -Psingle-model -Dtarget.model=model-emergency-deduction

# 2.6 合包形态（模型经 ServiceLoader 开箱挂载进 fat jar）
#     前置：完成至少一次全量构建让 repo 同步落盘；之后
mvn -B clean package -Pbundled-models
```

**构建纪律（踩过的坑，别省步骤）：**
- 改了 IR `record` 组件后必须 `clean test-compile`，增量编译会漏报测试构造点错。
- pom 有改动必须做 XML 校验（曾踩重复标签且 grep 只筛 `.java` 漏掉 pom 报错）。
- 不要用 `surefire:test` 直跑单模块——绕 reactor 又拿 `~/.m2` 旧构件。
- 语料大文件缺失时真实语料端到端测试经 `Assumptions` **跳过**（不是失败）；要跑就传
  `-Dgroma.corpus=/Users/zyh/work/orpl/docs/model`。

---

## 3. 启动宿主（两种形态）

主类：`com.groma.bootstrap.GromaSimulationApplication`（Spring Boot 4.1 + 内嵌 Tomcat）。

### 3.1 热挂载形态（日常调试用，模型由语料上传动态构建）

```bash
java -jar groma-bootstrap/target/groma-bootstrap-1.0.0.jar

# 常用变体：换端口 + 指向仓内模型目录 + 放开语料上传上限（真机语料约 10.8MB，默认 10MB 会被拦）
GROMA_SERVER_PORT=18282 \
GROMA_PIPELINE_REPO_MODELS_ROOT=/Users/zyh/work/orpl/groma/groma-models \
GROMA_UPLOAD_MAX_FILE=64MB \
GROMA_UPLOAD_MAX_REQUEST=96MB \
  java -jar groma-bootstrap/target/groma-bootstrap-1.0.0.jar
```

### 3.2 IDE 直跑/断点宿主进程

- Run/Debug Configuration → Application → Main class `com.groma.bootstrap.GromaSimulationApplication`
- Working directory 选 `groma/groma-bootstrap`（`GROMA_SCRIPT_ALLOW_DIR` 默认 `./scripts-sandbox` 相对它）
- Environment variables 按需填 `GROMA_*`（见 3.4）；断点注意**单写者铁律**：会话状态只能在写者线程改（`docs/thread-model.md`）。

### 3.3 就绪判定

```bash
curl -sf http://127.0.0.1:8080/actuator/health     # {"status":"UP"} 即就绪（冷起约数秒~90s 内）
```

### 3.4 关键环境变量（全部有默认值，配置外置红线 `${GROMA_*:default}`）

| 变量 | 默认 | 说明 |
|---|---|---|
| `GROMA_SERVER_PORT` | `8080` | HTTP/WS/MCP 共用端口 |
| `GROMA_UPLOAD_MAX_FILE` / `GROMA_UPLOAD_MAX_REQUEST` | `10MB` | 语料上传上限（真机轮建议 64MB/96MB） |
| `GROMA_LOOP_THREADS` | `0` | 0=手动模式（调用线程即写者）；>0=实时模式 TickEventLoopGroup |
| `GROMA_MAX_SESSIONS` | `200` | 并发会话上限 |
| `GROMA_MAX_EVENTS_PER_STEP` | `100000` | 单步事件上限 |
| `GROMA_HEARTBEAT_TIMEOUT_SEC` | `120` | WS 心跳超时 |
| `GROMA_KAFKA_SERVERS` | `localhost:9092` | Kafka 连接 |
| `GROMA_HTTP_TIMEOUT_MS` | `60000` | 连接器 HTTP 读超时 |
| `GROMA_SCRIPT_ALLOW_DIR` | `./scripts-sandbox` | 外部脚本白名单目录 |
| `GROMA_MCP_ALLOW_HOSTS` | `localhost` | MCP 客户端出网白名单 |
| `GROMA_PIPELINE_REPO_MODELS_ROOT` | — | 指向仓内 `groma/groma-models`，启用 repo 同步（E2） |

完整配置见 `groma/groma-bootstrap/src/main/resources/application.yml`（示例占位版 `application-example.yml`）。

---

## 4. 调试运行（四条通道 + 前端）

接口不做认证（决定 D-01/D-03，口令交给网关），直接可调。

### 4.1 REST 通道（会话全生命期）

- Swagger：`http://127.0.0.1:8080/swagger-ui.html`（springdoc 已接）。
- REST 门面前缀 `/api/v1/studio`；典型调试序列：

```bash
B=http://127.0.0.1:18282

# 上传语料 → 六步流水线（解析→校验→出码→落盘→ECJ 热挂载→javac 对拍）→ 版本化 modelCode
curl -sf -X POST "$B/api/v1/studio/models/upload" \
  -F "dataA=@/Users/zyh/work/orpl/docs/model/data-a.json" \
  -F "dataB=@/Users/zyh/work/orpl/docs/model/data-b.json"
# 返回 data.modelCode（带语料短哈希后缀）+ javacNote + sourceFileCount

# 会话：开 → 推步 → 快照 → 暂停/倍速/恢复 → 存档
curl -sf -X POST  "$B/api/v1/studio/sessions"        -H 'Content-Type: application/json' -d '{"modelCode":"...","sceneCode":"scene1"}'
curl -sf -X POST  "$B/api/v1/studio/sessions/{id}/step"
curl -sf          "$B/api/v1/studio/sessions/{id}/snapshot"
curl -sf -X POST  "$B/api/v1/studio/sessions/{id}/pause"   # resume / speed 同形
curl -sf          "$B/api/v1/studio/sessions/{id}/processes"   # 过程清单
curl -sf          "$B/api/v1/studio/archives"                   # 存档列表，/{file}/restore 回放
```

其余路由：`/models`（已挂载清单）、`/models/build`、`/models/fetch-remote`、`/workspace`、`/workspace/export-zip`、`/sessions/{id}/archive/export|import`、`/sessions/{id}/evict`、`/sessions/{id}/wait`。

### 4.2 WebSocket 通道（实时态势 + 控制信令）

- 端点：`/ws/groma/{modelCode}/{sceneCode}/{sessionId}`（单会话最多 50 订阅端）。
- 下行帧 `TP:<JSON>`：`ver/sessionId/tick/worldTimeMs/speed/status/instances/processes`。
- 上行指令集：`HRT:<ts>` 心跳、`CTL:P` 暂停、`CTL:R` 恢复、`CTL:S` 终止、
  `CTL:G:<steps>` 推 N 步、`SP:D|N|H` 倍速、`T/I/TREE:<rootId>:<maxDepth>` 子树查询（≤16）。
- 协议全文见 `groma/docs/ws-protocol.md`；畸形报文回 `ERR:<CMD>:<REASON>`。
- 快速手测：`websocat ws://127.0.0.1:18282/ws/groma/<model>/<scene>/<sid>`，连上先发 `HRT:1`，再 `CTL:G:5`。

### 4.3 MCP 通道（智能体入口）

- Streamable HTTP，端点 `/mcp`（Spring AI MCP server，18 固定工具 + 7 类只读资源 + 动态工具注册）。
- 握手：

```bash
# initialize 拿 mcp-session-id 响应头
curl -sD - -o /dev/null -X POST "$B/mcp" \
  -H 'Content-Type: application/json' -H 'Accept: application/json, text/event-stream' \
  -d '{"jsonrpc":"2.0","id":1,"method":"initialize","params":{"protocolVersion":"2024-11-05","capabilities":{},"clientInfo":{"name":"curl","version":"1"}}}'
# 再发 notifications/initialized，然后 tools/call：sim.start / sim.step / sim.stop / run.process …
```

- 服务端 instructions：先读资源 `groma://models` 了解已挂载模型与场景，再用 `sim.*` 管理会话或 `run.process` 执行过程，用完 `sim.stop`。
- 契约级校验跑 `bash tools/regression/mcp-contract.sh`。

### 4.4 DAP 在线断点调试（调试器侧）

- 调试通道：WS `/ws/debug/{sessionId}`（前端 `dapDebugStore.ts` 即连此端点；DAP 协议路由在 `groma-debug-server`）。
- 当前断点语义为**软断点**：过程入口/出口 + 步进级；`file=defKey`、`line=0` 入口、`line=-1` 出口（行级断点需生成代码植入探针，ASM 方案已否决，见 HANDOFF P5 挂账）。
- 断点命中挂起当前会话所属虚拟线程，其余会话零干扰；时统冻结补偿器消除恢复瞬间追帧漂移（挂起多久，下一次步进基准顺延多久）。
- 支持：条件/日志/异常断点、步进（`AstSourceMap` 反查联动 2D 画布图元高亮）。

### 4.5 前端调试（`groma-studio/groma-studio-web`，Vue 3.5 + Vite 5）

```bash
cd groma/groma-studio/groma-studio-web
npm install        # 首次
npm run dev        # Vite dev server（默认 5173）
npm run typecheck  # vue-tsc 双 tsconfig
npm test           # vitest + coverage
npm run build      # vue-tsc -b && vite build
```

- **同源约束**：REST 统一同源 `/api/v1/studio`（`runtimeEnv.ts`），WS 地址由页面协议/host 推导。
  开发态已配 vite proxy（`/api` + `/ws` → `GROMA_BACKEND`，默认读 `.env.development` 的 `http://127.0.0.1:18282`，命令行同名环境变量优先）。
  本机 8080 被 orpl-backend 占用，宿主需 `GROMA_SERVER_PORT=18282` 启动（启动命令见 3.1；注意须用 JDK21 的 java 可执行文件裸 `java` 是 17 会 UnsupportedClassVersionError）。
  生产形态仍是 `npm run build` 后把 `dist/` 同源挂到宿主端口（proxy 不参与）。
- 前端有独立静态门禁：`python3 -I tools/regression/scan.py fe-rules .`（13 条 fe-rules；另有 `be-rules` 只扫后端）。

---

## 5. 测试与回归门禁

```bash
cd /Users/zyh/work/orpl/groma

# 5.1 红线静态扫描（23 条后端红线 + 前端规则，提交前必跑）
python3 -I tools/regression/scan.py all .

# 5.2 一键验收总控（缺失任一必交文档 → 退出码 2；串跑 scan + golden + determinism + reload
#     + slow-client + soak + kafka-fault + mcp-smoke）
bash tools/regression/run-check.sh

# 5.3 存量零修改门禁（在仓库根执行）
bash docs/reliability-spec/scripts/run-check.sh CMD-NP-00
```

| 脚本（`tools/regression/`） | 用途 |
|---|---|
| `golden-run.sh` | 黄金回归集 R1~R14（真实语料 e2e）；`GOLDEN_CASES=R1,R12` 选跑 |
| `determinism-check.sh` | 确定性回归（同输入同输出） |
| `reload-check.sh` | 热更新连续性 |
| `slow-client.sh` / `soak.sh` / `capacity.sh` | 慢客户端背压 / 长稳 / 容量 |
| `kafka-fault.sh` | Kafka 故障注入 |
| `mcp-smoke.sh` | 起服→构建→冒烟（端口 `MCP_SMOKE_PORT`，默认 18090） |
| `mcp-contract.sh` | MCP 契约测试 |
| `host-lifecycle-smoke.sh` | **真机全生命期三段验收**（用法见下） |
| `corpus-check.sh` / `export-build.sh` / `gen-ref-model.py` / `trajectory_diff.py` | 语料覆盖 / 导出工程干净构建 / 参考模型生成 / 轨迹比对 |

真机三通道验收（A 热挂载出码 → B MCP+WS 推演 → C 合包 REST）：

```bash
bash tools/regression/host-lifecycle-smoke.sh \
  /Users/zyh/work/orpl/docs/model/data-a.json \
  /Users/zyh/work/orpl/docs/model/data-b.json 18282
```

回归脚本公共环境变量：`JAVA_HOME`、`MAVEN_HOME`（默认即本机路径）、`MAVEN_ONLINE=1` 去掉 `-o`（CI 冷缓存用）、`CORPUS_DIR`（默认 `<仓库根>/docs/model`）、`MODEL_CODE/SCENE_CODE`（默认 `emergency-deduction/scene1`）。

退出码约定：0=通过；1=未通过；**2=环境阻塞（必须记"阻塞"，不许记"通过"）**。

---

## 6. 文档索引

| 想知道什么 | 看哪份 |
|---|---|
| 新会话交接入口（P1~P5 待办、十二轮收割全记录） | `groma/docs/HANDOFF-2026-11-27.md`、`groma/docs/dual_model_codegen_audit.md` |
| 线程模型 / 单写者铁律 | `groma/docs/thread-model.md` |
| WS 协议 / Redis 键 / 校验规则 / 字典 | `groma/docs/ws-protocol.md`、`redis-keys-ttl.md`、`validation-rules.md`、`shapes-and-fields-dict.md` |
| 新平台建设标准与功能点 | `docs/reliability-spec/`（入口 `README.md`，开发步骤 `02-dev-steps.md`） |
| DAP 与前端实现手册 | `docs/7_groma_debug_server_studio_web.md` |
| 工程分层与门禁约定 | `groma/README.md` |
| 智能体入口规则 | `docs/AGENTS.md`（先读 reliability-spec 再动手） |
