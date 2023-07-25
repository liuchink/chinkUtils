package com.liuchink.chinkutils.wechat.mini.auth.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/5 10:12
 */
@Data
@ToString(callSuper = true)
public class WeChatMiniGetUserEncryptKeyInfoListResult {
	@JSONField(name = "encrypt_key")
	private String encryptKey;
	@JSONField(name = "version")
	private String version;
	@JSONField(name = "expire_in")
	private String expireIn;
	@JSONField(name = "iv")
	private String iv;
	@JSONField(name = "create_time")
	private String createTime;
}
