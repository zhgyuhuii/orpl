# Groma 平台研发架构铁律（AGENTS.md）

本文件是参与本仓库开发的**任何 Coding Agent / 开发者**的强制约束。动手写代码前先读完。
最后更新：2026-12-01（第十八轮审计后固化）。

## 1. 仓库与构建基线

- 仓库根 = 本目录（`groma/`），Maven 多模块聚合工程，Java 21，Spring Boot 4.1.0，Jackson **3.x**（`tools.jackson.core`，**不是** `com.fasterxml.jackson`）。
- 构建命令（macOS 本机）：
  ```bash
  export JAVA_HOME=/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home
  /Users/zyh/tools/apache-maven-3.9.9/bin/mvn clean test
  ```
- **纪律（违反必踩坑）**：
  - 单模块构建/测试必须带 `-am`（不带 -am 会从 ~/.m2 拉**旧构件**假报错）。
  - 涉及 `src/main/resources` 下资源（模型权重、词典等）增删后必须 `clean`（脏 target/classes 拷贝会导致旧行为阴魂不散）。
  - 改 IR record / 测试断言后如遇诡异结果，先怀疑增量编译失效，直接 clean。
  - shell 里裸 `java`/`javac` 是 JDK 17——必须用 `$JAVA_HOME/bin/java` 全路径。
  - `mvn -q` 会吞掉 BUILD 结果行；确认结果用 grep "Tests run|BUILD" 且检查真实退出码。

## 2. 回归门禁（每次改动的验收标准）

1. `mvn clean test` 全模块 BUILD SUCCESS（当前基线 124+ 用例，出码门禁含 4 套真实语料）。
2. `python3 tools/regression/scan.py all .` **exit=0**——注意第一个参数是模式（all/be-rules/fe-rules），`scan.py .` 等于什么都没扫。
3. 语料门禁：`ThreeCorpusCodeGenTest` 对 data/scene/应急决策推演/znchyy 四套语料做 解析→出码→ECJ 编译 全链验证；`CleanServiceExportAndEcjCompileTest` 验证 CLEAN_SERVICE_EXPORT 画像与 export-folder。
4. 真实语料在 `docs/model/`（模型 1~3）与 `docs/`（sc、znchyy，双目录回退见 ThreeCorpusCodeGenTest.corpusFile）；语料不入库的部分靠 Assumptions 跳过。

## 3. 出码产物红线（NP 规则，改动生成器必须重验）

生成产物严禁：标准输出（System.out/err）、无种子随机、硬编码 Bean 名（`@Qualifier("` / `@Service("..."")`）、`synchronized`、存量包引用、**高危逃逸 API**（System.exit / Runtime.exec / ProcessBuilder / Unsafe / setAccessible(true) / new Thread / Thread.sleep——NP-R11，1201-10 收割）。
平台自身源码不受 NP-R11 限制（如 groma-base-connector 的 ProcessBuilder 外部程序桥是设计内能力）。

## 4. 架构红线

- **不要另造平行 IR**：IR 契约 = `groma-model-parser` 的 `com.groma.studio.ir.*`（GromaModuleIR / CompilePlanIR）。任何"新的统一 IR / NormalizedIR"提案先回答为什么现网 IR 不够用。
- **出码双画像**：`GromaModuleSourceGeneratorFacade.CodegenProfile`——SIM_RUNTIME（在线推演，快照零漂移红线）/ CLEAN_SERVICE_EXPORT（export-folder 五层工程）。改 SIM 路径 = 必须过三语料 SHA-256 快照；改 CLEAN 路径 = 必须过 CleanServiceExportAndEcjCompileTest 的 ECJ+scan。
- **依赖流向**：parser → IR ← source-generator；生成产物只依赖 groma-base-*；严禁 parser 反向依赖 codegen。
- **命名门面**：`DeterministicNamingFacade` 是全部命名的唯一入口（Tier1 显式英文 → Tier2 词典 → Tier3 可插拔翻译器 → Tier4 拼音）。锁键格式即回归快照，改动前先看 MethodNameLockKeyEquivalenceTest。
- **用户代码保护区契约**：`// @GromaUserCode-START ["id"]` / `// @GromaUserCode-END ["id"]`（UserCodeRegionMerger 强匹配，任何生成器必须遵守该格式）。

## 5. 已知挂账（动手前先查，别重复造轮子）

- sc 语料（场景直挂对象）SIM 出码 ECJ 10 错误清单见 ThreeCorpusCodeGenTest javadoc——直挂实例模型未实现。
- S2 传染：INNER 工具 timeRelated=RELATED 空耗时被当耗时过程（压 CLEAN 内联覆盖率）。
- CNN 翻译器（naming/cnn/）与信创零 JNI 红线冲突：onnxruntime 无 LoongArch64 构建，信创环境须 `-Dgroma.naming.cnn.enabled=false`（有熔断降级拼音兜底）。
- CNN 真权重训练：`tools/cnn-zh2en-trainer/train_and_export.py`（权重不入库，放 jar 同级 models/cnn-zh2en/ 或 resources 即启用）。
- AbModelMergerAndParser 拆分、SIM 画像退役计划、CUSTOM 防腐层 Client 生成。

## 6. 历史审计轮次索引

十五轮以来全部外部方案（code*.html / 1201-*.html）的断言裁定与收割清单见
`~/.zcode/cli/memories/.../groma-1201-harvest-2026-12-01.md`（会话记忆）与 `docs/dual_model_codegen_audit.md`。
**教训沉淀**：外部模型方案的"归档.zip"快照经常缺斤短两（缺 groma-base、缺根 pom 配置），
对它的"现状断言"必须逐条对照本仓库实证后再动手。
