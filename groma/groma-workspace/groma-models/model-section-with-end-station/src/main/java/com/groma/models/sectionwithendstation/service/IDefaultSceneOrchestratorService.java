package com.groma.models.sectionwithendstation.service;

import com.groma.models.sectionwithendstation.model.vo.DefaultSectionWithEndStationRespVO;
import com.groma.models.sectionwithendstation.model.vo.DefaultSuanZiProcedureRespVO;
import java.lang.String;

/**
 * 场景「默认场景」业务编排服务接口
 */
public interface IDefaultSceneOrchestratorService {
    DefaultSectionWithEndStationRespVO sectionWithEndStation(String sessionId);

    DefaultSuanZiProcedureRespVO suanZiProcedure(String sessionId);
}
