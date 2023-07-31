package com.liuchink.chinkutils.wechat.mini.user;

import com.liuchink.chinkutils.wechat.mini.security.ChinkWeChatMiniAccessTokenUtilsTest;
import com.liuchink.chinkutils.wechat.mini.user.bean.WeChatMiniGetPluginOpenPidResult;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author liugang
 * @since 2023/7/28 15:21
 */
@Slf4j
public class ChinkWeChatMiniUserUtilsTest {

    @Test
    public void getPluginOpenPid() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        String accessToken = ChinkWeChatMiniAccessTokenUtilsTest.accessToken;
        final WeChatMiniGetPluginOpenPidResult weChatMiniGetPluginOpenPidResult =
            ChinkWeChatMiniUserUtils.getPluginOpenPid(accessToken, "123");
        log.info("{}", weChatMiniGetPluginOpenPidResult);
    }
}