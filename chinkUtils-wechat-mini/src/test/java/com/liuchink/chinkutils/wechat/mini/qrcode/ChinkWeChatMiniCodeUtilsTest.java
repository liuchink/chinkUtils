package com.liuchink.chinkutils.wechat.mini.qrcode;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import org.junit.Test;

import com.liuchink.chinkutils.wechat.mini.qrcode.bean.WeChatMiniGetQrCode;
import com.liuchink.chinkutils.wechat.mini.qrcode.bean.WeChatMiniGetQrCodeResult;

import lombok.extern.slf4j.Slf4j;

/**
 * @author 刘钢
 * @since 2022/12/5 11:05
 */
@Slf4j
public class ChinkWeChatMiniCodeUtilsTest {
	private static final String accessToken = "63_J3pCPOgQWg2DHUsAIALNa0Mzhw369jpXbPKnsOvyTsAECsXmFKH1yyF2vANyxymSCb3cyWwogFcmyj6KvbMwIMabaMHupQyY5L5ZBgA5ai03OZVLRgMp0ft4LZkUEZbAHAXHC";

	@Test
	public void getQrCode() throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		WeChatMiniGetQrCode getQrCodeReq = new WeChatMiniGetQrCode();
		getQrCodeReq.setPath("/page/info");
		getQrCodeReq.setWidth(100);
		final WeChatMiniGetQrCodeResult getQrCodeResp = ChinkWeChatMiniQrCodeUtils
				.getQrCode(accessToken, getQrCodeReq);
		log.info("getQRCode:{}", getQrCodeResp);
	}
}