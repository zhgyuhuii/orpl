# GROMA 模型全局语义导航地图：应急决策推演-关联 (v43)

> 本文件由方圆模型编译器自动生成，供大模型与开发者先读这一份建立全局上下文，再按需进入五层源码。

- **源模型 ID**：`gIh2MQtjW2me1gm9GZi` | **模块编码**：`emergency-deduction` | **根包空间**：`com.groma.models.emergencydeduction`
- **源文件摘要**：`59816416eccec9cebc0e06d0825c0cb976662afb536227a0c31f78fddd92ad2d:6cc16a1e359d64030c5cd65e87dce1b383bdad8ed6fd52f57de99fd8dea833c2`
- **默认步长**：`1000 ms`
- **规模**：对象类型 32，枚举 15，过程定义 92，事件接线 20，默认启动 3，命名实例 41

## 1. 权威运行场景清单

| 场景中文原名 | 场景编码 | 控制器路由 | 沙盒上下文类 |
|---|---|---|---|
| 三站两区间积水与列车运行 | `threeStationTwoSection` | `/api/v1/models/emergency-deduction/scenes/threeStationTwoSection` | `ThreeStationTwoSectionWorldContext` |
| 郑州地铁暴雨内涝应急推演 | `zhengzhouDiTieRainstormNeiLaoYingJiTuiYan` | `/api/v1/models/emergency-deduction/scenes/zhengzhouDiTieRainstormNeiLaoYingJiTuiYan` | `ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanWorldContext` |

## 2. 领域对象与五层符号对照总表

| 中文原名 | 类型编码 | Entity 类 | 只读契约 | VO 类 | Service | 成员数 |
|---|---|---|---|---|---|---|
| 地铁线路（TYPE） | `MetroLine` | `MetroLineEntity` | `MetroLineReadOnly` | `MetroLineVO` | — | 4 |
| 地理路线（TYPE） | `GeoRoute` | `GeoRouteEntity` | `GeoRouteReadOnly` | `GeoRouteVO` | — | 1 |
| 降雨（TYPE） | `Rainfall` | `RainfallEntity` | `RainfallReadOnly` | `RainfallVO` | `IRainfallService` | 0 |
| 水泵调运安排（TYPE） | `ShuiBengDiaoYunAnPai` | `ShuiBengDiaoYunAnPaiEntity` | `ShuiBengDiaoYunAnPaiReadOnly` | `ShuiBengDiaoYunAnPaiVO` | `IShuiBengDiaoYunAnPaiService` | 9 |
| 文件类型（TYPE） | `FileType` | `FileTypeEntity` | `FileTypeReadOnly` | `FileTypeVO` | `IFileTypeService` | 7 |
| 地理区域（TYPE） | `GeoRegion` | `GeoRegionEntity` | `GeoRegionReadOnly` | `GeoRegionVO` | — | 1 |
| 区域（TYPE） | `Area` | `AreaEntity` | `AreaReadOnly` | `AreaVO` | `IAreaService` | 10 |
| 事件（TYPE） | `ShiJian` | `ShiJianEntity` | `ShiJianReadOnly` | `ShiJianVO` | — | 5 |
| 文件服务（TYPE） | `FileService` | `FileServiceEntity` | `FileServiceReadOnly` | `FileServiceVO` | `IFileServiceService` | 0 |
| 方案生成器（TYPE） | `PlanGenerator` | `PlanGeneratorEntity` | `PlanGeneratorReadOnly` | `PlanGeneratorVO` | `IPlanGeneratorService` | 6 |
| 方案执行器（TYPE） | `PlanExecutor` | `PlanExecutorEntity` | `PlanExecutorReadOnly` | `PlanExecutorVO` | `IPlanExecutorService` | 4 |
| 地铁内涝应急推演系统（TYPE） | `DiTieNeiLaoYingJiTuiYanXiTong` | `DiTieNeiLaoYingJiTuiYanXiTongEntity` | `DiTieNeiLaoYingJiTuiYanXiTongReadOnly` | `DiTieNeiLaoYingJiTuiYanXiTongVO` | `IDiTieNeiLaoYingJiTuiYanXiTongService` | 10 |
| 移动水泵（TYPE） | `YiDongShuiBeng` | `YiDongShuiBengEntity` | `YiDongShuiBengReadOnly` | `YiDongShuiBengVO` | — | 4 |
| 列车（TYPE） | `Train` | `TrainEntity` | `TrainReadOnly` | `TrainVO` | `ITrainService` | 10 |
| 地理点位（TYPE） | `GeoPoint` | `GeoPointEntity` | `GeoPointReadOnly` | `GeoPointVO` | — | 3 |
| 地铁区间（TYPE） | `MetroSection` | `MetroSectionEntity` | `MetroSectionReadOnly` | `MetroSectionVO` | `IMetroSectionService` | 13 |
| 车站（TYPE） | `Station` | `StationEntity` | `StationReadOnly` | `StationVO` | `IStationService` | 19 |
| 文件信息（TYPE） | `FileInfo` | `FileInfoEntity` | `FileInfoReadOnly` | `FileInfoVO` | — | 6 |
| 事件墙（TYPE） | `ShiJianQiang` | `ShiJianQiangEntity` | `ShiJianQiangReadOnly` | `ShiJianQiangVO` | `IShiJianQiangService` | 2 |
| 处置方案（TYPE） | `DisposalPlan` | `DisposalPlanEntity` | `DisposalPlanReadOnly` | `DisposalPlanVO` | — | 6 |
| 三站两区间积水与列车运行（SCENE） | `ThreeStationTwoSection` | `ThreeStationTwoSectionEntity` | `ThreeStationTwoSectionReadOnly` | `ThreeStationTwoSectionVO` | `IThreeStationTwoSectionService` | 11 |
| 郑州地铁暴雨内涝应急推演（SCENE） | `ZhengzhouDiTieRainstormNeiLaoYingJiTuiYan` | `ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanEntity` | `ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanReadOnly` | `ZhengzhouDiTieRainstormNeiLaoYingJiTuiYanVO` | — | 1 |
| 线路与列车（ASSOCIATION） | `LineWithTrain` | `LineWithTrainEntity` | `LineWithTrainReadOnly` | `LineWithTrainVO` | — | 6 |
| 区间与车站（ASSOCIATION） | `SectionWithTrain` | `SectionWithTrainEntity` | `SectionWithTrainReadOnly` | `SectionWithTrainVO` | — | 9 |
| 区间与列车（ASSOCIATION） | `SectionWithTrain2` | `SectionWithTrain2Entity` | `SectionWithTrain2ReadOnly` | `SectionWithTrain2VO` | `ISectionWithTrain2Service` | 6 |
| 降雨与区域（ASSOCIATION） | `RainfallAffectedArea` | `RainfallAffectedAreaEntity` | `RainfallAffectedAreaReadOnly` | `RainfallAffectedAreaVO` | — | 7 |
| 区域与车站（ASSOCIATION） | `AreaWithStation` | `AreaWithStationEntity` | `AreaWithStationReadOnly` | `AreaWithStationVO` | — | 4 |
| 车站与移动水泵（ASSOCIATION） | `StationYuYiDongShuiBeng` | `StationYuYiDongShuiBengEntity` | `StationYuYiDongShuiBengReadOnly` | `StationYuYiDongShuiBengVO` | — | 2 |
| 线路与车站（ASSOCIATION） | `LineWithStation` | `LineWithStationEntity` | `LineWithStationReadOnly` | `LineWithStationVO` | — | 5 |
| 车站与列车（ASSOCIATION） | `StationWithParkedTrain` | `StationWithParkedTrainEntity` | `StationWithParkedTrainReadOnly` | `StationWithParkedTrainVO` | `IStationWithParkedTrainService` | 6 |
| 区间与移动水泵（ASSOCIATION） | `SectionYuYiDongShuiBeng` | `SectionYuYiDongShuiBengEntity` | `SectionYuYiDongShuiBengReadOnly` | `SectionYuYiDongShuiBengVO` | — | 2 |
| 线路与区间（ASSOCIATION） | `LineWithSection` | `LineWithSectionEntity` | `LineWithSectionReadOnly` | `LineWithSectionVO` | — | 4 |

### 2.1 成员对照（中文原名 → 英文成员 → 类型 / 单位 / 初始值）

**地铁线路**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 线路名称 | `lineName` | `getLineName()` / `setLineName(v, ctx)` | BASE |  |  |
| 起点里程 | `startMileage` | `getStartMileage()` / `setStartMileage(v, ctx)` | BASE | m | 0 |
| 终点里程 | `endMileage` | `getEndMileage()` / `setEndMileage(v, ctx)` | BASE | m | 10000 |
| 沿里程增大方向 | `alongIncreasingMileage` | `isAlongIncreasingMileage()` / `setAlongIncreasingMileage(v, ctx)` | BASE |  |  |

**地理路线**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 坐标组 | `coordinateGroup` | `getCoordinateGroup()` / `setCoordinateGroup(v, ctx)` | LIST |  |  |

**水泵调运安排**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 调运水泵 | `diaoYunShuiBeng` | `getDiaoYunShuiBeng()` / `setDiaoYunShuiBeng(v, ctx)` | REF |  |  |
| 目标区间 | `targetSection` | `getTargetSection()` / `setTargetSection(v, ctx)` | REF |  |  |
| 目标车站 | `targetStation` | `getTargetStation()` / `setTargetStation(v, ctx)` | REF |  |  |
| 水泵部署车站关联 | `shuiBengBuShuStationRelation` | `getShuiBengBuShuStationRelation()` / `setShuiBengBuShuStationRelation(v, ctx)` | REF |  |  |
| 水泵部署区间关联 | `shuiBengBuShuSectionRelation` | `getShuiBengBuShuSectionRelation()` / `setShuiBengBuShuSectionRelation(v, ctx)` | REF |  |  |
| 车站标识 | `stationIdentifier` | `getStationIdentifier()` / `setStationIdentifier(v, ctx)` | BASE |  |  |
| 区间标识 | `sectionIdentifier` | `getSectionIdentifier()` / `setSectionIdentifier(v, ctx)` | BASE |  |  |
| 全部车站 | `allStation` | `getAllStation()` / `setAllStation(v, ctx)` | LIST |  |  |
| 全部区间 | `allSection` | `getAllSection()` / `setAllSection(v, ctx)` | LIST |  |  |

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

**区域**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 汇水面积 | `catchmentArea` | `getCatchmentArea()` / `setCatchmentArea(v, ctx)` | BASE | m² | 10000 |
| 径流系数 | `runoffCoeff` | `getRunoffCoeff()` / `setRunoffCoeff(v, ctx)` | BASE | 0.8 |  |
| 等效蓄水面积 | `equivalentStorageArea` | `getEquivalentStorageArea()` / `setEquivalentStorageArea(v, ctx)` | BASE | m² | 1000 |
| 地面高程 | `groundElevation` | `getGroundElevation()` / `setGroundElevation(v, ctx)` | BASE | m | 100 |
| 地表排水能力 | `surfaceDrainCapacity` | `getSurfaceDrainCapacity()` / `setSurfaceDrainCapacity(v, ctx)` | BASE | m³/min | 2 |
| 积水量 | `waterVolume` | `getWaterVolume()` / `setWaterVolume(v, ctx)` | BASE | m³ |  |
| 积水深度 | `waterDepth` | `getWaterDepth()` / `setWaterDepth(v, ctx)` | BASE | m |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 位置 | `position` | `getPosition()` / `setPosition(v, ctx)` | REF |  |  |
| 积水状态 | `waterloggingState` | `getWaterloggingState()` / `setWaterloggingState(v, ctx)` | ENUM |  |  |

**事件**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 时间 | `time` | `getTime()` / `setTime(v, ctx)` | BASE |  |  |
| 事件内容 | `shiJianContent` | `getShiJianContent()` / `setShiJianContent(v, ctx)` | BASE |  |  |
| 事件级别 | `shiJianJiBie` | `getShiJianJiBie()` / `setShiJianJiBie(v, ctx)` | REF |  | 普通 |
| 事件图片 | `shiJianTuPian` | `getShiJianTuPian()` / `setShiJianTuPian(v, ctx)` | BASE |  |  |
| 事件链接 | `shiJianLianJie` | `getShiJianLianJie()` / `setShiJianLianJie(v, ctx)` | BASE |  |  |

