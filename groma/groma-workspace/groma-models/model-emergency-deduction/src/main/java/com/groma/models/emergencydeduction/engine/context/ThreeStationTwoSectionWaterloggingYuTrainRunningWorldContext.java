package com.groma.models.emergencydeduction.engine.context;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeduction.model.entity.AreaEntity;
import com.groma.models.emergencydeduction.model.entity.AreaYuStationEntity;
import com.groma.models.emergencydeduction.model.entity.GeoPointEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithSectionEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithStationEntity;
import com.groma.models.emergencydeduction.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeduction.model.entity.MetroLineEntity;
import com.groma.models.emergencydeduction.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeduction.model.entity.RainfallEntity;
import com.groma.models.emergencydeduction.model.entity.RainfallYuAreaEntity;
import com.groma.models.emergencydeduction.model.entity.SectionYuStationEntity;
import com.groma.models.emergencydeduction.model.entity.ShiJianQiangEntity;
import com.groma.models.emergencydeduction.model.entity.ShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeduction.model.entity.StationEntity;
import com.groma.models.emergencydeduction.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeduction.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import com.groma.models.emergencydeduction.model.entity.TrainEntity;
import com.groma.models.emergencydeduction.model.entity.YiDongShuiBengEntity;
import com.groma.models.emergencydeduction.model.enums.FloodWallStateEnum;
import com.groma.models.emergencydeduction.model.enums.SectionXiangDuiStationDePositionEnum;
import com.groma.models.emergencydeduction.model.enums.ShuiBengDiaoYunStateEnum;
import com.groma.models.emergencydeduction.model.enums.ShuiBengRunningStateEnum;
import com.groma.models.emergencydeduction.model.enums.StationXiangDuiSectionDePositionEnum;
import com.groma.models.emergencydeduction.model.enums.TrainStateEnum;
import com.groma.models.emergencydeduction.model.enums.WaterloggingStateEnum;
import com.groma.models.emergencydeduction.model.enums.ZhanDianJiaoSeEnum;
import java.lang.Double;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import java.util.Map;

/**
 * 场景单写者推演沙盒：三站两区间积水与列车运行（方圆场景原名：三站两区间积水与列车运行）
 * <p>
 * 严格绑定单线程无锁推进：世界初始化按画布绑定构建命名实例对象图，
 * 随后由底座按事件接线表派发对象事件、逐拍推进耗时过程。成员的每次写入都会经底座发出标准事件码。
 * </p>
 */
@GromaMeta(
        id = "d1bcde361aa04509be8878d5de798984",
        zhName = "三站两区间积水与列车运行",
        kind = "SCENE_CONTEXT"
)
public final class ThreeStationTwoSectionWaterloggingYuTrainRunningWorldContext extends GromaWorldContext {
    private ThreeStationTwoSectionWaterloggingYuTrainRunningEntity self;

    /**
     * @param initialOverrides 启动参数：{@code 实例ID.成员名} 定点覆盖；{@code 成员名} 覆盖场景根对象成员（初始化静默期内应用，不产生值变化事件）
     */
    public ThreeStationTwoSectionWaterloggingYuTrainRunningWorldContext(GromaModuleRuntime runtime,
            String sessionId, long startEpochMs, long finalStepMs, long seed,
            Map<String, Object> initialOverrides) {
        super(runtime, sessionId, "threeStationTwoSectionWaterloggingYuTrainRunning", startEpochMs, finalStepMs, seed);
        setInitialOverrides(initialOverrides);
    }

    @Override
    protected BaseSimEntity sceneRootEntity() {
        return self;
    }

    @Override
    protected void buildInitialWorld() {
        this.self = new ThreeStationTwoSectionWaterloggingYuTrainRunningEntity("scene:d1bcde361aa04509be8878d5de798984");
        // 金水区降雨 = 引用命名实例 金水区720降雨
        this.self.setJinshuiRainfall((RainfallYuAreaEntity) namedInstance("9ff5fc83b9ee4f8b92b5d8a03367e47b"), this);
        addRootMember("3854f698f8f642879ef4c9adcee412ad", this.self.getJinshuiRainfall());
        // 金水区海滩寺站 = 引用命名实例 金水区海滩寺站
        this.self.setJinshuiHaitansiZhan((AreaYuStationEntity) namedInstance("19e4b7f9af8d47138e02ecf6c460ec60"), this);
        addRootMember("92d8676cc6f54745aec7d1ca8fcbf0c3", this.self.getJinshuiHaitansiZhan());
        // 海滩寺站与海沙区间 = 引用命名实例 海滩寺站—海沙区间
        this.self.setHaitansiZhanYuHaiShaSection((SectionYuStationEntity) namedInstance("18f7db7f77bb4e99808a20eefe2bf3fe"), this);
        addRootMember("1ee1207863ba4cd59a35610c0b97f6ec", this.self.getHaitansiZhanYuHaiShaSection());
        // 金水区沙口路站 = 引用命名实例 金水区沙口路站
        this.self.setJinshuiShakouluZhan((AreaYuStationEntity) namedInstance("e2572e18945e43f1a68baa368df46870"), this);
        addRootMember("c03381604b49441d9bfd325296c6c44c", this.self.getJinshuiShakouluZhan());
        // 金水区月季公园站 = 引用命名实例 金水区月季公园站
        this.self.setJinshuiYueJiGongYuanZhan((AreaYuStationEntity) namedInstance("2eeefe697112465a8744cc0829a3f3ec"), this);
        addRootMember("a91a3271b7a04f1a80cc47c5ccfd7dfb", this.self.getJinshuiYueJiGongYuanZhan());
        // 沙口路站与海沙区间 = 引用命名实例 沙口路站—海沙区间
        this.self.setShakouluZhanYuHaiShaSection((SectionYuStationEntity) namedInstance("dc874776aead44cc923b3519c1b13626"), this);
        addRootMember("ccc72aef7d0e40efb44b658d650cae90", this.self.getShakouluZhanYuHaiShaSection());
        // 沙口路站与沙月区间 = 引用命名实例 沙口路站—沙月区间
        this.self.setShakouluZhanYuShaYueSection((SectionYuStationEntity) namedInstance("57bd1afab801438995778c528fa28cd8"), this);
        addRootMember("64d406ac3797454abca6fb0996d495e0", this.self.getShakouluZhanYuShaYueSection());
        // 月季公园站与沙月区间 = 引用命名实例 月季公园站—沙月区间
        this.self.setYueJiGongYuanZhanYuShaYueSection((SectionYuStationEntity) namedInstance("d67ef714d02245d6a625e1475d1458d6"), this);
        addRootMember("b7469d6bbb9347f89dae3727eef1d4f7", this.self.getYueJiGongYuanZhanYuShaYueSection());
        // 线路与列车 = 内联对象
        this.self.setLineWithTrain(newInline0(), this);
        // 水泵调运安排 = 未赋值
        ShuiBengDiaoYunAnPaiEntity initInstshuiBengDiaoYunAnPai = new ShuiBengDiaoYunAnPaiEntity(nextInstanceId("水泵调运安排"));
        this.self.setShuiBengDiaoYunAnPai(initInstshuiBengDiaoYunAnPai, this);
        register(initInstshuiBengDiaoYunAnPai);
        addRootMember("1000f6ceb6144e6cbabc45608ab25900", this.self.getShuiBengDiaoYunAnPai());
        // 事件播报 = 引用命名实例 事件播报
        this.self.setShiJianBoBao((ShiJianQiangEntity) namedInstance("f0b7dc12a655412a88efc9bb4732ec75"), this);
        addRootMember("91975d25d86448fd8eea966c5982a1e9", this.self.getShiJianBoBao());
        register(this.self);
    }

