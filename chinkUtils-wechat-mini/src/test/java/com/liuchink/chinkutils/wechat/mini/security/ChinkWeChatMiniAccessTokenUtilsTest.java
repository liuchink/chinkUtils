package com.liuchink.chinkutils.wechat.mini.security;

import com.liuchink.chinkutils.wechat.security.bean.WeChatAccessTokenResult;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import static org.junit.Assert.*;

/**
 * @author 刘钢
 * @since 2022/11/28 10:33
 */
@Slf4j
public class ChinkWeChatMiniAccessTokenUtilsTest {

	@Test
	public void createAccessToken() throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		final WeChatAccessTokenResult accessToken = ChinkWeChatMiniAccessTokenUtils
				.createAccessToken("wxf05609b47cecc533",
						"28cfcd9b32208d662ce2cf29df4db0ae");
		log.info("accessToken:{}", accessToken);
	}
}
