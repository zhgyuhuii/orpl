package com.groma.base.engine;

import com.groma.base.common.agent.AgentStreamFrame;

import java.util.Map;
import java.util.function.Consumer;

/**
 * 智能体会话防腐层网关（1202-7 挂账收割：GENERAL 平台组件 agent服务 的窄接口防腐层）：
 * 生成代码只依赖本接口与宿主装配，不直接依赖任何 HTTP 客户端/具体连接器——
 * 底座连接器（groma-base-connector 的 AgentSessionClientConnector）由宿主装配方适配进本接口。
 * <p>
 * 详情映射键即画布出参原名（中文）：{@code 工作路径 / 上次活跃时间 / agent名称 / 创建时间}。
 */
public interface AgentSessionGateway {

    /** 会话创建回执 */
    record SessionAck(String sessionId, String status, String createdAt) {}

    /** 消息发送回执：同步收集至流结束（done 帧）后的聚合结果 */
    record SentReply(String messageId, long batchNo, String dataType, String content) {}

    /** 创建会话 */
    SessionAck createSession(String agent, String workPath);

    /** 会话详情（键为画布出参原名，见类头约定） */
    Map<String, Object> sessionDetail(String sessionId);

    /** 结束会话 */
    void closeSession(String sessionId);

    /** 发送消息并同步收集流式回复至 done 帧（阻塞语义由宿主适配方承载于虚拟线程） */
    SentReply sendMessageCollecting(String sessionId, String content, Consumer<AgentStreamFrame> frameSpy);
}