    @Override
    protected BaseSimEntity newNamedInstance(String instanceId) {
        switch (instanceId) {
            case "00827fd01008442e90f5357e1635907d" -> {
                return buildYiDongShuiBeng01();
            }
            case "0706439a8eed494495a73555547a2011" -> {
                return buildYueJiGongYuanZhan();
            }
            case "14447570e6d940669ab29238c5d9a98a" -> {
                return buildYueJiGongYuanZhan2();
            }
            case "18f7db7f77bb4e99808a20eefe2bf3fe" -> {
                return buildHaitansiZhanHaiShaSection();
            }
            case "19e4b7f9af8d47138e02ecf6c460ec60" -> {
                return buildJinshuiHaitansiZhan();
            }
            case "1b47d1c4d9db43f78d521e0b0e6758e4" -> {
                return buildTrain0149();
            }
            case "25eb787f32e74690beef2bbdf6fce309" -> {
                return buildZhengzhouDiTie5LineShangXing();
            }
            case "2eeefe697112465a8744cc0829a3f3ec" -> {
                return buildJinshuiYueJiGongYuanZhan();
            }
            case "3614824a5f5f4b69987950381c989d02" -> {
                return buildXiaXingHaitansiZhan();
            }
            case "525b72c52cd34665b60878b8b175bfc6" -> {
                return buildXiaXingShakouluZhan();
            }
            case "57bd1afab801438995778c528fa28cd8" -> {
                return buildShakouluZhanShaYueSection();
            }
            case "5cd95fcda14e4042b5ebd03863519ca1" -> {
                return buildShangXingShakouluZhan();
            }
            case "639764b3b83a4fe0aa5827bde8ad37cb" -> {
                return buildShangXingYueJiGongYuanZhan();
            }
            case "76d4438ca4034fc9a2a739ba25585a28" -> {
                return buildHaitansiZhan();
            }
            case "7d57445593f14e73872ad04d72c500d1" -> {
                return buildZhengzhouDiTie5LineXiaXing();
            }
            case "7e7f4e91fc3c43a182a82ff1fad1507c" -> {
                return buildXianXiaXingShakouluYueJiGongYuanSection5();
            }
            case "81d51ab291974816a3577c6975028b33" -> {
                return buildHaitansiZhan2();
            }
            case "8673fd87e48c4431a4cde959682f4afd" -> {
                return buildXianXiaXingHaitansiShakouluSection5();
            }
            case "8b54e94d7bf94f22a1088786152a2879" -> {
                return buildShakouluYueJiGongYuanSection();
            }
            case "8edf7aa57ac64a3eafc1befe970baac0" -> {
                return buildXiaXingYueJiGongYuanZhan();
            }
            case "965efc7b40404f3eb46fb36b38d2ca7a" -> {
                return buildXianShangXingHaitansiShakouluSection5();
            }
            case "9ae9e75395f24d48aa0b38b8d514343a" -> {
                return buildJinshui();
            }
            case "9ff5fc83b9ee4f8b92b5d8a03367e47b" -> {
                return buildJinshui720Rainfall();
            }
            case "9ff9164ba50d4128a4155acc903f448b" -> {
                return buildTrainChuShiDockingYueJiGongYuanZhan0149();
            }
            case "a51b83d85c86436aa06b4983a4afa922" -> {
                return buildXianShangXingShakouluYueJiGongYuanSection5();
            }
            case "ac161e5bf26143dd97d9380ebd1e66ac" -> {
                return buildTrainChuShiDockingHaitansiZhan0149();
            }
            case "ad62eaa9e5f247999e984c9a6f5d0614" -> {
                return buildZhengzhou720Rainstorm();
            }
            case "c3217e0d151a4853b15cf4258149a72f" -> {
                return buildShakouluZhan();
            }
            case "c4ba14fc93d24db8a3c2ee2611e58eaf" -> {
                return buildHaitansiShakouluSection();
            }
            case "d67ef714d02245d6a625e1475d1458d6" -> {
                return buildYueJiGongYuanZhanShaYueSection();
            }
            case "dba985aafc7642608402e5f89c333be0" -> {
                return buildShakouluZhan2();
            }
            case "dc874776aead44cc923b3519c1b13626" -> {
                return buildShakouluZhanHaiShaSection();
            }
            case "e2572e18945e43f1a68baa368df46870" -> {
                return buildJinshuiShakouluZhan();
            }
            case "ed4a8ab2744f453f9447ae40273409e2" -> {
                return buildShangXingHaitansiZhan();
            }
            case "f0b7dc12a655412a88efc9bb4732ec75" -> {
                return buildShiJianBoBao();
            }
            default -> { return null; }
        }
    }

    @Override
    protected Object newNamedCollection(String instanceId) {
        switch (instanceId) {
            case "34c7a142938b4a81a139b43fcb270560" -> {
                return buildStationSectionJi();
            }
            case "45b813df91214064bfb77813450cba54" -> {
                return buildMetroLineJi();
            }
            case "4950dd12549b4fcd9c77e955bb9b5f82" -> {
                return buildXianTuJingStation5();
            }
            case "7e573bdf97a64b4bb299469396e56501" -> {
                return buildXianTuJingSection5();
            }
            case "a89efdf32b1a408896efe98f40c61e45" -> {
                return buildQuanBuSection();
            }
            case "b58991f6b07d4a36af5d26a8233338b1" -> {
                return buildQuanBuStation();
            }
            default -> { return null; }
        }
    }

    /**
     * 命名实例：移动水泵01（方圆对象实体原名：移动水泵01；实例标识 00827fd01008442e90f5357e1635907d）
     */
    private YiDongShuiBengEntity buildYiDongShuiBeng01() {
        YiDongShuiBengEntity entity = new YiDongShuiBengEntity("00827fd01008442e90f5357e1635907d");
        // 运行状态 = 关闭
        entity.setRunningState(ShuiBengRunningStateEnum.GUAN_BI);
        // 调运状态 = 待命
        entity.setDiaoYunState(ShuiBengDiaoYunStateEnum.DAI_MING);
        // 名称 = 移动水泵01
        entity.setName("移动水泵01");
        // 额定排水能力 = 10
        entity.setEDingDrainCapacity(10.0D);
        return entity;
    }

