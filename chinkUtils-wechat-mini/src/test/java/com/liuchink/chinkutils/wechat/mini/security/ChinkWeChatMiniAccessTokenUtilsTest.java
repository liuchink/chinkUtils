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
        "91_KyJbRBDney3PPiIf5Q5TG5jNSAXVJX_38-9p1sFrhYB9fmzuUUPVmbkHRF9Kmd9zERq0rqPH3c7pqDJCqJkkiUpGO_djYg8FCX4ROTsuxTEAWFThplI_XsBgOlwLQOcABAXCA";

    @Test
    public void createAccessToken() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        final WeChatAccessTokenResp accessToken =
            ChinkWeChatMiniAccessTokenUtils.createAccessToken("wxee63086ac09175f2", "ea26a483cee8db968ee12350d3a52470");
        log.info("accessToken:{}", accessToken);
    }
}
