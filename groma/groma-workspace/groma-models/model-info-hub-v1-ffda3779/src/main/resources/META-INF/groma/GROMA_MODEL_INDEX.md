# GROMA 模型全局语义导航地图：讯汇V1 (v553)

> 本文件由方圆模型编译器自动生成，供大模型与开发者先读这一份建立全局上下文，再按需进入五层源码。

- **源模型 ID**：`kKMOxiROMbCv7Ov5QAH` | **模块编码**：`info-hub-v1-ffda3779` | **根包空间**：`com.groma.models.infohubv1ffda3779`
- **源文件摘要**：`e4250c02f4f923359603f12f1f36e499e9928969d2e075dead001095af370be0:c8506e559f60921753d308df46ede990795898ffbd337da8e485d74e9d9a8b4c`
- **默认步长**：`1000 ms`
- **规模**：对象类型 59，枚举 19，过程定义 100，事件接线 4，默认启动 2，命名实例 0

## 1. 权威运行场景清单

| 场景中文原名 | 场景编码 | 控制器路由 | 沙盒上下文类 |
|---|---|---|---|
| 默认场景 | `defaultScene` | `/api/v1/models/info-hub-v1-ffda3779/scenes/defaultScene` | `DefaultSceneWorldContext` |

## 2. 领域对象与五层符号对照总表

| 中文原名 | 类型编码 | Entity 类 | 只读契约 | VO 类 | Service | 成员数 |
|---|---|---|---|---|---|---|
| 问题列表（TYPE） | `WenTiList` | `WenTiListEntity` | `WenTiListReadOnly` | `WenTiListVO` | — | 2 |
| 报告生成配置（TYPE） | `BaoGaoGeneratePeiZhi` | `BaoGaoGeneratePeiZhiEntity` | `BaoGaoGeneratePeiZhiReadOnly` | `BaoGaoGeneratePeiZhiVO` | `IBaoGaoGeneratePeiZhiService` | 0 |
| 智能问答报告（TYPE） | `ZhiNengWenDaBaoGao` | `ZhiNengWenDaBaoGaoEntity` | `ZhiNengWenDaBaoGaoReadOnly` | `ZhiNengWenDaBaoGaoVO` | `IZhiNengWenDaBaoGaoService` | 0 |
| 地理路线（TYPE） | `GeoRoute` | `GeoRouteEntity` | `GeoRouteReadOnly` | `GeoRouteVO` | — | 1 |
| 讯汇agent服务（TYPE） | `Xhagentfw` | `XhagentfwEntity` | `XhagentfwReadOnly` | `XhagentfwVO` | `IXhagentfwService` | 0 |
| 关键词（TYPE） | `GuanKeyCi` | `GuanKeyCiEntity` | `GuanKeyCiReadOnly` | `GuanKeyCiVO` | — | 3 |
| 区域样式（TYPE） | `AreaYangShi` | `AreaYangShiEntity` | `AreaYangShiReadOnly` | `AreaYangShiVO` | — | 8 |
| 区域点（TYPE） | `AreaDian` | `AreaDianEntity` | `AreaDianReadOnly` | `AreaDianVO` | — | 8 |
| 文件类型（TYPE） | `FileType` | `FileTypeEntity` | `FileTypeReadOnly` | `FileTypeVO` | `IFileTypeService` | 7 |
| 地理区域（TYPE） | `GeoRegion` | `GeoRegionEntity` | `GeoRegionReadOnly` | `GeoRegionVO` | — | 1 |
| 讯汇agent服务（TYPE） | `Xhagentfw2` | `Xhagentfw2Entity` | `Xhagentfw2ReadOnly` | `Xhagentfw2VO` | `IXhagentfw2Service` | 0 |
| 地图展示对象（TYPE） | `DiTuZhanShiObject` | `DiTuZhanShiObjectEntity` | `DiTuZhanShiObjectReadOnly` | `DiTuZhanShiObjectVO` | — | 15 |
| 结果信息清单（TYPE） | `ResultInfoQingDan` | `ResultInfoQingDanEntity` | `ResultInfoQingDanReadOnly` | `ResultInfoQingDanVO` | — | 2 |
| 航线点（TYPE） | `HangXianDian` | `HangXianDianEntity` | `HangXianDianReadOnly` | `HangXianDianVO` | — | 23 |
| 报告模板配置（TYPE） | `BaoGaoMoBanPeiZhi` | `BaoGaoMoBanPeiZhiEntity` | `BaoGaoMoBanPeiZhiReadOnly` | `BaoGaoMoBanPeiZhiVO` | — | 14 |
| 情报采集（TYPE） | `QingBaoCaiJi` | `QingBaoCaiJiEntity` | `QingBaoCaiJiReadOnly` | `QingBaoCaiJiVO` | — | 0 |
| 目标点（TYPE） | `TargetDian` | `TargetDianEntity` | `TargetDianReadOnly` | `TargetDianVO` | — | 7 |
| 证据（TYPE） | `ZhengJu` | `ZhengJuEntity` | `ZhengJuReadOnly` | `ZhengJuVO` | — | 8 |
| session列表（TYPE） | `Sessionlb` | `SessionlbEntity` | `SessionlbReadOnly` | `SessionlbVO` | — | 4 |
| session列表（TYPE） | `Sessionlb2` | `Sessionlb2Entity` | `Sessionlb2ReadOnly` | `Sessionlb2VO` | — | 4 |
| 文件服务（TYPE） | `FileService` | `FileServiceEntity` | `FileServiceReadOnly` | `FileServiceVO` | `IFileServiceService` | 0 |
| 作战时刻（TYPE） | `ZuoZhanTime` | `ZuoZhanTimeEntity` | `ZuoZhanTimeReadOnly` | `ZuoZhanTimeVO` | — | 10 |
| 大模型问答（TYPE） | `DaMoXingWenDa` | `DaMoXingWenDaEntity` | `DaMoXingWenDaReadOnly` | `DaMoXingWenDaVO` | `IDaMoXingWenDaService` | 0 |
| 伴随信息（TYPE） | `BanSuiInfo` | `BanSuiInfoEntity` | `BanSuiInfoReadOnly` | `BanSuiInfoVO` | — | 8 |
| 设施单元（TYPE） | `SheShiDanYuan` | `SheShiDanYuanEntity` | `SheShiDanYuanReadOnly` | `SheShiDanYuanVO` | — | 23 |
| 数据源（TYPE） | `ShuJuYuan` | `ShuJuYuanEntity` | `ShuJuYuanReadOnly` | `ShuJuYuanVO` | — | 4 |
| 事件推送规则（TYPE） | `ShiJianTuiSongGuiZe` | `ShiJianTuiSongGuiZeEntity` | `ShiJianTuiSongGuiZeReadOnly` | `ShiJianTuiSongGuiZeVO` | — | 6 |
| GIS地图服务（TYPE） | `GisDiTuService` | `GisDiTuServiceEntity` | `GisDiTuServiceReadOnly` | `GisDiTuServiceVO` | `IGisDiTuServiceService` | 0 |
| agent服务（TYPE） | `Agentfw` | `AgentfwEntity` | `AgentfwReadOnly` | `AgentfwVO` | `IAgentfwService` | 0 |
| 定时报告任务（TYPE） | `DingShiBaoGaoTask` | `DingShiBaoGaoTaskEntity` | `DingShiBaoGaoTaskReadOnly` | `DingShiBaoGaoTaskVO` | — | 11 |
| 通知（TYPE） | `TongZhi` | `TongZhiEntity` | `TongZhiReadOnly` | `TongZhiVO` | — | 5 |
| 飞机单元（TYPE） | `FeiJiDanYuan` | `FeiJiDanYuanEntity` | `FeiJiDanYuanReadOnly` | `FeiJiDanYuanVO` | — | 23 |
| 专题（TYPE） | `ZhuanTi` | `ZhuanTiEntity` | `ZhuanTiReadOnly` | `ZhuanTiVO` | — | 5 |
| 地图单元（TYPE） | `DiTuDanYuan` | `DiTuDanYuanEntity` | `DiTuDanYuanReadOnly` | `DiTuDanYuanVO` | — | 10 |
| 会话记录（TYPE） | `SessionRecord` | `SessionRecordEntity` | `SessionRecordReadOnly` | `SessionRecordVO` | — | 6 |
| 会话记录管理（TYPE） | `SessionRecordManager` | `SessionRecordManagerEntity` | `SessionRecordManagerReadOnly` | `SessionRecordManagerVO` | `ISessionRecordManagerService` | 2 |
| 结果信息（TYPE） | `ResultInfo` | `ResultInfoEntity` | `ResultInfoReadOnly` | `ResultInfoVO` | — | 1 |
| 返回结果（TYPE） | `FanHuiResult` | `FanHuiResultEntity` | `FanHuiResultReadOnly` | `FanHuiResultVO` | — | 2 |
| agent列表（TYPE） | `Agentlb` | `AgentlbEntity` | `AgentlbReadOnly` | `AgentlbVO` | — | 6 |
| agent列表（TYPE） | `Agentlb2` | `Agentlb2Entity` | `Agentlb2ReadOnly` | `Agentlb2VO` | — | 6 |
| 情报总览（TYPE） | `QingBaoTotalLan` | `QingBaoTotalLanEntity` | `QingBaoTotalLanReadOnly` | `QingBaoTotalLanVO` | `IQingBaoTotalLanService` | 0 |
| 报告模板（TYPE） | `BaoGaoMoBan` | `BaoGaoMoBanEntity` | `BaoGaoMoBanReadOnly` | `BaoGaoMoBanVO` | — | 5 |
| 专题配置（TYPE） | `ZhuanTiPeiZhi` | `ZhuanTiPeiZhiEntity` | `ZhuanTiPeiZhiReadOnly` | `ZhuanTiPeiZhiVO` | `IZhuanTiPeiZhiService` | 0 |
| 地理点位（TYPE） | `GeoPoint` | `GeoPointEntity` | `GeoPointReadOnly` | `GeoPointVO` | — | 3 |
| session列表（TYPE） | `Sessionlb3` | `Sessionlb3Entity` | `Sessionlb3ReadOnly` | `Sessionlb3VO` | — | 4 |
| 智能问答会话（TYPE） | `ZhiNengWenDaHuiHua` | `ZhiNengWenDaHuiHuaEntity` | `ZhiNengWenDaHuiHuaReadOnly` | `ZhiNengWenDaHuiHuaVO` | — | 6 |
| 作战计划（TYPE） | `CombatPlan` | `CombatPlanEntity` | `CombatPlanReadOnly` | `CombatPlanVO` | — | 4 |
| 文件信息（TYPE） | `FileInfo` | `FileInfoEntity` | `FileInfoReadOnly` | `FileInfoVO` | — | 6 |
| 路线样式（TYPE） | `RouteYangShi` | `RouteYangShiEntity` | `RouteYangShiReadOnly` | `RouteYangShiVO` | — | 7 |
| 报告（TYPE） | `BaoGao` | `BaoGaoEntity` | `BaoGaoReadOnly` | `BaoGaoVO` | — | 10 |
| 点位样式（TYPE） | `PointYangShi` | `PointYangShiEntity` | `PointYangShiReadOnly` | `PointYangShiVO` | — | 8 |
| 检索（TYPE） | `JianSuo` | `JianSuoEntity` | `JianSuoReadOnly` | `JianSuoVO` | — | 6 |
| 外网大模型服务（TYPE） | `WaiWangDaMoXingService` | `WaiWangDaMoXingServiceEntity` | `WaiWangDaMoXingServiceReadOnly` | `WaiWangDaMoXingServiceVO` | `IWaiWangDaMoXingServiceService` | 0 |
| agent列表（TYPE） | `Agentlb3` | `Agentlb3Entity` | `Agentlb3ReadOnly` | `Agentlb3VO` | — | 6 |
| 水面舰艇单元（TYPE） | `WaterSurfaceJianTingDanYuan` | `WaterSurfaceJianTingDanYuanEntity` | `WaterSurfaceJianTingDanYuanReadOnly` | `WaterSurfaceJianTingDanYuanVO` | — | 23 |
| 默认场景（SCENE） | `DefaultScene` | `DefaultSceneEntity` | `DefaultSceneReadOnly` | `DefaultSceneVO` | — | 61 |
| 使用模板（ASSOCIATION） | `ShiYongMoBan` | `ShiYongMoBanEntity` | `ShiYongMoBanReadOnly` | `ShiYongMoBanVO` | — | 2 |
| 属于推送规则（ASSOCIATION） | `ShuYuTuiSongGuiZe` | `ShuYuTuiSongGuiZeEntity` | `ShuYuTuiSongGuiZeReadOnly` | `ShuYuTuiSongGuiZeVO` | — | 2 |
| 属于定时任务（ASSOCIATION） | `ShuYuDingShiTask` | `ShuYuDingShiTaskEntity` | `ShuYuDingShiTaskReadOnly` | `ShuYuDingShiTaskVO` | — | 2 |

