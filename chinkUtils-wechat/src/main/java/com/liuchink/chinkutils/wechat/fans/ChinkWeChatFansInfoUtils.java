package com.liuchink.chinkutils.wechat.fans;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.fans.bean.user.*;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信粉丝工具类
 *
 * @author liugang
 * @since 2020/12/28 9:43 2018/1/4 13:24
 */
@Slf4j
public final class ChinkWeChatFansInfoUtils {

	private ChinkWeChatFansInfoUtils() {
	}

	/**
	 * 获取微信粉丝信息
	 *
	 * @param accessToken
	 *            accessToken
	 * @param openId
	 *            openId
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
	 * @return com.liuchink.chinkutils.fans.info.bean.WeChatFansInfoResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatFansInfoResult getUserInfo(String accessToken,
			String openId) throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/user/info?access_token="
				+ accessToken + "&openid=" + openId + "&lang=zh_CN";
		return ChinkWeChatSendRequestUtils.sendGetRequest(
				WeChatFansInfoResult.class, url, "<chink工具包-粉丝模块-获取微信粉丝信息>");
	}

	/**
	 * 根据OAuth2.0的Code获取OpenId信息
	 *
	 * @param appId
	 *            appid
	 * @param appSecret
	 *            appSecret
	 * @param code
	 *            code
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
	 * @return com.liuchink.chinkutils.login.bean.OAuthCodeInfo
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatOauthCodeInfoResult getOpenIdByCode(String appId,
			String appSecret, String code) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/sns/oauth2/access_token?appid="
				+ appId + "&secret=" + appSecret + "&code=" + code
				+ "&grant_type=authorization_code";
		return ChinkWeChatSendRequestUtils.sendGetRequest(
				WeChatOauthCodeInfoResult.class, url,
				"<chink工具包-粉丝模块-根据OAuth2.0的Code获取OpenId信息>");
	}

	/**
	 * 获取用户列表
	 *
	 * @param accessToken
	 *            accessToken
	 * @param nextOpenid
	 *            nextOpenid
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
	 * @return com.liuchink.chinkutils.login.bean.OAuthCodeInfo
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatFansListResult getFansList(String accessToken,
			String nextOpenid) throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/user/get?access_token="
				+ accessToken + "&next_openid=" + nextOpenid;
		return ChinkWeChatSendRequestUtils.sendGetRequest(
				WeChatFansListResult.class, url, "<chink工具包-粉丝模块-获取用户列表>");
	}

	/**
	 * 批量获取用户基本信息
	 *
	 * @param accessToken
	 *            accessToken
	 * @return com.liuchink.chinkutils.login.bean.OAuthCodeInfo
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
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatFansBatchGetResult batchGet(String accessToken,
			WeChatFansBatchGet weChatFansBatchGet) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {

		String url = "https://api.weixin.qq.com/cgi-bin/user/info/batchget?access_token="
				+ accessToken;
		String postValue = ChinkFastJsonUtils.toJsonString(weChatFansBatchGet);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				WeChatFansBatchGetResult.class, url, postValue,
				"<chink工具包-粉丝模块-批量获取用户列表>");
	}
}
