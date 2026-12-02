package com.groma.models.smartplanningapplication.service;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.AgentServiceCreateHuiHuaOutBO;
import com.groma.models.smartplanningapplication.model.bo.AgentServiceFetchHuiHuaXiangQingOutBO;
import com.groma.models.smartplanningapplication.model.bo.AgentServiceJianKangJianChaOutBO;
import com.groma.models.smartplanningapplication.model.bo.AgentServiceLieChuAvailableAgentOutBO;
import com.groma.models.smartplanningapplication.model.bo.AgentServiceLieChuHuoYueHuiHuaOutBO;
import com.groma.models.smartplanningapplication.model.bo.AgentServiceResponseQuanXianQingQiuOutBO;
import com.groma.models.smartplanningapplication.model.bo.AgentServiceZhongZhiCurrentXiaoXiOutBO;
import com.groma.models.smartplanningapplication.model.entity.AgentfwEntity;
import com.groma.models.smartplanningapplication.model.entity.AgentlbEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionlbEntity;
import java.lang.String;
import java.util.List;

/**
 * agent服务 业务过程服务接口
 */
public interface IAgentfwService {
    /**
     * 过程「结束会话」
     */
    boolean endHuiHua(GromaWorldContext ctx, AgentfwEntity self, String huiHuaId);

    /**
     * 过程「列出活跃会话」
     */
    AgentServiceLieChuHuoYueHuiHuaOutBO lieChuHuoYueHuiHua(GromaWorldContext ctx,
            AgentfwEntity self, List<SessionlbEntity> sessionList);

    /**
     * 过程「列出可用agent」
     */
    AgentServiceLieChuAvailableAgentOutBO lieChuAvailableAgent(GromaWorldContext ctx,
            AgentfwEntity self, List<AgentlbEntity> agentList);

    /**
     * 过程「创建会话」
     */
    AgentServiceCreateHuiHuaOutBO createHuiHua(GromaWorldContext ctx, AgentfwEntity self,
            String agentName, String sessionId, String gongZuoPath, String state, String timeChuo);

    /**
     * 过程「获取会话详情」
     */
    AgentServiceFetchHuiHuaXiangQingOutBO fetchHuiHuaXiangQing(GromaWorldContext ctx,
            AgentfwEntity self, String huiHuaId, String gongZuoPath, String shangCiHuoYueTime,
            String agentName, String createTime);

    /**
     * 过程「响应权限请求」
     */
    AgentServiceResponseQuanXianQingQiuOutBO responseQuanXianQingQiu(GromaWorldContext ctx,
            AgentfwEntity self, String huiHuaId, String jueDing, String qingQiuId,
            String originalYin, boolean result);

    /**
     * 过程「发送消息」
     */
    GromaProcessTask faSongXiaoXi(GromaWorldContext ctx, AgentfwEntity self, String qingQiuWenZi,
            String shuJuType, String gongJuShuRu, String huiHuaId, String qingQiuId,
            String gongJuMiaoShu, String stopOriginalYin, long batchNo, String content,
            String gongJu, String gongJuShiYongId, boolean error);

    /**
     * 过程「中止当前消息」
     */
    AgentServiceZhongZhiCurrentXiaoXiOutBO zhongZhiCurrentXiaoXi(GromaWorldContext ctx,
            AgentfwEntity self, String huiHuaId, boolean succeeded);

    /**
     * 过程「健康检查」
     */
    AgentServiceJianKangJianChaOutBO jianKangJianCha(GromaWorldContext ctx, AgentfwEntity self,
            String timeChuo, String state);
}
