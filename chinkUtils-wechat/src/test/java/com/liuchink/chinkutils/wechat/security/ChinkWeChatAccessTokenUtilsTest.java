package com.liuchink.chinkutils.wechat.security;

import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import static org.junit.Assert.*;

/**
 * @author 刘钢
 * @since 2022/12/5 15:04
 */
public class ChinkWeChatAccessTokenUtilsTest {

	@Test
	public void createAccessToken() throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		ChinkWeChatAccessTokenUtils.createAccessToken("wxbcf707099b7c6f11",
				"c09b95c3a3359ab1ad74a06c7e93832c");
	}

	@Test
	public void createApiTicket() {
	}

	@Test
	public void createJsApiTicket() {
	}
}