package com.liuchink.chinkutils.wechat.qrcode;

import com.liuchink.chinkutils.wechat.qrcode.bean.WeChatQr;
import com.liuchink.chinkutils.wechat.qrcode.bean.WeChatQrResult;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import static org.junit.Assert.*;

/**
 * @author liugang
 * @since 2023/2/8 13:26
 */
@Slf4j
public class ChinkWeChatQrUtilsTest {
	public final static String accessToken = "65_cvUuT4OMQKGSyAA5nk6OrnzjrWN5buHmbH3OWel6FD8-Ezffc0C1Flas0tRFDYUqeKDRWESnZfA7aMAjoxkb_SfV4lGyI-1RvAm7_o83Ewr56Ez2OhX-yMzUdX4CEGgAAAYAC";

	@Test
	public void getWeChatParamQr() throws IOException, NoSuchAlgorithmException,
			KeyManagementException, IllegalAccessException,
			InstantiationException {
		WeChatQr weChatQr = new WeChatQr();
		weChatQr.setExpireSeconds(null);
		weChatQr.setActionName("QR_LIMIT_SCENE");
		weChatQr.getActionInfo().getScene().setSceneId("123");
		weChatQr.getActionInfo().getScene().setSceneStr("123");
		final WeChatQrResult weChatQrResult = ChinkWeChatQrUtils
				.getWeChatParamQr(accessToken, weChatQr);
		log.info("weChatQrResult->【{}】", weChatQrResult);
	}

	@Test
	public void getWeChatShortUrl() {
	}
}