# GROMA 模型全局语义导航地图：多继承模型 (v4)

> 本文件由方圆模型编译器自动生成，供大模型与开发者先读这一份建立全局上下文，再按需进入五层源码。

- **源模型 ID**：`DE6dtG63KwjnpNKJx8P` | **模块编码**：`duo-ji-cheng-mo-xing` | **根包空间**：`com.groma.models.duojichengmoxing`
- **源文件摘要**：`605776618c19d34b2a4f34238e6f198953f4b020090c9bfa6e1d9763bf3248c9:bbcad2dc4f4a49bcc5dbfcf9a05ac22b1a59c458c80bee8cac511b7a95ac2607`
- **默认步长**：`1000 ms`
- **规模**：对象类型 11，枚举 0，过程定义 14，事件接线 1，默认启动 2，命名实例 0

## 1. 权威运行场景清单

| 场景中文原名 | 场景编码 | 控制器路由 | 沙盒上下文类 |
|---|---|---|---|
| 默认场景 | `defaultScene` | `/api/v1/models/duo-ji-cheng-mo-xing/scenes/defaultScene` | `DefaultSceneWorldContext` |

## 2. 领域对象与五层符号对照总表

| 中文原名 | 类型编码 | Entity 类 | 只读契约 | VO 类 | Service | 成员数 |
|---|---|---|---|---|---|---|
| 地理路线（TYPE） | `GeoRoute` | `GeoRouteEntity` | `GeoRouteReadOnly` | `GeoRouteVO` | — | 1 |
| 文件类型（TYPE） | `FileType` | `FileTypeEntity` | `FileTypeReadOnly` | `FileTypeVO` | `IFileTypeService` | 7 |
| 父类1（TYPE） | `FuLei1` | `FuLei1Entity` | `FuLei1ReadOnly` | `FuLei1VO` | `IFuLei1Service` | 1 |
| 地理区域（TYPE） | `GeoRegion` | `GeoRegionEntity` | `GeoRegionReadOnly` | `GeoRegionVO` | — | 1 |
| 文件服务（TYPE） | `FileService` | `FileServiceEntity` | `FileServiceReadOnly` | `FileServiceVO` | `IFileServiceService` | 0 |
| 子类（TYPE） | `ZiLei` | `ZiLeiEntity` | `ZiLeiReadOnly` | `ZiLeiVO` | `IZiLeiService` | 3 |
| 地理点位（TYPE） | `GeoPoint` | `GeoPointEntity` | `GeoPointReadOnly` | `GeoPointVO` | — | 3 |
| 文件信息（TYPE） | `FileInfo` | `FileInfoEntity` | `FileInfoReadOnly` | `FileInfoVO` | — | 6 |
| 父类2（TYPE） | `FuLei2` | `FuLei2Entity` | `FuLei2ReadOnly` | `FuLei2VO` | `IFuLei2Service` | 1 |
| 父类3（TYPE） | `FuLei3` | `FuLei3Entity` | `FuLei3ReadOnly` | `FuLei3VO` | `IFuLei3Service` | 1 |
| 默认场景（SCENE） | `DefaultScene` | `DefaultSceneEntity` | `DefaultSceneReadOnly` | `DefaultSceneVO` | — | 2 |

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

**父类1**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 成员 | `member` | `getMember()` / `setMember(v, ctx)` | BASE |  | 1 |

**地理区域**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 坐标组 | `coordinateGroup` | `getCoordinateGroup()` / `setCoordinateGroup(v, ctx)` | LIST |  |  |

**子类**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 成员 | `member` | `getMember()` / `setMember(v, ctx)` | BASE |  | 2 |
| 父类3成员 | `fuLei3Member` | `getFuLei3Member()` / `setFuLei3Member(v, ctx)` | BASE |  | 5 |

**地理点位**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 经度 | `longitude` | `getLongitude()` / `setLongitude(v, ctx)` | BASE |  |  |
| 纬度 | `latitude` | `getLatitude()` / `setLatitude(v, ctx)` | BASE |  |  |
| 高度 | `height` | `getHeight()` / `setHeight(v, ctx)` | BASE |  |  |

