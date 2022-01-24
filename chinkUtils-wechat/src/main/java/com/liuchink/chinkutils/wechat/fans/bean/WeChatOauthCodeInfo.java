package com.liuchink.chinkutils.wechat.fans.bean;

import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class WeChatOauthCodeInfo extends WeChatCommonResult {
	private static final long serialVersionUID = 4411096620822545871L;
	private String accessToken;
	private String expiresIn;
	private String refreshToken;
	private String openid;
	private String scope;
}
