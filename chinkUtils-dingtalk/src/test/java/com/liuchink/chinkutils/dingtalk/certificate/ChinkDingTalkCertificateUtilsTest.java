package com.liuchink.chinkutils.dingtalk.certificate;

import org.junit.Test;

import com.aliyun.dingtalkoauth2_1_0.models.GetAccessTokenResponse;
import com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ChinkDingTalkCertificateUtilsTest {
	String token = "942c9d91205f3e50bd48397040d0c183";

	@Test
	public void testGetAccessToken() {
		DingTalkCommonResult<GetAccessTokenResponse> accessToken = ChinkDingTalkCertificateUtils
				.accessToken("dingiresxowt3alizhdb",
						"1xwb41gUSPqX12qtdRPUbVk7BwBDoaAW3N9nKKL9Dp_vVx5sEw1r9rrk5zNCt_MW");
		log.info("{}", accessToken.getDate().getBody().getAccessToken());
		log.info("{}", accessToken.getDate().getBody().getExpireIn());
	}
}