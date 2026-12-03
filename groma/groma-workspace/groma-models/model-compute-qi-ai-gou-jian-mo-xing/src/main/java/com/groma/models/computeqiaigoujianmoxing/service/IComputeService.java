package com.groma.models.computeqiaigoujianmoxing.service;

import com.groma.base.engine.GromaWorldContext;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiChengFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiChuFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiJiaFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.bo.ComputeQiJianFaOutBO;
import com.groma.models.computeqiaigoujianmoxing.model.entity.ComputeEntity;

/**
 * 计算器 业务过程服务接口
 */
public interface IComputeService {
    /**
     * 过程「减法」
     */
    ComputeQiJianFaOutBO jianFa(GromaWorldContext ctx, ComputeEntity self, double shuA, double shuB,
            double result);

    /**
     * 过程「加法」
     */
    ComputeQiJiaFaOutBO jiaFa(GromaWorldContext ctx, ComputeEntity self, double shuA, double shuB,
            double result);

    /**
     * 过程「除法」
     */
    ComputeQiChuFaOutBO chuFa(GromaWorldContext ctx, ComputeEntity self, double shuA, double shuB,
            double result);

    /**
     * 过程「乘法」
     */
    ComputeQiChengFaOutBO chengFa(GromaWorldContext ctx, ComputeEntity self, double shuA,
            double shuB, double result);
}
