package com.groma.models.infohubv1ffda3779.model.entity.api;

import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoGeneratePeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.BaoGaoMoBanPeiZhiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.DingShiBaoGaoTaskEntity;
import com.groma.models.infohubv1ffda3779.model.entity.QingBaoCaiJiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.QingBaoTotalLanEntity;
import com.groma.models.infohubv1ffda3779.model.entity.SessionRecordManagerEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ShiJianTuiSongGuiZeEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhiNengWenDaBaoGaoEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiEntity;
import com.groma.models.infohubv1ffda3779.model.entity.ZhuanTiPeiZhiEntity;
import java.lang.String;
import java.util.List;

/**
 * 只读输入视图契约（对应 R16 / R17 单向输入影响）：过程体内只能通过本接口读取默认场景，编译期禁止误调写 Setter
 */
public interface DefaultSceneReadOnly {
    String getInstanceId();

    /**
     * 报告ID
     */
    String getBaoGaoId();

    /**
     * 智能问答报告1
     */
    ZhiNengWenDaBaoGaoEntity getZhiNengWenDaBaoGao1();

    /**
     * 用户提出问题
     */
    String getYongHuTiChuWenTi();

    /**
     * 问答思考内容
     */
    String getWenDaSiKaoContent();

    /**
     * 专题名称
     */
    String getZhuanTiName();

    /**
     * 专题简介
     */
    String getZhuanTiJianJie();

    /**
     * 专题列表
     */
    List<ZhuanTiEntity> getZhuanTiList();

    /**
     * 创建定时报告任务
     */
    DingShiBaoGaoTaskEntity getCreateDingShiBaoGaoTask();

    /**
     * 定时报告任务列表
     */
    List<DingShiBaoGaoTaskEntity> getDingShiBaoGaoTaskList();

    /**
     * 热点事件列表
     */
    List<BaoGaoEntity> getReDianShiJianList();

    /**
     * 创建事件推送规则
     */
    ShiJianTuiSongGuiZeEntity getCreateShiJianTuiSongGuiZe();

    /**
     * 事件推送规则列表
     */
    List<ShiJianTuiSongGuiZeEntity> getShiJianTuiSongGuiZeList();

    /**
     * 每日报告列表数据
     */
    List<BaoGaoEntity> getMeiRiBaoGaoListShuJu();

    /**
     * 报告详情数据
     */
    BaoGaoEntity getBaoGaoXiangQingShuJu();

    /**
     * 会话记录管理1
     */
    SessionRecordManagerEntity getSessionRecordManager1();

    /**
     * 思考过程
     */
    String getSiKaoProcedure();

    /**
     * 当前会话ID
     */
    String getCurrentHuiHuaId();

    /**
     * 情报总览1
     */
    QingBaoTotalLanEntity getQingBaoTotalLan1();

    /**
     * 热点事件推送数量
     */
    String getReDianShiJianTuiSongCount();

    /**
     * 本月已生成报告书数量
     */
    String getBenYueAlreadyGenerateBaoGaoShuCount();

    /**
     * 监控专题数量
     */
    String getJianKongZhuanTiCount();

    /**
     * 本日新增情报数量
     */
    String getBenRiNewZengQingBaoCount();

    /**
     * 专题配置1
     */
    ZhuanTiPeiZhiEntity getZhuanTiPeiZhi1();

    /**
     * 专题ID
     */
    String getZhuanTiId();

    /**
     * 修改专题ID
     */
    String getXiuGaiZhuanTiId();

    /**
     * 修改专题名称
     */
    String getXiuGaiZhuanTiName();

    /**
     * 修改专题要求
     */
    String getXiuGaiZhuanTiYaoQiu();

    /**
     * 模板专题ID
     */
    String getMoBanZhuanTiId();

    /**
     * 专题详情
     */
    ZhuanTiEntity getZhuanTiXiangQing();

    /**
     * 报告模板配置数据
     */
    List<BaoGaoMoBanPeiZhiEntity> getBaoGaoMoBanPeiZhiShuJu();

    /**
     * 新增报告模板配置
     */
    BaoGaoMoBanPeiZhiEntity getNewZengBaoGaoMoBanPeiZhi();

    /**
     * 修改模板专题ID
     */
    String getXiuGaiMoBanZhuanTiId();

    /**
     * 修改报告模板配置
     */
    BaoGaoMoBanPeiZhiEntity getXiuGaiBaoGaoMoBanPeiZhi();

    /**
     * 节点ID
     */
    String getJieDianId();

    /**
     * 模板配置所属专题ID
     */
    String getMoBanPeiZhiSuoShuZhuanTiId();

    /**
     * 报告中心列表
     */
    List<BaoGaoEntity> getBaoGaoZhongXinList();

    /**
     * 热点舆情列表
     */
    List<BaoGaoEntity> getReDianYuQingList();

    /**
     * 报告生成配置1
     */
    BaoGaoGeneratePeiZhiEntity getBaoGaoGeneratePeiZhi1();

    /**
     * 事件ID
     */
    String getShiJianId();

    /**
     * 事件状态
     */
    String getShiJianState();

    /**
     * 任务ID
     */
    String getTaskId();

    /**
     * 任务状态
     */
    String getTaskState();

    /**
     * 任务详情ID
     */
    String getTaskXiangQingId();

    /**
     * 定时报告任务详情
     */
    DingShiBaoGaoTaskEntity getDingShiBaoGaoTaskXiangQing();

    /**
     * 规则详情ID
     */
    String getGuiZeXiangQingId();

    /**
     * 事件推送规则详情
     */
    ShiJianTuiSongGuiZeEntity getShiJianTuiSongGuiZeXiangQing();

    /**
     * 删除规则ID
     */
    String getShanChuGuiZeId();

    /**
     * 删除任务ID
     */
    String getShanChuTaskId();

    /**
     * 修改规则ID
     */
    String getXiuGaiGuiZeId();

    /**
     * 事件修改内容
     */
    String getShiJianXiuGaiContent();

    /**
     * 修改任务ID
     */
    String getXiuGaiTaskId();

    /**
     * 修改定时报告任务
     */
    DingShiBaoGaoTaskEntity getXiuGaiDingShiBaoGaoTask();

    /**
     * 模板生成要求
     */
    String getMoBanGenerateYaoQiu();

    /**
     * AI修改配置专题ID
     */
    String getAiXiuGaiPeiZhiZhuanTiId();

    /**
     * AI修改配置专题名称
     */
    String getAiXiuGaiPeiZhiZhuanTiName();

    /**
     * AI修改配置描述
     */
    String getAiXiuGaiPeiZhiMiaoShu();

    /**
     * AI会话ID
     */
    String getAiHuiHuaId();

    /**
     * AI思考过程
     */
    String getAiSiKaoProcedure();

    /**
     * AI问答结果
     */
    String getAiWenDaResult();

    /**
     * AI会话记录管理
     */
    SessionRecordManagerEntity getAiSessionRecordManager();

    /**
     * 情报采集1
     */
    QingBaoCaiJiEntity getQingBaoCaiJi1();
}
