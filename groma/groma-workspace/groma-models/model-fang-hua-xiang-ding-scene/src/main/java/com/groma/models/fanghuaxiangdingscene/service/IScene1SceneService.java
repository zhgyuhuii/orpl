package com.groma.models.fanghuaxiangdingscene.service;

import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GenerateBingDuiBiCandidatePlan3ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GenerateChuPing2ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GenerateJueXinBaoGao4ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GenerateTwoSection2ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1GeoRoute1ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.dto.Scene1QueRenPingJia3ReqDTO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1FaBuZuoYe0RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GenerateBingDuiBiCandidatePlan3RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GenerateChuPing2RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GenerateJueXinBaoGao4RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GenerateTwoSection2RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1GeoRoute1RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1Procedure12RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1Procedure13RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1Procedure14RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1Procedure1RespVO;
import com.groma.models.fanghuaxiangdingscene.model.vo.Scene1QueRenPingJia3RespVO;
import java.lang.String;

/**
 * 场景「场景1」业务编排服务接口
 */
public interface IScene1SceneService {
    Scene1GenerateJueXinBaoGao4RespVO generateJueXinBaoGao4(String sessionId,
            Scene1GenerateJueXinBaoGao4ReqDTO req);

    Scene1GenerateTwoSection2RespVO generateTwoSection2(String sessionId,
            Scene1GenerateTwoSection2ReqDTO req);

    Scene1GenerateChuPing2RespVO generateChuPing2(String sessionId,
            Scene1GenerateChuPing2ReqDTO req);

    Scene1GenerateBingDuiBiCandidatePlan3RespVO generateBingDuiBiCandidatePlan3(String sessionId,
            Scene1GenerateBingDuiBiCandidatePlan3ReqDTO req);

    Scene1Procedure1RespVO procedure1(String sessionId);

    Scene1FaBuZuoYe0RespVO faBuZuoYe0(String sessionId);

    Scene1Procedure12RespVO procedure12(String sessionId);

    Scene1GeoRoute1RespVO geoRoute1(String sessionId, Scene1GeoRoute1ReqDTO req);

    Scene1QueRenPingJia3RespVO queRenPingJia3(String sessionId, Scene1QueRenPingJia3ReqDTO req);

    Scene1Procedure13RespVO procedure13(String sessionId);

    Scene1Procedure14RespVO procedure14(String sessionId);
}
