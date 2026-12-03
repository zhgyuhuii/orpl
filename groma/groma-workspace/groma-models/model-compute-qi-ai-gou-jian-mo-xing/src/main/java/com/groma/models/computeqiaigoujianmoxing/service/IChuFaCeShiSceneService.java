package com.groma.models.computeqiaigoujianmoxing.service;

import com.groma.models.computeqiaigoujianmoxing.model.dto.ChuFaCeShiChuFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ChuFaCeShiChuFaRespVO;
import java.lang.String;

/**
 * 场景「除法测试」业务编排服务接口
 */
public interface IChuFaCeShiSceneService {
    ChuFaCeShiChuFaRespVO chuFa(String sessionId, ChuFaCeShiChuFaReqDTO req);
}
