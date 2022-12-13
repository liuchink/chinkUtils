package com.liuchink.chinkutils.wechat.passivity;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;
import com.liuchink.chinkutils.wechat.passivity.bean.WeChatPassivityBaseMsg;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信被动消息回复
 *
 * @author liugang
 * @since 2020/12/28 9:43 2019/4/25 8:47
 */
@Slf4j
public final class ChinkWeChatPassivityUtils {

	private ChinkWeChatPassivityUtils() {

	}

	/**
	 * 被动消息回复
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatPassivityBaseMsg
	 *            weChatPassivityBaseMsg
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static ErrorInfo syncSendMessage(String accessToken,
			WeChatPassivityBaseMsg weChatPassivityBaseMsg)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/message/custom/send?access_token="
				+ accessToken;
		String postValue = ChinkFastJsonUtils
				.toJsonStringByNoNull(weChatPassivityBaseMsg);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResult.class, url, postValue,
						"<chink工具包-消息模块-被动消息回复>")
				.getErrorInfo();
	}
}
