package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 语音消息
 *
 * @author liuchink
 * @since 2018/9/6 14:54
 */
@Data
public class WeChatPassivityVoiceMsgVoice {

	@XStreamAlias("MediaId")
	private String mediaId;
}
