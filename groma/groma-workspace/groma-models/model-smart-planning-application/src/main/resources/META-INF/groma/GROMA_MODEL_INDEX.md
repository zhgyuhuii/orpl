# GROMA 模型全局语义导航地图：智能筹划应用 (v845)

> 本文件由方圆模型编译器自动生成，供大模型与开发者先读这一份建立全局上下文，再按需进入五层源码。

- **源模型 ID**：`YQVVXLuFmS6d0IjUYH6` | **模块编码**：`smart-planning-application` | **根包空间**：`com.groma.models.smartplanningapplication`
- **源文件摘要**：`c1b63586f6b5e42249f960bb9ef70d2aae91a67e243a766332e868218e2a041a:111191b4af1d80a05fcc363685af5af812729c9300734711fbf40f3ad459a7a3`
- **默认步长**：`1000 ms`
- **规模**：对象类型 31，枚举 2，过程定义 62，事件接线 4，默认启动 4，命名实例 0

## 1. 权威运行场景清单

| 场景中文原名 | 场景编码 | 控制器路由 | 沙盒上下文类 |
|---|---|---|---|
| 智能筹划应用场景 | `smartPlanningAppScene` | `/api/v1/models/smart-planning-application/scenes/smartPlanningAppScene` | `SmartPlanningAppSceneWorldContext` |

## 2. 领域对象与五层符号对照总表

| 中文原名 | 类型编码 | Entity 类 | 只读契约 | VO 类 | Service | 成员数 |
|---|---|---|---|---|---|---|
| 会话记录管理（TYPE） | `SessionRecordManager` | `SessionRecordManagerEntity` | `SessionRecordManagerReadOnly` | `SessionRecordManagerVO` | `ISessionRecordManagerService` | 2 |
| 作战计划生成智能体（TYPE） | `CombatPlanGenerateAgent` | `CombatPlanGenerateAgentEntity` | `CombatPlanGenerateAgentReadOnly` | `CombatPlanGenerateAgentVO` | `ICombatPlanGenerateAgentService` | 0 |
| 地理路线（TYPE） | `GeoRoute` | `GeoRouteEntity` | `GeoRouteReadOnly` | `GeoRouteVO` | — | 1 |
| 区域样式（TYPE） | `AreaYangShi` | `AreaYangShiEntity` | `AreaYangShiReadOnly` | `AreaYangShiVO` | — | 8 |
| 区域点（TYPE） | `AreaDian` | `AreaDianEntity` | `AreaDianReadOnly` | `AreaDianVO` | — | 8 |
| 文件类型（TYPE） | `FileType` | `FileTypeEntity` | `FileTypeReadOnly` | `FileTypeVO` | `IFileTypeService` | 7 |
| 地理区域（TYPE） | `GeoRegion` | `GeoRegionEntity` | `GeoRegionReadOnly` | `GeoRegionVO` | — | 1 |
| 地图展示对象（TYPE） | `DiTuZhanShiObject` | `DiTuZhanShiObjectEntity` | `DiTuZhanShiObjectReadOnly` | `DiTuZhanShiObjectVO` | — | 15 |
| 航线点（TYPE） | `HangXianDian` | `HangXianDianEntity` | `HangXianDianReadOnly` | `HangXianDianVO` | — | 23 |
| 智能筹划态势地图（TYPE） | `SmartPlanningSituationMap` | `SmartPlanningSituationMapEntity` | `SmartPlanningSituationMapReadOnly` | `SmartPlanningSituationMapVO` | `ISmartPlanningSituationMapService` | 6 |
| 目标点（TYPE） | `TargetDian` | `TargetDianEntity` | `TargetDianReadOnly` | `TargetDianVO` | — | 7 |
| 想定配置生成智能体（TYPE） | `ScenarioConfigGenerateAgent` | `ScenarioConfigGenerateAgentEntity` | `ScenarioConfigGenerateAgentReadOnly` | `ScenarioConfigGenerateAgentVO` | `IScenarioConfigGenerateAgentService` | 0 |
| 文件服务（TYPE） | `FileService` | `FileServiceEntity` | `FileServiceReadOnly` | `FileServiceVO` | `IFileServiceService` | 0 |
| 作战时刻（TYPE） | `ZuoZhanTime` | `ZuoZhanTimeEntity` | `ZuoZhanTimeReadOnly` | `ZuoZhanTimeVO` | — | 10 |
| 伴随信息（TYPE） | `BanSuiInfo` | `BanSuiInfoEntity` | `BanSuiInfoReadOnly` | `BanSuiInfoVO` | — | 8 |
| 设施单元（TYPE） | `SheShiDanYuan` | `SheShiDanYuanEntity` | `SheShiDanYuanReadOnly` | `SheShiDanYuanVO` | — | 23 |
| GIS地图服务（TYPE） | `GisDiTuService` | `GisDiTuServiceEntity` | `GisDiTuServiceReadOnly` | `GisDiTuServiceVO` | `IGisDiTuServiceService` | 0 |
| agent服务（TYPE） | `Agentfw` | `AgentfwEntity` | `AgentfwReadOnly` | `AgentfwVO` | `IAgentfwService` | 0 |
| 飞机单元（TYPE） | `FeiJiDanYuan` | `FeiJiDanYuanEntity` | `FeiJiDanYuanReadOnly` | `FeiJiDanYuanVO` | — | 23 |
| 地图单元（TYPE） | `DiTuDanYuan` | `DiTuDanYuanEntity` | `DiTuDanYuanReadOnly` | `DiTuDanYuanVO` | — | 10 |
| 会话记录（TYPE） | `SessionRecord` | `SessionRecordEntity` | `SessionRecordReadOnly` | `SessionRecordVO` | — | 6 |
| 地理点位（TYPE） | `GeoPoint` | `GeoPointEntity` | `GeoPointReadOnly` | `GeoPointVO` | — | 3 |
| 作战意图分析智能体（TYPE） | `CombatIntentAnalyzeAgent` | `CombatIntentAnalyzeAgentEntity` | `CombatIntentAnalyzeAgentReadOnly` | `CombatIntentAnalyzeAgentVO` | `ICombatIntentAnalyzeAgentService` | 0 |
| session列表（TYPE） | `Sessionlb` | `SessionlbEntity` | `SessionlbReadOnly` | `SessionlbVO` | — | 4 |
| 作战计划（TYPE） | `CombatPlan` | `CombatPlanEntity` | `CombatPlanReadOnly` | `CombatPlanVO` | — | 4 |
| 文件信息（TYPE） | `FileInfo` | `FileInfoEntity` | `FileInfoReadOnly` | `FileInfoVO` | — | 6 |
| 路线样式（TYPE） | `RouteYangShi` | `RouteYangShiEntity` | `RouteYangShiReadOnly` | `RouteYangShiVO` | — | 7 |
| 点位样式（TYPE） | `PointYangShi` | `PointYangShiEntity` | `PointYangShiReadOnly` | `PointYangShiVO` | — | 8 |
| agent列表（TYPE） | `Agentlb` | `AgentlbEntity` | `AgentlbReadOnly` | `AgentlbVO` | — | 6 |
| 水面舰艇单元（TYPE） | `WaterSurfaceJianTingDanYuan` | `WaterSurfaceJianTingDanYuanEntity` | `WaterSurfaceJianTingDanYuanReadOnly` | `WaterSurfaceJianTingDanYuanVO` | — | 23 |
| 智能筹划应用场景（SCENE） | `SmartPlanningAppScene` | `SmartPlanningAppSceneEntity` | `SmartPlanningAppSceneReadOnly` | `SmartPlanningAppSceneVO` | `ISmartPlanningAppSceneService` | 20 |

### 2.1 成员对照（中文原名 → 英文成员 → 类型 / 单位 / 初始值）

