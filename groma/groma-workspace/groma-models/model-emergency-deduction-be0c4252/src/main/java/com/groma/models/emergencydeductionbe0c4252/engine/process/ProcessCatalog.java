package com.groma.models.emergencydeductionbe0c4252.engine.process;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.AreaEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.DaYinEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.FileInfoEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.FileServiceEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.FileTypeEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.PlanExecutorEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.PlanGeneratorEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.RainfallEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.Scene1Entity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianQiangEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ShuiBengDiaoYunAnPaiEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.StationYuTrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.ThreeStationTwoSectionWaterloggingYuTrainRunningEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.MetroLineReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.MetroSectionReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.SectionYuTrainReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.StationReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.StationYuTrainReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.entity.api.TrainReadOnly;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShiJianJiBieEnum;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengRunningStateEnum;
import java.lang.Double;
import java.lang.Long;
import java.lang.Object;
import java.lang.String;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 过程目录：按过程定义键新建过程任务；形参以中文原名传值（外部干预、MCP 无会话执行、存档续跑共用）
 */
public final class ProcessCatalog {
    public static final List<GromaModuleRuntime.ProcessDescriptor> PROCESSES = buildProcesses();

    public static final List<GromaModuleRuntime.TypeDescriptor> TYPES = buildTypes();

