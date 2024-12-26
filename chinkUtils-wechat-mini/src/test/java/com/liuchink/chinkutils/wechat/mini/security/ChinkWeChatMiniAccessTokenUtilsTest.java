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
        "87_ImPnGL1O6m01433PaVXt8psYDWGPuppkAY5_XqI9FFtuI7ti4O9qqWw_EE1AYFGY3nQjl1A5zgbKkfZHS39Gd-dpL2OOEfh_OB0Kd9Nb__MVV2R3iujbMROWtlYGIDaACACEZ";

    @Test
    public void createAccessToken() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        final WeChatAccessTokenResp accessToken =
            ChinkWeChatMiniAccessTokenUtils.createAccessToken("wxee63086ac09175f2", "7976cd9d554ffab8b63dcad86ed40053");
        log.info("accessToken:{}", accessToken);
    }
}
