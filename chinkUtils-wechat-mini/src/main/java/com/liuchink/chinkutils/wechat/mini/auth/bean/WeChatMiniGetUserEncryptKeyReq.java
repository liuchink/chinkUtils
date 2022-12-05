package com.liuchink.chinkutils.wechat.mini.auth.bean;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author 刘钢
 * @since 2022/12/5 10:12
 */
@Data
public class WeChatMiniGetUserEncryptKeyReq {
	@JSONField(name = "accessToken")
	private String accessToken;
	@JSONField(name = "openid")
	private String openid;
	@JSONField(name = "signature")
	private String signature;
	@JSONField(name = "sig_method")
	private String sigMethod;

	public WeChatMiniGetUserEncryptKeyReq() {
		this.sigMethod = "hmac_sha256";
	}
}
