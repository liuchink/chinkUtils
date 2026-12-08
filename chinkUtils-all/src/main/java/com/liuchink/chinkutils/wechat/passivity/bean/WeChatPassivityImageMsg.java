package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 图片消息
 *
 * @author liuchink
 * @since 2018/9/6 14:53
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatPassivityImageMsg extends WeChatPassivityBaseMsg {
	public WeChatPassivityImageMsg() {
		this.setMsgType("image");
	}

	@XStreamAlias("Image")
	private WeChatPassivityImageMsgImage image;
}
