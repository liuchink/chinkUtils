package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 音乐消息
 *
 * @author liuchink
 * @since 2018/9/6 14:56
 */
@Data
public class WeChatPassivityMusicMsgMusic {

	@XStreamAlias("title")
	private String title;
	@XStreamAlias("description")
	private String description;
	@XStreamAlias("MusicUrl")
	private String musicUrl;
	@XStreamAlias("HQMusicUrl")
	private String hqmusicUrl;
	@XStreamAlias("ThumbMediaId")
	private String thumbMediaId;
}
