package com.liuchink.chinkutils.wechat.passivity.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 被动消息回复基础类
 *
 * @author liugang
 * @since 2019/4/25 8:49
 */
@Data
public class WeChatPassivityBaseMsg implements Serializable {
	private static final long serialVersionUID = 6019830774747059059L;

	public WeChatPassivityBaseMsg() {
		this.weChatPassivityTextMsg = new WeChatPassivityTextMsg();
		this.weChatPassivityImageMsg = new WeChatPassivityImageMsg();
		this.weChatPassivityVoiceMsg = new WeChatPassivityVoiceMsg();
		this.weChatPassivityVideoMsg = new WeChatPassivityVideoMsg();
		this.weChatPassivityMusicMsg = new WeChatPassivityMusicMsg();
		this.weChatPassivityNewsMsg = new WeChatPassivityNewsMsg();
		this.weChatPassivityMpNewsMsg = new WeChatPassivityMpNewsMsg();
	}

	@JSONField(name = "touser")
	private String touser;
	@JSONField(name = "msgtype")
	private String msgtype;
	@JSONField(name = "text")
	private WeChatPassivityTextMsg weChatPassivityTextMsg;
	@JSONField(name = "image")
	private WeChatPassivityImageMsg weChatPassivityImageMsg;
	@JSONField(name = "voice")
	private WeChatPassivityVoiceMsg weChatPassivityVoiceMsg;
	@JSONField(name = "video")
	private WeChatPassivityVideoMsg weChatPassivityVideoMsg;
	@JSONField(name = "music")
	private WeChatPassivityMusicMsg weChatPassivityMusicMsg;
	@JSONField(name = "news")
	private WeChatPassivityNewsMsg weChatPassivityNewsMsg;
	@JSONField(name = "mpnews")
	private WeChatPassivityMpNewsMsg weChatPassivityMpNewsMsg;
}
