package com.liuchink.chinkutils.dingtalk.certificate;

import org.junit.Test;

import com.aliyun.dingtalkoauth2_1_0.models.GetAccessTokenResponse;
import com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ChinkDingTalkCertificateUtilsTest {
	public static final String token = "6d5f7af119b63010b2397c51f5d66ff0";

	@Test
	public void accessToken() {
		DingTalkCommonResult<GetAccessTokenResponse> accessToken = ChinkDingTalkCertificateUtils
				.accessToken("ding8rkul5n0bqjigudt",
						"XS4hvFPD9zL_EnPBAIJlbrTwy-dQoT7IgjObNjskUHrqHfKQE81snYTr5HfaDPC2");
		log.info("{}", accessToken.getDate().getBody());
		log.info("{}", accessToken.getDate().getBody().getAccessToken());
		log.info("{}", accessToken.getDate().getBody().getExpireIn());
	}
}