**会话记录管理**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 会话记录列表 | `sessionRecordList` | `getSessionRecordList()` / `setSessionRecordList(v, ctx)` | LIST |  |  |
| 会话数据 | `huiHuaShuJu` | `getHuiHuaShuJu()` / `setHuiHuaShuJu(v, ctx)` | BASE |  |  |

**地理路线**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 坐标组 | `coordinateGroup` | `getCoordinateGroup()` / `setCoordinateGroup(v, ctx)` | LIST |  |  |

**区域样式**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 是否填充 | `tianChong` | `isTianChong()` / `setTianChong(v, ctx)` | BASE |  | true |
| 填充颜色 | `tianChongYanSe` | `getTianChongYanSe()` / `setTianChongYanSe(v, ctx)` | BASE |  | #2D7FF9 |
| 填充透明度 | `tianChongTouMingDu` | `getTianChongTouMingDu()` / `setTianChongTouMingDu(v, ctx)` | BASE |  | 0.25 |
| 材质类型 | `caiZhiType` | `getCaiZhiType()` / `setCaiZhiType(v, ctx)` | BASE |  |  |
| 是否显示边框 | `xianShiBianKuang` | `isXianShiBianKuang()` / `setXianShiBianKuang(v, ctx)` | BASE |  | true |
| 边框颜色 | `bianKuangYanSe` | `getBianKuangYanSe()` / `setBianKuangYanSe(v, ctx)` | BASE |  | #2D7FF9 |
| 边框宽度 | `bianKuangWidth` | `getBianKuangWidth()` / `setBianKuangWidth(v, ctx)` | BASE |  | 2 |
| 边框透明度 | `bianKuangTouMingDu` | `getBianKuangTouMingDu()` / `setBianKuangTouMingDu(v, ctx)` | BASE |  | 1 |

**区域点**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 区域名称 | `areaName` | `getAreaName()` / `setAreaName(v, ctx)` | BASE |  |  |
| 区域点名称 | `areaDianName` | `getAreaDianName()` / `setAreaDianName(v, ctx)` | BASE |  |  |
| 经度 | `longitude` | `getLongitude()` / `setLongitude(v, ctx)` | BASE |  |  |
| 纬度 | `latitude` | `getLatitude()` / `setLatitude(v, ctx)` | BASE |  |  |
| 高度 | `height` | `getHeight()` / `setHeight(v, ctx)` | BASE |  |  |
| 计划标识 | `plannedIdentifier` | `getPlannedIdentifier()` / `setPlannedIdentifier(v, ctx)` | BASE |  |  |
| 所属航线标识 | `suoShuHangXianIdentifier` | `getSuoShuHangXianIdentifier()` / `setSuoShuHangXianIdentifier(v, ctx)` | BASE |  |  |
| 所属单元标识 | `suoShuDanYuanIdentifier` | `getSuoShuDanYuanIdentifier()` / `setSuoShuDanYuanIdentifier(v, ctx)` | BASE |  |  |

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

**地图展示对象**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 对象标识 | `objectIdentifier` | `getObjectIdentifier()` / `setObjectIdentifier(v, ctx)` | BASE |  |  |
| 对象名称 | `objectName` | `getObjectName()` / `setObjectName(v, ctx)` | BASE |  |  |
| 对象类型 | `objectType` | `getObjectType()` / `setObjectType(v, ctx)` | BASE |  |  |
| 主题 | `zhuTi` | `getZhuTi()` / `setZhuTi(v, ctx)` | BASE |  |  |
| 图层 | `tuCeng` | `getTuCeng()` / `setTuCeng(v, ctx)` | BASE |  |  |
| 半径 | `banJing` | `getBanJing()` / `setBanJing(v, ctx)` | BASE |  |  |
| 状态标识 | `stateIdentifier` | `getStateIdentifier()` / `setStateIdentifier(v, ctx)` | BASE |  | 0 |
| 空间类型 | `kongJianType` | `getKongJianType()` / `setKongJianType(v, ctx)` | ENUM |  | 点位 |
| 点位样式 | `pointYangShi` | `getPointYangShi()` / `setPointYangShi(v, ctx)` | BASE |  |  |
| 路线样式 | `routeYangShi` | `getRouteYangShi()` / `setRouteYangShi(v, ctx)` | BASE |  |  |
| 地理点位 | `geoPoint` | `getGeoPoint()` / `setGeoPoint(v, ctx)` | BASE |  |  |
| 地理路线 | `geoRoute` | `getGeoRoute()` / `setGeoRoute(v, ctx)` | BASE |  |  |
| 地理区域 | `geoRegion` | `getGeoRegion()` / `setGeoRegion(v, ctx)` | BASE |  |  |
| 区域样式 | `areaYangShi` | `getAreaYangShi()` / `setAreaYangShi(v, ctx)` | BASE |  |  |
| 伴随信息 | `banSuiInfo` | `getBanSuiInfo()` / `setBanSuiInfo(v, ctx)` | BASE |  |  |

**航线点**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 经度 | `longitude` | `getLongitude()` / `setLongitude(v, ctx)` | BASE |  |  |
| 纬度 | `latitude` | `getLatitude()` / `setLatitude(v, ctx)` | BASE |  |  |
| 高度 | `height` | `getHeight()` / `setHeight(v, ctx)` | BASE |  |  |
| 所属单元标识 | `suoShuDanYuanIdentifier` | `getSuoShuDanYuanIdentifier()` / `setSuoShuDanYuanIdentifier(v, ctx)` | BASE |  |  |
| 所属航线标识 | `suoShuHangXianIdentifier` | `getSuoShuHangXianIdentifier()` / `setSuoShuHangXianIdentifier(v, ctx)` | BASE |  |  |
| 序号 | `index` | `getIndex()` / `setIndex(v, ctx)` | BASE |  |  |
| 计划标识 | `plannedIdentifier` | `getPlannedIdentifier()` / `setPlannedIdentifier(v, ctx)` | BASE |  |  |
| 阵营标识 | `zhenYingIdentifier` | `getZhenYingIdentifier()` / `setZhenYingIdentifier(v, ctx)` | BASE |  |  |

**智能筹划态势地图**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 筹划地图 | `chouHuaDiTu` | `getChouHuaDiTu()` / `setChouHuaDiTu(v, ctx)` | REF |  |  |
| 态势设施单元 | `taiShiSheShiDanYuan` | `getTaiShiSheShiDanYuan()` / `setTaiShiSheShiDanYuan(v, ctx)` | LIST |  |  |
| 作战时刻 | `zuoZhanTime` | `getZuoZhanTime()` / `setZuoZhanTime(v, ctx)` | LIST |  |  |
| 航线点 | `hangXianDian` | `getHangXianDian()` / `setHangXianDian(v, ctx)` | LIST |  |  |
| 作战计划 | `combatPlan` | `getCombatPlan()` / `setCombatPlan(v, ctx)` | LIST |  |  |
| 指定作战计划标识 | `zhiDingCombatPlanIdentifier` | `getZhiDingCombatPlanIdentifier()` / `setZhiDingCombatPlanIdentifier(v, ctx)` | BASE |  | 1 |

**目标点**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 阵营 | `zhenYing` | `getZhenYing()` / `setZhenYing(v, ctx)` | BASE |  |  |
| 经度 | `longitude` | `getLongitude()` / `setLongitude(v, ctx)` | BASE |  |  |
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 纬度 | `latitude` | `getLatitude()` / `setLatitude(v, ctx)` | BASE |  |  |
| 高度 | `height` | `getHeight()` / `setHeight(v, ctx)` | BASE |  |  |
| 速度 | `speed` | `getSpeed()` / `setSpeed(v, ctx)` | BASE |  |  |