**方案生成器**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 备选方案列表 | `candidatePlanList` | `getCandidatePlanList()` / `setCandidatePlanList(v, ctx)` | LIST |  |  |
| 降雨 | `rainfall` | `getRainfall()` / `setRainfall(v, ctx)` | REF |  |  |
| 地面积水区 | `surfaceWaterloggingArea` | `getSurfaceWaterloggingArea()` / `setSurfaceWaterloggingArea(v, ctx)` | REF |  |  |
| 挡水墙 | `floodWall` | `getFloodWall()` / `setFloodWall(v, ctx)` | REF |  |  |
| 地铁区间 | `metroSection` | `getMetroSection()` / `setMetroSection(v, ctx)` | REF |  |  |
| 列车 | `train` | `getTrain()` / `setTrain(v, ctx)` | REF |  |  |

**方案执行器**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 在行方案 | `activePlan` | `getActivePlan()` / `setActivePlan(v, ctx)` | REF |  |  |
| 当前方案阶段 | `currentPlanStage` | `getCurrentPlanStage()` / `setCurrentPlanStage(v, ctx)` | ENUM |  | 待下达 |
| 实际下达时刻 | `actualIssueTime` | `getActualIssueTime()` / `setActualIssueTime(v, ctx)` | BASE |  |  |
| 实际生效时刻 | `actualEffectiveTime` | `getActualEffectiveTime()` / `setActualEffectiveTime(v, ctx)` | BASE |  |  |

**地铁内涝应急推演系统**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 金水区降雨 | `jinshuiRainfall` | `getJinshuiRainfall()` / `setJinshuiRainfall(v, ctx)` | REF |  |  |
| 金水区海滩寺站 | `jinshui` | `getJinshui()` / `setJinshui(v, ctx)` | REF |  |  |
| 金水区沙口路站 | `jinshui2` | `getJinshui2()` / `setJinshui2(v, ctx)` | REF |  |  |
| 金水区月季公园站 | `jinshuiYueJiGongYuanZhan` | `getJinshuiYueJiGongYuanZhan()` / `setJinshuiYueJiGongYuanZhan(v, ctx)` | REF |  |  |
| 海滩寺站与海沙区间 | `haitansi` | `getHaitansi()` / `setHaitansi(v, ctx)` | REF |  |  |
| 沙口路站与海沙区间 | `inletFlowSection` | `getInletFlowSection()` / `setInletFlowSection(v, ctx)` | REF |  |  |
| 沙口路站与沙月区间 | `shakouluZhanYuShaYueSection` | `getShakouluZhanYuShaYueSection()` / `setShakouluZhanYuShaYueSection(v, ctx)` | REF |  |  |
| 月季公园站与沙月区间 | `yueJiGongYuanZhanYuShaYueSection` | `getYueJiGongYuanZhanYuShaYueSection()` / `setYueJiGongYuanZhanYuShaYueSection(v, ctx)` | REF |  |  |
| 事件播报 | `shiJianBoBao` | `getShiJianBoBao()` / `setShiJianBoBao(v, ctx)` | REF |  |  |
| 线路与列车 | `lineWithTrain` | `getLineWithTrain()` / `setLineWithTrain(v, ctx)` | REF |  |  |

**移动水泵**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 运行状态 | `runningState` | `getRunningState()` / `setRunningState(v, ctx)` | ENUM |  | 关闭 |
| 调运状态 | `suspensionState` | `getSuspensionState()` / `setSuspensionState(v, ctx)` | ENUM |  | 待命 |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 额定排水能力 | `determineDrain` | `getDetermineDrain()` / `setDetermineDrain(v, ctx)` | BASE | m³/min |  |

**列车**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 当前速度 | `currentSpeed` | `getCurrentSpeed()` / `setCurrentSpeed(v, ctx)` | BASE | m/min | 0 |
| 迫停时刻 | `forcedStopTime` | `getForcedStopTime()` / `setForcedStopTime(v, ctx)` | BASE | s |  |
| 初始位置 | `initialPosition` | `getInitialPosition()` / `setInitialPosition(v, ctx)` | REF |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 列车状态 | `trainState` | `getTrainState()` / `setTrainState(v, ctx)` | ENUM |  | 待进入 |
| 方向 | `direction` | `getDirection()` / `setDirection(v, ctx)` | BASE |  |  |
| 当前位置 | `currentPosition` | `getCurrentPosition()` / `setCurrentPosition(v, ctx)` | REF |  |  |
| 行驶速度 | `travelSpeed` | `getTravelSpeed()` / `setTravelSpeed(v, ctx)` | BASE | m/min |  |
| 当前线路 | `currentLine` | `getCurrentLine()` / `setCurrentLine(v, ctx)` | REF |  |  |
| 是否到达终点站 | `arriveTerminalStation` | `isArriveTerminalStation()` / `setArriveTerminalStation(v, ctx)` | BASE |  | false |

**地理点位**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 经度 | `longitude` | `getLongitude()` / `setLongitude(v, ctx)` | BASE |  |  |
| 纬度 | `latitude` | `getLatitude()` / `setLatitude(v, ctx)` | BASE |  |  |
| 高度 | `height` | `getHeight()` / `setHeight(v, ctx)` | BASE |  |  |

**地铁区间**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 长度 | `length` | `getLength()` / `setLength(v, ctx)` | BASE | m |  |
| 等效储水宽度 | `equivalentStorageWidth` | `getEquivalentStorageWidth()` / `setEquivalentStorageWidth(v, ctx)` | BASE | m | 3 |
| 危险水深 | `dangerDepth` | `getDangerDepth()` / `setDangerDepth(v, ctx)` | BASE | m | 0.1 |
| 迫停水深 | `forcedStopDepth` | `getForcedStopDepth()` / `setForcedStopDepth(v, ctx)` | BASE | m | 0.15 |
| 积水量 | `waterVolume` | `getWaterVolume()` / `setWaterVolume(v, ctx)` | BASE | m³ |  |
| 代表性水深 | `representativeDepth` | `getRepresentativeDepth()` / `setRepresentativeDepth(v, ctx)` | BASE | m |  |
| 是否放行 | `releaseAllowed` | `isReleaseAllowed()` / `setReleaseAllowed(v, ctx)` | BASE |  | true |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 位置 | `position` | `getPosition()` / `setPosition(v, ctx)` | REF |  |  |
| 代表底高程 | `representativeFloorElevation` | `getRepresentativeFloorElevation()` / `setRepresentativeFloorElevation(v, ctx)` | BASE | m |  |
| 积水状态 | `waterloggingState` | `getWaterloggingState()` / `setWaterloggingState(v, ctx)` | ENUM |  |  |
| 区间水泵状态 | `sectionShuiBengState` | `getSectionShuiBengState()` / `setSectionShuiBengState(v, ctx)` | ENUM |  | 关闭 |
| 排水额定能力 | `ratedDrainCapacity` | `getRatedDrainCapacity()` / `setRatedDrainCapacity(v, ctx)` | BASE | m³/min | 20 |

**车站**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 站内积水量 | `stationWaterVolume` | `getStationWaterVolume()` / `setStationWaterVolume(v, ctx)` | BASE | m³ |  |
| 失效超高阈值 | `failureThreshold` | `getFailureThreshold()` / `setFailureThreshold(v, ctx)` | BASE | m | 0.02 |
| 失效持续时间 | `failureDuration` | `getFailureDuration()` / `setFailureDuration(v, ctx)` | BASE | s | 60 |
| 挡水墙顶高程 | `floodWallTopElevation` | `getFloodWallTopElevation()` / `setFloodWallTopElevation(v, ctx)` | BASE | m | 100.3 |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 排水额定能力 | `ratedDrainCapacity` | `getRatedDrainCapacity()` / `setRatedDrainCapacity(v, ctx)` | BASE | m³/min | 30 |
| 站内底高程 | `stationFloorElevation` | `getStationFloorElevation()` / `setStationFloorElevation(v, ctx)` | BASE | m |  |
| 等效蓄水面积 | `equivalentStorageArea` | `getEquivalentStorageArea()` / `setEquivalentStorageArea(v, ctx)` | BASE | m² |  |
| 站内水深 | `stationWaterDepth` | `getStationWaterDepth()` / `setStationWaterDepth(v, ctx)` | BASE | m |  |
| 疏散能力 | `evacuationCapacity` | `getEvacuationCapacity()` / `setEvacuationCapacity(v, ctx)` | BASE | 人/min |  |
| 位置 | `position` | `getPosition()` / `setPosition(v, ctx)` | REF |  |  |
| 积水状态 | `waterloggingState` | `getWaterloggingState()` / `setWaterloggingState(v, ctx)` | ENUM |  | 无积水 |
| 挡水墙状态 | `floodWallState` | `getFloodWallState()` / `setFloodWallState(v, ctx)` | ENUM |  |  |
| 完好时过水宽度 | `intactFlowWidth` | `getIntactFlowWidth()` / `setIntactFlowWidth(v, ctx)` | BASE | m |  |
| 失效后过水宽度 | `failedFlowWidth` | `getFailedFlowWidth()` / `setFailedFlowWidth(v, ctx)` | BASE | m |  |
| 入口底高程 | `inletFloorElevation` | `getInletFloorElevation()` / `setInletFloorElevation(v, ctx)` | BASE | m |  |
| 入口流量系数 | `inletFlowCoeff` | `getInletFlowCoeff()` / `setInletFlowCoeff(v, ctx)` | BASE |  |  |
| 超限累计时间 | `overlimitDuration` | `getOverlimitDuration()` / `setOverlimitDuration(v, ctx)` | BASE | s |  |
| 车站水泵状态 | `stationShuiBengState` | `getStationShuiBengState()` / `setStationShuiBengState(v, ctx)` | ENUM |  | 关闭 |