**文件信息**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 大小 | `size` | `getSize()` / `setSize(v, ctx)` | BASE |  |  |
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 创建时间 | `createTime` | `getCreateTime()` / `setCreateTime(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 修改时间 | `modifyTime` | `getModifyTime()` / `setModifyTime(v, ctx)` | BASE |  |  |
| 哈希值 | `hashValue` | `getHashValue()` / `setHashValue(v, ctx)` | BASE |  |  |

**父类2**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 成员 | `member` | `getMember()` / `setMember(v, ctx)` | BASE |  |  |

**父类3**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 父类3成员 | `fuLei3Member` | `getFuLei3Member()` / `setFuLei3Member(v, ctx)` | BASE |  |  |

**默认场景**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 子类1 | `ziLei1` | `getZiLei1()` / `setZiLei1(v, ctx)` | REF |  |  |
| 文本1 | `text1` | `getText1()` / `setText1(v, ctx)` | BASE |  |  |

## 3. 枚举状态表

| 枚举 | 状态（画布顺序） | 初始状态 |
|---|---|---|

## 4. 过程契约摘要（入参 / 出参 / 耗时 / 节点数）

| 宿主 | 过程中文原名 | 状态机类 | 耗时 | 入参 | 出参 | 节点数 |
|---|---|---|---|---|---|---|
| 文件类型 | 判断文件是否存在 | `FileTypeFileExistsProcessTask` | 瞬时 | — | 是否存在:boolean | 1 |
| 文件类型 | 判断是否为空文件 | `FileTypeIsEmptyFileProcessTask` | 瞬时 | — | 是否为空:boolean | 1 |
| 文件类型 | 文件初始化 | `FileTypeFileInitProcessTask` | 瞬时 | — | — | 7 |
| 文件类型 | 读取文本内容 | `FileTypeReadTextContentProcessTask` | 瞬时 | — | 文件内容:java.lang.String | 1 |
| 子类 | 父类3过程 | `ZiLeiFuLei3ProcedureProcessTask` | 瞬时 | 文本1:java.lang.String | — | 5 |
| 文件服务 | 读取文本内容 | `FileServiceReadTextContentProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，文件内容:java.lang.String | 0 |
| 文件服务 | 判断文件是否为空 | `FileServiceIsFileEmptyProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，是否为空:boolean | 0 |
| 文件服务 | 文件初始化 | `FileServiceFileInitProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，文件信息:com.groma.models.duojichengmoxing.model.entity.FileInfoEntity，错误信息:java.lang.String | 0 |
| 文件服务 | 逐行读取文件内容 | `FileServiceReadFileLineByLineProcessTask` | 耗时 | 路径/标识:java.lang.String | 批次号:long，文件内容:java.lang.String | 0 |
| 子类 | 过程 | `ZiLeiProcedureProcessTask` | 瞬时 | — | — | 0 |
| 父类2 | 过程 | `FuLei2ProcedureProcessTask` | 瞬时 | — | — | 0 |
| 父类1 | 过程 | `FuLei1ProcedureProcessTask` | 瞬时 | — | — | 0 |
| 父类3 | 父类3过程 | `FuLei3FuLei3ProcedureProcessTask` | 瞬时 | — | — | 0 |
| 文件服务 | 判断文件是否存在 | `FileServiceFileExistsProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否存在:boolean，是否成功:boolean | 0 |

### 4.1 过程体节点表（pc → 工具 / 子过程 → 后继）

**文件类型 · 判断文件是否存在**

```text
pc0   调用 判断文件是否存在  路径/标识=MemberPathIR  →
```

**文件类型 · 判断是否为空文件**

```text
pc0   调用 判断文件是否为空  路径/标识=MemberPathIR  →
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

**子类 · 父类3过程**

```text
pc0   赋值 [assignment.assign]  a=MemberPathIR  → pc1
pc1   赋值 [assignment.assign]  a=MemberPathIR  → pc2
pc2   赋值 [assignment.assign]  a=MemberPathIR  → pc3
pc3   赋值 [assignment.assign]  a=MemberPathIR  → pc4
pc4   赋值 [assignment.assign]  a=MemberPathIR  →
```

## 5. 事件接线与默认启动（五维关系 → 因果链路）

| # | 触发条件 | 启动过程 | 成功后置动作 |
|---|---|---|---|
| 1 | 文件类型 创建（默认启动） | 文件初始化 | — |
| 2 | 默认场景 创建（默认启动） | 父类3过程 | — |
| 3 | 文件类型.路径 发生【值变化(v)】 | 文件初始化 | — |

### 5.1 因果链路拓扑

```mermaid
flowchart LR
  S0["文件类型 创建"] --> P0["文件初始化"]
  S1["默认场景 创建"] --> P1["父类3过程"]
  E2["文件类型.路径 v"] --> P2["文件初始化"]
```

## 6. 命名实例对象图（对象实体）

| 实例 | 类型 | 构建方法 |
|---|---|---|

## 8. 解析与编译诊断

- [dv:designView_djao6UkzeR3SoN3kU1Y] 单元格 12AXGAAGKegitQ5oZGD（PARENT 父类1）不是可解析的操作数，按空值处理
- [dv:designView_djao6UkzeR3SoN3kU1Y] 单元格 igeEubHYAudKUV8DkWW（PARENT 父类2）不是可解析的操作数，按空值处理
- [dv:designView_djao6UkzeR3SoN3kU1Y] 单元格 65a4bf7a95814beebf25a8818ca0e720（PARENT 父类3）不是可解析的操作数，按空值处理
- 父类3过程：成员路径在基础值 java.lang.Object 上继续取成员 0VAPHVstGDVtAzDODMa，按空值处理
- 父类3过程：成员路径在基础值 java.lang.Object 上继续取成员 EiuLMG1IQSCCIu13eO0，按空值处理
- 父类3过程：成员路径在基础值 java.lang.Object 上继续取成员 reZCerteNbCJOPOLfr7，按空值处理
