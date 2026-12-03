package com.groma.models.computeqiaigoujianmoxing.service;

import com.groma.models.computeqiaigoujianmoxing.model.dto.ComputeQiZongHeCeShiChengFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.dto.ComputeQiZongHeCeShiChuFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.dto.ComputeQiZongHeCeShiJianFaReqDTO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ComputeQiZongHeCeShiChengFaRespVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ComputeQiZongHeCeShiChuFaRespVO;
import com.groma.models.computeqiaigoujianmoxing.model.vo.ComputeQiZongHeCeShiJianFaRespVO;
import java.lang.String;

/**
 * 场景「计算器综合测试」业务编排服务接口
 */
public interface IComputeQiZongHeCeShiSceneService {
    ComputeQiZongHeCeShiJianFaRespVO jianFa(String sessionId, ComputeQiZongHeCeShiJianFaReqDTO req);

    ComputeQiZongHeCeShiChengFaRespVO chengFa(String sessionId,
            ComputeQiZongHeCeShiChengFaReqDTO req);

    ComputeQiZongHeCeShiChuFaRespVO chuFa(String sessionId, ComputeQiZongHeCeShiChuFaReqDTO req);
}
