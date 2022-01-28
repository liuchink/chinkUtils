package com.liuchink.chinkutils.wechat.mini.uniformmessage;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.wechat.mini.common.ChinkWeChatMiniSendRequestUtils;
import com.liuchink.chinkutils.wechat.mini.uniformmessage.bean.Send;
import com.liuchink.chinkutils.wechat.mini.uniformmessage.bean.SendResult;

/**
 * 统一消息
 * 
 * @author liugang
 * @since 2021/12/28 10:56
 */
public class ChinkWeChatMiniUniformMessageUtils {
	/**
	 *
	 * 下发小程序和公众号统一的服务消息
	 *
	 * @param accessToken
	 *            accessToken
	 * @param send
	 *            send
	 *            com.liuchink.hcutils.wechat.mini.uniformmessage.bean.SendResult
	 * @author liugang
	 * @since 2021/12/28 13:07
	 */
	public SendResult send(String accessToken, Send send)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException, IllegalAccessException,
			InstantiationException {
		String url = "https://api.weixin.qq.com/cgi-bin/message/wxopen/template/uniform_send?access_token="
				+ accessToken;
		return ChinkWeChatMiniSendRequestUtils.sendPostRequest(SendResult.class,
				url, ChinkFastJsonUtils.toJsonString(send),
				"<chink工具包-微信小程序-统一消息服务>");
	}
}