**文件信息**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 创建时间 | `createTime` | `getCreateTime()` / `setCreateTime(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 哈希值 | `hashValue` | `getHashValue()` / `setHashValue(v, ctx)` | BASE |  |  |
| 大小 | `size` | `getSize()` / `setSize(v, ctx)` | BASE |  |  |
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 修改时间 | `modifyTime` | `getModifyTime()` / `setModifyTime(v, ctx)` | BASE |  |  |

**事件墙**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 事件列表 | `shiJianList` | `getShiJianList()` / `setShiJianList(v, ctx)` | LIST |  |  |
| 事件墙信息 | `shiJianQiangInfo` | `getShiJianQiangInfo()` / `setShiJianQiangInfo(v, ctx)` | BASE |  |  |

**处置方案**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 方案编号 | `planCode` | `getPlanCode()` / `setPlanCode(v, ctx)` | BASE |  |  |
| 方案名称 | `planName` | `getPlanName()` / `setPlanName(v, ctx)` | BASE |  |  |
| 关联列车 | `associatedTrain` | `getAssociatedTrain()` / `setAssociatedTrain(v, ctx)` | REF |  |  |
| 列车通过所需时间 | `trainPassTime` | `getTrainPassTime()` / `setTrainPassTime(v, ctx)` | BASE |  |  |
| 停运下达时刻 | `suspensionIssueTime` | `getSuspensionIssueTime()` / `setSuspensionIssueTime(v, ctx)` | BASE |  |  |
| 停止放行时刻 | `releaseStopTime` | `getReleaseStopTime()` / `setReleaseStopTime(v, ctx)` | BASE |  |  |

**三站两区间积水与列车运行**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 金水区降雨 | `jinshuiRainfall` | `getJinshuiRainfall()` / `setJinshuiRainfall(v, ctx)` | REF |  |  |
| 金水区海滩寺站 | `jinshui` | `getJinshui()` / `setJinshui(v, ctx)` | REF |  |  |
| 海滩寺站与海沙区间 | `haitansi` | `getHaitansi()` / `setHaitansi(v, ctx)` | REF |  |  |
| 金水区沙口路站 | `jinshui2` | `getJinshui2()` / `setJinshui2(v, ctx)` | REF |  |  |
| 金水区月季公园站 | `jinshuiYueJiGongYuanZhan` | `getJinshuiYueJiGongYuanZhan()` / `setJinshuiYueJiGongYuanZhan(v, ctx)` | REF |  |  |
| 沙口路站与海沙区间 | `inletFlowSection` | `getInletFlowSection()` / `setInletFlowSection(v, ctx)` | REF |  |  |
| 沙口路站与沙月区间 | `shakouluZhanYuShaYueSection` | `getShakouluZhanYuShaYueSection()` / `setShakouluZhanYuShaYueSection(v, ctx)` | REF |  |  |
| 月季公园站与沙月区间 | `yueJiGongYuanZhanYuShaYueSection` | `getYueJiGongYuanZhanYuShaYueSection()` / `setYueJiGongYuanZhanYuShaYueSection(v, ctx)` | REF |  |  |
| 线路与列车 | `lineWithTrain` | `getLineWithTrain()` / `setLineWithTrain(v, ctx)` | REF |  |  |
| 水泵调运安排 | `shuiBengDiaoYunAnPai` | `getShuiBengDiaoYunAnPai()` / `setShuiBengDiaoYunAnPai(v, ctx)` | REF |  |  |
| 事件播报 | `shiJianBoBao` | `getShiJianBoBao()` / `setShiJianBoBao(v, ctx)` | REF |  |  |

**郑州地铁暴雨内涝应急推演**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 郑州地铁5号线三站两区间 | `zhengzhouDiTie5LineThreeStationTwoSection` | `getZhengzhouDiTie5LineThreeStationTwoSection()` / `setZhengzhouDiTie5LineThreeStationTwoSection(v, ctx)` | REF |  |  |

**线路与列车**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 地铁线路 | `metroLine` | `getMetroLine()` / `setMetroLine(v, ctx)` | REF |  |  |
| 列车 | `train` | `getTrain()` / `setTrain(v, ctx)` | REF |  |  |
| 当前停靠关联 | `currentParkedRelation` | `getCurrentParkedRelation()` / `setCurrentParkedRelation(v, ctx)` | REF |  |  |
| 当前线路里程 | `currentLineMileage` | `getCurrentLineMileage()` / `setCurrentLineMileage(v, ctx)` | BASE |  |  |
| 当前行驶关联 | `currentRunningRelation` | `getCurrentRunningRelation()` / `setCurrentRunningRelation(v, ctx)` | REF |  |  |
| 是否到达终点站 | `arriveTerminalStation` | `isArriveTerminalStation()` / `setArriveTerminalStation(v, ctx)` | BASE |  | false |

**区间与车站**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 区间 | `section` | `getSection()` / `setSection(v, ctx)` | REF |  |  |
| 车站 | `station` | `getStation()` / `setStation(v, ctx)` | REF |  |  |
| 区间相对车站的位置 | `sectionXiangDuiStationDePosition` | `getSectionXiangDuiStationDePosition()` / `setSectionXiangDuiStationDePosition(v, ctx)` | ENUM |  |  |
| 车站相对区间的位置 | `stationXiangDuiSectionDePosition` | `getStationXiangDuiSectionDePosition()` / `setStationXiangDuiSectionDePosition(v, ctx)` | ENUM |  |  |
| 本步过水量 | `stepFlowVolume` | `getStepFlowVolume()` / `setStepFlowVolume(v, ctx)` | BASE | m³ |  |
| 连接处底高程 | `junctionFloorElevation` | `getJunctionFloorElevation()` / `setJunctionFloorElevation(v, ctx)` | BASE | m |  |
| 有效过水宽度 | `effectiveFlowWidth` | `getEffectiveFlowWidth()` / `setEffectiveFlowWidth(v, ctx)` | BASE | m |  |
| 当前过水流量 | `currentFlowRate` | `getCurrentFlowRate()` / `setCurrentFlowRate(v, ctx)` | BASE | m³/min |  |
| 水流系数 | `flowCoeff` | `getFlowCoeff()` / `setFlowCoeff(v, ctx)` | BASE |  |  |

**区间与列车**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 地铁区间 | `metroSection` | `getMetroSection()` / `setMetroSection(v, ctx)` | REF |  |  |
| 列车 | `train` | `getTrain()` / `setTrain(v, ctx)` | REF |  |  |
| 出发车站 | `departureStation` | `getDepartureStation()` / `setDepartureStation(v, ctx)` | REF |  |  |
| 目标车站 | `targetStation` | `getTargetStation()` / `setTargetStation(v, ctx)` | REF |  |  |
| 已行驶距离 | `travelledDistance` | `getTravelledDistance()` / `setTravelledDistance(v, ctx)` | BASE |  | 0 |
| 是否到达目标车站 | `arrivedTargetStation` | `isArrivedTargetStation()` / `setArrivedTargetStation(v, ctx)` | BASE |  | false |

**降雨与区域**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 降雨 | `rainfall` | `getRainfall()` / `setRainfall(v, ctx)` | REF |  |  |
| 区域 | `area` | `getArea()` / `setArea(v, ctx)` | REF |  |  |
| 雨量序列 | `rainfallSeries` | `getRainfallSeries()` / `setRainfallSeries(v, ctx)` | MAP |  |  |
| 累计雨量 | `cumulativeRainfall` | `getCumulativeRainfall()` / `setCumulativeRainfall(v, ctx)` | BASE | mm |  |
| 当前雨强 | `currentRainIntensity` | `getCurrentRainIntensity()` / `setCurrentRainIntensity(v, ctx)` | BASE | mm/min |  |
| 当前汇水流量 | `currentCatchmentFlow` | `getCurrentCatchmentFlow()` / `setCurrentCatchmentFlow(v, ctx)` | BASE | m³/s |  |
| 本步进汇水量 | `stepCatchmentVolume` | `getStepCatchmentVolume()` / `setStepCatchmentVolume(v, ctx)` | BASE | m³ |  |

**区域与车站**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 区域 | `area` | `getArea()` / `setArea(v, ctx)` | REF |  |  |
| 车站 | `station` | `getStation()` / `setStation(v, ctx)` | REF |  |  |
| 本步过水量 | `stepFlowVolume` | `getStepFlowVolume()` / `setStepFlowVolume(v, ctx)` | BASE | m³ |  |
| 当前过水流量 | `currentFlowRate` | `getCurrentFlowRate()` / `setCurrentFlowRate(v, ctx)` | BASE | m³/min |  |

**车站与移动水泵**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 车站 | `station` | `getStation()` / `setStation(v, ctx)` | REF |  |  |
| 移动水泵 | `yiDongShuiBeng` | `getYiDongShuiBeng()` / `setYiDongShuiBeng(v, ctx)` | REF |  |  |

**线路与车站**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 地铁线路 | `metroLine` | `getMetroLine()` / `setMetroLine(v, ctx)` | REF |  |  |
| 车站 | `station` | `getStation()` / `setStation(v, ctx)` | REF |  |  |
| 线路里程 | `lineMileage` | `getLineMileage()` / `setLineMileage(v, ctx)` | BASE | m |  |
| 站点序号 | `stationLevel` | `getStationLevel()` / `setStationLevel(v, ctx)` | BASE |  |  |
| 站点角色 | `zhanDianJiaoSe` | `getZhanDianJiaoSe()` / `setZhanDianJiaoSe(v, ctx)` | ENUM |  | 中间站 |

**车站与列车**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 车站 | `station` | `getStation()` / `setStation(v, ctx)` | REF |  |  |
| 列车 | `train` | `getTrain()` / `setTrain(v, ctx)` | REF |  |  |
| 离站是否允许 | `departureAllowed` | `isDepartureAllowed()` / `setDepartureAllowed(v, ctx)` | BASE |  | false |
| 规定停站时长 | `prescribedStopDuration` | `getPrescribedStopDuration()` / `setPrescribedStopDuration(v, ctx)` | BASE | s | 30 |
| 实际到站时刻 | `actualArrivalTime` | `getActualArrivalTime()` / `setActualArrivalTime(v, ctx)` | BASE |  |  |
| 实际离站时刻 | `actualDepartureTime` | `getActualDepartureTime()` / `setActualDepartureTime(v, ctx)` | BASE |  |  |

**区间与移动水泵**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 地铁区间 | `metroSection` | `getMetroSection()` / `setMetroSection(v, ctx)` | REF |  |  |
| 移动水泵 | `yiDongShuiBeng` | `getYiDongShuiBeng()` / `setYiDongShuiBeng(v, ctx)` | REF |  |  |

**线路与区间**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 地铁线路 | `metroLine` | `getMetroLine()` / `setMetroLine(v, ctx)` | REF |  |  |
| 地铁区间 | `metroSection` | `getMetroSection()` / `setMetroSection(v, ctx)` | REF |  |  |
| 区间起点里程 | `sectionStartMileage` | `getSectionStartMileage()` / `setSectionStartMileage(v, ctx)` | BASE | m |  |
| 区间终点里程 | `sectionEndMileage` | `getSectionEndMileage()` / `setSectionEndMileage(v, ctx)` | BASE | m |  |

## 3. 枚举状态表

| 枚举 | 状态（画布顺序） | 初始状态 |
|---|---|---|
| 乘客状态（`PassengerStateEnum`） | 正常 `NORMAL` / 受困 `TRAPPED` / 疏散中 `EVACUATING` / 已安全 `SAFE` | 正常 |
| 事件级别（`ShiJianJiBieEnum`） | 普通 `PU_TONG` / 关键 `GUAN_KEY` | 普通 |
| 疏散状态（`EvacuationStateEnum`） | 待疏散 `PENDING_EVACUATION` / 疏散中 `EVACUATING` / 已完成 `COMPLETED` | 待疏散 |
| 积水状态（`WaterloggingStateEnum`） | 无积水 `NO_WATERLOGGING` / 积水 `WATERLOGGING` | 无积水 |
| 停靠状态（`DockingStateEnum`） | 未开始 `NOT_STARTED` / 停靠中 `DOCKING` / 已结束 `FINISHED` | 未开始 |
| 水泵调运状态（`ShuiBengDiaoYunStateEnum`） | 待命 `DAI_MING` / 调运中 `DIAO_YUN_ZHONG` / 已到位 `ALREADY_DAO_WEI` | 待命 |
| 水泵运行状态（`ShuiBengRunningStateEnum`） | 关闭 `GUAN_BI` / 开启 `KAI_QI` | 关闭 |
| 任务状态（`TaskStateEnum`） | 待下达 `PENDING_ISSUE` / 执行中 `EXECUTING` / 已完成 `COMPLETED` | 待下达 |
| 列车状态（`TrainStateEnum`） | 停站 `STOPPED_AT_STATION` / 行驶 `RUN` / 迫停 `FORCED_STOP` / 待进入 `PENDING_ENTRY` | 待进入 |
| 区间相对车站的位置（`SectionXiangDuiStationDePositionEnum`） | 里程增大侧 `MILEAGE_INCREASE_CE` / 里程减小侧 `MILEAGE_DECREASE_CE` | 里程增大侧 |
| 通行状态（`PassingStateEnum`） | 待进入 `PENDING_ENTRY` / 通行中 `PASSING` / 已完成 `COMPLETED` / 已取消 `CANCELLED` | 待进入 |
| 预警等级（`WarningLevelEnum`） | 蓝 `BLUE` / 黄 `YELLOW` / 橙 `ORANGE` / 红 `RED` | 蓝 |
| 站点角色（`ZhanDianJiaoSeEnum`） | 始发站 `ORIGIN_STATION` / 终点站 `TERMINAL_STATION` / 中间站 `INTERMEDIATE_STATION` / 既是始发又是终点站 `JI_SHI_SHI_FA_YOU_SHI_TERMINAL_STATION` | 中间站 |
| 挡水墙状态（`FloodWallStateEnum`） | 完好 `INTACT` / 失效 `FAILED` | 完好 |
| 车站相对区间的位置（`StationXiangDuiSectionDePositionEnum`） | 小里程端 `XIAO_MILEAGE_DUAN` / 大里程端 `DA_MILEAGE_DUAN` | 小里程端 |

## 4. 过程契约摘要（入参 / 出参 / 耗时 / 节点数）

| 宿主 | 过程中文原名 | 状态机类 | 耗时 | 入参 | 出参 | 节点数 |
|---|---|---|---|---|---|---|
| 车站 | 积水变化 | `StationWaterloggingChangeProcessTask` | 瞬时 | 水量变化值:double | — | 6 |
| 文件类型 | 判断文件是否存在 | `FileTypeFileExistsProcessTask` | 瞬时 | — | 是否存在:boolean | 1 |
| 三站两区间积水与列车运行 | 列车进入线路 | `ThreeStationTwoTrainProcessTask` | 瞬时 | — | 线路与列车:com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity | 3 |
| 列车 | 停站 | `TrainStoppedAtStationProcessTask` | 耗时 | 当前停靠关联:com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity | — | 10 |
| 独立过程 | 确定连接处过水情况 | `DetermineJunctionFlowProcessTask` | 瞬时 | 过水控制高程:double，过水宽度:double，第一侧水面高程:double，第一侧积水量:double，第二侧积水量:double，第二侧水面高程:double，本步秒数:long，流量系数:double | 当前过水流量:double，第一侧流向第二侧:boolean，本步过水量:double | 20 |
| 地铁区间 | 积水变化 | `MetroSectionWaterloggingChangeProcessTask` | 瞬时 | 水量变化:double | — | 3 |
| 列车 | 进站 | `TrainEnterStationProcessTask` | 瞬时 | — | — | 1 |
| 列车 | 迫停 | `TrainForcedStopProcessTask` | 瞬时 | — | — | 1 |
| 水泵调运安排 | 选择目标车站 | `ShuiBengDiaoYunAnPaiXuanZeTargetStationProcessTask` | 瞬时 | — | — | 3 |
| 文件类型 | 判断是否为空文件 | `FileTypeIsEmptyFileProcessTask` | 瞬时 | — | 是否为空:boolean | 1 |
| 水泵调运安排 | 调运水泵至区间 | `ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask` | 耗时 | — | — | 7 |
| 车站 | 车站事件墙播报 | `StationStationShiJianQiangBoBaoProcessTask` | 瞬时 | — | — | 1 |
| 列车 | 整理停站结束播报内容 | `TrainZhengLiStoppedAtStationEndBoBaoContentProcessTask` | 瞬时 | 车站名称:java.lang.String | 播报正文:java.lang.String | 2 |
| 区间与列车 | 积水迫停检查 | `SectionWithTrainProcessTask` | 耗时 | — | — | 2 |
| 独立过程 | 积水状态播报 | `WaterloggingStateBoBaoProcessTask` | 瞬时 | 名称:java.lang.String，积水状态:com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum | — | 2 |
| 独立过程 | 列车进入线路 | `TrainPassTimeProcessTask` | 瞬时 | 列车:com.groma.models.emergencydeduction.model.entity.api.TrainReadOnly，线路:com.groma.models.emergencydeduction.model.entity.api.MetroLineReadOnly，当前停靠关联:com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly，进入线路里程:double | 运行关联:com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity | 8 |
| 车站 | 车站排水 | `StationStationDrainProcessTask` | 耗时 | 排水能力:double | — | 10 |
| 三站两区间积水与列车运行 | 播报内容整理 | `ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiProcessTask` | 瞬时 | 列车名称:java.lang.String，线路名称:java.lang.String，车站名称:java.lang.String | 正文:java.lang.String | 2 |
| 车站与列车 | 扣车 | `StationYuTrainKouCheProcessTask` | 瞬时 | — | — | 1 |
| 降雨 | 获取雨量序列 | `RainfallGetRainfallSeriesProcessTask` | 瞬时 | 雨量序列新:java.util.Map<java.lang.Long, java.lang.Double>，原雨量序列:java.util.Map<java.lang.Long, java.lang.Double> | — | 3 |
| 车站 | 区域与站内水流交换 | `StationAreaStationFlowExchangeProcessTask` | 耗时 | 区域:com.groma.models.emergencydeduction.model.entity.AreaEntity | 当前过水流量:double，本步过水量:double | 6 |
| 车站 | 水流交换间隔 | `StationFlowExchangeIntervalProcessTask` | 耗时 | — | 本步时长:long | 3 |
| 列车 | 确定下一站 | `TrainPassTimeProcessTask2` | 瞬时 | 当前停靠关系:com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly | 目标车站:com.groma.models.emergencydeduction.model.entity.StationEntity | 8 |
| 三站两区间积水与列车运行 | 整理到达终点站播报内容 | `ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentProcessTask` | 瞬时 | 列车名:java.lang.String，线路名:java.lang.String，车站名:java.lang.String | 内容:java.lang.String | 2 |
| 列车 | 发车准备 | `TrainFaCheZhunBeiProcessTask` | 瞬时 | 当前停靠关联:com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly | 是否到达终点站:boolean，本次是否到达终点站:boolean | 7 |
| 三站两区间积水与列车运行 | 列车折返 | `ThreeStationTwoTrainProcessTask2` | 瞬时 | 当前运行关联:com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity | 当前运行关联:com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity | 9 |
| 文件类型 | 文件初始化 | `FileTypeFileInitProcessTask` | 瞬时 | — | — | 7 |
| 车站 | 挡水墙承受水压 | `StationFloodWallBearPressureProcessTask` | 瞬时 | 本步秒数:long，区域水面高程:double | — | 9 |
| 三站两区间积水与列车运行 | 整理折返播报内容 | `ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentProcessTask` | 瞬时 | 列车名:java.lang.String，线路名:java.lang.String | 内容:java.lang.String | 1 |
| 地铁区间 | 车站水流入区间 | `MetroSectionStationFlowIntoSectionProcessTask` | 瞬时 | 车站:com.groma.models.emergencydeduction.model.entity.StationEntity，本步过水量:double | — | 3 |
| 文件类型 | 读取文本内容 | `FileTypeReadTextContentProcessTask` | 瞬时 | — | 文件内容:java.lang.String | 1 |
| 车站 | 站内水回流地面 | `StationStationFlowBackSurfaceProcessTask` | 瞬时 | 区域:com.groma.models.emergencydeduction.model.entity.AreaEntity，本步过水量:double | — | 3 |
| 车站 | 入口过水 | `StationInletFlowProcessTask` | 瞬时 | 区域水面高程:double，本步秒数:long，站内水面高程:double，区域积水量:double | 向站内流入:boolean，当前过水流量:double，本步过水量:double | 6 |
| 车站与列车 | 放行 | `StationWithPassengerGroupProcessTask` | 瞬时 | — | — | 1 |
| 列车 | 确定行驶区间 | `TrainTwoPassengerFlowProcessTask` | 瞬时 | 出发车站:com.groma.models.emergencydeduction.model.entity.api.StationReadOnly，目标车站:com.groma.models.emergencydeduction.model.entity.api.StationReadOnly | 行驶区间:com.groma.models.emergencydeduction.model.entity.MetroSectionEntity | 12 |
| 列车 | 到达站点 | `TrainWithPassengerFlowProcessTask` | 瞬时 | 当前行驶关系:com.groma.models.emergencydeduction.model.entity.api.SectionWithTrain2ReadOnly | 当前停靠关系:com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity | 7 |
| 列车 | 沿区间前进 | `TrainAdvanceAlongSectionProcessTask` | 瞬时 | 地铁区间:com.groma.models.emergencydeduction.model.entity.api.MetroSectionReadOnly，目标车站:com.groma.models.emergencydeduction.model.entity.api.StationReadOnly，行驶间隔:double，已行驶距离:double，是否沿里程增大方向:boolean，当前线路里程:double | 已行驶距离:double，当前线路里程:double | 15 |
| 列车 | 进入区间 | `TrainTwoSectionProcessTask` | 瞬时 | 当前停靠关系:com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly | 当前行驶关系:com.groma.models.emergencydeduction.model.entity.SectionWithTrain2Entity | 8 |
| 列车 | 整理离站播报内容 | `TrainZhengLiDepartBoBaoContentProcessTask` | 瞬时 | 车站名:java.lang.String | 播报内容:java.lang.String | 1 |
| 列车 | 区间行驶 | `TrainSectionRunProcessTask` | 耗时 | 当前行驶关联:com.groma.models.emergencydeduction.model.entity.SectionWithTrain2Entity，当前线路里程:double，是否沿里程增大方向:boolean | 当前线路里程:double | 9 |
| 方案生成器 | 计算处置时间 | `PlanGeneratorComputeDisposalTimeProcessTask` | 瞬时 | — | — | 5 |
| 降雨 | 降雨 | `RainfallRainfallProcessTask` | 耗时 | 雨量序列:java.util.Map<java.lang.Long, java.lang.Double> | 当前雨强:double，累计雨量:double | 5 |
| 车站 | 地面水流入车站 | `StationSurfaceFlowIntoStationProcessTask` | 瞬时 | 区域:com.groma.models.emergencydeduction.model.entity.AreaEntity，本步过水量:double | — | 3 |
| 地铁内涝应急推演系统 | 播报内容整理 | `DiTieNeiLaoYingJiTuiYanXiTongBoBaoContentZhengLiProcessTask` | 瞬时 | 列车名称:java.lang.String，线路名称:java.lang.String，车站名称:java.lang.String | 正文:java.lang.String | 2 |
| 地铁内涝应急推演系统 | 整理到达终点站播报内容 | `DiTieNeiLaoYingJiTuiYanXiTongZhengLiArriveTerminalStationBoBaoContentProcessTask` | 瞬时 | 列车名:java.lang.String，线路名:java.lang.String，车站名:java.lang.String | 内容:java.lang.String | 1 |
| 地铁区间 | 水流交换间隔 | `MetroSectionFlowExchangeIntervalProcessTask` | 耗时 | — | 本步秒数:long | 3 |
| 列车 | 整理到达车站播报内容 | `TrainZhengLiArriveStationBoBaoContentProcessTask` | 瞬时 | 车站名:java.lang.String | 播报内容:java.lang.String | 1 |
| 水泵调运安排 | 选择目标区间 | `ShuiBengDiaoYunAnPaiXuanZeTargetSectionProcessTask` | 瞬时 | — | — | 2 |
| 地铁区间 | 车站与区间水流交换 | `MetroSectionStationSectionFlowExchangeProcessTask` | 耗时 | 水流系数:double，连接处底高程:double，端点车站:com.groma.models.emergencydeduction.model.entity.StationEntity，有效过水宽度:double | 本步过水量:double，当前过水流量:double | 5 |
| 独立过程 | 确定两端水位 | `DetermineBothWaterLevelsProcessTask` | 瞬时 | 第一侧底高程:double，第一侧水深:double，第二侧底高程:double，第二侧水深:double | 第一侧水面高程:double，第二侧水面高程:double | 2 |
| 独立过程 | 关键事件记录 | `GuanKeyShiJianRecordProcessTask` | 瞬时 | 事件内容:java.lang.String，事件级别:com.groma.models.emergencydeduction.model.enums.ShiJianJiBieEnum | — | 5 |
| 地铁区间 | 区间水回流车站 | `MetroSectionSectionFlowBackStationProcessTask` | 瞬时 | 车站:com.groma.models.emergencydeduction.model.entity.StationEntity，本步过水量:double | — | 3 |
| 区域 | 降雨汇水 | `AreaRainfallCatchmentProcessTask` | 耗时 | 当前雨强:double | 当前汇水流量:double，本步汇水量:double | 11 |
| 区域 | 地表排水 | `AreaSurfaceDrainProcessTask` | 耗时 | — | — | 8 |
| 地铁内涝应急推演系统 | 列车进入线路 | `DiTieNeiLaoYingJiTuiYanXiTongTrainJinRuLineProcessTask` | 瞬时 | — | 线路与列车:com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity | 3 |
| 独立过程 | 获取本步时长 | `GetStepDurationProcessTask` | 耗时 | — | 本步秒数:long | 3 |
| 区域 | 积水变化 | `AreaWaterloggingChangeProcessTask` | 瞬时 | 水量变化值:double | — | 7 |
| 列车 | 离站 | `TrainDepartProcessTask` | 瞬时 | 当前停靠关联:com.groma.models.emergencydeduction.model.entity.StationWithParkedTrainEntity | — | 4 |
| 独立过程 | 查找下一站 | `FindAheadStationProcessTask` | 瞬时 | — | 是否找到:boolean | 15 |
| 列车 | 整理开始停站播报内容 | `TrainZhengLiStartStoppedAtStationBoBaoContentProcessTask` | 瞬时 | 停靠关联:com.groma.models.emergencydeduction.model.entity.api.StationWithParkedTrainReadOnly | 播报正文:java.lang.String | 3 |
| 地铁区间 | 水深变化 | `MetroSectionWaterDepthChangeProcessTask` | 瞬时 | — | — | 8 |
| 独立过程 | 水泵状态变化 | `ShuiBengStateChangeProcessTask` | 瞬时 | 名称:java.lang.String，水泵运行状态:com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum | — | 1 |
| 水泵调运安排 | 调运水泵至车站 | `ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiStationProcessTask` | 耗时 | — | — | 7 |
| 地铁内涝应急推演系统 | 列车折返 | `DiTieNeiLaoYingJiTuiYanXiTongTrainReturnBackProcessTask` | 瞬时 | 当前运行关联:com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity | 当前运行关联:com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity | 6 |
| 地铁区间 | 区间排水 | `MetroSectionSectionDrainProcessTask` | 耗时 | 排水能力:double | — | 8 |
| 方案执行器 | 执行方案 | `PlanExecutorExecutePlanProcessTask` | 瞬时 | — | — | 0 |
| 车站 | 车站无积水 | `StationStationNoWaterloggingProcessTask` | 瞬时 | — | — | 0 |
| 地铁区间 | 区间积水 | `MetroSectionSectionWaterloggingProcessTask` | 瞬时 | — | — | 0 |
| 水泵调运安排 | 经历调运耗时 | `ShuiBengDiaoYunAnPaiExperienceDiaoYunHaoShiProcessTask` | 瞬时 | — | — | 0 |
| 列车 | 生成停靠关联 | `TrainGenerateDockingRelationProcessTask` | 瞬时 | — | — | 0 |
| 独立过程 | 创建新事件 | `CreateNewShiJianProcessTask` | 瞬时 | — | — | 0 |
| 三站两区间积水与列车运行 | 列车迫停 | `ThreeStationFlowTrainProcessTask` | 瞬时 | — | — | 0 |
| 区域 | 转换为积水状态 | `AreaToWaterloggedStateProcessTask` | 瞬时 | — | — | 0 |
| 文件服务 | 读取文本内容 | `FileServiceReadTextContentProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，文件内容:java.lang.String | 0 |
| 三站两区间积水与列车运行 | 列车行驶 | `ThreeStationTwoTrainProcessTask3` | 瞬时 | — | — | 0 |
| 独立过程 | 创建运行关联 | `CreateRunningRelationProcessTask` | 瞬时 | — | — | 0 |
| 地铁区间 | 区间无积水 | `MetroSectionSectionNoWaterloggingProcessTask` | 瞬时 | — | — | 0 |
| 降雨 | 过程1 | `RainfallProcedure1ProcessTask` | 瞬时 | 文本1:java.util.Map<java.lang.Long, java.lang.Double> | — | 0 |
| 列车 | 生成关联 | `TrainGenerateRelationProcessTask` | 瞬时 | — | — | 0 |
| 文件服务 | 判断文件是否为空 | `FileServiceIsFileEmptyProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，是否为空:boolean | 0 |
| 文件服务 | 文件初始化 | `FileServiceFileInitProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，文件信息:com.groma.models.emergencydeduction.model.entity.FileInfoEntity，错误信息:java.lang.String | 0 |
| 文件服务 | 逐行读取文件内容 | `FileServiceReadFileLineByLineProcessTask` | 耗时 | 路径/标识:java.lang.String | 批次号:long，文件内容:java.lang.String | 0 |
| 区域 | 转换为无积水状态 | `AreaToNoWaterloggingStateProcessTask` | 瞬时 | — | — | 0 |
| 独立过程 | 过程成员1 | `ProcedureMember1ProcessTask` | 瞬时 | — | — | 0 |
| 事件墙 | 转换JSON | `ShiJianQiangZhuanHuanJsonProcessTask` | 瞬时 | 事件列表:java.util.List<com.groma.models.emergencydeduction.model.entity.ShiJianEntity> | 文本:java.lang.String | 0 |
| 地铁内涝应急推演系统 | 列车行驶 | `DiTieNeiLaoYingJiTuiYanXiTongTrainRunProcessTask` | 瞬时 | — | — | 0 |
| 车站 | 车站有积水 | `StationStationHasWaterloggingProcessTask` | 瞬时 | — | — | 0 |
| 车站 | 挡水墙失效 | `StationFloodWallFailureProcessTask` | 瞬时 | — | — | 0 |
| 地铁内涝应急推演系统 | 列车迫停 | `DiTieNeiLaoYingJiTuiYanXiTongTrainForcedStopProcessTask` | 瞬时 | — | — | 0 |
| 水泵调运安排 | 经历调运耗时 | `ShuiBengDiaoYunAnPaiExperienceDiaoYunHaoShiProcessTask2` | 瞬时 | — | — | 0 |
| 文件服务 | 判断文件是否存在 | `FileServiceFileExistsProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否存在:boolean，是否成功:boolean | 0 |
| 方案生成器 | 形成备选响应方案 | `PlanGeneratorFormCandidateResponsePlanProcessTask` | 瞬时 | — | — | 0 |

### 4.1 过程体节点表（pc → 工具 / 子过程 → 后继）

**车站 · 积水变化**

```text
pc0   加 [arithmetic.add]  a=MemberPathIR  b=ParamIR  → pc1
pc1   取大 [arithmetic.max]  a=NodeOutputIR  b=ConstIR  → pc2
pc2   除 [arithmetic.divide]  a=MemberPathIR  b=MemberPathIR  → pc3
pc3   大于 [compare.gt]  a=MemberPathIR  b=ConstIR  → pc4? pc5?
pc4   调用 车站有积水  →  [OUT_CHANGE 积水]
pc5   调用 车站无积水  →  [OUT_CHANGE 无积水]
```

**文件类型 · 判断文件是否存在**

```text
pc0   调用 判断文件是否存在  路径/标识=MemberPathIR  →
```

**三站两区间积水与列车运行 · 列车进入线路**

```text
pc0   调用 列车进入线路  当前停靠关联=NamedInstanceIR  线路=NamedInstanceIR  进入线路里程=LocalIR  列车=NamedInstanceIR  → pc1
pc1   调用 播报内容整理  列车名称=MemberPathIR  线路名称=MemberPathIR  车站名称=MemberPathIR  → pc2
pc2   调用 关键事件记录  事件内容=NodeOutputIR  事件级别=LocalIR  →
```

**列车 · 停站**

```text
pc0   调用 整理开始停站播报内容  停靠关联=ParamIR  → pc1
pc1   调用 关键事件记录  事件内容=NodeOutputIR  事件级别=LocalIR  → pc2
pc2   赋值 [assignment.assign]  a=MemberPathIR  → pc3
pc3   赋值 [assignment.assign]  a=MemberPathIR  → pc4
pc4   赋值 [assignment.assign]  a=BuiltinIR  → pc5
pc5   大于 [compare.gt]  a=MemberPathIR  b=LocalIR  → pc6? pc7?
pc6   赋值 [assignment.assign]  a=LocalIR  → pc8
pc7   递增 [automatic.inc]  a=LocalIR  → pc5
pc8   调用 整理停站结束播报内容  车站名称=MemberPathIR  → pc9
pc9   调用 关键事件记录  事件级别=LocalIR  事件内容=NodeOutputIR  →
```

**确定连接处过水情况**

```text
pc0   大于 [compare.gt]  a=ParamIR  b=ParamIR  → pc1? pc2?
pc1   赋值 [assignment.assign]  a=ParamIR  → pc3
pc2   赋值 [assignment.assign]  a=ParamIR  → pc4
pc3   赋值 [assignment.assign]  a=ParamIR  → pc5
pc4   赋值 [assignment.assign]  a=ParamIR  → pc6
pc5   赋值 [assignment.assign]  a=ParamIR  → pc7
pc6   赋值 [assignment.assign]  a=ParamIR  → pc8
pc7   赋值 [assignment.assign]  a=LocalIR  → pc9
pc8   赋值 [assignment.assign]  a=LocalIR  → pc9
pc9   取大 [arithmetic.max]  a=LocalIR  b=ParamIR  → pc10
pc10  减 [arithmetic.minus]  a=LocalIR  b=NodeOutputIR  → pc11
pc11  取大 [arithmetic.max]  a=NodeOutputIR  b=ConstIR  → pc12
pc12  乘 [arithmetic.multiply]  a=ParamIR  b=ParamIR  → pc13
pc13  乘 [arithmetic.multiply]  a=NodeOutputIR  b=ConstIR  → pc14
pc14  取a的b次幂 [arithmetic.power] [时间有关]  a=LocalIR  b=ConstIR  → pc15
pc15  乘 [arithmetic.multiply]  a=NodeOutputIR  b=NodeOutputIR  → pc16
pc16  乘 [arithmetic.multiply]  a=LocalIR  b=ParamIR  → pc17
pc17  取小 [arithmetic.min]  a=NodeOutputIR  b=LocalIR  → pc18
pc18  除 [arithmetic.divide]  a=ParamIR  b=ParamIR  → pc19
pc19  乘 [arithmetic.multiply]  a=ConstIR  b=NodeOutputIR  →
```

**地铁区间 · 积水变化**

```text
pc0   加 [arithmetic.add]  a=MemberPathIR  b=ParamIR  → pc1
pc1   取大 [arithmetic.max]  a=NodeOutputIR  b=ConstIR  → pc2
pc2   调用 水深变化  →
```

**列车 · 进站**

```text
pc0   清空 [assignment.clear]  a=MemberPathIR  →  [OUT_CHANGE 停站]
```

**列车 · 迫停**

```text
pc0   清空 [assignment.clear]  →
```

**水泵调运安排 · 选择目标车站**

```text
pc0   取消指向 [assignment.clearRef]  对象=MemberPathIR  → pc1
pc1   按标识取元素 [innerCollectionArray.getByIndex]  标识=MemberPathIR  → pc2
pc2   指向 [assignment.assignRef]  a=LocalIR  →
```

**文件类型 · 判断是否为空文件**

```text
pc0   调用 判断文件是否为空  路径/标识=MemberPathIR  →
```

**水泵调运安排 · 调运水泵至区间**

```text
pc0   等于 [compare.eq]  a=MemberPathIR  b=LocalIR  → pc1?
pc1   赋值 [assignment.assign]  a=LocalIR  → pc2
pc2   调用 经历调运耗时  → pc3  [RESULT]
pc3   指向 [assignment.assignRef]  a=MemberPathIR  → pc4
pc4   指向 [assignment.assignRef]  a=MemberPathIR  → pc5
pc5   赋值 [assignment.assign]  a=LocalIR  → pc6
pc6   指向 [assignment.assignRef]  a=LocalIR  →
```

**车站 · 车站事件墙播报**

```text
pc0   调用 积水状态播报  名称=MemberPathIR  积水状态=MemberPathIR  →
```

**列车 · 整理停站结束播报内容**

```text
pc0   拼接文本 [text.splicingText]  文本1=MemberPathIR  文本2=ConstIR  文本3=ParamIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  →
```

**区间与列车 · 积水迫停检查**

```text
pc0   大于等于 [compare.ge]  a=MemberPathIR  b=MemberPathIR  → pc1?
pc1   调用 迫停  → pc0
```

**积水状态播报**

```text
pc0   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=ConstIR  文本3=ParamIR  → pc1
pc1   调用 关键事件记录  事件级别=LocalIR  事件内容=NodeOutputIR  →
```

**列车进入线路**

```text
pc0   调用 创建运行关联  → pc1  [RESULT]
pc1   指向 [assignment.assignRef]  a=ParamIR  → pc2
pc2   指向 [assignment.assignRef]  a=ParamIR  → pc3
pc3   指向 [assignment.assignRef]  a=ParamIR  → pc4
pc4   赋值 [assignment.assign]  a=ParamIR  → pc5
pc5   赋值 [assignment.assign]  a=ConstIR  → pc6
pc6   指向 [assignment.assignRef]  a=ParamIR  → pc7
pc7   指向 [assignment.assignRef]  a=LocalIR  →
```

**车站 · 车站排水**

```text
pc0   拼接文本 [text.splicingText]  文本1=MemberPathIR  文本3=ConstIR  → pc1
pc1   调用 关键事件记录  事件级别=LocalIR  事件内容=NodeOutputIR  → pc2
pc2   赋值 [assignment.assign]  a=BuiltinIR  → pc3
pc3   赋值 [assignment.assign]  a=BuiltinIR  → pc4
pc4   减 [arithmetic.minus]  a=LocalIR  b=LocalIR  → pc5
pc5   除 [arithmetic.divide]  a=ParamIR  b=ConstIR  → pc6
pc6   乘 [arithmetic.multiply]  a=NodeOutputIR  b=LocalIR  → pc7
pc7   取小 [arithmetic.min]  a=NodeOutputIR  b=MemberPathIR  → pc8
pc8   取相反数 [arithmetic.reverse]  a=NodeOutputIR  → pc9
pc9   调用 积水变化  水量变化值=NodeOutputIR  → pc2
```

**三站两区间积水与列车运行 · 播报内容整理**

```text
pc0   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=ConstIR  文本3=ParamIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  文本3=ParamIR  →
```

**车站与列车 · 扣车**

```text
pc0   赋值 [assignment.assign]  a=LocalIR  →
```

**降雨 · 获取雨量序列**

```text
pc0   调用 过程1  文本1=ParamIR  → pc1
pc1   键值对转文本 [innerCollectionMap.keyValueToText]  → pc2
pc2   文本转键值对 [innerCollectionMap.textToKeyValue]  文本=NodeOutputIR  →
```

**车站 · 区域与站内水流交换**

```text
pc0   调用 水流交换间隔（耗时）  → pc1
pc1   调用 确定两端水位  第一侧底高程=MemberPathIR  第一侧水深=MemberPathIR  第二侧底高程=MemberPathIR  第二侧水深=MemberPathIR  → pc2
pc2   调用 挡水墙承受水压  本步秒数=LocalIR  区域水面高程=LocalIR  → pc3
pc3   调用 入口过水  区域水面高程=LocalIR  本步秒数=LocalIR  站内水面高程=LocalIR  区域积水量=MemberPathIR  → pc4? pc5?
pc4   调用 地面水流入车站  本步过水量=ParamIR  区域=ParamIR  → pc0
pc5   调用 站内水回流地面  本步过水量=ParamIR  区域=ParamIR  → pc0
```

**车站 · 水流交换间隔**

```text
pc0   赋值 [assignment.assign]  a=BuiltinIR  → pc1
pc1   赋值 [assignment.assign]  a=BuiltinIR  → pc2
pc2   减 [arithmetic.minus]  a=LocalIR  b=LocalIR  →
```

**列车 · 确定下一站**

```text
pc0   大于等于 [compare.ge]  a=BuiltinIR  b=LocalIR  → pc1?
pc1   按标识取元素 [innerCollectionArray.getByIndex]  标识=LocalIR  → pc2
pc2   是同一实例 [compare.isSameObject] [时间有关]  a=MemberPathIR  b=MemberPathIR  → pc3
pc3   是同一实例 [compare.isSameObject] [时间有关]  a=MemberPathIR  b=MemberPathIR  → pc4
pc4   递增 [automatic.inc]  a=LocalIR  → pc5
pc5   与 [logic.logAnd]  a=NodeOutputIR  b=NodeOutputIR  → pc0? pc6?
pc6   按标识取元素 [innerCollectionArray.getByIndex]  标识=LocalIR  → pc7
pc7   指向 [assignment.assignRef]  a=MemberPathIR  →
```

**三站两区间积水与列车运行 · 整理到达终点站播报内容**

```text
pc0   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=ConstIR  文本3=ParamIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  文本3=ParamIR  →
```

**列车 · 发车准备**

```text
pc0   大于等于 [compare.ge]  a=BuiltinIR  b=LocalIR  → pc1?
pc1   按标识取元素 [innerCollectionArray.getByIndex]  标识=LocalIR  → pc2
pc2   是同一实例 [compare.isSameObject] [时间有关]  a=MemberPathIR  b=MemberPathIR  → pc3? pc4?
pc3   递增 [automatic.inc]  a=LocalIR  → pc0
pc4   是同一实例 [compare.isSameObject] [时间有关]  a=MemberPathIR  b=MemberPathIR  → pc3? pc5?
pc5   等于 [compare.eq]  a=MemberPathIR  b=LocalIR  → pc6
pc6   赋值 [assignment.assign]  a=ParamIR  →
```

**三站两区间积水与列车运行 · 列车折返**

```text
pc0   调用 整理到达终点站播报内容  列车名=MemberPathIR  线路名=MemberPathIR  车站名=MemberPathIR  → pc1
pc1   调用 关键事件记录  事件级别=LocalIR  事件内容=NodeOutputIR  → pc2
pc2   按标识取元素 [innerCollectionArray.getByIndex]  标识=ConstIR  → pc3
pc3   是同一实例 [compare.isSameObject] [时间有关]  a=MemberPathIR  b=LocalIR  → pc4? pc5?
pc4   按标识取元素 [innerCollectionArray.getByIndex]  标识=ConstIR  → pc5
pc5   调用 列车进入线路  当前停靠关联=MemberPathIR  线路=LocalIR  进入线路里程=MemberPathIR  列车=MemberPathIR  → pc6
pc6   指向 [assignment.assignRef]  a=LocalIR  → pc7
pc7   调用 整理折返播报内容  列车名=MemberPathIR  线路名=MemberPathIR  → pc8
pc8   调用 关键事件记录  事件级别=LocalIR  事件内容=NodeOutputIR  →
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

