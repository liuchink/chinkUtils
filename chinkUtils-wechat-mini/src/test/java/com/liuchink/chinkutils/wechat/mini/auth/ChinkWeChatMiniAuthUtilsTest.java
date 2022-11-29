package com.liuchink.chinkutils.wechat.mini.auth;

import com.liuchink.chinkutils.wechat.mini.auth.bean.GetPluginOpenPidResult;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import static org.junit.Assert.*;

/**
 * @author 刘钢
 * @since 2022/11/28 10:38
 */
@Slf4j
public class ChinkWeChatMiniAuthUtilsTest {
	private static final String accessToken = "63_xJsS_bvxzE1XWopL9f_bR5Kx-EqZbpa3CFGS9dC85uzAMlyx67Y13iC8jU4ncZB0hxeIQc_0W4zxi6tZh6jp-hRDmHEt7E3LKjufeO7Y5IJVY9b1QZsdAUdfp10ENEaAFAPYP";
	private static final String code = "091hco0w39DbFZ2Fxa0w3JILT82hco08";

	@Test
	public void getPluginOpenPidResult() throws NoSuchAlgorithmException,
			IOException, KeyManagementException, IllegalAccessException,
			InstantiationException {
		final GetPluginOpenPidResult pluginOpenPidResult = ChinkWeChatMiniAuthUtils
				.getPluginOpenPidResult(accessToken,
						"021FvmFa1FugkE0hH4Ga1iEcfE1FvmFD");
		log.info("getPluginOpenPidResult:{}", pluginOpenPidResult);
	}
}
