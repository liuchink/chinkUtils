package com.liuchink.chinkutils.wechat.masssend.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 消息群发
 *
 * @author liugang
 * @since 2018/1/4 13:48
 */
@Data
public class WeChatMassBase  {

	public WeChatMassBase() {
		this.WeChatMassWxCard = new WeChatMassWxCard();
	}

	@JSONField(name = "clientmsgid")
	private String clientMsgId;
	@JSONField(name = "msgtype")
	private String msgType;
	@JSONField(name = "mpnews")
	private WeChatMassMpNews WeChatMassMpNews;
	@JSONField(name = "text")
	private WeChatMassText WeChatMassText;
	@JSONField(name = "voice")
	private WeChatMassVoice WeChatMassVoice;
	@JSONField(name = "image")
	private WeChatMassImage WeChatMassImage;
	@JSONField(name = "mpvideo")
	private WeChatMassVideo WeChatMassVideo;
	@JSONField(name = "wxcard")
	private WeChatMassWxCard WeChatMassWxCard;
}
