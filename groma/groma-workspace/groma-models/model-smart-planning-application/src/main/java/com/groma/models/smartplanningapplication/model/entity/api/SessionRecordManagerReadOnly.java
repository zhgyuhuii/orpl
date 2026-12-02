package com.groma.models.smartplanningapplication.model.entity.api;

import com.groma.models.smartplanningapplication.model.entity.SessionRecordEntity;
import java.lang.String;
import java.util.List;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取会话记录管理，编译期禁止误调写 Setter
 */
public interface SessionRecordManagerReadOnly {
    String getInstanceId();

    /**
     * 会话记录列表
     */
    List<SessionRecordEntity> getSessionRecordList();

    /**
     * 会话数据
     */
    String getHuiHuaShuJu();
}