**作战时刻**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 阶段 | `stage` | `getStage()` / `setStage(v, ctx)` | BASE |  |  |
| 开始时间 | `startTime` | `getStartTime()` / `setStartTime(v, ctx)` | BASE |  |  |
| 计划标识 | `plannedIdentifier` | `getPlannedIdentifier()` / `setPlannedIdentifier(v, ctx)` | BASE |  |  |
| 结束时间 | `endTime` | `getEndTime()` / `setEndTime(v, ctx)` | BASE |  |  |
| 时间单位 | `timeDanWei` | `getTimeDanWei()` / `setTimeDanWei(v, ctx)` | BASE |  |  |
| 地域 | `diYu` | `getDiYu()` / `setDiYu(v, ctx)` | BASE |  |  |
| 任务名称 | `taskName` | `getTaskName()` / `setTaskName(v, ctx)` | BASE |  |  |
| 完成标志 | `wanChengBiaoZhi` | `getWanChengBiaoZhi()` / `setWanChengBiaoZhi(v, ctx)` | BASE |  |  |
| 阵营标识 | `zhenYingIdentifier` | `getZhenYingIdentifier()` / `setZhenYingIdentifier(v, ctx)` | BASE |  |  |
| 任务执行主体 | `taskExecuteZhuTi` | `getTaskExecuteZhuTi()` / `setTaskExecuteZhuTi(v, ctx)` | BASE |  |  |

**伴随信息**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| HTML页面 | `htmlYeMian` | `getHtmlYeMian()` / `setHtmlYeMian(v, ctx)` | BASE |  |  |
| X偏移量 | `xPianYiLiang` | `getXPianYiLiang()` / `setXPianYiLiang(v, ctx)` | BASE |  |  |
| Y偏移量 | `yPianYiLiang` | `getYPianYiLiang()` / `setYPianYiLiang(v, ctx)` | BASE |  |  |
| 是否显示关闭按钮 | `xianShiGuanBiAnNiu` | `isXianShiGuanBiAnNiu()` / `setXianShiGuanBiAnNiu(v, ctx)` | BASE |  | true |
| 是否自动关闭 | `ziDongGuanBi` | `isZiDongGuanBi()` / `setZiDongGuanBi(v, ctx)` | BASE |  | true |
| 自动关闭时间 | `ziDongGuanBiTime` | `getZiDongGuanBiTime()` / `setZiDongGuanBiTime(v, ctx)` | BASE |  | 0 |
| 是否失去焦点时关闭 | `shiQuJiaoDianShiGuanBi` | `isShiQuJiaoDianShiGuanBi()` / `setShiQuJiaoDianShiGuanBi(v, ctx)` | BASE |  | false |
| 是否切换显示 | `qieHuanXianShi` | `isQieHuanXianShi()` / `setQieHuanXianShi(v, ctx)` | BASE |  | true |

