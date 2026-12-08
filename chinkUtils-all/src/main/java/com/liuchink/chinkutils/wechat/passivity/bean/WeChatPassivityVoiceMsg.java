package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 语音消息
 *
 * @author liuchink
 * @since 2018/9/6 14:54
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatPassivityVoiceMsg extends WeChatPassivityBaseMsg {

	public WeChatPassivityVoiceMsg() {
		this.setMsgType("voice");
	}

	@XStreamAlias("Voice")
	private WeChatPassivityVoiceMsgVoice voice;
}