**车站 · 挡水墙承受水压**

```text
pc0   等于 [compare.eq]  a=MemberPathIR  b=LocalIR  → pc1?
pc1   加 [arithmetic.add]  a=MemberPathIR  b=MemberPathIR  → pc2
pc2   大于等于 [compare.ge]  a=ParamIR  b=LocalIR  → pc3? pc4?
pc3   按值递增 [automatic.incByVal] [时间有关]  a=MemberPathIR  b=ParamIR  → pc5
pc4   清空 [assignment.clear]  a=MemberPathIR  →
pc5   大于等于 [compare.ge]  a=MemberPathIR  b=MemberPathIR  → pc6?
pc6   调用 挡水墙失效  → pc7  [OUT_CHANGE 失效]
pc7   拼接文本 [text.splicingText]  文本1=MemberPathIR  文本2=ConstIR  → pc8
pc8   调用 关键事件记录  事件级别=LocalIR  事件内容=NodeOutputIR  →
```

**三站两区间积水与列车运行 · 整理折返播报内容**

```text
pc0   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=ConstIR  文本3=ParamIR  →
```

**地铁区间 · 车站水流入区间**

```text
pc0   调用 积水变化  水量变化=ParamIR  → pc1
pc1   取相反数 [arithmetic.reverse]  a=ParamIR  → pc2
pc2   调用 积水变化  水量变化值=NodeOutputIR  →
```