    /**
     * 命名实例：月季公园站（方圆对象实体原名：月季公园站；实例标识 0706439a8eed494495a73555547a2011）
     */
    private StationEntity buildYueJiGongYuanZhan() {
        StationEntity entity = new StationEntity("0706439a8eed494495a73555547a2011");
        // 站内积水量 = 0
        entity.setStationWaterVolume(0.0D);
        // 失效超高阈值 = 0.02
        entity.setFailureThreshold(0.02D);
        // 失效持续时间 = 60
        entity.setFailureDuration(60.0D);
        // 挡水墙顶高程 = 100.3
        entity.setFloodWallTopElevation(100.3D);
        // 名称 = 月季公园站
        entity.setName("月季公园站");
        // 排水额定能力 = 30
        entity.setRatedDrainCapacity(30.0D);
        // 站内底高程 = 95
        entity.setStationFloorElevation(95.0D);
        // 等效蓄水面积 = 1000
        entity.setEquivalentStorageArea(1000.0D);
        // 站内水深 = 0
        entity.setStationWaterDepth(0.0D);
        // 疏散能力 = 0
        entity.setEvacuationCapacity(0.0D);
        // 位置 = 引用命名实例 月季公园站
        entity.setPosition((GeoPointEntity) namedInstance("14447570e6d940669ab29238c5d9a98a"), this);
        // 积水状态 = 无积水
        entity.setWaterloggingState(WaterloggingStateEnum.NO_WATERLOGGING);
        // 挡水墙状态 = 完好
        entity.setFloodWallState(FloodWallStateEnum.INTACT);
        // 完好时过水宽度 = 0.2
        entity.setIntactFlowWidth(0.2D);
        // 失效后过水宽度 = 1
        entity.setFailedFlowWidth(1.0D);
        // 入口底高程 = 100
        entity.setInletFloorElevation(100.0D);
        // 入口流量系数 = 0.36
        entity.setInletFlowCoeff(0.36D);
        // 超限累计时间 = 0
        entity.setOverlimitDuration(0.0D);
        // 车站水泵状态 = 关闭
        entity.setStationShuiBengState(ShuiBengRunningStateEnum.GUAN_BI);
        return entity;
    }

    /**
     * 命名实例：月季公园站（方圆对象实体原名：月季公园站；实例标识 14447570e6d940669ab29238c5d9a98a）
     */
    private GeoPointEntity buildYueJiGongYuanZhan2() {
        GeoPointEntity entity = new GeoPointEntity("14447570e6d940669ab29238c5d9a98a");
        // 经度 = 113.622992
        entity.setLongitude(113.622992D);
        // 纬度 = 34.765727
        entity.setLatitude(34.765727D);
        return entity;
    }

    /**
     * 命名实例：海滩寺站—海沙区间（方圆对象实体原名：海滩寺站—海沙区间；实例标识 18f7db7f77bb4e99808a20eefe2bf3fe）
     */
    private SectionYuStationEntity buildHaitansiZhanHaiShaSection() {
        SectionYuStationEntity entity = new SectionYuStationEntity("18f7db7f77bb4e99808a20eefe2bf3fe");
        // 区间 = 引用命名实例 海滩寺—沙口路区间
        entity.setSection((MetroSectionEntity) namedInstance("c4ba14fc93d24db8a3c2ee2611e58eaf"), this);
        // 车站 = 引用命名实例 海滩寺站
        entity.setStation((StationEntity) namedInstance("76d4438ca4034fc9a2a739ba25585a28"), this);
        // 区间相对车站的位置 = 里程增大侧
        entity.setSectionXiangDuiStationDePosition(SectionXiangDuiStationDePositionEnum.MILEAGE_INCREASE_CE);
        // 车站相对区间的位置 = 小里程端
        entity.setStationXiangDuiSectionDePosition(StationXiangDuiSectionDePositionEnum.XIAO_MILEAGE_DUAN);
        // 连接处底高程 = 95
        entity.setJunctionFloorElevation(95.0D);
        // 有效过水宽度 = 1
        entity.setEffectiveFlowWidth(1.0D);
        // 水流系数 = 0.4
        entity.setFlowCoeff(0.4D);
        return entity;
    }

    /**
     * 命名实例：金水区海滩寺站（方圆对象实体原名：金水区海滩寺站；实例标识 19e4b7f9af8d47138e02ecf6c460ec60）
     */
    private AreaYuStationEntity buildJinshuiHaitansiZhan() {
        AreaYuStationEntity entity = new AreaYuStationEntity("19e4b7f9af8d47138e02ecf6c460ec60");
        // 区域 = 引用命名实例 金水区
        entity.setArea((AreaEntity) namedInstance("9ae9e75395f24d48aa0b38b8d514343a"), this);
        // 车站 = 引用命名实例 海滩寺站
        entity.setStation((StationEntity) namedInstance("76d4438ca4034fc9a2a739ba25585a28"), this);
        return entity;
    }

    /**
     * 命名实例：0149次列车（方圆对象实体原名：0149次列车；实例标识 1b47d1c4d9db43f78d521e0b0e6758e4）
     */
    private TrainEntity buildTrain0149() {
        TrainEntity entity = new TrainEntity("1b47d1c4d9db43f78d521e0b0e6758e4");
        // 当前速度 = 0
        entity.setCurrentSpeed(0.0D);
        // 名称 = 0149次列车
        entity.setName("0149次列车");
        // 列车状态 = 待进入
        entity.setTrainState(TrainStateEnum.PENDING_ENTRY);
        // 行驶速度 = 300
        entity.setTravelSpeed(300.0D);
        // 当前线路 = 引用命名实例 郑州地铁5号线上行
        entity.setCurrentLine((MetroLineEntity) namedInstance("25eb787f32e74690beef2bbdf6fce309"), this);
        return entity;
    }

    /**
     * 命名实例：郑州地铁5号线上行（方圆对象实体原名：郑州地铁5号线上行；实例标识 25eb787f32e74690beef2bbdf6fce309）
     */
    private MetroLineEntity buildZhengzhouDiTie5LineShangXing() {
        MetroLineEntity entity = new MetroLineEntity("25eb787f32e74690beef2bbdf6fce309");
        // 线路名称 = 郑州地铁5号线上行
        entity.setLineName("郑州地铁5号线上行");
        // 起点里程 = 0
        entity.setStartMileage(0.0D);
        // 终点里程 = 2707
        entity.setEndMileage(2707.0D);
        // 沿里程增大方向 = true
        entity.setAlongIncreasingMileage(true);
        return entity;
    }

