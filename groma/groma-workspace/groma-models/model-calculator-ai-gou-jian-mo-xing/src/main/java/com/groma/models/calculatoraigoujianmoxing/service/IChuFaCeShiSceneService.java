package com.groma.models.calculatoraigoujianmoxing.service;

import com.groma.models.calculatoraigoujianmoxing.model.dto.ChuFaCeShiChuFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.ChuFaCeShiChuFaRespVO;
import java.lang.String;

/**
 * 场景「除法测试」业务编排服务接口
 */
public interface IChuFaCeShiSceneService {
    ChuFaCeShiChuFaRespVO chuFa(String sessionId, ChuFaCeShiChuFaReqDTO req);
}
