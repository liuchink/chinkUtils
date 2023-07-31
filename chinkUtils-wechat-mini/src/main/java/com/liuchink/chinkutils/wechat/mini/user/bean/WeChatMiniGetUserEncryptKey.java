package com.liuchink.chinkutils.wechat.mini.user.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author 刘钢
 * @since 2022/12/5 10:12
 */
@Data
public class WeChatMiniGetUserEncryptKey {
	@JSONField(name = "accessToken")
	private String accessToken;
	@JSONField(name = "openid")
	private String openid;
	@JSONField(name = "signature")
	private String signature;
	@JSONField(name = "sig_method")
	private String sigMethod;

	public WeChatMiniGetUserEncryptKey() {
		this.sigMethod = "hmac_sha256";
	}
}
