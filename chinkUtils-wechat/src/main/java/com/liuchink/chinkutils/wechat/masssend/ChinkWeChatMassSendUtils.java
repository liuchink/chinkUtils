package com.liuchink.chinkutils.wechat.masssend;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.masssend.bean.WeChatMassResp;
import com.liuchink.chinkutils.wechat.masssend.bean.WeChatMassSpeedResp;
import com.liuchink.chinkutils.wechat.masssend.send.WeChatMassOpenIdMsg;
import com.liuchink.chinkutils.wechat.masssend.send.WeChatMassPreviewMsg;
import com.liuchink.chinkutils.wechat.masssend.send.WeChatMassTagMsg;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信群发工具类
 *
 * @author liugang
 * @since 2020/12/28 9:43 2018/1/4 13:52
 */
@Slf4j
public final class ChinkWeChatMassSendUtils {

	private ChinkWeChatMassSendUtils() {
	}

	/**
	 * 微信根据标签进行群发
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMassTagMsg
	 *            weChatMassTagMsg
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.masssend.bean.MassResp
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static WeChatMassResp sendMessageByTag(String accessToken,
                                                  WeChatMassTagMsg weChatMassTagMsg) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/message/mass/sendall?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils
				.toJsonStringByNoNull(weChatMassTagMsg);
		return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMassResp.class,
				url, postValue, "<chink工具包-群发模块-根据标签进行群发>");
	}

	/**
	 * 微信根据OpenID列表群发
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMassOpenIdMsg
	 *            weChatMassOpenIdMsg
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.masssend.bean.MassResp
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static WeChatMassResp sendMessageByOpenId(String accessToken,
                                                     WeChatMassOpenIdMsg weChatMassOpenIdMsg) throws IOException,
			NoSuchAlgorithmException, KeyManagementException,
			InstantiationException, IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/message/mass/send?access_token="
				+ accessToken;
		// 解决微信openid群发要求群发数量必须大于1的问题
		if (weChatMassOpenIdMsg.getToUser().size() == 1) {
			weChatMassOpenIdMsg.getToUser().add("");
		}
		String postValue = ChinkFastJson2Utils
				.toJsonStringByNoNull(weChatMassOpenIdMsg);
		return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMassResp.class,
				url, postValue, "<chink工具包-群发模块-根据openId列表群发>");
	}

	/**
	 * 微信删除群发
	 *
	 * @param accessToken
	 *            accessToken
	 * @param articleIdx
	 *            articleIdx
	 * @param msgId
	 *            msgId
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static ErrorInfo deleteMessage(String accessToken, int msgId,
			int articleIdx) throws NoSuchAlgorithmException, IOException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/message/mass/delete?access_token="
				+ accessToken;
		Map<String, Integer> map = Maps.newHashMap();
		map.put("msg_id", msgId);
		map.put("article_idx", articleIdx);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils
				.sendPostRequest(WeChatCommonResp.class, url, postValue,
						"<chink工具包-群发模块-删除群发>")
				.getErrorInfo();
	}

	/**
	 * 微信预览接口
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMassPreviewMsg
	 *            weChatMassPreviewMsg
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static WeChatMassResp previewMessage(String accessToken,
                                                WeChatMassPreviewMsg weChatMassPreviewMsg)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/message/mass/preview?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils
				.toJsonStringByNoNull(weChatMassPreviewMsg);
		return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMassResp.class,
				url, postValue, "<chink工具包-群发模块-预览接口>");
	}

	/**
	 * 微信查询群发消息发送状态
	 *
	 * @param accessToken
	 *            accessToken
	 * @param msgId
	 *            msgId
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.masssend.Resp.WeChatMassResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static WeChatMassResp getMessageStatus(String accessToken,
                                                  String msgId) throws NoSuchAlgorithmException, IOException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/message/mass/get?access_token="
				+ accessToken;
		Map<String, String> map = Maps.newHashMap();
		map.put("msg_id", msgId);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMassResp.class,
				url, postValue, "<chink工具包-群发模块-查询群发消息发送状态>");
	}

	/**
	 * 微信获取发送速度
	 *
	 * @param accessToken
	 *            accessToken
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.masssend.Resp.WeChatMassSpeedResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static WeChatMassSpeedResp getSpeed(String accessToken)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/message/mass/speed/get?access_token="
				+ accessToken;
		return ChinkWeChatSendRequestUtils.sendPostRequest(
				WeChatMassSpeedResp.class, url, null, "<chink工具包-群发模块-获取发送速度>");
	}

	/**
	 * 微信设置发送速度
	 *
	 * @param accessToken
	 *            accessToken
	 * @param speed
	 *            speed
	 * @throws IOException
	 *             IOException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static ErrorInfo setSpeed(String accessToken, Integer speed)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException, InstantiationException,
			IllegalAccessException {
		String url = "https://api.weixin.qq.com/cgi-bin/message/mass/speed/set?access_token="
				+ accessToken;
		Map<String, Integer> map = Maps.newHashMap();
		map.put("speed", speed);
		String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
		return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMassResp.class,
				url, postValue, "<chink工具包-群发模块-设置发送速度>").getErrorInfo();
	}
}
