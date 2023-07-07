package com.liuchink.chinkutils.dingtalk.certificate;

import com.dingtalk.api.response.OapiV2UserGetbymobileResponse;
import com.liuchink.chinkutils.dingtalk.address.user2.bean.DingTalkGetUserInfoMobileReq;
import org.junit.Test;

import com.dingtalk.api.response.OapiV2UserGetResponse;
import com.liuchink.chinkutils.dingtalk.address.user2.ChinkDingTalkUserInfo2Utils;
import com.liuchink.chinkutils.dingtalk.address.user2.bean.DingTalkGetUserInfoDetailReq;
import com.taobao.api.ApiException;

import lombok.extern.slf4j.Slf4j;

/**
 * @author 刘钢
 * @since 2022/5/7 14:37
 */
@Slf4j
public class ChinkDingTalkUserInfoUtilsTest {

    @Test
    public void getUserInfoDetail() throws ApiException {
        DingTalkGetUserInfoDetailReq dingTalkGetUserInfoDetailReq = new DingTalkGetUserInfoDetailReq();
        dingTalkGetUserInfoDetailReq.setAccessToken(ChinkDingTalkCertificateUtilsTest.token);
        dingTalkGetUserInfoDetailReq.setUserId("05481328807296");
        final OapiV2UserGetResponse oapiV2UserGetResponse =
            ChinkDingTalkUserInfo2Utils.getUserInfoDetail(dingTalkGetUserInfoDetailReq);

    }

    @Test
    public void getByMobile() throws ApiException {
        DingTalkGetUserInfoMobileReq dingTalkGetUserInfoMobileReq = new DingTalkGetUserInfoMobileReq();
        dingTalkGetUserInfoMobileReq.setAccessToken(ChinkDingTalkCertificateUtilsTest.token);
        dingTalkGetUserInfoMobileReq.setMobile("15645101599");
        final OapiV2UserGetbymobileResponse oapiV2UserGetbymobileResponse =
            ChinkDingTalkUserInfo2Utils.getByMobile(dingTalkGetUserInfoMobileReq);

    }
}