package com.liuchink.chinkutils.wechat.security;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import org.junit.Test;

import com.liuchink.chinkutils.wechat.security.bean.WeChatAccessTokenResp;

import lombok.extern.slf4j.Slf4j;

/**
 * @author 刘钢
 * @since 2022/12/5 15:04
 */
@Slf4j
public class ChinkWeChatAccessTokenUtilsTest {
    public static final String accessToken =
        "87_3gPP3N0-8YytlZj0UBpKDFgnZ1l2PkbobDdPspXkNOD3RpIxPTk0oGVmgV9aEsrAeCCpYLR1xcp6ihiofO0sSmjUi3mo42UHKGpiyPVvKLZiq238fRytcDfw5bwSSNbAFADDY";

    @Test
    public void createAccessToken() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        final WeChatAccessTokenResp weChatAccessTokenResp =
            ChinkWeChatAccessTokenUtils.createAccessToken("wx2454c944585dbbda", "7e9a9ca69c28b8e9f139aaf6b0b15f6b");
        log.info("weChatAccessTokenResp={}", weChatAccessTokenResp);
    }

    @Test
    public void createStableAccessToken() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        final WeChatAccessTokenResp weChatAccessTokenResp = ChinkWeChatAccessTokenUtils
            .createStableAccessToken("wx2454c944585dbbda", "7e9a9ca69c28b8e9f139aaf6b0b15f6b", false);
        log.info("weChatAccessTokenResp={}", weChatAccessTokenResp);
    }
}