**文件类型 · 读取文本内容**

```text
pc0   调用 读取文本内容  路径/标识=MemberPathIR  →
```

**车站 · 站内水回流地面**

```text
pc0   取相反数 [arithmetic.reverse]  a=ParamIR  → pc1
pc1   调用 积水变化  水量变化值=NodeOutputIR  → pc2
pc2   调用 积水变化  水量变化值=ParamIR  →
```

**车站 · 入口过水**

```text
pc0   等于 [compare.eq]  a=MemberPathIR  b=LocalIR  → pc1? pc2?
pc1   赋值 [assignment.assign]  a=MemberPathIR  → pc3
pc2   赋值 [assignment.assign]  a=MemberPathIR  → pc4
pc3   赋值 [assignment.assign]  a=MemberPathIR  → pc5
pc4   赋值 [assignment.assign]  a=MemberPathIR  → pc5
pc5   调用 确定连接处过水情况  第一侧积水量=ParamIR  第二侧水面高程=ParamIR  第一侧水面高程=ParamIR  第二侧积水量=MemberPathIR  本步秒数=ParamIR  过水控制高程=LocalIR  过水宽度=LocalIR  流量系数=MemberPathIR  →
```

**车站与列车 · 放行**

```text
pc0   赋值 [assignment.assign]  a=LocalIR  →
```

