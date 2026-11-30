package com.groma.models.xunhuiv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：报告模板配置）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "报告模板配置"
)
public record BaoGaoMoBanPeiZhiVO(String instanceId, boolean alive, String jieDianId,
        String fuJieDianId, String name, String suoShuZhuanTiId, long shunXu, String type,
        String lieDingYi, String generateYaoQiu, String cengJi, String bianMa, String shuoMing,
        String generateFangShi, String shuJuLaiYuan, String suoShuZhuanTi) {
}
