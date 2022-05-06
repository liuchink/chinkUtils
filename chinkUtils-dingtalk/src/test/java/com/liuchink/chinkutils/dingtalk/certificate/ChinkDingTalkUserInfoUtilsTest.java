package com.liuchink.chinkutils.dingtalk.certificate;

import com.alibaba.fastjson.JSON;
import com.dingtalk.api.response.OapiV2UserGetuserinfoResponse;
import com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult;
import junit.framework.TestCase;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

/**
 * @author 刘钢
 * @since 2022/5/6 19:55
 */
@Slf4j
public class ChinkDingTalkUserInfoUtilsTest {

	@Test
	public void getUserInfo() {
		final DingTalkCommonResult<OapiV2UserGetuserinfoResponse> oapiV2UserGetuserinfoResponseDingTalkCommonResult = ChinkDingTalkUserInfoUtils
				.getUserInfo(ChinkDingTalkCertificateUtilsTest.token, "123");
		log.info("{}", JSON.toJSONString(
				oapiV2UserGetuserinfoResponseDingTalkCommonResult));
	}
}