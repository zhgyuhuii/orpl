package com.groma.models.infohubv1ffda3779.service.impl;

import com.groma.base.engine.GromaProcessTask;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceCreateHuiHuaProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceEndHuiHuaProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceFaSongXiaoXiProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceJianKangJianChaProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceLieChuAvailableAgentProcessTask;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceLieChuHuoYueHuiHuaProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceResponseQuanXianQingQiuProcessTask2;
import com.groma.models.infohubv1ffda3779.engine.process.InfoHubAgentServiceZhongZhiCurrentXiaoXiProcessTask;
import com.groma.models.infohubv1ffda3779.model.entity.Agentlb2Entity;
import com.groma.models.infohubv1ffda3779.model.entity.Sessionlb2Entity;
import com.groma.models.infohubv1ffda3779.model.entity.Xhagentfw2Entity;
import com.groma.models.infohubv1ffda3779.service.IXhagentfw2Service;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 讯汇agent服务 领域服务实现：方法体由方圆模型编译生成，@GromaUserCode 保护区内的二次开发代码在重生成时无损保留
 */
@Service
public class Xhagentfw2ServiceImpl implements IXhagentfw2Service {
    @Override
    public boolean zhongZhiCurrentXiaoXi(GromaWorldContext ctx, Xhagentfw2Entity self,
            String huiHuaId, boolean succeeded) {
        // @GromaUserCode-START ["0nBwKG8O24twmOZv4rH"]
        // 过程「中止当前消息」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["0nBwKG8O24twmOZv4rH"]

        return new InfoHubAgentServiceZhongZhiCurrentXiaoXiProcessTask(ctx, self, huiHuaId, succeeded).startTopLevel();
    }

    @Override
    public boolean jianKangJianCha(GromaWorldContext ctx, Xhagentfw2Entity self, String timeChuo,
            String state, String state2) {
        // @GromaUserCode-START ["AzgtjxBmCpnpDITuPMy"]
        // 过程「健康检查」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["AzgtjxBmCpnpDITuPMy"]

        return new InfoHubAgentServiceJianKangJianChaProcessTask(ctx, self, timeChuo, state, state2).startTopLevel();
    }

    @Override
    public boolean lieChuAvailableAgent(GromaWorldContext ctx, Xhagentfw2Entity self,
            List<Agentlb2Entity> agentList) {
        // @GromaUserCode-START ["E71Irx528Ioqu9boTTG"]
        // 过程「列出可用agent」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["E71Irx528Ioqu9boTTG"]

        return new InfoHubAgentServiceLieChuAvailableAgentProcessTask(ctx, self, agentList).startTopLevel();
    }

    @Override
    public boolean createHuiHua(GromaWorldContext ctx, Xhagentfw2Entity self, String agentName,
            String gongZuoPath, String sessionId, String state, String timeChuo) {
        // @GromaUserCode-START ["Qh4KzNCU3iZgEbZQG6p"]
        // 过程「创建会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["Qh4KzNCU3iZgEbZQG6p"]

        return new InfoHubAgentServiceCreateHuiHuaProcessTask2(ctx, self, agentName, gongZuoPath, sessionId, state, timeChuo).startTopLevel();
    }

    @Override
    public boolean responseQuanXianQingQiu(GromaWorldContext ctx, Xhagentfw2Entity self,
            String huiHuaId, String qingQiuId, String originalYin, String jueDing, boolean result) {
        // @GromaUserCode-START ["VRI8LuKclLkz5wsmKka"]
        // 过程「响应权限请求」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["VRI8LuKclLkz5wsmKka"]

        return new InfoHubAgentServiceResponseQuanXianQingQiuProcessTask2(ctx, self, huiHuaId, qingQiuId, originalYin, jueDing, result).startTopLevel();
    }

    @Override
    public GromaProcessTask faSongXiaoXi(GromaWorldContext ctx, Xhagentfw2Entity self,
            String qingQiuWenZi, String huiHuaId, String gongJuMiaoShu, String shuJuType,
            boolean error, String qingQiuId, String content, long batchNo, String stopOriginalYin,
            String gongJuShiYongId, String gongJuShuRu, String gongJu) {
        // @GromaUserCode-START ["bWzvL4FCsCHoM1uPSvF"]
        // 过程「发送消息」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["bWzvL4FCsCHoM1uPSvF"]

        GromaProcessTask task = new InfoHubAgentServiceFaSongXiaoXiProcessTask(ctx, self, qingQiuWenZi, huiHuaId, gongJuMiaoShu, shuJuType, error, qingQiuId, content, batchNo, stopOriginalYin, gongJuShiYongId, gongJuShuRu, gongJu);
        ctx.launch(task);
        return task;
    }

    @Override
    public GromaProcessTask fetchHuiHuaXiangQing(GromaWorldContext ctx, Xhagentfw2Entity self,
            String huiHuaId, String createTime, String gongZuoPath, String agentName,
            String shangCiHuoYueTime) {
        // @GromaUserCode-START ["gBPVZldR074eRLxD61W"]
        // 过程「获取会话详情」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["gBPVZldR074eRLxD61W"]

        GromaProcessTask task = new InfoHubAgentServiceFetchHuiHuaXiangQingProcessTask2(ctx, self, huiHuaId, createTime, gongZuoPath, agentName, shangCiHuoYueTime);
        ctx.launch(task);
        return task;
    }

    @Override
    public GromaProcessTask lieChuHuoYueHuiHua(GromaWorldContext ctx, Xhagentfw2Entity self,
            List<Sessionlb2Entity> sessionList) {
        // @GromaUserCode-START ["i1MYyx6mcDo1y6VAQJS"]
        // 过程「列出活跃会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["i1MYyx6mcDo1y6VAQJS"]

        GromaProcessTask task = new InfoHubAgentServiceLieChuHuoYueHuiHuaProcessTask2(ctx, self, sessionList);
        ctx.launch(task);
        return task;
    }

    @Override
    public boolean endHuiHua(GromaWorldContext ctx, Xhagentfw2Entity self, String huiHuaId) {
        // @GromaUserCode-START ["s3LpgyQo3WWIgNGqriq"]
        // 过程「结束会话」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["s3LpgyQo3WWIgNGqriq"]

        return new InfoHubAgentServiceEndHuiHuaProcessTask2(ctx, self, huiHuaId).startTopLevel();
    }
}
