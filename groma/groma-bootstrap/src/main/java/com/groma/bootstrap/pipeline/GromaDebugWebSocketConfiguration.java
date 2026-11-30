package com.groma.bootstrap.pipeline;

import com.groma.runtime.mcp.GromaMcpEnginePortImpl;
import com.groma.studio.debug.DapWebSocketRouter;
import jakarta.websocket.Endpoint;
import jakarta.websocket.EndpointConfig;
import jakarta.websocket.MessageHandler;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerContainer;
import jakarta.websocket.server.ServerEndpointConfig;
import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;
import java.util.function.Consumer;

/**
 * DAP 调试通道 WebSocket 装配（/ws/debug/{sessionId}）。
 * <p>
 * 1030-4 收割拆分：调试通道依赖 groma-debug-server（groma-studio 域，DapWebSocketRouter）与
 * SimDebugCoordinator（建模宿主专属），不进入零 groma-studio 依赖的 groma-runtime 纯运行宿主——
 * 纯运行态只有 REST/MCP/态势 WS 三通道，无调试通道。
 * </p>
 */
@Configuration
public class GromaDebugWebSocketConfiguration {

    private static final Logger LOG = LoggerFactory.getLogger(GromaDebugWebSocketConfiguration.class);

    /** userProperties 中调试桥的键名 */
    private static final String KEY_DEBUG_BRIDGE = "groma.ws.debugBridge";

    @Bean
    public DapWebSocketRouter dapWebSocketRouter() {
        return new DapWebSocketRouter();
    }

    @Bean
    public SimDebugCoordinator simDebugCoordinator(com.groma.base.engine.runtime.GromaSessionManager sessions,
                                                   GromaMcpEnginePortImpl port,
                                                   DapWebSocketRouter router) {
        return new SimDebugCoordinator(sessions, port, router);
    }

    /**
     * 程序化注册 DAP 调试端点（依赖随端点配置下发，不经静态变量）；
     * ServerContainer 属性由容器 SCI 在上下文启动末段设置，挂到 WebServerInitializedEvent 后置注册。
     */
    @Bean
    public org.springframework.context.ApplicationListener<org.springframework.boot.web.server.context.WebServerInitializedEvent>
            gromaDebugWsEndpointRegistrar(SimDebugCoordinator debugBridge) {
        return event -> {
            jakarta.servlet.ServletContext servletContext =
                    ((org.springframework.web.context.WebApplicationContext) event.getApplicationContext())
                            .getServletContext();
            ServerContainer container = (ServerContainer) servletContext
                    .getAttribute("jakarta.websocket.server.ServerContainer");
            if (container == null) {
                LOG.warn("[WS] 未找到 jakarta ServerContainer，调试端点未注册");
                return;
            }
            try {
                ServerEndpointConfig config = ServerEndpointConfig.Builder
                        .create(DebugEndpoint.class, "/ws/debug/{sessionId}").build();
                config.getUserProperties().putAll(Map.of(KEY_DEBUG_BRIDGE, debugBridge));
                container.addEndpoint(config);
                LOG.info("[WS] 调试端点已注册：/ws/debug/{{sessionId}}");
            } catch (jakarta.websocket.DeploymentException ex) {
                throw new IllegalStateException("WS 调试端点注册失败", ex);
            }
        };
    }

    /** DAP 调试通道端点：标准 JSON/DAP 报文 → SimDebugCoordinator / DapWebSocketRouter 真实路由 */
    public static class DebugEndpoint extends Endpoint {

        private SimDebugCoordinator debugBridge;

        @Override
        public void onOpen(Session session, EndpointConfig config) {
            debugBridge = (SimDebugCoordinator) config.getUserProperties().get(KEY_DEBUG_BRIDGE);
            String simSessionId = session.getPathParameters().get("sessionId");
            if (debugBridge == null || simSessionId == null || simSessionId.isBlank()) {
                closeQuietly(session, "ERR:DEBUG:NOT_REGISTERED");
                return;
            }
            Consumer<String> dapRoute;
            try {
                dapRoute = debugBridge.attach(simSessionId, session);
            } catch (IllegalArgumentException notFound) {
                closeQuietly(session, "ERR:DEBUG:" + notFound.getMessage());
                return;
            }
            session.addMessageHandler((MessageHandler.Whole<String>) dapRoute::accept);
        }

        @Override
        public void onClose(Session session, jakarta.websocket.CloseReason reason) {
            if (debugBridge != null) {
                String simSessionId = session.getPathParameters().get("sessionId");
                if (simSessionId != null) {
                    debugBridge.detach(simSessionId, session);
                }
            }
        }

        private void closeQuietly(Session session, String reason) {
            try {
                session.close(new jakarta.websocket.CloseReason(
                        jakarta.websocket.CloseReason.CloseCodes.VIOLATED_POLICY, reason));
            } catch (IOException ex) {
                LOG.warn("[WS] 拒绝连接时关闭失败: {}", ex.getMessage());
            }
        }
    }
}
