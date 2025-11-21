package com.liuchink.chinkutils.wechat.mini.user;

import com.liuchink.chinkutils.wechat.mini.security.ChinkWeChatMiniAccessTokenUtilsTest;
import com.liuchink.chinkutils.wechat.mini.user.bean.WeChatMiniGetPluginOpenPidResp;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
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
        InstantiationException, IllegalAccessException, InvocationTargetException, NoSuchMethodException {
        String accessToken = ChinkWeChatMiniAccessTokenUtilsTest.accessToken;
        final WeChatMiniGetPluginOpenPidResp weChatMiniGetPluginOpenPidResp =
            ChinkWeChatMiniUserUtils.getPluginOpenPid(accessToken, "123");
        log.info("{}", weChatMiniGetPluginOpenPidResp);
    }
}