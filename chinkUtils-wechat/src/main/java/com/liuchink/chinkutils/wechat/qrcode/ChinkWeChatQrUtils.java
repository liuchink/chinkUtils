package com.liuchink.chinkutils.wechat.qrcode;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.qrcode.result.WeChatQrResult;
import com.liuchink.chinkutils.wechat.qrcode.result.WeChatShortUrlResult;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信短连接生成类
 *
 * @author liugang
 * @since 2020/12/28 9:43 2018/1/4 14:54
 */
@Slf4j
public class ChinkWeChatQrUtils {

	private ChinkWeChatQrUtils() {

	}

	/**
	 * 微信获取永久带参二维码
	 *
	 * @param accessToken
	 *            accessToken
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
	 * @return com.liuchink.chinkutils.wechat.qrcode.bean.WeChatQrResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static WeChatQrResult getWeChatQrPerpetual(String accessToken,
			String code) throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/qrcode/create?access_token="
				+ accessToken;
		Map<String, Object> dateMap = Maps.newHashMap();
		Map<String, String> sceneMap = Maps.newHashMap();
		sceneMap.put("scene_str", code);
		dateMap.put("action_info", sceneMap);
		dateMap.put("action_name", "QR_LIMIT_STR_SCENE");
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(dateMap);
		return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatQrResult.class,
				url, postValue, "<chink工具包-二维码模块-获取永久带参二维码>");
	}

	/**
	 * 微信获取临时带参二维码
	 *
	 * @param accessToken
	 *            accessToken
	 * @param code
	 *            code
	 * @param seconds
	 *            seconds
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
	 * @return com.liuchink.chinkutils.wechat.qrcode.bean.WeChatQrResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static WeChatQrResult getWeChatQrTemp(String accessToken,
			String code, String seconds) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/qrcode/create?access_token="
				+ accessToken;
		Map<String, Object> dateMap = Maps.newHashMap();
		Map<String, String> sceneMap = Maps.newHashMap();
		sceneMap.put("scene_str", code);
		dateMap.put("action_info", sceneMap);
		dateMap.put("action_name", "QR_STR_SCENE");
		dateMap.put("expire_seconds", seconds);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(dateMap);
		return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatQrResult.class,
				url, postValue, "<chink工具包-二维码模块-获取临时带参二维码>");
	}

	/**
	 * 微信获取临时带参二维码
	 *
	 * @param accessToken
	 *            accessToken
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
	 * @return com.liuchink.chinkutils.wechat.qrcode.bean.WeChatQrResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static WeChatQrResult getWeChatQrTemp(String accessToken,
			String code) throws IOException, KeyManagementException,
			NoSuchAlgorithmException, IllegalAccessException,
			InstantiationException {
		return getWeChatQrTemp(accessToken, code, "2592000");
	}

	/**
	 * 微信长连接转短连接
	 *
	 * @param accessToken
	 *            access_token
	 * @param url
	 *            url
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
	 * @return com.liuchink.chinkutils.qrcode.bean.ShortUrlResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static WeChatShortUrlResult getWeChatShortUrl(String accessToken,
			String url) throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String postUrl = "https://api.weixin.qq.com/cgi-bin/shorturl?access_token="
				+ accessToken;
		Map<String, Object> dateMap = Maps.newHashMap();
		dateMap.put("access_token", accessToken);
		dateMap.put("action", "long2short");
		dateMap.put("long_url", url);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(dateMap);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				WeChatShortUrlResult.class, postUrl, postValue,
				"<chink工具包-二维码模块-长连接转短连接>");
	}

}