    private ProcessCatalog() {
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard0() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("dv:designView_01bf4908738a4597bfd802be4ea3af89", "a3ae31f2fca0416db515dbbd5359819f", "积水变化", "Station", "车站", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_04fb48efd78444e3bfc948e0fa91c1f3", "ae6ce890734549a29aa10b5b358bab99", "判断文件是否存在", "FileType", "文件类型", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_056f3493d04945fa903f05ed8168d569", "6cb3e50813844d968e93f7d52bc44d74", "列车进入线路", "ThreeStationTwoSectionWaterloggingYuTrainRunning", "三站两区间积水与列车运行", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_0a49a92c3611407694eaa35026ca0977", "b4991ae9864a4b67ba3223b607170e2c", "停站", "Train", "列车", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_1b73c423184146c8a75311c63d4a678b", "4b19b9f71d134f588bb6407e2dee8e49", "确定连接处过水情况", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_1bcaab56b04f47f9962e39f06be31530", "3abf495a21964773849b76d88ff79d9d", "积水变化", "MetroSection", "地铁区间", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_1c59dce00cd34a20a9fdd4cd86cb8a68", "8b8a191ab3ee4ade925742c9b27dc55d", "进站", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_20429edae09c4d11990ce491ad93bbe7", "8ed96d2ac61e477dab9881b138d3deb4", "选择目标车站", "ShuiBengDiaoYunAnPai", "水泵调运安排", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_218a29d6cd004955b234ad6b1bafc7b6", "4da6a71b5a2943d887fd9249ef48d05c", "判断是否为空文件", "FileType", "文件类型", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_23f5c944d1b14bc8b5dc0ecf9a64842d", "d46371c80e74483281015518d991c1ec", "调运水泵至区间", "ShuiBengDiaoYunAnPai", "水泵调运安排", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_27fbff3727ba4e6e88be81b347d199cd", "00e1ecd0cd0e46d491fc84b4b8f0e89a", "整理停站结束播报内容", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_36a9d8cc84dc4a028c6af1291adb38d3", "712d0d0c239a41e79b7b4ebbdf98f74a", "列车进入线路", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_3ae6607e8ea54081b9e1328c0b474001", "24e5278e1e344669af651c1e243375cd", "车站排水", "Station", "车站", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_3cb8a3fcf43c4395965fb5f0c238c442", "b74e3c53f1954359ade679670b183da0", "播报内容整理", "ThreeStationTwoSectionWaterloggingYuTrainRunning", "三站两区间积水与列车运行", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_426fa0412d964c338728323d41b5f226", "8fc86200cd7e4a48a15b6d8782cb800a", "获取雨量序列", "Rainfall", "降雨", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_482a71540fef436f89877d8122f645f6", "298f7e2bd38e40bc986a6ae59ccd13da", "区域与站内水流交换", "Station", "车站", "耗时过程", true, ""));
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard1() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("dv:designView_4ecaebe3db844a4da78ad90034ec1c51", "19b10600868b4cf7a973c37ff9f8cb72", "水流交换间隔", "Station", "车站", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_5ba52d31a62c4e58be7d57783e36ee7f", "8dc2fb4c8ff847a593668e65a6d21a0a", "确定下一站", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_5bba6ba45a11411e831e093cb60f3d69", "8873bc2ff1d94a6d83330aa16e88e544", "整理到达终点站播报内容", "ThreeStationTwoSectionWaterloggingYuTrainRunning", "三站两区间积水与列车运行", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_5ea06a7eec4e42ef90c092ca8a2e40d6", "94b1a4603f0d42b3a4ac052c23574c08", "发车准备", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_604fee110de149528658fca26b9bc1be", "7a33f666b2504f76af78878b07c5f1ba", "列车折返", "ThreeStationTwoSectionWaterloggingYuTrainRunning", "三站两区间积水与列车运行", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_659efee68fd74a0a86fa968e044a59aa", "bf6717304c85425eb4e697d24ab6d95a", "文件初始化", "FileType", "文件类型", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_6d7581281748440a9fd44432d4eb41c5", "9543a258c6704e0db6587002aecbca33", "挡水墙承受水压", "Station", "车站", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_705591477a384af6a9f65d213654fbf0", "3ecd0c702c284dc5ab8541fba5a9d4cc", "整理折返播报内容", "ThreeStationTwoSectionWaterloggingYuTrainRunning", "三站两区间积水与列车运行", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_7d020c77ad3a47c782104cb707cb874c", "41ae782928644a3eac2546c822939858", "车站水流入区间", "MetroSection", "地铁区间", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_80233ba35326427aa7886a6ec6051604", "615b216a7eba490a90e986eeae52eea9", "读取文本内容", "FileType", "文件类型", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_842c3c685c2d44339b0e35f9711b8c64", "06abcd24dc3d437d87848a530b6497c0", "站内水回流地面", "Station", "车站", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_8752b1f03c6542cbb8b530fdc8dd4a76", "5346109c71f540feb1d20af2eb5264fb", "入口过水", "Station", "车站", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_8eb98d33373142d4bccc741b8030ad79", "bd278e90714846c3ae0b62155038aaf4", "确定行驶区间", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_8fb4f5d581f048299e16111bb3a905c3", "3ed48efb20304acf861ea69ac4df472f", "到达站点", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_8ffd5688c2424453ad1bd891f063b696", "2acffbee4aea4defb41f1bb4bfea8ad7", "沿区间前进", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_93b5c2afe97f4f76a72e6b7ea320098f", "b5ba1c22ab084b48878a54ca62aa96f4", "进入区间", "Train", "列车", "瞬时算子", false, ""));
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard2() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("dv:designView_948c5237265949a3867719f55f74445f", "799b1451e869473ebeba55c513adf85d", "整理离站播报内容", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_DcjVkhPcGhRgegcUyRW", "BubMgjTXeY6IhWjh0lr", "区间行驶", "Train", "列车", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_MvvyGi0LcX9iR69WM8I", "ezFrplTnwYOgGctzhFY", "计算处置时间", "PlanGenerator", "方案生成器", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_OOXqh0GmgsYvH1ib5VE", "gBuS0gKq7jd1fw7Zfmy", "降雨", "Rainfall", "降雨", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_a26db290b7ef4759a2d8022484785ea0", "b2b2a3b6e5de4dcf92a3b27d5cbd8f4a", "打印", "DaYin", "打印", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_a46726c733ac429dbe0ce1eb2fc54e3c", "0d6c7afa2ece467cbdb684e5f169999d", "地面水流入车站", "Station", "车站", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_ada25c5f31434b349ab9f8726dd4065d", "29bbca6a7d03435bb7616d4eb557336b", "水流交换间隔", "MetroSection", "地铁区间", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_bd1cc2e737b348a6a07353a05b0bebbb", "395564f2fb0e488cb13e71e8ba730e98", "整理到达车站播报内容", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_c4ac997e396a44ab9f5fc1b1e9fd3dad", "82ff79e0d8d24c82b25936a5ed9a64fd", "选择目标区间", "ShuiBengDiaoYunAnPai", "水泵调运安排", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_cJDNo2vlnmlm63IXjzL", "z1DiHlSmITbYR4VWDAD", "车站与区间水流交换", "MetroSection", "地铁区间", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_cb9e8a737c4a43e59668aa50e2efadac", "f3209b88378344bf9007d2f37a14b396", "确定两端水位", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_cdde0d4d23cc4264a7501fd97d4b779d", "1c1a893344694c1fb4b0137ba913c8e1", "关键事件记录", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_ce28f4ee6c8943e8b83148d5d20670ec", "cb44b83e8e7547629a8afe8600910811", "区间水回流车站", "MetroSection", "地铁区间", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_d12b2dde86bf4788848bf1c7a0f38d09", "0a697c6e18b54082a8f1c9b127a2c01f", "降雨汇水", "Area", "区域", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_d1a43c39492f43659f80348172ad035b", "10623ab0246a4119aa419ef8f63e6224", "地表排水", "Area", "区域", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_df2879a859c0440ea0eff3095fe97b3c", "6470f8dd90d4403797502d919a83f64e", "获取本步时长", "", "独立过程", "耗时过程", true, ""));
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard3() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("dv:designView_dwEzwNgYLQ58ogyHUC3", "02VF8jfZ7JzW21N3U9G", "积水变化", "Area", "区域", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_e8e26cda1c2f4b209ab2652be10091b7", "db07a139cb484550ae3f3f88d777d8ee", "离站", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_ea55ab213d4f4cc79adcab72d80e7bc8", "83e884099f1740a2b714d1cf935ea7b9", "查找下一站", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_ed550dbf309645af9ebde6ca0c76e6c4", "575a88cce3f84667a13ef3a3dad186df", "整理开始停站播报内容", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_ef0590cd6cd3429aad670edfe8511d26", "2cbe03df788a4b2f828bb808a0a1cd02", "水深变化", "MetroSection", "地铁区间", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_f028f98f67424123b2d6c9451de6ff68", "6bb70738689f40b4a136eedebd43be4d", "水泵状态变化", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_f80cad42c0de442da0bb896bf78b7f81", "ad78404b0c1c449596865751579cec32", "调运水泵至车站", "ShuiBengDiaoYunAnPai", "水泵调运安排", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_ujCv6uwwAu7p52ibjW8", "Tz6Ao7NDKuc8ZRBoumy", "区间排水", "MetroSection", "地铁区间", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("dv:designView_w4boWQZLsykjPvg7DUu", "kM2NIf5GDJU9zu4oqLF", "执行方案", "PlanExecutor", "方案执行器", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:0488f0a1f31c4dd0903937cd1a66bf31", "0488f0a1f31c4dd0903937cd1a66bf31", "车站无积水", "Station", "车站", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:117a2c663af644e4b66488d2c3883ef5", "117a2c663af644e4b66488d2c3883ef5", "区间积水", "MetroSection", "地铁区间", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:12dd0d1e7bb742338b207e744d0babba", "12dd0d1e7bb742338b207e744d0babba", "经历调运耗时", "ShuiBengDiaoYunAnPai", "水泵调运安排", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:12f0958dd23248cbaa0f82902fced93a", "12f0958dd23248cbaa0f82902fced93a", "生成停靠关联", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:14b26236d04b4786a0f155a68a567a88", "14b26236d04b4786a0f155a68a567a88", "创建新事件", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:3HLFTMRfA7NOuacH7QV", "3HLFTMRfA7NOuacH7QV", "转换为积水状态", "Area", "区域", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:3UULlXsUgqgKXOiinlG", "3UULlXsUgqgKXOiinlG", "读取文本内容", "FileService", "文件服务", "瞬时算子", false, ""));
    }

    /**
     * 过程描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard4() {
        return List.of(new GromaModuleRuntime.ProcessDescriptor("ent:4d2ce0d5a9df46a1bd4d889be9c1f7f1", "4d2ce0d5a9df46a1bd4d889be9c1f7f1", "创建运行关联", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:87ca38bebf4b48ad9f34c55ed275b53e", "87ca38bebf4b48ad9f34c55ed275b53e", "区间无积水", "MetroSection", "地铁区间", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:92138cf35daa4b36ba3173891e6197a5", "92138cf35daa4b36ba3173891e6197a5", "过程1", "Rainfall", "降雨", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:9b5e505145214242999941299fcaa3c5", "9b5e505145214242999941299fcaa3c5", "生成关联", "Train", "列车", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:IeK32FL7HMYxvSd4PnP", "IeK32FL7HMYxvSd4PnP", "判断文件是否为空", "FileService", "文件服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:Ne04mUfbnKpBEjTlARK", "Ne04mUfbnKpBEjTlARK", "文件初始化", "FileService", "文件服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:R4yssk5cauVoZXGtqkM", "R4yssk5cauVoZXGtqkM", "逐行读取文件内容", "FileService", "文件服务", "耗时过程", true, ""), new GromaModuleRuntime.ProcessDescriptor("ent:VR7B8nyCkvKvfqeFkCi", "VR7B8nyCkvKvfqeFkCi", "转换为无积水状态", "Area", "区域", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:W8SIM4NfHrjmAZjBrvg", "W8SIM4NfHrjmAZjBrvg", "过程成员1", "", "独立过程", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:WgK8PvOdlWTIEGBJmhY", "WgK8PvOdlWTIEGBJmhY", "转换JSON", "ShiJianQiang", "事件墙", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:a944e7a39bd345bcb5a86ca9e01c5fc5", "a944e7a39bd345bcb5a86ca9e01c5fc5", "过程成员1", "Scene1", "场景1", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:caf5bfb8f902429f9a93da284b154715", "caf5bfb8f902429f9a93da284b154715", "车站有积水", "Station", "车站", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:d71e069fa1a54d0bb2127e94e1fe8cb6", "d71e069fa1a54d0bb2127e94e1fe8cb6", "挡水墙失效", "Station", "车站", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:eea97f1cf69f42ea810fbe25c1f6a507", "eea97f1cf69f42ea810fbe25c1f6a507", "经历调运耗时", "ShuiBengDiaoYunAnPai", "水泵调运安排", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:rxdnGDCWlbpOGBwd3RG", "rxdnGDCWlbpOGBwd3RG", "判断文件是否存在", "FileService", "文件服务", "瞬时算子", false, ""), new GromaModuleRuntime.ProcessDescriptor("ent:v9LJkTS4EvrkKheijfw", "v9LJkTS4EvrkKheijfw", "形成备选响应方案", "PlanGenerator", "方案生成器", "瞬时算子", false, ""));
    }

    /**
     * 类型描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> typeDescriptorShard0() {
        return List.of(new GromaModuleRuntime.TypeDescriptor("MetroLine", "地铁线路", "212361c29e6a4b8ba0e465f794bbf402", List.of(new GromaMemberMeta("f3e018601a8e4f2e9970521e215351db", "线路名称", "lineName", "BASE", "java.lang.String", ""), new GromaMemberMeta("665c88a00f6b4422bdb941b317eac27e", "起点里程", "startMileage", "BASE", "double", "m"), new GromaMemberMeta("928106cee76e431d976faf71fe3c4d57", "终点里程", "endMileage", "BASE", "double", "m"), new GromaMemberMeta("88b3c4faaa8e480f93887072365446cb", "沿里程增大方向", "alongIncreasingMileage", "BASE", "boolean", ""))), new GromaModuleRuntime.TypeDescriptor("GeoRoute", "地理路线", "3e8a3fd5eea84ed5a3a97e97cfbf8b21", List.of(new GromaMemberMeta("d8c2a35176844ee2b88e141d1630fdc2", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.emergencydeductionbe0c4252.model.entity.GeoPointEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("Rainfall", "降雨", "3l3pRVNflea4Z0AgrKM", List.of()), new GromaModuleRuntime.TypeDescriptor("ShuiBengDiaoYunAnPai", "水泵调运安排", "480e35957e1c496d861845ea0d2d393c", List.of(new GromaMemberMeta("414877c915cd40eda27df6b9975e845c", "调运水泵", "diaoYunShuiBeng", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.YiDongShuiBengEntity", ""), new GromaMemberMeta("3a938a0b4dc748e4af6847adce0785e7", "目标区间", "targetSection", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity", ""), new GromaMemberMeta("05a5af6230d6496cae649fba4f80594b", "目标车站", "targetStation", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity", ""), new GromaMemberMeta("6db9258b029d41afbc44ef0724930a8e", "水泵部署车站关联", "shuiBengBuShuStationRelation", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.StationYuYiDongShuiBengEntity", ""), new GromaMemberMeta("c29ad89726624041a765d30e45dbf229", "水泵部署区间关联", "shuiBengBuShuSectionRelation", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuYiDongShuiBengEntity", ""), new GromaMemberMeta("f07ba6dd833845e2aa4b8fed154ddc7e", "车站标识", "stationIdentifier", "BASE", "long", ""), new GromaMemberMeta("fb8155adb3ec4bd9984654692b396313", "区间标识", "sectionIdentifier", "BASE", "long", ""))), new GromaModuleRuntime.TypeDescriptor("DaYin", "打印", "4cdb5f95ea7f4ccaa8f82295cb05243d", List.of(new GromaMemberMeta("e7fa6a44d262465fb8da7319b543facc", "打印内容", "daYinContent", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("FileType", "文件类型", "53fc8e5ecfa54f1ba763324fcc8ff234", List.of(new GromaMemberMeta("abc7c313392342d8bb2f1a44ef593248", "路径", "path", "BASE", "java.lang.String", ""), new GromaMemberMeta("f4b4b5db6ed34dab888b16dd765d6e1d", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("cac814e0b36746918e3fc1417d61a2b9", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("bda2971e273d43348520736daa19043f", "大小", "size", "BASE", "double", ""), new GromaMemberMeta("8bf20fa960b54e8c9fd6447f3b56a3aa", "创建时间", "createTime", "BASE", "long", ""), new GromaMemberMeta("a866e42f8fda44218b66fd816ea74285", "修改时间", "modifyTime", "BASE", "long", ""), new GromaMemberMeta("60d738e97a4e475ca0fac8ded93eb673", "哈希值", "hashValue", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("GeoRegion", "地理区域", "6a9f3429d638424c85ed1b7eb01d81b8", List.of(new GromaMemberMeta("9a2ff5616c184ce68b0c3c5eb5480da5", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.emergencydeductionbe0c4252.model.entity.GeoPointEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("Area", "区域", "Ap9lIerPholgB6pZsPK", List.of(new GromaMemberMeta("U4hlS9h2A3BRHvYreLQ", "汇水面积", "catchmentArea", "BASE", "double", "m²"), new GromaMemberMeta("I4Li5vyu7ooEnVmn7CJ", "径流系数", "runoffCoeff", "BASE", "double", "0.8"), new GromaMemberMeta("HlPl6GEFFdesHgWlljr", "等效蓄水面积", "equivalentStorageArea", "BASE", "double", "m²"), new GromaMemberMeta("IWDuuv2VnZl8U4n4aO1", "地面高程", "groundElevation", "BASE", "double", "m"), new GromaMemberMeta("VotpFg4Ppd3dyx0IlQL", "地表排水能力", "surfaceDrainCapacity", "BASE", "double", "m³/min"), new GromaMemberMeta("Wr4UkP4CgffWlqQlBst", "积水量", "waterVolume", "BASE", "double", "m³"), new GromaMemberMeta("2UghvaSfZXDmVelSLP7", "积水深度", "waterDepth", "BASE", "double", "m"), new GromaMemberMeta("z5XqnQNitHb3F3u1WVz", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("8wGHkihk8FmwSKsN4l0", "位置", "position", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.GeoRegionEntity", ""), new GromaMemberMeta("2MnZtKLl7hv7vWobgOq", "积水状态", "waterloggingState", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.WaterloggingStateEnum", ""))), new GromaModuleRuntime.TypeDescriptor("ShiJian", "事件", "DjVavK9aSh7j1B44r8S", List.of(new GromaMemberMeta("WehqsYqK7ROuCh9WPg2", "时间", "time", "BASE", "long", ""), new GromaMemberMeta("DE0tPmPlGlspbgbSDOq", "事件内容", "shiJianContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("e36IPqDgafCsXGZCn4I", "事件级别", "shiJianJiBie", "REF", "java.lang.Object", ""), new GromaMemberMeta("UvnKkHK4lFZ87MEyxIs", "事件图片", "shiJianTuPian", "BASE", "java.lang.String", ""), new GromaMemberMeta("rh15oM5LYVPZeGoW9Wa", "事件链接", "shiJianLianJie", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("FileService", "文件服务", "GtRoliXRxTpIg4tV7le", List.of()), new GromaModuleRuntime.TypeDescriptor("PlanGenerator", "方案生成器", "Ixg8yNnjX5kMBXtkNHq", List.of(new GromaMemberMeta("Dv2dVhPs66QxF6UrFeJ", "备选方案列表", "candidatePlanList", "LIST", "java.util.List<com.groma.models.emergencydeductionbe0c4252.model.entity.DisposalPlanEntity>", ""), new GromaMemberMeta("FWdsrQiA1EdMMb5t4o6", "降雨", "rainfall", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.RainfallEntity", ""), new GromaMemberMeta("gTZLJneUVZ1YPkF7PO6", "地面积水区", "surfaceWaterloggingArea", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.AreaEntity", ""), new GromaMemberMeta("84B2uY2bpPrPmcL8L7c", "挡水墙", "floodWall", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity", ""), new GromaMemberMeta("OIeAjQnhapFXNuFZxsE", "地铁区间", "metroSection", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity", ""), new GromaMemberMeta("xEzK0gzc1ftWHz3RdH3", "列车", "train", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity", ""))), new GromaModuleRuntime.TypeDescriptor("PlanExecutor", "方案执行器", "UrnMgdozR6U0RD16t7e", List.of(new GromaMemberMeta("HB7zpDC3Io6LenM9r40", "在行方案", "activePlan", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.DisposalPlanEntity", ""), new GromaMemberMeta("Kv3sm5mmHP0jqffYvyj", "当前方案阶段", "currentPlanStage", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.TaskStateEnum", ""), new GromaMemberMeta("1KkOErFnwMazQcD9PJ5", "实际下达时刻", "actualIssueTime", "BASE", "double", ""), new GromaMemberMeta("goZAX8DLcpWijUPELNo", "实际生效时刻", "actualEffectiveTime", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("YiDongShuiBeng", "移动水泵", "b2895f11e30541b7a0d47bdeaac90403", List.of(new GromaMemberMeta("69188717a51140009906e90b0ec1f3c2", "运行状态", "runningState", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengRunningStateEnum", ""), new GromaMemberMeta("6129083a92004860b4a55a5e8105e63d", "调运状态", "diaoYunState", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengDiaoYunStateEnum", ""), new GromaMemberMeta("4b3c6bff426c49a8927810b6a3c83d1d", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("03b74bbb66b74b689f7c234713d83164", "额定排水能力", "eDingDrainCapacity", "BASE", "double", "m³/min"))), new GromaModuleRuntime.TypeDescriptor("Train", "列车", "blmgbWSWp2tl8mLS8Hl", List.of(new GromaMemberMeta("3prHdGvB6aAt0Cvk9wm", "当前速度", "currentSpeed", "BASE", "double", "m/min"), new GromaMemberMeta("kd3sk7nJKFa0v0BR14B", "迫停时刻", "forcedStopTime", "BASE", "double", "s"), new GromaMemberMeta("D2k0ww0Q9kloCMpEP8y", "初始位置", "initialPosition", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.GeoPointEntity", ""), new GromaMemberMeta("4FHO6noSbBIAfULGvqW", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("d2r495OGTOTyZUr3Mdr", "列车状态", "trainState", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.TrainStateEnum", ""), new GromaMemberMeta("pJUCOlvX09mjxyWQXS3", "方向", "direction", "BASE", "double", ""), new GromaMemberMeta("9f398111defe442eb5ba67916bc4b816", "当前位置", "currentPosition", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.GeoPointEntity", ""), new GromaMemberMeta("edd5a4becbb246d0b27573281fe505b1", "行驶速度", "travelSpeed", "BASE", "double", "m/min"), new GromaMemberMeta("0c63d29c9abb4879b9d7d00451bf1729", "当前线路", "currentLine", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.MetroLineEntity", ""), new GromaMemberMeta("13ea344fea704ca2b85b6f69eee25fde", "是否到达终点站", "arriveTerminalStation", "BASE", "boolean", ""))), new GromaModuleRuntime.TypeDescriptor("GeoPoint", "地理点位", "c4998ee1638a4a9ca0029f21d57850d4", List.of(new GromaMemberMeta("c66c8d5f512d410c8667aea645329f8a", "经度", "longitude", "BASE", "double", ""), new GromaMemberMeta("c345363c20924664b8e94fe5188df806", "纬度", "latitude", "BASE", "double", ""), new GromaMemberMeta("138cb6dd6b224361b9fe2a08f0beca74", "高度", "height", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("MetroSection", "地铁区间", "ePti21Ff4NoXX0BEFnG", List.of(new GromaMemberMeta("3STjshNmiNY3YWdlgDq", "长度", "length", "BASE", "double", "m"), new GromaMemberMeta("Rh6nc1j8tAcdUCnuKQX", "等效储水宽度", "equivalentStorageWidth", "BASE", "double", "m"), new GromaMemberMeta("LMD74Tg9qcp5ruhs4R1", "危险水深", "dangerDepth", "BASE", "double", "m"), new GromaMemberMeta("2xuPiiQeGMWtrC8SnKI", "迫停水深", "forcedStopDepth", "BASE", "double", "m"), new GromaMemberMeta("fRFDbWrlzgCtjnnHJTz", "积水量", "waterVolume", "BASE", "double", "m³"), new GromaMemberMeta("qY81o29keui0h4H9NUq", "代表性水深", "representativeDepth", "BASE", "double", "m"), new GromaMemberMeta("HP53Bw7kWGKvO0CbKWd", "是否放行", "releaseAllowed", "BASE", "boolean", ""), new GromaMemberMeta("Rtfmfcw4bGtzvJsX3V2", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("48bc67258fd1487f8e8dd59c6f8bbbee", "位置", "position", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.GeoRouteEntity", ""), new GromaMemberMeta("7ccfb463b2094938bf1d0b242d5eccbe", "代表底高程", "representativeFloorElevation", "BASE", "double", "m"), new GromaMemberMeta("4e1b90a370ff4da29e932281d0e7a439", "积水状态", "waterloggingState", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.WaterloggingStateEnum", ""), new GromaMemberMeta("e551c890312141bbb17001a0a2f059d9", "区间水泵状态", "sectionShuiBengState", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengRunningStateEnum", ""), new GromaMemberMeta("cb75f9b4c0c249b0b0549880851bb6df", "排水额定能力", "ratedDrainCapacity", "BASE", "double", "m³/min"))));
    }

    /**
     * 类型描述符分片（16 条）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> typeDescriptorShard1() {
        return List.of(new GromaModuleRuntime.TypeDescriptor("Station", "车站", "evCR8qXNrJwtoje0FEf", List.of(new GromaMemberMeta("WmzMJSlPwaBlrlbTNmM", "站内积水量", "stationWaterVolume", "BASE", "double", "m³"), new GromaMemberMeta("5TfQuwdzAb3nzE0DeNj", "失效超高阈值", "failureThreshold", "BASE", "double", "m"), new GromaMemberMeta("7PKTRKRD3bFGouXQXE9", "失效持续时间", "failureDuration", "BASE", "double", "s"), new GromaMemberMeta("QnXPE31gAe7SNzdaqIA", "挡水墙顶高程", "floodWallTopElevation", "BASE", "double", "m"), new GromaMemberMeta("SN0b88PZFvmoZVdkUM8", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("47410dc74df1416ca41810ac1c5603b7", "排水额定能力", "ratedDrainCapacity", "BASE", "double", "m³/min"), new GromaMemberMeta("9b12ea8893b34299aed641602009fe2a", "站内底高程", "stationFloorElevation", "BASE", "double", "m"), new GromaMemberMeta("4d44800600034752b3396be841a3b499", "等效蓄水面积", "equivalentStorageArea", "BASE", "double", "m²"), new GromaMemberMeta("25ea95f2ff4844bf84b2a528f465f8d2", "站内水深", "stationWaterDepth", "BASE", "double", "m"), new GromaMemberMeta("a763f383167e4cfba4c8a6a31a51d93d", "疏散能力", "evacuationCapacity", "BASE", "double", "人/min"), new GromaMemberMeta("a1a79a748db848fc8e4bf96d2a85b696", "位置", "position", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.GeoPointEntity", ""), new GromaMemberMeta("1ffcf85d6d27497a8f6c3d930cf17902", "积水状态", "waterloggingState", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.WaterloggingStateEnum", ""), new GromaMemberMeta("e68ee8c394e2492f9ce67cdeb36800a1", "挡水墙状态", "floodWallState", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.FloodWallStateEnum", ""), new GromaMemberMeta("d7f1b2362ddd431ca79b35ae0ca2975f", "完好时过水宽度", "intactFlowWidth", "BASE", "double", "m"), new GromaMemberMeta("b291a8c48af34222b917aefdb2bd6186", "失效后过水宽度", "failedFlowWidth", "BASE", "double", "m"), new GromaMemberMeta("6c5e657f59954542a2f88921a5dbc4ec", "入口底高程", "inletFloorElevation", "BASE", "double", "m"), new GromaMemberMeta("4552cc9855324150b1f4d31c241c2826", "入口流量系数", "inletFlowCoeff", "BASE", "double", ""), new GromaMemberMeta("dfb99e65d13246369e5bca687df0e7de", "超限累计时间", "overlimitDuration", "BASE", "double", "s"), new GromaMemberMeta("526466e85a624dd1b73ed27ea3faadf4", "车站水泵状态", "stationShuiBengState", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengRunningStateEnum", ""))), new GromaModuleRuntime.TypeDescriptor("FileInfo", "文件信息", "kBqMrvjfh8tkTrIKWEk", List.of(new GromaMemberMeta("Qw90Ju01RwLt1yd5L4G", "创建时间", "createTime", "BASE", "long", ""), new GromaMemberMeta("ULUgi4WDxQKuBMJXuen", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("KAdhc4M6XrYJ6Qwf5Gr", "哈希值", "hashValue", "BASE", "java.lang.String", ""), new GromaMemberMeta("fW746fHkt66FWhN4YM1", "大小", "size", "BASE", "double", ""), new GromaMemberMeta("JxS0RFjhdtbYQPcgLkA", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("qeT9LBbjlW9XrzCmI6S", "修改时间", "modifyTime", "BASE", "long", ""))), new GromaModuleRuntime.TypeDescriptor("ShiJianQiang", "事件墙", "sCLEF7IEHAiLoO0gEq4", List.of(new GromaMemberMeta("kQGUVyRtJNNkZCKKTSe", "事件列表", "shiJianList", "LIST", "java.util.List<com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianEntity>", ""), new GromaMemberMeta("K31l4BbbVPTp70URP11", "事件墙信息", "shiJianQiangInfo", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("DisposalPlan", "处置方案", "tC68Fd9LVtosk0k99dh", List.of(new GromaMemberMeta("OBTCAgC5Tmcl43i2mm1", "方案编号", "planCode", "BASE", "java.lang.String", ""), new GromaMemberMeta("7Bp66DgYb2V8fETM9cn", "方案名称", "planName", "BASE", "java.lang.String", ""), new GromaMemberMeta("TF4mXyd1s1042tC59RF", "关联列车", "associatedTrain", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity", ""), new GromaMemberMeta("19q3SfYLRhqA88iUJql", "列车通过所需时间", "trainPassTime", "BASE", "double", ""), new GromaMemberMeta("3BwNyfwN6fQG8BpIWNY", "停运下达时刻", "suspensionIssueTime", "BASE", "double", ""), new GromaMemberMeta("3RbbmH5C4WtrSAB9WnB", "停止放行时刻", "releaseStopTime", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("ThreeStationTwoSectionWaterloggingYuTrainRunning", "三站两区间积水与列车运行", "d1bcde361aa04509be8878d5de798984", List.of(new GromaMemberMeta("3854f698f8f642879ef4c9adcee412ad", "金水区降雨", "jinshuiRainfall", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.RainfallYuAreaEntity", ""), new GromaMemberMeta("92d8676cc6f54745aec7d1ca8fcbf0c3", "金水区海滩寺站", "jinshuiHaitansiZhan", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.AreaYuStationEntity", ""), new GromaMemberMeta("1ee1207863ba4cd59a35610c0b97f6ec", "海滩寺站与海沙区间", "haitansiZhanYuHaiShaSection", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuStationEntity", ""), new GromaMemberMeta("c03381604b49441d9bfd325296c6c44c", "金水区沙口路站", "jinshuiShakouluZhan", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.AreaYuStationEntity", ""), new GromaMemberMeta("a91a3271b7a04f1a80cc47c5ccfd7dfb", "金水区月季公园站", "jinshuiYueJiGongYuanZhan", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.AreaYuStationEntity", ""), new GromaMemberMeta("ccc72aef7d0e40efb44b658d650cae90", "沙口路站与海沙区间", "shakouluZhanYuHaiShaSection", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuStationEntity", ""), new GromaMemberMeta("64d406ac3797454abca6fb0996d495e0", "沙口路站与沙月区间", "shakouluZhanYuShaYueSection", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuStationEntity", ""), new GromaMemberMeta("b7469d6bbb9347f89dae3727eef1d4f7", "月季公园站与沙月区间", "yueJiGongYuanZhanYuShaYueSection", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuStationEntity", ""), new GromaMemberMeta("83b3540b562748a4abd500a56c2cb1ef", "线路与列车", "lineWithTrain", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.LineWithTrainEntity", ""), new GromaMemberMeta("1000f6ceb6144e6cbabc45608ab25900", "水泵调运安排", "shuiBengDiaoYunAnPai", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.ShuiBengDiaoYunAnPaiEntity", ""), new GromaMemberMeta("91975d25d86448fd8eea966c5982a1e9", "事件播报", "shiJianBoBao", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.ShiJianQiangEntity", ""))), new GromaModuleRuntime.TypeDescriptor("Scene1", "场景1", "5448930ab2bd45d19f9ff12f8a20a60e", List.of()), new GromaModuleRuntime.TypeDescriptor("LineWithTrain", "线路与列车", "0320b84f44344951a936220ffd518380", List.of(new GromaMemberMeta("5cf6e44ea63f4fa0bf8a641d3d3d5fb2", "地铁线路", "metroLine", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.MetroLineEntity", ""), new GromaMemberMeta("990b31eaf79d4f0fb5374e853a9cc71a", "列车", "train", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity", ""), new GromaMemberMeta("65f30cf119ac414a914feb1f62c6e24f", "当前停靠关联", "currentParkedRelation", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.StationYuTrainEntity", ""), new GromaMemberMeta("eae42b903f8e4bc49103aedc81220071", "当前线路里程", "currentLineMileage", "BASE", "double", ""), new GromaMemberMeta("1c105d82a38741498cf5bbebe1745f06", "当前行驶关联", "currentRunningRelation", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuTrainEntity", ""), new GromaMemberMeta("e9548241557e44f3902139d38efa5578", "是否到达终点站", "arriveTerminalStation", "BASE", "boolean", ""))), new GromaModuleRuntime.TypeDescriptor("SectionYuStation", "区间与车站", "10eb08be94324d159d7f239ac80c6b19", List.of(new GromaMemberMeta("1b5f52ae9f0f4748a3e9ffd40877aadb", "区间", "section", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity", ""), new GromaMemberMeta("dae40bab92624439a240e0821372ce39", "车站", "station", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity", ""), new GromaMemberMeta("0cb3199f360244e09816583a6dd11eb5", "区间相对车站的位置", "sectionXiangDuiStationDePosition", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.SectionXiangDuiStationDePositionEnum", ""), new GromaMemberMeta("398ccc09d7b74a9cb579d7ae65ec5050", "车站相对区间的位置", "stationXiangDuiSectionDePosition", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.StationXiangDuiSectionDePositionEnum", ""), new GromaMemberMeta("b5946d5951234902ab29b8cfc1a7ca76", "本步过水量", "stepFlowVolume", "BASE", "double", "m³"), new GromaMemberMeta("65adccbffa974c4eba32efdc77552ecf", "连接处底高程", "junctionFloorElevation", "BASE", "double", "m"), new GromaMemberMeta("3782f7eaf88e4da78e2a48c199908a53", "有效过水宽度", "effectiveFlowWidth", "BASE", "double", "m"), new GromaMemberMeta("89de1212043e4e4992a6ed71e4bba66f", "当前过水流量", "currentFlowRate", "BASE", "double", "m³/min"), new GromaMemberMeta("1e7a3ce7c02b42e6a412cf46c4f75fe6", "水流系数", "flowCoeff", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("SectionYuTrain", "区间与列车", "1916076d4756478480784128311562e6", List.of(new GromaMemberMeta("d131d08b5e6c4560951f86510f075bf9", "地铁区间", "metroSection", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity", ""), new GromaMemberMeta("e5e40f32440e48e6b960c10fe90b8c10", "列车", "train", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity", ""), new GromaMemberMeta("7acbb3dea1e741eda212bffb4d93782d", "出发车站", "departureStation", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity", ""), new GromaMemberMeta("fc6de326ea7a40ad812844b035fd1483", "目标车站", "targetStation", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity", ""), new GromaMemberMeta("9987c1caf4a8458ab7a70deed883d3ee", "已行驶距离", "travelledDistance", "BASE", "double", ""), new GromaMemberMeta("98682587856148ffa50b45db737a8138", "是否到达目标车站", "arrivedTargetStation", "BASE", "boolean", ""))), new GromaModuleRuntime.TypeDescriptor("RainfallYuArea", "降雨与区域", "3209f03990ff471e956a9d2f38c92324", List.of(new GromaMemberMeta("e4537952d5a3427999ced64ce0fdd598", "降雨", "rainfall", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.RainfallEntity", ""), new GromaMemberMeta("7ca59a46e72c41ab9e70ee0bbc8b63af", "区域", "area", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.AreaEntity", ""), new GromaMemberMeta("2acc8219537742f8920fa0b4a93f757a", "雨量序列", "rainfallSeries", "MAP", "java.util.Map<java.lang.Long, java.lang.Double>", ""), new GromaMemberMeta("1281564d6cbd4d71a5287de24b46cd93", "累计雨量", "cumulativeRainfall", "BASE", "double", "mm"), new GromaMemberMeta("49fc4b40d35a40a695cf5a0eb94036d9", "当前雨强", "currentRainIntensity", "BASE", "double", "mm/min"), new GromaMemberMeta("f410766815eb48bda29937472e426447", "当前汇水流量", "currentCatchmentFlow", "BASE", "double", "m³/s"), new GromaMemberMeta("0f07ac9cbabb49b3bb458f16950cfb56", "本步进汇水量", "stepCatchmentVolume", "BASE", "double", "m³"))), new GromaModuleRuntime.TypeDescriptor("AreaYuStation", "区域与车站", "612d8fd708a54d22823aff9f6fd0512b", List.of(new GromaMemberMeta("31d42d1ff55042adb030efcd83d31242", "区域", "area", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.AreaEntity", ""), new GromaMemberMeta("20f4ab11369449f2b5fa3af0291149e9", "车站", "station", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity", ""), new GromaMemberMeta("319f8219431c4439ac8bec94921bac2f", "本步过水量", "stepFlowVolume", "BASE", "double", "m³"), new GromaMemberMeta("ec15f78840d44ca6bff97893b40eb7c2", "当前过水流量", "currentFlowRate", "BASE", "double", "m³/min"))), new GromaModuleRuntime.TypeDescriptor("StationYuYiDongShuiBeng", "车站与移动水泵", "6d768fbe4af64230870d4be3b2a2c2f2", List.of(new GromaMemberMeta("d379593ee21c45e183d4424d4aaf10ec", "车站", "station", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity", ""), new GromaMemberMeta("fdc428bdd1db43f99264852e4396b0cd", "移动水泵", "yiDongShuiBeng", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.YiDongShuiBengEntity", ""))), new GromaModuleRuntime.TypeDescriptor("LineWithStation", "线路与车站", "aa1646b4532d42a59dfd3a91ffcc88e1", List.of(new GromaMemberMeta("78c2e165909449a293222c214a158d80", "地铁线路", "metroLine", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.MetroLineEntity", ""), new GromaMemberMeta("c89b91c3bd61450e98b457f099337c21", "车站", "station", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity", ""), new GromaMemberMeta("2100623db08b49d69e4a1fdfd4392b03", "线路里程", "lineMileage", "BASE", "double", "m"), new GromaMemberMeta("d15ac3571e1a4db4a7dc79582b51f52d", "站点序号", "zhanDianIndex", "BASE", "long", ""), new GromaMemberMeta("a4807f29cb7343e8880c7637533fc874", "站点角色", "zhanDianJiaoSe", "ENUM", "com.groma.models.emergencydeductionbe0c4252.model.enums.ZhanDianJiaoSeEnum", ""))), new GromaModuleRuntime.TypeDescriptor("StationYuTrain", "车站与列车", "c61960a6818045c3a9ba041ec986599e", List.of(new GromaMemberMeta("d3f1e3f971154fa28081f301413e84aa", "车站", "station", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.StationEntity", ""), new GromaMemberMeta("63688961e4594ed7a74a2f35486d1980", "列车", "train", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.TrainEntity", ""), new GromaMemberMeta("36dd75d0fb06471b885488a448c5a601", "离站是否允许", "departureAllowed", "BASE", "boolean", ""), new GromaMemberMeta("30c4af05fdd443bba7d78a0f90025c3a", "规定停站时长", "prescribedStopDuration", "BASE", "long", "s"), new GromaMemberMeta("b12d3523e75a473883b7e45840637d59", "实际到站时刻", "actualArrivalTime", "BASE", "long", ""), new GromaMemberMeta("106777cbfcd549788bf70cfc81e817cc", "实际离站时刻", "actualDepartureTime", "BASE", "long", ""))), new GromaModuleRuntime.TypeDescriptor("SectionYuYiDongShuiBeng", "区间与移动水泵", "cabfc1c40cf24a5ba7ebd32cf52d07bb", List.of(new GromaMemberMeta("0229f96cee0641cc80ea87f4d6406bcf", "地铁区间", "metroSection", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity", ""), new GromaMemberMeta("5a8682ee49f3407583bc803c443c203c", "移动水泵", "yiDongShuiBeng", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.YiDongShuiBengEntity", ""))), new GromaModuleRuntime.TypeDescriptor("LineWithSection", "线路与区间", "fa64a4c407624ad38071946811136c6e", List.of(new GromaMemberMeta("842ba67aaf4f4307b4776abe65f7224f", "地铁线路", "metroLine", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.MetroLineEntity", ""), new GromaMemberMeta("028580c48cb748aca21da14a418cfd6a", "地铁区间", "metroSection", "REF", "com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity", ""), new GromaMemberMeta("861379c101f64ad5923b2a48e492f2c0", "区间起点里程", "sectionStartMileage", "BASE", "double", "m"), new GromaMemberMeta("8acf1bbb0193496ea08bd879b9611ffd", "区间终点里程", "sectionEndMileage", "BASE", "double", "m"))));
    }

    /**
     * 全量描述符聚合（5 片拼接）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> buildProcesses() {
        List<GromaModuleRuntime.ProcessDescriptor> all = new ArrayList<>();
        all.addAll(processDescriptorShard0());
        all.addAll(processDescriptorShard1());
        all.addAll(processDescriptorShard2());
        all.addAll(processDescriptorShard3());
        all.addAll(processDescriptorShard4());
        return List.copyOf(all);
    }

    /**
     * 全量描述符聚合（2 片拼接）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> buildTypes() {
        List<GromaModuleRuntime.TypeDescriptor> all = new ArrayList<>();
        all.addAll(typeDescriptorShard0());
        all.addAll(typeDescriptorShard1());
        return List.copyOf(all);
    }

    /**
     * 过程任务构造分片 0（16 条）
     */
    private static GromaProcessTask newTaskShard0(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "dv:designView_01bf4908738a4597bfd802be4ea3af89" -> {
                return new StationWaterloggingChangeProcessTask(ctx, (StationEntity) host, d(args, "水量变化值"));
            }
            case "dv:designView_04fb48efd78444e3bfc948e0fa91c1f3" -> {
                return new FileTypeFileExistsProcessTask(ctx, (FileTypeEntity) host, b(args, "是否存在"));
            }
            case "dv:designView_056f3493d04945fa903f05ed8168d569" -> {
                return new ThreeStationTwoSectionWaterloggingYuTrainRunningTrainJinRuLineProcessTask(ctx, (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) host, (LineWithTrainEntity) (args == null || args.get("线路与列车") == null ? null : GromaValues.decode(args.get("线路与列车"), ctx)));
            }
            case "dv:designView_0a49a92c3611407694eaa35026ca0977" -> {
                return new TrainStoppedAtStationProcessTask(ctx, (TrainEntity) host, (StationYuTrainEntity) (args == null || args.get("当前停靠关联") == null ? null : GromaValues.decode(args.get("当前停靠关联"), ctx)));
            }
            case "dv:designView_1b73c423184146c8a75311c63d4a678b" -> {
                return new DetermineJunctionFlowProcessTask(ctx, d(args, "过水控制高程"), d(args, "过水宽度"), d(args, "第一侧水面高程"), d(args, "当前过水流量"), d(args, "第一侧积水量"), b(args, "第一侧流向第二侧"), d(args, "第二侧积水量"), d(args, "本步过水量"), d(args, "第二侧水面高程"), l(args, "本步秒数"), d(args, "流量系数"));
            }
            case "dv:designView_1bcaab56b04f47f9962e39f06be31530" -> {
                return new MetroSectionWaterloggingChangeProcessTask(ctx, (MetroSectionEntity) host, d(args, "水量变化"));
            }
            case "dv:designView_1c59dce00cd34a20a9fdd4cd86cb8a68" -> {
                return new TrainEnterStationProcessTask(ctx, (TrainEntity) host);
            }
            case "dv:designView_20429edae09c4d11990ce491ad93bbe7" -> {
                return new ShuiBengDiaoYunAnPaiXuanZeTargetStationProcessTask(ctx, (ShuiBengDiaoYunAnPaiEntity) host);
            }
            case "dv:designView_218a29d6cd004955b234ad6b1bafc7b6" -> {
                return new FileTypeIsEmptyFileProcessTask(ctx, (FileTypeEntity) host, b(args, "是否为空"));
            }
            case "dv:designView_23f5c944d1b14bc8b5dc0ecf9a64842d" -> {
                return new ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiSectionProcessTask(ctx, (ShuiBengDiaoYunAnPaiEntity) host);
            }
            case "dv:designView_27fbff3727ba4e6e88be81b347d199cd" -> {
                return new TrainZhengLiStoppedAtStationEndBoBaoContentProcessTask(ctx, (TrainEntity) host, s(args, "车站名称"), s(args, "播报正文"));
            }
            case "dv:designView_36a9d8cc84dc4a028c6af1291adb38d3" -> {
                return new TrainJinRuLineProcessTask(ctx, (TrainReadOnly) (args == null || args.get("列车") == null ? null : GromaValues.decode(args.get("列车"), ctx)), (MetroLineReadOnly) (args == null || args.get("线路") == null ? null : GromaValues.decode(args.get("线路"), ctx)), (LineWithTrainEntity) (args == null || args.get("运行关联") == null ? null : GromaValues.decode(args.get("运行关联"), ctx)), (StationYuTrainReadOnly) (args == null || args.get("当前停靠关联") == null ? null : GromaValues.decode(args.get("当前停靠关联"), ctx)), d(args, "进入线路里程"));
            }
            case "dv:designView_3ae6607e8ea54081b9e1328c0b474001" -> {
                return new StationStationDrainProcessTask(ctx, (StationEntity) host, d(args, "排水能力"));
            }
            case "dv:designView_3cb8a3fcf43c4395965fb5f0c238c442" -> {
                return new ThreeStationTwoSectionWaterloggingYuTrainRunningBoBaoContentZhengLiProcessTask(ctx, (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) host, s(args, "列车名称"), s(args, "正文"), s(args, "线路名称"), s(args, "车站名称"));
            }
            case "dv:designView_426fa0412d964c338728323d41b5f226" -> {
                return new RainfallGetRainfallSeriesProcessTask(ctx, (RainfallEntity) host, (Map<Long, Double>) (args == null || args.get("雨量序列新") == null ? null : GromaValues.decode(args.get("雨量序列新"), ctx)), (Map<Long, Double>) (args == null || args.get("原雨量序列") == null ? null : GromaValues.decode(args.get("原雨量序列"), ctx)));
            }
            case "dv:designView_482a71540fef436f89877d8122f645f6" -> {
                return new StationAreaStationFlowExchangeProcessTask(ctx, (StationEntity) host, d(args, "当前过水流量"), d(args, "本步过水量"), (AreaEntity) (args == null || args.get("区域") == null ? null : GromaValues.decode(args.get("区域"), ctx)));
            }
            default -> { return null; }
        }
    }

    /**
     * 过程任务构造分片 1（16 条）
     */
    private static GromaProcessTask newTaskShard1(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "dv:designView_4ecaebe3db844a4da78ad90034ec1c51" -> {
                return new StationFlowExchangeIntervalProcessTask(ctx, (StationEntity) host, l(args, "本步时长"));
            }
            case "dv:designView_5ba52d31a62c4e58be7d57783e36ee7f" -> {
                return new TrainQueDingXiaYiZhanProcessTask(ctx, (TrainEntity) host, (StationYuTrainReadOnly) (args == null || args.get("当前停靠关系") == null ? null : GromaValues.decode(args.get("当前停靠关系"), ctx)), (StationEntity) (args == null || args.get("目标车站") == null ? null : GromaValues.decode(args.get("目标车站"), ctx)));
            }
            case "dv:designView_5bba6ba45a11411e831e093cb60f3d69" -> {
                return new ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiArriveTerminalStationBoBaoContentProcessTask(ctx, (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) host, s(args, "列车名"), s(args, "线路名"), s(args, "内容"), s(args, "车站名"));
            }
            case "dv:designView_5ea06a7eec4e42ef90c092ca8a2e40d6" -> {
                return new TrainFaCheZhunBeiProcessTask(ctx, (TrainEntity) host, b(args, "是否到达终点站"), (StationYuTrainReadOnly) (args == null || args.get("当前停靠关联") == null ? null : GromaValues.decode(args.get("当前停靠关联"), ctx)), b(args, "本次是否到达终点站"));
            }
            case "dv:designView_604fee110de149528658fca26b9bc1be" -> {
                return new ThreeStationTwoSectionWaterloggingYuTrainRunningTrainReturnBackProcessTask(ctx, (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) host, (LineWithTrainEntity) (args == null || args.get("当前运行关联") == null ? null : GromaValues.decode(args.get("当前运行关联"), ctx)));
            }
            case "dv:designView_659efee68fd74a0a86fa968e044a59aa" -> {
                return new FileTypeFileInitProcessTask(ctx, (FileTypeEntity) host);
            }
            case "dv:designView_6d7581281748440a9fd44432d4eb41c5" -> {
                return new StationFloodWallBearPressureProcessTask(ctx, (StationEntity) host, l(args, "本步秒数"), d(args, "区域水面高程"));
            }
            case "dv:designView_705591477a384af6a9f65d213654fbf0" -> {
                return new ThreeStationTwoSectionWaterloggingYuTrainRunningZhengLiReturnBackBoBaoContentProcessTask(ctx, (ThreeStationTwoSectionWaterloggingYuTrainRunningEntity) host, s(args, "列车名"), s(args, "线路名"), s(args, "内容"));
            }
            case "dv:designView_7d020c77ad3a47c782104cb707cb874c" -> {
                return new MetroSectionStationFlowIntoSectionProcessTask(ctx, (MetroSectionEntity) host, (StationEntity) (args == null || args.get("车站") == null ? null : GromaValues.decode(args.get("车站"), ctx)), d(args, "本步过水量"));
            }
            case "dv:designView_80233ba35326427aa7886a6ec6051604" -> {
                return new FileTypeReadTextContentProcessTask(ctx, (FileTypeEntity) host, s(args, "文件内容"));
            }
            case "dv:designView_842c3c685c2d44339b0e35f9711b8c64" -> {
                return new StationStationFlowBackSurfaceProcessTask(ctx, (StationEntity) host, (AreaEntity) (args == null || args.get("区域") == null ? null : GromaValues.decode(args.get("区域"), ctx)), d(args, "本步过水量"));
            }
            case "dv:designView_8752b1f03c6542cbb8b530fdc8dd4a76" -> {
                return new StationInletFlowProcessTask(ctx, (StationEntity) host, b(args, "向站内流入"), d(args, "区域水面高程"), l(args, "本步秒数"), d(args, "当前过水流量"), d(args, "站内水面高程"), d(args, "本步过水量"), d(args, "区域积水量"));
            }
            case "dv:designView_8eb98d33373142d4bccc741b8030ad79" -> {
                return new TrainQueDingRunSectionProcessTask(ctx, (TrainEntity) host, (StationReadOnly) (args == null || args.get("出发车站") == null ? null : GromaValues.decode(args.get("出发车站"), ctx)), (MetroSectionEntity) (args == null || args.get("行驶区间") == null ? null : GromaValues.decode(args.get("行驶区间"), ctx)), (StationReadOnly) (args == null || args.get("目标车站") == null ? null : GromaValues.decode(args.get("目标车站"), ctx)));
            }
            case "dv:designView_8fb4f5d581f048299e16111bb3a905c3" -> {
                return new TrainArriveZhanDianProcessTask(ctx, (TrainEntity) host, (SectionYuTrainReadOnly) (args == null || args.get("当前行驶关系") == null ? null : GromaValues.decode(args.get("当前行驶关系"), ctx)), (StationYuTrainEntity) (args == null || args.get("当前停靠关系") == null ? null : GromaValues.decode(args.get("当前停靠关系"), ctx)));
            }
            case "dv:designView_8ffd5688c2424453ad1bd891f063b696" -> {
                return new TrainAdvanceAlongSectionProcessTask(ctx, (TrainEntity) host, (MetroSectionReadOnly) (args == null || args.get("地铁区间") == null ? null : GromaValues.decode(args.get("地铁区间"), ctx)), (StationReadOnly) (args == null || args.get("目标车站") == null ? null : GromaValues.decode(args.get("目标车站"), ctx)), d(args, "行驶间隔"), d(args, "已行驶距离"), b(args, "是否沿里程增大方向"), d(args, "当前线路里程"));
            }
            case "dv:designView_93b5c2afe97f4f76a72e6b7ea320098f" -> {
                return new TrainJinRuSectionProcessTask(ctx, (TrainEntity) host, (StationYuTrainReadOnly) (args == null || args.get("当前停靠关系") == null ? null : GromaValues.decode(args.get("当前停靠关系"), ctx)), (SectionYuTrainEntity) (args == null || args.get("当前行驶关系") == null ? null : GromaValues.decode(args.get("当前行驶关系"), ctx)));
            }
            default -> { return null; }
        }
    }

