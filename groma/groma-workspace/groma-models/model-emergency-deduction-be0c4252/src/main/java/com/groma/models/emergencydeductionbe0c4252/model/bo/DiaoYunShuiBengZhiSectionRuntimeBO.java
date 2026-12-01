package com.groma.models.emergencydeductionbe0c4252.model.bo;

import com.groma.base.common.annotation.GromaMeta;
import com.groma.base.engine.GromaValues;
import com.groma.base.engine.GromaWorldContext;
import com.groma.models.emergencydeductionbe0c4252.model.entity.MetroSectionEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.SectionYuYiDongShuiBengEntity;
import com.groma.models.emergencydeductionbe0c4252.model.entity.YiDongShuiBengEntity;
import com.groma.models.emergencydeductionbe0c4252.model.enums.ShuiBengDiaoYunStateEnum;
import java.lang.Boolean;
import java.lang.Object;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Map;

/**
 * 过程运行帧（方圆过程原名：调运水泵至区间）：局部临时对象、节点输出槽位与子过程句柄，随过程结束整体回收
 */
@GromaMeta(
        id = "d46371c80e74483281015518d991c1ec#bo",
        zhName = "调运水泵至区间运行帧",
        kind = "RUNTIME_BO"
)
public final class DiaoYunShuiBengZhiSectionRuntimeBO {
    /**
     * 局部量（方圆原名：待命）
     */
    private ShuiBengDiaoYunStateEnum daiMing = ShuiBengDiaoYunStateEnum.DAI_MING;

    /**
     * 局部量（方圆原名：调运中）
     */
    private ShuiBengDiaoYunStateEnum diaoYunZhong = ShuiBengDiaoYunStateEnum.DIAO_YUN_ZHONG;

    /**
     * 局部量（方圆原名：临时部署关联）
     */
    private SectionYuYiDongShuiBengEntity tempBuShuRelation = null;

    /**
     * 局部量（方圆原名：已到位）
     */
    private ShuiBengDiaoYunStateEnum alreadyDaoWei = ShuiBengDiaoYunStateEnum.ALREADY_DAO_WEI;

    /**
     * 节点输出：等于
     */
    private Boolean out0;

    /**
     * 节点输出：赋值
     */
    private ShuiBengDiaoYunStateEnum out1;

    /**
     * 节点输出：指向
     */
    private MetroSectionEntity out3;

    /**
     * 节点输出：指向
     */
    private YiDongShuiBengEntity out4;

    /**
     * 节点输出：赋值
     */
    private ShuiBengDiaoYunStateEnum out5;

    /**
     * 节点输出：指向
     */
    private SectionYuYiDongShuiBengEntity out6;

    /**
     * 局部量：待命
     */
    public ShuiBengDiaoYunStateEnum getDaiMing() {
        return this.daiMing;
    }

    public void setDaiMing(ShuiBengDiaoYunStateEnum value) {
        this.daiMing = value;
    }

    /**
     * 局部量：调运中
     */
    public ShuiBengDiaoYunStateEnum getDiaoYunZhong() {
        return this.diaoYunZhong;
    }

    public void setDiaoYunZhong(ShuiBengDiaoYunStateEnum value) {
        this.diaoYunZhong = value;
    }

    /**
     * 局部量：临时部署关联
     */
    public SectionYuYiDongShuiBengEntity getTempBuShuRelation() {
        return this.tempBuShuRelation;
    }

    public void setTempBuShuRelation(SectionYuYiDongShuiBengEntity value) {
        this.tempBuShuRelation = value;
    }

    /**
     * 局部量：已到位
     */
    public ShuiBengDiaoYunStateEnum getAlreadyDaoWei() {
        return this.alreadyDaoWei;
    }

    public void setAlreadyDaoWei(ShuiBengDiaoYunStateEnum value) {
        this.alreadyDaoWei = value;
    }

    /**
     * 节点输出：等于
     */
    public Boolean getOut0() {
        return this.out0;
    }

    public void setOut0(Boolean value) {
        this.out0 = value;
    }

    /**
     * 节点输出：赋值
     */
    public ShuiBengDiaoYunStateEnum getOut1() {
        return this.out1;
    }

    public void setOut1(ShuiBengDiaoYunStateEnum value) {
        this.out1 = value;
    }

    /**
     * 节点输出：指向
     */
    public MetroSectionEntity getOut3() {
        return this.out3;
    }

    public void setOut3(MetroSectionEntity value) {
        this.out3 = value;
    }

    /**
     * 节点输出：指向
     */
    public YiDongShuiBengEntity getOut4() {
        return this.out4;
    }

    public void setOut4(YiDongShuiBengEntity value) {
        this.out4 = value;
    }

    /**
     * 节点输出：赋值
     */
    public ShuiBengDiaoYunStateEnum getOut5() {
        return this.out5;
    }

    public void setOut5(ShuiBengDiaoYunStateEnum value) {
        this.out5 = value;
    }

    /**
     * 节点输出：指向
     */
    public SectionYuYiDongShuiBengEntity getOut6() {
        return this.out6;
    }

    public void setOut6(SectionYuYiDongShuiBengEntity value) {
        this.out6 = value;
    }

    public Map<String, Object> exportState() {
        Map<String, Object> state = new java.util.LinkedHashMap<>();
        state.put("daiMing", GromaValues.encode(this.daiMing));
        state.put("diaoYunZhong", GromaValues.encode(this.diaoYunZhong));
        state.put("tempBuShuRelation", GromaValues.encode(this.tempBuShuRelation));
        state.put("alreadyDaoWei", GromaValues.encode(this.alreadyDaoWei));
        state.put("out0", GromaValues.encode(this.out0));
        state.put("out1", GromaValues.encode(this.out1));
        state.put("out3", GromaValues.encode(this.out3));
        state.put("out4", GromaValues.encode(this.out4));
        state.put("out5", GromaValues.encode(this.out5));
        state.put("out6", GromaValues.encode(this.out6));
        return state;
    }

    @SuppressWarnings("unchecked")
    public void importState(Map<String, Object> state, GromaWorldContext ctx) {
        this.daiMing = state.get("daiMing") == null ? null : GromaValues.toEnum(ShuiBengDiaoYunStateEnum.class, state.get("daiMing"));
        this.diaoYunZhong = state.get("diaoYunZhong") == null ? null : GromaValues.toEnum(ShuiBengDiaoYunStateEnum.class, state.get("diaoYunZhong"));
        this.tempBuShuRelation = (SectionYuYiDongShuiBengEntity) GromaValues.decode(state.get("tempBuShuRelation"), ctx);
        this.alreadyDaoWei = state.get("alreadyDaoWei") == null ? null : GromaValues.toEnum(ShuiBengDiaoYunStateEnum.class, state.get("alreadyDaoWei"));
        this.out0 = (Boolean) GromaValues.decode(state.get("out0"), ctx);
        this.out1 = state.get("out1") == null ? null : GromaValues.toEnum(ShuiBengDiaoYunStateEnum.class, state.get("out1"));
        this.out3 = (MetroSectionEntity) GromaValues.decode(state.get("out3"), ctx);
        this.out4 = (YiDongShuiBengEntity) GromaValues.decode(state.get("out4"), ctx);
        this.out5 = state.get("out5") == null ? null : GromaValues.toEnum(ShuiBengDiaoYunStateEnum.class, state.get("out5"));
        this.out6 = (SectionYuYiDongShuiBengEntity) GromaValues.decode(state.get("out6"), ctx);
    }
}
