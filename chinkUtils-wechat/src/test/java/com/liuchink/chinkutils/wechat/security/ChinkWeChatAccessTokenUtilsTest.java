package com.liuchink.chinkutils.wechat.security;

import com.liuchink.chinkutils.wechat.security.bean.WeChatAccessTokenResp;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author 刘钢
 * @since 2022/12/5 15:04
 */
@Slf4j
public class ChinkWeChatAccessTokenUtilsTest {
    public static final String accessToken =
        "107_AZTxgv8lUDb3Gms29ceksw6kBOpjj5M1OwIXu22fL8OeSU4ZMXU4g4sjht1yhtYznFmjBTAVgKQAQ8CxgBFyanUhTYa0VtccSLu44pjpnk4LRLWwPfF4wr-WSZIFCOfACANKW";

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