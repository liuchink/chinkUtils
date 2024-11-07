package com.liuchink.chinkutils.wechat.fans;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.fans.bean.tag.*;

import lombok.extern.slf4j.Slf4j;

/**
 * 标签
 *
 * @author liugang
 * @since 2020/12/28 9:43 2018/1/4 13:24
 */
@Slf4j
public final class ChinkWeChatTagUtils {

	private ChinkWeChatTagUtils() {
	}

	/**
	 * 创建标签
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatCreateTagReq
	 *            WeChatCreateTagReq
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
	 * @return com.liuchink.chinkutils.fans.info.bean.WeChatFansInfoResponse
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatCreateTagResp createTag(String accessToken,
												WeChatCreateTagReq weChatCreateTagReq) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/tags/create?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonString(weChatCreateTagReq);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				WeChatCreateTagResp.class, url, postValue,
				"<chink工具包-标签-创建标签>");
	}

	/**
	 * 获取公众号已创建的标签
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
	 * @return com.liuchink.chinkutils.fans.info.bean.WeChatFansInfoResponse
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatGetTagResp getTag(String accessToken)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/tags/get?access_token="
				+ accessToken;
		return ChinkWeChatSendRequestUtils.sendGetRequest(
				WeChatGetTagResp.class, url, "<chink工具包-标签-创建标签>");
	}

	/**
	 * 编辑标签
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
	 * @return com.liuchink.chinkutils.fans.info.bean.WeChatFansInfoResponse
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatUpdateTagResp updateTag(String accessToken,
			WeChatUpdateTagReq weChatUpdateTagReq) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/tags/update?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonString(weChatUpdateTagReq);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				WeChatUpdateTagResp.class, url, postValue,
				"<chink工具包-标签-编辑标签>");
	}

	/**
	 * 删除标签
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
	 * @return com.liuchink.chinkutils.fans.info.bean.WeChatFansInfoResponse
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatDeleteTagResp deleteTag(String accessToken,
												WeChatDeleteTagReq weChatDeleteTagReq) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/tags/delete?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonString(weChatDeleteTagReq);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				WeChatDeleteTagResp.class, url, postValue,
				"<chink工具包-标签-删除标签>");
	}

	/**
	 * 获取标签下粉丝列表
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
	 * @return com.liuchink.chinkutils.fans.info.bean.WeChatFansInfoResponse
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatGetTagUserInfoResp getTagUserInfo(String accessToken,
			WeChatGetTagUserInfoReq weChatGetTagUserInfoReq) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/user/tag/get?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils
				.toJsonString(weChatGetTagUserInfoReq);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				WeChatGetTagUserInfoResp.class, url, postValue,
				"<chink工具包-标签-获取标签下粉丝列表>");
	}

	/**
	 * 批量为用户打标签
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
	 * @return com.liuchink.chinkutils.fans.info.bean.WeChatFansInfoResponse
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatBatchMakeTagResp batchTagUserInfo(
			String accessToken, WeChatBatchMakeTagReq weChatBatchMakeTagReq)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/tags/members/batchtagging?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils.toJsonString(weChatBatchMakeTagReq);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				WeChatBatchMakeTagResp.class, url, postValue,
				"<chink工具包-标签-批量为用户打标签>");
	}

	/**
	 * 批量为用户取消标签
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
	 * @return com.liuchink.chinkutils.fans.info.bean.WeChatFansInfoResponse
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatBatchUnMakeTagResp unBatchTagUserInfo(
			String accessToken, WeChatBatchUnMakeTagReq WeChatBatchUnMakeTagReq)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/tags/members/batchuntagging?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils
				.toJsonString(WeChatBatchUnMakeTagReq);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				WeChatBatchUnMakeTagResp.class, url, postValue,
				"<chink工具包-标签-批量为用户取消标签>");
	}

	/**
	 * 获取用户身上的标签列表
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
	 * @return com.liuchink.chinkutils.fans.info.bean.WeChatFansInfoResponse
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatGetGetIdListResp getIdList(String accessToken,
												   String openId) throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/tags/getidlist?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("openid", openId);
		String postValue = ChinkFastJson2Utils.toJsonString(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				WeChatGetGetIdListResp.class, url, postValue,
				"<chink工具包-标签-获取用户身上的标签列表>");
	}
}