### 2.1 成员对照（中文原名 → 英文成员 → 类型 / 单位 / 初始值）

**问题列表**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 问题内容 | `wenTiContent` | `getWenTiContent()` / `setWenTiContent(v, ctx)` | BASE |  |  |
| 用户角色 | `yongHuJiaoSe` | `getYongHuJiaoSe()` / `setYongHuJiaoSe(v, ctx)` | BASE |  |  |

**地理路线**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 坐标组 | `coordinateGroup` | `getCoordinateGroup()` / `setCoordinateGroup(v, ctx)` | LIST |  |  |

**关键词**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 关键词ID | `guanKeyCiId` | `getGuanKeyCiId()` / `setGuanKeyCiId(v, ctx)` | BASE |  |  |
| 关键词内容 | `guanKeyCiContent` | `getGuanKeyCiContent()` / `setGuanKeyCiContent(v, ctx)` | BASE |  |  |
| 所属报告 | `suoShuBaoGao` | `getSuoShuBaoGao()` / `setSuoShuBaoGao(v, ctx)` | BASE |  |  |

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

**结果信息清单**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 结果信息 | `resultInfo` | `getResultInfo()` / `setResultInfo(v, ctx)` | REF |  |  |
| 结束原因 | `endOriginalYin` | `getEndOriginalYin()` / `setEndOriginalYin(v, ctx)` | BASE |  |  |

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

