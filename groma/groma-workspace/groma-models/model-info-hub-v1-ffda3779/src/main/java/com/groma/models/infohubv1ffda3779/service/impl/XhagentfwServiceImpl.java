package com.groma.models.infohubv1ffda3779.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceCreateHuiHuaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceEndHuiHuaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceFaSongXiaoXiProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceJianKangJianChaProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceLieChuAvailableAgentProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceLieChuHuoYueHuiHuaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceResponseQuanXianQingQiuProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceZhongZhiCurrentXiaoXiProcessTask2;
import com.groma.models.infohubv1ffda3779.model.entity.AgentlbEntity;
import com.groma.models.infohubv1ffda3779.model.entity.SessionlbEntity;
import com.groma.models.infohubv1ffda3779.model.entity.XhagentfwEntity;
import com.groma.models.infohubv1ffda3779.service.IXhagentfwService;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 讯汇agent服务 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class XhagentfwServiceImpl implements IXhagentfwService {
    @Override
    public GromaProcessTask fetchHuiHuaXiangQing(GromaWorldContext ctx, XhagentfwEntity self,
            String huiHuaId, String createTime, String gongZuoPath, String agentName,
            String shangCiHuoYueTime) {
        // @GromaUserCode-START ["0i7PLLDz05UpuFXNTNO"]
        // 过程「获取会话详情」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["0i7PLLDz05UpuFXNTNO"]

        GromaProcessTask task = new InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask(ctx, self, huiHuaId, createTime, gongZuoPath, agentName, shangCiHuoYueTime);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean responseQuanXianQingQiu(GromaWorldContext ctx, XhagentfwEntity self,
            String huiHuaId, String qingQiuId, String originalYin, String jueDing, boolean result) {
        // @GromaUserCode-START ["4HaTt0uMb22kCqmWbX3"]
        // 过程「响应权限请求」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["4HaTt0uMb22kCqmWbX3"]

        return new InfoHubAgentServiceResponseQuanXianQingQiuProcessTask(ctx, self, huiHuaId, qingQiuId, originalYin, jueDing, result).startTopLevel();
    }

    @Override
    public GromaProcessTask lieChuHuoYueHuiHua(GromaWorldContext ctx, XhagentfwEntity self,
            List<SessionlbEntity> sessionList) {
        // @GromaUserCode-START ["BCLFNaJE4L7nMojsZXr"]
        // 过程「列出活跃会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["BCLFNaJE4L7nMojsZXr"]

        GromaProcessTask task = new InfoHubAgentServiceLieChuHuoYueHuiHuaProcessTask(ctx, self, sessionList);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean createHuiHua(GromaWorldContext ctx, XhagentfwEntity self, String agentName,
            String gongZuoPath, String sessionId, String state, String timeChuo) {
        // @GromaUserCode-START ["QXZ1EWiH1Xamwgh1hEA"]
        // 过程「创建会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["QXZ1EWiH1Xamwgh1hEA"]

        return new InfoHubAgentServiceCreateHuiHuaProcessTask(ctx, self, agentName, gongZuoPath, sessionId, state, timeChuo).startTopLevel();
    }

    @Override
    public boolean zhongZhiCurrentXiaoXi(GromaWorldContext ctx, XhagentfwEntity self,
            String huiHuaId, boolean succeeded) {
        // @GromaUserCode-START ["VfsS67OpTZqqqvik1yP"]
        // 过程「中止当前消息」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["VfsS67OpTZqqqvik1yP"]

        return new InfoHubAgentServiceZhongZhiCurrentXiaoXiProcessTask2(ctx, self, huiHuaId, succeeded).startTopLevel();
    }

    @Override
    public boolean endHuiHua(GromaWorldContext ctx, XhagentfwEntity self, String huiHuaId) {
        // @GromaUserCode-START ["nnaBLCjBhB00ixxnWVT"]
        // 过程「结束会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["nnaBLCjBhB00ixxnWVT"]

        return new InfoHubAgentServiceEndHuiHuaProcessTask(ctx, self, huiHuaId).startTopLevel();
    }

    @Override
    public boolean lieChuAvailableAgent(GromaWorldContext ctx, XhagentfwEntity self,
            List<AgentlbEntity> agentList) {
        // @GromaUserCode-START ["pupDfGYUz1cVAGwR98y"]
        // 过程「列出可用agent」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["pupDfGYUz1cVAGwR98y"]

        return new InfoHubAgentServiceLieChuAvailableAgentProcessTask2(ctx, self, agentList).startTopLevel();
    }

    @Override
    public boolean jianKangJianCha(GromaWorldContext ctx, XhagentfwEntity self, String timeChuo,
            String state, String state2) {
        // @GromaUserCode-START ["ttwm5mPpqtRbggbO12j"]
        // 过程「健康检查」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["ttwm5mPpqtRbggbO12j"]

        return new InfoHubAgentServiceJianKangJianChaProcessTask2(ctx, self, timeChuo, state, state2).startTopLevel();
    }

    @Override
    public GromaProcessTask faSongXiaoXi(GromaWorldContext ctx, XhagentfwEntity self,
            String qingQiuWenZi, String huiHuaId, String gongJuMiaoShu, String shuJuType,
            boolean error, String qingQiuId, String content, long batchNo, String stopOriginalYin,
            String gongJuShiYongId, String gongJuShuRu, String gongJu) {
        // @GromaUserCode-START ["wFrF49J9jH9mlSxAZAL"]
        // 过程「发送消息」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["wFrF49J9jH9mlSxAZAL"]

        GromaProcessTask task = new InfoHubAgentServiceFaSongXiaoXiProcessTask2(ctx, self, qingQiuWenZi, huiHuaId, gongJuMiaoShu, shuJuType, error, qingQiuId, content, batchNo, stopOriginalYin, gongJuShiYongId, gongJuShuRu, gongJu);
        ctx.launch(task);
        return task;
    }
}
