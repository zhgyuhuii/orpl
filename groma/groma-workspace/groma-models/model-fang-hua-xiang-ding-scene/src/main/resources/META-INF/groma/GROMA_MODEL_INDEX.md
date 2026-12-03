# GROMA 模型全局语义导航地图：防化想定场景 (v11)

> 本文件由方圆模型编译器自动生成，供大模型与开发者先读这一份建立全局上下文，再按需进入五层源码。

- **源模型 ID**：`nXOcF2B10siHnXgNBkF` | **模块编码**：`fang-hua-xiang-ding-scene` | **根包空间**：`com.groma.models.fanghuaxiangdingscene`
- **源文件摘要**：`a3ca4968bad2d49e52c080dbaefc0c0fe2a2453758d074db8f65125c7271a13f:d4d413d06bcd627925f5a6465dc2c933e364be8242961e53dfc986e56a287fb9`
- **默认步长**：`1000 ms`
- **规模**：对象类型 12，枚举 1，过程定义 26，事件接线 4，默认启动 2，命名实例 1

## 1. 权威运行场景清单

| 场景中文原名 | 场景编码 | 控制器路由 | 沙盒上下文类 |
|---|---|---|---|
| 场景1 | `scene1` | `/api/v1/models/fang-hua-xiang-ding-scene/scenes/scene1` | `Scene1WorldContext` |

## 2. 领域对象与五层符号对照总表

| 中文原名 | 类型编码 | Entity 类 | 只读契约 | VO 类 | Service | 成员数 |
|---|---|---|---|---|---|---|
| 作业（TYPE） | `ZuoYe` | `ZuoYeEntity` | `ZuoYeReadOnly` | `ZuoYeVO` | — | 7 |
| 地理路线（TYPE） | `GeoRoute` | `GeoRouteEntity` | `GeoRouteReadOnly` | `GeoRouteVO` | — | 1 |
| 方案（TYPE） | `Plan` | `PlanEntity` | `PlanReadOnly` | `PlanVO` | — | 0 |
| 文件类型（TYPE） | `FileType` | `FileTypeEntity` | `FileTypeReadOnly` | `FileTypeVO` | `IFileTypeService` | 7 |
| 会话记录管理（TYPE） | `SessionRecordManager` | `SessionRecordManagerEntity` | `SessionRecordManagerReadOnly` | `SessionRecordManagerVO` | `ISessionRecordManagerService` | 2 |
| 地理区域（TYPE） | `GeoRegion` | `GeoRegionEntity` | `GeoRegionReadOnly` | `GeoRegionVO` | — | 1 |
| 文件服务（TYPE） | `FileService` | `FileServiceEntity` | `FileServiceReadOnly` | `FileServiceVO` | `IFileServiceService` | 0 |
| 会话记录（TYPE） | `SessionRecord` | `SessionRecordEntity` | `SessionRecordReadOnly` | `SessionRecordVO` | — | 6 |
| 地理点位（TYPE） | `GeoPoint` | `GeoPointEntity` | `GeoPointReadOnly` | `GeoPointVO` | — | 3 |
| 作业任务（TYPE） | `ZuoYeTask` | `ZuoYeTaskEntity` | `ZuoYeTaskReadOnly` | `ZuoYeTaskVO` | — | 5 |
| 文件信息（TYPE） | `FileInfo` | `FileInfoEntity` | `FileInfoReadOnly` | `FileInfoVO` | — | 6 |
| 场景1（SCENE） | `Scene1` | `Scene1Entity` | `Scene1ReadOnly` | `Scene1VO` | `IScene1Service` | 9 |

### 2.1 成员对照（中文原名 → 英文成员 → 类型 / 单位 / 初始值）

**作业**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 作业任务 | `zuoYeTask` | `getZuoYeTask()` / `setZuoYeTask(v, ctx)` | REF |  |  |
| 情况判断 | `decisionJudge` | `getDecisionJudge()` / `setDecisionJudge(v, ctx)` | BASE |  |  |
| 方案 | `plan` | `getPlan()` / `setPlan(v, ctx)` | REF |  |  |
| 决心报告 | `jueXinBaoGao` | `getJueXinBaoGao()` / `setJueXinBaoGao(v, ctx)` | BASE |  |  |
| 分数 | `peopleCount` | `getPeopleCount()` / `setPeopleCount(v, ctx)` | BASE |  |  |
| 评语 | `pingYu` | `getPingYu()` / `setPingYu(v, ctx)` | BASE |  |  |
| 当前阶段 | `currentStage` | `getCurrentStage()` / `setCurrentStage(v, ctx)` | ENUM |  |  |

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

