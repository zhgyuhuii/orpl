package com.groma.models.calculatoraigoujianmoxing.service;

import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiChengFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiChuFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiJiaFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.dto.CalculatorZongHeCeShiJianFaReqDTO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiChengFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiChuFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiJiaFaRespVO;
import com.groma.models.calculatoraigoujianmoxing.model.vo.CalculatorZongHeCeShiJianFaRespVO;
import java.lang.String;

/**
 * 场景「计算器综合测试」业务编排服务接口
 */
public interface ICalculatorZongHeCeShiSceneService {
    CalculatorZongHeCeShiJiaFaRespVO jiaFa(String sessionId, CalculatorZongHeCeShiJiaFaReqDTO req);

    CalculatorZongHeCeShiJianFaRespVO jianFa(String sessionId,
            CalculatorZongHeCeShiJianFaReqDTO req);

    CalculatorZongHeCeShiChengFaRespVO chengFa(String sessionId,
            CalculatorZongHeCeShiChengFaReqDTO req);

    CalculatorZongHeCeShiChuFaRespVO chuFa(String sessionId, CalculatorZongHeCeShiChuFaReqDTO req);
}