    /**
     * 命名实例：金水区月季公园站（方圆对象实体原名：金水区月季公园站；实例标识 2eeefe697112465a8744cc0829a3f3ec）
     */
    private AreaYuStationEntity buildJinshuiYueJiGongYuanZhan() {
        AreaYuStationEntity entity = new AreaYuStationEntity("2eeefe697112465a8744cc0829a3f3ec");
        // 区域 = 引用命名实例 金水区
        entity.setArea((AreaEntity) namedInstance("9ae9e75395f24d48aa0b38b8d514343a"), this);
        // 车站 = 引用命名实例 月季公园站
        entity.setStation((StationEntity) namedInstance("0706439a8eed494495a73555547a2011"), this);
        return entity;
    }

    /**
     * 命名实例：下行—海滩寺站（方圆对象实体原名：下行—海滩寺站；实例标识 3614824a5f5f4b69987950381c989d02）
     */
    private LineWithStationEntity buildXiaXingHaitansiZhan() {
        LineWithStationEntity entity = new LineWithStationEntity("3614824a5f5f4b69987950381c989d02");
        // 地铁线路 = 引用命名实例 郑州地铁5号线下行
        entity.setMetroLine((MetroLineEntity) namedInstance("7d57445593f14e73872ad04d72c500d1"), this);
        // 车站 = 引用命名实例 海滩寺站
        entity.setStation((StationEntity) namedInstance("76d4438ca4034fc9a2a739ba25585a28"), this);
        // 线路里程 = 0
        entity.setLineMileage(0.0D);
        // 站点序号 = 3
        entity.setZhanDianIndex(3L);
        // 站点角色 = 终点站
        entity.setZhanDianJiaoSe(ZhanDianJiaoSeEnum.TERMINAL_STATION);
        return entity;
    }

    /**
     * 命名实例：下行—沙口路站（方圆对象实体原名：下行—沙口路站；实例标识 525b72c52cd34665b60878b8b175bfc6）
     */
    private LineWithStationEntity buildXiaXingShakouluZhan() {
        LineWithStationEntity entity = new LineWithStationEntity("525b72c52cd34665b60878b8b175bfc6");
        // 地铁线路 = 引用命名实例 郑州地铁5号线下行
        entity.setMetroLine((MetroLineEntity) namedInstance("7d57445593f14e73872ad04d72c500d1"), this);
        // 车站 = 引用命名实例 沙口路站
        entity.setStation((StationEntity) namedInstance("dba985aafc7642608402e5f89c333be0"), this);
        // 线路里程 = 1027
        entity.setLineMileage(1027.0D);
        // 站点序号 = 2
        entity.setZhanDianIndex(2L);
        // 站点角色 = 中间站
        entity.setZhanDianJiaoSe(ZhanDianJiaoSeEnum.INTERMEDIATE_STATION);
        return entity;
    }

    /**
     * 命名实例：沙口路站—沙月区间（方圆对象实体原名：沙口路站—沙月区间；实例标识 57bd1afab801438995778c528fa28cd8）
     */
    private SectionYuStationEntity buildShakouluZhanShaYueSection() {
        SectionYuStationEntity entity = new SectionYuStationEntity("57bd1afab801438995778c528fa28cd8");
        // 区间 = 引用命名实例 沙口路—月季公园区间
        entity.setSection((MetroSectionEntity) namedInstance("8b54e94d7bf94f22a1088786152a2879"), this);
        // 车站 = 引用命名实例 沙口路站
        entity.setStation((StationEntity) namedInstance("dba985aafc7642608402e5f89c333be0"), this);
        // 区间相对车站的位置 = 里程增大侧
        entity.setSectionXiangDuiStationDePosition(SectionXiangDuiStationDePositionEnum.MILEAGE_INCREASE_CE);
        // 车站相对区间的位置 = 小里程端
        entity.setStationXiangDuiSectionDePosition(StationXiangDuiSectionDePositionEnum.XIAO_MILEAGE_DUAN);
        // 连接处底高程 = 95
        entity.setJunctionFloorElevation(95.0D);
        // 有效过水宽度 = 1
        entity.setEffectiveFlowWidth(1.0D);
        // 水流系数 = 0.4
        entity.setFlowCoeff(0.4D);
        return entity;
    }

    /**
     * 命名实例：上行—沙口路站（方圆对象实体原名：上行—沙口路站；实例标识 5cd95fcda14e4042b5ebd03863519ca1）
     */
    private LineWithStationEntity buildShangXingShakouluZhan() {
        LineWithStationEntity entity = new LineWithStationEntity("5cd95fcda14e4042b5ebd03863519ca1");
        // 地铁线路 = 引用命名实例 郑州地铁5号线上行
        entity.setMetroLine((MetroLineEntity) namedInstance("25eb787f32e74690beef2bbdf6fce309"), this);
        // 车站 = 引用命名实例 沙口路站
        entity.setStation((StationEntity) namedInstance("dba985aafc7642608402e5f89c333be0"), this);
        // 线路里程 = 1027
        entity.setLineMileage(1027.0D);
        // 站点序号 = 2
        entity.setZhanDianIndex(2L);
        // 站点角色 = 中间站
        entity.setZhanDianJiaoSe(ZhanDianJiaoSeEnum.INTERMEDIATE_STATION);
        return entity;
    }

    /**
     * 命名实例：上行—月季公园站（方圆对象实体原名：上行—月季公园站；实例标识 639764b3b83a4fe0aa5827bde8ad37cb）
     */
    private LineWithStationEntity buildShangXingYueJiGongYuanZhan() {
        LineWithStationEntity entity = new LineWithStationEntity("639764b3b83a4fe0aa5827bde8ad37cb");
        // 地铁线路 = 引用命名实例 郑州地铁5号线上行
        entity.setMetroLine((MetroLineEntity) namedInstance("25eb787f32e74690beef2bbdf6fce309"), this);
        // 车站 = 引用命名实例 月季公园站
        entity.setStation((StationEntity) namedInstance("0706439a8eed494495a73555547a2011"), this);
        // 线路里程 = 2707
        entity.setLineMileage(2707.0D);
        // 站点序号 = 3
        entity.setZhanDianIndex(3L);
        // 站点角色 = 终点站
        entity.setZhanDianJiaoSe(ZhanDianJiaoSeEnum.TERMINAL_STATION);
        return entity;
    }

