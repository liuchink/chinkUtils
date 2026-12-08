package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 视频消息
 *
 * @author liuchink
 * @since 2018/9/6 14:55
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatPassivityVideoMsg extends WeChatPassivityBaseMsg {

	public WeChatPassivityVideoMsg() {
		this.setMsgType("video");
	}
	@XStreamAlias("Video")
	private WeChatPassivityVideoMsgVideo video;
}
