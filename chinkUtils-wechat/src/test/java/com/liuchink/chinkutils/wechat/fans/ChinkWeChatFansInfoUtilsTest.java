package com.liuchink.chinkutils.wechat.fans;

import com.liuchink.chinkutils.wechat.fans.bean.user.*;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author 刘钢
 * @since 2022/12/5 15:09
 */
@Slf4j
public class ChinkWeChatFansInfoUtilsTest {
	public final static String accessToken = "65__E0snwE9eArrzCLZa-xqZmtp7UInhMxOXtbbo4xXoIfNotzTs6k4Xzp0htOucoUWYn1KgjhSJENyHaADuGggHjSsDYz5vVZYyg8NIEyhkJd0kehVU9rSvVdOugYNSZjAHACHO";

	@Test
	public void getUserInfo() throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		final WeChatFansInfoResult userInfo = ChinkWeChatFansInfoUtils
				.getUserInfo(accessToken, "oi2hs5vbsy5xdz-gMQWA9V7DWSI4");
		log.info("userInfo->【{}】", userInfo);
	}

	@Test
	public void getFansList() throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		final WeChatFansListResult fansList = ChinkWeChatFansInfoUtils
				.getFansList(accessToken, "");
		log.info("fansList->【{}】", fansList);
	}

	@Test
	public void batchGet() throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		WeChatFansBatchGet weChatFansBatchGet = new WeChatFansBatchGet();
		WeChatFansBatchGetUserList weChatFansBatchGetUserList = new WeChatFansBatchGetUserList();
		weChatFansBatchGetUserList.setOpenId("oi2hs5vbsy5xdz-gMQWA9V7DWSI4");
		weChatFansBatchGet.getUserList().add(weChatFansBatchGetUserList);
		final WeChatFansBatchGetResult batchget = ChinkWeChatFansInfoUtils
				.batchGet(accessToken, weChatFansBatchGet);
		log.info("batchget->【{}】", batchget);
	}
}