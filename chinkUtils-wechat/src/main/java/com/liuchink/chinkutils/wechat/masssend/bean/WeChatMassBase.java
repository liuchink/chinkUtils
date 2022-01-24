package com.liuchink.chinkutils.wechat.masssend.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 消息群发
 *
 * @author liugang
 * @since 2018/1/4 13:48
 */
@Data
public class WeChatMassBase implements Serializable {
	private static final long serialVersionUID = -2098932295412044036L;

	public WeChatMassBase() {
		this.weChatMassWxCard = new WeChatMassWxCard();
	}

	@JSONField(name = "clientmsgid")
	private String clientMsgId;
	@JSONField(name = "msgtype")
	private String msgType;
	@JSONField(name = "mpnews")
	private WeChatMassMpNews weChatMassMpNews;
	@JSONField(name = "text")
	private WeChatMassText weChatMassText;
	@JSONField(name = "voice")
	private WeChatMassVoice weChatMassVoice;
	@JSONField(name = "image")
	private WeChatMassImage weChatMassImage;
	@JSONField(name = "mpvideo")
	private WeChatMassVideo weChatMassVideo;
	@JSONField(name = "wxcard")
	private WeChatMassWxCard weChatMassWxCard;
}
