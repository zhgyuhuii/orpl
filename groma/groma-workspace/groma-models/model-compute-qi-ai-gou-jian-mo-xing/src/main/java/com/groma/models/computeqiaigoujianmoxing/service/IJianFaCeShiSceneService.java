package com.groma.models.computeqiaigoujianmoxing.service;

import com.groma.models.computeqiaigoujianmoxing.model.dto.JianFaCeShiJianFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.JianFaCeShiJianFaRespVO;
import java.lang.String;

/**
 * 场景「减法测试」业务编排服务接口
 */
public interface IJianFaCeShiSceneService {
    JianFaCeShiJianFaRespVO jianFa(String sessionId, JianFaCeShiJianFaReqDTO req);
}
