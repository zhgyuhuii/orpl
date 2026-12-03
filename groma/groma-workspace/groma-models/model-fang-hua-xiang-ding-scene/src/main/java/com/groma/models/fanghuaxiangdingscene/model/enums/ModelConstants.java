package com.groma.models.fanghuaxiangdingscene.model.enums;

import com.groma.base.common.annotation.GromaMeta;
import java.lang.String;

/**
 * 模型全局定值常量池（消除魔法值；每个常量保留方圆原名）
 */
public final class ModelConstants {
    /**
     * 定值（方圆原名：列表标识）
     */
    @GromaMeta(
            id = "6b12adef64ec40279e37b317e660c273",
            zhName = "列表标识",
            kind = "CONSTANT"
    )
    public static final long LIST_IDENTIFIER = 0L;

    /**
     * 定值（方圆原名：生成状态）
     */
    @GromaMeta(
            id = "NX29VQNTHJtRKKuQhmJ",
            zhName = "生成状态",
            kind = "CONSTANT"
    )
    public static final String GENERATE_STATE = "streaming";

    /**
     * 定值（方圆原名：评分标准）
     */
    @GromaMeta(
            id = "be0b74c27a074bcc9ade80f12614bf31",
            zhName = "评分标准",
            kind = "CONSTANT"
    )
    public static final String PING_MINUTE_BIAO_ZHUN = "";

    /**
     * 定值（方圆原名：完成状态）
     */
    @GromaMeta(
            id = "fmDXV4oP3H5wsmgaevy",
            zhName = "完成状态",
            kind = "CONSTANT"
    )
    public static final String WAN_CHENG_STATE = "completed";

    /**
     * 定值（方圆原名：会话初始状态）
     */
    @GromaMeta(
            id = "vkLV3bTmgUSofTZWlO1",
            zhName = "会话初始状态",
            kind = "CONSTANT"
    )
    public static final String HUI_HUA_CHU_SHI_STATE = "pending";

    private ModelConstants() {
    }
}
