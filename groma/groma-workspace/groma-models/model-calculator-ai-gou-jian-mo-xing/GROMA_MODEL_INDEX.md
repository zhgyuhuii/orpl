# GROMA 模型全局语义导航地图：计算器AI构建模型 (v14)

> 本文件由方圆模型编译器自动生成，供大模型与开发者先读这一份建立全局上下文，再按需进入五层源码。

- **源模型 ID**：`lit99re8W6oVj2Kaysd` | **模块编码**：`calculator-ai-gou-jian-mo-xing` | **根包空间**：`com.groma.models.calculatoraigoujianmoxing`
- **源文件摘要**：`f2d451c6524095ff5d06c8e34a85adc4b4f41f1f897c45ce6e8a5c4b7f1cdd24:b6f16fcc341f147e10484e7e395530dd3dc09c7d93b16902146f9ceacb0ad78c`
- **默认步长**：`1000 ms`
- **规模**：对象类型 13，枚举 0，过程定义 13，事件接线 1，默认启动 6，命名实例 0

## 1. 权威运行场景清单

| 场景中文原名 | 场景编码 | 控制器路由 | 沙盒上下文类 |
|---|---|---|---|
| 计算器综合测试 | `calculatorZongHeCeShi` | `/api/v1/models/calculator-ai-gou-jian-mo-xing/scenes/calculatorZongHeCeShi` | `CalculatorZongHeCeShiWorldContext` |
| 加法测试 | `jiaFaCeShi` | `/api/v1/models/calculator-ai-gou-jian-mo-xing/scenes/jiaFaCeShi` | `JiaFaCeShiWorldContext` |
| 减法测试 | `jianFaCeShi` | `/api/v1/models/calculator-ai-gou-jian-mo-xing/scenes/jianFaCeShi` | `JianFaCeShiWorldContext` |
| 乘法测试 | `chengFaCeShi` | `/api/v1/models/calculator-ai-gou-jian-mo-xing/scenes/chengFaCeShi` | `ChengFaCeShiWorldContext` |
| 除法测试 | `chuFaCeShi` | `/api/v1/models/calculator-ai-gou-jian-mo-xing/scenes/chuFaCeShi` | `ChuFaCeShiWorldContext` |

## 2. 领域对象与五层符号对照总表

| 中文原名 | 类型编码 | Entity 类 | 只读契约 | VO 类 | Service | 成员数 |
|---|---|---|---|---|---|---|
| 地理路线（TYPE） | `GeoRoute` | `GeoRouteEntity` | `GeoRouteReadOnly` | `GeoRouteVO` | — | 1 |
| 文件类型（TYPE） | `FileType` | `FileTypeEntity` | `FileTypeReadOnly` | `FileTypeVO` | `IFileTypeService` | 7 |
| 地理区域（TYPE） | `GeoRegion` | `GeoRegionEntity` | `GeoRegionReadOnly` | `GeoRegionVO` | — | 1 |
| 文件服务（TYPE） | `FileService` | `FileServiceEntity` | `FileServiceReadOnly` | `FileServiceVO` | `IFileServiceService` | 0 |
| 地理点位（TYPE） | `GeoPoint` | `GeoPointEntity` | `GeoPointReadOnly` | `GeoPointVO` | — | 3 |
| 计算器（TYPE） | `Calculator` | `CalculatorEntity` | `CalculatorReadOnly` | `CalculatorVO` | `ICalculatorService` | 1 |
| 运算变量（TYPE） | `YunSuanBianLiang` | `YunSuanBianLiangEntity` | `YunSuanBianLiangReadOnly` | `YunSuanBianLiangVO` | — | 2 |
| 文件信息（TYPE） | `FileInfo` | `FileInfoEntity` | `FileInfoReadOnly` | `FileInfoVO` | — | 6 |
| 计算器综合测试（SCENE） | `CalculatorZongHeCeShi` | `CalculatorZongHeCeShiEntity` | `CalculatorZongHeCeShiReadOnly` | `CalculatorZongHeCeShiVO` | — | 2 |
| 加法测试（SCENE） | `JiaFaCeShi` | `JiaFaCeShiEntity` | `JiaFaCeShiReadOnly` | `JiaFaCeShiVO` | — | 2 |
| 减法测试（SCENE） | `JianFaCeShi` | `JianFaCeShiEntity` | `JianFaCeShiReadOnly` | `JianFaCeShiVO` | — | 2 |
| 乘法测试（SCENE） | `ChengFaCeShi` | `ChengFaCeShiEntity` | `ChengFaCeShiReadOnly` | `ChengFaCeShiVO` | — | 2 |
| 除法测试（SCENE） | `ChuFaCeShi` | `ChuFaCeShiEntity` | `ChuFaCeShiReadOnly` | `ChuFaCeShiVO` | — | 2 |