**会话记录管理**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 会话记录列表 | `sessionRecordList` | `getSessionRecordList()` / `setSessionRecordList(v, ctx)` | LIST |  |  |
| 会话数据 | `huiHuaShuJu` | `getHuiHuaShuJu()` / `setHuiHuaShuJu(v, ctx)` | BASE |  |  |

**地理区域**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 坐标组 | `coordinateGroup` | `getCoordinateGroup()` / `setCoordinateGroup(v, ctx)` | LIST |  |  |

**会话记录**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 会话标识 | `huiHuaIdentifier` | `getHuiHuaIdentifier()` / `setHuiHuaIdentifier(v, ctx)` | BASE |  |  |
| 提交内容 | `tiJiaoContent` | `getTiJiaoContent()` / `setTiJiaoContent(v, ctx)` | BASE |  |  |
| 会话状态 | `huiHuaState` | `getHuiHuaState()` / `setHuiHuaState(v, ctx)` | BASE |  |  |
| 生成过程内容 | `generateProcedureContent` | `getGenerateProcedureContent()` / `setGenerateProcedureContent(v, ctx)` | BASE |  |  |
| 生成结果内容 | `generateResultContent` | `getGenerateResultContent()` / `setGenerateResultContent(v, ctx)` | BASE |  |  |
| 错误信息 | `errorMessage` | `getErrorMessage()` / `setErrorMessage(v, ctx)` | BASE |  |  |

**地理点位**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 经度 | `longitude` | `getLongitude()` / `setLongitude(v, ctx)` | BASE |  |  |
| 纬度 | `latitude` | `getLatitude()` / `setLatitude(v, ctx)` | BASE |  |  |
| 高度 | `height` | `getHeight()` / `setHeight(v, ctx)` | BASE |  |  |

**作业任务**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 题面 | `tiMian` | `getTiMian()` / `setTiMian(v, ctx)` | BASE |  |  |
| 初始态势 | `chuShiTaiShi` | `getChuShiTaiShi()` / `setChuShiTaiShi(v, ctx)` | BASE |  |  |
| 作业要求 | `zuoYeYaoQiu` | `getZuoYeYaoQiu()` / `setZuoYeYaoQiu(v, ctx)` | BASE |  |  |
| 导调 | `daoDiao` | `getDaoDiao()` / `setDaoDiao(v, ctx)` | BASE |  |  |
| 报告模板 | `baoGaoMoBan` | `getBaoGaoMoBan()` / `setBaoGaoMoBan(v, ctx)` | BASE |  |  |