**列车 · 确定行驶区间**

```text
pc0   大于等于 [compare.ge]  a=BuiltinIR  b=LocalIR  → pc1?
pc1   按标识取元素 [innerCollectionArray.getByIndex]  标识=LocalIR  → pc2
pc2   是同一实例 [compare.isSameObject] [时间有关]  a=ParamIR  b=MemberPathIR  → pc3? pc4?
pc3   递增 [automatic.inc]  a=LocalIR  → pc0
pc4   重置为1 [assignment.resetToOne]  a=LocalIR  → pc5
pc5   大于等于 [compare.ge]  a=BuiltinIR  b=LocalIR  → pc3? pc6?
pc6   按标识取元素 [innerCollectionArray.getByIndex]  标识=LocalIR  → pc7
pc7   是同一实例 [compare.isSameObject] [时间有关]  a=ParamIR  b=MemberPathIR  → pc8
pc8   是同一实例 [compare.isSameObject] [时间有关]  a=MemberPathIR  b=MemberPathIR  → pc9
pc9   与 [logic.logAnd]  a=NodeOutputIR  b=NodeOutputIR  → pc10? pc11?
pc10  递增 [automatic.inc]  a=LocalIR  → pc5
pc11  指向 [assignment.assignRef]  a=MemberPathIR  →
```

**列车 · 到达站点**

```text
pc0   调用 生成停靠关联  → pc1  [RESULT]
pc1   指向 [assignment.assignRef]  a=MemberPathIR  → pc2
pc2   指向 [assignment.assignRef]  a=MemberPathIR  → pc3
pc3   指向 [assignment.assignRef]  a=LocalIR  → pc4
pc4   调用 整理到达车站播报内容  车站名=MemberPathIR  → pc5
pc5   调用 关键事件记录  事件级别=LocalIR  事件内容=NodeOutputIR  → pc6
pc6   调用 进站  →
```

**列车 · 沿区间前进**

```text
pc0   乘 [arithmetic.multiply]  a=ParamIR  b=MemberPathIR  → pc1
pc1   除 [arithmetic.divide]  a=NodeOutputIR  b=ConstIR  → pc2
pc2   减 [arithmetic.minus]  a=MemberPathIR  b=ParamIR  → pc3
pc3   取小 [arithmetic.min]  a=LocalIR  b=NodeOutputIR  → pc4
pc4   等于 [compare.eq]  a=ParamIR  b=LocalIR  → pc5? pc6?
pc5   按值递增 [automatic.incByVal] [时间有关]  a=ParamIR  b=LocalIR  → pc7
pc6   按值递减 [automatic.decByVal] [时间有关]  a=ParamIR  b=LocalIR  → pc7
pc7   按值递增 [automatic.incByVal] [时间有关]  a=ParamIR  b=LocalIR  → pc8
pc8   除 [arithmetic.divide]  a=ParamIR  b=MemberPathIR  → pc9
pc9   减 [arithmetic.minus]  a=MemberPathIR  b=MemberPathIR  → pc10
pc10  乘 [arithmetic.multiply]  a=NodeOutputIR  b=LocalIR  → pc11
pc11  加 [arithmetic.add]  a=NodeOutputIR  b=MemberPathIR  → pc12
pc12  减 [arithmetic.minus]  a=MemberPathIR  b=MemberPathIR  → pc13
pc13  乘 [arithmetic.multiply]  a=NodeOutputIR  b=LocalIR  → pc14
pc14  加 [arithmetic.add]  a=NodeOutputIR  b=MemberPathIR  →
```

**列车 · 进入区间**

```text
pc0   调用 确定下一站  当前停靠关系=ParamIR  → pc1
pc1   调用 确定行驶区间  出发车站=MemberPathIR  目标车站=LocalIR  → pc2
pc2   调用 生成关联  → pc3  [RESULT]
pc3   指向 [assignment.assignRef]  a=MemberPathIR  → pc4
pc4   指向 [assignment.assignRef]  a=LocalIR  → pc5
pc5   指向 [assignment.assignRef]  a=SelfIR  → pc6
pc6   指向 [assignment.assignRef]  a=LocalIR  → pc7
pc7   指向 [assignment.assignRef]  a=LocalIR  →
```

**列车 · 整理离站播报内容**

```text
pc0   拼接文本 [text.splicingText]  文本1=MemberPathIR  文本2=ConstIR  文本3=ParamIR  →
```

**列车 · 区间行驶**

```text
pc0   赋值 [assignment.assign]  a=MemberPathIR  → pc1
pc1   清空 [assignment.clear]  a=MemberPathIR  → pc2
pc2   赋值 [assignment.assign]  a=BuiltinIR  → pc3
pc3   赋值 [assignment.assign]  a=BuiltinIR  → pc4
pc4   减 [arithmetic.minus]  a=LocalIR  b=LocalIR  → pc5
pc5   调用 沿区间前进  行驶间隔=LocalIR  地铁区间=MemberPathIR  已行驶距离=MemberPathIR  目标车站=MemberPathIR  是否沿里程增大方向=ParamIR  当前线路里程=ParamIR  → pc6
pc6   大于等于 [compare.ge]  a=MemberPathIR  b=MemberPathIR  → pc2? pc7?
pc7   赋值 [assignment.assign]  a=MemberPathIR  → pc8
pc8   赋值 [assignment.assign]  a=ConstIR  →
```

**方案生成器 · 计算处置时间**

```text
pc0   除 [arithmetic.divide]  b=ConstIR  → pc1
pc1   乘 [arithmetic.multiply]  a=NodeOutputIR  b=MemberPathIR  → pc2
pc2   乘 [arithmetic.multiply]  a=NodeOutputIR  b=MemberPathIR  → pc3
pc3   除 [arithmetic.divide]  a=MemberPathIR  b=ConstIR  → pc4
pc4   减 [arithmetic.minus]  a=LocalIR  b=NodeOutputIR  →
```

**降雨 · 降雨**