**报告模板配置**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 节点ID | `jieDianId` | `getJieDianId()` / `setJieDianId(v, ctx)` | BASE |  |  |
| 父节点ID | `fuJieDianId` | `getFuJieDianId()` / `setFuJieDianId(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 所属专题ID | `suoShuZhuanTiId` | `getSuoShuZhuanTiId()` / `setSuoShuZhuanTiId(v, ctx)` | BASE |  |  |
| 顺序 | `shunXu` | `getShunXu()` / `setShunXu(v, ctx)` | BASE |  |  |
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 列定义 | `lieDingYi` | `getLieDingYi()` / `setLieDingYi(v, ctx)` | BASE |  |  |
| 生成要求 | `generateYaoQiu` | `getGenerateYaoQiu()` / `setGenerateYaoQiu(v, ctx)` | BASE |  |  |
| 层级 | `cengJi` | `getCengJi()` / `setCengJi(v, ctx)` | BASE |  |  |
| 编码 | `bianMa` | `getBianMa()` / `setBianMa(v, ctx)` | BASE |  |  |
| 说明 | `shuoMing` | `getShuoMing()` / `setShuoMing(v, ctx)` | BASE |  |  |
| 生成方式 | `generateFangShi` | `getGenerateFangShi()` / `setGenerateFangShi(v, ctx)` | BASE |  |  |
| 数据来源 | `shuJuLaiYuan` | `getShuJuLaiYuan()` / `setShuJuLaiYuan(v, ctx)` | BASE |  |  |
| 所属专题 | `suoShuZhuanTi` | `getSuoShuZhuanTi()` / `setSuoShuZhuanTi(v, ctx)` | BASE |  |  |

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

**证据**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 所属报告 | `suoShuBaoGao` | `getSuoShuBaoGao()` / `setSuoShuBaoGao(v, ctx)` | BASE |  |  |
| 采集时间 | `caiJiTime` | `getCaiJiTime()` / `setCaiJiTime(v, ctx)` | BASE |  |  |
| 发布时间 | `faBuTime` | `getFaBuTime()` / `setFaBuTime(v, ctx)` | BASE |  |  |
| 证据描述 | `zhengJuMiaoShu` | `getZhengJuMiaoShu()` / `setZhengJuMiaoShu(v, ctx)` | BASE |  |  |
| 引用数据源 | `yinYongShuJuYuan` | `getYinYongShuJuYuan()` / `setYinYongShuJuYuan(v, ctx)` | BASE |  |  |
| 原文链接 | `originalWenLianJie` | `getOriginalWenLianJie()` / `setOriginalWenLianJie(v, ctx)` | BASE |  |  |
| 原文快照 | `originalWenKuaiZhao` | `getOriginalWenKuaiZhao()` / `setOriginalWenKuaiZhao(v, ctx)` | BASE |  |  |
| 证据ID | `zhengJuId` | `getZhengJuId()` / `setZhengJuId(v, ctx)` | BASE |  |  |

**session列表**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| agent名称 | `agentName` | `getAgentName()` / `setAgentName(v, ctx)` | BASE |  |  |
| 创建时间 | `createTime` | `getCreateTime()` / `setCreateTime(v, ctx)` | BASE |  |  |
| 会话状态 | `huiHuaState` | `getHuiHuaState()` / `setHuiHuaState(v, ctx)` | BASE |  |  |
| 会话id | `huiHuaId` | `getHuiHuaId()` / `setHuiHuaId(v, ctx)` | BASE |  |  |

**session列表**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| agent名称 | `agentName` | `getAgentName()` / `setAgentName(v, ctx)` | BASE |  |  |
| 创建时间 | `createTime` | `getCreateTime()` / `setCreateTime(v, ctx)` | BASE |  |  |
| 会话状态 | `huiHuaState` | `getHuiHuaState()` / `setHuiHuaState(v, ctx)` | BASE |  |  |
| 会话id | `huiHuaId` | `getHuiHuaId()` / `setHuiHuaId(v, ctx)` | BASE |  |  |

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

**数据源**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 数据源ID | `shuJuYuanId` | `getShuJuYuanId()` / `setShuJuYuanId(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 域名链接 | `yuMingLianJie` | `getYuMingLianJie()` / `setYuMingLianJie(v, ctx)` | BASE |  |  |
| 采集频率限制 | `caiJiPinLvXianZhi` | `getCaiJiPinLvXianZhi()` / `setCaiJiPinLvXianZhi(v, ctx)` | BASE |  |  |

**事件推送规则**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 事件推送规则ID | `shiJianTuiSongGuiZeId` | `getShiJianTuiSongGuiZeId()` / `setShiJianTuiSongGuiZeId(v, ctx)` | BASE |  |  |
| 规则名称 | `guiZeName` | `getGuiZeName()` / `setGuiZeName(v, ctx)` | BASE |  |  |
| 所属专题 | `suoShuZhuanTi` | `getSuoShuZhuanTi()` / `setSuoShuZhuanTi(v, ctx)` | BASE |  |  |
| 事件描述 | `shiJianMiaoShu` | `getShiJianMiaoShu()` / `setShiJianMiaoShu(v, ctx)` | BASE |  |  |
| 上次执行日期 | `shangCiExecuteRiQi` | `getShangCiExecuteRiQi()` / `setShangCiExecuteRiQi(v, ctx)` | BASE |  |  |
| 所属专题ID | `suoShuZhuanTiId` | `getSuoShuZhuanTiId()` / `setSuoShuZhuanTiId(v, ctx)` | BASE |  |  |

**定时报告任务**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 定时报告任务ID | `dingShiBaoGaoTaskId` | `getDingShiBaoGaoTaskId()` / `setDingShiBaoGaoTaskId(v, ctx)` | BASE |  |  |
| 任务名称 | `taskName` | `getTaskName()` / `setTaskName(v, ctx)` | BASE |  |  |
| 所属专题 | `suoShuZhuanTi` | `getSuoShuZhuanTi()` / `setSuoShuZhuanTi(v, ctx)` | BASE |  |  |
| 执行日期 | `executeRiQi` | `getExecuteRiQi()` / `setExecuteRiQi(v, ctx)` | BASE |  |  |
| 执行时间 | `executeTime` | `getExecuteTime()` / `setExecuteTime(v, ctx)` | BASE |  |  |
| 补充要求 | `buChongYaoQiu` | `getBuChongYaoQiu()` / `setBuChongYaoQiu(v, ctx)` | BASE |  |  |
| 接收范围 | `jieShouFanWei` | `getJieShouFanWei()` / `setJieShouFanWei(v, ctx)` | BASE |  |  |
| 创建人 | `createRen` | `getCreateRen()` / `setCreateRen(v, ctx)` | BASE |  |  |
| 上次执行日期 | `shangCiExecuteRiQi` | `getShangCiExecuteRiQi()` / `setShangCiExecuteRiQi(v, ctx)` | BASE |  |  |
| 启用状态 | `qiYongState` | `getQiYongState()` / `setQiYongState(v, ctx)` | BASE |  |  |
| 所属专题ID | `suoShuZhuanTiId` | `getSuoShuZhuanTiId()` / `setSuoShuZhuanTiId(v, ctx)` | BASE |  |  |

**通知**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 通知ID | `tongZhiId` | `getTongZhiId()` / `setTongZhiId(v, ctx)` | BASE |  |  |
| 接收人 | `jieShouRen` | `getJieShouRen()` / `setJieShouRen(v, ctx)` | BASE |  |  |
| 关联对象 | `relationObject` | `getRelationObject()` / `setRelationObject(v, ctx)` | BASE |  |  |
| 内容 | `content` | `getContent()` / `setContent(v, ctx)` | BASE |  |  |
| 发送时间 | `faSongTime` | `getFaSongTime()` / `setFaSongTime(v, ctx)` | BASE |  |  |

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

**专题**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 专题ID | `zhuanTiId` | `getZhuanTiId()` / `setZhuanTiId(v, ctx)` | BASE |  |  |
| 专题名称 | `zhuanTiName` | `getZhuanTiName()` / `setZhuanTiName(v, ctx)` | BASE |  |  |
| 描述 | `miaoShu` | `getMiaoShu()` / `setMiaoShu(v, ctx)` | BASE |  |  |
| 创建人 | `createRen` | `getCreateRen()` / `setCreateRen(v, ctx)` | BASE |  |  |
| 报告模板要求 | `baoGaoMoBanYaoQiu` | `getBaoGaoMoBanYaoQiu()` / `setBaoGaoMoBanYaoQiu(v, ctx)` | BASE |  |  |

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

**会话记录管理**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 会话记录列表 | `sessionRecordList` | `getSessionRecordList()` / `setSessionRecordList(v, ctx)` | LIST |  |  |
| 会话数据 | `huiHuaShuJu` | `getHuiHuaShuJu()` / `setHuiHuaShuJu(v, ctx)` | BASE |  |  |

**结果信息**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 回答内容 | `huiDaContent` | `getHuiDaContent()` / `setHuiDaContent(v, ctx)` | BASE |  |  |

**返回结果**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 结果信息清单 | `resultInfoQingDan` | `getResultInfoQingDan()` / `setResultInfoQingDan(v, ctx)` | LIST |  |  |
| 批次号 | `batchNo` | `getBatchNo()` / `setBatchNo(v, ctx)` | BASE |  |  |

**agent列表**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 版本 | `banBen` | `getBanBen()` / `setBanBen(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 是否可用 | `available` | `isAvailable()` / `setAvailable(v, ctx)` | BASE |  |  |
| 默认模型 | `moRenMoXing` | `getMoRenMoXing()` / `setMoRenMoXing(v, ctx)` | BASE |  |  |
| 显示名称 | `xianShiName` | `getXianShiName()` / `setXianShiName(v, ctx)` | BASE |  |  |
| 支持能力 | `zhiChiCapacity` | `getZhiChiCapacity()` / `setZhiChiCapacity(v, ctx)` | LIST |  |  |

**agent列表**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 版本 | `banBen` | `getBanBen()` / `setBanBen(v, ctx)` | BASE |  |  |
| 名称 | `name` | `getName()` / `setName(v, ctx)` | BASE |  |  |
| 是否可用 | `available` | `isAvailable()` / `setAvailable(v, ctx)` | BASE |  |  |
| 默认模型 | `moRenMoXing` | `getMoRenMoXing()` / `setMoRenMoXing(v, ctx)` | BASE |  |  |
| 显示名称 | `xianShiName` | `getXianShiName()` / `setXianShiName(v, ctx)` | BASE |  |  |
| 支持能力 | `zhiChiCapacity` | `getZhiChiCapacity()` / `setZhiChiCapacity(v, ctx)` | LIST |  |  |

**报告模板**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 模板ID | `moBanId` | `getMoBanId()` / `setMoBanId(v, ctx)` | BASE |  |  |
| 结构名称 | `jieGouName` | `getJieGouName()` / `setJieGouName(v, ctx)` | BASE |  |  |
| 章节顺序 | `zhangJieShunXu` | `getZhangJieShunXu()` / `setZhangJieShunXu(v, ctx)` | BASE |  |  |
| 所属专题 | `suoShuZhuanTi` | `getSuoShuZhuanTi()` / `setSuoShuZhuanTi(v, ctx)` | BASE |  |  |
| 是否可配置 | `shiFouKePeiZhi` | `getShiFouKePeiZhi()` / `setShiFouKePeiZhi(v, ctx)` | BASE |  |  |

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

**智能问答会话**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 会话ID | `huiHuaId` | `getHuiHuaId()` / `setHuiHuaId(v, ctx)` | BASE |  |  |
| 提问人 | `tiWenRen` | `getTiWenRen()` / `setTiWenRen(v, ctx)` | BASE |  |  |
| 问题 | `wenTi` | `getWenTi()` / `setWenTi(v, ctx)` | BASE |  |  |
| 选择专题 | `xuanZeZhuanTi` | `getXuanZeZhuanTi()` / `setXuanZeZhuanTi(v, ctx)` | BASE |  |  |
| 生成报告 | `generateBaoGao` | `getGenerateBaoGao()` / `setGenerateBaoGao(v, ctx)` | BASE |  |  |
| 提问时间 | `tiWenTime` | `getTiWenTime()` / `setTiWenTime(v, ctx)` | BASE |  |  |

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
| 类型 | `type` | `getType()` / `setType(v, ctx)` | BASE |  |  |
| 大小 | `size` | `getSize()` / `setSize(v, ctx)` | BASE |  |  |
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

**报告**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 报告ID | `baoGaoId` | `getBaoGaoId()` / `setBaoGaoId(v, ctx)` | BASE |  |  |
| 标题 | `biaoTi` | `getBiaoTi()` / `setBiaoTi(v, ctx)` | BASE |  |  |
| 正文 | `zhengWen` | `getZhengWen()` / `setZhengWen(v, ctx)` | BASE |  |  |
| 摘要 | `zhaiYao` | `getZhaiYao()` / `setZhaiYao(v, ctx)` | BASE |  |  |
| 生成时间 | `generateTime` | `getGenerateTime()` / `setGenerateTime(v, ctx)` | BASE |  |  |
| 所属时间 | `suoShuTime` | `getSuoShuTime()` / `setSuoShuTime(v, ctx)` | BASE |  |  |
| 创建人 | `createRen` | `getCreateRen()` / `setCreateRen(v, ctx)` | BASE |  |  |
| 所属专题 | `suoShuZhuanTi` | `getSuoShuZhuanTi()` / `setSuoShuZhuanTi(v, ctx)` | BASE |  |  |
| 报告任务ID | `baoGaoTaskId` | `getBaoGaoTaskId()` / `setBaoGaoTaskId(v, ctx)` | BASE |  |  |
| 任务类型 | `taskType` | `getTaskType()` / `setTaskType(v, ctx)` | BASE |  |  |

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

**检索**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 检索ID | `jianSuoId` | `getJianSuoId()` / `setJianSuoId(v, ctx)` | BASE |  |  |
| 检索人 | `jianSuoRen` | `getJianSuoRen()` / `setJianSuoRen(v, ctx)` | BASE |  |  |
| 检索词 | `jianSuoCi` | `getJianSuoCi()` / `setJianSuoCi(v, ctx)` | BASE |  |  |
| 所属专题 | `suoShuZhuanTi` | `getSuoShuZhuanTi()` / `setSuoShuZhuanTi(v, ctx)` | BASE |  |  |
| 检索时间 | `jianSuoTime` | `getJianSuoTime()` / `setJianSuoTime(v, ctx)` | BASE |  |  |
| 结果数量 | `resultCount` | `getResultCount()` / `setResultCount(v, ctx)` | BASE |  |  |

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

**默认场景**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 报告ID | `baoGaoId` | `getBaoGaoId()` / `setBaoGaoId(v, ctx)` | BASE |  |  |
| 智能问答报告1 | `zhiNengWenDaBaoGao1` | `getZhiNengWenDaBaoGao1()` / `setZhiNengWenDaBaoGao1(v, ctx)` | REF |  |  |
| 用户提出问题 | `yongHuTiChuWenTi` | `getYongHuTiChuWenTi()` / `setYongHuTiChuWenTi(v, ctx)` | BASE |  |  |
| 问答思考内容 | `wenDaSiKaoContent` | `getWenDaSiKaoContent()` / `setWenDaSiKaoContent(v, ctx)` | BASE |  |  |
| 专题名称 | `zhuanTiName` | `getZhuanTiName()` / `setZhuanTiName(v, ctx)` | BASE |  |  |
| 专题简介 | `zhuanTiJianJie` | `getZhuanTiJianJie()` / `setZhuanTiJianJie(v, ctx)` | BASE |  |  |
| 专题列表 | `zhuanTiList` | `getZhuanTiList()` / `setZhuanTiList(v, ctx)` | LIST |  |  |
| 创建定时报告任务 | `createDingShiBaoGaoTask` | `getCreateDingShiBaoGaoTask()` / `setCreateDingShiBaoGaoTask(v, ctx)` | REF |  |  |
| 定时报告任务列表 | `dingShiBaoGaoTaskList` | `getDingShiBaoGaoTaskList()` / `setDingShiBaoGaoTaskList(v, ctx)` | LIST |  |  |
| 热点事件列表 | `reDianShiJianList` | `getReDianShiJianList()` / `setReDianShiJianList(v, ctx)` | LIST |  |  |
| 创建事件推送规则 | `createShiJianTuiSongGuiZe` | `getCreateShiJianTuiSongGuiZe()` / `setCreateShiJianTuiSongGuiZe(v, ctx)` | REF |  |  |
| 事件推送规则列表 | `shiJianTuiSongGuiZeList` | `getShiJianTuiSongGuiZeList()` / `setShiJianTuiSongGuiZeList(v, ctx)` | LIST |  |  |
| 每日报告列表数据 | `meiRiBaoGaoListShuJu` | `getMeiRiBaoGaoListShuJu()` / `setMeiRiBaoGaoListShuJu(v, ctx)` | LIST |  |  |
| 报告详情数据 | `baoGaoXiangQingShuJu` | `getBaoGaoXiangQingShuJu()` / `setBaoGaoXiangQingShuJu(v, ctx)` | REF |  |  |
| 会话记录管理1 | `sessionRecordManager1` | `getSessionRecordManager1()` / `setSessionRecordManager1(v, ctx)` | REF |  |  |
| 思考过程 | `siKaoProcedure` | `getSiKaoProcedure()` / `setSiKaoProcedure(v, ctx)` | BASE |  |  |
| 当前会话ID | `currentHuiHuaId` | `getCurrentHuiHuaId()` / `setCurrentHuiHuaId(v, ctx)` | BASE |  |  |
| 情报总览1 | `qingBaoTotalLan1` | `getQingBaoTotalLan1()` / `setQingBaoTotalLan1(v, ctx)` | REF |  |  |
| 热点事件推送数量 | `reDianShiJianTuiSongCount` | `getReDianShiJianTuiSongCount()` / `setReDianShiJianTuiSongCount(v, ctx)` | BASE |  |  |
| 本月已生成报告书数量 | `benYueAlreadyGenerateBaoGaoShuCount` | `getBenYueAlreadyGenerateBaoGaoShuCount()` / `setBenYueAlreadyGenerateBaoGaoShuCount(v, ctx)` | BASE |  |  |
| 监控专题数量 | `jianKongZhuanTiCount` | `getJianKongZhuanTiCount()` / `setJianKongZhuanTiCount(v, ctx)` | BASE |  |  |
| 本日新增情报数量 | `benRiNewZengQingBaoCount` | `getBenRiNewZengQingBaoCount()` / `setBenRiNewZengQingBaoCount(v, ctx)` | BASE |  |  |
| 专题配置1 | `zhuanTiPeiZhi1` | `getZhuanTiPeiZhi1()` / `setZhuanTiPeiZhi1(v, ctx)` | REF |  |  |
| 专题ID | `zhuanTiId` | `getZhuanTiId()` / `setZhuanTiId(v, ctx)` | BASE |  |  |
| 修改专题ID | `xiuGaiZhuanTiId` | `getXiuGaiZhuanTiId()` / `setXiuGaiZhuanTiId(v, ctx)` | BASE |  |  |
| 修改专题名称 | `xiuGaiZhuanTiName` | `getXiuGaiZhuanTiName()` / `setXiuGaiZhuanTiName(v, ctx)` | BASE |  |  |
| 修改专题要求 | `xiuGaiZhuanTiYaoQiu` | `getXiuGaiZhuanTiYaoQiu()` / `setXiuGaiZhuanTiYaoQiu(v, ctx)` | BASE |  |  |
| 模板专题ID | `moBanZhuanTiId` | `getMoBanZhuanTiId()` / `setMoBanZhuanTiId(v, ctx)` | BASE |  |  |
| 专题详情 | `zhuanTiXiangQing` | `getZhuanTiXiangQing()` / `setZhuanTiXiangQing(v, ctx)` | REF |  |  |
| 报告模板配置数据 | `baoGaoMoBanPeiZhiShuJu` | `getBaoGaoMoBanPeiZhiShuJu()` / `setBaoGaoMoBanPeiZhiShuJu(v, ctx)` | LIST |  |  |
| 新增报告模板配置 | `newZengBaoGaoMoBanPeiZhi` | `getNewZengBaoGaoMoBanPeiZhi()` / `setNewZengBaoGaoMoBanPeiZhi(v, ctx)` | REF |  |  |
| 修改模板专题ID | `xiuGaiMoBanZhuanTiId` | `getXiuGaiMoBanZhuanTiId()` / `setXiuGaiMoBanZhuanTiId(v, ctx)` | BASE |  |  |
| 修改报告模板配置 | `xiuGaiBaoGaoMoBanPeiZhi` | `getXiuGaiBaoGaoMoBanPeiZhi()` / `setXiuGaiBaoGaoMoBanPeiZhi(v, ctx)` | REF |  |  |
| 节点ID | `jieDianId` | `getJieDianId()` / `setJieDianId(v, ctx)` | BASE |  |  |
| 模板配置所属专题ID | `moBanPeiZhiSuoShuZhuanTiId` | `getMoBanPeiZhiSuoShuZhuanTiId()` / `setMoBanPeiZhiSuoShuZhuanTiId(v, ctx)` | BASE |  |  |
| 报告中心列表 | `baoGaoZhongXinList` | `getBaoGaoZhongXinList()` / `setBaoGaoZhongXinList(v, ctx)` | LIST |  |  |
| 热点舆情列表 | `reDianYuQingList` | `getReDianYuQingList()` / `setReDianYuQingList(v, ctx)` | LIST |  |  |
| 报告生成配置1 | `baoGaoGeneratePeiZhi1` | `getBaoGaoGeneratePeiZhi1()` / `setBaoGaoGeneratePeiZhi1(v, ctx)` | REF |  |  |
| 事件ID | `shiJianId` | `getShiJianId()` / `setShiJianId(v, ctx)` | BASE |  |  |
| 事件状态 | `shiJianState` | `getShiJianState()` / `setShiJianState(v, ctx)` | BASE |  |  |
| 任务ID | `taskId` | `getTaskId()` / `setTaskId(v, ctx)` | BASE |  |  |
| 任务状态 | `taskState` | `getTaskState()` / `setTaskState(v, ctx)` | BASE |  |  |
| 任务详情ID | `taskXiangQingId` | `getTaskXiangQingId()` / `setTaskXiangQingId(v, ctx)` | BASE |  |  |
| 定时报告任务详情 | `dingShiBaoGaoTaskXiangQing` | `getDingShiBaoGaoTaskXiangQing()` / `setDingShiBaoGaoTaskXiangQing(v, ctx)` | REF |  |  |
| 规则详情ID | `guiZeXiangQingId` | `getGuiZeXiangQingId()` / `setGuiZeXiangQingId(v, ctx)` | BASE |  |  |
| 事件推送规则详情 | `shiJianTuiSongGuiZeXiangQing` | `getShiJianTuiSongGuiZeXiangQing()` / `setShiJianTuiSongGuiZeXiangQing(v, ctx)` | REF |  |  |
| 删除规则ID | `shanChuGuiZeId` | `getShanChuGuiZeId()` / `setShanChuGuiZeId(v, ctx)` | BASE |  |  |
| 删除任务ID | `shanChuTaskId` | `getShanChuTaskId()` / `setShanChuTaskId(v, ctx)` | BASE |  |  |
| 修改规则ID | `xiuGaiGuiZeId` | `getXiuGaiGuiZeId()` / `setXiuGaiGuiZeId(v, ctx)` | BASE |  |  |
| 事件修改内容 | `shiJianXiuGaiContent` | `getShiJianXiuGaiContent()` / `setShiJianXiuGaiContent(v, ctx)` | BASE |  |  |
| 修改任务ID | `xiuGaiTaskId` | `getXiuGaiTaskId()` / `setXiuGaiTaskId(v, ctx)` | BASE |  |  |
| 修改定时报告任务 | `xiuGaiDingShiBaoGaoTask` | `getXiuGaiDingShiBaoGaoTask()` / `setXiuGaiDingShiBaoGaoTask(v, ctx)` | REF |  |  |
| 模板生成要求 | `moBanGenerateYaoQiu` | `getMoBanGenerateYaoQiu()` / `setMoBanGenerateYaoQiu(v, ctx)` | BASE |  |  |
| AI修改配置专题ID | `aiXiuGaiPeiZhiZhuanTiId` | `getAiXiuGaiPeiZhiZhuanTiId()` / `setAiXiuGaiPeiZhiZhuanTiId(v, ctx)` | BASE |  |  |
| AI修改配置专题名称 | `aiXiuGaiPeiZhiZhuanTiName` | `getAiXiuGaiPeiZhiZhuanTiName()` / `setAiXiuGaiPeiZhiZhuanTiName(v, ctx)` | BASE |  |  |
| AI修改配置描述 | `aiXiuGaiPeiZhiMiaoShu` | `getAiXiuGaiPeiZhiMiaoShu()` / `setAiXiuGaiPeiZhiMiaoShu(v, ctx)` | BASE |  |  |
| AI会话ID | `aiHuiHuaId` | `getAiHuiHuaId()` / `setAiHuiHuaId(v, ctx)` | BASE |  |  |
| AI思考过程 | `aiSiKaoProcedure` | `getAiSiKaoProcedure()` / `setAiSiKaoProcedure(v, ctx)` | BASE |  |  |
| AI问答结果 | `aiWenDaResult` | `getAiWenDaResult()` / `setAiWenDaResult(v, ctx)` | BASE |  |  |
| AI会话记录管理 | `aiSessionRecordManager` | `getAiSessionRecordManager()` / `setAiSessionRecordManager(v, ctx)` | REF |  |  |
| 情报采集1 | `qingBaoCaiJi1` | `getQingBaoCaiJi1()` / `setQingBaoCaiJi1(v, ctx)` | REF |  |  |

**使用模板**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 专题 | `zhuanTi` | `getZhuanTi()` / `setZhuanTi(v, ctx)` | LIST |  |  |
| 报告模板 | `baoGaoMoBan` | `getBaoGaoMoBan()` / `setBaoGaoMoBan(v, ctx)` | LIST |  |  |

**属于推送规则**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 事件推送规则 | `shiJianTuiSongGuiZe` | `getShiJianTuiSongGuiZe()` / `setShiJianTuiSongGuiZe(v, ctx)` | LIST |  |  |
| 专题 | `zhuanTi` | `getZhuanTi()` / `setZhuanTi(v, ctx)` | LIST |  |  |

**属于定时任务**

| 中文原名 | 英文成员 | 访问方法 | 种类 | 单位 | 默认值 |
|---|---|---|---|---|---|
| 定时报告任务 | `dingShiBaoGaoTask` | `getDingShiBaoGaoTask()` / `setDingShiBaoGaoTask(v, ctx)` | LIST |  |  |
| 专题 | `zhuanTi` | `getZhuanTi()` / `setZhuanTi(v, ctx)` | LIST |  |  |

## 3. 枚举状态表

| 枚举 | 状态（画布顺序） | 初始状态 |
|---|---|---|
| 权威级别（`QuanWeiJiBieEnum`） |  |  |
| 已读状态（`AlreadyDuStateEnum`） |  |  |
| 问答状态（`WenDaStateEnum`） |  |  |
| 重复抑制（`ZhongFuYiZhiEnum`） |  |  |
| 通用状态（`TongYongStateEnum`） |  |  |
| 检测频率（`JianCePinLvEnum`） |  |  |
| 数据源类型（`ShuJuYuanTypeEnum`） |  |  |
| 触发后动作（`ChuFaHouDongZuoEnum`） |  |  |
| 关注级别（`GuanZhuJiBieEnum`） |  |  |
| 来源类型（`LaiYuanTypeEnum`） |  |  |
| 置信度（`ZhiXinDuEnum`） |  |  |
| 通知类型（`TongZhiTypeEnum`） |  |  |
| 合规状态（`HeGuiStateEnum`） |  |  |
| 报告状态（`BaoGaoStateEnum`） |  |  |
| 检索范围（`JianSuoFanWeiEnum`） |  |  |
| 是否（`ShiFouEnum`） |  |  |
| 空间类型（`KongJianTypeEnum`） | 点位 `POINT` / 路线 `ROUTE` / 圆形区域 `YUAN_XING_AREA` / 多边形区域 `DUO_BIAN_XING_AREA` | 点位 |
| 线条类型（`XianTiaoTypeEnum`） | 实线 `SHI_XIAN` / 虚线 `XU_XIAN` | 实线 |
| 报告类型（`BaoGaoTypeEnum`） |  |  |

## 4. 过程契约摘要（入参 / 出参 / 耗时 / 节点数）

| 宿主 | 过程中文原名 | 状态机类 | 耗时 | 入参 | 出参 | 节点数 |
|---|---|---|---|---|---|---|
| 文件类型 | 判断文件是否存在 | `FileTypeFileExistsProcessTask` | 瞬时 | — | 是否存在:boolean | 1 |
| 专题配置 | 删除专题 | `ZhuanTiPeiZhiShanChuZhuanTiProcessTask` | 瞬时 | 专题ID:java.lang.String | — | 1 |
| 情报总览 | 查询当天的报告列表 | `QingBaoTotalLanChaXunDangDayDeBaoGaoListProcessTask` | 瞬时 | — | 报告1:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity> | 0 |
| 专题配置 | 删除专题模板配置数据 | `ZhuanTiPeiZhiShanChuZhuanTiMoBanPeiZhiShuJuProcessTask` | 瞬时 | 节点ID:java.lang.String | — | 2 |
| 独立过程 | 查询每日报告详情 | `ChaXunMeiRiBaoGaoXiangQingProcessTask` | 瞬时 | 报告ID:java.lang.String | 报告1:com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity | 1 |
| 报告生成配置 | 删除定期报告任务 | `BaoGaoGeneratePeiZhiShanChuDingQiBaoGaoTaskProcessTask` | 瞬时 | 任务ID:java.lang.String | — | 1 |
| 文件类型 | 判断是否为空文件 | `FileTypeIsEmptyFileProcessTask` | 瞬时 | — | 是否为空:boolean | 1 |
| 报告生成配置 | 定期报告任务 | `BaoGaoGeneratePeiZhiDingQiBaoGaoTaskProcessTask` | 瞬时 | — | 定时报告任务1:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity> | 0 |
| 报告生成配置 | 定期报告任务详情 | `BaoGaoGeneratePeiZhiDingQiBaoGaoTaskXiangQingProcessTask` | 瞬时 | 任务ID:java.lang.String | 定时报告任务1:com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity | 1 |
| 情报总览 | 报告中心列表 | `QingBaoTotalLanBaoGaoZhongXinListProcessTask` | 瞬时 | — | 报告1:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity> | 0 |
| 专题配置 | 加载专题列表 | `ZhuanTiPeiZhiJiaZaiZhuanTiListProcessTask` | 瞬时 | — | 专题1:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity> | 0 |
| 专题配置 | 修改专题模板配置数据 | `ZhuanTiPeiZhiXiuGaiZhuanTiMoBanPeiZhiShuJuProcessTask` | 耗时 | 报告模板配置1:com.groma.models.infohubv1ffda3779.model.entity.api.BaoGaoMoBanPeiZhiReadOnly，专题ID:java.lang.String | — | 4 |
| 独立过程 | 查询事件推送规则 | `ChaXunShiJianTuiSongGuiZeProcessTask` | 瞬时 | — | 事件推送规则1:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity> | 0 |
| 智能问答报告 | 问答过程 | `ZhiNengWenDaBaoGaoWenDaProcedureProcessTask` | 耗时 | 会话记录管理1:com.groma.models.infohubv1ffda3779.model.entity.SessionRecordManagerEntity，会话ID:java.lang.String，用户问题:java.lang.String，提示词:java.lang.String | 思考过程:java.lang.String，问答结果:java.lang.String | 16 |
| 独立过程 | 查询定期报告任务 | `ChaXunDingQiBaoGaoTaskProcessTask` | 瞬时 | — | 定时报告任务1:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity> | 0 |
| 报告生成配置 | 启用或者停用定期报告任务 | `BaoGaoGeneratePeiZhiQiYongHuoZheTingYongDingQiBaoGaoTaskProcessTask` | 瞬时 | 任务ID:java.lang.String，状态:java.lang.String | — | 2 |
| 报告生成配置 | 启用或者停用事件推送规则 | `BaoGaoGeneratePeiZhiQiYongHuoZheTingYongShiJianTuiSongGuiZeProcessTask` | 瞬时 | 事件ID:java.lang.String，状态:java.lang.String | — | 2 |
| 独立过程 | 事件规则 | `ShiJianGuiZeProcessTask` | 耗时 | 专题和对应的模板文本:java.lang.String | — | 11 |
| 情报总览 | 监控专题 | `QingBaoTotalLanJianKongZhuanTiProcessTask` | 瞬时 | — | 专题数量:java.lang.String | 1 |
| 报告生成配置 | 事件推送规则详情 | `BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeXiangQingProcessTask` | 瞬时 | 规则ID:java.lang.String | 事件推送规则1:com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity | 1 |
| 文件类型 | 文件初始化 | `FileTypeFileInitProcessTask` | 瞬时 | — | — | 7 |
| 独立过程 | 定时报告任务采集 | `DingShiBaoGaoTaskCaiJiProcessTask` | 耗时 | 专题和对应的模板文本:java.lang.String | — | 11 |
| 会话记录管理 | 进入会话生成状态 | `SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask` | 瞬时 | — | 当前会话记录:com.groma.models.infohubv1ffda3779.model.entity.SessionRecordEntity | 1 |
| 专题配置 | AI修改报告模板配置 | `ZhuanTiPeiZhiAiXiuGaiBaoGaoMoBanPeiZhiProcessTask` | 耗时 | 专题ID:java.lang.String，专题名称:java.lang.String，会话ID:java.lang.String，修改报告模板描述:java.lang.String，会话记录管理1:com.groma.models.infohubv1ffda3779.model.entity.SessionRecordManagerEntity | 问答结果:java.lang.String，思考过程:java.lang.String | 9 |
| 情报总览 | 新增情报数量 | `QingBaoTotalLanNewZengQingBaoCountProcessTask` | 瞬时 | — | 新增情报:java.lang.String | 1 |
| 文件类型 | 读取文本内容 | `FileTypeReadTextContentProcessTask` | 瞬时 | — | 文件内容:java.lang.String | 1 |
| 专题配置 | 加载专题详情 | `ZhuanTiPeiZhiJiaZaiZhuanTiXiangQingProcessTask` | 瞬时 | 专题ID:java.lang.String | 专题1:com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity | 1 |
| 会话记录管理 | 创建会话记录 | `SessionRecordManagerCreateSessionRecordProcessTask` | 瞬时 | 问题:java.lang.String | 当前会话记录:com.groma.models.infohubv1ffda3779.model.entity.SessionRecordEntity | 5 |
| 会话记录管理 | 更新会话过程内容 | `SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask` | 瞬时 | 生成过程内容:java.lang.String | 当前会话记录:com.groma.models.infohubv1ffda3779.model.entity.SessionRecordEntity | 1 |
| 会话记录管理 | 完成会话记录 | `SessionRecordManagerWanChengSessionRecordProcessTask` | 瞬时 | 生成结果内容:java.lang.String | 当前会话记录:com.groma.models.infohubv1ffda3779.model.entity.SessionRecordEntity | 2 |
| 专题配置 | 新增专题 | `ZhuanTiPeiZhiNewZengZhuanTiProcessTask` | 耗时 | 专题名称:java.lang.String，专题要求:java.lang.String，模板生成要求:java.lang.String | — | 6 |
| 独立过程 | 生成每日报告 | `GenerateMeiRiBaoGaoProcessTask` | 耗时 | — | — | 3 |
| 情报总览 | 推送事件 | `QingBaoTotalLanTuiSongShiJianProcessTask` | 瞬时 | — | 事件数量:java.lang.String | 1 |
| 报告生成配置 | 修改定期报告任务 | `BaoGaoGeneratePeiZhiXiuGaiDingQiBaoGaoTaskProcessTask` | 耗时 | 任务ID:java.lang.String，定时报告任务1:com.groma.models.infohubv1ffda3779.model.entity.api.DingShiBaoGaoTaskReadOnly | — | 4 |
| 情报总览 | 查询当天的热点事件 | `QingBaoTotalLanChaXunDangDayDeReDianShiJianProcessTask` | 瞬时 | — | 报告1:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity> | 0 |
| 专题配置 | 新增专题模板配置 | `ZhuanTiPeiZhiNewZengZhuanTiMoBanPeiZhiProcessTask` | 耗时 | 报告模板配置1:com.groma.models.infohubv1ffda3779.model.entity.api.BaoGaoMoBanPeiZhiReadOnly，模板ID:java.lang.String | — | 4 |
| 专题配置 | 修改专题 | `ZhuanTiPeiZhiXiuGaiZhuanTiProcessTask` | 瞬时 | 专题ID:java.lang.String，专题名称:java.lang.String，专题要求:java.lang.String | — | 3 |
| 情报总览 | 已生成报告 | `QingBaoTotalLanAlreadyGenerateBaoGaoProcessTask` | 瞬时 | — | 本月报告数量:java.lang.String | 1 |
| 报告生成配置 | 删除定事件推送规则 | `BaoGaoGeneratePeiZhiShanChuDingShiJianTuiSongGuiZeProcessTask` | 瞬时 | 事件ID:java.lang.String | — | 1 |
| 报告生成配置 | 创建事件推送规则 | `BaoGaoGeneratePeiZhiCreateShiJianTuiSongGuiZeProcessTask` | 耗时 | 事件推送规则1:com.groma.models.infohubv1ffda3779.model.entity.api.ShiJianTuiSongGuiZeReadOnly | — | 5 |
| 报告生成配置 | 事件推送规则 | `BaoGaoGeneratePeiZhiShiJianTuiSongGuiZeProcessTask` | 瞬时 | — | 事件推送规则1:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity> | 0 |
| 情报总览 | 热点与舆情列表 | `QingBaoTotalLanReDianYuYuQingListProcessTask` | 瞬时 | — | 报告1:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity> | 0 |
| 专题配置 | 查询专题模板配置数据 | `ZhuanTiPeiZhiChaXunZhuanTiMoBanPeiZhiShuJuProcessTask` | 瞬时 | 所属专题ID:java.lang.String | 报告模板配置1:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.BaoGaoMoBanPeiZhiEntity> | 1 |
| 报告生成配置 | 修改事件推送规则 | `BaoGaoGeneratePeiZhiXiuGaiShiJianTuiSongGuiZeProcessTask` | 瞬时 | 事件ID:java.lang.String，事件修改内容:java.lang.String | — | 2 |
| 报告生成配置 | 创建定期报告任务 | `BaoGaoGeneratePeiZhiCreateDingQiBaoGaoTaskProcessTask` | 耗时 | 定时报告任务1:com.groma.models.infohubv1ffda3779.model.entity.api.DingShiBaoGaoTaskReadOnly | — | 5 |
| 大模型问答 | 执行回答 | `DaMoXingWenDaExecuteHuiDaProcessTask` | 耗时 | 模型:java.lang.String，问题:java.lang.String | 答案:java.lang.String | 8 |
| 讯汇agent服务 | 获取会话详情 | `InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask` | 耗时 | 会话id:java.lang.String | 创建时间:java.lang.String，工作路径:java.lang.String，agent名称:java.lang.String，上次活跃时间:java.lang.String | 0 |
| 讯汇agent服务 | 中止当前消息 | `InfoHubAgentServiceZhongZhiCurrentXiaoXiProcessTask` | 瞬时 | 会话id:java.lang.String | 是否成功:boolean | 0 |
| 会话记录管理 | 创建一个会话记录 | `SessionRecordManagerCreateYiGeSessionRecordProcessTask` | 瞬时 | — | — | 0 |
| 文件服务 | 读取文本内容 | `FileServiceReadTextContentProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，文件内容:java.lang.String | 0 |
| 讯汇agent服务 | 响应权限请求 | `InfoHubAgentServiceResponseQuanXianQingQiuProcessTask` | 瞬时 | 会话id:java.lang.String，请求id:java.lang.String，原因:java.lang.String，决定(allow/deny):java.lang.String | 结果:boolean | 0 |
| GIS地图服务 | 更新要素面板 | `GisDiTuServiceUpdateYaoSuMianBanProcessTask` | 瞬时 | 标识:java.lang.String，主题:java.lang.String | — | 0 |
| GIS地图服务 | 初始化地图场景 | `GisDiTuServiceChuShiHuaDiTuSceneProcessTask` | 瞬时 | 当前时间:java.lang.String，主题:java.lang.String，是否仅渲染3D模式:java.lang.String，开始时间:java.lang.String，俯仰角度值:double，当前动画速度:double，方向角度值:double，停止时间:java.lang.String，翻滚角度值:double，标识:java.lang.String，中心坐标纬度:double，是否开启时钟动画:java.lang.String，中心坐标高度:double，是否显示太阳:java.lang.String，中心坐标经度:double，是否显示月亮:java.lang.String | — | 0 |
| 讯汇agent服务 | 健康检查 | `InfoHubAgentServiceJianKangJianChaProcessTask` | 瞬时 | 状态:java.lang.String | 时间戳:java.lang.String，状态:java.lang.String，状态:java.lang.String | 0 |
| 讯汇agent服务 | 列出活跃会话 | `InfoHubAgentServiceLieChuHuoYueHuiHuaProcessTask` | 耗时 | — | session列表:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.SessionlbEntity> | 0 |
| 讯汇agent服务 | 列出可用agent | `InfoHubAgentServiceLieChuAvailableAgentProcessTask` | 瞬时 | — | agent列表:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.Agentlb2Entity> | 0 |
| agent服务 | 结束会话 | `AgentServiceEndHuiHuaProcessTask` | 瞬时 | 会话id:java.lang.String | — | 0 |
| 文件服务 | 判断文件是否为空 | `FileServiceIsFileEmptyProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，是否为空:boolean | 0 |
| agent服务 | 列出活跃会话 | `AgentServiceLieChuHuoYueHuiHuaProcessTask` | 瞬时 | — | session列表:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.Sessionlb3Entity> | 0 |
| GIS地图服务 | 更新地图对象位置JSON | `GisDiTuServiceUpdateDiTuObjectPositionJsonProcessTask` | 瞬时 | 标识:java.lang.String，时间坐标:java.lang.String，主题:java.lang.String | — | 0 |
| GIS地图服务 | 停止要素移动 | `GisDiTuServiceStopYaoSuYiDongProcessTask` | 瞬时 | 标识:java.lang.String | — | 0 |
| 会话记录管理 | 生成会话数据 | `SessionRecordManagerGenerateHuiHuaShuJuProcessTask` | 瞬时 | 会话记录列表:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.SessionRecordEntity> | 会话数据:java.lang.String | 0 |
| 文件服务 | 文件初始化 | `FileServiceFileInitProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否成功:boolean，文件信息:com.groma.models.infohubv1ffda3779.model.entity.FileInfoEntity，错误信息:java.lang.String | 0 |
| GIS地图服务 | 设置要素闪烁效果 | `GisDiTuServiceSheZhiYaoSuShanShuoXiaoGuoProcessTask` | 瞬时 | 标识:java.lang.String，主题:java.lang.String，步长:double，最大透明度:double，颜色:java.lang.String，时间:double | — | 0 |
| GIS地图服务 | 清空场景 | `GisDiTuServiceQingKongSceneProcessTask` | 瞬时 | 主题:java.lang.String | — | 0 |
| agent服务 | 列出可用agent | `AgentServiceLieChuAvailableAgentProcessTask` | 瞬时 | — | agent列表:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.Agentlb3Entity> | 0 |
| GIS地图服务 | 地图动画控制 | `GisDiTuServiceDiTuDongHuaKongZhiProcessTask` | 瞬时 | 控制类型:java.lang.String | — | 0 |
| 讯汇agent服务 | 创建会话 | `InfoHubAgentServiceCreateHuiHuaProcessTask` | 瞬时 | agent名称:java.lang.String，工作路径:java.lang.String | sessionId:java.lang.String，状态:java.lang.String，时间戳:java.lang.String | 0 |
| 讯汇agent服务 | 创建会话 | `InfoHubAgentServiceCreateHuiHuaProcessTask2` | 瞬时 | agent名称:java.lang.String，工作路径:java.lang.String | sessionId:java.lang.String，状态:java.lang.String，时间戳:java.lang.String | 0 |
| 文件服务 | 逐行读取文件内容 | `FileServiceReadFileLineByLineProcessTask` | 耗时 | 路径/标识:java.lang.String | 批次号:long，文件内容:java.lang.String | 0 |
| GIS地图服务 | 控制图层树 | `GisDiTuServiceKongZhiTuCengShuProcessTask` | 瞬时 | 主题:java.lang.String，是否显示:java.lang.String | — | 0 |
| agent服务 | 创建会话 | `AgentServiceCreateHuiHuaProcessTask` | 瞬时 | agent名称:java.lang.String，工作路径:java.lang.String | sessionId:java.lang.String，状态:java.lang.String，时间戳:java.lang.String | 0 |
| GIS地图服务 | 移除图层和对象 | `GisDiTuServiceYiChuTuCengHeObjectProcessTask` | 瞬时 | 图层:java.lang.String，主题:java.lang.String | — | 0 |
| agent服务 | 获取会话详情 | `AgentServiceFetchHuiHuaXiangQingProcessTask` | 瞬时 | 会话id:java.lang.String | 工作路径:java.lang.String，上次活跃时间:java.lang.String，agent名称:java.lang.String，创建时间:java.lang.String | 0 |
| GIS地图服务 | 地图上移除对象 | `GisDiTuServiceDiTuShangYiChuObjectProcessTask` | 瞬时 | 标识:java.lang.String，主题:java.lang.String | — | 0 |
| agent服务 | 响应权限请求 | `AgentServiceResponseQuanXianQingQiuProcessTask` | 瞬时 | 会话id:java.lang.String，决定(allow/deny):java.lang.String，请求id:java.lang.String，原因:java.lang.String | 结果:boolean | 0 |
| 讯汇agent服务 | 响应权限请求 | `InfoHubAgentServiceResponseQuanXianQingQiuProcessTask2` | 瞬时 | 会话id:java.lang.String，请求id:java.lang.String，原因:java.lang.String，决定(allow/deny):java.lang.String | 结果:boolean | 0 |
| 讯汇agent服务 | 中止当前消息 | `InfoHubAgentServiceZhongZhiCurrentXiaoXiProcessTask2` | 瞬时 | 会话id:java.lang.String | 是否成功:boolean | 0 |
| GIS地图服务 | 更新要素样式 | `GisDiTuServiceUpdateYaoSuYangShiProcessTask` | 瞬时 | 是否贴地:java.lang.String，图形类型:java.lang.String，透明度:double，标识:java.lang.String，主题:java.lang.String，颜色:java.lang.String | — | 0 |
| GIS地图服务 | 初始化时间轴 | `GisDiTuServiceChuShiHuaTimeZhouProcessTask` | 瞬时 | 结束时间:java.lang.String，开始时间:java.lang.String | — | 0 |
| agent服务 | 发送消息 | `AgentServiceFaSongXiaoXiProcessTask` | 耗时 | 请求文字:java.lang.String，会话id:java.lang.String | 数据类型:java.lang.String，工具输入:java.lang.String，请求id:java.lang.String，工具描述:java.lang.String，停止原因:java.lang.String，批次号:long，内容:java.lang.String，工具:java.lang.String，工具使用id:java.lang.String，是否错误:boolean | 0 |
| 讯汇agent服务 | 发送消息 | `InfoHubAgentServiceFaSongXiaoXiProcessTask` | 耗时 | 请求文字:java.lang.String，会话id:java.lang.String | 工具描述:java.lang.String，数据类型:java.lang.String，是否错误:boolean，请求id:java.lang.String，内容:java.lang.String，批次号:long，停止原因:java.lang.String，工具使用id:java.lang.String，工具输入:java.lang.String，工具:java.lang.String | 0 |
| GIS地图服务 | 单个对象上图 | `GisDiTuServiceDanGeObjectShangTuProcessTask` | 瞬时 | 地图展示对象:com.groma.models.infohubv1ffda3779.model.entity.api.DiTuZhanShiObjectReadOnly | — | 0 |
| 独立过程 | 解析结果获取数量 | `JieXiResultFetchCountProcessTask` | 瞬时 | 查询结果:java.lang.String | 数量:java.lang.String | 0 |
| GIS地图服务 | 多对象上图 | `GisDiTuServiceDuoObjectShangTuProcessTask` | 瞬时 | 地图展示对象:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.DiTuZhanShiObjectEntity> | — | 0 |
| GIS地图服务 | 添加单个要素到地图上 | `GisDiTuServiceTianJiaDanGeYaoSuDaoDiTuShangProcessTask` | 瞬时 | 单个要素信息:java.lang.String | — | 0 |
| 讯汇agent服务 | 获取会话详情 | `InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask2` | 耗时 | 会话id:java.lang.String | 创建时间:java.lang.String，工作路径:java.lang.String，agent名称:java.lang.String，上次活跃时间:java.lang.String | 0 |
| 外网大模型服务 | 大模型问答 | `WaiWangDaMoXingServiceDaMoXingWenDaProcessTask` | 耗时 | 使用模型:java.lang.String，使用流返回数据:java.lang.String，问题列表:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.WenTiListEntity> | 批次号:long，结果信息清单:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.ResultInfoQingDanEntity> | 0 |
| 讯汇agent服务 | 列出活跃会话 | `InfoHubAgentServiceLieChuHuoYueHuiHuaProcessTask2` | 耗时 | — | session列表:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.Sessionlb2Entity> | 0 |
| GIS地图服务 | 地图呈现 | `GisDiTuServiceDiTuChengXianProcessTask` | 瞬时 | 地理信息:java.lang.String | — | 0 |
| agent服务 | 中止当前消息 | `AgentServiceZhongZhiCurrentXiaoXiProcessTask` | 瞬时 | 会话id:java.lang.String | 是否成功:boolean | 0 |
| 讯汇agent服务 | 结束会话 | `InfoHubAgentServiceEndHuiHuaProcessTask` | 瞬时 | 会话id:java.lang.String | — | 0 |
| 讯汇agent服务 | 列出可用agent | `InfoHubAgentServiceLieChuAvailableAgentProcessTask2` | 瞬时 | — | agent列表:java.util.List<com.groma.models.infohubv1ffda3779.model.entity.AgentlbEntity> | 0 |
| GIS地图服务 | 更新要素弹出面板Html | `GisDiTuServiceUpdateYaoSuDanChuMianBanHtmlProcessTask` | 瞬时 | 标识:java.lang.String，要素信息:java.lang.String，主题:java.lang.String | — | 0 |
| 文件服务 | 判断文件是否存在 | `FileServiceFileExistsProcessTask` | 瞬时 | 路径/标识:java.lang.String | 是否存在:boolean，是否成功:boolean | 0 |
| 讯汇agent服务 | 结束会话 | `InfoHubAgentServiceEndHuiHuaProcessTask2` | 瞬时 | 会话id:java.lang.String | — | 0 |
| 讯汇agent服务 | 健康检查 | `InfoHubAgentServiceJianKangJianChaProcessTask2` | 瞬时 | 状态:java.lang.String | 时间戳:java.lang.String，状态:java.lang.String，状态:java.lang.String | 0 |
| agent服务 | 健康检查 | `AgentServiceJianKangJianChaProcessTask` | 瞬时 | — | 时间戳:java.lang.String，状态:java.lang.String | 0 |
| 讯汇agent服务 | 发送消息 | `InfoHubAgentServiceFaSongXiaoXiProcessTask2` | 耗时 | 请求文字:java.lang.String，会话id:java.lang.String | 工具描述:java.lang.String，数据类型:java.lang.String，是否错误:boolean，请求id:java.lang.String，内容:java.lang.String，批次号:long，停止原因:java.lang.String，工具使用id:java.lang.String，工具输入:java.lang.String，工具:java.lang.String | 0 |
| GIS地图服务 | 设置要素爆炸效果 | `GisDiTuServiceSheZhiYaoSuBaoZhaXiaoGuoProcessTask` | 瞬时 | 缩放:double，图片:java.lang.String，开始时间:java.lang.String，持续时间:double，标识:java.lang.String，主题:java.lang.String | — | 0 |

### 4.1 过程体节点表（pc → 工具 / 子过程 → 后继）

**文件类型 · 判断文件是否存在**

```text
pc0   调用 判断文件是否存在  路径/标识=MemberPathIR  →
```

**专题配置 · 删除专题**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  →
```

**专题配置 · 删除专题模板配置数据**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ParamIR  文本3=ConstIR  →
```

**查询每日报告详情**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  →
```

**报告生成配置 · 删除定期报告任务**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  →
```

**文件类型 · 判断是否为空文件**

```text
pc0   调用 判断文件是否为空  路径/标识=MemberPathIR  →
```

**报告生成配置 · 定期报告任务详情**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  →
```

**专题配置 · 修改专题模板配置数据**

```text
pc0   对象转文本 [text.objectToText]  对象=ParamIR  是否展开下级对象=ConstIR  展开级数=ConstIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=NodeOutputIR  文本3=ConstIR  → pc2
pc2   调用 创建会话  → pc3
pc3   调用 发送消息（耗时）  会话id=LocalIR  请求文字=NodeOutputIR  →
```

**智能问答报告 · 问答过程**

```text
pc0   等于 [compare.eq]  a=ParamIR  b=ConstIR  → pc1? pc2?
pc1   调用 创建会话  → pc3 pc2
pc2   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=ParamIR  → pc4
pc3   赋值 [assignment.assign]  a=NodeOutputIR  →
pc4   调用 创建会话记录  问题=ParamIR  → pc5 pc6 pc7
pc5   调用 进入会话生成状态  → pc8
pc6   判空 [isNull.isNull]  a=ParamIR  → pc9?
pc7   判空 [isNull.isNull]  a=ParamIR  → pc10?
pc8   调用 发送消息（耗时）  会话id=ParamIR  请求文字=LocalIR  → pc11
pc9   清空 [assignment.clear]  a=ParamIR  →
pc10  清空 [assignment.clear]  a=ParamIR  →
pc11  调用 完成会话记录  生成结果内容=ParamIR  →
pc12  调用 更新会话过程内容  生成过程内容=ParamIR  →
pc13  拼接文本 [text.splicingText]  文本1=ParamIR  文本2=LocalIR  → pc12
pc14  等于 [compare.eq]  a=LocalIR  b=ConstIR  → pc13? pc15?
pc15  拼接文本 [text.splicingText]  文本1=ParamIR  文本2=LocalIR  →
```

**报告生成配置 · 启用或者停用定期报告任务**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ParamIR  文本3=ConstIR  →
```

**报告生成配置 · 启用或者停用事件推送规则**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ParamIR  文本3=ConstIR  →
```

**事件规则**

```text
pc0   调用 查询事件推送规则  → pc1 pc2 pc0?
pc1   大于等于 [compare.ge]  a=LocalIR  b=BuiltinIR  → pc2
pc2   小于等于 [compare.le]  a=LocalIR  b=BuiltinIR  → pc3?
pc3   按标识取元素 [innerCollectionArray.getByIndex]  标识=LocalIR  → pc4
pc4   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=MemberPathIR  文本3=ConstIR  →
pc5   递增 [automatic.inc]  a=LocalIR  → pc1
pc6   调用 创建会话  → pc8
pc7   对象转文本 [text.objectToText]  对象=LocalIR  是否展开下级对象=ConstIR  展开级数=ConstIR  → pc9
pc8   调用 发送消息（耗时）  请求文字=NodeOutputIR  会话id=LocalIR  → pc5 pc10?
pc9   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ParamIR  文本3=ConstIR  → pc6
pc10  拼接文本 [text.splicingText]  文本1=ConstIR  文本2=MemberPathIR  文本3=ConstIR  →
```

**情报总览 · 监控专题**

```text
pc0   调用 解析结果获取数量  查询结果=ConstIR  →
```

**报告生成配置 · 事件推送规则详情**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  →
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

**定时报告任务采集**

```text
pc0   调用 查询定期报告任务  → pc1 pc2 pc0?
pc1   大于等于 [compare.ge]  a=LocalIR  b=BuiltinIR  → pc2
pc2   小于等于 [compare.le]  a=LocalIR  b=BuiltinIR  → pc3?
pc3   按标识取元素 [innerCollectionArray.getByIndex]  标识=LocalIR  → pc4
pc4   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=MemberPathIR  文本3=ConstIR  →
pc5   递增 [automatic.inc]  a=LocalIR  → pc1
pc6   调用 创建会话  → pc8
pc7   对象转文本 [text.objectToText]  对象=LocalIR  是否展开下级对象=ConstIR  展开级数=ConstIR  → pc9
pc8   调用 发送消息（耗时）  请求文字=NodeOutputIR  会话id=LocalIR  → pc5 pc10?
pc9   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ParamIR  文本3=ConstIR  → pc6
pc10  拼接文本 [text.splicingText]  文本1=ConstIR  文本2=MemberPathIR  文本3=ConstIR  →
```

**会话记录管理 · 进入会话生成状态**

```text
pc0   赋值 [assignment.assign]  a=ConstIR  →
```

**专题配置 · AI修改报告模板配置**

```text
pc0   等于 [compare.eq]  a=ParamIR  b=ConstIR  → pc1? pc2?
pc1   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  →
pc2   调用 问答过程（耗时）  会话ID=ParamIR  会话记录管理1=ParamIR  用户问题=ParamIR  提示词=NodeOutputIR  →
pc3   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  → pc4
pc4   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  文本3=ParamIR  → pc5
pc5   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  文本3=ConstIR  → pc6
pc6   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  文本3=ConstIR  → pc7
pc7   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  文本3=ParamIR  → pc8
pc8   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  文本3=ConstIR  → pc2
```

**情报总览 · 新增情报数量**

```text
pc0   调用 解析结果获取数量  查询结果=ConstIR  →
```

**文件类型 · 读取文本内容**

```text
pc0   调用 读取文本内容  路径/标识=MemberPathIR  →
```

**专题配置 · 加载专题详情**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  →
```

**会话记录管理 · 创建会话记录**

```text
pc0   调用 创建一个会话记录  → pc1  [RESULT]
pc1   获取唯一标识 [other.getPkCode]  → pc2
pc2   赋值 [assignment.assign]  a=ParamIR  → pc3
pc3   赋值 [assignment.assign]  a=ConstIR  → pc4
pc4   尾部增加元素 [innerCollectionArray.addTail]  元素=ParamIR  →
```

**会话记录管理 · 更新会话过程内容**

```text
pc0   赋值 [assignment.assign]  a=ParamIR  →
```

**会话记录管理 · 完成会话记录**

```text
pc0   赋值 [assignment.assign]  a=ParamIR  → pc1
pc1   赋值 [assignment.assign]  a=ConstIR  →
```

**专题配置 · 新增专题**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  文本3=ParamIR  → pc2
pc2   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  文本3=ConstIR  → pc3
pc3   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ParamIR  文本3=ConstIR  → pc4
pc4   调用 创建会话  → pc5
pc5   调用 发送消息（耗时）  会话id=LocalIR  请求文字=NodeOutputIR  →
```

**生成每日报告**

```text
pc0   调用 创建会话  →
pc1   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ConstIR  文本3=ConstIR  → pc2
pc2   调用 发送消息（耗时）  会话id=LocalIR  请求文字=NodeOutputIR  →
```

**情报总览 · 推送事件**

```text
pc0   调用 解析结果获取数量  查询结果=ConstIR  →
```

**报告生成配置 · 修改定期报告任务**

```text
pc0   对象转文本 [text.objectToText]  对象=ParamIR  是否展开下级对象=ConstIR  展开级数=ConstIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=NodeOutputIR  文本3=ConstIR  → pc2
pc2   调用 创建会话  → pc3
pc3   调用 发送消息（耗时）  会话id=LocalIR  请求文字=NodeOutputIR  →
```

**专题配置 · 新增专题模板配置**

```text
pc0   对象转文本 [text.objectToText]  对象=ParamIR  是否展开下级对象=ConstIR  展开级数=ConstIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=NodeOutputIR  文本3=ConstIR  → pc2
pc2   调用 创建会话  → pc3
pc3   调用 发送消息（耗时）  会话id=LocalIR  请求文字=NodeOutputIR  →
```

**专题配置 · 修改专题**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ParamIR  文本3=ConstIR  → pc2
pc2   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ParamIR  文本3=ConstIR  →
```

**情报总览 · 已生成报告**

```text
pc0   调用 解析结果获取数量  查询结果=ConstIR  →
```

**报告生成配置 · 删除定事件推送规则**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  →
```

**报告生成配置 · 创建事件推送规则**

```text
pc0   对象转文本 [text.objectToText]  对象=ParamIR  是否展开下级对象=ConstIR  展开级数=ConstIR  → pc1
pc1   判空 [isNull.isNull]  a=NodeOutputIR  → pc2?
pc2   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  → pc3
pc3   调用 创建会话  → pc4
pc4   调用 发送消息（耗时）  会话id=LocalIR  请求文字=NodeOutputIR  →
```

**专题配置 · 查询专题模板配置数据**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  →
```

**报告生成配置 · 修改事件推送规则**

```text
pc0   拼接文本 [text.splicingText]  文本1=ConstIR  文本2=ParamIR  文本3=ConstIR  → pc1
pc1   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ParamIR  文本3=ConstIR  →
```

**报告生成配置 · 创建定期报告任务**

```text
pc0   对象转文本 [text.objectToText]  对象=ParamIR  是否展开下级对象=ConstIR  展开级数=ConstIR  → pc1
pc1   判空 [isNull.isNull]  a=NodeOutputIR  → pc2?
pc2   拼接文本 [text.splicingText]  文本1=NodeOutputIR  文本2=ConstIR  → pc3
pc3   调用 创建会话  → pc4
pc4   调用 发送消息（耗时）  会话id=LocalIR  请求文字=NodeOutputIR  →
```

**大模型问答 · 执行回答**

```text
pc0   赋值 [assignment.assign]  a=ParamIR  → pc1
pc1   赋值 [assignment.assign]  a=ConstIR  → pc2
pc2   赋值 [assignment.assign]  a=ConstIR  → pc3
pc3   尾部增加元素 [innerCollectionArray.addTail]  元素=LocalIR  → pc4
pc4   调用 大模型问答（耗时）  使用模型=ParamIR  使用流返回数据=ConstIR  问题列表=LocalIR  →
pc5   按标识取元素 [innerCollectionArray.getByIndex]  标识=ConstIR  → pc7
pc6   小于 [compare.lt]  a=BuiltinIR  b=ConstIR  → pc5?
pc7   拼接文本 [text.splicingText]  文本1=ParamIR  文本2=MemberPathIR  文本3=ConstIR  →
```

## 5. 事件接线与默认启动（五维关系 → 因果链路）

| # | 触发条件 | 启动过程 | 成功后置动作 |
|---|---|---|---|
| 1 | 文件类型 创建（默认启动） | 文件初始化 | — |
| 2 | 会话记录管理 创建（默认启动） | 生成会话数据 | WRITE_BACK 会话数据 |
| 3 | 文件类型.路径 发生【值变化(v)】 | 文件初始化 | — |
| 4 | 会话记录.会话状态 发生【值变化(v)】 | 生成会话数据 | WRITE_BACK 会话数据 |
| 5 | 会话记录管理.Fbvcc9FnKAMaAg4Q858 发生【值变化(v)】 | 生成会话数据 | WRITE_BACK 会话数据 |
| 6 | 会话记录.生成过程内容 发生【值变化(v)】 | 生成会话数据 | WRITE_BACK 会话数据 |

### 5.1 因果链路拓扑

```mermaid
flowchart LR
  S0["文件类型 创建"] --> P0["文件初始化"]
  S1["会话记录管理 创建"] --> P1["生成会话数据"]
  E2["文件类型.路径 v"] --> P2["文件初始化"]
  E3["会话记录.会话状态 v"] --> P3["生成会话数据"]
  E4["会话记录管理.Fbvcc9FnKAMaAg4Q858 v"] --> P4["生成会话数据"]
  E5["会话记录.生成过程内容 v"] --> P5["生成会话数据"]
```

## 6. 命名实例对象图（对象实体）

| 实例 | 类型 | 构建方法 |
|---|---|---|

## 8. 解析与编译诊断

- [dv:designView_14d5383dca544327bd3c181b42964e82] 设计视图上没有可解析的过程节点（可能只有上下文图元），按空流程处理: viewId=designView_14d5383dca544327bd3c181b42964e82
- [dv:designView_218c7e12da014df1b74b888c3b57fff5] 设计视图上没有可解析的过程节点（可能只有上下文图元），按空流程处理: viewId=designView_218c7e12da014df1b74b888c3b57fff5
- [dv:designView_2ecff70404cc4a3fa171a5bcb43ec2c1] 设计视图上没有可解析的过程节点（可能只有上下文图元），按空流程处理: viewId=designView_2ecff70404cc4a3fa171a5bcb43ec2c1
- [dv:designView_324e112ec6064dda88ad4a51a7727fc9] 设计视图上没有可解析的过程节点（可能只有上下文图元），按空流程处理: viewId=designView_324e112ec6064dda88ad4a51a7727fc9
- [dv:designView_32fa616e2ea64d0a9340712b36715e6d] 设计视图上没有可解析的过程节点（可能只有上下文图元），按空流程处理: viewId=designView_32fa616e2ea64d0a9340712b36715e6d
- [dv:designView_36456c26d565409aa5ba942c8643c95c] 设计视图上没有可解析的过程节点（可能只有上下文图元），按空流程处理: viewId=designView_36456c26d565409aa5ba942c8643c95c
- [dv:designView_c823730aff9344cfa1b3d30a6d6a50e3] 设计视图上没有可解析的过程节点（可能只有上下文图元），按空流程处理: viewId=designView_c823730aff9344cfa1b3d30a6d6a50e3
- [dv:designView_e54facab06da4482a235fa724b332e0a] 设计视图上没有可解析的过程节点（可能只有上下文图元），按空流程处理: viewId=designView_e54facab06da4482a235fa724b332e0a
- [dv:designView_e5ee2dcab4cd4f95a6f06c0a87a2160a] 设计视图上没有可解析的过程节点（可能只有上下文图元），按空流程处理: viewId=designView_e5ee2dcab4cd4f95a6f06c0a87a2160a
- [owner:VBeAPnXV7204bMZuBj4] 单元格 7VbHiQ23xzBQaGdQ0lO（PROXY 成员代理）不是可解析的操作数，按空值处理
- 删除专题：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 删除专题：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 删除专题：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 删除专题模板配置数据：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 删除专题模板配置数据：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 删除专题模板配置数据：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 查询每日报告详情：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 查询每日报告详情：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 查询每日报告详情：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 删除定期报告任务：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 删除定期报告任务：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 删除定期报告任务：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 定期报告任务详情：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 定期报告任务详情：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 定期报告任务详情：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 修改专题模板配置数据：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 修改专题模板配置数据：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 修改专题模板配置数据：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 问答过程：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 问答过程：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 问答过程：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 启用或者停用定期报告任务：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 启用或者停用定期报告任务：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 启用或者停用定期报告任务：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 启用或者停用事件推送规则：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 启用或者停用事件推送规则：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 启用或者停用事件推送规则：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 事件规则：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 事件规则：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 事件规则：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 过程 事件规则：调用线判断引用的输出形参  不存在
- 事件推送规则详情：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 事件推送规则详情：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 事件推送规则详情：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 定时报告任务采集：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 定时报告任务采集：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 定时报告任务采集：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 过程 定时报告任务采集：调用线判断引用的输出形参  不存在
- AI修改报告模板配置：工具 text.splicingText 的入参 a 未绑定，按零值处理
- AI修改报告模板配置：工具 text.splicingText 的入参 b 未绑定，按零值处理
- AI修改报告模板配置：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 加载专题详情：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 加载专题详情：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 加载专题详情：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 新增专题：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 新增专题：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 新增专题：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 生成每日报告：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 生成每日报告：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 生成每日报告：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 修改定期报告任务：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 修改定期报告任务：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 修改定期报告任务：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 新增专题模板配置：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 新增专题模板配置：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 新增专题模板配置：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 修改专题：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 修改专题：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 修改专题：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 删除定事件推送规则：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 删除定事件推送规则：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 删除定事件推送规则：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 创建事件推送规则：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 创建事件推送规则：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 创建事件推送规则：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 查询专题模板配置数据：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 查询专题模板配置数据：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 查询专题模板配置数据：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 修改事件推送规则：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 修改事件推送规则：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 修改事件推送规则：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 创建定期报告任务：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 创建定期报告任务：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 创建定期报告任务：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 执行回答：工具 text.splicingText 的入参 a 未绑定，按零值处理
- 执行回答：工具 text.splicingText 的入参 b 未绑定，按零值处理
- 执行回答：工具 text.splicingText 的入参 c 未绑定，按零值处理
- 过程 解析结果获取数量 的手写代码引用了生成模块类路径上不存在的类型 JSONArray，已降级为运行期失败分支
- 上游节点输出引用了未知节点 31b10ce5d0074e45b6fbc1a819ff9246
- 过程 生成会话数据 在类型 会话记录管理 上有多条带输出影响的接线：存档续跑统一重挂第一条（after4）的回写钩子，其余接线若回写目标不同需拆分过程定义
- 过程 生成会话数据 在类型 会话记录管理 上有多条带输出影响的接线：存档续跑统一重挂第一条（after5）的回写钩子，其余接线若回写目标不同需拆分过程定义
- 过程 生成会话数据 在类型 会话记录管理 上有多条带输出影响的接线：存档续跑统一重挂第一条（after6）的回写钩子，其余接线若回写目标不同需拆分过程定义
