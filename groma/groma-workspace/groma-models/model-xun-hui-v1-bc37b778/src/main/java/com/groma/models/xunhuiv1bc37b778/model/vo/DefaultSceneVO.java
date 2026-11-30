package com.groma.models.xunhuiv1bc37b778.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.lang.String;
import java.util.List;

/**
 * 对外展示不可变视图 VO（方圆对象类型原名：默认场景）：对象关联一律扁平化为对端实例标识，杜绝 JSON 循环引用
 */
@Schema(
        title = "默认场景"
)
public record DefaultSceneVO(String instanceId, boolean alive, String baoGaoId,
        String zhiNengWenDaBaoGao1, String yongHuTiChuWenTi, String wenDaSiKaoContent,
        String zhuanTiName, String zhuanTiJianJie, List<String> zhuanTiList,
        String createDingShiBaoGaoTask, List<String> dingShiBaoGaoTaskList,
        List<String> reDianShiJianList, String createShiJianTuiSongGuiZe,
        List<String> shiJianTuiSongGuiZeList, List<String> meiRiBaoGaoListShuJu,
        String baoGaoXiangQingShuJu, String sessionRecordManager1, String siKaoProcedure,
        String currentHuiHuaId, String qingBaoTotalLan1, String reDianShiJianTuiSongCount,
        String benYueAlreadyGenerateBaoGaoShuCount, String jianKongZhuanTiCount,
        String benRiNewZengQingBaoCount, String zhuanTiPeiZhi1, String zhuanTiId,
        String xiuGaiZhuanTiId, String xiuGaiZhuanTiName, String xiuGaiZhuanTiYaoQiu,
        String moBanZhuanTiId, String zhuanTiXiangQing, List<String> baoGaoMoBanPeiZhiShuJu,
        String newZengBaoGaoMoBanPeiZhi, String xiuGaiMoBanZhuanTiId,
        String xiuGaiBaoGaoMoBanPeiZhi, String jieDianId, String moBanPeiZhiSuoShuZhuanTiId,
        List<String> baoGaoZhongXinList, List<String> reDianYuQingList,
        String baoGaoGeneratePeiZhi1, String shiJianId, String shiJianState, String taskId,
        String taskState, String taskXiangQingId, String dingShiBaoGaoTaskXiangQing,
        String guiZeXiangQingId, String shiJianTuiSongGuiZeXiangQing, String shanChuGuiZeId,
        String shanChuTaskId, String xiuGaiGuiZeId, String shiJianXiuGaiContent,
        String xiuGaiTaskId, String xiuGaiDingShiBaoGaoTask, String moBanGenerateYaoQiu,
        String aiXiuGaiPeiZhiZhuanTiId, String aiXiuGaiPeiZhiZhuanTiName,
        String aiXiuGaiPeiZhiMiaoShu, String aiHuiHuaId, String aiSiKaoProcedure,
        String aiWenDaResult, String aiSessionRecordManager, String qingBaoCaiJi1) {
}
