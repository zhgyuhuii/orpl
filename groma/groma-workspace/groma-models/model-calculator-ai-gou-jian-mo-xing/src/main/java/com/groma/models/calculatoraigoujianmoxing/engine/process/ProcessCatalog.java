package com.groma.models.calculatoraigoujianmoxing.engine.process;

import com.groma.base.engine.BaseSimEntity;
import com.groma.base.engine.GromaMemberMeta;
import com.groma.base.engine.GromaModuleRuntime;
import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileInfoEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileServiceEntity;
import com.groma.models.calculatoraigoujianmoxing.model.entity.FileTypeEntity;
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
     * 过程描述符分片（13 条，委托各任务类 descriptor()）
     */
    private static List<GromaModuleRuntime.ProcessDescriptor> processDescriptorShard0() {
        return List.of(FileTypeFileExistsProcessTask.descriptor(), CalculatorJianFaProcessTask.descriptor(), FileTypeIsEmptyFileProcessTask.descriptor(), CalculatorJiaFaProcessTask.descriptor(), CalculatorChuFaProcessTask.descriptor(), FileTypeFileInitProcessTask.descriptor(), FileTypeReadTextContentProcessTask.descriptor(), CalculatorChengFaProcessTask.descriptor(), FileServiceReadTextContentProcessTask.descriptor(), FileServiceIsFileEmptyProcessTask.descriptor(), FileServiceFileInitProcessTask.descriptor(), FileServiceReadFileLineByLineProcessTask.descriptor(), FileServiceFileExistsProcessTask.descriptor());
    }

    /**
     * 类型描述符分片（13 条）
     */
    private static List<GromaModuleRuntime.TypeDescriptor> typeDescriptorShard0() {
        return List.of(new GromaModuleRuntime.TypeDescriptor("GeoRoute", "地理路线", "3e8a3fd5eea84ed5a3a97e97cfbf8b21", List.of(new GromaMemberMeta("d8c2a35176844ee2b88e141d1630fdc2", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.calculatoraigoujianmoxing.model.entity.GeoPointEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("FileType", "文件类型", "53fc8e5ecfa54f1ba763324fcc8ff234", List.of(new GromaMemberMeta("abc7c313392342d8bb2f1a44ef593248", "路径", "path", "BASE", "java.lang.String", ""), new GromaMemberMeta("f4b4b5db6ed34dab888b16dd765d6e1d", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("cac814e0b36746918e3fc1417d61a2b9", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("bda2971e273d43348520736daa19043f", "大小", "size", "BASE", "double", ""), new GromaMemberMeta("8bf20fa960b54e8c9fd6447f3b56a3aa", "创建时间", "createTime", "BASE", "long", ""), new GromaMemberMeta("a866e42f8fda44218b66fd816ea74285", "修改时间", "modifyTime", "BASE", "long", ""), new GromaMemberMeta("60d738e97a4e475ca0fac8ded93eb673", "哈希值", "hashValue", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("GeoRegion", "地理区域", "6a9f3429d638424c85ed1b7eb01d81b8", List.of(new GromaMemberMeta("9a2ff5616c184ce68b0c3c5eb5480da5", "坐标组", "coordinateGroup", "LIST", "java.util.List<com.groma.models.calculatoraigoujianmoxing.model.entity.GeoPointEntity>", ""))), new GromaModuleRuntime.TypeDescriptor("FileService", "文件服务", "GtRoliXRxTpIg4tV7le", List.of()), new GromaModuleRuntime.TypeDescriptor("GeoPoint", "地理点位", "c4998ee1638a4a9ca0029f21d57850d4", List.of(new GromaMemberMeta("c66c8d5f512d410c8667aea645329f8a", "经度", "longitude", "BASE", "double", ""), new GromaMemberMeta("c345363c20924664b8e94fe5188df806", "纬度", "latitude", "BASE", "double", ""), new GromaMemberMeta("138cb6dd6b224361b9fe2a08f0beca74", "高度", "height", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("Calculator", "计算器", "e76a3690b67a4524a9af87dec110d7ed", List.of(new GromaMemberMeta("669c030a56f44049bb5fb77979c974da", "最新结果", "zuiNewResult", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("YunSuanBianLiang", "运算变量", "f23241b1a2e3411b8129c9136e435ad7", List.of(new GromaMemberMeta("bc0147bddf8f459483d69bdbfb4cc607", "变量b", "bianLiangB", "BASE", "double", ""), new GromaMemberMeta("0c2960f77bff4fc1aeada0496710b9d1", "变量a", "bianLiangA", "BASE", "double", ""))), new GromaModuleRuntime.TypeDescriptor("FileInfo", "文件信息", "kBqMrvjfh8tkTrIKWEk", List.of(new GromaMemberMeta("fW746fHkt66FWhN4YM1", "大小", "size", "BASE", "double", ""), new GromaMemberMeta("JxS0RFjhdtbYQPcgLkA", "类型", "type", "BASE", "java.lang.String", ""), new GromaMemberMeta("Qw90Ju01RwLt1yd5L4G", "创建时间", "createTime", "BASE", "long", ""), new GromaMemberMeta("ULUgi4WDxQKuBMJXuen", "名称", "name", "BASE", "java.lang.String", ""), new GromaMemberMeta("qeT9LBbjlW9XrzCmI6S", "修改时间", "modifyTime", "BASE", "long", ""), new GromaMemberMeta("KAdhc4M6XrYJ6Qwf5Gr", "哈希值", "hashValue", "BASE", "java.lang.String", ""))), new GromaModuleRuntime.TypeDescriptor("CalculatorZongHeCeShi", "计算器综合测试", "6ghDhaPWyvThzNYY1vI", List.of(new GromaMemberMeta("6f74a0a9e0ce4d50995a54d74d8e943a", "计算器实例", "calculatorShiLi", "REF", "com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity", ""), new GromaMemberMeta("c899badc7a2a4bb690329bc92daeb9bf", "测试变量", "ceShiBianLiang", "REF", "com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity", ""))), new GromaModuleRuntime.TypeDescriptor("JiaFaCeShi", "加法测试", "cf53997833864da090fd4fb004ae4bb1", List.of(new GromaMemberMeta("32a7dbcac6bf4f478423f89ec6ea22c1", "计算器实例", "calculatorShiLi", "REF", "com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity", ""), new GromaMemberMeta("a6fa16961a0c477baf540b0c8b066fb7", "测试变量", "ceShiBianLiang", "REF", "com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity", ""))), new GromaModuleRuntime.TypeDescriptor("JianFaCeShi", "减法测试", "5406f05de0d145c4b3fb07f5c2ebd623", List.of(new GromaMemberMeta("465098b6fa7c428ba42b6e52056c0c50", "计算器实例", "calculatorShiLi", "REF", "com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity", ""), new GromaMemberMeta("3b27656cca77445ab30e5c308ff393f7", "测试变量", "ceShiBianLiang", "REF", "com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity", ""))), new GromaModuleRuntime.TypeDescriptor("ChengFaCeShi", "乘法测试", "b9d1e90c419240e382f989f4b0ebed10", List.of(new GromaMemberMeta("bb66d1254e944e34b6b0c66d685e43e5", "计算器实例", "calculatorShiLi", "REF", "com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity", ""), new GromaMemberMeta("027c8bdbcfe04f0591e14332e8a262d2", "测试变量", "ceShiBianLiang", "REF", "com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity", ""))), new GromaModuleRuntime.TypeDescriptor("ChuFaCeShi", "除法测试", "9e8f6d62f88d4b3ab496b078913e7d78", List.of(new GromaMemberMeta("663eb0d98390474392d5f16aed6b4095", "计算器实例", "calculatorShiLi", "REF", "com.groma.models.calculatoraigoujianmoxing.model.entity.CalculatorEntity", ""), new GromaMemberMeta("19a9ba2553414af8abb6e041177403f9", "测试变量", "ceShiBianLiang", "REF", "com.groma.models.calculatoraigoujianmoxing.model.entity.YunSuanBianLiangEntity", ""))));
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
     * 过程任务构造分片 0（13 条）
     */
    private static GromaProcessTask newTaskShard0(String defKey, GromaWorldContext ctx,
            BaseSimEntity host, Map<String, Object> args) {
        switch (defKey) {
            case "dv:designView_04fb48efd78444e3bfc948e0fa91c1f3" -> {
                return new FileTypeFileExistsProcessTask(ctx, (FileTypeEntity) host, b(args, "是否存在"));
            }
            case "dv:designView_1c5812ff5f834a69833cd3ffea2a85b6" -> {
                return new CalculatorJianFaProcessTask(ctx, (CalculatorEntity) host, d(args, "数a"), d(args, "数b"), d(args, "结果"));
            }
            case "dv:designView_218a29d6cd004955b234ad6b1bafc7b6" -> {
                return new FileTypeIsEmptyFileProcessTask(ctx, (FileTypeEntity) host, b(args, "是否为空"));
            }
            case "dv:designView_4c8bd1ad75294873b3113facd4b3c736" -> {
                return new CalculatorJiaFaProcessTask(ctx, (CalculatorEntity) host, d(args, "数a"), d(args, "数b"), d(args, "结果"));
            }
            case "dv:designView_53369738b3f749809bc8a43f3db69b1a" -> {
                return new CalculatorChuFaProcessTask(ctx, (CalculatorEntity) host, d(args, "数a"), d(args, "数b"), d(args, "结果"));
            }
            case "dv:designView_659efee68fd74a0a86fa968e044a59aa" -> {
                return new FileTypeFileInitProcessTask(ctx, (FileTypeEntity) host);
            }
            case "dv:designView_80233ba35326427aa7886a6ec6051604" -> {
                return new FileTypeReadTextContentProcessTask(ctx, (FileTypeEntity) host, s(args, "文件内容"));
            }
            case "dv:designView_a0de65429c74405688deaf04f9037add" -> {
                return new CalculatorChengFaProcessTask(ctx, (CalculatorEntity) host, d(args, "数a"), d(args, "数b"), d(args, "结果"));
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
