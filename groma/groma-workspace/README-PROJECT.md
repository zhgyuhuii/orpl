# Groma 模型独立运行工程

本工程包含 **底座核心库 (`groma-base`) + 纯运行宿主 (`groma-runtime`) + 业务模型 (`groma-models`)**，
与建模编译引擎 (`groma-studio`) 完全物理隔离。使用 IntelliJ IDEA 直接打开本目录即可编辑、调试、运行。

## 当前模型清单
- `model-calculator-ai-gou-jian-mo-xing`
- `model-emergency-deduction`
- `model-fang-hua-xiang-ding-scene`
- `model-section-with-end-station`
- `model-time-you-guan-no-guan`

## 一、使用 IDEA 一次性打开与编辑调试
1. 使用 IntelliJ IDEA 直接打开本目录根部的 `pom.xml` 导入 Maven 工程。
2. 默认激活 `bundle-models` Profile，`groma-base`、`groma-models` 与 `groma-runtime` 在同一 Reactor 下联动解析。
3. 直接运行或 Debug `com.groma.runtime.GromaRuntimeApplication`（默认端口 `18080`）。

## 二、运维方式 A：单包合编独立服务（底座 + 多模型打包为单一可执行 JAR）
```bash
mvn clean package -DskipTests
java -jar groma-runtime/target/groma-runtime.jar
```

## 三、运维方式 B：插件分离部署（纯净底座 + 每个模型独立薄 JAR）
```bash
./scripts/package-plugins.sh
# 产物：
#   dist/groma-runtime.jar       （不含模型代码的纯净底座宿主）
#   dist/plugins/model-*.jar     （每个模型独立的薄 JAR，支持一个底座运行多个模型）
./scripts/run-runtime.sh
```

## 四、核心运行与管理接口
- 健康状态：`GET /api/v1/runtime/health`
- 已挂载模型列表：`GET /api/v1/runtime/models`
- 扫描 `dist/plugins` 增量挂载/热替换：`POST /api/v1/runtime/plugins/scan`
- 指定加载单个插件 JAR：`POST /api/v1/runtime/plugins/load?jar=model-xxx-1.0.0.jar`
- 安全排空卸载模型：`DELETE /api/v1/runtime/plugins/{modelCode}`
- 推演会话栈入口：`/api/v1/studio/sessions`