    /**
     * 命名实例：海滩寺站（方圆对象实体原名：海滩寺站；实例标识 76d4438ca4034fc9a2a739ba25585a28）
     */
    private StationEntity buildHaitansiZhan() {
        StationEntity entity = new StationEntity("76d4438ca4034fc9a2a739ba25585a28");
        // 站内积水量 = 0
        entity.setStationWaterVolume(0.0D);
        // 失效超高阈值 = 0.02
        entity.setFailureThreshold(0.02D);
        // 失效持续时间 = 60
        entity.setFailureDuration(60.0D);
        // 挡水墙顶高程 = 100.3
        entity.setFloodWallTopElevation(100.3D);
        // 名称 = 海滩寺站
        entity.setName("海滩寺站");
        // 排水额定能力 = 30
        entity.setRatedDrainCapacity(30.0D);
        // 站内底高程 = 95
        entity.setStationFloorElevation(95.0D);
        // 等效蓄水面积 = 1000
        entity.setEquivalentStorageArea(1000.0D);
        // 站内水深 = 0
        entity.setStationWaterDepth(0.0D);
        // 位置 = 引用命名实例 海滩寺站
        entity.setPosition((GeoPointEntity) namedInstance("81d51ab291974816a3577c6975028b33"), this);
        // 积水状态 = 无积水
        entity.setWaterloggingState(WaterloggingStateEnum.NO_WATERLOGGING);
        // 挡水墙状态 = 完好
        entity.setFloodWallState(FloodWallStateEnum.INTACT);
        // 完好时过水宽度 = 0.2
        entity.setIntactFlowWidth(0.2D);
        // 失效后过水宽度 = 1
        entity.setFailedFlowWidth(1.0D);
        // 入口底高程 = 100
        entity.setInletFloorElevation(100.0D);
        // 入口流量系数 = 0.36
        entity.setInletFlowCoeff(0.36D);
        // 超限累计时间 = 0
        entity.setOverlimitDuration(0.0D);
        // 车站水泵状态 = 关闭
        entity.setStationShuiBengState(ShuiBengRunningStateEnum.GUAN_BI);
        return entity;
    }

    /**
     * 命名实例：郑州地铁5号线下行（方圆对象实体原名：郑州地铁5号线下行；实例标识 7d57445593f14e73872ad04d72c500d1）
     */
    private MetroLineEntity buildZhengzhouDiTie5LineXiaXing() {
        MetroLineEntity entity = new MetroLineEntity("7d57445593f14e73872ad04d72c500d1");
        // 线路名称 = 郑州地铁5号线下行
        entity.setLineName("郑州地铁5号线下行");
        // 起点里程 = 2707
        entity.setStartMileage(2707.0D);
        // 终点里程 = 0
        entity.setEndMileage(0.0D);
        // 沿里程增大方向 = false
        entity.setAlongIncreasingMileage(false);
        return entity;
    }

    /**
     * 命名实例：5号线下行沙口路—月季公园区间（方圆对象实体原名：5号线下行沙口路—月季公园区间；实例标识 7e7f4e91fc3c43a182a82ff1fad1507c）
     */
    private LineWithSectionEntity buildXianXiaXingShakouluYueJiGongYuanSection5() {
        LineWithSectionEntity entity = new LineWithSectionEntity("7e7f4e91fc3c43a182a82ff1fad1507c");
        // 地铁线路 = 引用命名实例 郑州地铁5号线下行
        entity.setMetroLine((MetroLineEntity) namedInstance("7d57445593f14e73872ad04d72c500d1"), this);
        // 地铁区间 = 引用命名实例 沙口路—月季公园区间
        entity.setMetroSection((MetroSectionEntity) namedInstance("8b54e94d7bf94f22a1088786152a2879"), this);
        // 区间起点里程 = 2707
        entity.setSectionStartMileage(2707.0D);
        // 区间终点里程 = 1027
        entity.setSectionEndMileage(1027.0D);
        return entity;
    }

    /**
     * 命名实例：海滩寺站（方圆对象实体原名：海滩寺站；实例标识 81d51ab291974816a3577c6975028b33）
     */
    private GeoPointEntity buildHaitansiZhan2() {
        GeoPointEntity entity = new GeoPointEntity("81d51ab291974816a3577c6975028b33");
        // 经度 = 113.650702
        entity.setLongitude(113.650702D);
        // 纬度 = 34.774286
        entity.setLatitude(34.774286D);
        return entity;
    }

    /**
     * 命名实例：5号线下行海滩寺—沙口路区间（方圆对象实体原名：5号线下行海滩寺—沙口路区间；实例标识 8673fd87e48c4431a4cde959682f4afd）
     */
    private LineWithSectionEntity buildXianXiaXingHaitansiShakouluSection5() {
        LineWithSectionEntity entity = new LineWithSectionEntity("8673fd87e48c4431a4cde959682f4afd");
        // 地铁线路 = 引用命名实例 郑州地铁5号线下行
        entity.setMetroLine((MetroLineEntity) namedInstance("7d57445593f14e73872ad04d72c500d1"), this);
        // 地铁区间 = 引用命名实例 海滩寺—沙口路区间
        entity.setMetroSection((MetroSectionEntity) namedInstance("c4ba14fc93d24db8a3c2ee2611e58eaf"), this);
        // 区间起点里程 = 1027
        entity.setSectionStartMileage(1027.0D);
        // 区间终点里程 = 0
        entity.setSectionEndMileage(0.0D);
        return entity;
    }

    /**
     * 命名实例：沙口路—月季公园区间（方圆对象实体原名：沙口路—月季公园区间；实例标识 8b54e94d7bf94f22a1088786152a2879）
     */
    private MetroSectionEntity buildShakouluYueJiGongYuanSection() {
        MetroSectionEntity entity = new MetroSectionEntity("8b54e94d7bf94f22a1088786152a2879");
        // 长度 = 1680
        entity.setLength(1680.0D);
        // 等效储水宽度 = 3
        entity.setEquivalentStorageWidth(3.0D);
        // 危险水深 = 0.1
        entity.setDangerDepth(0.1D);
        // 迫停水深 = 0.15
        entity.setForcedStopDepth(0.15D);
        // 是否放行 = true
        entity.setReleaseAllowed(true);
        // 名称 = 沙口路—月季公园区间
        entity.setName("沙口路—月季公园区间");
        // 积水状态 = 无积水
        entity.setWaterloggingState(WaterloggingStateEnum.NO_WATERLOGGING);
        // 区间水泵状态 = 关闭
        entity.setSectionShuiBengState(ShuiBengRunningStateEnum.GUAN_BI);
        return entity;
    }

