package com.liuchink.chinkutils.wechat.mini.security;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import org.junit.Test;

import com.liuchink.chinkutils.wechat.security.bean.WeChatAccessTokenResponse;

import lombok.extern.slf4j.Slf4j;

/**
 * @author 刘钢
 * @since 2022/11/28 10:33
 */
@Slf4j
public class ChinkWeChatMiniAccessTokenUtilsTest {
    public final static String accessToken = "71_ImV-h229K1XfKQg8gFhHT23EwKKuhTd0U2kFb5H8HZgmqxs9XmxtMUAa9RYxN"
        + "fTf5eX4BZNXr3YKCHoObMXoV9Un_LIN8h0FZKxRTFuc996ycFbDcAOS_j-OIUcQQKjAFALLF";

    @Test
    public void createAccessToken() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        final WeChatAccessTokenResponse accessToken =
            ChinkWeChatMiniAccessTokenUtils.createAccessToken("wx90ae9e7c475916b9", "de3011b3c1f8669af5a91c6ce95bf616");
        log.info("accessToken:{}", accessToken);
    }
}
