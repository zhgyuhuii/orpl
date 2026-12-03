package com.groma.models.computeqiaigoujianmoxing.service;

import com.groma.models.computeqiaigoujianmoxing.model.dto.JiaFaCeShiJiaFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.JiaFaCeShiJiaFaRespVO;
import java.lang.String;

/**
 * 场景「加法测试」业务编排服务接口
 */
public interface IJiaFaCeShiSceneService {
    JiaFaCeShiJiaFaRespVO jiaFa(String sessionId, JiaFaCeShiJiaFaReqDTO req);
}
