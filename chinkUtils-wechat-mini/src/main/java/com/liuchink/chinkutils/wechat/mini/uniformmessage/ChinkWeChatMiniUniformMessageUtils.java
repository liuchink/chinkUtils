package com.liuchink.chinkutils.wechat.mini.uniformmessage;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.mini.common.ChinkWeChatMiniSendRequestUtils;
import com.liuchink.chinkutils.wechat.mini.uniformmessage.bean.WeChatMiniSendUniformMessage;
import com.liuchink.chinkutils.wechat.mini.uniformmessage.bean.WeChatMiniSendUniformMessageResult;
import com.liuchink.chinkutils.wechat.mini.uniformmessage.bean.WeChatSendMessage;
import com.liuchink.chinkutils.wechat.mini.uniformmessage.bean.WeChatSendMessageResult;

/**
 * 统一消息
 *
 * @author liugang
 * @since 2021/12/28 10:56
 */
public class ChinkWeChatMiniUniformMessageUtils {
	/**
	 *
	 * 下发统一消息
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniSendUniformMessage
	 *            WeChatMiniSendUniformMessage
	 *            com.liuchink.hcutils.wechat.mini.uniformmessage.bean.SendResult
	 * @author liugang
	 * @since 2021/12/28 13:07
	 */
	public WeChatMiniSendUniformMessageResult sendUniformMessage(
			String accessToken,
			WeChatMiniSendUniformMessage weChatMiniSendUniformMessage)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException, IllegalAccessException,
			InstantiationException {
		String url = "https://api.weixin.qq.com/cgi-bin/message/wxopen/template/uniform_send?access_token="
				+ accessToken;
		return ChinkWeChatMiniSendRequestUtils.sendPostRequest(
				WeChatMiniSendUniformMessageResult.class, url,
				ChinkFastJson2Utils
						.toJsonString(weChatMiniSendUniformMessage),
				"<chink工具包-微信小程序-统一消息服务>");
	}

	/**
	 *
	 * 发送订阅消息
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniSendReq
	 *            weChatMiniSendReq
	 *            com.liuchink.hcutils.wechat.mini.uniformmessage.bean.SendResult
	 * @author liugang
	 * @since 2021/12/28 13:07
	 */
	public WeChatSendMessageResult sendMessage(String accessToken,
			WeChatSendMessage weChatMiniSendReq)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException, IllegalAccessException,
			InstantiationException {
		String url = "https://api.weixin.qq.com/cgi-bin/message/subscribe/send?access_token="
				+ accessToken;
		return ChinkWeChatMiniSendRequestUtils.sendPostRequest(
				WeChatSendMessageResult.class, url,
				ChinkFastJson2Utils.toJsonString(weChatMiniSendReq),
				"<chink工具包-微信小程序-发送订阅消息>");
	}
}