    /**
     * 命名实例：下行—月季公园站（方圆对象实体原名：下行—月季公园站；实例标识 8edf7aa57ac64a3eafc1befe970baac0）
     */
    private LineWithStationEntity buildXiaXingYueJiGongYuanZhan() {
        LineWithStationEntity entity = new LineWithStationEntity("8edf7aa57ac64a3eafc1befe970baac0");
        // 地铁线路 = 引用命名实例 郑州地铁5号线下行
        entity.setMetroLine((MetroLineEntity) namedInstance("7d57445593f14e73872ad04d72c500d1"), this);
        // 车站 = 引用命名实例 月季公园站
        entity.setStation((StationEntity) namedInstance("0706439a8eed494495a73555547a2011"), this);
        // 线路里程 = 2707
        entity.setLineMileage(2707.0D);
        // 站点序号 = 1
        entity.setZhanDianIndex(1L);
        // 站点角色 = 始发站
        entity.setZhanDianJiaoSe(ZhanDianJiaoSeEnum.ORIGIN_STATION);
        return entity;
    }

    /**
     * 命名实例：5号线上行海滩寺—沙口路区间（方圆对象实体原名：5号线上行海滩寺—沙口路区间；实例标识 965efc7b40404f3eb46fb36b38d2ca7a）
     */
    private LineWithSectionEntity buildXianShangXingHaitansiShakouluSection5() {
        LineWithSectionEntity entity = new LineWithSectionEntity("965efc7b40404f3eb46fb36b38d2ca7a");
        // 地铁线路 = 引用命名实例 郑州地铁5号线上行
        entity.setMetroLine((MetroLineEntity) namedInstance("25eb787f32e74690beef2bbdf6fce309"), this);
        // 地铁区间 = 引用命名实例 海滩寺—沙口路区间
        entity.setMetroSection((MetroSectionEntity) namedInstance("c4ba14fc93d24db8a3c2ee2611e58eaf"), this);
        // 区间起点里程 = 0
        entity.setSectionStartMileage(0.0D);
        // 区间终点里程 = 1027
        entity.setSectionEndMileage(1027.0D);
        return entity;
    }

    /**
     * 命名实例：金水区（方圆对象实体原名：金水区；实例标识 9ae9e75395f24d48aa0b38b8d514343a）
     */
    private AreaEntity buildJinshui() {
        AreaEntity entity = new AreaEntity("9ae9e75395f24d48aa0b38b8d514343a");
        // 汇水面积 = 10000
        entity.setCatchmentArea(10000.0D);
        // 径流系数 = 0.8
        entity.setRunoffCoeff(0.8D);
        // 等效蓄水面积 = 1000
        entity.setEquivalentStorageArea(1000.0D);
        // 地面高程 = 100
        entity.setGroundElevation(100.0D);
        // 地表排水能力 = 2
        entity.setSurfaceDrainCapacity(2.0D);
        // 积水深度 = 0
        entity.setWaterDepth(0.0D);
        // 名称 = 金水区
        entity.setName("金水区");
        // 积水状态 = 无积水
        entity.setWaterloggingState(WaterloggingStateEnum.NO_WATERLOGGING);
        return entity;
    }

    /**
     * 命名实例：金水区720降雨（方圆对象实体原名：金水区720降雨；实例标识 9ff5fc83b9ee4f8b92b5d8a03367e47b）
     */
    private RainfallYuAreaEntity buildJinshui720Rainfall() {
        RainfallYuAreaEntity entity = new RainfallYuAreaEntity("9ff5fc83b9ee4f8b92b5d8a03367e47b");
        // 降雨 = 引用命名实例 郑州720暴雨
        entity.setRainfall((RainfallEntity) namedInstance("ad62eaa9e5f247999e984c9a6f5d0614"), this);
        // 区域 = 引用命名实例 金水区
        entity.setArea((AreaEntity) namedInstance("9ae9e75395f24d48aa0b38b8d514343a"), this);
        // 雨量序列 = 映射，3 个键值对
        entity.setRainfallSeries(newInline1());
        // 当前雨强 = 1.5
        entity.setCurrentRainIntensity(1.5D);
        return entity;
    }

    /**
     * 命名实例：0149次列车—初始停靠月季公园站（方圆对象实体原名：0149次列车—初始停靠月季公园站；实例标识 9ff9164ba50d4128a4155acc903f448b）
     */
    private StationYuTrainEntity buildTrainChuShiDockingYueJiGongYuanZhan0149() {
        StationYuTrainEntity entity = new StationYuTrainEntity("9ff9164ba50d4128a4155acc903f448b");
        // 车站 = 引用命名实例 月季公园站
        entity.setStation((StationEntity) namedInstance("0706439a8eed494495a73555547a2011"), this);
        // 列车 = 引用命名实例 0149次列车
        entity.setTrain((TrainEntity) namedInstance("1b47d1c4d9db43f78d521e0b0e6758e4"), this);
        // 离站是否允许 = false
        entity.setDepartureAllowed(false);
        // 规定停站时长 = 30
        entity.setPrescribedStopDuration(30L);
        return entity;
    }

    /**
     * 命名实例：5号线上行沙口路—月季公园区间（方圆对象实体原名：5号线上行沙口路—月季公园区间；实例标识 a51b83d85c86436aa06b4983a4afa922）
     */
    private LineWithSectionEntity buildXianShangXingShakouluYueJiGongYuanSection5() {
        LineWithSectionEntity entity = new LineWithSectionEntity("a51b83d85c86436aa06b4983a4afa922");
        // 地铁线路 = 引用命名实例 郑州地铁5号线上行
        entity.setMetroLine((MetroLineEntity) namedInstance("25eb787f32e74690beef2bbdf6fce309"), this);
        // 地铁区间 = 引用命名实例 沙口路—月季公园区间
        entity.setMetroSection((MetroSectionEntity) namedInstance("8b54e94d7bf94f22a1088786152a2879"), this);
        // 区间起点里程 = 1027
        entity.setSectionStartMileage(1027.0D);
        // 区间终点里程 = 2707
        entity.setSectionEndMileage(2707.0D);
        return entity;
    }

    /**
     * 命名实例：0149次列车—初始停靠海滩寺站（方圆对象实体原名：0149次列车—初始停靠海滩寺站；实例标识 ac161e5bf26143dd97d9380ebd1e66ac）
     */
    private StationYuTrainEntity buildTrainChuShiDockingHaitansiZhan0149() {
        StationYuTrainEntity entity = new StationYuTrainEntity("ac161e5bf26143dd97d9380ebd1e66ac");
        // 车站 = 引用命名实例 海滩寺站
        entity.setStation((StationEntity) namedInstance("76d4438ca4034fc9a2a739ba25585a28"), this);
        // 列车 = 引用命名实例 0149次列车
        entity.setTrain((TrainEntity) namedInstance("1b47d1c4d9db43f78d521e0b0e6758e4"), this);
        // 离站是否允许 = false
        entity.setDepartureAllowed(false);
        // 规定停站时长 = 30
        entity.setPrescribedStopDuration(30L);
        return entity;
    }

