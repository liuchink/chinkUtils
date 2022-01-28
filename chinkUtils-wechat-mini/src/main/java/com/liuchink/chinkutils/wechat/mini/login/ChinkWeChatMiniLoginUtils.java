package com.liuchink.chinkutils.wechat.mini.login;


import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Date;

import com.liuchink.chinkutils.wechat.mini.common.ChinkWeChatMiniSendRequestUtils;
import com.liuchink.chinkutils.wechat.mini.login.bean.WeChatMiniJsCode2SessionResult;

import lombok.extern.slf4j.Slf4j;

/**
 * 登录凭证校验
 *
 * @author liugang
 * @since 2018/1/4 13:28
 */
@Slf4j
public class ChinkWeChatMiniLoginUtils {

	private ChinkWeChatMiniLoginUtils() {
	}

	/**
	 * 登录凭证校验
	 *
	 * @param appId
	 *            appId
	 * @param code
	 *            code
	 * @param appSecret
	 *            appSecret
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws IOException
	 *             IOException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.hcutils.wechat.login.bean.JsCode2SessionResult
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniJsCode2SessionResult createJsCode2Session(
			String appId, String appSecret, String code) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/sns/jscode2session?appid="
				+ appId + "&secret=" + appSecret + "&js_code=" + code
				+ "&grant_type=authorization_code";
		WeChatMiniJsCode2SessionResult weChatMiniJsCode2SessionResult = ChinkWeChatMiniSendRequestUtils
				.sendGetRequest(WeChatMiniJsCode2SessionResult.class, url,
						"<chink工具包-微信小程序-获取JS2Session>");
		weChatMiniJsCode2SessionResult.setAddTime(new Date());
		return weChatMiniJsCode2SessionResult;
	}
}
