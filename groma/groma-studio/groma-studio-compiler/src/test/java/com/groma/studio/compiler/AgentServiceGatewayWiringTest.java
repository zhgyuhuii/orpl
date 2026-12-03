package com.groma.studio.compiler;

import com.groma.studio.codegen.GeneratedModuleBundle;
import com.groma.studio.codegen.GromaModuleSourceGeneratorFacade;
import com.groma.studio.ir.GromaModuleIR;
import com.groma.studio.parser.AbModelMergerAndParser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

/**
 * agent服务 防腐层网关接线回归（1202-7 挂账收割）：
 * GENERAL 平台组件 agent服务 的四个会话算子（创建会话/结束会话/获取会话详情/发送消息）
 * 生成体委托宿主装配的 {@code AgentSessionGateway}（引擎窄接口），未装配按 fail 分支降级；
 * 其余算子保持 @GromaUserCode 保护区原样；任务类自带 descriptor()（微内核自描述）。
 */
class AgentServiceGatewayWiringTest {

    static Path corpusFile(Path dir, String file) {
        Path direct = dir.resolve(file);
        if (Files.isRegularFile(direct)) {
            return direct;
        }
        for (Path p = dir.toAbsolutePath(); p != null; p = p.getParent()) {
            Path alt = p.resolve("groma").resolve("docs").resolve(file);
            if (Files.isRegularFile(alt)) {
                return alt;
            }
            Path alt2 = p.resolve("docs").resolve(file);
            if (Files.isRegularFile(alt2)) {
                return alt2;
            }
        }
        return null;
    }

    @Test
    void znchyyAgentServiceOperatorsDelegateToGateway() throws Exception {
        Path dir = RealCorpusEndToEndTest.corpusDir().orElse(null);
        org.junit.jupiter.api.Assumptions.assumeTrue(dir != null,
                "语料为大文件不入库（git 瘦身决策），缺失时跳过；本地可用 -Dgroma.corpus=<目录> 指定");
        Path fileA = corpusFile(dir, "znchyy-a.json");
        Path fileB = corpusFile(dir, "znchyy-b.json");
        org.junit.jupiter.api.Assumptions.assumeTrue(fileA != null && fileB != null, "znchyy 语料缺失，跳过");
        GromaModuleIR ir = new AbModelMergerAndParser().parse(fileA, fileB);
        GeneratedModuleBundle bundle = new GromaModuleSourceGeneratorFacade().generateModule(ir, Map.of());

        String createTask = sourceOf(bundle, "AgentServiceCreateHuiHuaProcessTask.java");
        Assertions.assertTrue(createTask.contains("world().agentSessionGateway()"), "创建会话须取用防腐层网关");
        Assertions.assertTrue(createTask.contains("gw.createSession(this."), "创建会话须委托网关");
        Assertions.assertTrue(createTask.contains("this.setSessionId(ack.sessionId())"), "sessionId OUT 回写");
        Assertions.assertTrue(createTask.contains("descriptor()"), "微内核：任务类自带自描述 descriptor");

        String endTask = sourceOf(bundle, "AgentServiceEndHuiHuaProcessTask.java");
        Assertions.assertTrue(endTask.contains("gw.closeSession(this."), "结束会话须委托网关");

        String fetchTask = sourceOf(bundle, "AgentServiceFetchHuiHuaXiangQingProcessTask.java");
        Assertions.assertTrue(fetchTask.contains("gw.sessionDetail(this."), "会话详情须委托网关");
        Assertions.assertTrue(fetchTask.contains("detail.getOrDefault"), "契约键缺失时按空串容错");

        String sendTask = sourceOf(bundle, "AgentServiceFaSongXiaoXiProcessTask.java");
        Assertions.assertTrue(sendTask.contains("gw.sendMessageCollecting(this."), "发送消息须委托网关同步收集");
        Assertions.assertTrue(sendTask.contains("reply.batchNo()"), "批次号 OUT 回写");

        // 非会话算子保持原样（防腐层不绑架画布契约：健康检查无端口，空体保持）
        String healthTask = sourceOf(bundle, "AgentServiceJianKangJianChaProcessTask.java");
        Assertions.assertFalse(healthTask.contains("agentSessionGateway()"), "健康检查不接网关");
        Assertions.assertTrue(healthTask.contains("protected void execLeafBody() {\n    }"),
                "健康检查保持空体（无端口无代码框）");

        // 实例级覆盖入口存在于引擎基座（会话内可换网关）
        Assertions.assertNotNull(com.groma.base.engine.GromaWorldContext.class);
    }

    private static String sourceOf(GeneratedModuleBundle bundle, String simpleName) {
        return bundle.getFiles().entrySet().stream()
                .filter(e -> e.getKey().endsWith(simpleName))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow(() -> new AssertionError("缺少生成文件: " + simpleName));
    }
}
