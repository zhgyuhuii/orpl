package com.groma.studio.compiler;

import com.groma.studio.codegen.GeneratedModuleBundle;
import com.groma.studio.codegen.GromaModuleSourceGeneratorFacade;
import com.groma.studio.ir.GromaModuleIR;
import com.groma.studio.parser.AbModelMergerAndParser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

/**
 * 五模型语料分别生成代码验收（2026-11-27 用户令；2026-12-01 1201-8 收割扩容至五套）：
 * 模型 1 应急决策推演-关联副本（data-a/b，v647）、模型 2 智能筹划应用（scene-a/b，v844）、
 * 模型 3 应急决策推演-关联（应急决策推演-a/b，v825）、
 * 模型 5 作战筹划与意图分析（znchyy-a/b，GENERAL/CUSTOM 组件库形态，解析出 31 类型/62 过程/1 场景）——
 * 各自走 解析→五层出码→ECJ 内存编译 全链，生成源码落盘 target/generated-<模型名> 供人工核对与真机 upload 对照。
 * 模型 1 的运行语义（300 拍/确定性/存档续跑）由 RealCorpusEndToEndTest 单独把关。
 * <p>
 * 模型 4 轨道交通防汛推演（sc-a/b）与模型 6 应急决策推演-yjjcty（yjjcty-a/b）已修复纳入
 * （1202-6 P01/P02/P03/P04 收割：namedInstance 防御括号强转+ReadOnly→Entity 还原+多跳路径
 * 强转括号+ModelConvertUtil REF 守卫——原 10 错误清零，2026-12-02）；
 * 原缺口清单（1201-8 实测 SIM 出码 ECJ 各 10 错误且逐 id 相同，全部源于
 * "场景直挂对象"形态缺口，待直挂实例模型落地后纳入；清单见 1201-8 审计记忆）：
 * ① 宿主路径降级 BaseSimEntity 后调用成员方法（getShiJianList/getName/getLineName/getStation undefined）；
 * ② 跨场景实例过程调用构造器形参不匹配（BoBaoContentZhengLi 6 参构造 undefined）；
 * ③ ReadOnly/Entity 形参两侧类型不统一（TrainJinRuLine setOut1~3/6 传 ReadOnly 收 Entity）；
 * ④ ModelConvertUtil 对 Object 形参生成 getInstanceId() 调用。
 */
class ThreeCorpusCodeGenTest {

    @ParameterizedTest(name = "{2}")
    @CsvSource({
            "data-a.json,data-b.json,模型1-应急决策推演-关联副本-v647,100",
            "scene-a.json,scene-b.json,模型2-智能筹划应用-v844,100",
            "应急决策推演-a.json,应急决策推演-b.json,模型3-应急决策推演-关联-v825,100",
            "znchyy-a.json,znchyy-b.json,模型5-作战筹划与意图分析-znchyy,100",
            "sc-a.json,sc-b.json,模型4-轨道交通防汛推演-sc,100",
            "yjjcty-a.json,yjjcty-b.json,模型6-应急决策推演-yjjcty,100",
            "2-a.json,2-b.json,模型7-计算器AI构建-1203,40",
            "3-a.json,3-b.json,模型8-多继承-1203,40"
    })
    void generateCompilePerCorpus(String fileA, String fileB, String label, int minClasses) throws IOException {
        Path dir = RealCorpusEndToEndTest.corpusDir().orElse(null);
        org.junit.jupiter.api.Assumptions.assumeTrue(dir != null, "语料为大文件不入库（git 瘦身决策 2026-11-28），缺失时跳过；本地可用 -Dgroma.corpus=<目录> 指定，跳过");
        GromaModuleIR ir = new AbModelMergerAndParser().parse(corpusFile(dir, fileA), corpusFile(dir, fileB));
        GeneratedModuleBundle bundle = new GromaModuleSourceGeneratorFacade().generateModule(ir, Map.of());

        Assertions.assertFalse(bundle.getFiles().isEmpty(), label + " 应至少生成一个源文件");

        // 生成源码先落盘（编译失败时也能人工核对），构建告警随附
        Path out = Path.of("target", "generated-" + label);
        bundle.getFiles().forEach((rel, content) -> {
            try {
                Path file = out.resolve(rel);
                Files.createDirectories(file.getParent());
                Files.writeString(file, content, StandardCharsets.UTF_8);
            } catch (IOException ex) {
                throw new UncheckedIOException(ex);
            }
        });
        Files.writeString(out.resolve("build-warnings.txt"),
                String.join("\n", ir.compilePlan().warnings()), StandardCharsets.UTF_8);

        // ECJ 编译零错误（六步流水线的出码验收）
        Map<String, byte[]> bytecodes = RealCorpusEndToEndTest.compileRealModule(bundle);

        // 产出画像断言（替代标准输出——NP-R01 红线）：每模型的规模画像随回归持续校验
        long entities = ir.compilePlan().types().size();
        long processes = ir.compilePlan().processDefs().size();
        java.util.List<String> profile = java.util.List.of("label=" + label, "types=" + entities, "processes=" + processes,
                "sources=" + bundle.getFiles().size(), "classes=" + bytecodes.size(),
                "warnings=" + ir.compilePlan().warnings().size(), "out=" + out.toAbsolutePath());
        Files.writeString(out.resolve("build-profile.txt"), String.join("\n", profile), StandardCharsets.UTF_8);
        Assertions.assertTrue(processes > 0, label + " 应解析出过程定义");
        // 小型模型（1203-1 的计算器/多继承）类总量天然低于百级，按语料规模给定下限
        Assertions.assertTrue(bytecodes.size() > minClasses, label + " 编译出的类数量应与五层源码规模匹配，实际 "
                + bytecodes.size() + " 下限 " + minClasses);
    }

    /**
     * 语料双目录解析（1201-8 收割扩容）：模型 1~3 在主语料目录（docs/model），
     * 模型 4（sc，场景直挂形态）与模型 5（znchyy，GENERAL/CUSTOM 组件库形态）在仓库第二语料目录
     * groma/docs——主目录缺失时向上探测 groma/docs 兜底。
     */
    static Path corpusFile(Path dir, String file) {
        Path direct = dir.resolve(file);
        if (Files.isRegularFile(direct)) {
            return direct;
        }
        for (Path p = dir; p != null; p = p.getParent()) {
            Path alt = p.resolve("groma").resolve("docs").resolve(file);
            if (Files.isRegularFile(alt)) {
                return alt;
            }
            // 1203-1 收割：model-data 目录（1~5 组新语料）
            Path altData = p.resolve("groma").resolve("docs").resolve("model-data").resolve(file);
            if (Files.isRegularFile(altData)) {
                return altData;
            }
        }
        return direct;
    }
}