    /**
     * 过程任务构造分片 2（16 条）
     */
    private static GromaProcessTask newTaskShard2(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "dv:designView_948c5237265949a3867719f55f74445f" -> {
                return new TrainZhengLiDepartBoBaoContentProcessTask(ctx, (TrainEntity) host, s(args, "车站名"), s(args, "播报内容"));
            }
            case "dv:designView_DcjVkhPcGhRgegcUyRW" -> {
                return new TrainSectionRunProcessTask(ctx, (TrainEntity) host, (SectionYuTrainEntity) (args == null || args.get("当前行驶关联") == null ? null : GromaValues.decode(args.get("当前行驶关联"), ctx)), d(args, "当前线路里程"), b(args, "是否沿里程增大方向"));
            }
            case "dv:designView_MvvyGi0LcX9iR69WM8I" -> {
                return new PlanGeneratorComputeDisposalTimeProcessTask(ctx, (PlanGeneratorEntity) host);
            }
            case "dv:designView_OOXqh0GmgsYvH1ib5VE" -> {
                return new RainfallRainfallProcessTask(ctx, (RainfallEntity) host, (Map<Long, Double>) (args == null || args.get("雨量序列") == null ? null : GromaValues.decode(args.get("雨量序列"), ctx)), d(args, "当前雨强"), d(args, "累计雨量"));
            }
            case "dv:designView_a26db290b7ef4759a2d8022484785ea0" -> {
                return new DaYinDaYinProcessTask(ctx, (DaYinEntity) host, s(args, "输入内容"));
            }
            case "dv:designView_a46726c733ac429dbe0ce1eb2fc54e3c" -> {
                return new StationSurfaceFlowIntoStationProcessTask(ctx, (StationEntity) host, (AreaEntity) (args == null || args.get("区域") == null ? null : GromaValues.decode(args.get("区域"), ctx)), d(args, "本步过水量"));
            }
            case "dv:designView_ada25c5f31434b349ab9f8726dd4065d" -> {
                return new MetroSectionFlowExchangeIntervalProcessTask(ctx, (MetroSectionEntity) host, l(args, "本步秒数"));
            }
            case "dv:designView_bd1cc2e737b348a6a07353a05b0bebbb" -> {
                return new TrainZhengLiArriveStationBoBaoContentProcessTask(ctx, (TrainEntity) host, s(args, "车站名"), s(args, "播报内容"));
            }
            case "dv:designView_c4ac997e396a44ab9f5fc1b1e9fd3dad" -> {
                return new ShuiBengDiaoYunAnPaiXuanZeTargetSectionProcessTask(ctx, (ShuiBengDiaoYunAnPaiEntity) host);
            }
            case "dv:designView_cJDNo2vlnmlm63IXjzL" -> {
                return new MetroSectionStationSectionFlowExchangeProcessTask(ctx, (MetroSectionEntity) host, d(args, "水流系数"), d(args, "连接处底高程"), d(args, "本步过水量"), (StationEntity) (args == null || args.get("端点车站") == null ? null : GromaValues.decode(args.get("端点车站"), ctx)), d(args, "当前过水流量"), d(args, "有效过水宽度"));
            }
            case "dv:designView_cb9e8a737c4a43e59668aa50e2efadac" -> {
                return new DetermineBothWaterLevelsProcessTask(ctx, d(args, "第一侧底高程"), d(args, "第一侧水面高程"), d(args, "第一侧水深"), d(args, "第二侧水面高程"), d(args, "第二侧底高程"), d(args, "第二侧水深"));
            }
            case "dv:designView_cdde0d4d23cc4264a7501fd97d4b779d" -> {
                return new GuanKeyShiJianRecordProcessTask(ctx, s(args, "事件内容"), args == null || args.get("事件级别") == null ? null : GromaValues.toEnum(ShiJianJiBieEnum.class, args.get("事件级别")));
            }
            case "dv:designView_ce28f4ee6c8943e8b83148d5d20670ec" -> {
                return new MetroSectionSectionFlowBackStationProcessTask(ctx, (MetroSectionEntity) host, (StationEntity) (args == null || args.get("车站") == null ? null : GromaValues.decode(args.get("车站"), ctx)), d(args, "本步过水量"));
            }
            case "dv:designView_d12b2dde86bf4788848bf1c7a0f38d09" -> {
                return new AreaRainfallCatchmentProcessTask(ctx, (AreaEntity) host, d(args, "当前雨强"), d(args, "当前汇水流量"), d(args, "本步汇水量"));
            }
            case "dv:designView_d1a43c39492f43659f80348172ad035b" -> {
                return new AreaSurfaceDrainProcessTask(ctx, (AreaEntity) host);
            }
            case "dv:designView_df2879a859c0440ea0eff3095fe97b3c" -> {
                return new GetStepDurationProcessTask(ctx, l(args, "本步秒数"));
            }
            default -> { return null; }
        }
    }

    /**
     * 过程任务构造分片 3（16 条）
     */
    private static GromaProcessTask newTaskShard3(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "dv:designView_dwEzwNgYLQ58ogyHUC3" -> {
                return new AreaWaterloggingChangeProcessTask(ctx, (AreaEntity) host, d(args, "水量变化值"));
            }
            case "dv:designView_e8e26cda1c2f4b209ab2652be10091b7" -> {
                return new TrainDepartProcessTask(ctx, (TrainEntity) host, (StationYuTrainEntity) (args == null || args.get("当前停靠关联") == null ? null : GromaValues.decode(args.get("当前停靠关联"), ctx)));
            }
            case "dv:designView_ea55ab213d4f4cc79adcab72d80e7bc8" -> {
                return new ChaZhaoXiaYiZhanProcessTask(ctx, b(args, "是否找到"));
            }
            case "dv:designView_ed550dbf309645af9ebde6ca0c76e6c4" -> {
                return new TrainZhengLiStartStoppedAtStationBoBaoContentProcessTask(ctx, (TrainEntity) host, (StationYuTrainReadOnly) (args == null || args.get("停靠关联") == null ? null : GromaValues.decode(args.get("停靠关联"), ctx)), s(args, "播报正文"));
            }
            case "dv:designView_ef0590cd6cd3429aad670edfe8511d26" -> {
                return new MetroSectionWaterDepthChangeProcessTask(ctx, (MetroSectionEntity) host);
            }
            case "dv:designView_f028f98f67424123b2d6c9451de6ff68" -> {
                return new ShuiBengStateChangeProcessTask(ctx, s(args, "名称"), args == null || args.get("水泵运行状态") == null ? null : GromaValues.toEnum(ShuiBengRunningStateEnum.class, args.get("水泵运行状态")));
            }
            case "dv:designView_f80cad42c0de442da0bb896bf78b7f81" -> {
                return new ShuiBengDiaoYunAnPaiDiaoYunShuiBengZhiStationProcessTask(ctx, (ShuiBengDiaoYunAnPaiEntity) host);
            }
            case "dv:designView_ujCv6uwwAu7p52ibjW8" -> {
                return new MetroSectionSectionDrainProcessTask(ctx, (MetroSectionEntity) host, d(args, "排水能力"));
            }
            case "dv:designView_w4boWQZLsykjPvg7DUu" -> {
                return new PlanExecutorExecutePlanProcessTask(ctx, (PlanExecutorEntity) host);
            }
            case "ent:0488f0a1f31c4dd0903937cd1a66bf31" -> {
                return new StationStationNoWaterloggingProcessTask(ctx, (StationEntity) host);
            }
            case "ent:117a2c663af644e4b66488d2c3883ef5" -> {
                return new MetroSectionSectionWaterloggingProcessTask(ctx, (MetroSectionEntity) host);
            }
            case "ent:12dd0d1e7bb742338b207e744d0babba" -> {
                return new ShuiBengDiaoYunAnPaiExperienceDiaoYunHaoShiProcessTask(ctx, (ShuiBengDiaoYunAnPaiEntity) host);
            }
            case "ent:12f0958dd23248cbaa0f82902fced93a" -> {
                return new TrainGenerateDockingRelationProcessTask(ctx, (TrainEntity) host);
            }
            case "ent:14b26236d04b4786a0f155a68a567a88" -> {
                return new CreateNewShiJianProcessTask(ctx);
            }
            case "ent:3HLFTMRfA7NOuacH7QV" -> {
                return new AreaToWaterloggedStateProcessTask(ctx, (AreaEntity) host);
            }
            case "ent:3UULlXsUgqgKXOiinlG" -> {
                return new FileServiceReadTextContentProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), s(args, "文件内容"));
            }
            default -> { return null; }
        }
    }

    /**
     * 过程任务构造分片 4（16 条）
     */
    private static GromaProcessTask newTaskShard4(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "ent:4d2ce0d5a9df46a1bd4d889be9c1f7f1" -> {
                return new CreateRunningRelationProcessTask(ctx);
            }
            case "ent:87ca38bebf4b48ad9f34c55ed275b53e" -> {
                return new MetroSectionSectionNoWaterloggingProcessTask(ctx, (MetroSectionEntity) host);
            }
            case "ent:92138cf35daa4b36ba3173891e6197a5" -> {
                return new RainfallProcedure1ProcessTask(ctx, (RainfallEntity) host, (Map<Long, Double>) (args == null || args.get("文本1") == null ? null : GromaValues.decode(args.get("文本1"), ctx)));
            }
            case "ent:9b5e505145214242999941299fcaa3c5" -> {
                return new TrainGenerateRelationProcessTask(ctx, (TrainEntity) host);
            }
            case "ent:IeK32FL7HMYxvSd4PnP" -> {
                return new FileServiceIsFileEmptyProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), b(args, "是否为空"));
            }
            case "ent:Ne04mUfbnKpBEjTlARK" -> {
                return new FileServiceFileInitProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), (FileInfoEntity) (args == null || args.get("文件信息") == null ? null : GromaValues.decode(args.get("文件信息"), ctx)), s(args, "错误信息"));
            }
            case "ent:R4yssk5cauVoZXGtqkM" -> {
                return new FileServiceReadFileLineByLineProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), l(args, "批次号"), s(args, "文件内容"));
            }
            case "ent:VR7B8nyCkvKvfqeFkCi" -> {
                return new AreaToNoWaterloggingStateProcessTask(ctx, (AreaEntity) host);
            }
            case "ent:W8SIM4NfHrjmAZjBrvg" -> {
                return new ProcedureMember1ProcessTask(ctx);
            }
            case "ent:WgK8PvOdlWTIEGBJmhY" -> {
                return new ShiJianQiangZhuanHuanJsonProcessTask(ctx, (ShiJianQiangEntity) host, (List<ShiJianEntity>) (args == null || args.get("事件列表") == null ? null : GromaValues.decode(args.get("事件列表"), ctx)), s(args, "文本"));
            }
            case "ent:a944e7a39bd345bcb5a86ca9e01c5fc5" -> {
                return new Scene1ProcedureMember1ProcessTask(ctx, (Scene1Entity) host);
            }
            case "ent:caf5bfb8f902429f9a93da284b154715" -> {
                return new StationStationHasWaterloggingProcessTask(ctx, (StationEntity) host);
            }
            case "ent:d71e069fa1a54d0bb2127e94e1fe8cb6" -> {
                return new StationFloodWallFailureProcessTask(ctx, (StationEntity) host);
            }
            case "ent:eea97f1cf69f42ea810fbe25c1f6a507" -> {
                return new ShuiBengDiaoYunAnPaiExperienceDiaoYunHaoShiProcessTask2(ctx, (ShuiBengDiaoYunAnPaiEntity) host);
            }
            case "ent:rxdnGDCWlbpOGBwd3RG" -> {
                return new FileServiceFileExistsProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否存在"), b(args, "是否成功"));
            }
            case "ent:v9LJkTS4EvrkKheijfw" -> {
                return new PlanGeneratorFormCandidateResponsePlanProcessTask(ctx, (PlanGeneratorEntity) host);
            }
            default -> { return null; }
        }
    }

    /**
     * 按过程定义键新建过程任务（未注册的键返回 null）
     */
    public static GromaProcessTask newTask(String defKey, GromaWorldContext ctx, BaseSimEntity host,
            Map<String, Object> args) {
        GromaProcessTask t0 = newTaskShard0(defKey, ctx, host, args);
        if (t0 != null) {
            return t0;
        }
        GromaProcessTask t1 = newTaskShard1(defKey, ctx, host, args);
        if (t1 != null) {
            return t1;
        }
        GromaProcessTask t2 = newTaskShard2(defKey, ctx, host, args);
        if (t2 != null) {
            return t2;
        }
        GromaProcessTask t3 = newTaskShard3(defKey, ctx, host, args);
        if (t3 != null) {
            return t3;
        }
        GromaProcessTask t4 = newTaskShard4(defKey, ctx, host, args);
        if (t4 != null) {
            return t4;
        }
        return null;
    }

    private static double d(Map<String, Object> args, String zh) {
        return args == null || args.get(zh) == null ? 0.0D : GromaValues.toDouble(args.get(zh));
    }

    private static long l(Map<String, Object> args, String zh) {
        return args == null || args.get(zh) == null ? 0L : GromaValues.toLong(args.get(zh));
    }

    private static boolean b(Map<String, Object> args, String zh) {
        return args != null && args.get(zh) != null && GromaValues.toBoolean(args.get(zh));
    }

    private static String s(Map<String, Object> args, String zh) {
        return args == null ? null : GromaValues.toText(args.get(zh));
    }
}
