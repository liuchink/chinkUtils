package com.liuchink.chinkutils.wechat.security;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Date;

import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.security.bean.WeChatAccessTokenResult;
import com.liuchink.chinkutils.wechat.security.bean.WeChatApiTicketResult;
import com.liuchink.chinkutils.wechat.security.bean.WeChatJsApiTicketResult;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信accessToken工具类
 *
 * @author liugang
 * @since 2018/1/4 13:28
 */
@Slf4j
public class ChinkWeChatAccessTokenUtils {

	private ChinkWeChatAccessTokenUtils() {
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

	/**
	 * ApiTicket(卡券)
	 *
	 * @param accessToken
	 *            accessToken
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
	 * @return com.liuchink.chinkutils.wechat.login.bean.AccessTokenResult
	 * @author liugang
	 * @since 2020/11/16 15:45
	 */
	public static WeChatApiTicketResult createApiTicket(String accessToken)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/ticket/getticket?access_token="
				+ accessToken + "&type=wx_card";
		WeChatApiTicketResult weChatApiTicketResult = ChinkWeChatSendRequestUtils
				.sendGetRequest(WeChatApiTicketResult.class, url,
						"<chink工具包-安全模块-微信ApiTicket>");
		weChatApiTicketResult.setAddTime(new Date());
		return weChatApiTicketResult;
	}

	/**
	 * JsApiTicket
	 *
	 * @param accessToken
	 *            accessToken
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

	public static WeChatJsApiTicketResult createJsApiTicket(String accessToken)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		// 获取jsapi_ticket
		String url = "https://api.weixin.qq.com/cgi-bin/ticket/getticket?access_token="
				+ accessToken + "&type=jsapi";
		WeChatJsApiTicketResult weChatJsApiTicketResult = ChinkWeChatSendRequestUtils
				.sendGetRequest(WeChatJsApiTicketResult.class, url,
						"<chink工具包-安全模块-微信JsApiTicket>");
		weChatJsApiTicketResult.setAddTime(new Date());
		return weChatJsApiTicketResult;
	}

}
