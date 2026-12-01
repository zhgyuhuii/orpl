package com.groma.models.infohubv1ffda3779.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.model.entity.AgentfwEntity;
import com.groma.models.infohubv1ffda3779.model.entity.Agentlb3Entity;
import com.groma.models.infohubv1ffda3779.model.entity.Sessionlb3Entity;
import java.lang.String;
import java.util.List;

/**
 * agent服务 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IAgentfwService {
    /**
     * agent服务（方圆过程原名：结束会话）—— 瞬时算子：同步执行完毕
     */
    boolean endHuiHua(GromaWorldContext ctx, AgentfwEntity self, String huiHuaId);

    /**
     * agent服务（方圆过程原名：列出活跃会话）—— 瞬时算子：同步执行完毕
     */
    boolean lieChuHuoYueHuiHua(GromaWorldContext ctx, AgentfwEntity self,
            List<Sessionlb3Entity> sessionList);

    /**
     * agent服务（方圆过程原名：列出可用agent）—— 瞬时算子：同步执行完毕
     */
    boolean lieChuAvailableAgent(GromaWorldContext ctx, AgentfwEntity self,
            List<Agentlb3Entity> agentList);

    /**
     * agent服务（方圆过程原名：创建会话）—— 瞬时算子：同步执行完毕
     */
    boolean createHuiHua(GromaWorldContext ctx, AgentfwEntity self, String agentName,
            String sessionId, String gongZuoPath, String state, String timeChuo);

    /**
     * agent服务（方圆过程原名：获取会话详情）—— 瞬时算子：同步执行完毕
     */
    boolean fetchHuiHuaXiangQing(GromaWorldContext ctx, AgentfwEntity self, String huiHuaId,
            String gongZuoPath, String shangCiHuoYueTime, String agentName, String createTime);

    /**
     * agent服务（方圆过程原名：响应权限请求）—— 瞬时算子：同步执行完毕
     */
    boolean responseQuanXianQingQiu(GromaWorldContext ctx, AgentfwEntity self, String huiHuaId,
            String jueDing, String qingQiuId, String originalYin, boolean result);

    /**
     * agent服务（方圆过程原名：发送消息）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask faSongXiaoXi(GromaWorldContext ctx, AgentfwEntity self, String qingQiuWenZi,
            String shuJuType, String gongJuShuRu, String huiHuaId, String qingQiuId,
            String gongJuMiaoShu, String stopOriginalYin, long batchNo, String content,
            String gongJu, String gongJuShiYongId, boolean error);

    /**
     * agent服务（方圆过程原名：中止当前消息）—— 瞬时算子：同步执行完毕
     */
    boolean zhongZhiCurrentXiaoXi(GromaWorldContext ctx, AgentfwEntity self, String huiHuaId,
            boolean succeeded);

    /**
     * agent服务（方圆过程原名：健康检查）—— 瞬时算子：同步执行完毕
     */
    boolean jianKangJianCha(GromaWorldContext ctx, AgentfwEntity self, String timeChuo,
            String state);
}
