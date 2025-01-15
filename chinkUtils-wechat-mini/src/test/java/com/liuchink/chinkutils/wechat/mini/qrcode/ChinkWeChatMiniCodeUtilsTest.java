package com.liuchink.chinkutils.wechat.mini.qrcode;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import org.junit.Test;

import com.liuchink.chinkutils.wechat.mini.qrcode.bean.WeChatMiniGetUnlimitedQrCodeReq;
import com.liuchink.chinkutils.wechat.mini.qrcode.bean.WeChatMiniGetUnlimitedQrCodeResp;
import com.liuchink.chinkutils.wechat.mini.security.ChinkWeChatMiniAccessTokenUtilsTest;

import lombok.extern.slf4j.Slf4j;

/**
 * @author 刘钢
 * @since 2022/12/5 11:05
 */
@Slf4j
public class ChinkWeChatMiniCodeUtilsTest {

    @Test
    public void test1() throws NoSuchAlgorithmException, IOException, KeyManagementException {
        WeChatMiniGetUnlimitedQrCodeReq weChatMiniGetUnlimitedQrCodeReq = new WeChatMiniGetUnlimitedQrCodeReq();
        weChatMiniGetUnlimitedQrCodeReq.setPage("subpages/cart/detail");
        weChatMiniGetUnlimitedQrCodeReq.setScene("56556919641833488");
        final WeChatMiniGetUnlimitedQrCodeResp weChatMiniGetUnlimitedQrCodeResp = ChinkWeChatMiniQrCodeUtils
            .getUnlimitedQrCode(ChinkWeChatMiniAccessTokenUtilsTest.accessToken, weChatMiniGetUnlimitedQrCodeReq);
        log.info("weChatMiniGetUnlimitedQrCodeResp:{}", weChatMiniGetUnlimitedQrCodeResp);
    }
}