**文件信息**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 大小 | `size` | `getSize()` / `setSize(v, ctx)` | BASE |  |  |
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 创建时间 | `createTime` | `getCreateTime()` / `setCreateTime(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 修改时间 | `modifyTime` | `getModifyTime()` / `setModifyTime(v, ctx)` | BASE |  |  |
| 哈希值 | `hashValue` | `getHashValue()` / `setHashValue(v, ctx)` | BASE |  |  |

**场景1**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 作业 | `zuoYe` | `getZuoYe()` / `setZuoYe(v, ctx)` | REF |  |  |
| 学生补充 | `xueShengBuChong` | `getXueShengBuChong()` / `setXueShengBuChong(v, ctx)` | BASE |  |  |
| 分析过程 | `analyzeProcedure` | `getAnalyzeProcedure()` / `setAnalyzeProcedure(v, ctx)` | BASE |  |  |
| 已提交作业集合 | `alreadyTiJiaoZuoYeSet` | `getAlreadyTiJiaoZuoYeSet()` / `setAlreadyTiJiaoZuoYeSet(v, ctx)` | LIST |  |  |
| 本次批改作业 | `thisTimePiGaiZuoYe` | `getThisTimePiGaiZuoYe()` / `setThisTimePiGaiZuoYe(v, ctx)` | REF |  |  |
| 学生补充2 | `xueShengBuChong2` | `getXueShengBuChong2()` / `setXueShengBuChong2(v, ctx)` | BASE |  |  |
| 分析过程2 | `analyzeProcedure2` | `getAnalyzeProcedure2()` / `setAnalyzeProcedure2(v, ctx)` | BASE |  |  |
| 学生补充3 | `xueShengBuChong3` | `getXueShengBuChong3()` / `setXueShengBuChong3(v, ctx)` | BASE |  |  |
| 分析过程3 | `analyzeProcedure3` | `getAnalyzeProcedure3()` / `setAnalyzeProcedure3(v, ctx)` | BASE |  |  |

## 3. 枚举状态表

| 枚举 | 状态（画布顺序） | 初始状态 |
|---|---|---|
| 作业阶段（`ZuoYeStageEnum`） | 枚举值1 `MEI_JU_VALUE_1` / 枚举值2 `MEI_JU_VALUE_2` | 枚举值1 |

## 4. 过程契约摘要（入参 / 出参 / 耗时 / 节点数）

| 宿主 | 过程中文原名 | 状态机类 | 耗时 | 入参 | 出参 | 节点数 |
|---|---|---|---|---|---|---|
| 文件类型 | 判断文件是否存在 | `FileTypeFileExistsProcessTask` | 瞬时 | — | 是否存在:boolean | 1 |
| 场景1 | 4-生成决心报告 | `Scene14GenerateJueXinBaoGaoProcessTask` | 瞬时 | 作业:com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity，学生补充:java.lang.String | 作业:com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity，分析过程:java.lang.String | 1 |
| 文件类型 | 判断是否为空文件 | `FileTypeIsEmptyFileProcessTask` | 瞬时 | — | 是否为空:boolean | 1 |
| 会话记录管理 | 更新会话过程内容 | `SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask` | 瞬时 | 生成过程内容:java.lang.String | 当前会话记录:com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity | 1 |
| 文件类型 | 文件初始化 | `FileTypeFileInitProcessTask` | 瞬时 | — | — | 7 |
| 场景1 | 2-生成情况判断 | `Scene12GenerateQingKuangJudgeProcessTask` | 瞬时 | 作业:com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity，学生补充:java.lang.String | 作业:com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity，分析结果:java.lang.String | 1 |
| 文件类型 | 读取文本内容 | `FileTypeReadTextContentProcessTask` | 瞬时 | — | 文件内容:java.lang.String | 1 |
| 场景1 | 2-生成初评 | `Scene12GenerateChuPingProcessTask` | 瞬时 | 作业:com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity | 作业:com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity | 1 |
| 会话记录管理 | 完成会话记录 | `SessionRecordManagerWanChengSessionRecordProcessTask` | 瞬时 | 生成结果内容:java.lang.String | 当前会话记录:com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity | 2 |
| 会话记录管理 | 进入会话生成状态 | `SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask` | 瞬时 | — | 当前会话记录:com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity | 1 |
| 场景1 | 3-生成并对比候选方案 | `Scene13GenerateBingDuiBiCandidatePlanProcessTask` | 瞬时 | 作业:com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity，学生补充:java.lang.String | 作业:com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity，分析过程:java.lang.String | 1 |
| 会话记录管理 | 创建会话记录 | `SessionRecordManagerCreateSessionRecordProcessTask` | 瞬时 | 问题:java.lang.String | 当前会话记录:com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity | 5 |
| 场景1 | 过程1 | `Scene1Procedure1ProcessTask` | 瞬时 | — | — | 0 |
| 场景1 | 0-发布作业 | `Scene10FaBuZuoYeProcessTask` | 瞬时 | — | 作业任务:com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity | 0 |
| 文件服务 | 读取文本内容 | `FileServiceReadTextContentProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，文件内容:java.lang.String | 0 |
| 场景1 | 过程1 | `Scene1Procedure1ProcessTask2` | 瞬时 | — | — | 0 |
| 场景1 | 1-受理任务 | `Scene11ShouLiTaskProcessTask` | 瞬时 | 作业任务:com.groma.models.fanghuaxiangdingscene.model.entity.api.ZuoYeTaskReadOnly | — | 0 |
| 场景1 | 3-确认评价 | `Scene13QueRenPingJiaProcessTask` | 瞬时 | 作业:com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity | 作业:com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity | 0 |
| 会话记录管理 | 生成会话数据 | `SessionRecordManagerGenerateHuiHuaShuJuProcessTask` | 瞬时 | 会话记录列表:java.util.List<com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity> | 会话数据:java.lang.String | 0 |
| 文件服务 | 判断文件是否为空 | `FileServiceIsFileEmptyProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，是否为空:boolean | 0 |
| 会话记录管理 | 创建一个会话记录 | `SessionRecordManagerCreateYiGeSessionRecordProcessTask` | 瞬时 | — | — | 0 |
| 文件服务 | 文件初始化 | `FileServiceFileInitProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，文件信息:com.groma.models.fanghuaxiangdingscene.model.entity.FileInfoEntity，错误信息:java.lang.String | 0 |
| 文件服务 | 逐行读取文件内容 | `FileServiceReadFileLineByLineProcessTask` | 耗时 | 路径/标识:java.lang.String | 批次号:long，文件内容:java.lang.String | 0 |
| 场景1 | 过程1 | `Scene1Procedure1ProcessTask3` | 瞬时 | — | — | 0 |
| 场景1 | 过程1 | `Scene1Procedure1ProcessTask4` | 瞬时 | — | — | 0 |
| 文件服务 | 判断文件是否存在 | `FileServiceFileExistsProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否存在:boolean，是否成功:boolean | 0 |

### 4.1 过程体节点表（pc → 工具 / 子过程 → 后继）

**文件类型 · 判断文件是否存在**

```text
pc0   调用 判断文件是否存在  路径/标识=MemberPathIR  →
```

**场景1 · 4-生成决心报告**

```text
pc0   调用 过程1  →
```

**文件类型 · 判断是否为空文件**

```text
pc0   调用 判断文件是否为空  路径/标识=MemberPathIR  →
```

**会话记录管理 · 更新会话过程内容**

```text
pc0   赋值 [assignment.assign]  a=ParamIR  →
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

