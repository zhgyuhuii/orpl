package com.groma.models.infohubv1bc37b778.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.model.entity.AgentlbEntity;
import com.groma.models.infohubv1bc37b778.model.entity.SessionlbEntity;
import com.groma.models.infohubv1bc37b778.model.entity.XhagentfwEntity;
import java.lang.String;
import java.util.List;

/**
 * 讯汇agent服务 领域算子与过程服务接口（过程实现位于 engine 层的 *ProcessTask 状态机）
 */
public interface IXhagentfwService {
    /**
     * 讯汇agent服务（方圆过程原名：获取会话详情）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask fetchHuiHuaXiangQing(GromaWorldContext ctx, XhagentfwEntity self,
            String huiHuaId, String createTime, String gongZuoPath, String agentName,
            String shangCiHuoYueTime);

    /**
     * 讯汇agent服务（方圆过程原名：响应权限请求）—— 瞬时算子：同步执行完毕
     */
    boolean responseQuanXianQingQiu(GromaWorldContext ctx, XhagentfwEntity self, String huiHuaId,
            String qingQiuId, String originalYin, String jueDing, boolean result);

    /**
     * 讯汇agent服务（方圆过程原名：列出活跃会话）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask lieChuHuoYueHuiHua(GromaWorldContext ctx, XhagentfwEntity self,
            List<SessionlbEntity> sessionList);

    /**
     * 讯汇agent服务（方圆过程原名：创建会话）—— 瞬时算子：同步执行完毕
     */
    boolean createHuiHua(GromaWorldContext ctx, XhagentfwEntity self, String agentName,
            String gongZuoPath, String sessionId, String state, String timeChuo);

    /**
     * 讯汇agent服务（方圆过程原名：中止当前消息）—— 瞬时算子：同步执行完毕
     */
    boolean zhongZhiCurrentXiaoXi(GromaWorldContext ctx, XhagentfwEntity self, String huiHuaId,
            boolean succeeded);

    /**
     * 讯汇agent服务（方圆过程原名：结束会话）—— 瞬时算子：同步执行完毕
     */
    boolean endHuiHua(GromaWorldContext ctx, XhagentfwEntity self, String huiHuaId);

    /**
     * 讯汇agent服务（方圆过程原名：列出可用agent）—— 瞬时算子：同步执行完毕
     */
    boolean lieChuAvailableAgent(GromaWorldContext ctx, XhagentfwEntity self,
            List<AgentlbEntity> agentList);

    /**
     * 讯汇agent服务（方圆过程原名：健康检查）—— 瞬时算子：同步执行完毕
     */
    boolean jianKangJianCha(GromaWorldContext ctx, XhagentfwEntity self, String timeChuo,
            String state, String state2);

    /**
     * 讯汇agent服务（方圆过程原名：发送消息）—— 耗时过程：挂入步进队列并返回过程任务
     */
    GromaProcessTask faSongXiaoXi(GromaWorldContext ctx, XhagentfwEntity self, String qingQiuWenZi,
            String huiHuaId, String gongJuMiaoShu, String shuJuType, boolean error,
            String qingQiuId, String content, long batchNo, String stopOriginalYin,
            String gongJuShiYongId, String gongJuShuRu, String gongJu);
}
