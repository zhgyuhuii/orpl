package com.groma.models.smartplanningapplication.service.impl;

import com.groma.base.engine.BuiltinTools;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.smartplanningapplication.model.bo.SessionRecordManagerCreateSessionRecordOutBO;
import com.groma.models.smartplanningapplication.model.bo.SessionRecordManagerGenerateHuiHuaShuJuOutBO;
import com.groma.models.smartplanningapplication.model.bo.SessionRecordManagerJinRuHuiHuaGenerateStateOutBO;
import com.groma.models.smartplanningapplication.model.bo.SessionRecordManagerUpdateHuiHuaProcedureContentOutBO;
import com.groma.models.smartplanningapplication.model.bo.SessionRecordManagerWanChengSessionRecordOutBO;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;
import com.groma.models.smartplanningapplication.model.entity.SessionRecordManagerEntity;
import com.groma.models.smartplanningapplication.service.ISessionRecordManagerService;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 会话记录管理 业务过程服务实现：瞬时过程直接内联原生业务逻辑，@GromaUserCode 保护区重生成时无损保留
 */
@Service
public class SessionRecordManagerServiceImpl implements ISessionRecordManagerService {
    @Override
    public SessionRecordManagerJinRuHuiHuaGenerateStateOutBO jinRuHuiHuaGenerateState(
            GromaWorldContext ctx, SessionRecordManagerEntity self,
            SessionRecordEntity currentSessionRecord) {
        // @GromaUserCode-START ["1c4a8f0fdc0d45d3830022092e4894f7"]
        // 过程「进入会话生成状态」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["1c4a8f0fdc0d45d3830022092e4894f7"]

        String __out0 = null;
         {
            // 赋值（assignment.assign） a = 生成状态; 写出: b → 当前会话记录.会话状态;
            String v0 = "streaming";
            String r = v0;
            __out0 = r;
            currentSessionRecord.setHuiHuaState(r, ctx);
        }
        return new SessionRecordManagerJinRuHuiHuaGenerateStateOutBO(true, currentSessionRecord);
    }

    @Override
    public SessionRecordManagerUpdateHuiHuaProcedureContentOutBO updateHuiHuaProcedureContent(
            GromaWorldContext ctx, SessionRecordManagerEntity self,
            SessionRecordEntity currentSessionRecord, String generateProcedureContent) {
        // @GromaUserCode-START ["1519c5a6cbe7440fb8d85d351506fec5"]
        // 过程「更新会话过程内容」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["1519c5a6cbe7440fb8d85d351506fec5"]

        String __out0 = null;
         {
            // 赋值（assignment.assign） a = 生成过程内容; 写出: b → 当前会话记录.生成过程内容;
            String v0 = generateProcedureContent;
            String r = v0;
            __out0 = r;
            currentSessionRecord.setGenerateProcedureContent(r, ctx);
        }
        return new SessionRecordManagerUpdateHuiHuaProcedureContentOutBO(true, currentSessionRecord);
    }

    @Override
    public SessionRecordManagerWanChengSessionRecordOutBO wanChengSessionRecord(
            GromaWorldContext ctx, SessionRecordManagerEntity self,
            SessionRecordEntity currentSessionRecord, String generateResultContent) {
        // @GromaUserCode-START ["b78c46f2cc964d1ebcfcf4ba9d25f8af"]
        // 过程「完成会话记录」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["b78c46f2cc964d1ebcfcf4ba9d25f8af"]

        String __out0 = null;
        String __out1 = null;
         {
            // 赋值（assignment.assign） a = 生成结果内容; 写出: b → 当前会话记录.生成结果内容;
            String v0 = generateResultContent;
            String r = v0;
            __out0 = r;
            currentSessionRecord.setGenerateResultContent(r, ctx);
        }
         {
            // 赋值（assignment.assign） a = 完成状态; 写出: b → 当前会话记录.会话状态;
            String v0 = "completed";
            String r = v0;
            __out1 = r;
            currentSessionRecord.setHuiHuaState(r, ctx);
        }
        return new SessionRecordManagerWanChengSessionRecordOutBO(true, currentSessionRecord);
    }

    @Override
    public SessionRecordManagerCreateSessionRecordOutBO createSessionRecord(GromaWorldContext ctx,
            SessionRecordManagerEntity self, String wenTi,
            SessionRecordEntity currentSessionRecord) {
        // @GromaUserCode-START ["97168cec377e44a09bb3a13402c8e441"]
        // 过程「创建会话记录」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["97168cec377e44a09bb3a13402c8e441"]

        Object __out1 = null;
        String __out2 = null;
        String __out3 = null;
        if (!this.createYiGeSessionRecord(ctx, self)) {
            return new com.groma.models.smartplanningapplication.model.bo.SessionRecordManagerCreateSessionRecordOutBO(false, null);
        }
        // 生成：当前会话记录
        currentSessionRecord = ctx.spawn(new SessionRecordEntity(ctx.nextInstanceId("SessionRecord")));
         {
            // 获取唯一标识（other.getPkCode） 写出: 唯一标识 → 当前会话记录.会话标识;
            String r = ctx.nextInstanceId("uuid");
            __out1 = r;
            currentSessionRecord.setHuiHuaIdentifier(r, ctx);
        }
         {
            // 赋值（assignment.assign） a = 问题; 写出: b → 当前会话记录.提交内容;
            String v0 = wenTi;
            String r = v0;
            __out2 = r;
            currentSessionRecord.setTiJiaoContent(r, ctx);
        }
         {
            // 赋值（assignment.assign） a = 会话初始状态; 写出: b → 当前会话记录.会话状态;
            String v0 = "pending";
            String r = v0;
            __out3 = r;
            currentSessionRecord.setHuiHuaState(r, ctx);
        }
         {
            // 尾部增加元素（innerCollectionArray.addTail） 元素 = 当前会话记录;
            SessionRecordEntity v0 = currentSessionRecord;
            BuiltinTools.addTail(self.getSessionRecordList(), v0);
        }
        return new SessionRecordManagerCreateSessionRecordOutBO(true, currentSessionRecord);
    }

    @Override
    public boolean createYiGeSessionRecord(GromaWorldContext ctx, SessionRecordManagerEntity self) {
        // @GromaUserCode-START ["5f20d7e186a1495ba9e88b22798a60bb"]
        // 过程「创建一个会话记录」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["5f20d7e186a1495ba9e88b22798a60bb"]

        return true;
    }

    @Override
    public SessionRecordManagerGenerateHuiHuaShuJuOutBO generateHuiHuaShuJu(GromaWorldContext ctx,
            SessionRecordManagerEntity self, List<SessionRecordEntity> sessionRecordList,
            String huiHuaShuJu) {
        // @GromaUserCode-START ["b2ebdc49f50d405c9f7eb7fabc64425a"]
        // 过程「生成会话数据」的二次开发保护区：在此编写的代码在模型重新生成源码时自动无损保留
        // @GromaUserCode-END ["b2ebdc49f50d405c9f7eb7fabc64425a"]

        if (sessionRecordList == null) {
            return new SessionRecordManagerGenerateHuiHuaShuJuOutBO(false, "");
        }
        // --- 编译转译自画布过程代码 (原始行数: 1) ---
        self.setHuiHuaShuJu(com.groma.base.engine.BuiltinTools.itemsToNJson(self.getSessionRecordList()), ctx);
        return new SessionRecordManagerGenerateHuiHuaShuJuOutBO(true, huiHuaShuJu);
    }
}