**场景1 · 2-生成情况判断**

```text
pc0   调用 过程1  →
```

**文件类型 · 读取文本内容**

```text
pc0   调用 读取文本内容  路径/标识=MemberPathIR  →
```

**场景1 · 2-生成初评**

```text
pc0   调用 过程1  →
```

**会话记录管理 · 完成会话记录**

```text
pc0   赋值 [assignment.assign]  a=ParamIR  → pc1
pc1   赋值 [assignment.assign]  a=ConstIR  →
```

**会话记录管理 · 进入会话生成状态**

```text
pc0   赋值 [assignment.assign]  a=ConstIR  →
```

**场景1 · 3-生成并对比候选方案**

```text
pc0   调用 过程1  →
```

**会话记录管理 · 创建会话记录**

```text
pc0   调用 创建一个会话记录  → pc1  [RESULT]
pc1   获取唯一标识 [other.getPkCode]  → pc2
pc2   赋值 [assignment.assign]  a=ParamIR  → pc3
pc3   赋值 [assignment.assign]  a=ConstIR  → pc4
pc4   尾部增加元素 [innerCollectionArray.addTail]  元素=ParamIR  →
```

## 5. 事件接线与默认启动（五维关系 → 因果链路）

| # | 触发条件 | 启动过程 | 成功后置动作 |
|---|---|---|---|
| 1 | 文件类型 创建（默认启动） | 文件初始化 | — |
| 2 | 会话记录管理 创建（默认启动） | 生成会话数据 | WRITE_BACK 会话数据 |
| 3 | 文件类型.路径 发生【值变化(v)】 | 文件初始化 | — |
| 4 | 会话记录.会话状态 发生【值变化(v)】 | 生成会话数据 | WRITE_BACK 会话数据 |
| 5 | 会话记录管理.HN1HfxHFTeWtf2DaAC9 发生【值变化(v)】 | 生成会话数据 | WRITE_BACK 会话数据 |
| 6 | 会话记录.生成过程内容 发生【值变化(v)】 | 生成会话数据 | WRITE_BACK 会话数据 |

### 5.1 因果链路拓扑

```mermaid
flowchart LR
  S0["文件类型 创建"] --> P0["文件初始化"]
  S1["会话记录管理 创建"] --> P1["生成会话数据"]
  E2["文件类型.路径 v"] --> P2["文件初始化"]
  E3["会话记录.会话状态 v"] --> P3["生成会话数据"]
  E4["会话记录管理.HN1HfxHFTeWtf2DaAC9 v"] --> P4["生成会话数据"]
  E5["会话记录.生成过程内容 v"] --> P5["生成会话数据"]
```

## 6. 命名实例对象图（对象实体）

| 实例 | 类型 | 构建方法 |
|---|---|---|
| 作业任务 | 作业任务 | `buildZuoYeTask()` |

## 8. 解析与编译诊断

- [owner:64aV85V3lYBY90GHWLs] 单元格 UOFRT1M8CswfXRnkLza（PROXY 成员代理）不是可解析的操作数，按空值处理
- 写出目标 instance(d914ee3376304d19bba33ebf87b83d3e) 不是可写位置，已跳过
- 过程 生成会话数据 在类型 会话记录管理 上有多条带输出影响的接线：存档续跑统一重挂第一条（after4）的回写钩子，其余接线若回写目标不同需拆分过程定义
- 过程 生成会话数据 在类型 会话记录管理 上有多条带输出影响的接线：存档续跑统一重挂第一条（after5）的回写钩子，其余接线若回写目标不同需拆分过程定义
- 过程 生成会话数据 在类型 会话记录管理 上有多条带输出影响的接线：存档续跑统一重挂第一条（after6）的回写钩子，其余接线若回写目标不同需拆分过程定义
