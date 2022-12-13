package com.liuchink.chinkutils.wechat.mini.security;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Date;

import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.security.bean.WeChatAccessTokenResult;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信accessToken工具类
 *
 * @author liugang
 * @since 2018/1/4 13:28
 */
@Slf4j
public class ChinkWeChatMiniAccessTokenUtils {

	private ChinkWeChatMiniAccessTokenUtils() {
	}

	/**
	 * AccessToken
	 *
	 * @param appId
	 *            appId
	 * @param appSecret
	 *            appSecret
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return java.lang.String
	 * @author liugang
	 * @since 2020/11/16 15:45
	 */

	public static WeChatAccessTokenResult createAccessToken(String appId,
			String appSecret) throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid="
				+ appId + "&secret=" + appSecret;
		WeChatAccessTokenResult weChatAccessTokenResult = ChinkWeChatSendRequestUtils
				.sendGetRequest(WeChatAccessTokenResult.class, url,
						"<chink工具包-安全模块-微信AccessToken>");
		weChatAccessTokenResult.setAddTime(new Date());
		return weChatAccessTokenResult;
	}

}
