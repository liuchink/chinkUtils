package com.liuchink.chinkutils.wechat.fans.bean;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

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
public class WeChatOauthCodeInfoResp extends WeChatCommonResp {
	private static final long serialVersionUID = 4411096620822545871L;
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
