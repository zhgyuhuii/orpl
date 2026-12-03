package com.groma.models.duojichengmoxing.engine.process;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.duojichengmoxing.model.entity.FileInfoEntity;
import com.groma.models.duojichengmoxing.model.entity.FileServiceEntity;
import com.groma.models.duojichengmoxing.model.entity.FileTypeEntity;
import com.groma.models.duojichengmoxing.model.entity.FuLei1Entity;
import com.groma.models.duojichengmoxing.model.entity.FuLei2Entity;
import com.groma.models.duojichengmoxing.model.entity.FuLei3Entity;
import com.groma.models.duojichengmoxing.model.entity.ZiLeiEntity;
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
     * 过程描述符分片（14 条，委托各任务类 descriptor()）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard0() {
        return List.of(FileTypeFileExistsProcessTask.descriptor(), FileTypeIsEmptyFileProcessTask.descriptor(), FileTypeFileInitProcessTask.descriptor(), FileTypeReadTextContentProcessTask.descriptor(), ZiLeiFuLei3ProcedureProcessTask.descriptor(), FileServiceReadTextContentProcessTask.descriptor(), FileServiceIsFileEmptyProcessTask.descriptor(), FileServiceFileInitProcessTask.descriptor(), FileServiceReadFileLineByLineProcessTask.descriptor(), ZiLeiProcedureProcessTask.descriptor(), FuLei2ProcedureProcessTask.descriptor(), FuLei1ProcedureProcessTask.descriptor(), FuLei3FuLei3ProcedureProcessTask.descriptor(), FileServiceFileExistsProcessTask.descriptor());
    }

    /**
     * 类型描述符分片（11 条）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> typeDescriptorShard0() {
        return List.of(new GromaModuleRuntime.TypeDescriptor("GeoRoute", "地理路线", "3e8a3fd5eea84ed5a3a97e97cfbf8b21", List.of(new GromaMemberMeta("d8c2a35176844ee2b88e141d1630fdc2", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.duojichengmoxing.model.entity.GeoPointEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("FileType", "文件类型", "53fc8e5ecfa54f1ba763324fcc8ff234", List.of(new GromaMemberMeta("abc7c313392342d8bb2f1a44ef593248", "路径", "path", "BASE", "java.lang.String", ""), new GromaMemberMeta("f4b4b5db6ed34dab888b16dd765d6e1d", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("cac814e0b36746918e3fc1417d61a2b9", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("bda2971e273d43348520736daa19043f", "大小", "size", "BASE", "double", ""), new GromaMemberMeta("8bf20fa960b54e8c9fd6447f3b56a3aa", "创建时间", "createTime", "BASE", "long", ""), new GromaMemberMeta("a866e42f8fda44218b66fd816ea74285", "修改时间", "modifyTime", "BASE", "long", ""), new GromaMemberMeta("60d738e97a4e475ca0fac8ded93eb673", "哈希值", "hashValue", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("FuLei1", "父类1", "5OCcqxPlAu6W2xO7MuK", List.of(new GromaMemberMeta("0VAPHVstGDVtAzDODMa", "成员", "member", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("GeoRegion", "地理区域", "6a9f3429d638424c85ed1b7eb01d81b8", List.of(new GromaMemberMeta("9a2ff5616c184ce68b0c3c5eb5480da5", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.duojichengmoxing.model.entity.GeoPointEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("FileService", "文件服务", "GtRoliXRxTpIg4tV7le", List.of()), new GromaModuleRuntime.TypeDescriptor("ZiLei", "子类", "HcF2st0w4m9yfnKrTYG", List.of(new GromaMemberMeta("0VAPHVstGDVtAzDODMa", "成员", "member", "BASE", "java.lang.String", ""), new GromaMemberMeta("TzpBpt24Bv6K31jWo2U", "成员", "member", "BASE", "java.lang.String", ""), new GromaMemberMeta("kvNUMgpDS4jjJPa4Fpc", "父类3成员", "fuLei3Member", "BASE", "long", ""))), new GromaModuleRuntime.TypeDescriptor("GeoPoint", "地理点位", "c4998ee1638a4a9ca0029f21d57850d4", List.of(new GromaMemberMeta("c66c8d5f512d410c8667aea645329f8a", "经度", "longitude", "BASE", "double", ""), new GromaMemberMeta("c345363c20924664b8e94fe5188df806", "纬度", "latitude", "BASE", "double", ""), new GromaMemberMeta("138cb6dd6b224361b9fe2a08f0beca74", "高度", "height", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("FileInfo", "文件信息", "kBqMrvjfh8tkTrIKWEk", List.of(new GromaMemberMeta("fW746fHkt66FWhN4YM1", "大小", "size", "BASE", "double", ""), new GromaMemberMeta("JxS0RFjhdtbYQPcgLkA", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("Qw90Ju01RwLt1yd5L4G", "创建时间", "createTime", "BASE", "long", ""), new GromaMemberMeta("ULUgi4WDxQKuBMJXuen", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("qeT9LBbjlW9XrzCmI6S", "修改时间", "modifyTime", "BASE", "long", ""), new GromaMemberMeta("KAdhc4M6XrYJ6Qwf5Gr", "哈希值", "hashValue", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("FuLei2", "父类2", "txFy7Vr9pvLwdtxjgGL", List.of(new GromaMemberMeta("EiuLMG1IQSCCIu13eO0", "成员", "member", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("FuLei3", "父类3", "xBRkF1VRdb44rODzYD8", List.of(new GromaMemberMeta("reZCerteNbCJOPOLfr7", "父类3成员", "fuLei3Member", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("DefaultScene", "默认场景", "sqTfrurkO6ytbo0Mia9", List.of(new GromaMemberMeta("ZMbXNtuxjCmNUMCCder", "子类1", "ziLei1", "REF", "com.groma.models.duojichengmoxing.model.entity.ZiLeiEntity", ""), new GromaMemberMeta("vfD1YQRvBEo4JzJ2eFa", "文本1", "text1", "BASE", "java.lang.String", ""))));
    }

    /**
     * 全量描述符聚合（1 片拼接）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> buildProcesses() {
        List<GromaModuleRuntime.ProcessDescriptor> all = new ArrayList<>();
        all.addAll(processDescriptorShard0());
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
     * 过程任务构造分片 0（14 条）
     */
    private static GromaProcessTask newTaskShard0(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "dv:designView_04fb48efd78444e3bfc948e0fa91c1f3" -> {
                return new FileTypeFileExistsProcessTask(ctx, (FileTypeEntity) host, b(args, "是否存在"));
            }
            case "dv:designView_218a29d6cd004955b234ad6b1bafc7b6" -> {
                return new FileTypeIsEmptyFileProcessTask(ctx, (FileTypeEntity) host, b(args, "是否为空"));
            }
            case "dv:designView_659efee68fd74a0a86fa968e044a59aa" -> {
                return new FileTypeFileInitProcessTask(ctx, (FileTypeEntity) host);
            }
            case "dv:designView_80233ba35326427aa7886a6ec6051604" -> {
                return new FileTypeReadTextContentProcessTask(ctx, (FileTypeEntity) host, s(args, "文件内容"));
            }
            case "dv:designView_djao6UkzeR3SoN3kU1Y" -> {
                return new ZiLeiFuLei3ProcedureProcessTask(ctx, (ZiLeiEntity) host, s(args, "文本1"));
            }
            case "ent:3UULlXsUgqgKXOiinlG" -> {
                return new FileServiceReadTextContentProcessTask(ctx, (FileServiceEntity) host, s(args, "路径/标识"), b(args, "是否成功"), s(args, "文件内容"));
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
            case "ent:Tn10lBeXXlJRw39ne0B" -> {
                return new ZiLeiProcedureProcessTask(ctx, (ZiLeiEntity) host);
            }
            case "ent:cfNcZ8Qy7rR7hWvjHyp" -> {
                return new FuLei2ProcedureProcessTask(ctx, (FuLei2Entity) host);
            }
            case "ent:f3o34bdlpgbqjzhbCep" -> {
                return new FuLei1ProcedureProcessTask(ctx, (FuLei1Entity) host);
            }
            case "ent:lZE5f5ns3Ttq10zNRDn" -> {
                return new FuLei3FuLei3ProcedureProcessTask(ctx, (FuLei3Entity) host);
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
