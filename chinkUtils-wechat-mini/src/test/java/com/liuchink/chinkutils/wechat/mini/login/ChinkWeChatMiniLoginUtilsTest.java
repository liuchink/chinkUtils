package com.liuchink.chinkutils.wechat.mini.login;

import com.liuchink.chinkutils.wechat.mini.login.bean.WeChatMiniJsCode2SessionResult;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import static org.junit.Assert.*;

/**
 * @author 刘钢
 * @since 2022/11/28 13:32
 */
@Slf4j
public class ChinkWeChatMiniLoginUtilsTest {

	@Test
	public void createJsCode2Session() throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		final WeChatMiniJsCode2SessionResult createJsCode2Session = ChinkWeChatMiniLoginUtils
				.createJsCode2Session("wxf05609b47cecc533",
						"28cfcd9b32208d662ce2cf29df4db0ae",
						"0310wVFa1byOkE0jwsGa1pshPZ10wVF3");
		log.info("createJsCode2Session:{}", createJsCode2Session);
	}
}