```text
pc0   调用 获取雨量序列  雨量序列新=LocalIR  原雨量序列=ParamIR  → pc1
pc1   包含键 [innerCollectionMap.containsKey]  键=BuiltinIR  → pc2? pc3?
pc2   获取键对应的值 [innerCollectionMap.getByKey]  键=BuiltinIR  → pc4
pc3   按值递增 [automatic.incByVal] [时间有关]  a=ParamIR  b=NodeOutputIR  → pc1
pc4   除 [arithmetic.divide]  a=ParamIR  b=ConstIR  → pc3
```

**车站 · 地面水流入车站**

```text
pc0   调用 积水变化  水量变化值=ParamIR  → pc1
pc1   取相反数 [arithmetic.reverse]  a=ParamIR  → pc2
pc2   调用 积水变化  水量变化值=NodeOutputIR  →
```

**地铁内涝应急推演系统 · 播报内容整理**

```text
pc0   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=ConstIR  文本3=ParamIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  文本3=ParamIR  →
```

**地铁内涝应急推演系统 · 整理到达终点站播报内容**

```text
pc0   拼接文本 [text.splicingText]  →
```

**地铁区间 · 水流交换间隔**

```text
pc0   赋值 [assignment.assign]  a=BuiltinIR  → pc1
pc1   赋值 [assignment.assign]  a=BuiltinIR  → pc2
pc2   减 [arithmetic.minus]  a=LocalIR  b=LocalIR  →
```

**列车 · 整理到达车站播报内容**

```text
pc0   拼接文本 [text.splicingText]  文本1=MemberPathIR  文本2=ConstIR  文本3=ParamIR  →
```

**水泵调运安排 · 选择目标区间**

```text
pc0   取消指向 [assignment.clearRef]  对象=MemberPathIR  → pc1
pc1   按标识取元素 [innerCollectionArray.getByIndex]  标识=MemberPathIR  →
```

**地铁区间 · 车站与区间水流交换**

```text
pc0   调用 水流交换间隔（耗时）  → pc1
pc1   调用 确定两端水位  第二侧水深=MemberPathIR  第一侧底高程=MemberPathIR  第二侧底高程=MemberPathIR  第一侧水深=MemberPathIR  → pc2
pc2   调用 确定连接处过水情况  过水宽度=ParamIR  本步秒数=LocalIR  第一侧积水量=MemberPathIR  流量系数=ParamIR  第二侧积水量=MemberPathIR  过水控制高程=ParamIR  第二侧水面高程=LocalIR  第一侧水面高程=LocalIR  → pc3? pc4?
pc3   调用 车站水流入区间  车站=ParamIR  本步过水量=ParamIR  → pc0
pc4   调用 区间水回流车站  车站=ParamIR  本步过水量=ParamIR  → pc0
```

**确定两端水位**

```text
pc0   加 [arithmetic.add]  a=ParamIR  b=ParamIR  → pc1
pc1   加 [arithmetic.add]  a=ParamIR  b=ParamIR  →
```

**关键事件记录**

```text
pc0   调用 创建新事件  → pc1  [RESULT]
pc1   赋值 [assignment.assign]  a=ParamIR  → pc2
pc2   赋值 [assignment.assign]  a=ParamIR  → pc3
pc3   赋值 [assignment.assign]  a=BuiltinIR  → pc4
pc4   头部增加元素 [innerCollectionArray.addHead]  元素=LocalIR  →
```

**地铁区间 · 区间水回流车站**

```text
pc0   取相反数 [arithmetic.reverse]  a=ParamIR  → pc1
pc1   调用 积水变化  水量变化=NodeOutputIR  → pc2
pc2   调用 积水变化  水量变化值=ParamIR  →
```

**区域 · 降雨汇水**

```text
pc0   大于 [compare.gt]  a=ParamIR  b=ConstIR  → pc1? pc2?
pc1   清空 [assignment.clear]  a=ParamIR  → pc3
pc2   除 [arithmetic.divide]  a=ParamIR  b=ConstIR  → pc4
pc3   清空 [assignment.clear]  a=ParamIR  → pc0
pc4   乘 [arithmetic.multiply]  a=NodeOutputIR  b=MemberPathIR  → pc5
pc5   乘 [arithmetic.multiply]  a=NodeOutputIR  b=MemberPathIR  → pc6
pc6   赋值 [assignment.assign]  a=BuiltinIR  → pc7
pc7   赋值 [assignment.assign]  a=BuiltinIR  → pc8
pc8   减 [arithmetic.minus]  a=LocalIR  b=LocalIR  → pc9
pc9   乘 [arithmetic.multiply]  a=LocalIR  b=ParamIR  → pc10
pc10  调用 积水变化  水量变化值=ParamIR  →
```

**区域 · 地表排水**

```text
pc0   赋值 [assignment.assign]  a=BuiltinIR  → pc1
pc1   赋值 [assignment.assign]  a=BuiltinIR  → pc2
pc2   减 [arithmetic.minus]  a=LocalIR  b=LocalIR  → pc3
pc3   除 [arithmetic.divide]  a=MemberPathIR  b=ConstIR  → pc4
pc4   乘 [arithmetic.multiply]  a=NodeOutputIR  b=LocalIR  → pc5
pc5   取小 [arithmetic.min]  a=NodeOutputIR  b=MemberPathIR  → pc6
pc6   取相反数 [arithmetic.reverse]  a=NodeOutputIR  → pc7
pc7   调用 积水变化  水量变化值=NodeOutputIR  → pc0
```

**地铁内涝应急推演系统 · 列车进入线路**

```text
pc0   调用 列车进入线路  当前停靠关联=NamedInstanceIR  线路=NamedInstanceIR  进入线路里程=LocalIR  列车=NamedInstanceIR  → pc1
pc1   调用 播报内容整理  列车名称=MemberPathIR  线路名称=MemberPathIR  车站名称=MemberPathIR  → pc2
pc2   调用 关键事件记录  事件级别=LocalIR  事件内容=NodeOutputIR  →
```

**获取本步时长**

```text
pc0   赋值 [assignment.assign]  a=BuiltinIR  → pc1
pc1   赋值 [assignment.assign]  a=BuiltinIR  → pc2
pc2   减 [arithmetic.minus]  a=LocalIR  b=LocalIR  →
```

**区域 · 积水变化**

```text
pc0   加 [arithmetic.add]  a=ParamIR  b=MemberPathIR  → pc1
pc1   取大 [arithmetic.max]  a=LocalIR  b=ConstIR  → pc2
pc2   大于 [compare.gt]  a=MemberPathIR  b=ConstIR  → pc3? pc4?
pc3   调用 转换为无积水状态  → pc5  [OUT_CHANGE 无积水]
pc4   调用 转换为积水状态  → pc6  [OUT_CHANGE 积水]
pc5   赋值 [assignment.assign]  a=ConstIR  →
pc6   除 [arithmetic.divide]  a=MemberPathIR  b=MemberPathIR  →
```

**列车 · 离站**

```text
pc0   赋值 [assignment.assign]  a=BuiltinIR  → pc1
pc1   赋值 [assignment.assign]  a=MemberPathIR  → pc2  [OUT_CHANGE 行驶]
pc2   调用 整理离站播报内容  车站名=MemberPathIR  → pc3
pc3   调用 关键事件记录  事件级别=LocalIR  事件内容=NodeOutputIR  →
```

**查找下一站**

```text
pc0   等于 [compare.eq]  b=ConstIR  → pc1? pc2?
pc1   赋值 [assignment.assign]  a=ConstIR  → pc3
pc2   赋值 [assignment.assign]  a=ConstIR  → pc3
pc3   大于等于 [compare.ge]  b=LocalIR  → pc4?
pc4   大于 [compare.gt]  a=LocalIR  b=ConstIR  → pc5? pc6?
pc5   赋值 [assignment.assign]  a=ConstIR  →
pc6   赋值 [assignment.assign]  a=ConstIR  →
pc7   减 [arithmetic.minus]  → pc8
pc8   乘 [arithmetic.multiply]  a=NodeOutputIR  b=LocalIR  → pc10
pc9   赋值 [assignment.assign]  → pc12
pc10  大于 [compare.gt]  a=LocalIR  b=ConstIR  → pc12? pc13?
pc11  赋值 [assignment.assign]  a=LocalIR  → pc9
pc12  递增 [automatic.inc]  a=LocalIR  → pc3
pc13  等于 [compare.eq]  a=LocalIR  b=ConstIR  → pc11? pc14?
pc14  小于 [compare.lt]  a=LocalIR  b=LocalIR  → pc11? pc12?
```

**列车 · 整理开始停站播报内容**

```text
pc0   拼接文本 [text.splicingText]  文本1=MemberPathIR  文本2=ConstIR  文本3=MemberPathIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  文本3=MemberPathIR  → pc2
pc2   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  →
```

**地铁区间 · 水深变化**

```text
pc0   乘 [arithmetic.multiply]  a=MemberPathIR  b=MemberPathIR  → pc1
pc1   除 [arithmetic.divide]  a=MemberPathIR  b=NodeOutputIR  → pc2
pc2   大于 [compare.gt]  a=MemberPathIR  b=ConstIR  → pc3? pc4?
pc3   调用 区间无积水  →  [OUT_CHANGE 无积水]
pc4   调用 区间积水  → pc5  [OUT_CHANGE 积水]
pc5   大于 [compare.gt]  a=MemberPathIR  b=MemberPathIR  → pc6? pc7?
pc6   赋值 [assignment.assign]  a=ConstIR  →
pc7   赋值 [assignment.assign]  a=ConstIR  →
```

**水泵状态变化**

```text
pc0   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=ConstIR  文本3=ParamIR  →
```

**水泵调运安排 · 调运水泵至车站**

```text
pc0   等于 [compare.eq]  a=MemberPathIR  b=LocalIR  → pc1?
pc1   赋值 [assignment.assign]  a=LocalIR  → pc2
pc2   调用 经历调运耗时  → pc3  [RESULT]
pc3   指向 [assignment.assignRef]  a=MemberPathIR  → pc4
pc4   指向 [assignment.assignRef]  a=MemberPathIR  → pc5
pc5   赋值 [assignment.assign]  a=LocalIR  → pc6
pc6   指向 [assignment.assignRef]  a=LocalIR  →
```

**地铁内涝应急推演系统 · 列车折返**

```text
pc0   调用 整理到达终点站播报内容  →
pc1   调用 关键事件记录  事件级别=LocalIR  →
pc2   是同一实例 [compare.isSameObject] [时间有关]  →
pc3   调用 列车进入线路  →
pc4   指向 [assignment.assignRef]  →
pc5   调用 关键事件记录  →
```

**地铁区间 · 区间排水**

```text
pc0   赋值 [assignment.assign]  a=BuiltinIR  → pc1
pc1   赋值 [assignment.assign]  a=BuiltinIR  → pc2
pc2   减 [arithmetic.minus]  a=LocalIR  b=LocalIR  → pc3
pc3   除 [arithmetic.divide]  a=MemberPathIR  b=ConstIR  → pc4
pc4   乘 [arithmetic.multiply]  a=NodeOutputIR  b=LocalIR  → pc5
pc5   取小 [arithmetic.min]  a=NodeOutputIR  b=MemberPathIR  → pc6
pc6   取相反数 [arithmetic.reverse]  a=NodeOutputIR  → pc7
pc7   调用 积水变化  水量变化=NodeOutputIR  → pc0
```

## 5. 事件接线与默认启动（五维关系 → 因果链路）

