package com.groma.models.timeyouguannoguan.service;

import com.groma.models.timeyouguannoguan.model.vo.DefaultSuanZiProcedureRespVO;
import com.groma.models.timeyouguannoguan.model.vo.DefaultTimeYouGuanProcedureRespVO;
import java.lang.String;

/**
 * 场景「默认场景」业务编排服务接口
 */
public interface IDefaultSceneOrchestratorService {
    DefaultTimeYouGuanProcedureRespVO timeYouGuanProcedure(String sessionId);

    DefaultSuanZiProcedureRespVO suanZiProcedure(String sessionId);
}
