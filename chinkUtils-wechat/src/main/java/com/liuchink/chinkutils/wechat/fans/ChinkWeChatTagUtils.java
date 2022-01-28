package com.liuchink.chinkutils.wechat.fans;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;
import com.liuchink.chinkutils.wechat.fans.result.WeChatTagIdListResult;
import com.liuchink.chinkutils.wechat.fans.result.WeChatTagResult;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信标签处理工具类
 *
 * @author liugang
 * @since 2020/12/28 9:43 2017-06-02 13:14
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
	 * @param tagName
	 *            标签名称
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
	 * @return com.liuchink.chinkutils.wechat.fans.result.WeChatTagResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatTagResult createTag(String accessToken, String tagName)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/tags/create?access_token="
				+ accessToken;
		Map<String, Map<String, String>> tag = Maps.newHashMap();
		Map<String, String> name = Maps.newHashMap();
		name.put("name", tagName);
		tag.put("tag", name);
		String postValue = ChinkFastJsonUtils.toJsonString(tag);
		return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatTagResult.class,
				url, postValue, "<chink工具包-标签模块-创建标签>");
	}

	/**
	 * 获取所有标签
	 *
	 * @param accessToken
	 *            accessToken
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
	 * @return java.lang.String
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatTagResult getTag(String accessToken) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/tags/get?access_token="
				+ accessToken;
		return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatTagResult.class,
				url, "<chink工具包-标签模块-获取所有标签>");
	}

	/**
	 * 更新标签
	 *
	 * @param accessToken
	 *            accessToken
	 * @param id
	 *            id
	 * @param tagName
	 *            tagName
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
	 * @return com.liuchink.chinkutils.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static ErrorInfo updateTag(String accessToken, int id,
			String tagName) throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		Map<String, Map<String, Object>> tag = Maps.newHashMap();
		Map<String, Object> name = Maps.newHashMap();
		String url = "https://api.weixin.qq.com/cgi-bin/tags/update?access_token="
				+ accessToken;
		name.put("id", id);
		name.put("name", tagName);
		tag.put("tag", name);
		String postValue = ChinkFastJsonUtils.toJsonString(tag);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResult.class, url, postValue,
						"<chink工具包-标签模块-更新标签>")
				.getErrorInfo();
	}

	/**
	 * 删除标签
	 *
	 * @param accessToken
	 *            accessToken
	 * @param id
	 *            id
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
	 * @return com.liuchink.chinkutils.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static ErrorInfo deleteTag(String accessToken, int id)
			throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		Map<String, Map<String, Object>> tag = Maps.newHashMap();
		Map<String, Object> name = Maps.newHashMap();
		String url = "https://api.weixin.qq.com/cgi-bin/tags/delete?access_token="
				+ accessToken;
		name.put("id", id);
		tag.put("tag", name);
		String postValue = ChinkFastJsonUtils.toJsonString(tag);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResult.class, url, postValue,
						"<chink工具包-标签模块-删除标签>")
				.getErrorInfo();
	}

	/**
	 * 批量为用户打标签
	 *
	 * @param accessToken
	 *            accessToken
	 * @param listOpenId
	 *            listOpenId
	 * @param tagId
	 *            tagId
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
	 * @return com.liuchink.chinkutils.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static ErrorInfo batchCreateUserTag(String accessToken,
			List<String> listOpenId, Integer tagId) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		Map<String, Object> map = Maps.newHashMap();
		String url = "https://api.weixin.qq.com/cgi-bin/tags/members/batchtagging?access_token="
				+ accessToken;
		map.put("openid_list", listOpenId);
		map.put("tagid", tagId);
		String postValue = ChinkFastJsonUtils.toJsonString(map);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResult.class, url, postValue,
						"<chink工具包-标签模块-批量为用户打标签>")
				.getErrorInfo();
	}

	/**
	 * 批量取消用户标签
	 *
	 * @param accessToken
	 *            accessToken
	 * @param listOpenId
	 *            listOpenId
	 * @param tagId
	 *            tagId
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
	 * @return com.liuchink.chinkutils.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static ErrorInfo batchCancelUserTag(String accessToken,
			List<String> listOpenId, Integer tagId) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		Map<String, Object> map = Maps.newHashMap();
		String url = "https://api.weixin.qq.com/cgi-bin/tags/members/batchuntagging?access_token="
				+ accessToken;
		map.put("openid_list", listOpenId);
		map.put("tagid", tagId);
		String postValue = ChinkFastJsonUtils.toJsonString(map);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResult.class, url, postValue,
						"<chink工具包-标签模块-批量取消用户标签>")
				.getErrorInfo();
	}

	/**
	 * 获取用户身上的标签列表
	 *
	 * @param accessToken
	 *            accessToken
	 * @param openId
	 *            openId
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
	 * @return com.liuchink.chinkutils.fans.tag.bean.TagIdListResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static WeChatTagIdListResult getUserTagList(String accessToken,
			String openId) throws IOException, NoSuchAlgorithmException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		Map<String, Object> map = Maps.newHashMap();
		String url = "https://api.weixin.qq.com/cgi-bin/tags/getidlist?access_token="
				+ accessToken;
		map.put("openid", openId);
		String postValue = ChinkFastJsonUtils.toJsonString(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				WeChatTagIdListResult.class, url, postValue,
				"<chink工具包-标签模块-获取用户身上的标签列表>");
	}
}
