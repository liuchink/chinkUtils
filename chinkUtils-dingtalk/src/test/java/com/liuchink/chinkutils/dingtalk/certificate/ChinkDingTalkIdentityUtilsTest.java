package com.liuchink.chinkutils.dingtalk.certificate;

import org.junit.Test;

import com.alibaba.fastjson.JSON;
import com.dingtalk.api.response.OapiV2UserGetuserinfoResponse;
import com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult;

import lombok.extern.slf4j.Slf4j;

/**
 * @author 刘钢
 * @since 2022/5/6 19:55
 */
@Slf4j
public class ChinkDingTalkIdentityUtilsTest {

	@Test
	public void getUserInfo() {
		final DingTalkCommonResult<OapiV2UserGetuserinfoResponse> oapiV2UserGetuserinfoResponseDingTalkCommonResult = ChinkDingTalkIdentityUtils
				.getUserInfo(ChinkDingTalkCertificateUtilsTest.token, "92fe45d8fa593c3e8d9afe361ae1ddc3");
		log.info("{}", JSON.toJSONString(
				oapiV2UserGetuserinfoResponseDingTalkCommonResult));
	}
}