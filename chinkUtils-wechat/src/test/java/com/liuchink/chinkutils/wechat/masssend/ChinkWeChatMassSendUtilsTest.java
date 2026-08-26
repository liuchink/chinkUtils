package com.liuchink.chinkutils.wechat.masssend;

import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.masssend.bean.WeChatDeleteMessageReq;
import com.liuchink.chinkutils.wechat.security.ChinkWeChatAccessTokenUtilsTest;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import static org.junit.Assert.*;

/**
 * @author liugang
 * @since 2026/8/26 15:14
 */
@Slf4j
public class ChinkWeChatMassSendUtilsTest {

    @Test
    public void deleteMessage() throws NoSuchAlgorithmException, IOException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        WeChatDeleteMessageReq weChatDeleteMessageReq = new WeChatDeleteMessageReq();
        weChatDeleteMessageReq.setMsgId(12345);
        final WeChatCommonResp weChatCommonResp =
            ChinkWeChatMassSendUtils.deleteMessage(ChinkWeChatAccessTokenUtilsTest.accessToken, weChatDeleteMessageReq);
        log.info("{}", weChatCommonResp);
    }
}