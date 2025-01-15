package com.liuchink.chinkutils.wechat.mini.security;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import org.junit.Test;

import com.liuchink.chinkutils.wechat.security.bean.WeChatAccessTokenResp;

import lombok.extern.slf4j.Slf4j;

/**
 * @author 刘钢
 * @since 2022/11/28 10:33
 */
@Slf4j
public class ChinkWeChatMiniAccessTokenUtilsTest {
    public final static String accessToken =
        "88_r04ZNhTXNsPQU94R7MDGiZq9ODNG_ead_CdhxEeBA5nveaIC7DWC7J1w7G9rpFm8ASERSzCsmIPs9fdhnpR1Kfcv738p6-jo4-S_R4JsyXB7CMnA4F7BhEim4vQWVRjAGAQPL";

    @Test
    public void createAccessToken() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        final WeChatAccessTokenResp accessToken =
            ChinkWeChatMiniAccessTokenUtils.createAccessToken("wx33ec159fb28fd872", "58fdf062ec8dce6f18a56dc223e0d503");
        log.info("accessToken:{}", accessToken);
    }
}
