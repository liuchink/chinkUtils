package com.liuchink.chinkutils.wechat.passivity.bean;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 被动消息回复基础类
 *
 * @author liugang
 * @since 2019/4/25 8:49
 */
@Data
public class WeChatPassivityBaseMsg  {

	public WeChatPassivityBaseMsg() {
		this.text = new WeChatPassivityTextMsg();
		this.image = new WeChatPassivityImageMsg();
		this.voice = new WeChatPassivityVoiceMsg();
		this.video = new WeChatPassivityVideoMsg();
		this.music = new WeChatPassivityMusicMsg();
		this.news = new WeChatPassivityNewsMsg();
		this.mpnews = new WeChatPassivityMpNewsMsg();
	}

	@JSONField(name = "touser")
	private String touser;
	@JSONField(name = "msgtype")
	private String msgtype;
	@JSONField(name = "text")
	private WeChatPassivityTextMsg text;
	@JSONField(name = "image")
	private WeChatPassivityImageMsg image;
	@JSONField(name = "voice")
	private WeChatPassivityVoiceMsg voice;
	@JSONField(name = "video")
	private WeChatPassivityVideoMsg video;
	@JSONField(name = "music")
	private WeChatPassivityMusicMsg music;
	@JSONField(name = "news")
	private WeChatPassivityNewsMsg news;
	@JSONField(name = "mpnews")
	private WeChatPassivityMpNewsMsg mpnews;
}
