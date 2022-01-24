package com.liuchink.chinkutils.wechat.qrcode.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class WeChatQrResult extends WeChatCommonResult {
	private static final long serialVersionUID = 7393477212240864899L;
	@JSONField(name = "ticket")
	private String ticket;
	@JSONField(name = "expire_seconds")
	private String expireSeconds;
	@JSONField(name = "url")
	private String url;
}
