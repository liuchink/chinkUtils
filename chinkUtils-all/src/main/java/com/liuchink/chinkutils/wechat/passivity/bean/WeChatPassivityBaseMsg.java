package com.liuchink.chinkutils.wechat.passivity.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 被动消息回复基础类
 *
 * @author liuchink
 * @since 2019/4/25 8:49
 */
@Data
public class WeChatPassivityBaseMsg  {

	@XStreamAlias("ToUserName")
	private String toUserName;
	@XStreamAlias("FromUserName")
	private String fromUserName;
	@XStreamAlias("CreateTime")
	private String createTime;
	@XStreamAlias("MsgType")
	private String msgType;
}
