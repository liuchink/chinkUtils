package com.liuchink.chinkutils.wechat.qrcode.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/1/7 21:45
 */
@Data
public class WeChatQr {
	public WeChatQr() {
		this.expireSeconds = 2592000;
		this.actionInfo = new WeChatQrActionInfo();
	}

	@JSONField(name = "expire_seconds")
	private Integer expireSeconds;
	@JSONField(name = "action_name")
	private String actionName;
	@JSONField(name = "action_info")
	private WeChatQrActionInfo actionInfo;
}
