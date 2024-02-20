package com.liuchink.chinkutils.wechat.qrcode.bean;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2018/1/7 21:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatQrResult extends WeChatCommonResponse {
	@JSONField(name = "ticket")
	private String ticket;
	@JSONField(name = "expire_seconds")
	private String expireSeconds;
	@JSONField(name = "url")
	private String url;
}
