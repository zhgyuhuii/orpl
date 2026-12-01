package com.groma.models.infohubv1bc37b778.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1bc37b778.engine.process.AgentServiceCreateHuiHuaProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.AgentServiceEndHuiHuaProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.AgentServiceFaSongXiaoXiProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.AgentServiceFetchHuiHuaXiangQingProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.AgentServiceJianKangJianChaProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.AgentServiceLieChuAvailableAgentProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.AgentServiceLieChuHuoYueHuiHuaProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.AgentServiceResponseQuanXianQingQiuProcessTask;
import com.groma.models.infohubv1bc37b778.engine.process.AgentServiceZhongZhiCurrentXiaoXiProcessTask;
import com.groma.models.infohubv1bc37b778.model.entity.AgentfwEntity;
import com.groma.models.infohubv1bc37b778.model.entity.Agentlb3Entity;
import com.groma.models.infohubv1bc37b778.model.entity.Sessionlb3Entity;
import com.groma.models.infohubv1bc37b778.service.IAgentfwService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * agent服务 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class AgentfwServiceImpl implements IAgentfwService {
    @Override
    public boolean endHuiHua(GromaWorldContext ctx, AgentfwEntity self, String huiHuaId) {
        // @GromaUserCode-START ["GLP6T2qCmkI1SGEAIyd"]
        // 过程「结束会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["GLP6T2qCmkI1SGEAIyd"]

        return new AgentServiceEndHuiHuaProcessTask(ctx, self, huiHuaId).startTopLevel();
    }

    @Override
    public boolean lieChuHuoYueHuiHua(GromaWorldContext ctx, AgentfwEntity self,
            List<Sessionlb3Entity> sessionList) {
        // @GromaUserCode-START ["JQk3dCcQqbbCbtFG74s"]
        // 过程「列出活跃会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["JQk3dCcQqbbCbtFG74s"]

        return new AgentServiceLieChuHuoYueHuiHuaProcessTask(ctx, self, sessionList).startTopLevel();
    }

    @Override
    public boolean lieChuAvailableAgent(GromaWorldContext ctx, AgentfwEntity self,
            List<Agentlb3Entity> agentList) {
        // @GromaUserCode-START ["QJsYCzHU5eiWKjxYiqr"]
        // 过程「列出可用agent」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["QJsYCzHU5eiWKjxYiqr"]

        return new AgentServiceLieChuAvailableAgentProcessTask(ctx, self, agentList).startTopLevel();
    }

    @Override
    public boolean createHuiHua(GromaWorldContext ctx, AgentfwEntity self, String agentName,
            String sessionId, String gongZuoPath, String state, String timeChuo) {
        // @GromaUserCode-START ["U5LBQc1EkEarJ9G0Ax1"]
        // 过程「创建会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["U5LBQc1EkEarJ9G0Ax1"]

        return new AgentServiceCreateHuiHuaProcessTask(ctx, self, agentName, sessionId, gongZuoPath, state, timeChuo).startTopLevel();
    }

    @Override
    public boolean fetchHuiHuaXiangQing(GromaWorldContext ctx, AgentfwEntity self, String huiHuaId,
            String gongZuoPath, String shangCiHuoYueTime, String agentName, String createTime) {
        // @GromaUserCode-START ["UWZHPC5VngSnMdV3mRz"]
        // 过程「获取会话详情」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["UWZHPC5VngSnMdV3mRz"]

        return new AgentServiceFetchHuiHuaXiangQingProcessTask(ctx, self, huiHuaId, gongZuoPath, shangCiHuoYueTime, agentName, createTime).startTopLevel();
    }

    @Override
    public boolean responseQuanXianQingQiu(GromaWorldContext ctx, AgentfwEntity self,
            String huiHuaId, String jueDing, String qingQiuId, String originalYin, boolean result) {
        // @GromaUserCode-START ["VQqMpq3XBQ6jtkxZR47"]
        // 过程「响应权限请求」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["VQqMpq3XBQ6jtkxZR47"]

        return new AgentServiceResponseQuanXianQingQiuProcessTask(ctx, self, huiHuaId, jueDing, qingQiuId, originalYin, result).startTopLevel();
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
    public boolean zhongZhiCurrentXiaoXi(GromaWorldContext ctx, AgentfwEntity self, String huiHuaId,
            boolean succeeded) {
        // @GromaUserCode-START ["ngFBq8qkGGHEivVx96u"]
        // 过程「中止当前消息」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["ngFBq8qkGGHEivVx96u"]

        return new AgentServiceZhongZhiCurrentXiaoXiProcessTask(ctx, self, huiHuaId, succeeded).startTopLevel();
    }

    @Override
    public boolean jianKangJianCha(GromaWorldContext ctx, AgentfwEntity self, String timeChuo,
            String state) {
        // @GromaUserCode-START ["ubmhhAoQVtHwWA4gM1h"]
        // 过程「健康检查」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["ubmhhAoQVtHwWA4gM1h"]

        return new AgentServiceJianKangJianChaProcessTask(ctx, self, timeChuo, state).startTopLevel();
    }
}
