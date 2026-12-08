package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 视频消息
 *
 * @author liuchink
 * @since 2018/9/6 14:55
 */
@Data
public class WeChatPassivityVideoMsgVideo {

	@XStreamAlias( "MediaId")
	private String mediaId;
	@XStreamAlias( "Title")
	private String title;
	@XStreamAlias( "Description")
	private String description;
}
