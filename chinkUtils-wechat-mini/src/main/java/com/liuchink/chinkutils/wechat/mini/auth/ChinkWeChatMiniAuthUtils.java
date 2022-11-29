package com.liuchink.chinkutils.wechat.mini.auth;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.wechat.mini.auth.bean.CheckEncryptedDataResult;
import com.liuchink.chinkutils.wechat.mini.auth.bean.GetPaidUnionIdResult;
import com.liuchink.chinkutils.wechat.mini.auth.bean.GetPluginOpenPidResult;
import com.liuchink.chinkutils.wechat.mini.auth.bean.GetUserPhoneNumberResult;
import com.liuchink.chinkutils.wechat.mini.common.ChinkWeChatMiniSendRequestUtils;

/**
 * 用户信息
 *
 * @author liugang
 * @since 2021/12/28 10:56
 */
public class ChinkWeChatMiniAuthUtils {
	private ChinkWeChatMiniAuthUtils() {

	}

	/**
	 * 获取用户手机号
	 *
	 * @param accessToken
	 *            accessToken
	 * @param code
	 *            code
	 *
	 * @return com.liuchink.hcutils.wechat.mini.auth.bean.CheckEncryptedDataResult
	 * @author liugang
	 * @since 2021/12/28 11:08
	 */
	public static GetUserPhoneNumberResult getUserPhoneNumber(
			String accessToken, String code) throws NoSuchAlgorithmException,
			IOException, KeyManagementException, IllegalAccessException,
			InstantiationException {
		String url = "https://api.weixin.qq.com/wxa/business/getuserphonenumber?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("code", code);
		String body = ChinkFastJsonUtils.toJsonString(map);
		return ChinkWeChatMiniSendRequestUtils.sendPostRequest(
				GetUserPhoneNumberResult.class, url, body,
				"<chink工具包-微信小程序-获取用户手机号>");
	}

	/**
	 * 检查加密信息是否由微信生成
	 *
	 * @param accessToken
	 *            accessToken
	 * @param encryptedMsgHash
	 *            encryptedMsgHash
	 *
	 * @return com.liuchink.hcutils.wechat.mini.auth.bean.CheckEncryptedDataResult
	 * @author liugang
	 * @since 2021/12/28 11:08
	 */
	public static CheckEncryptedDataResult checkEncryptedData(
			String accessToken, String encryptedMsgHash)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException, IllegalAccessException,
			InstantiationException {
		String url = "https://api.weixin.qq.com/wxa/business/checkencryptedmsg?access_token="
				+ accessToken;
		return ChinkWeChatMiniSendRequestUtils.sendPostRequest(
				CheckEncryptedDataResult.class, url, encryptedMsgHash,
				"<chink工具包-微信小程序-检查加密信息是否由微信生成>");
	}

	/**
	 *
	 * 获取该用户的UnionId
	 *
	 * @param accessToken
	 *            accessToken
	 * @param openid
	 *            openid
	 *
	 * @return com.liuchink.hcutils.wechat.mini.auth.bean.GetPaidUnionIdResult
	 * @author liugang
	 * @since 2021/12/28 11:12
	 */
	public static GetPaidUnionIdResult getPaidUnionId(String accessToken,
			String openid) throws NoSuchAlgorithmException, IOException,
			KeyManagementException, IllegalAccessException,
			InstantiationException {
		String url = "https://api.weixin.qq.com/wxa/getpaidunionid?access_token="
				+ accessToken + "&openid=" + openid;
		return ChinkWeChatMiniSendRequestUtils.sendGetRequest(
				GetPaidUnionIdResult.class, url,
				"<chink工具包-微信小程序-获取该用户的UnionId>");
	}

	/**
	 *
	 * 获得插件用户标志凭证
	 *
	 * @param accessToken
	 *            accessToken
	 * @param code
	 *            code
	 *
	 * @return com.liuchink.hcutils.wechat.mini.auth.bean.GetPluginOpenPidResult
	 * @author liugang
	 * @since 2021/12/28 13:07
	 */
	public static GetPluginOpenPidResult getPluginOpenPidResult(
			String accessToken, String code) throws NoSuchAlgorithmException,
			IOException, KeyManagementException, IllegalAccessException,
			InstantiationException {
		String url = "https://api.weixin.qq.com/wxa/getpluginopenpid?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("code", code);
		String body = ChinkFastJsonUtils.toJsonString(map);
		return ChinkWeChatMiniSendRequestUtils.sendPostRequest(
				GetPluginOpenPidResult.class, url, body,
				"<chink工具包-微信小程序-获得插件用户标志凭证>");
	}
}
