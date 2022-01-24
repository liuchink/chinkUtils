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
public class WeChatShortUrlResult extends WeChatCommonResult {
	private static final long serialVersionUID = 1435652132840885628L;
	@JSONField(name = "short_url")
	private String shortUrl;
}
