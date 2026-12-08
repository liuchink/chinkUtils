package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 音乐消息
 *
 * @author liuchink
 * @since 2018/9/6 14:56
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatPassivityMusicMsg extends WeChatPassivityBaseMsg {

	public WeChatPassivityMusicMsg() {
		this.setMsgType("music");
	}

	@XStreamAlias("Music")
	private WeChatPassivityMusicMsgMusic music;
}