| # | 触发条件 | 启动过程 | 成功后置动作 |
|---|---|---|---|
| 1 | 文件类型 创建（默认启动） | 文件初始化 | — |
| 2 | 地铁内涝应急推演系统 创建（默认启动） | 列车进入线路 | — |
| 3 | 三站两区间积水与列车运行 创建（默认启动） | 列车进入线路 | WRITE_BACK 线路与列车 |
| 4 | 水泵调运安排.车站标识 发生【值变化(v)】 | 选择目标车站 | — |
| 5 | 水泵调运安排.目标车站 发生【获得引用(ra)】 | 调运水泵至车站 | — |
| 6 | 水泵调运安排.目标车站 发生【引用改向(rv)】 | 调运水泵至车站 | — |
| 7 | 水泵调运安排.区间标识 发生【值变化(v)】 | 选择目标区间 | — |
| 8 | 水泵调运安排.目标区间 发生【获得引用(ra)】 | 调运水泵至区间 | — |
| 9 | 水泵调运安排.目标区间 发生【引用改向(rv)】 | 调运水泵至区间 | — |
| 10 | 文件类型.路径 发生【值变化(v)】 | 文件初始化 | — |
| 11 | 区域.积水状态 发生【状态进入(sa)】 状态=积水 | 地表排水 | — |
| 12 | 线路与列车.是否到达终点站 发生【值变化(v)】 且 = true | 列车折返 | — |
| 13 | 地铁区间.区间水泵状态 发生【状态进入(sa)】 状态=开启 | 区间排水 | — |
| 14 | 车站.积水状态 发生【值变化(v)】 | 车站事件墙播报 | — |
| 15 | 车站.车站水泵状态 发生【状态进入(sa)】 状态=开启 | 车站排水 | — |
| 16 | 事件.事件链接 发生【值变化(v)】 | 转换JSON | WRITE_BACK 事件墙信息 |
| 17 | 事件墙.e04a0fbcd596498d8718a15e1469eca4 发生【对象出现(a)】 | 转换JSON | WRITE_BACK 事件墙信息 |
| 18 | 事件.时间 发生【值变化(v)】 | 转换JSON | WRITE_BACK 事件墙信息 |
| 19 | 事件.事件级别 发生【值变化(v)】 | 转换JSON | WRITE_BACK 事件墙信息 |
| 20 | 事件.事件内容 发生【值变化(v)】 | 转换JSON | WRITE_BACK 事件墙信息 |
| 21 | 事件.事件图片 发生【值变化(v)】 | 转换JSON | WRITE_BACK 事件墙信息 |
| 22 | 事件墙.W8GfNYyUBXxynzsX7p6 发生【值变化(v)】 | 转换JSON | WRITE_BACK 事件墙信息 |
| 23 | 线路与列车.是否到达终点站 发生【值变化(v)】 且 = true | 列车折返 | WRITE_BACK 线路与列车 |

### 5.1 因果链路拓扑

```mermaid
flowchart LR
  S0["文件类型 创建"] --> P0["文件初始化"]
  S1["地铁内涝应急推演系统 创建"] --> P1["列车进入线路"]
  S2["三站两区间积水与列车运行 创建"] --> P2["列车进入线路"]
  E3["水泵调运安排.车站标识 v"] --> P3["选择目标车站"]
  E4["水泵调运安排.目标车站 ra"] --> P4["调运水泵至车站"]
  E5["水泵调运安排.目标车站 rv"] --> P5["调运水泵至车站"]
  E6["水泵调运安排.区间标识 v"] --> P6["选择目标区间"]
  E7["水泵调运安排.目标区间 ra"] --> P7["调运水泵至区间"]
  E8["水泵调运安排.目标区间 rv"] --> P8["调运水泵至区间"]
  E9["文件类型.路径 v"] --> P9["文件初始化"]
  E10["区域.积水状态 sa 积水"] --> P10["地表排水"]
  E11["线路与列车.是否到达终点站 v"] --> P11["列车折返"]
  E12["地铁区间.区间水泵状态 sa 开启"] --> P12["区间排水"]
  E13["车站.积水状态 v"] --> P13["车站事件墙播报"]
  E14["车站.车站水泵状态 sa 开启"] --> P14["车站排水"]
  E15["事件.事件链接 v"] --> P15["转换JSON"]
  E16["事件墙.e04a0fbcd596498d8718a15e1469eca4 a"] --> P16["转换JSON"]
  E17["事件.时间 v"] --> P17["转换JSON"]
  E18["事件.事件级别 v"] --> P18["转换JSON"]
  E19["事件.事件内容 v"] --> P19["转换JSON"]
  E20["事件.事件图片 v"] --> P20["转换JSON"]
  E21["事件墙.W8GfNYyUBXxynzsX7p6 v"] --> P21["转换JSON"]
  E22["线路与列车.是否到达终点站 v"] --> P22["列车折返"]
```

## 6. 命名实例对象图（对象实体）

| 实例 | 类型 | 构建方法 |
|---|---|---|
| 移动水泵01 | 移动水泵 | `buildYiDongShuiBeng01()` |
| 月季公园站 | 车站 | `buildYueJiGongYuanZhan()` |
| 月季公园站 | 地理点位 | `buildYueJiGongYuanZhan2()` |
| 海滩寺站—海沙区间 | 区间与车站 | `buildHaitansi()` |
| 金水区海滩寺站 | 区域与车站 | `buildJinshui()` |
| 0149次列车 | 列车 | `buildTrain0149()` |
| 郑州地铁5号线上行 | 地铁线路 | `buildZhengzhouDiTie5LineShangXing()` |
| 金水区月季公园站 | 区域与车站 | `buildJinshuiYueJiGongYuanZhan()` |
| 车站区间集 | 区间与车站 | `buildFlows()` |
| 下行—海滩寺站 | 线路与车站 | `buildNextStepSeconds()` |
| 地铁线路集 | 地铁线路 | `buildMetroLine()` |
| 5号线途径车站 | 线路与车站 | `buildXianTuJingStation5()` |
| 下行—沙口路站 | 线路与车站 | `buildPassingFlow()` |
| 沙口路站—沙月区间 | 区间与车站 | `buildShakouluZhanShaYueSection()` |
| 上行—沙口路站 | 线路与车站 | `buildPassing()` |
| 上行—月季公园站 | 线路与车站 | `buildShangXingYueJiGongYuanZhan()` |
| 海滩寺站 | 车站 | `buildHaitansi2()` |
| 郑州地铁5号线下行 | 地铁线路 | `buildZhengzhouDiTie5LineXiaXing()` |
| 5号线途径区间 | 线路与区间 | `buildXianTuJingSection5()` |
| 5号线下行沙口路—月季公园区间 | 线路与区间 | `buildXianXiaXingShakouluYueJiGongYuanSection5()` |
| 海滩寺站 | 地理点位 | `buildHaitansi3()` |
| 5号线下行海滩寺—沙口路区间 | 线路与区间 | `buildUndergroundRelation5()` |
| 沙口路—月季公园区间 | 地铁区间 | `buildShakouluYueJiGongYuanSection()` |
| 下行—月季公园站 | 线路与车站 | `buildXiaXingYueJiGongYuanZhan()` |
| 5号线上行海滩寺—沙口路区间 | 线路与区间 | `buildGeoFactor5()` |
| 金水区 | 区域 | `buildJinshui2()` |
| 金水区720降雨 | 降雨与区域 | `buildJinshui720Rainfall()` |
| 0149次列车—初始停靠月季公园站 | 车站与列车 | `buildTrainChuShiDockingYueJiGongYuanZhan0149()` |
| 5号线上行沙口路—月季公园区间 | 线路与区间 | `buildXianShangXingShakouluYueJiGongYuanSection5()` |
| 全部区间 | 地铁区间 | `buildAllSection()` |
| 0149次列车—初始停靠海滩寺站 | 车站与列车 | `buildTrainInit0149()` |
| 郑州720暴雨 | 降雨 | `buildZhengzhou720Rainstorm()` |
| 全部车站 | 车站 | `buildAllStation()` |
| 沙口路站 | 地理点位 | `buildInletStop()` |
| 海滩寺—沙口路区间 | 地铁区间 | `buildHaitansiShakouluSection()` |
| 月季公园站—沙月区间 | 区间与车站 | `buildYueJiGongYuanZhanShaYueSection()` |
| 沙口路站 | 车站 | `buildInletStop2()` |
| 沙口路站—海沙区间 | 区间与车站 | `buildInletTemp()` |
| 金水区沙口路站 | 区域与车站 | `buildJinshui3()` |
| 上行—海滩寺站 | 线路与车站 | `buildPassing2()` |
| 事件播报 | 事件墙 | `buildShiJianBoBao()` |

## 8. 解析与编译诊断

- [dv:designView_3ae6607e8ea54081b9e1328c0b474001] 节点 245e624b51794458bd1aaa99cae4a751（减）位于回边循环内，且两个输入在循环体内每圈都重新赋值为当前量化时刻：差值恒为 0；请把起始量的赋值移出循环，或改用 ΔT（CUR-PROCESS-TIME 图元）
- [dv:designView_DcjVkhPcGhRgegcUyRW] 节点 1208e89624ad4ba5a528b4f46d0f8c60（减）位于回边循环内，且两个输入在循环体内每圈都重新赋值为当前量化时刻：差值恒为 0；请把起始量的赋值移出循环，或改用 ΔT（CUR-PROCESS-TIME 图元）
- [dv:designView_d1a43c39492f43659f80348172ad035b] 节点 ed52f2ec20a244d8921ba068cf13d58f（减）位于回边循环内，且两个输入在循环体内每圈都重新赋值为当前量化时刻：差值恒为 0；请把起始量的赋值移出循环，或改用 ΔT（CUR-PROCESS-TIME 图元）
- [dv:designView_ujCv6uwwAu7p52ibjW8] 节点 7cff94ece0bc457aa8d35b537a0ff0fd（减）位于回边循环内，且两个输入在循环体内每圈都重新赋值为当前量化时刻：差值恒为 0；请把起始量的赋值移出循环，或改用 ΔT（CUR-PROCESS-TIME 图元）
- [dv:designView_w4boWQZLsykjPvg7DUu] 设计视图上没有可解析的过程节点（可能只有上下文图元），按空流程处理: viewId=designView_w4boWQZLsykjPvg7DUu
- [owner:a8e4922f2edf4263850f77963e49f4d7] 输出转换的目标枚举成员不唯一，按画布位置取第一个
- [owner:sCLEF7IEHAiLoO0gEq4] 单元格 Amkn55AXEvnjcd2p1YC（PROXY 成员代理）不是可解析的操作数，按空值处理
- [owner:d1bcde361aa04509be8878d5de798984] 输出转换的目标枚举成员不唯一，按画布位置取第一个
- 迫停：clear 没有写出目标
- 整理停站结束播报内容：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 整理停站结束播报内容：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 整理停站结束播报内容：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 积水状态播报：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 积水状态播报：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 积水状态播报：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 车站排水：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 车站排水：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 车站排水：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 播报内容整理：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 播报内容整理：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 播报内容整理：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 整理到达终点站播报内容：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 整理到达终点站播报内容：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 整理到达终点站播报内容：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 挡水墙承受水压：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 挡水墙承受水压：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 挡水墙承受水压：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 整理折返播报内容：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 整理折返播报内容：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 整理折返播报内容：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 整理离站播报内容：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 整理离站播报内容：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 整理离站播报内容：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 计算处置时间：工具 arithmetic.divide 的入参 a 未绑定，按零值处理
- 整理到达车站播报内容：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 整理到达车站播报内容：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 整理到达车站播报内容：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 查找下一站：工具 compare.eq 的入参 a 未绑定，按零值处理
- 查找下一站：工具 compare.ge 的入参 a 未绑定，按零值处理
- 查找下一站：工具 arithmetic.minus 的入参 a 未绑定，按零值处理
- 查找下一站：工具 arithmetic.minus 的入参 b 未绑定，按零值处理
- 查找下一站：工具 assignment.assign 的入参 a 未绑定，按零值处理
- 整理开始停站播报内容：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 整理开始停站播报内容：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 整理开始停站播报内容：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 水泵状态变化：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 水泵状态变化：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 水泵状态变化：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 列车折返：工具 compare.isSameObject 的入参 a 未绑定，按零值处理
- 列车折返：工具 compare.isSameObject 的入参 b 未绑定，按零值处理
- 列车折返：工具 assignment.assignRef 的入参 a 未绑定，按零值处理
- 过程 转换JSON 在类型 事件墙 上有多条带输出影响的接线：存档续跑统一重挂第一条（after17）的回写钩子，其余接线若回写目标不同需拆分过程定义
- 过程 转换JSON 在类型 事件墙 上有多条带输出影响的接线：存档续跑统一重挂第一条（after18）的回写钩子，其余接线若回写目标不同需拆分过程定义
- 过程 转换JSON 在类型 事件墙 上有多条带输出影响的接线：存档续跑统一重挂第一条（after19）的回写钩子，其余接线若回写目标不同需拆分过程定义
- 过程 转换JSON 在类型 事件墙 上有多条带输出影响的接线：存档续跑统一重挂第一条（after20）的回写钩子，其余接线若回写目标不同需拆分过程定义
- 过程 转换JSON 在类型 事件墙 上有多条带输出影响的接线：存档续跑统一重挂第一条（after21）的回写钩子，其余接线若回写目标不同需拆分过程定义
- 过程 转换JSON 在类型 事件墙 上有多条带输出影响的接线：存档续跑统一重挂第一条（after22）的回写钩子，其余接线若回写目标不同需拆分过程定义
