package com.liuchink.chinkutils.wechat.passivity.bean;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 文本消息
 *
 * @author liugang
 * @since 2018/6/2711:47
 */
@Data
public class WeChatPassivityTextMsg  {

	@JSONField(name = "content")
	private String content;
}
