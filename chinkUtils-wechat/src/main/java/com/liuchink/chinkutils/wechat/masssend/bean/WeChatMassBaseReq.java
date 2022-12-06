package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 消息群发
 *
 * @author liugang
 * @since 2018/1/4 13:48
 */
@Data
public class WeChatMassBaseReq  {
	private static final long serialVersionUID = -2098932295412044036L;

	public WeChatMassBaseReq() {
		this.weChatMassWxCardReq = new WeChatMassWxCardReq();
	}

	@JSONField(name = "clientmsgid")
	private String clientMsgId;
	@JSONField(name = "msgtype")
	private String msgType;
	@JSONField(name = "mpnews")
	private WeChatMassMpNewsReq weChatMassMpNewsReq;
	@JSONField(name = "text")
	private WeChatMassTextReq weChatMassTextReq;
	@JSONField(name = "voice")
	private WeChatMassVoiceReq weChatMassVoiceReq;
	@JSONField(name = "image")
	private WeChatMassImageReq weChatMassImageReq;
	@JSONField(name = "mpvideo")
	private WeChatMassVideoReq weChatMassVideoReq;
	@JSONField(name = "wxcard")
	private WeChatMassWxCardReq weChatMassWxCardReq;
}
