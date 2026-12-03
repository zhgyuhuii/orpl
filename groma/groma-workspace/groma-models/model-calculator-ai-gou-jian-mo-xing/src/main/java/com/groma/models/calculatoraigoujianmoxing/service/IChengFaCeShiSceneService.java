package com.groma.models.calculatoraigoujianmoxing.service;

import com.groma.models.calculatoraigoujianmoxing.model.dto.ChengFaCeShiChengFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.ChengFaCeShiChengFaRespVO;
import java.lang.String;

/**
 * 场景「乘法测试」业务编排服务接口
 */
public interface IChengFaCeShiSceneService {
    ChengFaCeShiChengFaRespVO chengFa(String sessionId, ChengFaCeShiChengFaReqDTO req);
}