**设施单元**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 经度 | `longitude` | `getLongitude()` / `setLongitude(v, ctx)` | BASE |  |  |
| 阵营 | `zhenYing` | `getZhenYing()` / `setZhenYing(v, ctx)` | BASE |  |  |
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 数量 | `count` | `getCount()` / `setCount(v, ctx)` | BASE |  |  |
| 所属单元信息 | `suoShuDanYuanInfo` | `getSuoShuDanYuanInfo()` / `setSuoShuDanYuanInfo(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 纬度 | `latitude` | `getLatitude()` / `setLatitude(v, ctx)` | BASE |  |  |
| 实例名称 | `shiLiName` | `getShiLiName()` / `setShiLiName(v, ctx)` | BASE |  |  |

**飞机单元**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 阵营 | `zhenYing` | `getZhenYing()` / `setZhenYing(v, ctx)` | BASE |  |  |
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 经度 | `longitude` | `getLongitude()` / `setLongitude(v, ctx)` | BASE |  |  |
| 纬度 | `latitude` | `getLatitude()` / `setLatitude(v, ctx)` | BASE |  |  |
| 数量 | `count` | `getCount()` / `setCount(v, ctx)` | BASE |  |  |
| 所属单元信息 | `suoShuDanYuanInfo` | `getSuoShuDanYuanInfo()` / `setSuoShuDanYuanInfo(v, ctx)` | BASE |  |  |
| 实例名称 | `shiLiName` | `getShiLiName()` / `setShiLiName(v, ctx)` | BASE |  |  |

**地图单元**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 经度 | `longitude` | `getLongitude()` / `setLongitude(v, ctx)` | BASE |  |  |
| 纬度 | `latitude` | `getLatitude()` / `setLatitude(v, ctx)` | BASE |  |  |
| 高度 | `height` | `getHeight()` / `setHeight(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 标识 | `identifier` | `getIdentifier()` / `setIdentifier(v, ctx)` | BASE |  |  |
| 计划标识 | `plannedIdentifier` | `getPlannedIdentifier()` / `setPlannedIdentifier(v, ctx)` | BASE |  |  |
| 阵营标识 | `zhenYingIdentifier` | `getZhenYingIdentifier()` / `setZhenYingIdentifier(v, ctx)` | BASE |  |  |
| 数量 | `count` | `getCount()` / `setCount(v, ctx)` | BASE |  |  |
| 所属编组 | `suoShuBianGroup` | `getSuoShuBianGroup()` / `setSuoShuBianGroup(v, ctx)` | BASE |  |  |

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

**session列表**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 创建时间 | `createTime` | `getCreateTime()` / `setCreateTime(v, ctx)` | BASE |  |  |
| 会话状态 | `huiHuaState` | `getHuiHuaState()` / `setHuiHuaState(v, ctx)` | BASE |  |  |
| agent名称 | `agentName` | `getAgentName()` / `setAgentName(v, ctx)` | BASE |  |  |
| 会话id | `huiHuaId` | `getHuiHuaId()` / `setHuiHuaId(v, ctx)` | BASE |  |  |

**作战计划**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 描述 | `miaoShu` | `getMiaoShu()` / `setMiaoShu(v, ctx)` | BASE |  |  |
| 计划标识 | `plannedIdentifier` | `getPlannedIdentifier()` / `setPlannedIdentifier(v, ctx)` | BASE |  |  |
| 创建时间 | `createTime` | `getCreateTime()` / `setCreateTime(v, ctx)` | BASE |  |  |

**文件信息**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 创建时间 | `createTime` | `getCreateTime()` / `setCreateTime(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 哈希值 | `hashValue` | `getHashValue()` / `setHashValue(v, ctx)` | BASE |  |  |
| 大小 | `size` | `getSize()` / `setSize(v, ctx)` | BASE |  |  |
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 修改时间 | `modifyTime` | `getModifyTime()` / `setModifyTime(v, ctx)` | BASE |  |  |

**路线样式**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 线条类型 | `xianTiaoType` | `getXianTiaoType()` / `setXianTiaoType(v, ctx)` | ENUM |  | 实线 |
| 颜色 | `yanSe` | `getYanSe()` / `setYanSe(v, ctx)` | BASE |  | #2D7FF9 |
| 间隔颜色 | `jianGeYanSe` | `getJianGeYanSe()` / `setJianGeYanSe(v, ctx)` | BASE |  |  |
| 线条宽度 | `xianTiaoWidth` | `getXianTiaoWidth()` / `setXianTiaoWidth(v, ctx)` | BASE |  | 3 |
| 透明度 | `touMingDu` | `getTouMingDu()` / `setTouMingDu(v, ctx)` | BASE |  | 1 |
| 间隔长度 | `jianGeLength` | `getJianGeLength()` / `setJianGeLength(v, ctx)` | BASE |  | 16 |
| 模式 | `moShi` | `getMoShi()` / `setMoShi(v, ctx)` | BASE |  | 255 |

**点位样式**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 图片地址 | `tuPianDiZhi` | `getTuPianDiZhi()` / `setTuPianDiZhi(v, ctx)` | BASE |  |  |
| 外观名称 | `waiGuanName` | `getWaiGuanName()` / `setWaiGuanName(v, ctx)` | BASE |  |  |
| 是否根据图片生成名称 | `genJuTuPianGenerateName` | `isGenJuTuPianGenerateName()` / `setGenJuTuPianGenerateName(v, ctx)` | BASE |  | true |
| 颜色 | `yanSe` | `getYanSe()` / `setYanSe(v, ctx)` | BASE |  | #2D7FF9 |
| 缩放比例 | `suoFangBiLi` | `getSuoFangBiLi()` / `setSuoFangBiLi(v, ctx)` | BASE |  | 1 |
| 方向角 | `directionJiao` | `getDirectionJiao()` / `setDirectionJiao(v, ctx)` | BASE |  | 0 |
| 透明度 | `touMingDu` | `getTouMingDu()` / `setTouMingDu(v, ctx)` | BASE |  | 1 |
| 是否随距离缩放 | `suiDistanceSuoFang` | `isSuiDistanceSuoFang()` / `setSuiDistanceSuoFang(v, ctx)` | BASE |  | false |

**agent列表**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 支持能力 | `zhiChiCapacity` | `getZhiChiCapacity()` / `setZhiChiCapacity(v, ctx)` | LIST |  |  |
| 是否可用 | `available` | `isAvailable()` / `setAvailable(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 显示名称 | `xianShiName` | `getXianShiName()` / `setXianShiName(v, ctx)` | BASE |  |  |
| 默认模型 | `moRenMoXing` | `getMoRenMoXing()` / `setMoRenMoXing(v, ctx)` | BASE |  |  |
| 版本 | `banBen` | `getBanBen()` / `setBanBen(v, ctx)` | BASE |  |  |

**水面舰艇单元**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 经度 | `longitude` | `getLongitude()` / `setLongitude(v, ctx)` | BASE |  |  |
| 阵营 | `zhenYing` | `getZhenYing()` / `setZhenYing(v, ctx)` | BASE |  |  |
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 数量 | `count` | `getCount()` / `setCount(v, ctx)` | BASE |  |  |
| 所属单元信息 | `suoShuDanYuanInfo` | `getSuoShuDanYuanInfo()` / `setSuoShuDanYuanInfo(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 纬度 | `latitude` | `getLatitude()` / `setLatitude(v, ctx)` | BASE |  |  |
| 实例名称 | `shiLiName` | `getShiLiName()` / `setShiLiName(v, ctx)` | BASE |  |  |

**智能筹划应用场景**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 我方意图 | `woFangYiTu` | `getWoFangYiTu()` / `setWoFangYiTu(v, ctx)` | BASE |  | 以色列空军几乎全部作战力量实施先发制人突然空袭。利用埃及清晨空中巡逻返航落地、防空网络临时关停、指挥链断裂的时间窗口，对埃及军用机场实施突然空袭，将埃及空军主力飞机摧毁于地面，夺取绝对制空权，为地面部队横扫西奈创造条件。
目标在于摧毁停放在地面的飞机，使其在后续行动中丧失争夺制空权的可能.
比尔阿勒塔马达：米格 - 17F “壁画 C”、米格 - 17PF “壁画 D”、米 - 4 “猎犬”、伊尔 - 14 “板条箱”
比尔吉夫加法：米格 - 21F-13 “鱼窝 C”、米格 - 15 比斯 “柴捆 B”
阿里什：米格 - 17F “壁画 C”、米格 - 17PF “壁画 D”
杰贝勒利布尼：米格 - 21F-13 “鱼窝 C”、米格 - 15 比斯 “柴捆 B”
阿布苏韦尔：米格 - 21F-13 “鱼窝 C”、伊尔 - 28 “小猎犬”
贝尼苏韦夫：图 - 16 “獾”
开罗西机场：图 - 16 “獾”、伊尔 - 28 “小猎犬”、米格 - 19S “农夫 C”、安 - 12 “幼狐”、伊尔 - 14 “板条箱”、C-47 “达科他”
开罗国际机场：米格 - 21F-13 “鱼窝 C”
法伊德：苏 - 7BMK “装配匠 A”、米格 - 21PF “鱼窝 D”、米格 - 21F-13 “鱼窝 C”、米格 - 19S “农夫 C”、米格 - 17F “壁画 C”、伊尔 - 28 “小猎犬”、伊尔 - 14 “板条箱”、安 - 12 “幼狐”
因查斯：米格 - 21PF “鱼窝 D”、米格 - 21PFM “鱼窝 F”、米格 - 21F-13 “鱼窝 C”
基布里特：米格 - 21PFM “鱼窝 F”、米格 - 17F “壁画 C”、米格 - 15 比斯 “柴捆 B”、伊尔 - 28 “小猎犬”
赫尔格达：米格 - 19S “农夫 C”、伊尔 - 28 “小猎犬”、米 - 8 “河马 C”
卢克索：图 - 16 “獾”、米格 - 17PF “壁画 D”、安 - 12 “幼狐”
本次大规模空袭核心目标：将埃及空军主力摧毁于地面。
条件允许情况下，拦截并击落阿米尔元帅与西德基・马哈茂德中将的专机。该机将从马扎机场飞往比尔塔马达，埃及当地时间约 07:00 升空。
在西奈半岛、苏伊士运河东侧建立南北环形航线，实施进攻性电子对抗（ECM）。
首要打击目标：机库、飞机掩体、停机坪，确保消灭地面停放战机。
持续实施空袭，直至埃及空中力量全部被摧毁。 |
| 我方可用兵力 | `woFangAvailableBingLi` | `getWoFangAvailableBingLi()` / `setWoFangAvailableBingLi(v, ctx)` | BASE |  | 以色列空军战斗序列: 拉马特大卫空军基地,第 107 中队 暴风雨战斗机（20 架）,第 109 中队 神秘 IVA 战斗机（16 架）,第 110 中队 秃鹫 IIN（5 架）、秃鹫 IIBR（4 架）、秃鹫 IIA（10 架）,第 117 中队 幻影 IIICJ（22 架）、幻影 IIIBJ（2 架）;泰尔诺夫空军基地,第 109 中队 神秘 IVA 战斗机（8 架）,第 113 中队 暴风雨战斗机（20 架）,第 116 中队 神秘 IVA 战斗机（17 架）,第 119 中队 幻影 IIICJ（19 架）、幻影 IIIRJ（2 架）;哈措尔空军基地,第 101 中队 幻影 IIICJ（22 架）、幻影 IIIBJ（1 架）,第 105 中队 超级神秘 B.2（24 架）;罗德空军基地,第 107 中队 暴风雨战斗机（4 架）;哈泽里姆空军基地,第 147 中队 ;师教练机（45 架）;指挥控制,以色列空军司令部;电磁管控,有限电磁发射（Limited Emissions）;以色列空军适合打击跑道的弹药包括500kg常规炸弹、250kg常规炸弹、较重的反跑道炸弹（Olar Khad）、70kg反跑道炸弹、T-10火箭弹。口径更小的火箭弹、凝固汽油炸弹并不适合打击跑道。打击停放飞机采用30mm航炮弹;以色列空军 244 架 / 5 基地（各基地驻机构成与坐标）;机型与挂载能力、弹药清单（1200 磅反跑道弹/250 与 500kg 炸弹/68mm 火箭/R.530/蜻蜓）、各弹末速-杀伤半径-单发毁伤概率;本土 HAWK 14 连 + 预警雷达 11 部;地勤保障：周转 7.5 分钟/架，单机日出动 8 架次 |
| 约束 | `yueShu` | `getYueShu()` / `setYueShu(v, ctx)` | BASE |  | 全程时间窗口三小时,突然性为计划成立前提.
以色列国土狭长，缺乏纵深。东部为海岸平原，西部与约旦接壤，边境为约旦大裂谷，中部为内格夫沙漠。埃及沙漠与半沙漠占全国95%，其中西奈半岛为沙漠，东部为阿拉伯沙漠，西部为利比亚沙漠。
日期 / 时间：1967 年 6 月 5 日 当地时间 07:00:00
地点：埃及 —— 西奈半岛
时长：3 小时
以色列作为蓝方;埃及作为红方; 可操控阵营：以色列 |
| 作战意图及情报信息 | `combatIntentJiQingBaoInfo` | `getCombatIntentJiQingBaoInfo()` / `setCombatIntentJiQingBaoInfo(v, ctx)` | BASE |  |  |
| 智能筹划会话 | `smartPlanningHuiHua` | `getSmartPlanningHuiHua()` / `setSmartPlanningHuiHua(v, ctx)` | BASE |  |  |
| 分析作战意图智能体 | `analyzeCombatIntentAgent` | `getAnalyzeCombatIntentAgent()` / `setAnalyzeCombatIntentAgent(v, ctx)` | REF |  |  |
| 想定配置生成过程 | `scenarioConfigGenerateProcedure` | `getScenarioConfigGenerateProcedure()` / `setScenarioConfigGenerateProcedure(v, ctx)` | BASE |  |  |
| 生成作战计划智能体 | `generateCombatPlanAgent` | `getGenerateCombatPlanAgent()` / `setGenerateCombatPlanAgent(v, ctx)` | REF |  |  |
| 生成想定配置智能体 | `generateScenarioConfigAgent` | `getGenerateScenarioConfigAgent()` / `setGenerateScenarioConfigAgent(v, ctx)` | REF |  |  |
| 作战意图分析过程 | `combatIntentAnalyzeProcedure` | `getCombatIntentAnalyzeProcedure()` / `setCombatIntentAnalyzeProcedure(v, ctx)` | BASE |  |  |
| 作战计划生成过程 | `combatPlanGenerateProcedure` | `getCombatPlanGenerateProcedure()` / `setCombatPlanGenerateProcedure(v, ctx)` | BASE |  |  |
| 作战意图分析结果 | `combatIntentAnalyzeResult` | `getCombatIntentAnalyzeResult()` / `setCombatIntentAnalyzeResult(v, ctx)` | BASE |  |  |
| 作战计划生成结果 | `combatPlanGenerateResult` | `getCombatPlanGenerateResult()` / `setCombatPlanGenerateResult(v, ctx)` | BASE |  |  |
| 想定配置结果 | `scenarioConfigResult` | `getScenarioConfigResult()` / `setScenarioConfigResult(v, ctx)` | BASE |  |  |
| 敌方情报 | `diFangQingBao` | `getDiFangQingBao()` / `setDiFangQingBao(v, ctx)` | BASE |  | 一、兵力部署
  - 埃及 15 个军用机场的全部坐标与平面布局：跑道条数与长度、滑行道、停机坪机位分布、机库/油库/弹药库/塔台位置
  - 各机场驻机逐机位构成与数量：总数 563 架，每型每机场几架、停在哪个机位
  - 停放方式：露天成排、无加固机堡、机头朝跑道、同排间距 60-80m / 排间 120-150m
  - 图-16 集中于 3 个机场：开罗西 20、贝尼苏韦夫 16、卢克索 16——战略轰炸力量的精确位置
  - 运输机/直升机/侦察机的分布（An-12、IL-14、Mi-4/8 的机场归属）

  二、防空体系
  - SA-2 导弹营 37 个营的阵位坐标；SA-2 性能参数（射程 29km/射高 25km/最低有效射高、命中概率)
  - 高炮网部署：100mm KS-19 营 54 个、57mm 营 54 个的阵地分布区域（运河区/开罗区/西奈各机场）
  - 预警雷达站 13 部 Bar Lock 的位置与天线朝向（朝东）——位置由侦听定位，朝向由航拍判读；“西向地中海低空为探测盲区”是以方依据朝向几何自行推算的结论

  三、指挥与活动规律
  - 每日清晨巡逻规律：巡逻机队起飞时段、例行航线、07:45 前后返航落地、飞行员随后离机早餐——多日重复确认的作息
  - 埃军防空操作习惯：高官专机在空期间防空网关机（防误击条令）——由以往多次侦听到的“雷达辐射消失与专机飞行时间吻合”归纳
  - 指挥链：总参谋长/元帅的行程习惯，无线电密码前一日刚更换（侦听发现通信量骤变）
  - 埃军紧急起飞条令：从警报到升空需 15-30 分钟，且完全依赖跑道完好
  - 埃雷达员对以军例行清晨出海巡逻的判读已模式化（“今日如常”心态）——侦听/试探飞行确认

  四、当日实时情报
  - 今日巡逻规律与往日一致（已升空巡逻队，可判读“今日如常”）
  - 元帅专机（An-12）今日 07:00 自马扎起飞、飞往比尔塔马达、巡航 1500ft

  五、情报边界（以方不知道的 / 属于假设）
  - 防空关停的确切持续时长
  - 埃及当日的部署是否有临时变更
  - 约旦/叙利亚的实时反应 
  - 跑道被切断后埃机的实际升空成功率 |
| 作战意图补充内容 | `combatIntentBuChongContent` | `getCombatIntentBuChongContent()` / `setCombatIntentBuChongContent(v, ctx)` | BASE |  |  |
| 作战计划补充内容 | `combatPlanBuChongContent` | `getCombatPlanBuChongContent()` / `setCombatPlanBuChongContent(v, ctx)` | BASE |  |  |
| 想定生成补充内容 | `xiangDingGenerateBuChongContent` | `getXiangDingGenerateBuChongContent()` / `setXiangDingGenerateBuChongContent(v, ctx)` | BASE |  |  |
| 智能筹划态势地图 | `smartPlanningSituationMap` | `getSmartPlanningSituationMap()` / `setSmartPlanningSituationMap(v, ctx)` | REF |  |  |
| 会话记录管理 | `sessionRecordManager` | `getSessionRecordManager()` / `setSessionRecordManager(v, ctx)` | REF |  |  |

## 3. 枚举状态表

| 枚举 | 状态（画布顺序） | 初始状态 |
|---|---|---|
| 空间类型（`KongJianTypeEnum`） | 点位 `POINT` / 路线 `ROUTE` / 圆形区域 `YUAN_XING_AREA` / 多边形区域 `DUO_BIAN_XING_AREA` | 点位 |
| 线条类型（`XianTiaoTypeEnum`） | 实线 `SHI_XIAN` / 虚线 `XU_XIAN` | 实线 |

## 4. 过程契约摘要（入参 / 出参 / 耗时 / 节点数）

| 宿主 | 过程中文原名 | 状态机类 | 耗时 | 入参 | 出参 | 节点数 |
|---|---|---|---|---|---|---|
| 文件类型 | 判断文件是否存在 | `FileTypeFileExistsProcessTask` | 瞬时 | — | 是否存在:boolean | 1 |
| 智能筹划应用场景 | 获取作战意图及情报信息 | `SmartPlanningAppSceneFetchCombatIntentJiQingBaoInfoProcessTask` | 瞬时 | 意图:java.lang.String，约束:java.lang.String，兵力:java.lang.String，敌方情报:java.lang.String | 请求文字:java.lang.String | 2 |
| 文件类型 | 判断是否为空文件 | `FileTypeIsEmptyFileProcessTask` | 瞬时 | — | 是否为空:boolean | 1 |
| 智能筹划态势地图 | 展示作战计划 | `SmartPlanningSituationMapZhanShiCombatPlanProcessTask` | 瞬时 | — | — | 5 |
| 智能筹划态势地图 | 初始化作战计划 | `SmartPlanningSituationMapChuShiHuaCombatPlanProcessTask` | 瞬时 | — | — | 2 |
| 会话记录管理 | 进入会话生成状态 | `SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask` | 瞬时 | — | 当前会话记录:com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity | 1 |
| 会话记录管理 | 更新会话过程内容 | `SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask` | 瞬时 | 生成过程内容:java.lang.String | 当前会话记录:com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity | 1 |
| 智能筹划态势地图 | 根据计划标识查询时刻 | `SmartPlanningSituationMapGenJuPlannedIdentifierChaXunTimeProcessTask` | 瞬时 | 指定作战计划的计划标识:java.lang.String | — | 2 |
| 文件类型 | 文件初始化 | `FileTypeFileInitProcessTask` | 瞬时 | — | — | 7 |
| 文件类型 | 读取文本内容 | `FileTypeReadTextContentProcessTask` | 瞬时 | — | 文件内容:java.lang.String | 1 |
| 会话记录管理 | 完成会话记录 | `SessionRecordManagerWanChengSessionRecordProcessTask` | 瞬时 | 生成结果内容:java.lang.String | 当前会话记录:com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity | 2 |
| 独立过程 | 保存作战计划数据 | `SaveCombatPlanShuJuProcessTask` | 耗时 | 会话id:java.lang.String | — | 1 |
| 智能筹划应用场景 | 发起智能筹划会话 | `SmartPlanningAppSceneFaQiSmartPlanningHuiHuaProcessTask` | 瞬时 | — | 会话:java.lang.String | 1 |
| 作战计划生成智能体 | 生成作战计划 | `CombatPlanGenerateAgentGenerateCombatPlanProcessTask` | 耗时 | 会话记录管理:com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity，作战命令结果:java.lang.String，会话id:java.lang.String，补充内容:java.lang.String | 作战计划生成过程:java.lang.String，作战计划:java.lang.String，智能筹划态势地图:com.groma.models.smartplanningapplication.model.entity.SmartPlanningSituationMapEntity | 16 |
| 智能筹划态势地图 | 初始化地图 | `SmartPlanningSituationMapChuShiHuaDiTuProcessTask` | 瞬时 | — | — | 2 |
| 智能筹划态势地图 | 根据计划标识查询航线 | `SmartPlanningSituationMapGenJuPlannedIdentifierChaXunHangXianProcessTask` | 瞬时 | 指定作战计划的计划标识:java.lang.String | — | 1 |
| 作战计划生成智能体 | 保存作战数据 | `CombatPlanGenerateAgentSaveZuoZhanShuJuProcessTask` | 耗时 | 会话id:java.lang.String | — | 1 |
| 智能筹划态势地图 | 作战计划上图 | `SmartPlanningSituationMapCombatPlanShangTuProcessTask` | 瞬时 | — | — | 2 |
| 会话记录管理 | 创建会话记录 | `SessionRecordManagerCreateSessionRecordProcessTask` | 瞬时 | 问题:java.lang.String | 当前会话记录:com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity | 5 |
| 想定配置生成智能体 | 智能生成想定配置 | `ScenarioConfigGenerateAgentZhiNengGenerateScenarioConfigProcessTask` | 耗时 | 会话记录管理:com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity，作战计划:java.lang.String，会话id:java.lang.String，补充内容:java.lang.String | 输出内容:java.lang.String，想定配置结果:java.lang.String | 13 |
| 作战意图分析智能体 | 分析作战意图 | `CombatIntentAnalyzeAgentAnalyzeCombatIntentProcessTask` | 耗时 | 会话记录管理:com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity，问题内容:java.lang.String，补充内容:java.lang.String，会话id:java.lang.String | 作战意图分析过程:java.lang.String，作战意图结果:java.lang.String | 14 |
| 想定配置生成智能体 | 过滤数据类型 | `ScenarioConfigGenerateAgentGuoLvShuJuTypeProcessTask` | 瞬时 | 数据类型:java.lang.String | 是否过滤:boolean | 0 |
| 文件服务 | 读取文本内容 | `FileServiceReadTextContentProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，文件内容:java.lang.String | 0 |
| 会话记录管理 | 创建一个会话记录 | `SessionRecordManagerCreateYiGeSessionRecordProcessTask` | 瞬时 | — | — | 0 |
| GIS地图服务 | 更新要素面板 | `GisDiTuServiceUpdateYaoSuMianBanProcessTask` | 瞬时 | 标识:java.lang.String，主题:java.lang.String | — | 0 |
| 作战计划生成智能体 | 非空判断 | `CombatPlanGenerateAgentNonKongJudgeProcessTask` | 瞬时 | 文本值:java.lang.String | 判断结果:boolean | 0 |
| GIS地图服务 | 初始化地图场景 | `GisDiTuServiceChuShiHuaDiTuSceneProcessTask` | 瞬时 | 当前时间:java.lang.String，主题:java.lang.String，是否仅渲染3D模式:java.lang.String，开始时间:java.lang.String，俯仰角度值:double，当前动画速度:double，方向角度值:double，停止时间:java.lang.String，翻滚角度值:double，标识:java.lang.String，中心坐标纬度:double，是否开启时钟动画:java.lang.String，中心坐标高度:double，是否显示太阳:java.lang.String，中心坐标经度:double，是否显示月亮:java.lang.String | — | 0 |
| 作战意图分析智能体 | 过滤数据类型 | `CombatIntentAnalyzeAgentGuoLvShuJuTypeProcessTask` | 瞬时 | 数据类型:java.lang.String | 是否过滤:boolean | 0 |
| agent服务 | 结束会话 | `AgentServiceEndHuiHuaProcessTask` | 瞬时 | 会话id:java.lang.String | — | 0 |
| 文件服务 | 判断文件是否为空 | `FileServiceIsFileEmptyProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，是否为空:boolean | 0 |
| agent服务 | 列出活跃会话 | `AgentServiceLieChuHuoYueHuiHuaProcessTask` | 瞬时 | — | session列表:java.util.List<com.groma.models.smartplanningapplication.model.entity.SessionlbEntity> | 0 |
| GIS地图服务 | 更新地图对象位置JSON | `GisDiTuServiceUpdateDiTuObjectPositionJsonProcessTask` | 瞬时 | 标识:java.lang.String，时间坐标:java.lang.String，主题:java.lang.String | — | 0 |
| GIS地图服务 | 停止要素移动 | `GisDiTuServiceStopYaoSuYiDongProcessTask` | 瞬时 | 标识:java.lang.String | — | 0 |
| 文件服务 | 文件初始化 | `FileServiceFileInitProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，文件信息:com.groma.models.smartplanningapplication.model.entity.FileInfoEntity，错误信息:java.lang.String | 0 |
| GIS地图服务 | 设置要素闪烁效果 | `GisDiTuServiceSheZhiYaoSuShanShuoXiaoGuoProcessTask` | 瞬时 | 标识:java.lang.String，主题:java.lang.String，步长:double，最大透明度:double，颜色:java.lang.String，时间:double | — | 0 |
| GIS地图服务 | 清空场景 | `GisDiTuServiceQingKongSceneProcessTask` | 瞬时 | 主题:java.lang.String | — | 0 |
| agent服务 | 列出可用agent | `AgentServiceLieChuAvailableAgentProcessTask` | 瞬时 | — | agent列表:java.util.List<com.groma.models.smartplanningapplication.model.entity.AgentlbEntity> | 0 |
| GIS地图服务 | 地图动画控制 | `GisDiTuServiceDiTuDongHuaKongZhiProcessTask` | 瞬时 | 控制类型:java.lang.String | — | 0 |
| 文件服务 | 逐行读取文件内容 | `FileServiceReadFileLineByLineProcessTask` | 耗时 | 路径/标识:java.lang.String | 批次号:long，文件内容:java.lang.String | 0 |
| GIS地图服务 | 控制图层树 | `GisDiTuServiceKongZhiTuCengShuProcessTask` | 瞬时 | 主题:java.lang.String，是否显示:java.lang.String | — | 0 |
| agent服务 | 创建会话 | `AgentServiceCreateHuiHuaProcessTask` | 瞬时 | agent名称:java.lang.String，工作路径:java.lang.String | sessionId:java.lang.String，状态:java.lang.String，时间戳:java.lang.String | 0 |
| GIS地图服务 | 移除图层和对象 | `GisDiTuServiceYiChuTuCengHeObjectProcessTask` | 瞬时 | 图层:java.lang.String，主题:java.lang.String | — | 0 |
| agent服务 | 获取会话详情 | `AgentServiceFetchHuiHuaXiangQingProcessTask` | 瞬时 | 会话id:java.lang.String | 工作路径:java.lang.String，上次活跃时间:java.lang.String，agent名称:java.lang.String，创建时间:java.lang.String | 0 |
| GIS地图服务 | 地图上移除对象 | `GisDiTuServiceDiTuShangYiChuObjectProcessTask` | 瞬时 | 标识:java.lang.String，主题:java.lang.String | — | 0 |
| agent服务 | 响应权限请求 | `AgentServiceResponseQuanXianQingQiuProcessTask` | 瞬时 | 会话id:java.lang.String，决定(allow/deny):java.lang.String，请求id:java.lang.String，原因:java.lang.String | 结果:boolean | 0 |
| GIS地图服务 | 更新要素样式 | `GisDiTuServiceUpdateYaoSuYangShiProcessTask` | 瞬时 | 是否贴地:java.lang.String，图形类型:java.lang.String，透明度:double，标识:java.lang.String，主题:java.lang.String，颜色:java.lang.String | — | 0 |
| GIS地图服务 | 初始化时间轴 | `GisDiTuServiceChuShiHuaTimeZhouProcessTask` | 瞬时 | 结束时间:java.lang.String，开始时间:java.lang.String | — | 0 |
| agent服务 | 发送消息 | `AgentServiceFaSongXiaoXiProcessTask` | 耗时 | 请求文字:java.lang.String，会话id:java.lang.String | 数据类型:java.lang.String，工具输入:java.lang.String，请求id:java.lang.String，工具描述:java.lang.String，停止原因:java.lang.String，批次号:long，内容:java.lang.String，工具:java.lang.String，工具使用id:java.lang.String，是否错误:boolean | 0 |
| 独立过程 | 航路规划与同步到达算法 | `RoutePlanningYuSyncArrivalAlgorithmProcessTask` | 瞬时 | — | — | 0 |
| 会话记录管理 | 生成会话数据 | `SessionRecordManagerGenerateHuiHuaShuJuProcessTask` | 瞬时 | 会话记录列表:java.util.List<com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity> | 会话数据:java.lang.String | 0 |
| 作战计划生成智能体 | 过滤数据类型 | `CombatPlanGenerateAgentGuoLvShuJuTypeProcessTask` | 瞬时 | 数据类型:java.lang.String | 是否过滤:boolean | 0 |
| GIS地图服务 | 单个对象上图 | `GisDiTuServiceDanGeObjectShangTuProcessTask` | 瞬时 | 地图展示对象:com.groma.models.smartplanningapplication.model.entity.api.DiTuZhanShiObjectReadOnly | — | 0 |
| 想定配置生成智能体 | 非空判断 | `ScenarioConfigGenerateAgentNonKongJudgeProcessTask` | 瞬时 | 文本值:java.lang.String | 判断结果:boolean | 0 |
| GIS地图服务 | 多对象上图 | `GisDiTuServiceDuoObjectShangTuProcessTask` | 瞬时 | 地图展示对象:java.util.List<com.groma.models.smartplanningapplication.model.entity.DiTuZhanShiObjectEntity> | — | 0 |
| 作战意图分析智能体 | 非空判断 | `CombatIntentAnalyzeAgentNonKongJudgeProcessTask` | 瞬时 | 文本值:java.lang.String | 判断结果:boolean | 0 |
| GIS地图服务 | 添加单个要素到地图上 | `GisDiTuServiceTianJiaDanGeYaoSuDaoDiTuShangProcessTask` | 瞬时 | 单个要素信息:java.lang.String | — | 0 |
| GIS地图服务 | 地图呈现 | `GisDiTuServiceDiTuChengXianProcessTask` | 瞬时 | 地理信息:java.lang.String | — | 0 |
| agent服务 | 中止当前消息 | `AgentServiceZhongZhiCurrentXiaoXiProcessTask` | 瞬时 | 会话id:java.lang.String | 是否成功:boolean | 0 |
| GIS地图服务 | 更新要素弹出面板Html | `GisDiTuServiceUpdateYaoSuDanChuMianBanHtmlProcessTask` | 瞬时 | 标识:java.lang.String，要素信息:java.lang.String，主题:java.lang.String | — | 0 |
| 文件服务 | 判断文件是否存在 | `FileServiceFileExistsProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否存在:boolean，是否成功:boolean | 0 |
| agent服务 | 健康检查 | `AgentServiceJianKangJianChaProcessTask` | 瞬时 | — | 时间戳:java.lang.String，状态:java.lang.String | 0 |
| GIS地图服务 | 设置要素爆炸效果 | `GisDiTuServiceSheZhiYaoSuBaoZhaXiaoGuoProcessTask` | 瞬时 | 缩放:double，图片:java.lang.String，开始时间:java.lang.String，持续时间:double，标识:java.lang.String，主题:java.lang.String | — | 0 |

### 4.1 过程体节点表（pc → 工具 / 子过程 → 后继）

**文件类型 · 判断文件是否存在**

```text
pc0   调用 判断文件是否存在  路径/标识=MemberPathIR  →
```

**智能筹划应用场景 · 获取作战意图及情报信息**

```text
pc0   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=ParamIR  文本3=ParamIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本3=ParamIR  →
```

**文件类型 · 判断是否为空文件**

```text
pc0   调用 判断文件是否为空  路径/标识=MemberPathIR  →
```

**智能筹划态势地图 · 展示作战计划**

```text
pc0   调用 初始化作战计划  → pc1
pc1   按标识取元素 [innerCollectionArray.getByIndex]  标识=MemberPathIR  → pc2
pc2   调用 根据计划标识查询时刻  指定作战计划的计划标识=MemberPathIR  → pc3
pc3   调用 根据计划标识查询航线  指定作战计划的计划标识=MemberPathIR  → pc4
pc4   调用 作战计划上图  →
```

**智能筹划态势地图 · 初始化作战计划**

```text
pc0   清空 [innerCollectionArray.clear]  → pc1
pc1   清空 [innerCollectionArray.clear]  →
```

**会话记录管理 · 进入会话生成状态**

```text
pc0   赋值 [assignment.assign]  a=ConstIR  →
```

**会话记录管理 · 更新会话过程内容**

```text
pc0   赋值 [assignment.assign]  a=ParamIR  →
```

**智能筹划态势地图 · 根据计划标识查询时刻**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ParamIR  文本3=ConstIR  →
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

**会话记录管理 · 完成会话记录**

```text
pc0   赋值 [assignment.assign]  a=ParamIR  → pc1
pc1   赋值 [assignment.assign]  a=ConstIR  →
```

**保存作战计划数据**

```text
pc0   调用 发送消息（耗时）  会话id=ParamIR  请求文字=ConstIR  →
```

**智能筹划应用场景 · 发起智能筹划会话**

```text
pc0   调用 创建会话  工作路径=LocalIR  →
```

**作战计划生成智能体 · 生成作战计划**

```text
pc0   清空 [assignment.clear]  a=ParamIR  → pc1
pc1   清空 [assignment.clear]  a=ParamIR  → pc2
pc2   调用 非空判断  文本值=ParamIR  → pc3? pc4?
pc3   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=LocalIR  文本3=ConstIR  → pc5
pc4   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=LocalIR  → pc5
pc5   调用 创建会话记录  问题=LocalIR  → pc6
pc6   调用 进入会话生成状态  → pc7
pc7   调用 发送消息（耗时）  会话id=ParamIR  请求文字=LocalIR  →
pc8   调用 保存作战计划数据（耗时）  会话id=ParamIR  →
pc9   调用 更新会话过程内容  生成过程内容=ParamIR  → pc12
pc10  调用 过滤数据类型  数据类型=LocalIR  → pc11?
pc11  拼接文本 [text.splicingText]  文本1=ParamIR  文本2=LocalIR  → pc9
pc12  赋值 [assignment.assign]  a=ConstIR  →
pc13  等于 [compare.eq]  a=LocalIR  b=ConstIR  → pc14?
pc14  赋值 [assignment.assign]  a=LocalIR  → pc8 pc15
pc15  调用 完成会话记录  生成结果内容=ParamIR  →
```

**智能筹划态势地图 · 初始化地图**

```text
pc0   调用 清空场景  主题=ConstIR  →
pc1   调用 多对象上图  地图展示对象=MemberPathIR  →
```

**智能筹划态势地图 · 根据计划标识查询航线**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  →
```

**作战计划生成智能体 · 保存作战数据**

```text
pc0   调用 发送消息（耗时）  会话id=ParamIR  请求文字=ConstIR  →
```

**智能筹划态势地图 · 作战计划上图**

```text
pc0   调用 移除图层和对象  图层=ConstIR  主题=ConstIR  → pc1
pc1   调用 多对象上图  地图展示对象=MemberPathIR  →
```

**会话记录管理 · 创建会话记录**

```text
pc0   调用 创建一个会话记录  → pc1  [RESULT]
pc1   获取唯一标识 [other.getPkCode]  → pc2
pc2   赋值 [assignment.assign]  a=ParamIR  → pc3
pc3   赋值 [assignment.assign]  a=ConstIR  → pc4
pc4   尾部增加元素 [innerCollectionArray.addTail]  元素=ParamIR  →
```

**想定配置生成智能体 · 智能生成想定配置**

```text
pc0   清空 [assignment.clear]  a=ParamIR  → pc1
pc1   调用 非空判断  文本值=ParamIR  → pc2? pc3?
pc2   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=LocalIR  文本3=ConstIR  → pc4
pc3   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=LocalIR  → pc4
pc4   调用 创建会话记录  问题=LocalIR  → pc5
pc5   调用 进入会话生成状态  → pc6
pc6   调用 发送消息（耗时）  会话id=ParamIR  请求文字=LocalIR  →
pc7   调用 过滤数据类型  数据类型=LocalIR  → pc8?
pc8   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=LocalIR  → pc11
pc9   等于 [compare.eq]  a=LocalIR  b=ConstIR  → pc10?
pc10  赋值 [assignment.assign]  a=LocalIR  → pc12
pc11  调用 更新会话过程内容  生成过程内容=ParamIR  →
pc12  调用 完成会话记录  生成结果内容=ParamIR  →
```

**作战意图分析智能体 · 分析作战意图**

```text
pc0   清空 [assignment.clear]  a=ParamIR  → pc1
pc1   清空 [assignment.clear]  a=ParamIR  → pc2
pc2   调用 非空判断  文本值=ParamIR  → pc3? pc4?
pc3   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=LocalIR  文本3=ConstIR  → pc5
pc4   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=LocalIR  → pc5
pc5   调用 创建会话记录  问题=LocalIR  → pc6
pc6   调用 进入会话生成状态  → pc7
pc7   调用 发送消息（耗时）  会话id=ParamIR  请求文字=LocalIR  →
pc8   调用 更新会话过程内容  生成过程内容=ParamIR  →
pc9   调用 过滤数据类型  数据类型=LocalIR  → pc10?
pc10  拼接文本 [text.splicingText]  文本1=ParamIR  文本2=LocalIR  → pc8
pc11  等于 [compare.eq]  a=LocalIR  b=ConstIR  → pc12?
pc12  赋值 [assignment.assign]  a=LocalIR  → pc13
pc13  调用 完成会话记录  生成结果内容=ParamIR  →
```

## 5. 事件接线与默认启动（五维关系 → 因果链路）

| # | 触发条件 | 启动过程 | 成功后置动作 |
|---|---|---|---|
| 1 | 会话记录管理 创建（默认启动） | 生成会话数据 | WRITE_BACK 会话数据 |
| 2 | 文件类型 创建（默认启动） | 文件初始化 | — |
| 3 | 智能筹划态势地图 创建（默认启动） | 初始化地图 | — |
| 4 | 智能筹划应用场景 创建（默认启动） | 发起智能筹划会话 | WRITE_BACK 智能筹划会话 |
| 5 | 会话记录.生成过程内容 发生【值变化(v)】 | 生成会话数据 | WRITE_BACK 会话数据 |
| 6 | 会话记录管理.9cbb9a86f3f4404ab55a4462bbc7dd8f 发生【值变化(v)】 | 生成会话数据 | WRITE_BACK 会话数据 |
| 7 | 会话记录.会话状态 发生【值变化(v)】 | 生成会话数据 | WRITE_BACK 会话数据 |
| 8 | 文件类型.路径 发生【值变化(v)】 | 文件初始化 | — |

### 5.1 因果链路拓扑

```mermaid
flowchart LR
  S0["会话记录管理 创建"] --> P0["生成会话数据"]
  S1["文件类型 创建"] --> P1["文件初始化"]
  S2["智能筹划态势地图 创建"] --> P2["初始化地图"]
  S3["智能筹划应用场景 创建"] --> P3["发起智能筹划会话"]
  E4["会话记录.生成过程内容 v"] --> P4["生成会话数据"]
  E5["会话记录管理.9cbb9a86f3f4404ab55a4462bbc7dd8f v"] --> P5["生成会话数据"]
  E6["会话记录.会话状态 v"] --> P6["生成会话数据"]
  E7["文件类型.路径 v"] --> P7["文件初始化"]
```

## 6. 命名实例对象图（对象实体）

| 实例 | 类型 | 构建方法 |
|---|---|---|

## 8. 解析与编译诊断

- [owner:0effeb2c4c6743fab5ddc2c605e99bd8] 单元格 6534ca6f1e7346098f19209f96ffac9c（PROXY 成员代理）不是可解析的操作数，按空值处理
- 获取作战意图及情报信息：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 获取作战意图及情报信息：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 获取作战意图及情报信息：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 根据计划标识查询时刻：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 根据计划标识查询时刻：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 根据计划标识查询时刻：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 生成作战计划：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 生成作战计划：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 生成作战计划：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 根据计划标识查询航线：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 根据计划标识查询航线：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 根据计划标识查询航线：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 智能生成想定配置：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 智能生成想定配置：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 智能生成想定配置：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 分析作战意图：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 分析作战意图：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 分析作战意图：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 过程 生成会话数据 在类型 会话记录管理 上有多条带输出影响的接线：存档续跑统一重挂第一条（after5）的回写钩子，其余接线若回写目标不同需拆分过程定义
- 过程 生成会话数据 在类型 会话记录管理 上有多条带输出影响的接线：存档续跑统一重挂第一条（after6）的回写钩子，其余接线若回写目标不同需拆分过程定义
- 过程 生成会话数据 在类型 会话记录管理 上有多条带输出影响的接线：存档续跑统一重挂第一条（after7）的回写钩子，其余接线若回写目标不同需拆分过程定义
