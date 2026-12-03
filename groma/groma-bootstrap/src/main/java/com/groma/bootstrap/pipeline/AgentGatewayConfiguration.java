package com.groma.bootstrap.pipeline;

import com.groma.base.common.agent.AgentStreamFrame;
import com.groma.base.connector.AllowlistedMcpClientConnector;
import com.groma.base.connector.agent.AgentSessionClientConnector;
import com.groma.base.engine.AgentSessionGateway;
import com.groma.base.engine.GromaWorldContext;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/**
 * 智能体会话防腐层网关装配方（1202-7 挂账收割）：
 * 把底座连接器 {@link AgentSessionClientConnector} 适配成引擎窄接口 {@link AgentSessionGateway}
 * 并设为进程级默认（生成代码只触达引擎网关，不直接依赖 HTTP 客户端——防腐边界）。
 * 适配即契约翻译：外服原生响应键 → 画布出参中文原名（工作路径/上次活跃时间/agent名称/创建时间）。
 * 配置：{@code groma.connector.agent.base-url}（默认 http://127.0.0.1:4096）、
 * {@code groma.connector.agent.allowed-hosts}（白名单主机，逗号分隔，SSRF 防护）。
 */
@Configuration
public class AgentGatewayConfiguration {

    @Bean(destroyMethod = "close")
    public AgentSessionClientConnector agentSessionClientConnector(
            @Value("${groma.connector.agent.base-url:http://127.0.0.1:4096}") String baseUrl,
            @Value("${groma.connector.agent.allowed-hosts:127.0.0.1,localhost}") String allowedHosts) {
        return new AgentSessionClientConnector(baseUrl,
                new AllowlistedMcpClientConnector(Set.of(allowedHosts.split(","))));
    }

    @Bean
    public AgentSessionGateway agentSessionGateway(AgentSessionClientConnector connector) {
        ConnectorBackedAgentGateway gateway = new ConnectorBackedAgentGateway(connector);
        GromaWorldContext.setDefaultAgentSessionGateway(gateway);
        return gateway;
    }

    /** 连接器 → 引擎网关适配（含契约翻译；阻塞收集语义由连接器的虚拟线程承载） */
    static final class ConnectorBackedAgentGateway implements AgentSessionGateway {

        private final AgentSessionClientConnector connector;

        ConnectorBackedAgentGateway(AgentSessionClientConnector connector) {
            this.connector = connector;
        }

        @Override
        public SessionAck createSession(String agent, String workPath) {
            Map<String, Object> raw = connector.createSession(agent, workPath);
            return new SessionAck(text(raw, "id", "sessionId"), text(raw, "status"), text(raw, "createdAt"));
        }

        @Override
        public Map<String, Object> sessionDetail(String sessionId) {
            Map<String, Object> raw = connector.sessionDetail(sessionId);
            // 契约翻译：引擎网关键 = 画布出参原名（外服键族差异在本层吸收）
            Map<String, Object> out = new LinkedHashMap<>();
            out.put("工作路径", firstOf(raw, "workPath", "工作路径"));
            out.put("上次活跃时间", firstOf(raw, "lastActiveAt", "上次活跃时间"));
            out.put("agent名称", firstOf(raw, "agentName", "agent", "agent名称"));
            out.put("创建时间", firstOf(raw, "createdAt", "创建时间"));
            return out;
        }

        @Override
        public void closeSession(String sessionId) {
            connector.closeSession(sessionId);
        }

        @Override
        public SentReply sendMessageCollecting(String sessionId, String content, Consumer<AgentStreamFrame> frameSpy) {
            AtomicReference<String> messageId = new AtomicReference<>("");
            try {
                Object mid = connector.sendMessage(sessionId, content).get("messageId");
                if (mid != null) {
                    messageId.set(String.valueOf(mid));
                }
            } catch (RuntimeException ex) {
                // 回执缺失不阻断流式收集（外服可能先流后回执）
            }
            AtomicLong batchNo = new AtomicLong();
            AtomicReference<String> dataType = new AtomicReference<>("");
            AtomicReference<String> content1 = new AtomicReference<>("");
            connector.sendMessageStreaming(sessionId, content, frame -> {
                batchNo.set(frame.batchNo());
                dataType.set(frame.dataType());
                content1.set(frame.content());
                if (frameSpy != null) {
                    frameSpy.accept(frame);
                }
            });
            return new SentReply(messageId.get(), batchNo.get(), dataType.get(), content1.get());
        }

        private static String text(Map<String, Object> raw, String... keys) {
            Object value = firstOf(raw, keys);
            return value == null ? "" : String.valueOf(value);
        }

        private static Object firstOf(Map<String, Object> raw, String... keys) {
            for (String key : keys) {
                Object value = raw.get(key);
                if (value != null) {
                    return value;
                }
            }
            return null;
        }
    }
}
