package com.liuchink.chinkutils.dingtalk.certificate;

import com.alibaba.fastjson.JSON;
import com.dingtalk.api.response.OapiV2UserGetResponse;
import com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author 刘钢
 * @since 2022/5/7 14:37
 */
@Slf4j
public class ChinkDingTalkUserInfoUtilsTest {

	@Test
	public void getUserInfoDetailV2() {
		final DingTalkCommonResult<OapiV2UserGetResponse> userInfoDetailV2 = ChinkDingTalkUserInfoUtils
				.getUserInfoDetailV2(ChinkDingTalkCertificateUtilsTest.token,
						"05481328807296", "");
		log.info("{}", JSON.toJSONString(userInfoDetailV2.getDate()));
		log.info("{}", JSON.toJSONString(
				userInfoDetailV2.getDate().getResult().getMobile()));

	}
}