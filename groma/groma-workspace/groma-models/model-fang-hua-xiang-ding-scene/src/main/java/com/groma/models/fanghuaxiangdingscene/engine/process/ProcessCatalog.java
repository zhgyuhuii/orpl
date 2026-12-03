package com.groma.models.fanghuaxiangdingscene.engine.process;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.fanghuaxiangdingscene.model.entity.FileInfoEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.FileServiceEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.FileTypeEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.Scene1Entity;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordManagerEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity;
import com.groma.models.fanghuaxiangdingscene.model.entity.api.ZuoYeTaskReadOnly;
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
     * 过程描述符分片（16 条，委托各任务类 descriptor()）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard0() {
        return List.of(FileTypeFileExistsProcessTask.descriptor(), Scene14GenerateJueXinBaoGaoProcessTask.descriptor(), FileTypeIsEmptyFileProcessTask.descriptor(), SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask.descriptor(), FileTypeFileInitProcessTask.descriptor(), Scene12GenerateQingKuangJudgeProcessTask.descriptor(), FileTypeReadTextContentProcessTask.descriptor(), Scene12GenerateChuPingProcessTask.descriptor(), SessionRecordManagerWanChengSessionRecordProcessTask.descriptor(), SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask.descriptor(), Scene13GenerateBingDuiBiCandidatePlanProcessTask.descriptor(), SessionRecordManagerCreateSessionRecordProcessTask.descriptor(), Scene1Procedure1ProcessTask.descriptor(), Scene10FaBuZuoYeProcessTask.descriptor(), FileServiceReadTextContentProcessTask.descriptor(), Scene1Procedure1ProcessTask2.descriptor());
    }

    /**
     * 过程描述符分片（10 条，委托各任务类 descriptor()）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard1() {
        return List.of(Scene11ShouLiTaskProcessTask.descriptor(), Scene13QueRenPingJiaProcessTask.descriptor(), SessionRecordManagerGenerateHuiHuaShuJuProcessTask.descriptor(), FileServiceIsFileEmptyProcessTask.descriptor(), SessionRecordManagerCreateYiGeSessionRecordProcessTask.descriptor(), FileServiceFileInitProcessTask.descriptor(), FileServiceReadFileLineByLineProcessTask.descriptor(), Scene1Procedure1ProcessTask3.descriptor(), Scene1Procedure1ProcessTask4.descriptor(), FileServiceFileExistsProcessTask.descriptor());
    }

    /**
     * 类型描述符分片（12 条）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> typeDescriptorShard0() {
        return List.of(new GromaModuleRuntime.TypeDescriptor("ZuoYe", "作业", "294df7141f2f4bed992cf17dae116637", List.of(new GromaMemberMeta("fdb3adbad0fa4e12923372f0c1a775b0", "作业任务", "zuoYeTask", "REF", "com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeTaskEntity", ""), new GromaMemberMeta("3666981aba87424093f0f3b9aee757ef", "情况判断", "decisionJudge", "BASE", "java.lang.String", ""), new GromaMemberMeta("54191289138f4ec2b05e0c51acf08b16", "方案", "plan", "REF", "com.groma.models.fanghuaxiangdingscene.model.entity.PlanEntity", ""), new GromaMemberMeta("b2b1fcb9130641f1a1bc5f27a837d4f8", "决心报告", "jueXinBaoGao", "BASE", "java.lang.String", ""), new GromaMemberMeta("a28ff08078384261bc62f83792f190d5", "分数", "peopleCount", "BASE", "java.lang.String", ""), new GromaMemberMeta("f5755912ea664fc98f39b7d91eb6d145", "评语", "pingYu", "BASE", "java.lang.String", ""), new GromaMemberMeta("8fc629fac0474cb18e3b854aa506bde1", "当前阶段", "currentStage", "ENUM", "com.groma.models.fanghuaxiangdingscene.model.enums.ZuoYeStageEnum", ""))), new GromaModuleRuntime.TypeDescriptor("GeoRoute", "地理路线", "3e8a3fd5eea84ed5a3a97e97cfbf8b21", List.of(new GromaMemberMeta("d8c2a35176844ee2b88e141d1630fdc2", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.fanghuaxiangdingscene.model.entity.GeoPointEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("Plan", "方案", "4d2189aad530480bb52fe20c5868c603", List.of()), new GromaModuleRuntime.TypeDescriptor("FileType", "文件类型", "53fc8e5ecfa54f1ba763324fcc8ff234", List.of(new GromaMemberMeta("abc7c313392342d8bb2f1a44ef593248", "路径", "path", "BASE", "java.lang.String", ""), new GromaMemberMeta("f4b4b5db6ed34dab888b16dd765d6e1d", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("cac814e0b36746918e3fc1417d61a2b9", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("bda2971e273d43348520736daa19043f", "大小", "size", "BASE", "double", ""), new GromaMemberMeta("8bf20fa960b54e8c9fd6447f3b56a3aa", "创建时间", "createTime", "BASE", "long", ""), new GromaMemberMeta("a866e42f8fda44218b66fd816ea74285", "修改时间", "modifyTime", "BASE", "long", ""), new GromaMemberMeta("60d738e97a4e475ca0fac8ded93eb673", "哈希值", "hashValue", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("SessionRecordManager", "会话记录管理", "64aV85V3lYBY90GHWLs", List.of(new GromaMemberMeta("HB4BxtwNKAQjMAbRUc6", "会话记录列表", "sessionRecordList", "LIST", "java.util.List<com.groma.models.fanghuaxiangdingscene.model.entity.SessionRecordEntity>", ""), new GromaMemberMeta("rOwCrAclucpo5VgARjZ", "会话数据", "huiHuaShuJu", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("GeoRegion", "地理区域", "6a9f3429d638424c85ed1b7eb01d81b8", List.of(new GromaMemberMeta("9a2ff5616c184ce68b0c3c5eb5480da5", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.fanghuaxiangdingscene.model.entity.GeoPointEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("FileService", "文件服务", "GtRoliXRxTpIg4tV7le", List.of()), new GromaModuleRuntime.TypeDescriptor("SessionRecord", "会话记录", "S9DrA4smSBcjxbUuoz5", List.of(new GromaMemberMeta("SVOVtb9rMULpwnVD6pr", "会话标识", "huiHuaIdentifier", "BASE", "java.lang.String", ""), new GromaMemberMeta("mCDfbCwgXwdyZJT3UtO", "提交内容", "tiJiaoContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("APWoyq35X3ROHPp7gog", "会话状态", "huiHuaState", "BASE", "java.lang.String", ""), new GromaMemberMeta("GtVtGaYYRq1fhgudc5w", "生成过程内容", "generateProcedureContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("uaOQsLQDLvOnK8vE1TA", "生成结果内容", "generateResultContent", "BASE", "java.lang.String", ""), new GromaMemberMeta("YWepVlFbIuagAdhlrCZ", "错误信息", "errorMessage", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("GeoPoint", "地理点位", "c4998ee1638a4a9ca0029f21d57850d4", List.of(new GromaMemberMeta("c66c8d5f512d410c8667aea645329f8a", "经度", "longitude", "BASE", "double", ""), new GromaMemberMeta("c345363c20924664b8e94fe5188df806", "纬度", "latitude", "BASE", "double", ""), new GromaMemberMeta("138cb6dd6b224361b9fe2a08f0beca74", "高度", "height", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("ZuoYeTask", "作业任务", "fdd63dbd19784a1ba463960156ad84b3", List.of(new GromaMemberMeta("0005efba3d424483889249a91ab605bf", "题面", "tiMian", "BASE", "java.lang.String", ""), new GromaMemberMeta("495534699fa14ffeb06e564b43727383", "初始态势", "chuShiTaiShi", "BASE", "java.lang.String", ""), new GromaMemberMeta("3acd88ae13b2494893ad09e6f45cddce", "作业要求", "zuoYeYaoQiu", "BASE", "java.lang.String", ""), new GromaMemberMeta("0002962def6a483bb93466ce3b46b6fe", "导调", "daoDiao", "BASE", "java.lang.String", ""), new GromaMemberMeta("f16dfae5069a42f5bdb94e07cba657b6", "报告模板", "baoGaoMoBan", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("FileInfo", "文件信息", "kBqMrvjfh8tkTrIKWEk", List.of(new GromaMemberMeta("fW746fHkt66FWhN4YM1", "大小", "size", "BASE", "double", ""), new GromaMemberMeta("JxS0RFjhdtbYQPcgLkA", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("Qw90Ju01RwLt1yd5L4G", "创建时间", "createTime", "BASE", "long", ""), new GromaMemberMeta("ULUgi4WDxQKuBMJXuen", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("qeT9LBbjlW9XrzCmI6S", "修改时间", "modifyTime", "BASE", "long", ""), new GromaMemberMeta("KAdhc4M6XrYJ6Qwf5Gr", "哈希值", "hashValue", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("Scene1", "场景1", "f7b78c9d420c4e6e8bd6d9341cce68d6", List.of(new GromaMemberMeta("27f6967b37114c1bb9e4d74e23b5c11a", "作业", "zuoYe", "REF", "com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity", ""), new GromaMemberMeta("df2df9ae84ab4457901d93ac3548f094", "学生补充", "xueShengBuChong", "BASE", "java.lang.String", ""), new GromaMemberMeta("fad2a25818a14285b6c4619e635dc00a", "分析过程", "analyzeProcedure", "BASE", "java.lang.String", ""), new GromaMemberMeta("6122b234029f4cb8b67d69255050733d", "已提交作业集合", "alreadyTiJiaoZuoYeSet", "LIST", "java.util.List<com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity>", ""), new GromaMemberMeta("0f513d0c4bd04e0fae17fdb3b89e3d35", "本次批改作业", "thisTimePiGaiZuoYe", "REF", "com.groma.models.fanghuaxiangdingscene.model.entity.ZuoYeEntity", ""), new GromaMemberMeta("e2ba641e0a8b48968a8b4faab46c42e6", "学生补充2", "xueShengBuChong2", "BASE", "java.lang.String", ""), new GromaMemberMeta("11e04077362c43eeaceed7fd6763994b", "分析过程2", "analyzeProcedure2", "BASE", "java.lang.String", ""), new GromaMemberMeta("7ab66805255942da822de6ab69be6f61", "学生补充3", "xueShengBuChong3", "BASE", "java.lang.String", ""), new GromaMemberMeta("e59726b4056e4f26b3e27483691630b2", "分析过程3", "analyzeProcedure3", "BASE", "java.lang.String", ""))));
    }

    /**
     * 全量描述符聚合（2 片拼接）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> buildProcesses() {
        List<GromaModuleRuntime.ProcessDescriptor> all = new ArrayList<>();
        all.addAll(processDescriptorShard0());
        all.addAll(processDescriptorShard1());
        return List.copyOf(all);
    }

    /**
     * 全量描述符聚合（1 片拼接）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> buildTypes() {
        List<GromaModuleRuntime.TypeDescriptor> all = new ArrayList<>();
        all.addAll(typeDescriptorShard0());
        return List.copyOf(all);
    }

    /**
     * 过程任务构造分片 0（16 条）
     */
    private static GromaProcessTask newTaskShard0(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "dv:designView_04fb48efd78444e3bfc948e0fa91c1f3" -> {
                return new FileTypeFileExistsProcessTask(ctx, (FileTypeEntity) host, b(args, "是否存在"));
            }
            case "dv:designView_199a63cdb99d4480bb3d41e79367ab3b" -> {
                return new Scene14GenerateJueXinBaoGaoProcessTask(ctx, (Scene1Entity) host, (ZuoYeEntity) (args == null || args.get("作业") == null ? null : GromaValues.decode(args.get("作业"), ctx)), s(args, "分析过程"), s(args, "学生补充"));
            }
            case "dv:designView_218a29d6cd004955b234ad6b1bafc7b6" -> {
                return new FileTypeIsEmptyFileProcessTask(ctx, (FileTypeEntity) host, b(args, "是否为空"));
            }
            case "dv:designView_2RVCCtB2TWy5LlOxdhf" -> {
                return new SessionRecordManagerUpdateHuiHuaProcedureContentProcessTask(ctx, (SessionRecordManagerEntity) host, (SessionRecordEntity) (args == null || args.get("当前会话记录") == null ? null : GromaValues.decode(args.get("当前会话记录"), ctx)), s(args, "生成过程内容"));
            }
            case "dv:designView_659efee68fd74a0a86fa968e044a59aa" -> {
                return new FileTypeFileInitProcessTask(ctx, (FileTypeEntity) host);
            }
            case "dv:designView_7654c06056f0458bad2bd4f609c9f963" -> {
                return new Scene12GenerateQingKuangJudgeProcessTask(ctx, (Scene1Entity) host, (ZuoYeEntity) (args == null || args.get("作业") == null ? null : GromaValues.decode(args.get("作业"), ctx)), s(args, "学生补充"), s(args, "分析结果"));
            }
            case "dv:designView_80233ba35326427aa7886a6ec6051604" -> {
                return new FileTypeReadTextContentProcessTask(ctx, (FileTypeEntity) host, s(args, "文件内容"));
            }
            case "dv:designView_83fcb2979ade449c9e00ea75b1747092" -> {
                return new Scene12GenerateChuPingProcessTask(ctx, (Scene1Entity) host, (ZuoYeEntity) (args == null || args.get("作业") == null ? null : GromaValues.decode(args.get("作业"), ctx)));
            }
            case "dv:designView_KXaQVB1TuGnUL8K6QjW" -> {
                return new SessionRecordManagerWanChengSessionRecordProcessTask(ctx, (SessionRecordManagerEntity) host, (SessionRecordEntity) (args == null || args.get("当前会话记录") == null ? null : GromaValues.decode(args.get("当前会话记录"), ctx)), s(args, "生成结果内容"));
            }
            case "dv:designView_M7PYtPA5TuUnQiganWc" -> {
                return new SessionRecordManagerJinRuHuiHuaGenerateStateProcessTask(ctx, (SessionRecordManagerEntity) host, (SessionRecordEntity) (args == null || args.get("当前会话记录") == null ? null : GromaValues.decode(args.get("当前会话记录"), ctx)));
            }
            case "dv:designView_bca94bbd0d8f4c628696b8690d808545" -> {
                return new Scene13GenerateBingDuiBiCandidatePlanProcessTask(ctx, (Scene1Entity) host, (ZuoYeEntity) (args == null || args.get("作业") == null ? null : GromaValues.decode(args.get("作业"), ctx)), s(args, "分析过程"), s(args, "学生补充"));
            }
            case "dv:designView_dMG548nZJSfTse7clhb" -> {
                return new SessionRecordManagerCreateSessionRecordProcessTask(ctx, (SessionRecordManagerEntity) host, s(args, "问题"), (SessionRecordEntity) (args == null || args.get("当前会话记录") == null ? null : GromaValues.decode(args.get("当前会话记录"), ctx)));
            }
            case "ent:0ccc132638b94a4a89e287b889561521" -> {
                return new Scene1Procedure1ProcessTask(ctx, (Scene1Entity) host);
            }
            case "ent:1c50e8f7b5f84ec69425dba97135c393" -> {
                return new Scene10FaBuZuoYeProcessTask(ctx, (Scene1Entity) host, (ZuoYeTaskEntity) (args == null || args.get("作业任务") == null ? null : GromaValues.decode(args.get("作业任务"), ctx)));
            }
            case "ent:3UULlXsUgqgKXOiinlG" -> {
                return new FileServiceReadTextContentProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), s(args, "文件内容"));
            }
            case "ent:6c7f89b8eaa747adb027ac6ce27b4460" -> {
                return new Scene1Procedure1ProcessTask2(ctx, (Scene1Entity) host);
            }
            default -> { return null; }
        }
    }

    /**
     * 过程任务构造分片 1（10 条）
     */
    private static GromaProcessTask newTaskShard1(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "ent:7721b25cc12e4977aae4d5249bfeb6b5" -> {
                return new Scene11ShouLiTaskProcessTask(ctx, (Scene1Entity) host, (ZuoYeTaskReadOnly) (args == null || args.get("作业任务") == null ? null : GromaValues.decode(args.get("作业任务"), ctx)));
            }
            case "ent:8b5b74cb07d347c885c4431091b6f286" -> {
                return new Scene13QueRenPingJiaProcessTask(ctx, (Scene1Entity) host, (ZuoYeEntity) (args == null || args.get("作业") == null ? null : GromaValues.decode(args.get("作业"), ctx)));
            }
            case "ent:EFeyXDvj4puZt8LdOy7" -> {
                return new SessionRecordManagerGenerateHuiHuaShuJuProcessTask(ctx, (SessionRecordManagerEntity) host, (List<SessionRecordEntity>) (args == null || args.get("会话记录列表") == null ? null : GromaValues.decode(args.get("会话记录列表"), ctx)), s(args, "会话数据"));
            }
            case "ent:IeK32FL7HMYxvSd4PnP" -> {
                return new FileServiceIsFileEmptyProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), b(args, "是否为空"));
            }
            case "ent:JR57qpUjCihk8htCxWS" -> {
                return new SessionRecordManagerCreateYiGeSessionRecordProcessTask(ctx, (SessionRecordManagerEntity) host);
            }
            case "ent:Ne04mUfbnKpBEjTlARK" -> {
                return new FileServiceFileInitProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), (FileInfoEntity) (args == null || args.get("文件信息") == null ? null : GromaValues.decode(args.get("文件信息"), ctx)), s(args, "错误信息"));
            }
            case "ent:R4yssk5cauVoZXGtqkM" -> {
                return new FileServiceReadFileLineByLineProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), l(args, "批次号"), s(args, "文件内容"));
            }
            case "ent:e656f36369d647708e5306ef986e307c" -> {
                return new Scene1Procedure1ProcessTask3(ctx, (Scene1Entity) host);
            }
            case "ent:ee0d28e48f2b4d85b46472676eb6644b" -> {
                return new Scene1Procedure1ProcessTask4(ctx, (Scene1Entity) host);
            }
            case "ent:rxdnGDCWlbpOGBwd3RG" -> {
                return new FileServiceFileExistsProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否存在"), b(args, "是否成功"));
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