    /**
     * 命名实例：郑州720暴雨（方圆对象实体原名：郑州720暴雨；实例标识 ad62eaa9e5f247999e984c9a6f5d0614）
     */
    private RainfallEntity buildZhengzhou720Rainstorm() {
        RainfallEntity entity = new RainfallEntity("ad62eaa9e5f247999e984c9a6f5d0614");
        return entity;
    }

    /**
     * 命名实例：沙口路站（方圆对象实体原名：沙口路站；实例标识 c3217e0d151a4853b15cf4258149a72f）
     */
    private GeoPointEntity buildShakouluZhan() {
        GeoPointEntity entity = new GeoPointEntity("c3217e0d151a4853b15cf4258149a72f");
        // 经度 = 113.640426
        entity.setLongitude(113.640426D);
        // 纬度 = 34.770541
        entity.setLatitude(34.770541D);
        return entity;
    }

    /**
     * 命名实例：海滩寺—沙口路区间（方圆对象实体原名：海滩寺—沙口路区间；实例标识 c4ba14fc93d24db8a3c2ee2611e58eaf）
     */
    private MetroSectionEntity buildHaitansiShakouluSection() {
        MetroSectionEntity entity = new MetroSectionEntity("c4ba14fc93d24db8a3c2ee2611e58eaf");
        // 长度 = 1027
        entity.setLength(1027.0D);
        // 等效储水宽度 = 3
        entity.setEquivalentStorageWidth(3.0D);
        // 危险水深 = 0.1
        entity.setDangerDepth(0.1D);
        // 迫停水深 = 0.15
        entity.setForcedStopDepth(0.15D);
        // 积水量 = 0
        entity.setWaterVolume(0.0D);
        // 代表性水深 = 0
        entity.setRepresentativeDepth(0.0D);
        // 是否放行 = true
        entity.setReleaseAllowed(true);
        // 名称 = 海滩寺—沙口路区间
        entity.setName("海滩寺—沙口路区间");
        // 代表底高程 = 95
        entity.setRepresentativeFloorElevation(95.0D);
        // 积水状态 = 无积水
        entity.setWaterloggingState(WaterloggingStateEnum.NO_WATERLOGGING);
        // 区间水泵状态 = 关闭
        entity.setSectionShuiBengState(ShuiBengRunningStateEnum.GUAN_BI);
        return entity;
    }

    /**
     * 命名实例：月季公园站—沙月区间（方圆对象实体原名：月季公园站—沙月区间；实例标识 d67ef714d02245d6a625e1475d1458d6）
     */
    private SectionYuStationEntity buildYueJiGongYuanZhanShaYueSection() {
        SectionYuStationEntity entity = new SectionYuStationEntity("d67ef714d02245d6a625e1475d1458d6");
        // 区间 = 引用命名实例 沙口路—月季公园区间
        entity.setSection((MetroSectionEntity) namedInstance("8b54e94d7bf94f22a1088786152a2879"), this);
        // 车站 = 引用命名实例 月季公园站
        entity.setStation((StationEntity) namedInstance("0706439a8eed494495a73555547a2011"), this);
        // 区间相对车站的位置 = 里程减小侧
        entity.setSectionXiangDuiStationDePosition(SectionXiangDuiStationDePositionEnum.MILEAGE_DECREASE_CE);
        // 车站相对区间的位置 = 大里程端
        entity.setStationXiangDuiSectionDePosition(StationXiangDuiSectionDePositionEnum.DA_MILEAGE_DUAN);
        // 连接处底高程 = 95
        entity.setJunctionFloorElevation(95.0D);
        // 有效过水宽度 = 1
        entity.setEffectiveFlowWidth(1.0D);
        // 水流系数 = 0.4
        entity.setFlowCoeff(0.4D);
        return entity;
    }

    /**
     * 命名实例：沙口路站（方圆对象实体原名：沙口路站；实例标识 dba985aafc7642608402e5f89c333be0）
     */
    private StationEntity buildShakouluZhan2() {
        StationEntity entity = new StationEntity("dba985aafc7642608402e5f89c333be0");
        // 站内积水量 = 0
        entity.setStationWaterVolume(0.0D);
        // 失效超高阈值 = 0.02
        entity.setFailureThreshold(0.02D);
        // 失效持续时间 = 60
        entity.setFailureDuration(60.0D);
        // 挡水墙顶高程 = 100.3
        entity.setFloodWallTopElevation(100.3D);
        // 名称 = 沙口路站
        entity.setName("沙口路站");
        // 排水额定能力 = 30
        entity.setRatedDrainCapacity(30.0D);
        // 站内底高程 = 95
        entity.setStationFloorElevation(95.0D);
        // 等效蓄水面积 = 1000
        entity.setEquivalentStorageArea(1000.0D);
        // 站内水深 = 0
        entity.setStationWaterDepth(0.0D);
        // 位置 = 引用命名实例 沙口路站
        entity.setPosition((GeoPointEntity) namedInstance("c3217e0d151a4853b15cf4258149a72f"), this);
        // 积水状态 = 无积水
        entity.setWaterloggingState(WaterloggingStateEnum.NO_WATERLOGGING);
        // 挡水墙状态 = 完好
        entity.setFloodWallState(FloodWallStateEnum.INTACT);
        // 完好时过水宽度 = 0.2
        entity.setIntactFlowWidth(0.2D);
        // 失效后过水宽度 = 1
        entity.setFailedFlowWidth(1.0D);
        // 入口底高程 = 100
        entity.setInletFloorElevation(100.0D);
        // 入口流量系数 = 0.36
        entity.setInletFlowCoeff(0.36D);
        // 超限累计时间 = 0
        entity.setOverlimitDuration(0.0D);
        // 车站水泵状态 = 关闭
        entity.setStationShuiBengState(ShuiBengRunningStateEnum.GUAN_BI);
        return entity;
    }

    /**
     * 命名实例：沙口路站—海沙区间（方圆对象实体原名：沙口路站—海沙区间；实例标识 dc874776aead44cc923b3519c1b13626）
     */
    private SectionYuStationEntity buildShakouluZhanHaiShaSection() {
        SectionYuStationEntity entity = new SectionYuStationEntity("dc874776aead44cc923b3519c1b13626");
        // 区间 = 引用命名实例 海滩寺—沙口路区间
        entity.setSection((MetroSectionEntity) namedInstance("c4ba14fc93d24db8a3c2ee2611e58eaf"), this);
        // 车站 = 引用命名实例 沙口路站
        entity.setStation((StationEntity) namedInstance("dba985aafc7642608402e5f89c333be0"), this);
        // 区间相对车站的位置 = 里程减小侧
        entity.setSectionXiangDuiStationDePosition(SectionXiangDuiStationDePositionEnum.MILEAGE_DECREASE_CE);
        // 车站相对区间的位置 = 大里程端
        entity.setStationXiangDuiSectionDePosition(StationXiangDuiSectionDePositionEnum.DA_MILEAGE_DUAN);
        // 连接处底高程 = 95
        entity.setJunctionFloorElevation(95.0D);
        // 有效过水宽度 = 1
        entity.setEffectiveFlowWidth(1.0D);
        // 水流系数 = 0.4
        entity.setFlowCoeff(0.4D);
        return entity;
    }

