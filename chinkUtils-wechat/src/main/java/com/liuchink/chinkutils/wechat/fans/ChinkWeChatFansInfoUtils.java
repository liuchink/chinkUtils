package com.liuchink.chinkutils.wechat.fans;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;
import com.liuchink.chinkutils.wechat.fans.bean.*;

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

	public static WeChatFansInfo getUserInfo(String accessToken, String openId)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/user/info?access_token="
				+ accessToken + "&openid=" + openId + "&lang=zh_CN";
		return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatFansInfo.class,
				url, "<chink工具包-粉丝模块-获取微信粉丝信息>");
	}

	/**
	 * 批量获取微信粉丝信息
	 *
	 * @param accessToken
	 *            accessToken
	 * @param listOpenId
	 *            listOpenId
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

	public static WeChatFansInfoList getUserInfoByBatch(String accessToken,
			List<String> listOpenId) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/user/info/batchget?access_token="
				+ accessToken;
		Map<String, List<WeChatBatchOpenId>> map = Maps.newHashMap();
		List<WeChatBatchOpenId> listWeChatBatchOpenId = Lists.newArrayList();
		for (String oenId : listOpenId) {
			WeChatBatchOpenId batchOpenId = new WeChatBatchOpenId();
			batchOpenId.setOpenId(oenId);
			listWeChatBatchOpenId.add(batchOpenId);
		}
		map.put("user_list", listWeChatBatchOpenId);
		String postValue = ChinkFastJsonUtils.toJsonString(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				WeChatFansInfoList.class, url, postValue,
				"<chink工具包-粉丝模块-批量获取微信粉丝信息>");
	}

	/**
	 * 获取微信粉丝openId信息
	 *
	 * @param accessToken
	 *            accessToken
	 * @param nextOpenId
	 *            nextOpenId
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
	 * @return com.liuchink.chinkutils.fans.info.bean.WeChatOpenIdListBean
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatOpenIdListResult getWeChatFansOpenIdList(
			String accessToken, String nextOpenId) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/user/get?access_token="
				+ accessToken + "&next_openid=" + nextOpenId;
		return ChinkWeChatSendRequestUtils.sendGetRequest(
				WeChatOpenIdListResult.class, url,
				"<chink工具包-粉丝模块-获取微信粉丝openId信息>");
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

	public static WeChatOauthCodeInfo getOpenIdByCode(String appId,
			String appSecret, String code) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/sns/oauth2/access_token?appid="
				+ appId + "&secret=" + appSecret + "&code=" + code
				+ "&grant_type=authorization_code";
		return ChinkWeChatSendRequestUtils.sendGetRequest(
				WeChatOauthCodeInfo.class, url,
				"<chink工具包-粉丝模块-根据OAuth2.0的Code获取OpenId信息>");
	}

	/**
	 * 设置用户备注名
	 *
	 * @param accessToken
	 *            accessToken
	 * @param openId
	 *            openId
	 * @param remark
	 *            remark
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

	public static ErrorInfo remark(String accessToken, String openId,
			String remark) throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/user/info/updateremark?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("openid", openId);
		map.put("remark", remark);
		String postValue = ChinkFastJsonUtils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResult.class, url, postValue,
						"<chink工具包-粉丝模块-设置用户备注名>")
				.getErrorInfo();
	}
}
