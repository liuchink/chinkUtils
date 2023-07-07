package com.liuchink.chinkutils.dingtalk.certificate;

import cn.hutool.core.util.StrUtil;
import org.junit.Test;

import com.aliyun.dingtalkoauth2_1_0.models.GetAccessTokenResponse;
import com.liuchink.chinkutils.dingtalk.certificate.bean.DingTalkCreateAccessTokenReq;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ChinkDingTalkCertificateUtilsTest {
    public static String token = "aac519c478833966b7127b9d8260b010";

    @Test
    public void accessToken() throws Exception {
        DingTalkCreateAccessTokenReq createAccessTokenReq = new DingTalkCreateAccessTokenReq();
        createAccessTokenReq.setAppKey("ding8rkul5n0bqjigudt");
        createAccessTokenReq.setAppSecret("XS4hvFPD9zL_EnPBAIJlbrTwy-dQoT7IgjObNjskUHrqHfKQE81snYTr5HfaDPC2");
        GetAccessTokenResponse getAccessTokenResponse =
            ChinkDingTalkCertificateUtils.createAccessToken(createAccessTokenReq);
        if (StrUtil.isNotBlank(getAccessTokenResponse.getBody().getAccessToken())) {
            ChinkDingTalkCertificateUtilsTest.token = getAccessTokenResponse.getBody().getAccessToken();
        }
    }
}