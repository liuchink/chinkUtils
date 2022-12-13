package com.liuchink.chinkutils.wechat.passivity.bean;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 语音消息
 *
 * @author liugang
 * @since 2018/9/6 14:54
 */
@Data
public class WeChatPassivityVoiceMsg  {

	@JSONField(name = "media_id")
	private String mediaId;
}
