package com.liuchink.chinkutils.wechat.fans.bean.user;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2018/1/4 13:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatOauthCodeInfoResponse extends WeChatCommonResponse {
	@JSONField(name = "accessToken")
	private String accessToken;
	@JSONField(name = "expiresIn")
	private String expiresIn;
	@JSONField(name = "refreshToken")
	private String refreshToken;
	@JSONField(name = "openid")
	private String openid;
	@JSONField(name = "scope")
	private String scope;
}