### 2.1 成员对照（中文原名 → 英文成员 → 类型 / 单位 / 初始值）

**地理路线**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 坐标组 | `coordinateGroup` | `getCoordinateGroup()` / `setCoordinateGroup(v, ctx)` | LIST |  |  |

**文件类型**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 路径 | `path` | `getPath()` / `setPath(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 大小 | `size` | `getSize()` / `setSize(v, ctx)` | BASE |  |  |
| 创建时间 | `createTime` | `getCreateTime()` / `setCreateTime(v, ctx)` | BASE |  |  |
| 修改时间 | `modifyTime` | `getModifyTime()` / `setModifyTime(v, ctx)` | BASE |  |  |
| 哈希值 | `hashValue` | `getHashValue()` / `setHashValue(v, ctx)` | BASE |  |  |

**地理区域**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 坐标组 | `coordinateGroup` | `getCoordinateGroup()` / `setCoordinateGroup(v, ctx)` | LIST |  |  |

**地理点位**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 经度 | `longitude` | `getLongitude()` / `setLongitude(v, ctx)` | BASE |  |  |
| 纬度 | `latitude` | `getLatitude()` / `setLatitude(v, ctx)` | BASE |  |  |
| 高度 | `height` | `getHeight()` / `setHeight(v, ctx)` | BASE |  |  |

**计算器**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 最新结果 | `zuiNewResult` | `getZuiNewResult()` / `setZuiNewResult(v, ctx)` | BASE |  |  |

**运算变量**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 变量b | `bianLiangB` | `getBianLiangB()` / `setBianLiangB(v, ctx)` | BASE |  |  |
| 变量a | `bianLiangA` | `getBianLiangA()` / `setBianLiangA(v, ctx)` | BASE |  |  |

**文件信息**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 大小 | `size` | `getSize()` / `setSize(v, ctx)` | BASE |  |  |
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 创建时间 | `createTime` | `getCreateTime()` / `setCreateTime(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 修改时间 | `modifyTime` | `getModifyTime()` / `setModifyTime(v, ctx)` | BASE |  |  |
| 哈希值 | `hashValue` | `getHashValue()` / `setHashValue(v, ctx)` | BASE |  |  |

**计算器综合测试**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 计算器实例 | `calculatorShiLi` | `getCalculatorShiLi()` / `setCalculatorShiLi(v, ctx)` | REF |  |  |
| 测试变量 | `ceShiBianLiang` | `getCeShiBianLiang()` / `setCeShiBianLiang(v, ctx)` | REF |  |  |

**加法测试**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 计算器实例 | `calculatorShiLi` | `getCalculatorShiLi()` / `setCalculatorShiLi(v, ctx)` | REF |  |  |
| 测试变量 | `ceShiBianLiang` | `getCeShiBianLiang()` / `setCeShiBianLiang(v, ctx)` | REF |  |  |

**减法测试**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 计算器实例 | `calculatorShiLi` | `getCalculatorShiLi()` / `setCalculatorShiLi(v, ctx)` | REF |  |  |
| 测试变量 | `ceShiBianLiang` | `getCeShiBianLiang()` / `setCeShiBianLiang(v, ctx)` | REF |  |  |

**乘法测试**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 计算器实例 | `calculatorShiLi` | `getCalculatorShiLi()` / `setCalculatorShiLi(v, ctx)` | REF |  |  |
| 测试变量 | `ceShiBianLiang` | `getCeShiBianLiang()` / `setCeShiBianLiang(v, ctx)` | REF |  |  |

**除法测试**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 计算器实例 | `calculatorShiLi` | `getCalculatorShiLi()` / `setCalculatorShiLi(v, ctx)` | REF |  |  |
| 测试变量 | `ceShiBianLiang` | `getCeShiBianLiang()` / `setCeShiBianLiang(v, ctx)` | REF |  |  |

## 3. 枚举状态表

| 枚举 | 状态（画布顺序） | 初始状态 |
|---|---|---|

## 4. 过程契约摘要（入参 / 出参 / 耗时 / 节点数）

| 宿主 | 过程中文原名 | 状态机类 | 耗时 | 入参 | 出参 | 节点数 |
|---|---|---|---|---|---|---|
| 文件类型 | 判断文件是否存在 | `FileTypeFileExistsProcessTask` | 瞬时 | — | 是否存在:boolean | 1 |
| 计算器 | 减法 | `CalculatorJianFaProcessTask` | 瞬时 | 数a:double，数b:double | 结果:double | 2 |
| 文件类型 | 判断是否为空文件 | `FileTypeIsEmptyFileProcessTask` | 瞬时 | — | 是否为空:boolean | 1 |
| 计算器 | 加法 | `CalculatorJiaFaProcessTask` | 瞬时 | 数a:double，数b:double | 结果:double | 2 |
| 计算器 | 除法 | `CalculatorChuFaProcessTask` | 瞬时 | 数a:double，数b:double | 结果:double | 1 |
| 文件类型 | 文件初始化 | `FileTypeFileInitProcessTask` | 瞬时 | — | — | 7 |
| 文件类型 | 读取文本内容 | `FileTypeReadTextContentProcessTask` | 瞬时 | — | 文件内容:java.lang.String | 1 |
| 计算器 | 乘法 | `CalculatorChengFaProcessTask` | 瞬时 | 数a:double，数b:double | 结果:double | 2 |
| 文件服务 | 读取文本内容 | `FileServiceReadTextContentProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，文件内容:java.lang.String | 0 |
| 文件服务 | 判断文件是否为空 | `FileServiceIsFileEmptyProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，是否为空:boolean | 0 |
| 文件服务 | 文件初始化 | `FileServiceFileInitProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，文件信息:com.groma.models.calculatoraigoujianmoxing.model.entity.FileInfoEntity，错误信息:java.lang.String | 0 |
| 文件服务 | 逐行读取文件内容 | `FileServiceReadFileLineByLineProcessTask` | 耗时 | 路径/标识:java.lang.String | 批次号:long，文件内容:java.lang.String | 0 |
| 文件服务 | 判断文件是否存在 | `FileServiceFileExistsProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否存在:boolean，是否成功:boolean | 0 |

### 4.1 过程体节点表（pc → 工具 / 子过程 → 后继）

**文件类型 · 判断文件是否存在**

```text
pc0   调用 判断文件是否存在  路径/标识=MemberPathIR  →
```

**计算器 · 减法**

```text
pc0   减 [arithmetic.minus]  a=ParamIR  b=ParamIR  → pc1
pc1   赋值 [assignment.assign]  a=ParamIR  →
```

**文件类型 · 判断是否为空文件**

```text
pc0   调用 判断文件是否为空  路径/标识=MemberPathIR  →
```

**计算器 · 加法**

```text
pc0   加 [arithmetic.add]  a=ParamIR  b=ParamIR  → pc1
pc1   赋值 [assignment.assign]  a=ParamIR  →
```

**计算器 · 除法**

```text
pc0   除 [arithmetic.divide]  a=ParamIR  b=ParamIR  →
```

**文件类型 · 文件初始化**

```text
pc0   调用 文件初始化  路径/标识=MemberPathIR  → pc1
pc1   赋值 [assignment.assign]  a=MemberPathIR  → pc2
pc2   赋值 [assignment.assign]  a=MemberPathIR  → pc3
pc3   赋值 [assignment.assign]  a=MemberPathIR  → pc4
pc4   赋值 [assignment.assign]  a=MemberPathIR  → pc5
pc5   赋值 [assignment.assign]  a=MemberPathIR  → pc6
pc6   赋值 [assignment.assign]  a=MemberPathIR  →
```

**文件类型 · 读取文本内容**

```text
pc0   调用 读取文本内容  路径/标识=MemberPathIR  →
```

**计算器 · 乘法**

```text
pc0   乘 [arithmetic.multiply]  a=ParamIR  b=ParamIR  → pc1
pc1   赋值 [assignment.assign]  a=ParamIR  →
```

## 5. 事件接线与默认启动（五维关系 → 因果链路）

| # | 触发条件 | 启动过程 | 成功后置动作 |
|---|---|---|---|
| 1 | 文件类型 创建（默认启动） | 文件初始化 | — |
| 2 | 计算器综合测试 创建（默认启动） | 加法 | WRITE_BACK 最新结果 |
| 3 | 加法测试 创建（默认启动） | 加法 | — |
| 4 | 减法测试 创建（默认启动） | 减法 | — |
| 5 | 乘法测试 创建（默认启动） | 乘法 | — |
| 6 | 除法测试 创建（默认启动） | 除法 | — |
| 7 | 文件类型.路径 发生【值变化(v)】 | 文件初始化 | — |

### 5.1 因果链路拓扑

```mermaid
flowchart LR
  S0["文件类型 创建"] --> P0["文件初始化"]
  S1["计算器综合测试 创建"] --> P1["加法"]
  S2["加法测试 创建"] --> P2["加法"]
  S3["减法测试 创建"] --> P3["减法"]
  S4["乘法测试 创建"] --> P4["乘法"]
  S5["除法测试 创建"] --> P5["除法"]
  E6["文件类型.路径 v"] --> P6["文件初始化"]
```

## 6. 命名实例对象图（对象实体）

| 实例 | 类型 | 构建方法 |
|---|---|---|
