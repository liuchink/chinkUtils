package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 文本消息
 *
 * @author liuchink
 * @since 2018/6/2711:47
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatPassivityTextMsg extends WeChatPassivityBaseMsg {
	public WeChatPassivityTextMsg() {
		this.setMsgType("text");
	}

	@XStreamAlias("Content")
	private String content;
}
