package com.groma.models.smartplanningapplication.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.engine.process.AgentServiceFaSongXiaoXiProcessTask;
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
import com.groma.models.smartplanningapplication.service.IAgentfwService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * agent服务 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class AgentfwServiceImpl implements IAgentfwService {
    @Override
    public boolean endHuiHua(GromaWorldContext ctx, AgentfwEntity self, String huiHuaId) {
        // @GromaUserCode-START ["GLP6T2qCmkI1SGEAIyd"]
        // 过程「结束会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["GLP6T2qCmkI1SGEAIyd"]

        return true;
    }

    @Override
    public AgentServiceLieChuHuoYueHuiHuaOutBO lieChuHuoYueHuiHua(GromaWorldContext ctx,
            AgentfwEntity self, List<SessionlbEntity> sessionList) {
        // @GromaUserCode-START ["JQk3dCcQqbbCbtFG74s"]
        // 过程「列出活跃会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["JQk3dCcQqbbCbtFG74s"]

        return new AgentServiceLieChuHuoYueHuiHuaOutBO(true, sessionList);
    }

    @Override
    public AgentServiceLieChuAvailableAgentOutBO lieChuAvailableAgent(GromaWorldContext ctx,
            AgentfwEntity self, List<AgentlbEntity> agentList) {
        // @GromaUserCode-START ["QJsYCzHU5eiWKjxYiqr"]
        // 过程「列出可用agent」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["QJsYCzHU5eiWKjxYiqr"]

        return new AgentServiceLieChuAvailableAgentOutBO(true, agentList);
    }

    @Override
    public AgentServiceCreateHuiHuaOutBO createHuiHua(GromaWorldContext ctx, AgentfwEntity self,
            String agentName, String sessionId, String gongZuoPath, String state, String timeChuo) {
        // @GromaUserCode-START ["U5LBQc1EkEarJ9G0Ax1"]
        // 过程「创建会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["U5LBQc1EkEarJ9G0Ax1"]

        return new AgentServiceCreateHuiHuaOutBO(true, sessionId, state, timeChuo);
    }

    @Override
    public AgentServiceFetchHuiHuaXiangQingOutBO fetchHuiHuaXiangQing(GromaWorldContext ctx,
            AgentfwEntity self, String huiHuaId, String gongZuoPath, String shangCiHuoYueTime,
            String agentName, String createTime) {
        // @GromaUserCode-START ["UWZHPC5VngSnMdV3mRz"]
        // 过程「获取会话详情」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["UWZHPC5VngSnMdV3mRz"]

        return new AgentServiceFetchHuiHuaXiangQingOutBO(true, gongZuoPath, shangCiHuoYueTime, agentName, createTime);
    }

    @Override
    public AgentServiceResponseQuanXianQingQiuOutBO responseQuanXianQingQiu(GromaWorldContext ctx,
            AgentfwEntity self, String huiHuaId, String jueDing, String qingQiuId,
            String originalYin, boolean result) {
        // @GromaUserCode-START ["VQqMpq3XBQ6jtkxZR47"]
        // 过程「响应权限请求」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["VQqMpq3XBQ6jtkxZR47"]

        return new AgentServiceResponseQuanXianQingQiuOutBO(true, result);
    }

    @Override
    public GromaProcessTask faSongXiaoXi(GromaWorldContext ctx, AgentfwEntity self,
            String qingQiuWenZi, String shuJuType, String gongJuShuRu, String huiHuaId,
            String qingQiuId, String gongJuMiaoShu, String stopOriginalYin, long batchNo,
            String content, String gongJu, String gongJuShiYongId, boolean error) {
        // @GromaUserCode-START ["ZeCj00JtrYEsei04BFW"]
        // 过程「发送消息」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["ZeCj00JtrYEsei04BFW"]

        GromaProcessTask task = new AgentServiceFaSongXiaoXiProcessTask(ctx, self, qingQiuWenZi, shuJuType, gongJuShuRu, huiHuaId, qingQiuId, gongJuMiaoShu, stopOriginalYin, batchNo, content, gongJu, gongJuShiYongId, error);
        ctx.launch(task);
        return task;
    }

    @Override
    public AgentServiceZhongZhiCurrentXiaoXiOutBO zhongZhiCurrentXiaoXi(GromaWorldContext ctx,
            AgentfwEntity self, String huiHuaId, boolean succeeded) {
        // @GromaUserCode-START ["ngFBq8qkGGHEivVx96u"]
        // 过程「中止当前消息」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["ngFBq8qkGGHEivVx96u"]

        return new AgentServiceZhongZhiCurrentXiaoXiOutBO(true, succeeded);
    }

    @Override
    public AgentServiceJianKangJianChaOutBO jianKangJianCha(GromaWorldContext ctx,
            AgentfwEntity self, String timeChuo, String state) {
        // @GromaUserCode-START ["ubmhhAoQVtHwWA4gM1h"]
        // 过程「健康检查」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["ubmhhAoQVtHwWA4gM1h"]

        return new AgentServiceJianKangJianChaOutBO(true, timeChuo, state);
    }
}