    /**
     * 命名实例：金水区沙口路站（方圆对象实体原名：金水区沙口路站；实例标识 e2572e18945e43f1a68baa368df46870）
     */
    private AreaYuStationEntity buildJinshuiShakouluZhan() {
        AreaYuStationEntity entity = new AreaYuStationEntity("e2572e18945e43f1a68baa368df46870");
        // 区域 = 引用命名实例 金水区
        entity.setArea((AreaEntity) namedInstance("9ae9e75395f24d48aa0b38b8d514343a"), this);
        // 车站 = 引用命名实例 沙口路站
        entity.setStation((StationEntity) namedInstance("dba985aafc7642608402e5f89c333be0"), this);
        return entity;
    }

    /**
     * 命名实例：上行—海滩寺站（方圆对象实体原名：上行—海滩寺站；实例标识 ed4a8ab2744f453f9447ae40273409e2）
     */
    private LineWithStationEntity buildShangXingHaitansiZhan() {
        LineWithStationEntity entity = new LineWithStationEntity("ed4a8ab2744f453f9447ae40273409e2");
        // 地铁线路 = 引用命名实例 郑州地铁5号线上行
        entity.setMetroLine((MetroLineEntity) namedInstance("25eb787f32e74690beef2bbdf6fce309"), this);
        // 车站 = 引用命名实例 海滩寺站
        entity.setStation((StationEntity) namedInstance("76d4438ca4034fc9a2a739ba25585a28"), this);
        // 线路里程 = 0
        entity.setLineMileage(0.0D);
        // 站点序号 = 1
        entity.setZhanDianIndex(1L);
        // 站点角色 = 始发站
        entity.setZhanDianJiaoSe(ZhanDianJiaoSeEnum.ORIGIN_STATION);
        return entity;
    }

    /**
     * 命名实例：事件播报（方圆对象实体原名：事件播报；实例标识 f0b7dc12a655412a88efc9bb4732ec75）
     */
    private ShiJianQiangEntity buildShiJianBoBao() {
        ShiJianQiangEntity entity = new ShiJianQiangEntity("f0b7dc12a655412a88efc9bb4732ec75");
        return entity;
    }

    /**
     * 命名集合实例：车站区间集（方圆对象实体原名：车站区间集；实例标识 34c7a142938b4a81a139b43fcb270560）
     */
    private List<SectionYuStationEntity> buildStationSectionJi() {
        return new java.util.ArrayList<>(java.util.List.of((SectionYuStationEntity) namedInstance("18f7db7f77bb4e99808a20eefe2bf3fe"), (SectionYuStationEntity) namedInstance("dc874776aead44cc923b3519c1b13626"), (SectionYuStationEntity) namedInstance("57bd1afab801438995778c528fa28cd8"), (SectionYuStationEntity) namedInstance("d67ef714d02245d6a625e1475d1458d6")));
    }

    /**
     * 命名集合实例：地铁线路集（方圆对象实体原名：地铁线路集；实例标识 45b813df91214064bfb77813450cba54）
     */
    private List<MetroLineEntity> buildMetroLineJi() {
        return new java.util.ArrayList<>(java.util.List.of((MetroLineEntity) namedInstance("25eb787f32e74690beef2bbdf6fce309"), (MetroLineEntity) namedInstance("7d57445593f14e73872ad04d72c500d1")));
    }

    /**
     * 命名集合实例：5号线途径车站（方圆对象实体原名：5号线途径车站；实例标识 4950dd12549b4fcd9c77e955bb9b5f82）
     */
    private List<LineWithStationEntity> buildXianTuJingStation5() {
        return new java.util.ArrayList<>(java.util.List.of((LineWithStationEntity) namedInstance("ed4a8ab2744f453f9447ae40273409e2"), (LineWithStationEntity) namedInstance("5cd95fcda14e4042b5ebd03863519ca1"), (LineWithStationEntity) namedInstance("639764b3b83a4fe0aa5827bde8ad37cb"), (LineWithStationEntity) namedInstance("8edf7aa57ac64a3eafc1befe970baac0"), (LineWithStationEntity) namedInstance("525b72c52cd34665b60878b8b175bfc6"), (LineWithStationEntity) namedInstance("3614824a5f5f4b69987950381c989d02")));
    }

    /**
     * 命名集合实例：5号线途径区间（方圆对象实体原名：5号线途径区间；实例标识 7e573bdf97a64b4bb299469396e56501）
     */
    private List<LineWithSectionEntity> buildXianTuJingSection5() {
        return new java.util.ArrayList<>(java.util.List.of((LineWithSectionEntity) namedInstance("965efc7b40404f3eb46fb36b38d2ca7a"), (LineWithSectionEntity) namedInstance("a51b83d85c86436aa06b4983a4afa922"), (LineWithSectionEntity) namedInstance("7e7f4e91fc3c43a182a82ff1fad1507c"), (LineWithSectionEntity) namedInstance("8673fd87e48c4431a4cde959682f4afd")));
    }

    /**
     * 命名集合实例：全部区间（方圆对象实体原名：全部区间；实例标识 a89efdf32b1a408896efe98f40c61e45）
     */
    private List<MetroSectionEntity> buildQuanBuSection() {
        return new java.util.ArrayList<>(java.util.List.of((MetroSectionEntity) namedInstance("c4ba14fc93d24db8a3c2ee2611e58eaf"), (MetroSectionEntity) namedInstance("8b54e94d7bf94f22a1088786152a2879")));
    }

    /**
     * 命名集合实例：全部车站（方圆对象实体原名：全部车站；实例标识 b58991f6b07d4a36af5d26a8233338b1）
     */
    private List<StationEntity> buildQuanBuStation() {
        return new java.util.ArrayList<>(java.util.List.of((StationEntity) namedInstance("76d4438ca4034fc9a2a739ba25585a28"), (StationEntity) namedInstance("dba985aafc7642608402e5f89c333be0"), (StationEntity) namedInstance("0706439a8eed494495a73555547a2011")));
    }

    private LineWithTrainEntity newInline0() {
        LineWithTrainEntity value = new LineWithTrainEntity(nextInstanceId("LineWithTrain"));
        register(value);
        return value;
    }

    private Map<Long, Double> newInline1() {
        Map<Long, Double> value = new java.util.LinkedHashMap<>();
        value.put(1626696000000L, 16.7D);
        value.put(1626699600000L, 0.83D);
        value.put(1626703200000L, 2.5D);
        return value;
    }
}
