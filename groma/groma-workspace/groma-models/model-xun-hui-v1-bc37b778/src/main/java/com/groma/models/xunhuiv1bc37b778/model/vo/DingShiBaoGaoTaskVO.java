package com.groma.models.xunhuiv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：定时报告任务）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "定时报告任务"
)
public record DingShiBaoGaoTaskVO(String instanceId, boolean alive, String dingShiBaoGaoTaskId,
        String taskName, String suoShuZhuanTi, String executeRiQi, String executeTime,
        String buChongYaoQiu, String jieShouFanWei, String createRen, long shangCiExecuteRiQi,
        String qiYongState, String suoShuZhuanTiId) {
}
